package com.bytedance.android.window.shop.holder;

import X.C0NL0;
import X.C0NL6;
import X.C0NPE;
import X.C596250NKa;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.lynx.service.model.LynxServiceError;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowGroupHolder<A extends C0NPE, B extends C0NPE> extends C0NL6<C0NL0> implements IECLynxCardLifeCycle {
    public final C0NL6<A> r;
    public final C0NL6<B> s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7320t;
    public final Lazy u;

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onRealSuccess() {
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onDestroy() {
        IECLynxCardLifeCycle.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onFirstScreen() {
        IECLynxCardLifeCycle.DefaultImpls.onFirstScreen(this);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onLoadStart() {
        IECLynxCardLifeCycle.DefaultImpls.onLoadStart(this);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onLoadSuccess() {
        IECLynxCardLifeCycle.DefaultImpls.onLoadSuccess(this);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onRuntimeReady() {
        IECLynxCardLifeCycle.DefaultImpls.onRuntimeReady(this);
    }

    @Override // X.C0NL6
    public final void p2() {
        this.r.p2();
        this.s.p2();
    }

    @Override // X.C0NL6
    public final boolean o2() {
        if (!this.r.o2() && !this.s.o2()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void createViewDuration(long j) {
        IECLynxCardLifeCycle.DefaultImpls.createViewDuration(this, j);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onCreateKitViewEnd(long j) {
        IECLynxCardLifeCycle.DefaultImpls.onCreateKitViewEnd(this, j);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onPreCreateView(boolean z) {
        IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onReceivedError(LynxServiceError lynxServiceError) {
        IECLynxCardLifeCycle.DefaultImpls.onReceivedError(this, lynxServiceError);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTimingSetup(Map<String, ? extends Object> map) {
        IECLynxCardLifeCycle.DefaultImpls.onTimingSetup(this, map);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
        IECLynxCardLifeCycle.DefaultImpls.onTimingSetupPref(this, eCLynxCardPerfSession);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
        IECLynxCardLifeCycle.DefaultImpls.onTimingUpdatePref(this, eCLynxCardPerfSession);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void useCache(String str) {
        IECLynxCardLifeCycle.DefaultImpls.useCache(this, str);
    }

    @Override // X.C0NL6
    public final void l2(C0NPE c0npe) {
        C0NL0 vo = (C0NL0) c0npe;
        Intrinsics.checkNotNullParameter(vo, "vo");
        C0NL6<A> c0nl6 = this.r;
        C0NPE vo2 = vo.j;
        c0nl6.getClass();
        Intrinsics.checkNotNullParameter(vo2, "vo");
        c0nl6.l2(vo2);
        C0NL6<B> c0nl62 = this.s;
        C0NPE vo3 = vo.k;
        c0nl62.getClass();
        Intrinsics.checkNotNullParameter(vo3, "vo");
        c0nl62.l2(vo3);
    }

    @Override // X.C0NL6
    public final Rect m2(int i) {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        int spanIndex = ((StaggeredGridLayoutManager.LayoutParams) layoutParams).getSpanIndex();
        if (o2()) {
            return new Rect(C596250NKa.LIZ(12), 0, C596250NKa.LIZ(12), C596250NKa.LIZ(8));
        }
        if (spanIndex % 2 == 1) {
            return new Rect(C596250NKa.LIZ(Double.valueOf(4.5d)), 0, C596250NKa.LIZ(12), C596250NKa.LIZ(9));
        }
        return new Rect(C596250NKa.LIZ(12), 0, C596250NKa.LIZ(Double.valueOf(4.5d)), C596250NKa.LIZ(9));
    }

    public final void q2(WindowLayoutType layoutType) {
        WindowGroupHolder windowGroupHolder;
        WindowGroupHolder windowGroupHolder2;
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        C0NL6<A> c0nl6 = this.r;
        if ((c0nl6 instanceof WindowGroupHolder) && (windowGroupHolder2 = (WindowGroupHolder) c0nl6) != null) {
            windowGroupHolder2.q2(layoutType);
        }
        C0NL6<B> c0nl62 = this.s;
        if ((c0nl62 instanceof WindowGroupHolder) && (windowGroupHolder = (WindowGroupHolder) c0nl62) != null) {
            windowGroupHolder.q2(layoutType);
        }
        for (WindowLynxHolder windowLynxHolder : (List) this.f7320t.getValue()) {
            windowLynxHolder.getClass();
            windowLynxHolder.A = layoutType;
        }
        if (!((List) this.u.getValue()).isEmpty()) {
            List list = (List) this.u.getValue();
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((C0NL6) it.next()).o2()) {
                        List list2 = (List) this.u.getValue();
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (!((C0NL6) it2.next()).o2()) {
                                    return;
                                }
                            }
                        }
                        for (WindowLynxHolder windowLynxHolder2 : (List) this.f7320t.getValue()) {
                            WindowLayoutType windowLayoutType = WindowLayoutType.SINGLECOLUMN;
                            windowLynxHolder2.getClass();
                            Intrinsics.checkNotNullParameter(windowLayoutType, "<set-?>");
                            windowLynxHolder2.A = windowLayoutType;
                        }
                        return;
                    }
                }
            }
            for (WindowLynxHolder windowLynxHolder3 : (List) this.f7320t.getValue()) {
                WindowLayoutType windowLayoutType2 = WindowLayoutType.DOUBLECOLUMN;
                windowLynxHolder3.getClass();
                Intrinsics.checkNotNullParameter(windowLayoutType2, "<set-?>");
                windowLynxHolder3.A = windowLayoutType2;
            }
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTransDataTime(long j, long j2) {
        IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
    }

    public WindowGroupHolder(C0NL6<A> firstHolder, C0NL6<B> secondHolder) {
        Intrinsics.checkNotNullParameter(firstHolder, "firstHolder");
        Intrinsics.checkNotNullParameter(secondHolder, "secondHolder");
        LinearLayout linearLayout = new LinearLayout(firstHolder.itemView.getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(firstHolder.itemView);
        linearLayout.addView(new View(firstHolder.itemView.getContext()), 0, C596250NKa.LIZ(9));
        linearLayout.addView(secondHolder.itemView);
        super(linearLayout);
        this.r = firstHolder;
        this.s = secondHolder;
        this.f7320t = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 555));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 556));
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onLoadFailed(ECLynxCardErrorType eCLynxCardErrorType, Integer num, String str) {
        IECLynxCardLifeCycle.DefaultImpls.onLoadFailed(this, eCLynxCardErrorType, num, str);
    }
}
