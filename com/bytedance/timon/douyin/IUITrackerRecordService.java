package com.bytedance.timon.douyin;

import android.app.Activity;
import android.view.View;
import com.bytedance.timon_monitor_api.pipeline.UIActionData;

/* loaded from: classes21.dex */
public interface IUITrackerRecordService {
    boolean getStatusData(UIActionData uIActionData);

    void initCache(String str);

    void record(UIActionData uIActionData);

    void record(UIActionData uIActionData, Activity activity);

    void recordDialogFragment(UIActionData uIActionData);

    void recordViewClick(View view, UIActionData uIActionData);
}
