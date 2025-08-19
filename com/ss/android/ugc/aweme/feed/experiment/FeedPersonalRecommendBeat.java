package com.ss.android.ugc.aweme.feed.experiment;

import X.C1919470zwM;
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

@BeatId("common_feed_personal_recommend")
/* loaded from: classes44.dex */
public final class FeedPersonalRecommendBeat extends AbsBeat {
    public static final FeedPersonalRecommendBeat LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;

    public FeedPersonalRecommendBeat() {
        super(C1D6T.LIZ(false));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return C1D5O.LIZ((C1D69) LJFF.getValue(), (C1D5L) LJI.getValue());
    }

    static {
        FeedPersonalRecommendBeat feedPersonalRecommendBeat = new FeedPersonalRecommendBeat();
        LJ = feedPersonalRecommendBeat;
        LJFF = RuleFactoryKt.LIZ(feedPersonalRecommendBeat, "r1", new C1D5N(1), AFLambdaS407S0000000_48.get$arr$(39));
        PersonalRecommendBottomBarConfig.LIZ.getClass();
        int iLIZIZ = PersonalRecommendBottomBarConfig.LIZIZ.LIZIZ();
        if (PersonalRecommendBottomBarConfig.LIZ()) {
            iLIZIZ = ((C1919470zwM) PersonalRecommendBottomBarConfig.LIZJ.getValue()).LIZIZ();
        }
        LJI = RuleFactoryKt.LIZ(feedPersonalRecommendBeat, "r2", new C1D5N(iLIZIZ), AFLambdaS407S0000000_48.get$arr$(38));
    }
}
