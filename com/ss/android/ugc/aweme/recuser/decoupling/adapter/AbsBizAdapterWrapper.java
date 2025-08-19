package com.ss.android.ugc.aweme.recuser.decoupling.adapter;

import X.C192315105m;
import X.InterfaceC19334510do;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.recuser.core.utils.RecUserUtilsKt;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS135S0101000_36;
import kotlin.jvm.internal.ALambdaS84S0201000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public abstract class AbsBizAdapterWrapper<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final InterfaceC19334510do<T> a;
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> b;
    public int c;
    public boolean d;

    public final int LLLLIL() {
        if (!this.d) {
            return Math.max(0, this.b.getItemCount() - this.a.LJIIL());
        }
        return this.b.getItemCount();
    }

    public void LLLLL() {
        if (this.d) {
            return;
        }
        int iLJIIL = this.a.LJIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryAddBizFooter: hideCount=");
        sb.append(iLJIIL);
        C192315105m.LIZJ(StringBuilderCache.release(sb));
        if (iLJIIL > 0) {
            this.d = true;
            this.b.notifyItemRangeInserted(this.c, iLJIIL);
        }
    }

    public void LLLLLIL() {
        if (!this.d) {
            return;
        }
        int iLJIIL = this.a.LJIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryRemoveBizFooter: bizAdapter.itemCount=");
        sb.append(this.b.getItemCount());
        sb.append(", hideCount=");
        sb.append(iLJIIL);
        C192315105m.LIZJ(StringBuilderCache.release(sb));
        if (iLJIIL > 0 && this.b.getItemCount() > iLJIIL) {
            this.d = false;
            RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.b;
            adapter.notifyItemRangeRemoved(adapter.getItemCount() - iLJIIL, iLJIIL);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.b.getItemViewType(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.b.onAttachedToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.b.onDetachedFromRecyclerView(recyclerView);
    }

    public AbsBizAdapterWrapper(InterfaceC19334510do<T> mBizHost) {
        Intrinsics.checkNotNullParameter(mBizHost, "mBizHost");
        this.a = mBizHost;
        this.b = mBizHost.LJ();
        this.d = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final boolean onFailedToRecycleView(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Boolean bool = (Boolean) RecUserUtilsKt.LIZIZ(this.b, new ALambdaS922S0100000_38(holder, 842));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        RecUserUtilsKt.LIZIZ(this.b, new ALambdaS920S0100000_36(holder, 470));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        RecUserUtilsKt.LIZIZ(this.b, new ALambdaS920S0100000_36(holder, 471));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        RecUserUtilsKt.LIZIZ(this.b, new ALambdaS920S0100000_36(holder, 472));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        RecyclerView.ViewHolder viewHolderOnCreateViewHolder = this.b.onCreateViewHolder(parent, i);
        Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateViewHolder, "onCreateViewHolder(...)");
        return viewHolderOnCreateViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        RecUserUtilsKt.LIZIZ(this.b, new ALambdaS135S0101000_36(holder, i, 5));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        RecUserUtilsKt.LIZIZ(this.b, new ALambdaS84S0201000_36(holder, (RecyclerView.ViewHolder) i, (int) payloads, (List<Object>) 3));
    }

    public static Pair LLLLJI(int i, int i2, int i3) {
        if (i2 >= i) {
            return null;
        }
        if (i2 + i3 > i) {
            return new Pair(Integer.valueOf(i2), Integer.valueOf(i - i2));
        }
        return new Pair(Integer.valueOf(i2), Integer.valueOf(i3));
    }
}
