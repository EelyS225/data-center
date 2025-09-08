package org.dromara.bi.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 项目成果统计实体类
 * @author LiDa
 * @date 2025/1/27
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AchievementSummary {
    private int microTarget;    // 小微目标数量
    private int microDone;      // 小微完成数量
    private int groupDone;      // 集团完成数量
    private String microRate;   // 小微完成率
    private String groupRate;   // 集团完成率
} 