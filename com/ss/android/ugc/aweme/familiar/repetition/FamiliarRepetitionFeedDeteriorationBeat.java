package com.ss.android.ugc.aweme.familiar.repetition;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFeedDeteriorationDuplicateVideo;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("familiar_feed_deterioration_duplicate_video")
/* loaded from: classes44.dex */
public final class FamiliarRepetitionFeedDeteriorationBeat extends AbsBeat {
    public static final FamiliarRepetitionFeedDeteriorationBeat LJ;
    public static final Lazy LJFF;

    public FamiliarRepetitionFeedDeteriorationBeat() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        FamiliarRepetitionFeedDeteriorationBeat familiarRepetitionFeedDeteriorationBeat = new FamiliarRepetitionFeedDeteriorationBeat();
        LJ = familiarRepetitionFeedDeteriorationBeat;
        LJFF = RuleFactoryKt.LIZ(familiarRepetitionFeedDeteriorationBeat, "familiar_feed_deterioration_duplicate_rule", new C1D5N(((Number) FamiliarFeedDeteriorationDuplicateVideo.LIZ.getValue()).intValue()), AFLambdaS407S0000000_48.get$arr$(29));
    }
}
