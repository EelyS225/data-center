package org.dromara.bi.controller;


import org.dromara.bi.domain.AjaxResult;
import org.dromara.bi.domain.AchievementSummary;
import org.dromara.bi.domain.ProjectPerformance;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.text.DecimalFormat;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * @author : LiDa
 /yanFaYun/screen
 查找或回车创建标签
 请求参数
 Query 参数
 参数名
 类型
 示例值
 说明
 添加参数
 批量编辑
 返回响应
 HTTP 状态码:
 200
 200
 名称:
 成功
 成功
 内容格式:
 application/json
 application/json
 数据结构
 根节点
 object
 Mock
 没有字段添加
 
 
 开
 开发环境
 35294779
 * @date 2025/5/6 14:59
 */
@RestController
@RequestMapping("/yanFaYun/screen")
public class YanFaYunScreen extends BaseController {


    /**
     * 中间饼图两侧信息概览
     *
     * @return
     */
    @GetMapping("/test")
    @ResponseBody
    public AjaxResult test() {
        return successData(200, "哈哈哈哈哈");
    }

    /**
     * 人员情况接口
     *
     * @return AjaxResult
     */
    @GetMapping("/personnelStatus")
    @ResponseBody
    public AjaxResult personnelStatus() {
        int totalPeople = 0;
        int newPeople = 1; // 新增人数写死为1
        double ydgsjz = 0;
        // 各岗位占比统计
        class GwStat {
            public String gw;
            public int rs;
            public double percent;

            public GwStat(String gw, int rs, double percent) {
                this.gw = gw;
                this.rs = rs;
                this.percent = percent;
            }
        }
        java.util.List<GwStat> gwStats = new java.util.ArrayList<>();
        try (Statement statement = state()) {
            // 查询总计行
            String totalSql = "SELECT rs, ydgsjz FROM gwrs WHERE gw = '总计'";
            try (ResultSet rs = statement.executeQuery(totalSql)) {
                if (rs.next()) {
                    totalPeople = rs.getInt("rs");
                    ydgsjz = rs.getDouble("ydgsjz");
                }
            }
            // 查询各岗位人数（不含总计）
            String gwSql = "SELECT gw, rs FROM gwrs WHERE gw != '总计'";
            try (ResultSet rs = statement.executeQuery(gwSql)) {
                int sum = totalPeople == 0 ? 1 : totalPeople;
                while (rs.next()) {
                    String gw = rs.getString("gw");
                    int people = rs.getInt("rs");
                    double percent = Math.round(people * 1000.0 / sum) / 10.0; // 保留1位小数
                    gwStats.add(new GwStat(gw, people, percent));
                }
            }
        } catch (Exception e) {
            return error("数据库查询失败: " + e.getMessage());
        }
        double totalMonthMss = Math.round(totalPeople * ydgsjz * 10.0) / 10.0; // 月MSS填报工时，保留1位小数
        java.util.Map<String, Object> data = new java.util.HashMap<>();
        data.put("totalPeople", totalPeople);
        data.put("newPeople", newPeople);
        data.put("monthMss", totalMonthMss); // 月MSS填报工时
        data.put("avgMonthMss", ydgsjz);     // 人均月MSS填报工时
        data.put("gwStats", gwStats);
        return successData(200, data).put("msg", "人员情况统计");
    }

    /**
     * 项目概况接口
     *
     * @return AjaxResult
     */
    @GetMapping("/projectOverview")
    @ResponseBody
    public AjaxResult projectOverview() {
        int totalProjects = 0;
        int newProjects = 0;
        java.util.Map<String, Integer> categoryStats = new java.util.HashMap<>();
        java.util.Map<String, Integer> statusStats = new java.util.HashMap<>();
        try (Statement statement = state()) {
            // 总项目数
            String totalSql = "SELECT COUNT(*) FROM xmxxmx";
            try (ResultSet rs = statement.executeQuery(totalSql)) {
                if (rs.next()) {
                    totalProjects = rs.getInt(1);
                }
            }
            // 本月新增项目数（6月）
            String newSql = "SELECT COUNT(*) FROM xmxxmx WHERE xmlxsj >= '2024-06-01' AND xmlxsj < '2024-07-01'";
            try (ResultSet rs = statement.executeQuery(newSql)) {
                if (rs.next()) {
                    newProjects = rs.getInt(1);
                }
            }
            // 项目分类统计（产品、项目、委托研发）
            String categorySql = "SELECT xmlb, COUNT(*) FROM xmxxmx GROUP BY xmlb";
            try (ResultSet rs = statement.executeQuery(categorySql)) {
                while (rs.next()) {
                    String xmlb = rs.getString(1);
                    int count = rs.getInt(2);
                    categoryStats.put(xmlb, count);
                }
            }
            // 项目状态分布（立项状态、进行中、结题）
            String statusSql = "SELECT xmzt, COUNT(*) FROM xmxxmx GROUP BY xmzt";
            try (ResultSet rs = statement.executeQuery(statusSql)) {
                while (rs.next()) {
                    String xmzt = rs.getString(1);
                    int count = rs.getInt(2);
                    statusStats.put(xmzt, count);
                }
            }
        } catch (Exception e) {
            return error("数据库查询失败: " + e.getMessage());
        }
        java.util.Map<String, Object> data = new java.util.HashMap<>();
        data.put("totalProjects", totalProjects);
        data.put("newProjects", newProjects);
        data.put("categoryStats", categoryStats);
        data.put("statusStats", statusStats);
        return successData(200, data).put("msg", "项目概况统计");
    }

