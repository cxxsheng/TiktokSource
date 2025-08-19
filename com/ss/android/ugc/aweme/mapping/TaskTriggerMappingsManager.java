package com.ss.android.ugc.aweme.mapping;

import X.InterfaceC962560b2x;
import java.util.Map;

/* loaded from: classes19.dex */
public class TaskTriggerMappingsManager implements InterfaceC962560b2x {
    @Override // X.InterfaceC962560b2x
    public void getDefaultTriggers(Map<String, String> map) {
        map.put("2023_spring_pineapple", "com.ss.android.ugc.aweme.specact.pendant.manager.PendantTaskTrigger");
        map.put("default_true", "com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.DefaultTrueTrigger");
        map.put("dylite_video_task", "com.ss.android.ugc.pendant_base.dylite_video_task.DyliteVideoTaskTrigger");
        map.put("neo", "com.ss.android.ugc.aweme.task.test.NeoTestTrigger");
        map.put("pendant_task", "com.ss.android.ugc.pendant.atom.impl.task.PendantTaskTrigger");
        map.put("video_hall", "com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskTriggerImpl");
        map.put("welfare_sunlight", "com.ss.android.ugc.aweme.welfare.WelfareSunlightViewTrigger");
    }

    public int getMapSize() {
        return 7;
    }
}
