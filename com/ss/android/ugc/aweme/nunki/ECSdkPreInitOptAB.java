package com.ss.android.ugc.aweme.nunki;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ecsdk_preinit_opt_new")
/* loaded from: classes.dex */
public final class ECSdkPreInitOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ECSdkPreInitOptAB$optType$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.nunki.ECSdkPreInitOptAB$optType$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ecsdk_preinit_opt_new", 31744, 0));
        }
    });
}
