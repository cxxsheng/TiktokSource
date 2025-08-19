package com.ss.android.ugc.aweme.publish;

import X.C0T7B;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("health_score_switch")
/* loaded from: classes11.dex */
public final class HealthScoreSwitch {

    @Group(isDefault = true)
    public static final C0T7B LIZ = new C0T7B(false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(301));

    public static C0T7B LIZ() {
        return (C0T7B) LIZIZ.getValue();
    }
}
