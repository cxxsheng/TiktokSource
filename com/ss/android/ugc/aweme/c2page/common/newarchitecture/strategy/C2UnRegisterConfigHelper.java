package com.ss.android.ugc.aweme.c2page.common.newarchitecture.strategy;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class C2UnRegisterConfigHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((C2UnRegisterConfigHelper$configRepo$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.c2page.common.newarchitecture.strategy.C2UnRegisterConfigHelper$configRepo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("c2_unregistered_config", 1);
        }
    });
    public static volatile boolean LIZIZ;
}
