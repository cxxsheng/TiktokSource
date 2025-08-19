package com.ss.android.ugc.aweme.homepage.popview;

import X.C2243471Ckg;
import X.C561660Lth;
import X.C965040b6x;
import X.InterfaceC561550LtW;
import X.InterfaceC965050b6y;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

/* loaded from: classes17.dex */
public final class DynamicPopViewConfigManager {
    public static volatile Map<String, C2243471Ckg> LIZIZ;
    public static final Lazy LIZLLL;
    public static final Set<InterfaceC965050b6y> LIZ = Collections.newSetFromMap(new ConcurrentHashMap());
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(585));
        LIZLLL = lazy;
        C561660Lth.LIZIZ.LIZIZ((InterfaceC561550LtW) lazy.getValue());
    }

    public static Map LIZ() {
        Map<String, C2243471Ckg> mapLIZ;
        if (LIZIZ != null) {
            return LIZIZ;
        }
        AtomicBoolean atomicBoolean = LIZJ;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (!atomicBoolean.get()) {
                    C965040b6x c965040b6x = (C965040b6x) C561660Lth.LIZIZ.LIZLLL("message_reach_config");
                    if (c965040b6x != null) {
                        mapLIZ = c965040b6x.LIZ();
                    } else {
                        mapLIZ = null;
                    }
                    if (mapLIZ != null) {
                        LIZIZ = mapLIZ;
                    }
                    atomicBoolean.set(true);
                }
            }
        }
        return LIZIZ;
    }
}
