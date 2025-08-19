package com.bytedance.ies.sve_core;

import X.AbstractC19674311rW;
import X.C19673711rQ;
import X.C19673811rR;
import X.C19674011rT;
import X.C19674211rV;
import X.C19674411rX;
import X.C19675111re;
import X.C19675211rf;
import X.C19675311rg;
import X.InterfaceC19618211iT;
import X.InterfaceC19618411iV;
import X.InterfaceC19626311jm;
import X.InterfaceC19672311rC;
import X.InterfaceC19673611rP;
import X.InterfaceC19675511ri;
import X.InterfaceC19676011rn;
import X.InterfaceC673990QPa;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS116S0400000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PureViewImplDelegate<P extends InterfaceC673990QPa> implements InterfaceC19673611rP<P> {
    public Widget a;
    public P b;
    public PureWidget<?> c;
    public Fragment d;
    public WeakReference<WidgetManager> f;
    public boolean i;
    public final List<C19674011rT> e = new ArrayList();
    public final List<InterfaceC19676011rn> g = new ArrayList();
    public final List<C19674411rX<?>> h = new ArrayList();
    public final Map<C19674411rX<?>, Function1<InterfaceC19675511ri, Unit>> j = new LinkedHashMap();
    public final Map<C19674411rX<?>, Boolean> k = new LinkedHashMap();

    public final Pair<InterfaceC19673611rP<?>, Boolean> LIZ() {
        PureWidget<?> pureWidget = this.c;
        if (pureWidget != null) {
            return pureWidget.b.LIZ();
        }
        return new Pair<>(this, Boolean.FALSE);
    }

    @Override // X.InterfaceC19673611rP
    public final PureWidget<P> LLZLI() {
        Widget widget = this.a;
        if (widget == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widget");
        }
        if (!(widget instanceof PureWidget)) {
            widget = null;
        }
        return (PureWidget) widget;
    }

    public final Store LIZJ() {
        Store storeObtainStore;
        Store storeLIZLLL;
        Fragment fragment = this.d;
        if (fragment != null && (storeLIZLLL = C19673711rQ.LIZLLL(fragment)) != null) {
            return storeLIZLLL;
        }
        PureWidget<?> pureWidget = this.c;
        if (pureWidget != null && (storeObtainStore = pureWidget.obtainStore()) != null) {
            return storeObtainStore;
        }
        Widget widget = this.a;
        if (widget == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widget");
        }
        if (widget.context instanceof FragmentActivity) {
            Widget widget2 = this.a;
            if (widget2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widget");
            }
            Context context = widget2.context;
            if (context != null) {
                ComponentActivity componentActivity = (ComponentActivity) context;
                ViewModel viewModel = new ViewModelProvider(componentActivity, ViewModelProvider.AndroidViewModelFactory.getInstance(componentActivity.getApplication())).get((Class<ViewModel>) Store.class);
                Intrinsics.checkExpressionValueIsNotNull(viewModel, "ViewModelProvider(this,\n…tion))[Store::class.java]");
                return (Store) viewModel;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
        }
        throw new RuntimeException("activity must FragmentActivity");
    }

    @Override // X.InterfaceC19673611rP
    public final void nf() {
        List<InterfaceC19672311rC<?>> listOg;
        LIZLLL(C19675211rf.LIZ);
        LifecycleOwner lifecycleOwner = this.a;
        if (lifecycleOwner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widget");
        }
        if (!(lifecycleOwner instanceof InterfaceC19672311rC)) {
            lifecycleOwner = null;
        }
        InterfaceC19672311rC interfaceC19672311rC = (InterfaceC19672311rC) lifecycleOwner;
        if (interfaceC19672311rC != null && (listOg = interfaceC19672311rC.og()) != null) {
            Iterator<T> it = listOg.iterator();
            while (it.hasNext()) {
                InterfaceC19672311rC interfaceC19672311rC2 = (InterfaceC19672311rC) it.next();
                if (interfaceC19672311rC2 instanceof InterfaceC19673611rP) {
                    ((InterfaceC19673611rP) interfaceC19672311rC2).nf();
                }
            }
        }
        Iterator it2 = ((ArrayList) this.g).iterator();
        while (it2.hasNext()) {
            ((InterfaceC19676011rn) it2.next()).dispose();
        }
        Iterator it3 = ((ArrayList) this.h).iterator();
        while (it3.hasNext()) {
            LIZJ().al1((C19674411rX) it3.next());
        }
        ((ArrayList) this.h).clear();
        ((LinkedHashMap) this.k).clear();
        ((LinkedHashMap) this.j).clear();
        ((ArrayList) this.g).clear();
        this.f = null;
        ((ArrayList) this.e).clear();
        this.d = null;
        this.c = null;
        this.b = null;
    }

    @Override // X.InterfaceC19673611rP
    public final void Db(InterfaceC19675511ri interfaceC19675511ri) {
        Fragment fragmentFindFragmentByTag;
        FragmentManager childFragmentManager;
        Fragment fragment = this.d;
        Fragment fragment2 = null;
        if (fragment != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
            fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("EFFECT_FRAGMENT_TAG");
        } else {
            fragmentFindFragmentByTag = null;
        }
        if (fragmentFindFragmentByTag instanceof C19673811rR) {
            fragment2 = fragmentFindFragmentByTag;
        }
        C19673811rR c19673811rR = (C19673811rR) fragment2;
        if (c19673811rR != null) {
            c19673811rR.uV(interfaceC19675511ri);
        }
    }

    @Override // X.InterfaceC19673611rP
    public final void update(P p) {
        LifecycleOwner lifecycleOwner = this.a;
        if (lifecycleOwner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widget");
        }
        if (!(lifecycleOwner instanceof InterfaceC19672311rC)) {
            lifecycleOwner = null;
        }
        InterfaceC19672311rC interfaceC19672311rC = (InterfaceC19672311rC) lifecycleOwner;
        if (interfaceC19672311rC != null) {
            interfaceC19672311rC.bf(p);
        }
    }

    public final void LIZLLL(AbstractC19674311rW abstractC19674311rW) {
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            C19674011rT c19674011rT = (C19674011rT) it.next();
            if (abstractC19674311rW instanceof C19675111re) {
                c19674011rT.LIZ.LIZIZ();
            } else if (abstractC19674311rW instanceof C19675311rg) {
                c19674011rT.LIZ.getClass();
            } else if (abstractC19674311rW instanceof C19675211rf) {
                c19674011rT.LIZ.LIZJ();
            }
        }
    }

    @Override // X.InterfaceC19673611rP
    public final void k4(InterfaceC19675511ri interfaceC19675511ri) {
        List<InterfaceC19672311rC<?>> listOg;
        for (C19674011rT c19674011rT : this.e) {
            if ((interfaceC19675511ri instanceof C19675111re) || (interfaceC19675511ri instanceof C19675311rg) || (interfaceC19675511ri instanceof C19675211rf)) {
                return;
            } else {
                c19674011rT.LIZ.LIZ(c19674011rT.LIZIZ.invoke(interfaceC19675511ri));
            }
        }
        LifecycleOwner lifecycleOwner = this.a;
        if (lifecycleOwner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widget");
        }
        if (!(lifecycleOwner instanceof InterfaceC19672311rC)) {
            lifecycleOwner = null;
        }
        InterfaceC19672311rC interfaceC19672311rC = (InterfaceC19672311rC) lifecycleOwner;
        if (interfaceC19672311rC != null && (listOg = interfaceC19672311rC.og()) != null) {
            Iterator<T> it = listOg.iterator();
            while (it.hasNext()) {
                InterfaceC19672311rC interfaceC19672311rC2 = (InterfaceC19672311rC) it.next();
                if (interfaceC19672311rC2 instanceof InterfaceC19673611rP) {
                    ((InterfaceC19673611rP) interfaceC19672311rC2).k4(interfaceC19675511ri);
                }
            }
        }
    }

    @Override // X.InterfaceC19673611rP
    public final void sendIntent(InterfaceC19675511ri interfaceC19675511ri) {
        Fragment fragmentFindFragmentByTag;
        FragmentManager supportFragmentManager;
        Iterator it = ((LinkedHashMap) this.j).values().iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(interfaceC19675511ri);
        }
        if (interfaceC19675511ri.isGlobal()) {
            Pair<InterfaceC19673611rP<?>, Boolean> pairLIZ = LIZ();
            InterfaceC19673611rP<?> first = pairLIZ.getFirst();
            boolean zBooleanValue = pairLIZ.getSecond().booleanValue();
            first.k4(interfaceC19675511ri);
            if (!zBooleanValue) {
                first.Db(interfaceC19675511ri);
                Widget widget = this.a;
                if (widget == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("widget");
                }
                Context context = widget.context;
                Fragment fragment = null;
                if (!(context instanceof FragmentActivity)) {
                    context = null;
                }
                FragmentActivity fragmentActivity = (FragmentActivity) context;
                if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("EFFECT_FRAGMENT_TAG");
                } else {
                    fragmentFindFragmentByTag = null;
                }
                if (fragmentFindFragmentByTag instanceof C19673811rR) {
                    fragment = fragmentFindFragmentByTag;
                }
                C19673811rR c19673811rR = (C19673811rR) fragment;
                if (c19673811rR != null) {
                    c19673811rR.uV(interfaceC19675511ri);
                    return;
                }
                return;
            }
            return;
        }
        k4(interfaceC19675511ri);
    }

    @Override // X.InterfaceC19673611rP
    public final PureViewImplDelegate a1(WidgetEffect widgetEffect, Function1 function1) {
        widgetEffect.b = new C19674211rV(this);
        ((ArrayList) this.e).add(new C19674011rT(widgetEffect, function1));
        if (this.i) {
            widgetEffect.LIZIZ();
        }
        return this;
    }

    @Override // X.InterfaceC19673611rP
    public final <S extends InterfaceC19626311jm> Pair<InterfaceC19618411iV<S>, Function1<InterfaceC19626311jm, Unit>> useState(C19674411rX<S> c19674411rX, S s) {
        Store storeLIZJ = LIZJ();
        return new Pair<>(storeLIZJ.useState(c19674411rX, null, s), new ALambdaS512S0200000_39(storeLIZJ, c19674411rX, 166));
    }

    public final PureViewImplDelegate LIZIZ(ViewGroup viewGroup, Fragment fragment, Integer num) {
        WidgetManager widgetManager;
        this.d = fragment;
        WeakReference<WidgetManager> weakReference = this.f;
        ViewGroup viewGroup2 = null;
        if (weakReference == null || weakReference.get() == null) {
            if (viewGroup == null && num != null) {
                View view = fragment.getView();
                if (view != null) {
                    viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, num.intValue());
                }
                viewGroup = viewGroup2;
            }
            this.f = new WeakReference<>(WidgetManager.of(fragment, viewGroup));
        }
        WeakReference<WidgetManager> weakReference2 = this.f;
        if (weakReference2 != null && (widgetManager = weakReference2.get()) != null) {
            if (num == null) {
                widgetManager.load(viewGroup, (Widget) LLZLI(), false);
            } else {
                widgetManager.load(num.intValue(), (Widget) LLZLI(), false);
                return this;
            }
        }
        return this;
    }

    @Override // X.InterfaceC19673611rP
    public final <S extends InterfaceC19626311jm> InterfaceC19673611rP<P> connectStore(C19674411rX<S> c19674411rX, Function1<? super InterfaceC19675511ri, ? extends InterfaceC19618211iT> function1, Function2<? super S, ? super P, ? extends P> function2) {
        Object obj = this.d;
        if (obj == null) {
            Widget widget = this.a;
            if (widget == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widget");
            }
            obj = widget.context;
        }
        if (!(obj instanceof LifecycleOwner)) {
            return this;
        }
        if (function1 != null) {
            this.j.put(c19674411rX, new ALambdaS116S0400000_39(function1, LIZJ(), this, c19674411rX, 4));
        }
        if (this.k.containsKey(c19674411rX)) {
            return this;
        }
        this.k.put(c19674411rX, Boolean.TRUE);
        ((ArrayList) this.g).add(useState(c19674411rX, null).getFirst().LIZ((LifecycleOwner) obj, new ALambdaS512S0200000_39(this, function2, 164)));
        return this;
    }

    @Override // X.InterfaceC19673611rP
    public final InterfaceC19673611rP<P> load(PureWidget<?> pureWidget, Integer num, ViewGroup viewGroup) {
        this.c = pureWidget;
        this.d = pureWidget.b.d;
        pureWidget.enableSubWidgetManager();
        Widget.WidgetCallback widgetCallback = pureWidget.widgetCallback;
        Intrinsics.checkExpressionValueIsNotNull(widgetCallback, "parent.widgetCallback");
        WidgetManager widgetManager = widgetCallback.getWidgetManager();
        Intrinsics.checkExpressionValueIsNotNull(widgetManager, "parent.widgetCallback.widgetManager");
        FragmentManager fragmentManager = widgetManager.getFragmentManager();
        if (fragmentManager != null) {
            fragmentManager.unregisterFragmentLifecycleCallbacks(pureWidget.subWidgetManager.parentDestroyedCallback);
        }
        if (num != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, num.intValue());
            Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "parentView.findViewById(id)");
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        WidgetManager widgetManager2 = pureWidget.subWidgetManager;
        Widget widget = this.a;
        if (widget == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widget");
        }
        widgetManager2.load(viewGroup, widget, false);
        return this;
    }

    @Override // X.InterfaceC19673611rP
    public final <P, T> void k2(P p, Function1<? super P, ? extends T> function1, Function2<? super T, ? super T, Boolean> function2, Function1<? super T, Unit> function12) {
        T tInvoke;
        T tInvoke2 = function1.invoke(p);
        if (tInvoke2 != null) {
            P p2 = this.b;
            if (p2 == null) {
                function12.invoke(tInvoke2);
                return;
            }
            if (Intrinsics.areEqual(p2, p)) {
                return;
            }
            P p3 = this.b;
            if (!(p3 instanceof Object) || p3 == null || (tInvoke = function1.invoke(p3)) == null || !function2.invoke(tInvoke, tInvoke2).booleanValue()) {
                function12.invoke(tInvoke2);
            }
        }
    }
}
