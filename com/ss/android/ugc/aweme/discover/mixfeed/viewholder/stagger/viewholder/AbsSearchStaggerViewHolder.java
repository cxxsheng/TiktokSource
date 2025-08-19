package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder;

import X.C1184410gom;
import X.C868720Xvn;
import X.C878160YQh;
import X.InterfaceC868740Xvp;
import X.InterfaceC869950Xxm;
import X.InterfaceC887930Ylg;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class AbsSearchStaggerViewHolder extends RecyclerView.ViewHolder implements InterfaceC869950Xxm, View.OnAttachStateChangeListener, InterfaceC868740Xvp, InterfaceC887930Ylg {
    public FeedCardHost a;
    public ItemMobParam b;
    public boolean c;
    public final Lazy d;
    public final Lazy e;
    public boolean f;
    public final Lazy g;

    @Override // X.InterfaceC887930Ylg
    public final void LLLLIILLL() {
    }

    @Override // X.InterfaceC887930Ylg
    public final void LLLZ(int i, Boolean bool) {
    }

    @Override // X.InterfaceC887930Ylg
    public final void N0() {
    }

    @Override // X.InterfaceC887930Ylg
    public final void Q(int i) {
    }

    @Override // X.InterfaceC887930Ylg
    public final void T1() {
    }

    @Override // X.InterfaceC887930Ylg
    public void l0() {
    }

    @Override // X.InterfaceC887930Ylg
    public final void p1(AwemeStatus awemeStatus, UrlModel urlModel, int i, int i2) {
    }

    @Override // X.InterfaceC887930Ylg
    public void y(Aweme aweme) {
    }

    @Override // X.InterfaceC868740Xvp
    public final C868720Xvn LJIJJ() {
        return (C868720Xvn) this.d.getValue();
    }

    @Override // X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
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

    public final int h2() {
        FeedCardHost feedCardHost = this.a;
        if (feedCardHost != null) {
            return feedCardHost.getAdapterPosition();
        }
        return getAdapterPosition();
    }

    public void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.b = param;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1184410gom.LIZIZ(itemView, LJJJIL());
    }

    public void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.c = true;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1184410gom.LIZIZ(itemView, LJJJIL());
    }

    public void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.c = false;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1184410gom.LIZJ(itemView);
        C878160YQh.LIZ.LIZ(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsSearchStaggerViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        itemView.addOnAttachStateChangeListener(this);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(281));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 491));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 490));
    }
}
