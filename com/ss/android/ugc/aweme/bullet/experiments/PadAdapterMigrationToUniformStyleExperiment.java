package com.ss.android.ugc.aweme.bullet.experiments;

import X.C605502Hq;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@ABKey("pad_adapter_migration_to_uniform_style")
/* loaded from: classes.dex */
public final class PadAdapterMigrationToUniformStyleExperiment {

    @Group(isDefault = true, value = "线上")
    public static final C605502Hq LIZ = new C605502Hq(false, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PadAdapterMigrationToUniformStyleExperiment$value$2) new Function0<C605502Hq>() { // from class: com.ss.android.ugc.aweme.bullet.experiments.PadAdapterMigrationToUniformStyleExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C605502Hq invoke() {
            ABManager aBManager = ABManager.getInstance();
            C605502Hq c605502Hq = PadAdapterMigrationToUniformStyleExperiment.LIZ;
            C605502Hq c605502Hq2 = (C605502Hq) aBManager.getValueSafely(true, "pad_adapter_migration_to_uniform_style", 31744, C605502Hq.class, c605502Hq);
            if (c605502Hq2 == null) {
                C605502Hq c605502Hq3 = PadAdapterMigrationToUniformStyleExperiment.LIZ;
                return c605502Hq;
            }
            return c605502Hq2;
        }
    });
}
