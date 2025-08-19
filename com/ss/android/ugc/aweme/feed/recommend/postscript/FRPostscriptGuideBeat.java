package com.ss.android.ugc.aweme.feed.recommend.postscript;

import X.C1D5L;
import X.C1D5N;
import X.C1D5O;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("familiar_recommend_postscript_guide_beat")
/* loaded from: classes44.dex */
public final class FRPostscriptGuideBeat extends AbsBeat {
    public static final FRPostscriptGuideBeat LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;

    public FRPostscriptGuideBeat() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return C1D5O.LIZ((C1D69) LJFF.getValue(), (C1D5L) LJI.getValue());
    }

    static {
        FRPostscriptGuideBeat fRPostscriptGuideBeat = new FRPostscriptGuideBeat();
        LJ = fRPostscriptGuideBeat;
        LJFF = RuleFactoryKt.LIZ(fRPostscriptGuideBeat, "max_show_count", new C1D5N(1), AFLambdaS407S0000000_48.get$arr$(49));
        LJI = RuleFactoryKt.LIZ(fRPostscriptGuideBeat, "exit_after_show", new C1D5N(1), AFLambdaS407S0000000_48.get$arr$(48));
    }
}
