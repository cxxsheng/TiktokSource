package com.ss.android.ugc.aweme.experiment;

import X.C685202f9;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("block_relief_strategy_kita")
/* loaded from: classes.dex */
public final class KitaBlockReliefExp {

    @Group(isDefault = true, value = "default")
    public static final C685202f9 LIZ = new C685202f9();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((KitaBlockReliefExp$config$2) new Function0<C685202f9>() { // from class: com.ss.android.ugc.aweme.experiment.KitaBlockReliefExp$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C685202f9 invoke() {
            ABManager aBManager = ABManager.getInstance();
            C685202f9 c685202f9 = KitaBlockReliefExp.LIZ;
            C685202f9 c685202f92 = (C685202f9) aBManager.getValueSafely(true, "block_relief_strategy_kita", 31744, C685202f9.class, c685202f9);
            if (c685202f92 == null) {
                C685202f9 c685202f93 = KitaBlockReliefExp.LIZ;
                return c685202f9;
            }
            return c685202f92;
        }
    });
}
