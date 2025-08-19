package com.ss.android.ugc.aweme.familiar.notice.beat;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import X.C383660EuH;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFeedDeteriorationUnreadDotLess;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("familiar_deterioration_unread_less_count")
/* loaded from: classes44.dex */
public final class LessFamiliarDeteriorationUnreadDotBeat extends AbsBeat {
    public static final LessFamiliarDeteriorationUnreadDotBeat LJ;
    public static final Lazy LJFF;

    public LessFamiliarDeteriorationUnreadDotBeat() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        LessFamiliarDeteriorationUnreadDotBeat lessFamiliarDeteriorationUnreadDotBeat = new LessFamiliarDeteriorationUnreadDotBeat();
        LJ = lessFamiliarDeteriorationUnreadDotBeat;
        LJFF = RuleFactoryKt.LIZ(lessFamiliarDeteriorationUnreadDotBeat, "familiar_deterioration_unread_max_count", new C1D5N(((C383660EuH) FamiliarFeedDeteriorationUnreadDotLess.LIZIZ.getValue()).LIZJ()), AFLambdaS407S0000000_48.get$arr$(25));
    }
}
