package com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy;

import X.C1D5L;
import X.C1D5N;
import X.C1D5O;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;

/* loaded from: classes44.dex */
public abstract class CloseFriendsWidgetGuideBeat extends AbsBeat {
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public abstract String LJ();

    public abstract int LJFF();

    public abstract int LJI();

    public abstract long LJII();

    public abstract String LJIIIIZZ();

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return C1D5O.LIZ(C1D5O.LIZ((C1D69) this.LJFF.getValue(), (C1D5L) this.LJ.getValue()), (C1D5L) this.LJI.getValue());
    }

    public CloseFriendsWidgetGuideBeat() {
        super(C1D6T.LIZ(false));
        this.LJ = RuleFactoryKt.LIZ(this, "close_widget_frequency_rule", new C1D5N(1), new ALambdaS932S0100000_48(this, 74));
        this.LJFF = RuleFactoryKt.LIZ(this, LJ(), new C1D5N(LJFF()), AFLambdaS407S0000000_48.get$arr$(7));
        this.LJI = RuleFactoryKt.LIZ(this, LJIIIIZZ(), new C1D5N(LJI()), new ALambdaS932S0100000_48(this, 75));
    }
}
