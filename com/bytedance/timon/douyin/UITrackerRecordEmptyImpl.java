package com.bytedance.timon.douyin;

import android.app.Activity;
import android.view.View;
import com.bytedance.timon_monitor_api.pipeline.UIActionData;

/* loaded from: classes21.dex */
public final class UITrackerRecordEmptyImpl implements IUITrackerRecordService {
    @Override // com.bytedance.timon.douyin.IUITrackerRecordService
    public final boolean getStatusData(UIActionData uIActionData) {
        return false;
    }

    @Override // com.bytedance.timon.douyin.IUITrackerRecordService
    public final void initCache(String str) {
    }

    @Override // com.bytedance.timon.douyin.IUITrackerRecordService
    public final void record(UIActionData uIActionData) {
    }

    @Override // com.bytedance.timon.douyin.IUITrackerRecordService
    public final void record(UIActionData uIActionData, Activity activity) {
    }

    @Override // com.bytedance.timon.douyin.IUITrackerRecordService
    public final void recordDialogFragment(UIActionData uIActionData) {
    }

    @Override // com.bytedance.timon.douyin.IUITrackerRecordService
    public final void recordViewClick(View view, UIActionData uIActionData) {
    }
}
