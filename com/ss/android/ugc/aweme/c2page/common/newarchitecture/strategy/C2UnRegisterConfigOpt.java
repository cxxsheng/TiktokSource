package com.ss.android.ugc.aweme.c2page.common.newarchitecture.strategy;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("c2_unregister_config_opt")
/* loaded from: classes.dex */
public final class C2UnRegisterConfigOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((C2UnRegisterConfigOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.c2page.common.newarchitecture.strategy.C2UnRegisterConfigOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_unregister_config_opt", 31744, 0));
        }
    });
}
