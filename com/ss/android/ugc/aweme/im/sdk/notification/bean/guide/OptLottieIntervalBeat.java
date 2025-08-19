package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("push_banner_opt_lottie_interval")
/* loaded from: classes44.dex */
public final class OptLottieIntervalBeat extends AbsBeat {
    public static final OptLottieIntervalBeat LJ;
    public static final Lazy LJFF;

    public OptLottieIntervalBeat() {
        super(C1D6T.LIZ(false));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        OptLottieIntervalBeat optLottieIntervalBeat = new OptLottieIntervalBeat();
        LJ = optLottieIntervalBeat;
        LJFF = RuleFactoryKt.LIZ(optLottieIntervalBeat, "push_banner_opt_lottie_interval", new C1D5N(1), AFLambdaS407S0000000_48.get$arr$(73));
    }
}
