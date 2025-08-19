package com.ss.android.ugc.aweme.experiment;

import X.C2319031FjG;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("gson_cache_opt")
/* loaded from: classes.dex */
public final class GsonReflectiveCacheOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((GsonReflectiveCacheOptAB$isOpenOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.GsonReflectiveCacheOptAB$isOpenOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (!C2319031FjG.LJ()) {
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("keva_fast_binder_repo", 1);
                Lazy lazy = GsonReflectiveCacheOptAB.LIZ;
                z = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.getBoolean("GSON_CACHE_OPT_AB", false);
            }
            return Boolean.valueOf(z);
        }
    });
}
