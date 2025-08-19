package com.ss.android.ugc.aweme.playlet.cinema.component;

import X.C1B1H;
import X.C1B1I;
import X.C1B5B;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public final class AutoRefreshComponent extends C1B1I {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoRefreshComponent(C1B1H context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C1B1I
    public final boolean LJI(boolean z) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        C1B5B.LIZIZ(this.a.getViewModel(), new ALambdaS518S0200000_46(this, booleanRef, 154));
        return booleanRef.element;
    }
}
