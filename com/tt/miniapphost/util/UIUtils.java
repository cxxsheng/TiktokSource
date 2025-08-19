package com.tt.miniapphost.util;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.launch.MiniAppLaunchConfig;

/* loaded from: classes4.dex */
public class UIUtils {
    public static boolean visibilityValid(int i) {
        return i == 0 || i == 8 || i == 4;
    }

    public static int getSlideInAnimation() {
        if (isRTL()) {
            return R.anim.microapp_i_slide_in_left_rtl;
        }
        return R.anim.microapp_i_slide_in_right;
    }

    public static int getSlideOutAnimation() {
        if (isRTL()) {
            return R.anim.microapp_i_slide_out_left_rtl;
        }
        return R.anim.microapp_i_slide_out_right;
    }

    public static boolean isRTL() {
        return LocaleManager.getInst().isRTL();
    }

    public static void setProperLayoutDirection(View view) {
        if (isRTL()) {
            view.setLayoutDirection(1);
        } else {
            view.setLayoutDirection(0);
        }
    }

    public static boolean isRTL(Context context) {
        if (context == null || ResUtils.getResources().getConfiguration().getLayoutDirection() != 1) {
            return false;
        }
        return true;
    }

    public static void removeParentView(View view) {
        if (view == null) {
            return;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.uti.UIUtils", "removeParentView", "java/lang/Exception", ProfileManager.VERSION);
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("UIUtils", e);
            }
        }
    }

    public static final boolean setViewVisibility(View view, int i) {
        if (view != null && view.getVisibility() != i && visibilityValid(i)) {
            view.setVisibility(i);
            return true;
        }
        return false;
    }

    public static void setActivityOrientation(MiniAppLaunchConfig miniAppLaunchConfig, Activity activity, int i) {
        if (miniAppLaunchConfig != null && miniAppLaunchConfig.isLaunchWithFloatStyle()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, i);
    }
}