    @GetMapping("/achievement/summary")
    @ResponseBody
    public AjaxResult getAchievementSummary() {
        final int GROUP_GOAL_TOTAL = 6;

        try (Statement statement = state()) {

            String sql = "SELECT " +
                    "xwcgmbsl AS microTarget, " +
                    "xwslljwcs AS microDone, " +
                    "jtcgwcsl AS groupDone " +
                    "FROM kczb_zycgjf " +
                    "WHERE bm = '总计'";

            ResultSet rs = statement.executeQuery(sql);
            if (rs.next()) {
                int microTarget = rs.getInt("microTarget");
                int microDone = rs.getInt("microDone");
                int groupDone = rs.getInt("groupDone");

                String microRate = microTarget > 0
                        ? String.format("%.2f%%", microDone * 100.0 / microTarget)
                        : "0.00%";
                String groupRate = GROUP_GOAL_TOTAL > 0
                        ? String.format("%.2f%%", groupDone * 100.0 / GROUP_GOAL_TOTAL)
                        : "0.00%";

                AchievementSummary summary = new AchievementSummary(
                        microTarget, microDone, groupDone, microRate, groupRate
                );

                return successData(200, summary).put("msg", "项目成果统计结果");
            } else {
                return AjaxResult.error("查询结果为空");
            }
        } catch (SQLException e) {
            return AjaxResult.error("数据库操作失败：" + e.getMessage());
        }
    }

    /**
     * 项目进度信息概况
     */
    @GetMapping("/projectPerformance")
    @ResponseBody
    public AjaxResult getProjectPerformance() {
        try (Statement statement = state()) {
            // 创建结果对象
            ProjectPerformance performance = new ProjectPerformance();

            // 创建百分比格式化工具
            DecimalFormat percentFormat = new DecimalFormat("#.##%");

            // 执行SQL查询获取聚合数据
            String sql = "SELECT " +
                    "SUM(ev) AS total_ev, " +
                    "SUM(ygsycb) AS total_ac, " +
                    "SUM(pv) AS total_pv, " +
                    "AVG(gzxwcl) AS avg_work_completion, " +
                    "AVG(jhjd) AS avg_planned_progress " +
                    "FROM xmxxmx";  // 替换为您的实际表名

            try (ResultSet resultSet = statement.executeQuery(sql)) {
                if (resultSet.next()) {
                    // 获取聚合值
                    double totalEV = resultSet.getDouble("total_ev");
                    double totalAC = resultSet.getDouble("total_ac");
                    double totalPV = resultSet.getDouble("total_pv");
                    double avgWorkCompletion = resultSet.getDouble("avg_work_completion");
                    double avgPlannedProgress = resultSet.getDouble("avg_planned_progress");

                    // 1. 开发进度 = （工作项完成率）x 100%
                    if (avgPlannedProgress != 0) {
                        performance.setDevProgressRatio((avgWorkCompletion) * 100);
                    }

                    // 2. 成本进度 = (ΣEV/ΣAC) x 100%
                    if (totalAC != 0) {
                        performance.setCostProgressPercent((totalEV / totalAC) * 100);
                    }

                    // 3. 开发进度超前判断 = (ΣEV-ΣPV)/ΣPV x 100%
                    if (totalPV != 0) {
                        performance.setScheduleVariancePercent(((totalEV - totalPV) / totalPV) * 100);
                    }


                    // 4. 成本节支判断 = (ΣEV-ΣAC)/ΣEV x 100%
                    if (totalEV != 0) {
                        performance.setCostVariancePercent(((totalEV - totalAC) / totalEV) * 100);
                    }
                }
            }

            // 格式化所有百分比字段
            if (performance.getDevProgressRatio() != null) {
                performance.setDevProgressRatioStr(
                        percentFormat.format(performance.getDevProgressRatio() / 100)
                );
            }

            if (performance.getCostProgressPercent() != null) {
                performance.setCostProgressPercentStr(
                        percentFormat.format(performance.getCostProgressPercent() / 100)
                );
            }

            if (performance.getScheduleVariancePercent() != null) {
                performance.setScheduleVariancePercentStr(
                        percentFormat.format(performance.getScheduleVariancePercent() / 100)
                );
            }

            if (performance.getCostVariancePercent() != null) {
                performance.setCostVariancePercentStr(
                        percentFormat.format(performance.getCostVariancePercent() / 100)
                );
            }

            return successData(200, performance).put("msg", "项目进度绩效指标");

        } catch (SQLException e) {
            throw new RuntimeException("查询项目进度绩效指标时发生错误", e);
        }
    }

