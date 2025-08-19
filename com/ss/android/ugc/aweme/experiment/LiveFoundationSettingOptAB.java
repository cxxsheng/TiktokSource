package com.ss.android.ugc.aweme.experiment;

import X.C937860aP7;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("live_foundation_setting_opt")
/* loaded from: classes16.dex */
public final class LiveFoundationSettingOptAB {

    @Group(isDefault = true, value = "默认配置")
    public static final C937860aP7 LIZ = new C937860aP7();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(750));

    public static C937860aP7 LIZ() {
        return (C937860aP7) LIZIZ.getValue();
    }
}
