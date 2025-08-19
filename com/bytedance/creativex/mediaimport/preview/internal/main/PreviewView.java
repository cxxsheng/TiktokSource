package com.bytedance.creativex.mediaimport.preview.internal.main;

import X.AbstractC1354670lFO;
import X.AbstractC1758160vkB;
import X.AbstractC19900512mu;
import X.AbstractC2311921FUt;
import X.C0MAG;
import X.C0MAK;
import X.C0MAT;
import X.C0MAV;
import X.C0MB0;
import X.C0MBP;
import X.C0MBU;
import X.C0MBW;
import X.C0U20;
import X.C1367470la2;
import X.C1370390lek;
import X.C19900212mr;
import X.C19900312ms;
import X.C19900412mt;
import X.C19900612mv;
import X.C19900712mw;
import X.C1FU6;
import X.C1FU8;
import X.C2308421FHh;
import X.C2311871FUo;
import X.C2311881FUp;
import X.C2311931FUu;
import X.C2311941FUv;
import X.C2311971FUy;
import X.C567970M9g;
import X.C568020M9l;
import X.C568450MBc;
import X.C568500MBh;
import X.InterfaceC1355070lG2;
import X.InterfaceC1360770lPE;
import X.InterfaceC1370420len;
import X.InterfaceC1370480let;
import X.InterfaceC1375630lnC;
import X.InterfaceC2312071FVi;
import X.InterfaceC546960LQl;
import X.InterfaceC567960M9f;
import X.InterfaceC568000M9j;
import X.InterfaceC568420MAz;
import X.InterfaceC568440MBb;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS100S0100000_13;
import Y.AConsumerS116S0100000_29;
import Y.AConsumerS137S0100000_50;
import Y.AFunctionS481S0100000_50;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.base.BaseTransitionView;
import com.ss.android.ugc.tools.view.base.TransitionViewState;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.ALambdaS107S0400000_29;
import kotlin.jvm.internal.ALambdaS358S0300000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class PreviewView implements C0MBP<InterfaceC568000M9j> {
    public final ViewGroup LIZ;
    public final LifecycleOwner LIZIZ;
    public final C0MAG<InterfaceC568000M9j> LIZJ;
    public final C2311871FUo LIZLLL;
    public final List<C0MAK<InterfaceC568000M9j>> LJ;
    public final List<InterfaceC1370480let> LJFF;
    public ViewGroup LJI;
    public View LJII;
    public C1367470la2 LJIIIIZZ;
    public C1370390lek LJIIIZ;
    public C1FU8 LJIIJ;
    public C2311971FUy LJIIJJI;
    public C0MB0 LJIIL;
    public final PublishSubject LJIILIIL;
    public final PublishSubject LJIILJJIL;
    public final PublishSubject LJIILL;
    public final PublishSubject LJIILLIIL;
    public final PublishSubject LJIIZILJ;
    public final PublishSubject LJIJ;
    public Function1<? super InterfaceC568000M9j, ? extends View> LJIJI;
    public InterfaceC546960LQl LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public final CompositeDisposable LJJ;
    public boolean LJJI;

    @Override // X.C0MBP
    public final Observable<C0MBW<? extends InterfaceC568000M9j>> LIZ() {
        Observable observableHide = this.LJIILJJIL.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.C0MBP
    public final void exit() {
        LJFF(new ALambdaS881S0100000_50(this, 68));
    }

    public final void LIZJ() {
        C0MAV<InterfaceC568000M9j> c0mavLIZJ;
        C0MAG<InterfaceC568000M9j> c0mag = this.LIZJ;
        if (c0mag != null && (c0mavLIZJ = c0mag.LIZJ()) != null) {
            c0mavLIZJ.LIZ(0, null);
        }
        this.LJIJI = null;
    }

    public InterfaceC2312071FVi LJ() {
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C2308421FHh(context, this.LIZLLL.LJII.LIZ);
    }

    public final Observable<Boolean> LIZLLL() {
        Observable observableDistinctUntilChanged = this.LJIILIIL.hide().distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged, "distinctUntilChanged(...)");
        final AFLambdaS410S0000000_50 aFLambdaS410S0000000_50 = AFLambdaS410S0000000_50.get$arr$(28);
        Observable<Boolean> observableHide = observableDistinctUntilChanged.filter(new Predicate(aFLambdaS410S0000000_50) { // from class: X.1FUr
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS410S0000000_50, "function");
                this.a = aFLambdaS410S0000000_50;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS481S0100000_50(AFLambdaS410S0000000_50.get$arr$(29), 3)).hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final void onPreviewMonitorEvent(AbstractC1354670lFO<InterfaceC568000M9j> abstractC1354670lFO) {
        this.LJIJ.onNext(abstractC1354670lFO);
    }

    public final void LJFF(Function0<Unit> function0) {
        List<InterfaceC1370480let> list = this.LJFF;
        if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (((InterfaceC1370480let) it.next()).LIZIZ(new ALambdaS881S0100000_50(function0, (Function0<Unit>) 72))) {
                    return;
                }
            }
        }
        function0.invoke();
    }

    public final void onSelectorEvent(AbstractC2311921FUt abstractC2311921FUt) {
        if (Intrinsics.areEqual(abstractC2311921FUt, C2311941FUv.LIZ)) {
            this.LJIILJJIL.onNext(new C0MBW() { // from class: X.0MBa
            });
        } else {
            if (Intrinsics.areEqual(abstractC2311921FUt, C2311931FUu.LIZ)) {
                this.LJIILJJIL.onNext(new C0MBW() { // from class: X.0MBZ
                });
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public final void LJI(final InterfaceC568000M9j interfaceC568000M9j) {
        C0MAG<InterfaceC568000M9j> c0mag = this.LIZJ;
        if (c0mag != null) {
            final InterfaceC546960LQl interfaceC546960LQl = this.LJIJJ;
            if (interfaceC546960LQl == null) {
                C1370390lek c1370390lek = this.LJIIIZ;
                if (c1370390lek != null && c1370390lek.LIZJ(interfaceC568000M9j)) {
                    return;
                }
            } else {
                InterfaceC567960M9f<InterfaceC568000M9j> interfaceC567960M9fLIZIZ = c0mag.LIZIZ(interfaceC546960LQl);
                if (interfaceC567960M9fLIZIZ != null) {
                    Integer numValueOf = Integer.valueOf(interfaceC567960M9fLIZIZ.s(interfaceC568000M9j));
                    if (numValueOf.intValue() >= 0) {
                        int iIntValue = numValueOf.intValue();
                        C1370390lek c1370390lek2 = this.LJIIIZ;
                        if (c1370390lek2 == null) {
                            return;
                        }
                        c1370390lek2.LIZLLL(iIntValue, false);
                        return;
                    }
                }
            }
            this.LJIILJJIL.onNext(new C0MBW<DATA>(interfaceC568000M9j, interfaceC546960LQl) { // from class: X.0MBY
                public final DATA LIZ;
                public final InterfaceC546960LQl LIZIZ;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0MBY)) {
                        return false;
                    }
                    C0MBY c0mby = (C0MBY) obj;
                    return Intrinsics.areEqual(this.LIZ, c0mby.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0mby.LIZIZ);
                }

                public final int hashCode() {
                    DATA data = this.LIZ;
                    int iHashCode = (data == null ? 0 : data.hashCode()) * 31;
                    InterfaceC546960LQl interfaceC546960LQl2 = this.LIZIZ;
                    return iHashCode + (interfaceC546960LQl2 != null ? interfaceC546960LQl2.hashCode() : 0);
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SelectionItemNotFound(data=");
                    sb.append(this.LIZ);
                    sb.append(", categoryType=");
                    sb.append(this.LIZIZ);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }

                {
                    this.LIZ = interfaceC568000M9j;
                    this.LIZIZ = interfaceC546960LQl;
                }
            });
            return;
        }
        C1370390lek c1370390lek3 = this.LJIIIZ;
        if (c1370390lek3 == null || c1370390lek3.LIZJ(interfaceC568000M9j)) {
            return;
        }
        PublishSubject publishSubject = this.LJIILJJIL;
        final InterfaceC546960LQl interfaceC546960LQl2 = this.LJIJJ;
        publishSubject.onNext(new C0MBW<DATA>(interfaceC568000M9j, interfaceC546960LQl2) { // from class: X.0MBY
            public final DATA LIZ;
            public final InterfaceC546960LQl LIZIZ;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0MBY)) {
                    return false;
                }
                C0MBY c0mby = (C0MBY) obj;
                return Intrinsics.areEqual(this.LIZ, c0mby.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0mby.LIZIZ);
            }

            public final int hashCode() {
                DATA data = this.LIZ;
                int iHashCode = (data == null ? 0 : data.hashCode()) * 31;
                InterfaceC546960LQl interfaceC546960LQl22 = this.LIZIZ;
                return iHashCode + (interfaceC546960LQl22 != null ? interfaceC546960LQl22.hashCode() : 0);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SelectionItemNotFound(data=");
                sb.append(this.LIZ);
                sb.append(", categoryType=");
                sb.append(this.LIZIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = interfaceC568000M9j;
                this.LIZIZ = interfaceC546960LQl2;
            }
        });
    }

    public final void onPreviewGestureEvent(AbstractC19900512mu abstractC19900512mu) {
        InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAzLIZ;
        MutableLiveData mutableLiveDataQ71;
        List list;
        InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAzLIZ2;
        MutableLiveData mutableLiveDataQ712;
        List list2;
        boolean z;
        InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAzLIZ3;
        MutableLiveData mutableLiveDataQ713;
        List list3;
        if (abstractC19900512mu instanceof C19900312ms) {
            this.LJIILJJIL.onNext(C0MBU.LIZ);
            LJFF(new ALambdaS881S0100000_50(this, 69));
            return;
        }
        boolean zLIZ = false;
        if (abstractC19900512mu instanceof C19900712mw) {
            C0MAG<InterfaceC568000M9j> c0mag = this.LIZJ;
            if (c0mag != null && (interfaceC568420MAzLIZ3 = c0mag.LIZ()) != null && (mutableLiveDataQ713 = interfaceC568420MAzLIZ3.Q71()) != null && (list3 = (List) mutableLiveDataQ713.getValue()) != null) {
                z = !list3.isEmpty();
            } else {
                z = false;
            }
            C1FU8 c1fu8 = this.LJIIJ;
            if (c1fu8 != null && z) {
                View view = c1fu8.LJIILLIIL;
                if (view != null) {
                    zLIZ = C0U20.LIZ(view);
                }
                boolean z2 = !zLIZ;
                View view2 = c1fu8.LJIILLIIL;
                if (view2 != null) {
                    C0U20.LIZIZ(view2, z2);
                }
            }
            C2311971FUy c2311971FUy = this.LJIIJJI;
            if (c2311971FUy == null || !z) {
                return;
            }
            c2311971FUy.LJIJJLI(!C0U20.LIZ(c2311971FUy.LJ()));
            return;
        }
        if (abstractC19900512mu instanceof C19900212mr) {
            float f = ((C19900212mr) abstractC19900512mu).LIZ;
            C1370390lek c1370390lek = this.LJIIIZ;
            if (c1370390lek != null) {
                c1370390lek.LIZ.setBackgroundColor(Color.argb(Math.max(0, (int) (255 * f)), 0, 0, 0));
            }
            if (f == 1.0f) {
                View view3 = this.LJII;
                if (view3 != null) {
                    C0U20.LIZIZ(view3, true);
                }
                C0MAG<InterfaceC568000M9j> c0mag2 = this.LIZJ;
                if (c0mag2 != null && (interfaceC568420MAzLIZ2 = c0mag2.LIZ()) != null && (mutableLiveDataQ712 = interfaceC568420MAzLIZ2.Q71()) != null && (list2 = (List) mutableLiveDataQ712.getValue()) != null) {
                    zLIZ = !list2.isEmpty();
                }
                C2311971FUy c2311971FUy2 = this.LJIIJJI;
                if (c2311971FUy2 != null) {
                    c2311971FUy2.LJIJJLI(zLIZ);
                }
                C1FU8 c1fu82 = this.LJIIJ;
                if (c1fu82 == null) {
                    return;
                }
                C0U20.LIZIZ(c1fu82.LIZLLL(), true);
                View view4 = c1fu82.LJIILLIIL;
                if (view4 == null) {
                    return;
                }
                C0U20.LIZIZ(view4, zLIZ);
                return;
            }
            View view5 = this.LJII;
            if (view5 != null) {
                C0U20.LIZIZ(view5, false);
            }
            C1FU8 c1fu83 = this.LJIIJ;
            if (c1fu83 != null) {
                C0U20.LIZIZ(c1fu83.LIZLLL(), false);
            }
            C2311971FUy c2311971FUy3 = this.LJIIJJI;
            if (c2311971FUy3 == null) {
                return;
            }
            c2311971FUy3.LJIJJLI(false);
            return;
        }
        if (abstractC19900512mu instanceof C19900412mt) {
            View view6 = this.LJII;
            if (view6 != null) {
                C0U20.LIZIZ(view6, false);
            }
            C1FU8 c1fu84 = this.LJIIJ;
            if (c1fu84 != null) {
                C0U20.LIZIZ(c1fu84.LIZLLL(), false);
            }
            C2311971FUy c2311971FUy4 = this.LJIIJJI;
            if (c2311971FUy4 == null) {
                return;
            }
            c2311971FUy4.LJIJJLI(false);
            return;
        }
        if (abstractC19900512mu instanceof C19900612mv) {
            View view7 = this.LJII;
            if (view7 != null) {
                C0U20.LIZIZ(view7, true);
            }
            C0MAG<InterfaceC568000M9j> c0mag3 = this.LIZJ;
            if (c0mag3 != null && (interfaceC568420MAzLIZ = c0mag3.LIZ()) != null && (mutableLiveDataQ71 = interfaceC568420MAzLIZ.Q71()) != null && (list = (List) mutableLiveDataQ71.getValue()) != null) {
                zLIZ = !list.isEmpty();
            }
            C2311971FUy c2311971FUy5 = this.LJIIJJI;
            if (c2311971FUy5 != null) {
                c2311971FUy5.LJIJJLI(zLIZ);
            }
            C1FU8 c1fu85 = this.LJIIJ;
            if (c1fu85 == null) {
                return;
            }
            C0U20.LIZIZ(c1fu85.LIZLLL(), true);
            View view8 = c1fu85.LJIILLIIL;
            if (view8 == null) {
                return;
            }
            C0U20.LIZIZ(view8, zLIZ);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Type inference failed for: r0v81, types: [X.1FU3, X.1FU8] */
    @Override // X.C0MBP
    public final boolean LIZIZ(C568450MBc<InterfaceC568000M9j> param) throws Throwable {
        int i;
        InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAzLIZ;
        C0MAV<InterfaceC568000M9j> c0mavLIZJ;
        final InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAzLIZ2;
        final boolean zBooleanValue;
        InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAzLIZ3;
        Intrinsics.checkNotNullParameter(param, "param");
        final InterfaceC568000M9j interfaceC568000M9j = param.LIZ;
        if (!C568020M9l.LIZJ(interfaceC568000M9j)) {
            this.LJIILL.onNext(interfaceC568000M9j);
            return false;
        }
        List<C0MAK<InterfaceC568000M9j>> list = this.LJ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((C0MAK) it.next()).LIZ(interfaceC568000M9j);
            }
        }
        PublishSubject publishSubject = this.LJIILJJIL;
        final List<InterfaceC568000M9j> list2 = param.LIZIZ;
        final int i2 = param.LIZJ;
        final MaterialSelectedState materialSelectedState = param.LIZLLL;
        publishSubject.onNext(new C0MBW<DATA>(interfaceC568000M9j, list2, i2, materialSelectedState) { // from class: X.0MBV
            public final DATA LIZ;
            public final List<DATA> LIZIZ;
            public final int LIZJ;
            public final MaterialSelectedState LIZLLL;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0MBV)) {
                    return false;
                }
                C0MBV c0mbv = (C0MBV) obj;
                return Intrinsics.areEqual(this.LIZ, c0mbv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0mbv.LIZIZ) && this.LIZJ == c0mbv.LIZJ && this.LIZLLL == c0mbv.LIZLLL;
            }

            public final int hashCode() {
                DATA data = this.LIZ;
                return ((((((data == null ? 0 : data.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode();
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EnterPreview(data=");
                sb.append(this.LIZ);
                sb.append(", list=");
                sb.append(this.LIZIZ);
                sb.append(", position=");
                sb.append(this.LIZJ);
                sb.append(", state=");
                sb.append(this.LIZLLL);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(list2, "list");
                Intrinsics.checkNotNullParameter(materialSelectedState, "state");
                this.LIZ = interfaceC568000M9j;
                this.LIZIZ = list2;
                this.LIZJ = i2;
                this.LIZLLL = materialSelectedState;
            }
        });
        List<InterfaceC568000M9j> list3 = param.LIZIZ;
        int i3 = param.LIZJ;
        this.LJIJJ = param.LJ;
        this.LJIJI = param.LJFF;
        this.LJIJJLI = true;
        this.LJIL = true;
        C0MAV<InterfaceC568000M9j> c0mavLIZJ2 = null;
        if (!this.LJJI) {
            this.LJJI = true;
            ViewGroup root = this.LIZ;
            Intrinsics.checkNotNullParameter(root, "root");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d3760, root, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
            this.LJI = viewGroup;
            ViewGroup root2 = this.LIZ;
            AFLambdaS410S0000000_50 transitionProvider = AFLambdaS410S0000000_50.get$arr$(30);
            ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(this, 70);
            Intrinsics.checkNotNullParameter(root2, "root");
            Intrinsics.checkNotNullParameter(transitionProvider, "transitionProvider");
            C1367470la2 c1367470la2 = new C1367470la2(root2, viewGroup, new BaseTransitionView(viewGroup, null, viewGroup, new ALambdaS107S0400000_29((Function1) transitionProvider, (Function1<? super View, ? extends InterfaceC1375630lnC>) root2, viewGroup, (View) aLambdaS881S0100000_50, (Function0<Unit>) 0)));
            Observable<TransitionViewState> observableLJII = c1367470la2.LJII();
            AConsumerS116S0100000_29 aConsumerS116S0100000_29 = new AConsumerS116S0100000_29(this, 15);
            C0MAT c0mat = C567970M9g.LIZ;
            Disposable disposableSubscribe = observableLJII.subscribe(aConsumerS116S0100000_29, c0mat);
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.LJJ.add(disposableSubscribe);
            this.LJIIIIZZ = c1367470la2;
            final LifecycleOwner lifecycle = this.LIZIZ;
            ViewGroup content = this.LJI;
            if (content == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
                content = null;
            }
            ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(this, 33);
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(content, "content");
            ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.ulx);
            Intrinsics.checkNotNull(viewPager);
            C1370390lek c1370390lek = new C1370390lek(viewPager, new ALambdaS358S0300000_50(this, (PreviewView) content, (ViewGroup) aLambdaS913S0100000_29, (Function1<? super InterfaceC1370420len<InterfaceC568000M9j>, Unit>) 0));
            Observable observableHide = c1370390lek.LIZLLL.hide();
            Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
            Disposable disposableSubscribe2 = observableHide.subscribe(new AConsumerS100S0100000_13(this, 4), c0mat);
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            this.LJJ.add(disposableSubscribe2);
            Disposable disposableSubscribe3 = ((InterfaceC1355070lG2) c1370390lek.LIZIZ.getValue()).LIZ().subscribe(new AConsumerS100S0100000_13(this, 5), c0mat);
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
            this.LJJ.add(disposableSubscribe3);
            Observable<Integer> observableHide2 = c1370390lek.LJ.hide();
            Intrinsics.checkNotNullExpressionValue(observableHide2, "hide(...)");
            Disposable disposableSubscribe4 = observableHide2.subscribe(new AConsumerS100S0100000_13(this, 6), c0mat);
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe4, "subscribe(...)");
            this.LJJ.add(disposableSubscribe4);
            this.LJIIIZ = c1370390lek;
            if (this.LIZLLL.LIZ) {
                C0MAG<InterfaceC568000M9j> c0mag = this.LIZJ;
                if (c0mag != null) {
                    interfaceC568420MAzLIZ = c0mag.LIZ();
                } else {
                    interfaceC568420MAzLIZ = null;
                }
                C0MAG<InterfaceC568000M9j> c0mag2 = this.LIZJ;
                if (c0mag2 != null) {
                    c0mavLIZJ = c0mag2.LIZJ();
                } else {
                    c0mavLIZJ = null;
                }
                final C0MB0 c0mb0 = new C0MB0(lifecycle, interfaceC568420MAzLIZ, c0mavLIZJ, AFLambdaS426S0000000_13.get$arr$(0));
                LifecycleOwner lifecycleOwner = c0mb0.LIZ;
                InterfaceC568420MAz<DATA> interfaceC568420MAz = c0mb0.LIZIZ;
                if (interfaceC568420MAz != 0) {
                    interfaceC568420MAz.Q71().observe(lifecycleOwner, new AObjectS151S0100000_13(c0mb0, 10));
                }
                InterfaceC568440MBb interfaceC568440MBb = c0mb0.LIZJ;
                if (interfaceC568440MBb != null) {
                    interfaceC568440MBb.LIZIZ().observe(lifecycleOwner, new AObjectS151S0100000_13(c0mb0, 11));
                }
                this.LJIIL = c0mb0;
                C2311881FUp c2311881FUp = this.LIZLLL.LJI;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.xqo);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                final ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                C0MAG<InterfaceC568000M9j> c0mag3 = this.LIZJ;
                if (c0mag3 != null) {
                    interfaceC568420MAzLIZ2 = c0mag3.LIZ();
                } else {
                    interfaceC568420MAzLIZ2 = null;
                }
                C0MAG<InterfaceC568000M9j> c0mag4 = this.LIZJ;
                if (c0mag4 != null) {
                    c0mavLIZJ2 = c0mag4.LIZJ();
                }
                final boolean z = c2311881FUp.LIZ;
                Boolean bool = c2311881FUp.LIZLLL;
                if (bool != null) {
                    Intrinsics.checkNotNull(bool);
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = z;
                }
                String string = c2311881FUp.LJFF;
                if (string == null) {
                    Resources resources = this.LIZ.getContext().getResources();
                    int i4 = c2311881FUp.LJ;
                    if (i4 == 0) {
                        if (!c2311881FUp.LIZIZ && c2311881FUp.LIZ) {
                            i4 = R.string.__res_0x7f118c84;
                        } else {
                            i4 = R.string.__res_0x7f118c83;
                        }
                    }
                    string = resources.getString(i4);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                final ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(c2311881FUp, 58);
                final String str = string;
                final C0MAV<InterfaceC568000M9j> c0mav = c0mavLIZJ2;
                ?? r0 = new C1FU6<InterfaceC568000M9j>(viewGroup2, lifecycle, interfaceC568420MAzLIZ2, c0mb0, c0mav, z, zBooleanValue, str, aLambdaS934S0100000_50) { // from class: X.1FU8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewGroup2, lifecycle, interfaceC568420MAzLIZ2, c0mb0, c0mav, z, zBooleanValue, str, aLambdaS934S0100000_50);
                        Intrinsics.checkNotNullParameter(viewGroup2, "root");
                        Intrinsics.checkNotNullParameter(lifecycle, "lifecycleOwner");
                        Intrinsics.checkNotNullParameter(str, "confirmText");
                    }
                };
                r0.LJ();
                Disposable disposableSubscribe5 = r0.LIZIZ().subscribe(new AConsumerS137S0100000_50(this, 12), c0mat);
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe5, "subscribe(...)");
                this.LJJ.add(disposableSubscribe5);
                this.LJIIJ = r0;
                if (this.LIZLLL.LIZIZ) {
                    C0MB0 c0mb02 = this.LJIIL;
                    Context context = content.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C0MAG<InterfaceC568000M9j> c0mag5 = this.LIZJ;
                    if (c0mag5 != null) {
                        interfaceC568420MAzLIZ3 = c0mag5.LIZ();
                    } else {
                        interfaceC568420MAzLIZ3 = null;
                    }
                    C2311971FUy c2311971FUy = new C2311971FUy(context, lifecycle, interfaceC568420MAzLIZ3, c0mb02, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.xqk), new ALambdaS934S0100000_50(this, 57));
                    c2311971FUy.LJII();
                    Observable observableHide3 = c2311971FUy.LJIIL.hide();
                    Intrinsics.checkNotNullExpressionValue(observableHide3, "hide(...)");
                    Disposable disposableSubscribe6 = observableHide3.subscribe(new AConsumerS100S0100000_13(this, 7), c0mat);
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe6, "subscribe(...)");
                    this.LJJ.add(disposableSubscribe6);
                    Observable<AbstractC1758160vkB> observableHide4 = c2311971FUy.LJIILIIL.hide();
                    Intrinsics.checkNotNullExpressionValue(observableHide4, "hide(...)");
                    Disposable disposableSubscribe7 = observableHide4.subscribe(new AConsumerS137S0100000_50(this, 13), c0mat);
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe7, "subscribe(...)");
                    this.LJJ.add(disposableSubscribe7);
                    this.LJIIJJI = c2311971FUy;
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.bj8);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 1040));
            this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.bj8);
            if (imageView != null && (i = this.LIZLLL.LJIIIIZZ.LIZ) != 0) {
                imageView.setImageResource(i);
            }
        }
        if (this.LIZLLL.LIZJ) {
            C1367470la2 c1367470la22 = this.LJIIIIZZ;
            if (c1367470la22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
                c1367470la22 = null;
            }
            c1367470la22.LIZLLL(null);
        } else {
            C1367470la2 c1367470la23 = this.LJIIIIZZ;
            if (c1367470la23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
                c1367470la23 = null;
            }
            c1367470la23.LJFF();
        }
        C1370390lek c1370390lek2 = this.LJIIIZ;
        if (c1370390lek2 != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList.add(new C568500MBh("", it2.next()));
            }
            ((ArrayList) c1370390lek2.LIZJ).clear();
            ((ArrayList) c1370390lek2.LIZJ).addAll(arrayList);
            ((InterfaceC1360770lPE) c1370390lek2.LJFF.getValue()).LJI(c1370390lek2.LIZJ);
            if (c1370390lek2.LIZ.getAdapter() != null) {
                c1370390lek2.LIZ.setAdapter(null);
            }
            c1370390lek2.LIZ.setAdapter(c1370390lek2.LIZIZ());
            if (i3 > 0) {
                c1370390lek2.LIZ.setCurrentItem(i3);
                return true;
            }
            if (i3 != 0) {
                return true;
            }
            c1370390lek2.LJI.onPageSelected(0);
            return true;
        }
        return true;
    }

    public PreviewView(ViewGroup root, LifecycleOwner lifecycle, C0MAG<InterfaceC568000M9j> c0mag, Function1<? super C2311871FUo, Unit> function1) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.LIZ = root;
        this.LIZIZ = lifecycle;
        this.LIZJ = c0mag;
        C2311871FUo c2311871FUo = new C2311871FUo(null);
        this.LIZLLL = c2311871FUo;
        this.LJ = CollectionsKt__CollectionsKt.mutableListOf(new C0MAK<InterfaceC568000M9j>() { // from class: X.0MAI
            @Override // X.C0MAK
            public final void LIZ(Object obj) throws Throwable {
                InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.getWidth() != 0 && data.getHeight() != 0) {
                    return;
                }
                C0MAH.LIZ(data);
            }
        });
        this.LJFF = new ArrayList();
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIILIIL = publishSubjectCreate;
        PublishSubject publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJIILJJIL = publishSubjectCreate2;
        PublishSubject publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.LJIILL = publishSubjectCreate3;
        PublishSubject publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.LJIILLIIL = publishSubjectCreate4;
        PublishSubject publishSubjectCreate5 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate5, "create(...)");
        this.LJIIZILJ = publishSubjectCreate5;
        PublishSubject publishSubjectCreate6 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate6, "create(...)");
        this.LJIJ = publishSubjectCreate6;
        this.LJIJJLI = true;
        this.LJJ = new CompositeDisposable();
        if (function1 != null) {
            function1.invoke(c2311871FUo);
        }
    }
}
