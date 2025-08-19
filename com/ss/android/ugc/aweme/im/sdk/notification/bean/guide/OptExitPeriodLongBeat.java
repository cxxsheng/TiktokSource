package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C1D5M;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("push_banner_opt_exit_period_long")
/* loaded from: classes44.dex */
public final class OptExitPeriodLongBeat extends AbsBeat {
    public static final OptExitPeriodLongBeat LJ;
    public static final Lazy LJFF;

    public OptExitPeriodLongBeat() {
        super(C1D6T.LIZ(false));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        OptExitPeriodLongBeat optExitPeriodLongBeat = new OptExitPeriodLongBeat();
        LJ = optExitPeriodLongBeat;
        LJFF = RuleFactoryKt.LIZ(optExitPeriodLongBeat, "push_banner_opt_exit_period_long", new C1D5M(), AFLambdaS407S0000000_48.get$arr$(70));
    }
}
