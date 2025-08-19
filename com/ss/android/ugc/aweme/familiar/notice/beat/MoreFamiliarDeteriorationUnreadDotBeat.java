package com.ss.android.ugc.aweme.familiar.notice.beat;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import X.C383660EuH;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFeedDeteriorationUnreadDotMore;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("familiar_deterioration_unread_more_count")
/* loaded from: classes44.dex */
public final class MoreFamiliarDeteriorationUnreadDotBeat extends AbsBeat {
    public static final MoreFamiliarDeteriorationUnreadDotBeat LJ;
    public static final Lazy LJFF;

    public MoreFamiliarDeteriorationUnreadDotBeat() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        MoreFamiliarDeteriorationUnreadDotBeat moreFamiliarDeteriorationUnreadDotBeat = new MoreFamiliarDeteriorationUnreadDotBeat();
        LJ = moreFamiliarDeteriorationUnreadDotBeat;
        LJFF = RuleFactoryKt.LIZ(moreFamiliarDeteriorationUnreadDotBeat, "familiar_deterioration_unread_max_count", new C1D5N(((C383660EuH) FamiliarFeedDeteriorationUnreadDotMore.LIZIZ.getValue()).LIZJ()), AFLambdaS407S0000000_48.get$arr$(26));
    }
}