    @GetMapping("/stats")
    @ResponseBody
    public AjaxResult getStatistics() {
        Statement stmt = null;
        ResultSet rs = null;

        try {
            stmt = state();

            // 查询1：项目立项总金额之和
            rs = stmt.executeQuery("SELECT SUM(xmlxzje) AS total_amount FROM xmxxmx");
            rs.next();
            int totalAmount = rs.getInt("total_amount");

            // 查询2：2025年6月立项项目的总金额
            rs = stmt.executeQuery("SELECT SUM(xmlxzje) AS total_amount_june FROM xmxxmx WHERE DATE_FORMAT(xmlxsj, '%Y-%m') = '2025-06'");
            rs.next();
            int totalAmountJune = rs.getInt("total_amount_june");

            // 查询3：项目类别为产品、项目、委托开发的数量
            rs = stmt.executeQuery("SELECT xmlb, COUNT(*) AS count FROM xmxxmx WHERE xmlb IN ('产品', '项目', '委托开发') GROUP BY xmlb");

            int countProduct = 0;
            int countProject = 0;
            int countContract = 0;

            while (rs.next()) {
                String category = rs.getString("xmlb");
                int count = rs.getInt("count");
                switch (category) {
                    case "产品":
                        countProduct = count;
                        break;
                    case "项目":
                        countProject = count;
                        break;
                    case "委托开发":
                        countContract = count;
                        break;
                }
            }

            // 查询4：AC预估使用成本总和
            rs = stmt.executeQuery("SELECT SUM(ygsycb) AS total_cost FROM xmxxmx");
            rs.next();
            double totalCost = rs.getDouble("total_cost");

            // 查询5：2025年6月立项的AC预估使用成本之和
            rs = stmt.executeQuery("SELECT SUM(ygsycb) AS total_cost_june FROM xmxxmx WHERE DATE_FORMAT(xmlxsj, '%Y-%m') = '2025-06'");
            rs.next();
            double totalCostJune = rs.getDouble("total_cost_june");

            Map<String, Object> resultMap = new LinkedHashMap<>();
            resultMap.put("项目立项总金额", totalAmount);
            resultMap.put("2025年6月立项总金额", totalAmountJune);
            resultMap.put("项目类别-产品个数", countProduct);
            resultMap.put("项目类别-项目个数", countProject);
            resultMap.put("项目类别-委托开发个数", countContract);
            BigDecimal costDecimal = BigDecimal.valueOf(totalCost);
            resultMap.put("预估使用成本总和", costDecimal.toPlainString());

            resultMap.put("2025年6月预估使用成本", totalCostJune);

            return AjaxResult.success("统计成功").put("data", resultMap);


        } catch (SQLException e) {
            e.printStackTrace();
            return error("数据库查询异常: " + e.getMessage());
        }
    }


