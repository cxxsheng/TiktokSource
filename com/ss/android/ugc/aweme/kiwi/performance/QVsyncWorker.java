package com.ss.android.ugc.aweme.kiwi.performance;

import android.os.Build;
import android.view.Choreographer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.extension.DisposalAction;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;

/* loaded from: classes46.dex */
public final class QVsyncWorker {
    public static final int LIZIZ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final QVsyncWorker LIZ = new QVsyncWorker();
    public static volatile boolean LIZJ = true;

    static {
        LIZIZ = 4;
        if (Build.VERSION.SDK_INT <= 28) {
            LIZIZ = 3;
        } else {
            LIZIZ = 4;
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS347S0000000_49.get$arr$(135));
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS347S0000000_49.get$arr$(136));
        LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS347S0000000_49.get$arr$(138));
        new DisposalAction(AFLambdaS347S0000000_49.get$arr$(137));
    }

    public static boolean LIZIZ(Choreographer choreographer, Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (LIZJ) {
            Lazy lazy = LJFF;
            if (lazy.getValue() != null) {
                try {
                    Method method = (Method) lazy.getValue();
                    if (method != null) {
                        method.invoke(choreographer, Integer.valueOf(LIZIZ), obj, obj2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kiw.pe.qvs", "remcom11int1", "java/lang/Exception", ProfileManager.VERSION);
                    LIZJ = false;
                }
                return LIZJ;
            }
        }
        return false;
    }

    public static boolean LIZ(Choreographer choreographer, Object obj, Object obj2, long j) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (LIZJ) {
            Lazy lazy = LJ;
            if (lazy.getValue() != null) {
                try {
                    Method method = (Method) lazy.getValue();
                    if (method != null) {
                        method.invoke(choreographer, Integer.valueOf(LIZIZ), obj, obj2, Long.valueOf(j));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kiw.pe.qvs", "pocal1del9int1", "java/lang/Exception", ProfileManager.VERSION);
                    LIZJ = false;
                }
                return LIZJ;
            }
        }
        return false;
    }
}
