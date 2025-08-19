package com.ss.android.ugc.aweme.homepage.experiment;

import X.AnonymousClass0368;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("hp_activity_lottie_effect_control_dict")
/* loaded from: classes12.dex */
public final class HomeActivityLottieEffectControlExp {

    @Group(isDefault = true, value = "线上对照")
    public static final AnonymousClass0368 LIZ = new AnonymousClass0368(false, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(553));

    public static AnonymousClass0368 LIZ() {
        return (AnonymousClass0368) LIZIZ.getValue();
    }
}
