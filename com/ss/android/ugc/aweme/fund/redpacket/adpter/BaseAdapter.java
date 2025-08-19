package com.ss.android.ugc.aweme.fund.redpacket.adpter;

import X.InterfaceC1829040xaV;
import X.InterfaceC1829060xaX;
import android.animation.ValueAnimator;
import android.os.Build;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class BaseAdapter<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    public boolean b;
    public boolean c;
    public InterfaceC1829060xaX d;
    public RecyclerView e;
    public String f;
    public Integer g;
    public boolean h;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(436));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 243));

    public final List<InterfaceC1829040xaV> getData() {
        return (List) this.a.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getData().size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.e = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.e = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(VH holder) {
        LinearLayoutManager linearLayoutManager;
        InterfaceC1829060xaX interfaceC1829060xaX;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (!this.b) {
            return;
        }
        RecyclerView recyclerView = this.e;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null && linearLayoutManager.findLastVisibleItemPosition() >= getData().size() - 4 && (interfaceC1829060xaX = this.d) != null) {
            interfaceC1829060xaX.LJII();
        }
    }

    public void LLLLJI(List<InterfaceC1829040xaV> list, boolean z) {
        if (list == null) {
            return;
        }
        getData().clear();
        getData().addAll(list);
        this.b = z;
        notifyDataSetChanged();
    }

    public final void LLLLIL(Integer num, boolean z, String cid, boolean z2) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.f = cid;
        if (z && Build.VERSION.SDK_INT >= 26) {
            z = ValueAnimator.areAnimatorsEnabled();
        }
        this.c = z;
        this.g = num;
        this.h = z2;
    }
}
