package com.ss.android.ugc.aweme.mapping;

import X.InterfaceC962540b2v;
import java.util.Map;

/* loaded from: classes19.dex */
public class TaskDelegateMappingsManager implements InterfaceC962540b2v {
    @Override // X.InterfaceC962540b2v
    public void getDefaultDelegates(Map<String, String> map) {
        map.put("2023_spring_pineapple", "com.ss.android.ugc.aweme.specact.pendant.manager.PendantTaskFloatManager");
        map.put("dylite_video_task", "com.ss.android.ugc.pendant_base.dylite_video_task.DyliteVideoTaskViewDelegate");
        map.put("pendant_task", "com.ss.android.ugc.pendant.atom.impl.task.PendantTaskDelegate");
        map.put("test", "com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.TestDelegate");
        map.put("welfare_sunlight", "com.ss.android.ugc.aweme.welfare.WelfareSunlightViewDelegate");
    }

    public int getMapSize() {
        return 5;
    }
}
