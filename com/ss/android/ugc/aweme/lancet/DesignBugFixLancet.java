package com.ss.android.ugc.aweme.lancet;

import X.C826250WMq;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class DesignBugFixLancet {
    public float getYVelocity() {
        try {
            return ((Float) Origin.call()).floatValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.des3", "gyvel", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0.0f;
        }
    }

    public void show() {
        if (Build.VERSION.SDK_INT == 25) {
            C826250WMq.LIZ((Toast) This.get());
        }
        Origin.callVoid();
    }

    public void onStart() {
        try {
            Origin.callVoid();
        } catch (WindowManager.BadTokenException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.des3", "ost", "android/view/WindowManager$BadTokenException", ProfileManager.VERSION);
        } catch (IllegalStateException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.la.des3", "ost", "java/lang/IllegalStateException", ProfileManager.VERSION);
            ALog.e("DialogFragment onStart", This.get().getClass().getName());
            throw e2;
        }
    }

    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        try {
            return ((Boolean) Origin.call()).booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.des3", "otoe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static void setStateListAnimatorFromAttrs(View view, AttributeSet attributeSet, int i, int i2) {
        try {
            Origin.callVoid();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.des3", "sesta1liani3fatt6", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
