package com.ss.android.ugc.aweme.lancet;

import X.C1280160jJD;
import X.C1280170jJE;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.security.SecureRandom;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes21.dex */
public class NetGetStackInfoLancet {
    public static final Long STARTUP_TIME = Long.valueOf(System.currentTimeMillis());

    public static String getStackTraceToString() {
        try {
            return Log.getStackTraceString(new Throwable("NetGetStackInfoLancet"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.NetGetStackInfoLancet", "getStackTraceToString", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public SsResponse execute() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C1280160jJD c1280160jJD = (C1280160jJD) SettingsManager.getInstance().getValueSafely("net_res_settings_config", C1280160jJD.class, C1280170jJE.LIZ);
        if (System.currentTimeMillis() - STARTUP_TIME.longValue() <= 60000 && c1280160jJD != null && c1280160jJD.LIZ && new SecureRandom().nextInt(100) < c1280160jJD.LIZJ) {
            try {
                Field declaredField = This.get().getClass().getDeclaredField("qssStackInfo");
                declaredField.setAccessible(true);
                declaredField.set(This.get(), getStackTraceToString());
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.NetGetStackInfoLancet", "exe", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            } catch (NoSuchFieldException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.la.NetGetStackInfoLancet", "exe", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            }
        }
        return (SsResponse) Origin.call();
    }

    public void enqueue(Callback<?> callback) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C1280160jJD c1280160jJD = (C1280160jJD) SettingsManager.getInstance().getValueSafely("net_res_settings_config", C1280160jJD.class, C1280170jJE.LIZ);
        if (System.currentTimeMillis() - STARTUP_TIME.longValue() <= 60000 && c1280160jJD != null && c1280160jJD.LIZ && new SecureRandom().nextInt(100) < c1280160jJD.LIZJ) {
            try {
                Field declaredField = This.get().getClass().getDeclaredField("qssStackInfo");
                declaredField.setAccessible(true);
                declaredField.set(This.get(), (ThreadMethodProxy.currentThread().getId() + ";;" + System.currentTimeMillis() + "\n") + getStackTraceToString());
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.NetGetStackInfoLancet", "enq", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            } catch (NoSuchFieldException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.la.NetGetStackInfoLancet", "enq", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            }
        }
        Origin.callVoid();
    }
}
