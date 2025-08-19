package com.ss.android.ugc.aweme.feed.recommend.freq;

import X.C1D5L;
import X.C1D5N;
import X.C1D5O;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;

/* loaded from: classes44.dex */
public abstract class AbsFansRecommendVisibilityGuideBeat extends AbsBeat {
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public abstract int LJ();

    public abstract int LJFF();

    public abstract long LJI();

    public abstract int LJII();

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "guide_high_fans_user_open_fans_visibility", 31744, false)) {
            return (C1D69) this.LJI.getValue();
        }
        return C1D5O.LIZ(C1D5O.LIZ((C1D69) this.LJ.getValue(), (C1D5L) this.LJFF.getValue()), (C1D5L) this.LJI.getValue());
    }

    public AbsFansRecommendVisibilityGuideBeat() {
        super(C1D6T.LIZ(true));
        this.LJ = RuleFactoryKt.LIZ(this, "everyday_show_limit", new C1D5N(LJFF()), new ALambdaS932S0100000_48(this, 116));
        this.LJFF = RuleFactoryKt.LIZ(this, "max_show_limit", new C1D5N(LJII()), AFLambdaS407S0000000_48.get$arr$(46));
        this.LJI = RuleFactoryKt.LIZ(this, "dialog_show_limit", new C1D5N(LJ()), AFLambdaS407S0000000_48.get$arr$(45));
    }
}
