package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("alloc_check_gc_opt")
/* loaded from: classes.dex */
public final class AllocCheckGcOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AllocCheckGcOptAB$flags$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.AllocCheckGcOptAB$flags$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "alloc_check_gc_opt", 31744, 0));
        }
    });
}
