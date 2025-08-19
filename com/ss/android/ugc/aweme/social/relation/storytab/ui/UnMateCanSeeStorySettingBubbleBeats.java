package com.ss.android.ugc.aweme.social.relation.storytab.ui;

import X.C10Z6;
import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("un_mate_can_see_story_setting_bubble_beats")
/* loaded from: classes44.dex */
public final class UnMateCanSeeStorySettingBubbleBeats extends AbsBeat {
    public static final UnMateCanSeeStorySettingBubbleBeats LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;

    public UnMateCanSeeStorySettingBubbleBeats() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJI.getValue();
    }

    static {
        int iIntValue;
        UnMateCanSeeStorySettingBubbleBeats unMateCanSeeStorySettingBubbleBeats = new UnMateCanSeeStorySettingBubbleBeats();
        LJ = unMateCanSeeStorySettingBubbleBeats;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(691));
        LJFF = lazy;
        Integer numLIZ = ((C10Z6) lazy.getValue()).LIZ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 1;
        }
        LJI = RuleFactoryKt.LIZ(unMateCanSeeStorySettingBubbleBeats, "r1", new C1D5N(iIntValue), AFLambdaS407S0000000_48.get$arr$(152));
    }
}
