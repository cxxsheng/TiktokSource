package com.ss.android.ugc.aweme.commerce.sdk.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_new_shopping_host_jsb_register")
/* loaded from: classes40.dex */
public final class ECNewHostJsbRegisterAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ECNewHostJsbRegisterAB$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.ab.ECNewHostJsbRegisterAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_new_shopping_host_jsb_register", 31744, false));
        }
    });
}
