package com.ss.android.ugc.aweme.shortvideo.monitor;

import X.C953170ano;
import Y.AContinuationS91S1100000_12;
import bolts.Task;
import bytekn.foundation.logger.Log;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

@ABKey("enable_creative_mob_pause")
/* loaded from: classes16.dex */
public final class CreativePausableMob {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(982));

    public static final C953170ano LIZ() {
        return (C953170ano) LIZ.getValue();
    }

    public static void LIZJ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C953170ano c953170anoLIZ = LIZ();
        if (c953170anoLIZ != null) {
            Log log = Log.INSTANCE;
            String str = c953170anoLIZ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pause scene:");
            sb.append(scene);
            log.d(str, StringBuilderCache.release(sb));
            ReentrantLock reentrantLock = c953170anoLIZ.LJ;
            reentrantLock.lock();
            try {
                if (!c953170anoLIZ.LIZIZ) {
                    c953170anoLIZ.LIZIZ = true;
                    reentrantLock.unlock();
                    Task.delay(5000L).continueWith(new AContinuationS91S1100000_12(c953170anoLIZ, scene, 0), Task.BACKGROUND_EXECUTOR);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public static void LIZIZ(String name, Map map) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(map, "map");
        if (LIZ() != null) {
            C953170ano c953170anoLIZ = LIZ();
            if (c953170anoLIZ != null) {
                c953170anoLIZ.LIZ(name, map, null);
                return;
            }
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(name, (Map<String, String>) map, "com.ss.android.ugc.aweme.shortvideo.monitor.CreativePausableMob", "com.ss.android.ugc.aweme.shortvideo.monitor.CreativePausableMob", "mob", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
