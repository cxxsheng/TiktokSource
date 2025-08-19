package com.ss.android.ugc.aweme.feed.preload.beats;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("familiar_dot_preload_beat")
/* loaded from: classes44.dex */
public final class FamiliarDotPreloadBeats extends AbsBeat {
    public static final FamiliarDotPreloadBeats LJ;
    public static final Lazy LJFF;

    public FamiliarDotPreloadBeats() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        FamiliarDotPreloadBeats familiarDotPreloadBeats = new FamiliarDotPreloadBeats();
        LJ = familiarDotPreloadBeats;
        LJFF = RuleFactoryKt.LIZ(familiarDotPreloadBeats, "request_limit", new C1D5N(1), AFLambdaS407S0000000_48.get$arr$(44));
    }
}
