package com.bytedance.android.xr.business.ab;

import X.C960730b00;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("xr_call_layout_opt")
/* loaded from: classes17.dex */
public final class XrCallLayoutOpt {

    @Group(isDefault = true, value = "线上对照")
    public static final C960730b00 LIZ = new C960730b00(false, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(22));

    public static boolean LIZ() {
        return ((C960730b00) LIZIZ.getValue()).LIZ();
    }
}
