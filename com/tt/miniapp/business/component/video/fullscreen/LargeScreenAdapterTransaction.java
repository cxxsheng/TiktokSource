package com.tt.miniapp.business.component.video.fullscreen;

import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity;

/* loaded from: classes4.dex */
public final class LargeScreenAdapterTransaction extends FullScreenTransaction {
    public boolean mAvaliableWidthChange;

    @Override // com.tt.miniapp.business.component.video.fullscreen.FullScreenTransaction
    public void enterFullScreen() {
        WindowAdapterActivity windowAdapterActivity;
        Activity currentActivity = this.mContext.getCurrentActivity();
        if ((currentActivity instanceof WindowAdapterActivity) && (windowAdapterActivity = (WindowAdapterActivity) currentActivity) != null) {
            int screenWidth = DevicesUtil.getScreenWidth(windowAdapterActivity);
            windowAdapterActivity.doPaddingContent(screenWidth, screenWidth);
            windowAdapterActivity.stopAdaptSize(true);
            this.mAvaliableWidthChange = true;
        }
    }

    @Override // com.tt.miniapp.business.component.video.fullscreen.FullScreenTransaction
    public void exitFullScreen() {
        WindowAdapterActivity windowAdapterActivity;
        if (!this.mAvaliableWidthChange) {
            return;
        }
        Activity currentActivity = this.mContext.getCurrentActivity();
        if ((currentActivity instanceof WindowAdapterActivity) && (windowAdapterActivity = (WindowAdapterActivity) currentActivity) != null) {
            windowAdapterActivity.stopAdaptSize(false);
            windowAdapterActivity.doPaddingContentTrigger();
            this.mAvaliableWidthChange = false;
        }
    }

    public LargeScreenAdapterTransaction(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
