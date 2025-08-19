package com.ss.android.ugc.aweme.search.common.kiwifruit;

import X.C383830EuY;
import X.C383840EuZ;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedAppbarLayout;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedCoordinatorLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class KiwiFruitViewBinding {
    public View a;
    public final Function0<View> b;
    public final Lazy c;
    public final C383830EuY d;
    public final C383830EuY e;
    public final C383830EuY f;
    public final C383830EuY g;
    public final C383830EuY h;
    public final C383830EuY i;
    public final C383830EuY j;

    public final NestedCoordinatorLayout LIZ() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (NestedCoordinatorLayout) value;
    }

    public final NestedAppbarLayout LIZIZ() {
        return (NestedAppbarLayout) this.d.getValue();
    }

    public final ImageView LIZJ() {
        return (ImageView) this.g.getValue();
    }

    public final View LIZLLL() {
        return (View) this.f.getValue();
    }

    public final FrameLayout LJ() {
        return (FrameLayout) this.j.getValue();
    }

    public final View LJFF() {
        return (View) this.e.getValue();
    }

    public KiwiFruitViewBinding() {
        ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(this, 815);
        this.b = aLambdaS857S0100000_26;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 814));
        this.d = C383840EuZ.LIZ(R.id.nxo, aLambdaS857S0100000_26);
        this.e = C383840EuZ.LIZ(R.id.nxn, aLambdaS857S0100000_26);
        this.f = C383840EuZ.LIZ(R.id.w31, aLambdaS857S0100000_26);
        this.g = C383840EuZ.LIZ(R.id.w30, aLambdaS857S0100000_26);
        this.h = C383840EuZ.LIZ(R.id.nxj, aLambdaS857S0100000_26);
        this.i = C383840EuZ.LIZ(R.id.nxk, aLambdaS857S0100000_26);
        this.j = C383840EuZ.LIZ(R.id.nxm, aLambdaS857S0100000_26);
    }
}
