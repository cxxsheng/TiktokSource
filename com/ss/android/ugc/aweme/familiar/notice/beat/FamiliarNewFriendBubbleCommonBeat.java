package com.ss.android.ugc.aweme.familiar.notice.beat;

import X.C1D4Y;
import X.C1D5F;
import X.C1D5L;
import X.C1D5N;
import X.C1D5O;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import com.ss.android.ugc.aweme.familiar.notice.exp.FamiliarNoticeNewStoryConfigSettings;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("familiar_new_friend_bubble_common_beat")
/* loaded from: classes44.dex */
public final class FamiliarNewFriendBubbleCommonBeat extends AbsBeat {
    public static final FamiliarNewFriendBubbleCommonBeat LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;

    public FamiliarNewFriendBubbleCommonBeat() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return C1D5O.LIZ((C1D69) LJFF.getValue(), (C1D5L) LJI.getValue());
    }

    static {
        int iLIZJ;
        FamiliarNewFriendBubbleCommonBeat familiarNewFriendBubbleCommonBeat = new FamiliarNewFriendBubbleCommonBeat();
        LJ = familiarNewFriendBubbleCommonBeat;
        LJFF = RuleFactoryKt.LIZ(familiarNewFriendBubbleCommonBeat, "show_limit", new C1D5N(1), AFLambdaS407S0000000_48.get$arr$(22));
        C1D4Y c1d4yLIZ = ((C1D5F) FamiliarNoticeNewStoryConfigSettings.LIZIZ.getValue()).LIZ();
        if (c1d4yLIZ != null) {
            iLIZJ = c1d4yLIZ.LIZJ();
        } else {
            iLIZJ = 2;
        }
        LJI = RuleFactoryKt.LIZ(familiarNewFriendBubbleCommonBeat, "show_without_click_limit", new C1D5N(iLIZJ), AFLambdaS407S0000000_48.get$arr$(23));
    }
}
