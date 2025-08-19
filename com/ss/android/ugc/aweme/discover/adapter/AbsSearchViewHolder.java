package com.ss.android.ugc.aweme.discover.adapter;

import X.C0YAK;
import X.C0YAL;
import X.C1184410gom;
import X.C868720Xvn;
import X.InterfaceC868740Xvp;
import X.InterfaceC869950Xxm;
import X.InterfaceC872790Y5q;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.discover.alading.SearchPlayMusicAladdinViewHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.search.components.absettings.SearchAutoPlayAlgorithmExperiment;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class AbsSearchViewHolder extends RecyclerView.ViewHolder implements InterfaceC869950Xxm, View.OnAttachStateChangeListener, InterfaceC868740Xvp {
    public FeedCardHost a;
    public ItemMobParam b;
    public boolean c;
    public final Lazy d;
    public a0 e;
    public final Lazy f;
    public final Lazy g;

    public ScrollStateObserver m2() {
        return null;
    }

    public boolean o2() {
        return this instanceof SearchPlayMusicAladdinViewHolder;
    }

    public a0 l2() {
        return this.e;
    }

    public View getView() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC868740Xvp
    public final C868720Xvn LJIJJ() {
        return (C868720Xvn) this.d.getValue();
    }

    public ItemMobParam LJJJIL() {
        ItemMobParam itemMobParam = this.b;
        if (itemMobParam == null) {
            ItemMobParam.LJLIL.getClass();
            return new ItemMobParam();
        }
        return itemMobParam;
    }

    public final Context getContext() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final FragmentActivity i2() {
        Activity activity = ViewUtils.getActivity(getView());
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (FragmentActivity) activity;
    }

    public final int j2() {
        FeedCardHost feedCardHost = this.a;
        if (feedCardHost != null) {
            return feedCardHost.getAdapterPosition();
        }
        return getAdapterPosition();
    }

    public final C0YAL k2() {
        return (C0YAL) this.g.getValue();
    }

    public final void p2() {
        a0 a0VarL2 = l2();
        if (a0VarL2 != null) {
            a0VarL2.LJIJJ((ScrollStateObserver) this.f.getValue());
        }
        this.c = false;
    }

    public void r2(a0 a0Var) {
        this.e = a0Var;
    }

    public final void q2(InterfaceC872790Y5q interfaceC872790Y5q) {
        k2().LIZIZ(interfaceC872790Y5q);
    }

    public final void h2(a0 a0Var) {
        if (!o2()) {
            r2(a0Var);
            this.c = true;
        }
    }

    public void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.b = param;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1184410gom.LIZIZ(itemView, LJJJIL());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsSearchViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        itemView.addOnAttachStateChangeListener(this);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(171));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 167));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 164));
    }

    public void onViewAttachedToWindow(View v) {
        a0 a0VarL2;
        Intrinsics.checkNotNullParameter(v, "v");
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1184410gom.LIZIZ(itemView, LJJJIL());
        if (SearchAutoPlayAlgorithmExperiment.LIZ() && this.c && (a0VarL2 = l2()) != null) {
            a0VarL2.LJIJI((ScrollStateObserver) this.f.getValue());
        }
    }

    public void onViewDetachedFromWindow(View v) {
        a0 a0VarL2;
        Intrinsics.checkNotNullParameter(v, "v");
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1184410gom.LIZJ(itemView);
        C0YAK c0yak = (C0YAK) ServiceManagerExt.getOrNull(C0YAK.class);
        if (c0yak != null) {
            c0yak.LIZ(null);
        }
        if (SearchAutoPlayAlgorithmExperiment.LIZ() && this.c && (a0VarL2 = l2()) != null) {
            a0VarL2.LJIJJ((ScrollStateObserver) this.f.getValue());
        }
    }
}
