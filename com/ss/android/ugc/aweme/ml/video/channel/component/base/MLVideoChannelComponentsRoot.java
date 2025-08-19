package com.ss.android.ugc.aweme.ml.video.channel.component.base;

import X.C1686390tsQ;
import X.C1690660tzJ;
import X.C1B6Z;
import X.C2203581B6b;
import X.C2378009Dj;
import X.InterfaceC202449143g;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.ALambdaS49S0010000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MLVideoChannelComponentsRoot extends C1B6Z implements LifecycleEventObserver {
    public final Lazy b;

    @Override // X.C1B6Z
    public final void LIZ() {
        LJJ(AFLambdaS405S0000000_46.get$arr$(207));
    }

    @Override // X.C1B6Z
    public final void LJIILL() {
        LJJ(AFLambdaS405S0000000_46.get$arr$(208));
    }

    @Override // X.C1B6Z
    public final void LJIJ() {
        LJJ(AFLambdaS405S0000000_46.get$arr$(209));
    }

    @Override // X.C1B6Z
    public final void LJIIIZ(C1690660tzJ c1690660tzJ) {
        LJJ(new ALambdaS930S0100000_46(c1690660tzJ, 588));
    }

    @Override // X.C1B6Z
    public final void LJIIJ(C1690660tzJ c1690660tzJ) {
        LJJ(new ALambdaS930S0100000_46(c1690660tzJ, 589));
    }

    @Override // X.C1B6Z
    public final void LJIIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LJJ(new ALambdaS930S0100000_46(activity, 590));
    }

    @Override // X.C1B6Z
    public final void LJIILIIL(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        LJJ(new ALambdaS930S0100000_46(newConfig, 591));
    }

    @Override // X.C1B6Z
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        LJJ(new ALambdaS930S0100000_46(interfaceC202449143g, 592));
    }

    @Override // X.C1B6Z
    public final void handlePageResume(boolean z) {
        LJJ(new ALambdaS49S0010000_46(z, 3));
    }

    @Override // X.C1B6Z
    public final void handlePageStop(boolean z) {
        LJJ(new ALambdaS49S0010000_46(z, 4));
    }

    @Override // X.C1B6Z
    public final void setUserVisibleHint(boolean z) {
        LJJ(new ALambdaS49S0010000_46(z, 5));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoChannelComponentsRoot(C2203581B6b context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(context, 891));
    }

    public final void LJJ(Function1<? super C1B6Z, Unit> function1) {
        Iterator it = ((List) this.b.getValue()).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    @Override // X.C1B6Z
    public final boolean nf(boolean z) {
        Iterator it = ((List) this.b.getValue()).iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (!((C1B6Z) it.next()).nf(z)) {
                z2 = false;
            }
        }
        return z2;
    }

    @Override // X.C1B6Z
    public final void LJIJJLI(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJJ(new ALambdaS518S0200000_46(view, bundle, 131));
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        QArchLiveData<Lifecycle.Event> qArchLiveData;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (C2378009Dj.LIZ[event.ordinal()]) {
            case 1:
                LJJ(AFLambdaS405S0000000_46.get$arr$(210));
                break;
            case 2:
                LJJ(AFLambdaS405S0000000_46.get$arr$(211));
                break;
            case 3:
                LJJ(AFLambdaS405S0000000_46.get$arr$(212));
                break;
            case 4:
                LJJ(AFLambdaS405S0000000_46.get$arr$(213));
                break;
            case 5:
                LJJ(AFLambdaS405S0000000_46.get$arr$(214));
                break;
            case 6:
                LJJ(AFLambdaS405S0000000_46.get$arr$(215));
                break;
            case 7:
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        C1686390tsQ c1686390tsQLIZJ = LIZJ();
        if (c1686390tsQLIZJ != null && (qArchLiveData = c1686390tsQLIZJ.o) != null) {
            qArchLiveData.postValue(event);
        }
    }

    @Override // X.C1B6Z
    public final void LJIILJJIL(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LJJ(new ALambdaS268S0300000_46(layoutInflater, viewGroup, bundle, 29));
    }
}
