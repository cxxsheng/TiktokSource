package com.bytedance.reparo.core;

import X.C2331381G7p;
import X.C2331391G7q;
import X.C638502Ui;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes47.dex */
public final class ClassModifier {
    public static final Field LIZ;
    public static final Field LIZIZ;
    public static final Field LIZJ;
    public static final int LIZLLL;

    public static class ClassVerifingException extends Exception {
        public ClassVerifingException() {
        }

        public ClassVerifingException(String str) {
            super(str);
        }

        public ClassVerifingException(Throwable th) {
            super(th);
        }

        public ClassVerifingException(String str, Throwable th) {
            super(str, th);
        }
    }

    static {
        try {
            Field declaredField = Class.class.getDeclaredField("classLoader");
            LIZ = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = Class.class.getDeclaredField("accessFlags");
            LIZIZ = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = Class.class.getDeclaredField("status");
            LIZJ = declaredField3;
            declaredField3.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.reparo.core.WandTrick");
            LIZLLL = ((Integer) declaredField3.get(WandTrick.class)).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.reparo.co.ClassModifier", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZJ(Class<?> cls) {
        if (Build.VERSION.SDK_INT >= 26) {
            return;
        }
        for (Method method : C638502Ui.LJFF(cls).LIZIZ) {
            WandTrick.LIZLLL().changeMethodProtectedToPublic(method);
        }
    }

    public static void LIZ(Class cls) {
        if (cls == null) {
            return;
        }
        Field field = LIZIZ;
        int iIntValue = ((Integer) field.get(cls)).intValue();
        if ((iIntValue & 1) == 0) {
            int i = (iIntValue & (-8)) | 1;
            synchronized (cls) {
                field.set(cls, Integer.valueOf(i));
            }
        }
    }

    public static void LIZLLL(Class cls) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        int i = LIZIZ.getInt(cls);
        if ((i & 524288) == 0) {
            WandTrick.LIZLLL().changeClinitToPreverified(cls);
            for (Method method : C638502Ui.LJFF(cls).LIZIZ) {
                WandTrick.LIZLLL().changeMethodToPreverified(method);
            }
            for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
                WandTrick.LIZLLL().changeMethodToPreverified(constructor);
            }
            LIZIZ.set(cls, Integer.valueOf(i | 524288));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ensurePreverifiedMethods:");
            sb.append(cls.getName());
            C2331391G7q.LIZ(StringBuilderCache.release(sb));
        }
    }

    public static void LIZIZ(Class cls, boolean z) {
        int i;
        int i2;
        if (Build.VERSION.SDK_INT >= 26) {
            return;
        }
        int i3 = LIZLLL;
        if (!z) {
            i3 -= 2;
            i = i3 - 3;
            i2 = i3 - 1;
        } else {
            i = 0;
            i2 = 0;
        }
        synchronized (cls) {
            Field field = LIZJ;
            int iIntValue = ((Integer) field.get(cls)).intValue();
            if (z || (iIntValue != i && iIntValue != i2)) {
                if (i3 > iIntValue) {
                    field.set(cls, Integer.valueOf(i3));
                    LIZLLL(cls);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("status bumped to ");
                    sb.append(i3);
                    sb.append(", class: ");
                    sb.append(cls.getName());
                    C2331381G7p.LJ("hotfix", StringBuilderCache.release(sb));
                }
            } else {
                throw new ClassVerifingException();
            }
        }
    }
}
