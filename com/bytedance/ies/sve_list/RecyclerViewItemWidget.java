package com.bytedance.ies.sve_list;

import X.C19672811rH;
import X.C19674411rX;
import X.InterfaceC19618211iT;
import X.InterfaceC19618611iX;
import X.InterfaceC19626311jm;
import X.InterfaceC19673111rK;
import X.InterfaceC19673611rP;
import X.InterfaceC19675511ri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.sve_core.PureViewImplDelegate;
import com.bytedance.ies.sve_core.PureWidget;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS158S0400000_39;
import kotlin.jvm.internal.ALambdaS64S0500000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public abstract class RecyclerViewItemWidget<P extends InterfaceC19673111rK> extends PureWidget<P> {
    public final List<Function0<Object>> c;
    public final List<Function0<Object>> d;
    public String e;
    public P f;
    public final SVEAdapter<? super P, ?> g;
    public final Function1<RecyclerViewItemWidget<P>, Object> h;

    @Override // com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public boolean xh() {
        return true;
    }

    public RecyclerViewItemWidget() {
        this(null, null);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public void onMount() {
        super.onMount();
        Function1<RecyclerViewItemWidget<P>, Object> function1 = this.h;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public void onUnMount() {
        super.onUnMount();
        PureViewImplDelegate pureViewImplDelegate = this.b;
        ((LinkedHashMap) pureViewImplDelegate.k).clear();
        ((LinkedHashMap) pureViewImplDelegate.j).clear();
        ((ArrayList) pureViewImplDelegate.g).clear();
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    /* renamed from: wh, reason: merged with bridge method [inline-methods] */
    public void afterUpdate(P p) {
        super.afterUpdate(p);
        this.f = p;
        if (!Intrinsics.areEqual(this.e, p.getId())) {
            this.e = p.getId();
            PureViewImplDelegate pureViewImplDelegate = this.b;
            ((LinkedHashMap) pureViewImplDelegate.k).clear();
            ((LinkedHashMap) pureViewImplDelegate.j).clear();
            ((ArrayList) pureViewImplDelegate.g).clear();
            Iterator it = ((ArrayList) this.d).iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
            Iterator it2 = ((ArrayList) this.c).iterator();
            while (it2.hasNext()) {
                ((Function0) it2.next()).invoke();
            }
            Kg(new ALambdaS923S0100000_39(this, 437));
        }
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, X.InterfaceC19672311rC
    /* renamed from: zh, reason: merged with bridge method [inline-methods] */
    public void bf(P p) {
        SVEAdapter<? super P, ?> sVEAdapter;
        J4(p);
        afterUpdate(p);
        String str = this.e;
        if (str != null && (sVEAdapter = this.g) != null) {
            Collection collection = sVEAdapter.b;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
            Iterator it = ((ArrayList) collection).iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                InterfaceC19673111rK interfaceC19673111rK = (InterfaceC19673111rK) next;
                if (Intrinsics.areEqual(interfaceC19673111rK.getId(), str)) {
                    if ((!Intrinsics.areEqual(interfaceC19673111rK, p)) && !interfaceC19673111rK.LIZIZ(p)) {
                        interfaceC19673111rK = p;
                    } else {
                        return;
                    }
                }
                arrayList.add(interfaceC19673111rK);
                i = i2;
            }
            ((ArrayList) sVEAdapter.b).clear();
            ((ArrayList) sVEAdapter.b).addAll(arrayList);
        }
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final InterfaceC19673611rP<P> load(PureWidget<?> pureWidget, int i) {
        throw new IllegalStateException("recyclerViewItemWidget中不支持该方法，请使用重载函数传入contentView");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerViewItemWidget(SVEAdapter<? super P, ?> sVEAdapter, Function1<? super RecyclerViewItemWidget<P>, ? extends Object> function1) {
        super(null);
        this.g = sVEAdapter;
        this.h = function1;
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, X.InterfaceC19673611rP
    public final <S extends InterfaceC19626311jm> InterfaceC19673611rP<P> connectStore(C19674411rX<S> c19674411rX, Function1<? super InterfaceC19675511ri, ? extends InterfaceC19618211iT> function1, Function2<? super S, ? super P, ? extends P> function2) {
        ((ArrayList) this.c).add(new ALambdaS158S0400000_39(this, c19674411rX, function1, function2, 7));
        return this;
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final <S extends InterfaceC19626311jm, C extends InterfaceC19618611iX> InterfaceC19673611rP<P> Jg(C19674411rX<S> c19674411rX, C19672811rH<C> c19672811rH, Function1<? super InterfaceC19675511ri, ? extends InterfaceC19618211iT> function1, Function3<? super S, ? super C, ? super P, ? extends P> function3) {
        ((ArrayList) this.c).add(new ALambdaS64S0500000_39(this, c19674411rX, c19672811rH, function1, function3, 2));
        return this;
    }

    public static final /* synthetic */ PureViewImplDelegate vh(RecyclerViewItemWidget recyclerViewItemWidget, C19674411rX c19674411rX, C19672811rH c19672811rH, Function1 function1, Function3 function3) {
        return (PureViewImplDelegate) super.Jg(c19674411rX, c19672811rH, function1, function3);
    }
}
