package com.ss.android.ugc.aweme.mate.feedcard.insert;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("mate_obd_page_show_fluency_strategy")
/* loaded from: classes44.dex */
public final class MateObdPageShowFluencyStrategy extends AbsBeat {
    public static final MateObdPageShowFluencyStrategy LJ;
    public static final Lazy LJFF;

    public MateObdPageShowFluencyStrategy() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        MateObdPageShowFluencyStrategy mateObdPageShowFluencyStrategy = new MateObdPageShowFluencyStrategy();
        LJ = mateObdPageShowFluencyStrategy;
        LJFF = RuleFactoryKt.LIZ(mateObdPageShowFluencyStrategy, "show_count", new C1D5N(1), AFLambdaS407S0000000_48.get$arr$(92));
    }
}
