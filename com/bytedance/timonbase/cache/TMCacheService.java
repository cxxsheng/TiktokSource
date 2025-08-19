package com.bytedance.timonbase.cache;

import X.C1243440iLz;
import X.InterfaceC832770Weu;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.timonbase.TMInjection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class TMCacheService {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(355));

    public static InterfaceC832770Weu LIZIZ() {
        return (InterfaceC832770Weu) LIZ.getValue();
    }

    public static C1243440iLz LIZ() {
        String string = LIZIZ().getString("item_config", null);
        if (string == null) {
            return null;
        }
        return (C1243440iLz) GsonProtectorUtils.fromJson(TMInjection.LIZ(), string, C1243440iLz.class);
    }
}
