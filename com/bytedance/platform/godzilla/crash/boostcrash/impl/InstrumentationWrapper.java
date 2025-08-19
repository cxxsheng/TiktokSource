package com.bytedance.platform.godzilla.crash.boostcrash.impl;

import X.C02TG;
import X.C0IHH;
import android.app.Instrumentation;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.platform.godzilla.common.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class InstrumentationWrapper extends Instrumentation {
    public static List<C0IHH> sExceptionCatchers = new ArrayList();
    public static boolean sIsFixed;

    public static void startFix() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (sIsFixed) {
            return;
        }
        try {
            Object objLIZ = C02TG.LIZ();
            Field declaredField = objLIZ.getClass().getDeclaredField("mInstrumentation");
            declaredField.setAccessible(true);
            if (declaredField.get(objLIZ) instanceof InstrumentationWrapper) {
                return;
            }
            declaredField.set(objLIZ, new InstrumentationWrapper());
            Logger.LIZIZ(Logger.Level.DEBUG);
            sIsFixed = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pla.god.cr.boostcrash.im.InstrumentationWrapper", "startFix", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            Logger.LIZIZ(Logger.Level.DEBUG);
        }
    }

    public static void unRegisterExceptionCatcher(C0IHH c0ihh) {
        if (Logger.LIZIZ && Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            throw new RuntimeException("unRegister only in UI thread.");
        }
        if (c0ihh == null) {
            return;
        }
        sExceptionCatchers.remove(c0ihh);
    }

    public static void registerExceptionCatcher(C0IHH c0ihh) {
        if (Logger.LIZIZ && Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            throw new RuntimeException("register only in UI thread.");
        }
        if (c0ihh != null) {
            c0ihh.registerCondition();
            if (!sExceptionCatchers.contains(c0ihh)) {
                sExceptionCatchers.add(c0ihh);
            }
        }
    }

    @Override // android.app.Instrumentation
    public boolean onException(Object obj, Throwable th) {
        Iterator<C0IHH> it = sExceptionCatchers.iterator();
        while (it.hasNext()) {
            if (it.next().LIZ(obj, th)) {
                return true;
            }
        }
        return super.onException(obj, th);
    }
}
