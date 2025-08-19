package com.ss.android.ugc.aweme.trends.viewholder;

import X.C1075010dyK;
import X.C1334120kiF;
import X.C1335260kk5;
import Y.ACListenerS53S0100000_16;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.highperformanceview.layout.MeasureOnceFrameLayout;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailAwemeViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class TrendsDetailStatusViewHolder extends TrendsDetailBaseViewHolder<C1335260kk5> {
    public final FrameLayout i;
    public final int j;
    public boolean k;
    public final OwnerViewModelLazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13658m;
    public final Lazy n;
    public final View o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final List<View> f13659t;
    public boolean u;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder, X.AbstractC1078560e43
    public final void i2() {
        super.i2();
        C1335260kk5 c1335260kk5 = (C1335260kk5) this.g;
        if (c1335260kk5 == null) {
            return;
        }
        this.u = true;
        this.i.setVisibility(0);
        int i = C1334120kiF.LIZ[c1335260kk5.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    this.u = false;
                    l2(null);
                    return;
                } else if (c1335260kk5.LIZ()) {
                    if (!this.u) {
                        return;
                    }
                    l2(this.o);
                    return;
                } else {
                    if (!this.u) {
                        return;
                    }
                    l2((View) this.p.getValue());
                    return;
                }
            }
            if (c1335260kk5.LIZ()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.f13658m.getValue(), new ACListenerS53S0100000_16(this, 136));
                if (!this.u) {
                    return;
                }
                l2((View) this.f13658m.getValue());
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.s.getValue(), new ACListenerS53S0100000_16(this, 137));
            if (!this.u) {
                return;
            }
            l2((View) this.s.getValue());
            return;
        }
        if (c1335260kk5.LIZ()) {
            if (!this.u) {
                return;
            }
            l2((View) this.q.getValue());
        } else {
            if (!this.u) {
                return;
            }
            l2((View) this.r.getValue());
        }
    }

    public final void l2(View view) {
        int i = 8;
        boolean z = true;
        if (!this.k) {
            for (View view2 : this.f13659t) {
                view2.setVisibility(8);
                this.i.addView(view2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.i, new RecyclerView.LayoutParams(-1, -2));
            ((DmtLoadingLayout) this.r.getValue()).setStartAnimationAfterAttach(true);
            this.k = true;
        }
        for (View view3 : this.f13659t) {
            if (Intrinsics.areEqual(view3, view)) {
                view3.setVisibility(0);
                z = false;
            } else {
                view3.setVisibility(8);
            }
        }
        FrameLayout frameLayout = this.i;
        if (!z) {
            i = 0;
        }
        frameLayout.setVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TrendsDetailStatusViewHolder(Context context, C1075010dyK<TrendsDetailActivityPageData> vhContext) {
        super(new MeasureOnceFrameLayout(context, null), vhContext);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        this.i = (FrameLayout) view;
        this.j = context.getResources().getDimensionPixelSize(R.dimen.default_list_loadmore_height);
        this.l = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailAwemeViewModel.class), new ALambdaS859S0100000_28(this, 1011), null);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 442));
        this.f13658m = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(context, 1013));
        this.n = lazy2;
        Object value = lazy2.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        View view2 = (View) value;
        this.o = view2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS553S0200000_28(context, this, 103));
        this.p = lazy3;
        Lazy lazy4 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(context, 1012));
        this.q = lazy4;
        Lazy lazy5 = LazyKt__LazyJVMKt.lazy(new ALambdaS553S0200000_28(context, this, 102));
        this.r = lazy5;
        Lazy lazy6 = LazyKt__LazyJVMKt.lazy(new ALambdaS553S0200000_28(context, this, 101));
        this.s = lazy6;
        this.f13659t = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{lazy.getValue(), lazy6.getValue(), lazy4.getValue(), lazy5.getValue(), view2, lazy3.getValue()});
    }
}
