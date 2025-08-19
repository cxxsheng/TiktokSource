package com.bytedance.pangle.activity;

import X.C0XNL;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes53.dex */
public final class a implements View.OnClickListener {
    public final Activity a;
    public final String b;
    public final int c;
    public Method d;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NoSuchMethodException, SecurityException {
        ViewEventTracker.onViewClick(view);
        com_bytedance_pangle_activity_a_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final void com_bytedance_pangle_activity_a__onClick$___twin___(View view) throws NoSuchMethodException, SecurityException {
        if (this.d == null) {
            try {
                Method method = this.a.getClass().getMethod(this.b, View.class);
                if (method != null) {
                    this.d = method;
                }
            } catch (NoSuchMethodException unused) {
            }
            throw new IllegalStateException("Could not find method " + this.b + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.c);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.d, this.a, new Object[]{view});
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.act.a", "com_bytedance_pangle_activity_a__onClick$___twin___", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
        } catch (InvocationTargetException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pan24.act.a", "com_bytedance_pangle_activity_a__onClick$___twin___", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            throw new IllegalStateException("Could not execute method for android:onClick", e2);
        }
    }

    public static void com_bytedance_pangle_activity_a_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(a aVar, View view) throws NoSuchMethodException, SecurityException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_pangle_activity_a_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(aVar, view);
        } else {
            OperateMonitor.onClick(view, aVar.getClass().getName());
            com_bytedance_pangle_activity_a_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(aVar, view);
        }
    }

    public static void com_bytedance_pangle_activity_a_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(a aVar, View view) throws NoSuchMethodException, SecurityException {
        String simpleName;
        aVar.com_bytedance_pangle_activity_a__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aVar.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.act.a", "com_bytedance_pangle_activity_a_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public a(Activity activity, int i, String str) {
        this.a = activity;
        this.b = str;
        this.c = i;
    }
}
