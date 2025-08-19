package com.bytedance.timon.network.downgrade;

import com.bytedance.timon.network.api.NetworkComplianceBusinessService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.random.Random;

/* loaded from: classes21.dex */
public final class DowngradeKeyManager {
    public static long LIZ;
    public static long LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(306));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(307));

    public static long LIZ() {
        Lazy lazy = LIZJ;
        long j = ((NetworkComplianceBusinessService) lazy.getValue()).getStore().getLong("timon_rdid", 0L);
        LIZIZ = j;
        if (j == 0) {
            LIZIZ = Math.abs(((Random) LIZLLL.getValue()).nextLong());
            ((NetworkComplianceBusinessService) lazy.getValue()).getStore().putLong("timon_rdid", LIZIZ);
        }
        return LIZIZ;
    }

    public static long LIZIZ() {
        Lazy lazy = LIZJ;
        long j = ((NetworkComplianceBusinessService) lazy.getValue()).getStore().getLong("timon_sd_key", 0L);
        LIZ = j;
        if (j == 0) {
            LIZ = Math.abs(((Random) LIZLLL.getValue()).nextLong());
            ((NetworkComplianceBusinessService) lazy.getValue()).getStore().putLong("timon_sd_key", LIZ);
        }
        return LIZ;
    }
}
