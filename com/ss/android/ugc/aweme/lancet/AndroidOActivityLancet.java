package com.ss.android.ugc.aweme.lancet;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes3.dex */
public class AndroidOActivityLancet {
    public void onCreate(Bundle bundle) {
        tryFixAndroidOBugForOnCreate((Activity) This.get());
        Origin.callVoid();
    }

    public void setRequestedOrientation(int i) {
        if (Build.VERSION.SDK_INT != 26) {
            Origin.callVoid();
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = ((Context) This.get()).obtainStyledAttributes(new int[]{R.attr.windowIsTranslucent});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        if (!z) {
            Origin.callVoid();
        }
    }

    public static void tryFixAndroidOBugForOnCreate(Activity activity) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(new int[]{R.attr.windowIsTranslucent});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        int iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity);
        typedArrayObtainStyledAttributes.recycle();
        if (z && iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation != -1) {
            try {
                Field declaredField = Activity.class.getDeclaredField("mActivityInfo");
                declaredField.setAccessible(true);
                ((ActivityInfo) declaredField.get(activity)).screenOrientation = -1;
                declaredField.setAccessible(false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.and6", "trfixanobugfooc", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
