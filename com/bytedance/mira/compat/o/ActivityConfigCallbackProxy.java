package com.bytedance.mira.compat.o;

import android.content.res.Configuration;
import android.view.ViewRootImpl;
import com.bytedance.mira.core.MiraResourcesManager;

/* loaded from: classes3.dex */
public class ActivityConfigCallbackProxy implements ViewRootImpl.ActivityConfigCallback {
    public ViewRootImpl.ActivityConfigCallback mOriginCallback;

    public ActivityConfigCallbackProxy(ViewRootImpl.ActivityConfigCallback activityConfigCallback) {
        this.mOriginCallback = activityConfigCallback;
    }

    public void onConfigurationChanged(Configuration configuration, int i) {
        MiraResourcesManager miraResourcesManagerLJ = MiraResourcesManager.LJ();
        MiraResourcesManager.LJ().getClass();
        miraResourcesManagerLJ.LJIJ(configuration, MiraResourcesManager.LIZJ().getDisplayMetrics());
        ViewRootImpl.ActivityConfigCallback activityConfigCallback = this.mOriginCallback;
        if (activityConfigCallback != null) {
            activityConfigCallback.onConfigurationChanged(configuration, i);
        }
    }
}