    private static Statement state() {
        // 数据库连接信息
        String url = "jdbc:mysql://172.16.10.5:3306/yfxn?useSSL=false&serverTimezone=UTC";
        String username = "root";
        String password = "r%RRDKX2u";

        Connection connection = null;
        Statement statement = null;

        // 加载 JDBC 驱动
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        // 建立数据库连接
        try {
            connection = DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        // 创建 Statement 对象
        try {
            statement = connection.createStatement();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return statement;
    }
/*
getavgprojectPerformance方法用来读取每个部门平均的cv和sv
by eely
2025/9/10
 */

    @GetMapping("/GetavgprojectPerformance")
    @ResponseBody
    public AjaxResult getavgprojectPerformance() {
        try (Statement statement = state()) {
             class avgprojectcvsv {

                private double cv;
                private double sv;

                // 无参构造（Jackson 反序列化需要）
                public avgprojectcvsv() {}

                // 全参构造（可选）
                public avgprojectcvsv( double cv, double sv) {

                    this.cv = cv;
                    this.sv = sv;
                }

                public double getCv() { return cv; }
                public void setCv(double cv) { this.cv = cv; }

                public double getSv() { return sv; }
                public void setSv(double sv) { this.sv = sv; }
            }
            Map<String, avgprojectcvsv> ResultMap = new LinkedHashMap<>();
            String sql = "SELECT " +  // SELECT 后加空格
                    "xmgsbm As name, " +  // 列后加空格
                    "AVG(cv) AS avg_cv, " +  // 列后加空格
                    "AVG(sv) AS avg_sv " +  // 最后一列后加空格（避免与 FROM 连接）
                    "FROM xmxxmx " +  // FROM 前加空格
                    "GROUP BY xmgsbm";  // GROUP BY 前加空格
            try (ResultSet resultSet = statement.executeQuery(sql)) {
                while (resultSet.next()) {
                    String name = resultSet.getString("name");
                    double cv = resultSet.getDouble("avg_cv");
                    double sv = resultSet.getDouble("avg_sv");
                    avgprojectcvsv result=new avgprojectcvsv();
                    result.cv = cv;
                    result.sv = sv;
                    ResultMap.put(name, result);
                }
                return AjaxResult.success("统计成功").put("data", ResultMap);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return error("数据库查询异常: " + e.getMessage());
        }
    }
    /*
       此方法用来获取所有项目的云id和cv，sv
       by eely
       2025/9/10
     */
    @GetMapping("/GetallCorcvsv")
    @ResponseBody
    public AjaxResult getallCorcvsv() {
        class Result {
            private int code;
            private double cv;
            private double sv;
            public Result() {}
            public Result(int code, double cv, double sv) {
                this.code = code;
                this.cv = cv;
                this.sv = sv;
            }

            public int getCode() { return code; }
            public void setCode(int code) { this.code = code; }

            public double getCv() { return cv; }
            public void setCv(double cv) { this.cv = cv; }

            public double getSv() { return sv; }
            public void setSv(double sv) { this.sv = sv; }
        }
        /*
        创建容器存储结果
         */
        List<Result> resultList = new ArrayList<>();
        try(Statement state= state()){
            String sql="SELECT "+"yfyxmid As code, "+"cv As cv, "+"sv As sv "+"FROM xmxxmx "+"where cv>=0 AND sv>=0";
            try(ResultSet resultSet=state.executeQuery(sql)){
                while(resultSet.next()){
                 int code=resultSet.getInt("code");
                 double cv=resultSet.getDouble("cv");
                 double sv=resultSet.getDouble("sv");
                 Result result=new Result(code,cv,sv);;
                 resultList.add(result);

                }
            }
            return AjaxResult.success("所以项目进度统计成功").put("data", resultList);
        }
        catch(SQLException e){
            e.printStackTrace();
            return error("数据库查询异常: " + e.getMessage());
        }
    }
    @GetMapping("/GetallInccvsv")
    @ResponseBody
    public AjaxResult getallInccvsv() {
        class Result {
            private int code;
            private double cv;
            private double sv;
            public Result() {}
            public Result(int code, double cv, double sv) {
                this.code = code;
                this.cv = cv;
                this.sv = sv;
            }

            public int getCode() { return code; }
            public void setCode(int code) { this.code = code; }

            public double getCv() { return cv; }
            public void setCv(double cv) { this.cv = cv; }

            public double getSv() { return sv; }
            public void setSv(double sv) { this.sv = sv; }
        }
        /*
        创建容器存储结果
         */
        List<Result> resultList = new ArrayList<>();
        try(Statement state= state()){
            String sql="SELECT "+"yfyxmid As code, "+"cv As cv, "+"sv As sv "+"FROM xmxxmx "+"where cv<0 or sv<0";
            try(ResultSet resultSet=state.executeQuery(sql)){
                while(resultSet.next()){
                    int code=resultSet.getInt("code");
                    double cv=resultSet.getDouble("cv");
                    double sv=resultSet.getDouble("sv");
                    Result result=new Result(code,cv,sv);;
                    resultList.add(result);

                }
            }
            return AjaxResult.success("所以项目进度统计成功").put("data", resultList);
        }
        catch(SQLException e){
            e.printStackTrace();
            return error("数据库查询异常: " + e.getMessage());
        }
    }
}


