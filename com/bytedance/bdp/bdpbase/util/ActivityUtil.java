package com.bytedance.bdp.bdpbase.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes30.dex */
public class ActivityUtil {
    public static Activity getActivityIfNecessary(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return getActivityIfNecessary(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static boolean isFullScreen(Activity activity) {
        if ((activity.getWindow().getAttributes().flags & 1024) == 1024) {
            return true;
        }
        return false;
    }

    public static void setFullScreen(Activity activity) {
        if (activity != null && !isFullScreen(activity)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), 2822);
        }
    }

    public static void onActivityExit(Activity activity, int i) {
        if (activity != null) {
            activity.overridePendingTransition(R.anim.microapp_i_loading_scale_in, R.anim.microapp_i_loading_slide_out_left);
        }
    }

    public static void onActivityIn(Activity activity, int i) {
        if (activity != null) {
            activity.overridePendingTransition(R.anim.microapp_i_loading_slide_in_right, R.anim.microapp_i_loading_scale_out);
        }
    }

    public static void startActivityWithResultCallback(Activity activity, Intent intent, BdpActivityResultRequest.Callback callback) {
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            if (callback != null) {
                callback.onActivityResult(-1, -2, null);
                return;
            }
            return;
        }
        new BdpActivityResultRequest(activity).startForResult(intent, callback);
    }
}
