package com.ss.android.ugc.aweme.common.circle.cache;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("ab_filter_clear_limit")
/* loaded from: classes44.dex */
public final class AbFilterCacheClearBeat extends AbsBeat {
    public static final AbFilterCacheClearBeat LJ;
    public static final Lazy LJFF;

    public AbFilterCacheClearBeat() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        AbFilterCacheClearBeat abFilterCacheClearBeat = new AbFilterCacheClearBeat();
        LJ = abFilterCacheClearBeat;
        LJFF = RuleFactoryKt.LIZ(abFilterCacheClearBeat, "clear", new C1D5N(1), AFLambdaS407S0000000_48.get$arr$(12));
    }
}
