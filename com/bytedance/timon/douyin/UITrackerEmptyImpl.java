package com.bytedance.timon.douyin;

import X.InterfaceC1248840iUh;
import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.timon_monitor_api.pipeline.JSBInfoData;

/* loaded from: classes21.dex */
public final class UITrackerEmptyImpl implements IUITrackerService {
    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void beginViewClick(View view, String str) {
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void collectJSBInfo(String str, String str2, String str3, String str4) {
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void collectMiniAppJSBInfo(String str, String str2, String str3, String str4, String str5) {
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final boolean enableClickHook() {
        return false;
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final boolean enableJsbHook() {
        return false;
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final boolean enableLocaltestCheck() {
        return false;
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void endViewClick() {
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final JSBInfoData getJSBInfo() {
        return null;
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void removeJSBInfo() {
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void reportUIActionEvent(Activity activity, String str) {
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void reportUIActionEvent(Dialog dialog, String str) {
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void reportUIActionEvent(Fragment fragment, String str) {
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void setPageUrlGetter(InterfaceC1248840iUh interfaceC1248840iUh) {
    }
}
