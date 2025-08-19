package com.bytedance.minigame.merge.appbase.titlebar;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class BdpTitleBarHelper {
    public static final BdpTitleBarHelper INSTANCE = new BdpTitleBarHelper();
    public static BdpCustomUiConfig hostCustomUiConfig;

    public final BdpCustomUiConfig getHostCustomUiConfig() {
        if (hostCustomUiConfig == null) {
            hostCustomUiConfig = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getHostCustomUiConfig();
        }
        return hostCustomUiConfig;
    }

    private final int getOriginTitleBarHeight(Context context) throws Resources.NotFoundException {
        float fDip2Px;
        try {
            fDip2Px = context.getResources().getDimension(R.dimen.__res_0x7f0707c5);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.tit.BdpTitleBarHelper", "getOriginTitleBarHeight", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            fDip2Px = UIUtils.dip2Px(context, 44.0f);
        }
        return (int) fDip2Px;
    }

    private final int getStatusBarHeight(Context context) {
        boolean z;
        if (context.getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        return getStatusBarHeight(context, z);
    }

    public final int getFloatStyleTitleBarHeight(Context context) throws Resources.NotFoundException {
        float fDip2Px;
        try {
            fDip2Px = context.getResources().getDimension(R.dimen.__res_0x7f0707c7);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.tit.BdpTitleBarHelper", "getFloatStyleTitleBarHeight", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            fDip2Px = UIUtils.dip2Px(context, 52.0f);
        }
        return (int) fDip2Px;
    }

    public final int getTitleBarHeight(Context context) {
        return getOriginTitleBarHeight(context) + getStatusBarHeight(context);
    }

    public final void configTitleBarWithOriHeight(final Context context, final View view) {
        if (context != null && view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarHelper.configTitleBarWithOriHeight.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    int floatStyleTitleBarHeight = BdpTitleBarHelper.INSTANCE.getFloatStyleTitleBarHeight(context);
                    if (floatStyleTitleBarHeight != marginLayoutParams.height || marginLayoutParams.topMargin != 0) {
                        marginLayoutParams.height = floatStyleTitleBarHeight;
                        marginLayoutParams.topMargin = 0;
                        view.requestLayout();
                    }
                }
            });
        }
    }

    public final int getTitleBarHeight(Context ctx, boolean z) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return getOriginTitleBarHeight(ctx) + getStatusBarHeight(ctx, z);
    }

    private final int getStatusBarHeight(Context context, boolean z) {
        if (z) {
            return DensityUtil.dip2px(context, 14.0f);
        }
        return DensityUtil.dip2px(context, 0.0f) + DevicesUtil.getStatusBarHeight(context);
    }

    public final boolean isTouchPointInView(View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int measuredWidth = view.getMeasuredWidth() + i;
        int measuredHeight = view.getMeasuredHeight() + i2;
        int rawX = (int) event.getRawX();
        int rawY = (int) event.getRawY();
        if (i2 > rawY || rawY > measuredHeight || rawX < i || rawX > measuredWidth) {
            return false;
        }
        return true;
    }

    public final void configTitleBarWithHeight(final Context context, final View view, final boolean z) {
        if (context != null && view != null) {
            Runnable runnable = new Runnable() { // from class: com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarHelper$configTitleBarWithHeight$relayoutRunnable$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    int floatStyleTitleBarHeight;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (z) {
                        floatStyleTitleBarHeight = BdpTitleBarHelper.INSTANCE.getTitleBarHeight(context);
                    } else {
                        floatStyleTitleBarHeight = BdpTitleBarHelper.INSTANCE.getFloatStyleTitleBarHeight(context);
                    }
                    if (floatStyleTitleBarHeight != marginLayoutParams.height || marginLayoutParams.topMargin != 0) {
                        marginLayoutParams.height = floatStyleTitleBarHeight;
                        marginLayoutParams.topMargin = 0;
                        view.requestLayout();
                    }
                }
            };
            BdpPool.runOnMain(runnable);
            TimonTransmit.android_view_View_post(view, runnable);
        }
    }
}
