package com.ss.android.ugc.pendant_base.enhance_pendant;

import X.C2025407pp;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@SettingsKey("lite_pendant_v2_off")
/* loaded from: classes45.dex */
public final class EnhanceMainSwitch {

    @Group(isDefault = true, value = "默认值")
    public static final C2025407pp LIZ = new C2025407pp(false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1029));

    @JvmStatic
    public static final boolean LIZ() {
        return !((C2025407pp) LIZIZ.getValue()).LIZIZ();
    }
}
