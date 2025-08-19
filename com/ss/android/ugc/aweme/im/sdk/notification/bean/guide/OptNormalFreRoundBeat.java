package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("push_banner_opt_normal_round")
/* loaded from: classes44.dex */
public final class OptNormalFreRoundBeat extends AbsBeat {
    public static final OptNormalFreRoundBeat LJ;
    public static final Lazy LJFF;

    public OptNormalFreRoundBeat() {
        super(C1D6T.LIZ(false));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        OptNormalFreRoundBeat optNormalFreRoundBeat = new OptNormalFreRoundBeat();
        LJ = optNormalFreRoundBeat;
        LJFF = RuleFactoryKt.LIZ(optNormalFreRoundBeat, "push_banner_opt_normal_round", new C1D5N(3), AFLambdaS407S0000000_48.get$arr$(74));
    }
}
