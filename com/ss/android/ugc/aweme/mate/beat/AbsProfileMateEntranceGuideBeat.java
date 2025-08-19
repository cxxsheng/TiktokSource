package com.ss.android.ugc.aweme.mate.beat;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS932S0100000_48;

/* loaded from: classes44.dex */
public abstract class AbsProfileMateEntranceGuideBeat extends AbsBeat {
    public final Lazy LJ;

    public abstract int LJ();

    public abstract long LJFF();

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) this.LJ.getValue();
    }

    public AbsProfileMateEntranceGuideBeat() {
        super(C1D6T.LIZ(true));
        this.LJ = RuleFactoryKt.LIZ(this, "show_limit", new C1D5N(LJ()), new ALambdaS932S0100000_48(this, 262));
    }
}
