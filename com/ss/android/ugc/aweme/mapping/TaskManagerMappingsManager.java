package com.ss.android.ugc.aweme.mapping;

import X.InterfaceC962550b2w;
import java.util.Map;

/* loaded from: classes19.dex */
public class TaskManagerMappingsManager implements InterfaceC962550b2w {
    @Override // X.InterfaceC962550b2w
    public void getDefaultManagers(Map<String, String> map) {
        map.put("default_true", "com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.DefaultTrueRuleManager");
        map.put("dylite_video_task", "com.ss.android.ugc.pendant_base.dylite_video_task.DyliteVideoTaskRuleManager");
        map.put("neo", "com.ss.android.ugc.aweme.task.test.NeoTestMatchRuleManager");
        map.put("video_hall", "com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl");
        map.put("welfare_spring_activity", "com.ss.android.ugc.aweme.task.commontask.videotask.rule.evade.VideoTaskEvadeRuleManagerForGroot");
    }

    public int getMapSize() {
        return 5;
    }
}
