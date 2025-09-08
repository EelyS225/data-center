package org.dromara.bi.domain;

import lombok.Data;

/**
 * 项目进度绩效指标实体类
 * @author LiDa
 * @date 2025/1/27
 */
@Data
public class ProjectPerformance {
    // 开发进度 = （工作项完成率/计划进度）x 100%
    private Double devProgressRatio;
    
    // 成本进度 = (ΣEV/ΣAC) x 100%
    private Double costProgressPercent;
    
    // 开发进度超前判断 = (ΣEV-ΣPV)/ΣPV x 100%
    private Double scheduleVariancePercent;
    
    // 成本节支判断 = (ΣEV-ΣAC)/ΣEV x 100%
    private Double costVariancePercent;
    
    // 带百分号的字符串字段

    //开发进度的百分比展示
    private String devProgressRatioStr;
    //成本进度的百分比展示
    private String costProgressPercentStr;
    //开发进度超前的百分比展示，正值代表超前%多少，负值代表滞后%多少
    private String scheduleVariancePercentStr;
    //成本节支判断的百分比展示，正值代表节支&多少，负值代表超支%多少
    private String costVariancePercentStr;
} 