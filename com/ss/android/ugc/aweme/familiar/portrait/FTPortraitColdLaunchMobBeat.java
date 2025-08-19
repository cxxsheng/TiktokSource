package com.ss.android.ugc.aweme.familiar.portrait;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("ft_portrait_cold_launch_mob_beat")
/* loaded from: classes44.dex */
public final class FTPortraitColdLaunchMobBeat extends AbsBeat {
    public static final FTPortraitColdLaunchMobBeat LJ;
    public static final Lazy LJFF;

    public FTPortraitColdLaunchMobBeat() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        FTPortraitColdLaunchMobBeat fTPortraitColdLaunchMobBeat = new FTPortraitColdLaunchMobBeat();
        LJ = fTPortraitColdLaunchMobBeat;
        LJFF = RuleFactoryKt.LIZ(fTPortraitColdLaunchMobBeat, "mob_limit", new C1D5N(1), AFLambdaS407S0000000_48.get$arr$(28));
    }
}
