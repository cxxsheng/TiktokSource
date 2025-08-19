package com.ss.android.ugc.aweme.feed.recommend.postscript;

import X.C1D5L;
import X.C1D5N;
import X.C1D5O;
import X.C1D69;
import X.C1D6T;
import X.C967230bAU;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.ranges.RangesKt___RangesKt;

@BeatId("familiar_recommend_postscript_guide_beat_v2")
/* loaded from: classes44.dex */
public final class FRPostscriptGuideBeatV2 extends AbsBeat {
    public static final FRPostscriptGuideBeatV2 LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;

    public FRPostscriptGuideBeatV2() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return C1D5O.LIZ(C1D5O.LIZ((C1D69) LJFF.getValue(), (C1D5L) LJI.getValue()), (C1D5L) LJII.getValue());
    }

    static {
        int iIntValue;
        FRPostscriptGuideBeatV2 fRPostscriptGuideBeatV2 = new FRPostscriptGuideBeatV2();
        LJ = fRPostscriptGuideBeatV2;
        LJFF = RuleFactoryKt.LIZ(fRPostscriptGuideBeatV2, "max_show_count", new C1D5N(RangesKt___RangesKt.coerceAtLeast(C967230bAU.LIZIZ().LIZLLL(), 0)), AFLambdaS407S0000000_48.get$arr$(52));
        Integer numValueOf = Integer.valueOf(C967230bAU.LIZIZ().LJ());
        if (numValueOf.intValue() > 0) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 1;
        }
        LJI = RuleFactoryKt.LIZ(fRPostscriptGuideBeatV2, "exit_after_show", new C1D5N(iIntValue), AFLambdaS407S0000000_48.get$arr$(50));
        LJII = RuleFactoryKt.LIZ(fRPostscriptGuideBeatV2, "forever_gone", new C1D5N(1), AFLambdaS407S0000000_48.get$arr$(51));
    }
}
