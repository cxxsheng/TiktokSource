package com.ss.android.ugc.aweme.playlet.cinema.component.base;

import X.C1690660tzJ;
import X.C1B1I;
import X.C1B21;
import X.C277530AnU;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PlayletCinemaComponentsRoot extends C1B1I implements LifecycleEventObserver {
    public final Lazy b;

    @Override // X.C1B1I
    public final void onDestroy() {
        LJII(AFLambdaS405S0000000_46.get$arr$(254));
    }

    @Override // X.C1B1I
    public final void LIZJ(C1690660tzJ c1690660tzJ) {
        LJII(new ALambdaS930S0100000_46(c1690660tzJ, 722));
    }

    @Override // X.C1B1I
    public final void LIZLLL(C1690660tzJ c1690660tzJ) {
        LJII(new ALambdaS930S0100000_46(c1690660tzJ, 723));
    }

    @Override // X.C1B1I
    public final void LJ(Bundle bundle) {
        LJII(new ALambdaS930S0100000_46(bundle, 724));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletCinemaComponentsRoot(C1B21 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 372));
    }

    public final void LJII(Function1<? super C1B1I, Unit> function1) {
        Iterator it = ((List) this.b.getValue()).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    @Override // X.C1B1I
    public final boolean LJI(boolean z) {
        Iterator it = ((List) this.b.getValue()).iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (!((C1B1I) it.next()).LJI(z)) {
                z2 = false;
            }
        }
        return z2;
    }

    @Override // X.C1B1I
    public final void LJFF(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJII(new ALambdaS518S0200000_46(view, bundle, 155));
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C277530AnU.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                LJII(AFLambdaS405S0000000_46.get$arr$(256));
                return;
            }
            return;
        }
        LJII(AFLambdaS405S0000000_46.get$arr$(255));
    }
}
