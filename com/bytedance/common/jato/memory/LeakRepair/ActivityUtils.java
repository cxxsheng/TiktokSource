package com.bytedance.common.jato.memory.LeakRepair;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.util.DoubleReflector;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class ActivityUtils {
    public static Class mClzDecorView;
    public static Field mFldDecorView_mContentRoot;

    static {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.policy.DecorView");
            mClzDecorView = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            Field field = DoubleReflector.getField(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "mContentRoot");
            mFldDecorView_mContentRoot = field;
            field.setAccessible(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.LeakRepair.ActivityUtils", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static ViewGroup getActivityRootView(Activity activity) {
        if (activity != null && mFldDecorView_mContentRoot != null && mClzDecorView != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
            if (!mClzDecorView.isInstance(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView)) {
                return null;
            }
            try {
                return (ViewGroup) mFldDecorView_mContentRoot.get(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.LeakRepair.ActivityUtils", "getActivityRootView", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }
}
