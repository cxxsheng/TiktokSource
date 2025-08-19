package com.bytedance.android.shopping.feed.cardlist.framework.base;

import X.C05E3;
import X.C0DOV;
import X.C0DOW;
import X.C0DP1;
import X.C0DP4;
import X.C0DP5;
import X.C342740DOz;
import X.InterfaceC1392405Qh;
import X.InterfaceC342610DOm;
import android.view.ViewGroup;
import com.bytedance.android.shopping.feed.cardlist.framework.base.BaseInflowCardListContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class BaseInflowCardListContainer<D extends InterfaceC342610DOm, U extends C0DP1> {
    public final C0DP5<U> LIZ;
    public final C0DP4<D> LIZIZ;
    public final List<C05E3> LIZJ;
    public final List<C0DOW> LIZLLL;
    public final C342740DOz LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    public abstract ViewGroup LIZJ();

    public abstract void LJFF();

    public final D LIZ() {
        return (D) this.LJI.getValue();
    }

    public final U LIZIZ() {
        return (U) this.LJFF.getValue();
    }

    public final void LJ() {
        Iterator<C0DOW> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().onLoad();
        }
    }

    public final void LIZLLL() {
        LIZ().LIZIZ(LIZIZ());
        LIZ().LIZJ(false);
        Iterator it = ((List) this.LJII.getValue()).iterator();
        while (it.hasNext()) {
            ((C0DOV) it.next()).LIZ(LIZJ());
        }
        Iterator it2 = ((ArrayList) this.LIZLLL).iterator();
        while (it2.hasNext()) {
            ((C0DOW) it2.next()).onInit();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0DOz] */
    public BaseInflowCardListContainer(C0DP5<U> uiDelegateFactory, C0DP4<D> dataSourceFactory, List<? extends C05E3> widgetFactories) {
        Intrinsics.checkNotNullParameter(uiDelegateFactory, "uiDelegateFactory");
        Intrinsics.checkNotNullParameter(dataSourceFactory, "dataSourceFactory");
        Intrinsics.checkNotNullParameter(widgetFactories, "widgetFactories");
        this.LIZ = uiDelegateFactory;
        this.LIZIZ = dataSourceFactory;
        this.LIZJ = widgetFactories;
        this.LIZLLL = new ArrayList();
        this.LJ = new InterfaceC1392405Qh(this) { // from class: X.0DOz
            public final /* synthetic */ BaseInflowCardListContainer<D, U> LIZ;

            @Override // X.InterfaceC1392405Qh
            public final void gi() {
                this.LIZ.LJFF();
            }

            @Override // X.InterfaceC1392405Qh
            public final void LIZ() {
                this.LIZ.LIZIZ().mi(0, false);
            }

            @Override // X.InterfaceC1392405Qh
            public final int getFirstVisibleItemPosition() {
                return this.LIZ.LIZIZ().findFirstVisibleItemPosition();
            }

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC1392405Qh
            public final void di(C0DP7 listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZ.LIZIZ().di(listener);
            }

            @Override // X.InterfaceC1392405Qh
            public final void ei(C0DP7 listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZ.LIZIZ().di(listener);
            }

            @Override // X.InterfaceC1392405Qh
            public final void fi(Map<String, String> map) {
                this.LIZ.LIZ().LIZJ(true);
            }

            @Override // X.InterfaceC1392405Qh
            public final void u7(boolean z) {
                this.LIZ.LIZIZ().u7(z);
            }
        };
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7((BaseInflowCardListContainer) this, 558));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7((BaseInflowCardListContainer) this, 557));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7((BaseInflowCardListContainer) this, 559));
    }
}
