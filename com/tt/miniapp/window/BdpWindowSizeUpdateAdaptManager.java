package com.tt.miniapp.window;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.hostimpl.ui.control.IWindowSizeController;
import com.bytedance.bdp.serviceapi.hostimpl.ui.listener.OnWindowSizeChangeListener;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpWindowSizeConfig;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpWindowSizeUpdate;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.tt.miniapp.window.controller.BdpWindowSizeController;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BdpWindowSizeUpdateAdaptManager {
    public static final BdpWindowSizeUpdateAdaptManager INSTANCE = new BdpWindowSizeUpdateAdaptManager();
    public static IWindowSizeController windowSizeController = BdpWindowSizeController.INSTANCE;

    public final void removeWindowSizeChangeListener(Observer<BdpWindowSizeUpdate> observer) {
        if (observer == null) {
            return;
        }
        windowSizeController.removeWindowSizeChangeListener(observer);
    }

    public final Observer<BdpWindowSizeUpdate> addWindowSizeChangeListener(OnWindowSizeChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return addWindowSizeChangeListener(null, null, 3, true, listener);
    }

    public final Observer<BdpWindowSizeUpdate> addWindowSizeChangeListener(View view, OnWindowSizeChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return addWindowSizeChangeListener(view, null, 3, true, listener);
    }

    private final Observer<BdpWindowSizeUpdate> addWindowSizeChangeListener(BdpWindowSizeConfig bdpWindowSizeConfig, boolean z, OnWindowSizeChangeListener onWindowSizeChangeListener) {
        return windowSizeController.addWindowSizeChangeListener(bdpWindowSizeConfig, z, onWindowSizeChangeListener);
    }

    public final Observer<BdpWindowSizeUpdate> addWindowSizeChangeListener(View view, Activity activity, OnWindowSizeChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return addWindowSizeChangeListener(view, activity, 3, true, listener);
    }

    public final Observer<BdpWindowSizeUpdate> addWindowSizeChangeListener(View view, Activity activity, int i, OnWindowSizeChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return addWindowSizeChangeListener(view, activity, i, true, listener);
    }

    public final Observer<BdpWindowSizeUpdate> addWindowSizeChangeListener(View view, Activity activity, int i, boolean z, OnWindowSizeChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (view == null) {
            if (activity == null) {
                BdpLogger.e("WindowAdaptManager", "view and activity can not be null at the same time");
                return null;
            }
            Window window = activity.getWindow();
            if (window == null || (view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null) {
                BdpLogger.e("WindowAdaptManager", "view is null");
                return null;
            }
        }
        BdpWindowSizeConfig bdpWindowSizeConfig = new BdpWindowSizeConfig(view);
        bdpWindowSizeConfig.setOrientation(i);
        return addWindowSizeChangeListener(bdpWindowSizeConfig, z, listener);
    }
}
