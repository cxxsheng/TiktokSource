package com.bytedance.ug.sdk.luckydog.api.stage;

import java.util.ArrayList;

/* loaded from: classes37.dex */
public interface IActivityStatusListener {
    void LIZ(ArrayList<ActivityStageBean> arrayList);

    void onActivityBlock(ActivityStageBean activityStageBean);

    void onActivityEnd(ActivityStageBean activityStageBean);

    void onActivityStart(ActivityStageBean activityStageBean, long j);
}
