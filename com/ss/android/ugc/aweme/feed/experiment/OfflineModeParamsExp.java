package com.ss.android.ugc.aweme.feed.experiment;

import X.C20187613s7;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("offline_mode_params_change")
/* loaded from: classes36.dex */
public final class OfflineModeParamsExp {

    @Group(isDefault = true, value = "默认")
    public static final C20187613s7 LIZ = new C20187613s7();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS338S0000000_40.get$arr$(406));

    public static C20187613s7 LIZ() {
        return (C20187613s7) LIZIZ.getValue();
    }
}
