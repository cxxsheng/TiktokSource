package com.ss.android.ugc.aweme.aggregation.presenter.widget;

import X.InterfaceC1655650t4q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS0S0002001_33;
import kotlin.jvm.internal.ALambdaS46S0001000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AggregatedGroupPresenter implements InterfaceC1655650t4q {
    public final List<InterfaceC1655650t4q> LIZ = new ArrayList();

    @Override // X.InterfaceC1655650t4q
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1655650t4q
    public final boolean needShow() {
        return true;
    }

    @Override // X.InterfaceC1655650t4q
    public final void bind() {
        LIZLLL(AFLambdaS391S0000000_33.get$arr$(40));
    }

    @Override // X.InterfaceC1655650t4q
    public final void notifyDataSetChanged() {
        LIZLLL(AFLambdaS391S0000000_33.get$arr$(41));
    }

    @Override // X.InterfaceC1655650t4q
    public final void onDestroyView() {
        LIZLLL(AFLambdaS391S0000000_33.get$arr$(42));
    }

    @Override // X.InterfaceC1655650t4q
    public final void unbind() {
        LIZLLL(AFLambdaS391S0000000_33.get$arr$(43));
    }

    @Override // X.InterfaceC1655650t4q
    public final void init() {
        Iterator<InterfaceC1655650t4q> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().init();
        }
    }

    public final void LIZJ(InterfaceC1655650t4q presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        ((ArrayList) this.LIZ).add(presenter);
    }

    @Override // X.InterfaceC1655650t4q
    public final void onPageScrollStateChanged(int i) {
        LIZLLL(new ALambdaS46S0001000_33(i, 0));
    }

    @Override // X.InterfaceC1655650t4q
    public final void onPageSelected(int i) {
        LIZLLL(new ALambdaS46S0001000_33(i, 1));
    }

    @Override // X.InterfaceC1655650t4q
    public final boolean LIZ(boolean z) {
        List<InterfaceC1655650t4q> list = this.LIZ;
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1655650t4q interfaceC1655650t4q : list) {
            if (interfaceC1655650t4q.needShow()) {
                arrayList.add(interfaceC1655650t4q);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1655650t4q) it.next()).LIZ(z)) {
                return true;
            }
        }
        return false;
    }

    public final void LIZLLL(Function1<? super InterfaceC1655650t4q, Unit> function1) {
        List<InterfaceC1655650t4q> list = this.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((InterfaceC1655650t4q) next).needShow()) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            function1.invoke(it2.next());
        }
    }

    @Override // X.InterfaceC1655650t4q
    public final void onPageScrolled(int i, float f, int i2) {
        LIZLLL(new ALambdaS0S0002001_33(i, f, i2, 0));
    }
}
