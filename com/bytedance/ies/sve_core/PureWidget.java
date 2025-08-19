package com.bytedance.ies.sve_core;

import X.C19672811rH;
import X.C19674011rT;
import X.C19674411rX;
import X.C19675111re;
import X.C19675311rg;
import X.InterfaceC19618211iT;
import X.InterfaceC19618411iV;
import X.InterfaceC19618611iX;
import X.InterfaceC19626311jm;
import X.InterfaceC19672311rC;
import X.InterfaceC19673611rP;
import X.InterfaceC19675411rh;
import X.InterfaceC19675511ri;
import X.InterfaceC673990QPa;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS116S0400000_39;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public abstract class PureWidget<P extends InterfaceC673990QPa> extends Widget implements InterfaceC19672311rC<P>, InterfaceC19673611rP<P> {
    public final Function1<PureWidget<P>, Unit> a;
    public final /* synthetic */ PureViewImplDelegate b;

    public PureWidget() {
        this(null);
    }

    @Override // X.InterfaceC19673611rP
    public final void Db(InterfaceC19675511ri interfaceC19675511ri) {
        this.b.Db(interfaceC19675511ri);
    }

    @Override // X.InterfaceC19673611rP
    public final PureWidget<P> LLZLI() {
        return this.b.LLZLI();
    }

    @Override // X.InterfaceC19673611rP
    public final PureViewImplDelegate a1(WidgetEffect widgetEffect, Function1 function1) {
        PureViewImplDelegate pureViewImplDelegate = this.b;
        pureViewImplDelegate.a1(widgetEffect, function1);
        return pureViewImplDelegate;
    }

    @Override // X.InterfaceC19673611rP
    public <S extends InterfaceC19626311jm> InterfaceC19673611rP<P> connectStore(C19674411rX<S> c19674411rX, Function1<? super InterfaceC19675511ri, ? extends InterfaceC19618211iT> function1, Function2<? super S, ? super P, ? extends P> function2) {
        PureViewImplDelegate pureViewImplDelegate = this.b;
        pureViewImplDelegate.connectStore(c19674411rX, function1, function2);
        return pureViewImplDelegate;
    }

    @Override // X.InterfaceC19673611rP
    public final <P, T> void k2(P p, Function1<? super P, ? extends T> function1, Function2<? super T, ? super T, Boolean> function2, Function1<? super T, Unit> function12) {
        this.b.k2(p, function1, function2, function12);
    }

    @Override // X.InterfaceC19673611rP
    public final void k4(InterfaceC19675511ri interfaceC19675511ri) {
        this.b.k4(interfaceC19675511ri);
    }

    @Override // X.InterfaceC19673611rP
    public InterfaceC19673611rP<P> load(PureWidget<?> pureWidget, Integer num, ViewGroup viewGroup) {
        PureViewImplDelegate pureViewImplDelegate = this.b;
        pureViewImplDelegate.load(pureWidget, num, viewGroup);
        return pureViewImplDelegate;
    }

    public void nf() {
        this.b.nf();
    }

    public Store obtainStore() {
        return this.b.LIZJ();
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC19673611rP
    public void sendIntent(InterfaceC19675511ri interfaceC19675511ri) {
        this.b.sendIntent(interfaceC19675511ri);
    }

    @Override // X.InterfaceC19673611rP
    public void update(P p) {
        this.b.update(p);
    }

    @Override // X.InterfaceC19673611rP
    public <S extends InterfaceC19626311jm> Pair<InterfaceC19618411iV<S>, Function1<InterfaceC19626311jm, Unit>> useState(C19674411rX<S> c19674411rX, S s) {
        return this.b.useState(c19674411rX, s);
    }

    public void onUnMount() {
        nf();
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        super.onCreate();
        onMount();
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        onUnMount();
    }

    public P props() {
        return this.b.b;
    }

    public void Lg() {
        View contentView = this.contentView;
        Intrinsics.checkExpressionValueIsNotNull(contentView, "contentView");
        contentView.setVisibility(0);
    }

    public void hide() {
        View contentView = this.contentView;
        Intrinsics.checkExpressionValueIsNotNull(contentView, "contentView");
        contentView.setVisibility(8);
    }

    public void onMount() {
        Function1<PureWidget<P>, Unit> function1 = this.a;
        if (function1 != null) {
            function1.invoke(this);
        }
        PureViewImplDelegate pureViewImplDelegate = this.b;
        pureViewImplDelegate.getClass();
        pureViewImplDelegate.LIZLLL(C19675111re.LIZ);
        pureViewImplDelegate.i = true;
    }

    @Override // X.InterfaceC19672311rC
    public List<InterfaceC19672311rC<?>> og() {
        List<Widget> list;
        WidgetManager widgetManager = this.subWidgetManager;
        if (widgetManager != null && (list = widgetManager.widgets) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof PureWidget) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    public void unLoad() {
        WidgetManager widgetManager;
        WidgetManager widgetManager2;
        PureViewImplDelegate pureViewImplDelegate = this.b;
        WeakReference<WidgetManager> weakReference = pureViewImplDelegate.f;
        if (weakReference != null && (widgetManager2 = weakReference.get()) != null) {
            widgetManager2.unload(pureViewImplDelegate.LLZLI());
            return;
        }
        PureWidget<?> pureWidget = pureViewImplDelegate.c;
        if (pureWidget == null || (widgetManager = pureWidget.subWidgetManager) == null) {
            return;
        }
        widgetManager.unload(pureViewImplDelegate.LLZLI());
    }

    public void bf(P p) {
        J4(p);
        afterUpdate(p);
    }

    public PureWidget(Object obj) {
        PureViewImplDelegate pureViewImplDelegate = new PureViewImplDelegate();
        this.b = pureViewImplDelegate;
        this.a = null;
        pureViewImplDelegate.a = this;
    }

    public void afterUpdate(P p) {
        PureViewImplDelegate pureViewImplDelegate = this.b;
        pureViewImplDelegate.b = p;
        pureViewImplDelegate.LIZLLL(C19675311rg.LIZ);
    }

    public <C extends InterfaceC19618611iX> C useConstant(C19672811rH<C> c19672811rH) {
        return (C) this.b.LIZJ().bl1(c19672811rH, null);
    }

    public final void Kg(Function1<? super InterfaceC19675411rh, Unit> function1) {
        Iterator it = ((ArrayList) this.b.e).iterator();
        while (it.hasNext()) {
            function1.invoke(((C19674011rT) it.next()).LIZ);
        }
    }

    public <S extends InterfaceC19626311jm> InterfaceC19673611rP<P> bindState(C19674411rX<S> c19674411rX, S s) {
        PureViewImplDelegate pureViewImplDelegate = this.b;
        ((ArrayList) pureViewImplDelegate.h).add(c19674411rX);
        pureViewImplDelegate.LIZJ().useState(c19674411rX, null, s);
        return pureViewImplDelegate;
    }

    public InterfaceC19673611rP<P> load(PureWidget<?> pureWidget, int i) {
        PureViewImplDelegate pureViewImplDelegate = this.b;
        pureViewImplDelegate.c = pureWidget;
        pureViewImplDelegate.d = pureWidget.b.d;
        pureWidget.enableSubWidgetManager();
        Widget.WidgetCallback widgetCallback = pureWidget.widgetCallback;
        Intrinsics.checkExpressionValueIsNotNull(widgetCallback, "parent.widgetCallback");
        WidgetManager widgetManager = widgetCallback.getWidgetManager();
        Intrinsics.checkExpressionValueIsNotNull(widgetManager, "parent.widgetCallback.widgetManager");
        FragmentManager fragmentManager = widgetManager.getFragmentManager();
        if (fragmentManager != null) {
            fragmentManager.unregisterFragmentLifecycleCallbacks(pureWidget.subWidgetManager.parentDestroyedCallback);
        }
        WidgetManager widgetManager2 = pureWidget.subWidgetManager;
        Widget widget = pureViewImplDelegate.a;
        if (widget == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widget");
        }
        widgetManager2.load(i, widget, false);
        return pureViewImplDelegate;
    }

    public final <S extends InterfaceC19626311jm, A extends InterfaceC19618211iT> InterfaceC19673611rP<P> Ig(C19674411rX<S> c19674411rX, Function2<? super S, ? super A, ? extends S> function2, S s) {
        PureViewImplDelegate pureViewImplDelegate = this.b;
        ((ArrayList) pureViewImplDelegate.h).add(c19674411rX);
        pureViewImplDelegate.LIZJ().useState(c19674411rX, function2, s);
        return pureViewImplDelegate;
    }

    public final <S extends InterfaceC19626311jm, A extends InterfaceC19618211iT> Pair<InterfaceC19618411iV<S>, Function1<InterfaceC19618211iT, Unit>> th(C19674411rX<S> c19674411rX, Function2<? super S, ? super A, ? extends S> function2, S s) {
        Store storeLIZJ = this.b.LIZJ();
        return new Pair<>(storeLIZJ.useState(c19674411rX, function2, s), new ALambdaS512S0200000_39(storeLIZJ, c19674411rX, 165));
    }

    public <S extends InterfaceC19626311jm, C extends InterfaceC19618611iX> InterfaceC19673611rP<P> Jg(C19674411rX<S> c19674411rX, C19672811rH<C> c19672811rH, Function1<? super InterfaceC19675511ri, ? extends InterfaceC19618211iT> function1, Function3<? super S, ? super C, ? super P, ? extends P> function3) {
        PureViewImplDelegate pureViewImplDelegate = this.b;
        Object obj = pureViewImplDelegate.d;
        if (obj == null) {
            Widget widget = pureViewImplDelegate.a;
            if (widget == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widget");
            }
            obj = widget.context;
        }
        if ((obj instanceof LifecycleOwner) && !pureViewImplDelegate.k.containsKey(c19674411rX)) {
            pureViewImplDelegate.k.put(c19674411rX, Boolean.TRUE);
            if (function1 != null) {
                pureViewImplDelegate.j.put(c19674411rX, new ALambdaS116S0400000_39(function1, pureViewImplDelegate.LIZJ(), pureViewImplDelegate, c19674411rX, 5));
            }
            ((ArrayList) pureViewImplDelegate.g).add(pureViewImplDelegate.useState(c19674411rX, null).getFirst().LIZ((LifecycleOwner) obj, new ALambdaS262S0300000_39(pureViewImplDelegate, function3, pureViewImplDelegate.LIZJ().bl1(c19672811rH, null), 22)));
        }
        return pureViewImplDelegate;
    }
}
