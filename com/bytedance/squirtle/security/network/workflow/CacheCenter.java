package com.bytedance.squirtle.security.network.workflow;

import X.InterfaceC1241000iI3;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class CacheCenter {
    public static final CacheCenter LIZLLL = new CacheCenter();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(274));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(275));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(276));

    public final synchronized void LIZJ() {
        Lazy lazy = LIZJ;
        if (((InterfaceC1241000iI3) lazy.getValue()).size() > ((Number) LIZ.getValue()).intValue()) {
            ((InterfaceC1241000iI3) lazy.getValue()).clear();
        }
    }

    public final synchronized void LIZ(String str) {
        if (str != null) {
            if (str.length() != 0) {
                ((InterfaceC1241000iI3) LIZJ.getValue()).putLong(str, System.currentTimeMillis() / 1000);
            }
        }
    }

    public final synchronized boolean LIZIZ(String str) {
        boolean z = true;
        if (str != null) {
            if (str.length() != 0) {
                Lazy lazy = LIZJ;
                if (((InterfaceC1241000iI3) lazy.getValue()).getLong(str, Long.MAX_VALUE) - (System.currentTimeMillis() / 1000) >= ((Number) LIZIZ.getValue()).longValue()) {
                    z = false;
                    ((InterfaceC1241000iI3) lazy.getValue()).remove(str);
                }
                return z;
            }
        }
        return false;
    }
}
