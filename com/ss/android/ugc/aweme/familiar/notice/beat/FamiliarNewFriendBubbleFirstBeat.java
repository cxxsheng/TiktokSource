package com.ss.android.ugc.aweme.familiar.notice.beat;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("familiar_new_friend_bubble_first_beat")
/* loaded from: classes44.dex */
public final class FamiliarNewFriendBubbleFirstBeat extends AbsBeat {
    public static final FamiliarNewFriendBubbleFirstBeat LJ;
    public static final Lazy LJFF;

    public FamiliarNewFriendBubbleFirstBeat() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        FamiliarNewFriendBubbleFirstBeat familiarNewFriendBubbleFirstBeat = new FamiliarNewFriendBubbleFirstBeat();
        LJ = familiarNewFriendBubbleFirstBeat;
        LJFF = RuleFactoryKt.LIZ(familiarNewFriendBubbleFirstBeat, "first_max_count", new C1D5N(1), AFLambdaS407S0000000_48.get$arr$(24));
    }
}
