package com.ss.android.ugc.aweme.commerce.sdk.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("preload_shopping_class")
/* loaded from: classes.dex */
public final class ECPreloadClassOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ECPreloadClassOptAB$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.ab.ECPreloadClassOptAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "preload_shopping_class", 31744, 0));
        }
    });
}
