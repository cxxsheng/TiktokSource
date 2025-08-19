package com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base;

import X.AbstractC2204171B8i;
import X.C0ME3;
import X.C1230110i0U;
import X.C2204191B8k;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.event.monitor.C2CardMonitorAction;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes42.dex */
public abstract class C2Card extends C2Section {
    public final String i = "unknown";
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 295));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(391));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 164));

    /* renamed from: m, reason: collision with root package name */
    public final C2204191B8k f8795m = new IC2ClickListener() { // from class: X.1B8k
        @Override // com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
        public final void onClick(C2Model c2Model, C2ItemViewHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            this.a.LJJI();
        }

        @Override // com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
        public final boolean onLongClick(C2Model c2Model, C2ItemViewHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            return this.a.LJJIIJ();
        }
    };

    public float LJJIJIL() {
        return 0.0f;
    }

    public float LJJIJLIJ() {
        return 1.0f;
    }

    public boolean LJJIL() {
        return false;
    }

    public abstract boolean LJJIZ(Aweme aweme);

    public String LJJIJIIJIL() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIJI() {
        return (List) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final void LJJIIZ() {
        C1230110i0U c1230110i0U = new C1230110i0U(LJIJ(), C2CardMonitorAction.ON_VIEW_ATTACHED, this.b, null, 0L, null, null, 120);
        super.LJJIIZ();
        C0ME3 c0me3LJIL = LJIL();
        c1230110i0U.LIZ();
        c0me3LJIL.M70(c1230110i0U, IDispatcher.EventType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final void LJJIIZI() {
        C1230110i0U c1230110i0U = new C1230110i0U(LJIJ(), C2CardMonitorAction.ON_VIEW_DETACHED, this.b, null, 0L, null, null, 120);
        super.LJJIIZI();
        C0ME3 c0me3LJIL = LJIL();
        c1230110i0U.LIZ();
        c0me3LJIL.M70(c1230110i0U, IDispatcher.EventType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final void LJJIJ() {
        C1230110i0U c1230110i0U = new C1230110i0U(LJIJ(), C2CardMonitorAction.ON_VIEW_RECYCLED, this.b, null, 0L, null, null, 120);
        super.LJJIJ();
        C0ME3 c0me3LJIL = LJIL();
        c1230110i0U.LIZ();
        c0me3LJIL.M70(c1230110i0U, IDispatcher.EventType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final void LJJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1230110i0U c1230110i0U = new C1230110i0U(LJIJ(), C2CardMonitorAction.BIND_DATA, aweme, null, 0L, null, null, 120);
        super.LJJ(aweme);
        C0ME3 c0me3LJIL = LJIL();
        c1230110i0U.LIZ();
        c0me3LJIL.M70(c1230110i0U, IDispatcher.EventType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final void LJJIIJZLJL(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        C1230110i0U c1230110i0U = new C1230110i0U(LJIJ(), C2CardMonitorAction.ON_VIEW_CREATED, null, null, 0L, null, null, 124);
        super.LJJIIJZLJL(itemView);
        C0ME3 c0me3LJIL = LJIL();
        c1230110i0U.LIZ();
        c0me3LJIL.M70(c1230110i0U, IDispatcher.EventType.NONE);
    }

    public final <PRESENTER extends AbstractC2204171B8i> PRESENTER LJJIJL(KClass<PRESENTER> clazz) {
        Object next;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator it = ((List) this.l.getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (clazz.isInstance(next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof AbstractC2204171B8i)) {
            return null;
        }
        return (PRESENTER) next;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final View LJIILLIIL(LayoutInflater layoutInflater, int i, ViewGroup viewParent, boolean z) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        C1230110i0U c1230110i0U = new C1230110i0U(LJIJ(), C2CardMonitorAction.ON_CREATE_VIEW, null, null, 0L, null, null, 124);
        View viewLJIILLIIL = super.LJIILLIIL(layoutInflater, i, viewParent, z);
        C0ME3 c0me3LJIL = LJIL();
        c1230110i0U.LIZ();
        c0me3LJIL.M70(c1230110i0U, IDispatcher.EventType.NONE);
        LJIJ().k = viewLJIILLIIL;
        return viewLJIILLIIL;
    }
}
