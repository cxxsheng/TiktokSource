package com.ss.android.ugc.aweme.utils;

import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StartRecordProcessCache {
    public static long LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(810));
    public static String LIZJ;

    public static Map LIZ() {
        return (Map) LIZIZ.getValue();
    }

    public static Object LIZIZ(Object key, Function0 defaultValue, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (!z) {
            return defaultValue.invoke();
        }
        if (LIZ != 0 && System.currentTimeMillis() - LIZ < PageSessionHandleDelay.DEFAULT) {
            Map mapLIZ = LIZ();
            Object objInvoke = mapLIZ.get(key);
            if (objInvoke == null) {
                objInvoke = defaultValue.invoke();
                mapLIZ.put(key, objInvoke);
            }
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type V of com.ss.android.ugc.aweme.utils.StartRecordProcessCache.getOrPut");
            return objInvoke;
        }
        return defaultValue.invoke();
    }
}
