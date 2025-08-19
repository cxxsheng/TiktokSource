package com.ss.android.ugc.aweme.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.experiment.ABGsonParcelOptAB;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ABParcelWrapperManager {
    public static final byte[] LIZ = new byte[0];
    public static final ConcurrentHashMap<String, Object> LIZIZ = new ConcurrentHashMap<>(10);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(685));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(989));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(990));

    public static final Keva LIZIZ() {
        Object value = LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @JvmStatic
    public static final String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_default");
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final Object LIZ(Class abClazz, Class valueClazz, Object obj, boolean z) {
        byte[] bytes;
        boolean z2;
        Intrinsics.checkNotNullParameter(abClazz, "abClazz");
        Intrinsics.checkNotNullParameter(valueClazz, "valueClazz");
        if (!ABGsonParcelOptAB.LIZ()) {
            return null;
        }
        String name = valueClazz.getName();
        if (z) {
            ConcurrentHashMap<String, Object> concurrentHashMap = LIZIZ;
            if (concurrentHashMap.containsKey(name)) {
                return concurrentHashMap.get(name);
            }
        }
        Lazy lazy = LIZLLL;
        Keva keva = (Keva) lazy.getValue();
        byte[] bArr = LIZ;
        if (keva != null) {
            bytes = keva.getBytes(name, bArr);
        } else {
            bytes = null;
        }
        boolean z3 = false;
        if (bytes != null) {
            if (bytes.length == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 && bytes != bArr) {
                try {
                    Object objUnparcel = AutoParcelManager.getInstance().unparcel(bytes, valueClazz);
                    if (objUnparcel != null) {
                        Class<?> cls = objUnparcel.getClass();
                        if (Intrinsics.areEqual(cls, valueClazz)) {
                            if (z) {
                                LIZIZ.put(name, objUnparcel);
                            }
                            return objUnparcel;
                        }
                        EnsureManager.ensureNotReachHere(new RuntimeException("key=" + name + ", ValueClazz=" + cls));
                        return null;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.abp1", "gva", "java/lang/Throwable", ProfileManager.VERSION);
                    if ((((Number) ABGsonParcelOptAB.LIZ.getValue()).intValue() & 2) > 0) {
                        z3 = true;
                    }
                    if (z3) {
                        if (th.getCause() != null) {
                            EnsureManager.ensureNotReachHere(th.getCause());
                        } else {
                            EnsureManager.ensureNotReachHere(th);
                            return null;
                        }
                    }
                }
                return null;
            }
        }
        Keva keva2 = (Keva) lazy.getValue();
        if (keva2 != null && true == keva2.getBoolean(LIZJ(name), false)) {
            z3 = true;
        }
        if (!z3) {
            return null;
        }
        return obj;
    }
}
