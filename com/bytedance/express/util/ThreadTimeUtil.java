package com.bytedance.express.util;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class ThreadTimeUtil {
    public static final ThreadTimeUtil LIZJ = new ThreadTimeUtil();
    public static final Class<SystemClock> LIZ = SystemClock.class;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(20));

    private final Method getMethod() {
        return (Method) LIZIZ.getValue();
    }

    @JvmStatic
    public static final long currentThreadTimeMicro() {
        Object objInvoke;
        long jLongValue = 0;
        try {
            Method method = LIZJ.getMethod();
            Object obj = null;
            if (method != null) {
                objInvoke = method.invoke(null, new Object[0]);
            } else {
                objInvoke = null;
            }
            if (objInvoke instanceof Long) {
                obj = objInvoke;
            }
            Long l = (Long) obj;
            if (l == null) {
                return 0L;
            }
            jLongValue = l.longValue();
            return jLongValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.express.uti.ThreadTimeUtil", "currentThreadTimeMicro", "java/lang/Throwable", ProfileManager.VERSION);
            return jLongValue;
        }
    }
}
