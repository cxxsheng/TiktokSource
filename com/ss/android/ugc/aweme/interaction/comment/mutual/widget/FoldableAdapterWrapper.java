package com.ss.android.ugc.aweme.interaction.comment.mutual.widget;

import X.AnonymousClass0938;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.interaction.comment.mutual.widget.FoldableArrowVH;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes45.dex */
public final class FoldableAdapterWrapper extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public RecyclerView a;
    public RecyclerView.Adapter<RecyclerView.ViewHolder> b;
    public int e;
    public Function0<Unit> g;
    public Function1<? super Boolean, Unit> h;
    public boolean c = true;
    public boolean d = true;
    public int f = UserPublishActiveness.INVALID_VALUE;

    public final Integer LLLLIL() {
        RecyclerView.LayoutManager layoutManager;
        GridLayoutManager gridLayoutManager;
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (!(layoutManager instanceof GridLayoutManager) || (gridLayoutManager = (GridLayoutManager) layoutManager) == null) {
            return null;
        }
        return Integer.valueOf(gridLayoutManager.getSpanCount());
    }

    public final boolean LLLLJI() {
        Integer numLLLLIL = LLLLIL();
        if (numLLLLIL == null) {
            return false;
        }
        int iIntValue = numLLLLIL.intValue();
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.b;
        if (adapter == null) {
            return false;
        }
        if (iIntValue * RangesKt___RangesKt.coerceAtLeast(0, this.e) >= adapter.getItemCount() && !this.d) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int itemCount;
        Integer numLLLLIL = LLLLIL();
        if (numLLLLIL != null) {
            int iIntValue = numLLLLIL.intValue();
            RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.b;
            if (adapter == null || (itemCount = adapter.getItemCount()) <= 0) {
                return 0;
            }
            if (!LLLLJI()) {
                return itemCount;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, this.e) * iIntValue;
            if (this.c) {
                return Math.min(itemCount + 1, iCoerceAtLeast);
            }
            return Math.min(iIntValue * RangesKt___RangesKt.coerceAtLeast(this.f, RangesKt___RangesKt.coerceAtLeast(0, this.e)), itemCount + 1);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.b;
        if (adapter != null) {
            adapter.onViewAttachedToWindow(holder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.b;
        if (adapter != null) {
            adapter.onViewAttachedToWindow(holder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.a = recyclerView;
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.b;
        if (adapter != null) {
            adapter.onAttachedToRecyclerView(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.b;
        if (adapter != null) {
            adapter.onDetachedFromRecyclerView(recyclerView);
        }
        this.a = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.b;
        if (adapter == null || adapter.getItemCount() <= 0) {
            return -10000;
        }
        if (i < getItemCount() - 2) {
            return adapter.getItemViewType(i);
        }
        if (!LLLLJI()) {
            return adapter.getItemViewType(i);
        }
        getItemCount();
        if (i == getItemCount() - 1) {
            return -9999;
        }
        return adapter.getItemViewType(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        FoldableArrowVH foldableArrowVH;
        FoldableArrowVH.State state;
        Intrinsics.checkNotNullParameter(holder, "holder");
        switch (getItemViewType(i)) {
            case -10000:
            case -9998:
                break;
            case -9999:
                if ((holder instanceof FoldableArrowVH) && (foldableArrowVH = (FoldableArrowVH) holder) != null) {
                    Integer numLLLLIL = LLLLIL();
                    if (numLLLLIL != null) {
                        if (getItemCount() < numLLLLIL.intValue() * RangesKt___RangesKt.coerceAtLeast(this.f, RangesKt___RangesKt.coerceAtLeast(0, this.e))) {
                            RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.b;
                            if (adapter != null) {
                                if (getItemCount() - (LLLLJI() ? 1 : 0) < adapter.getItemCount() || this.d) {
                                }
                            }
                            state = FoldableArrowVH.State.DOWN;
                        }
                        state = FoldableArrowVH.State.UP;
                    } else {
                        state = FoldableArrowVH.State.DOWN;
                    }
                    foldableArrowVH.h2(state);
                    break;
                }
                break;
            default:
                RecyclerView.Adapter<RecyclerView.ViewHolder> adapter2 = this.b;
                if (adapter2 != null) {
                    adapter2.onBindViewHolder(holder, i);
                    break;
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (i) {
            case -10000:
                final View view = new View(parent.getContext());
                return new AnonymousClass0938(view) { // from class: X.093B
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(view);
                        Intrinsics.checkNotNullParameter(view, "v");
                    }
                };
            case -9999:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d82, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new FoldableArrowVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ALambdaS835S0100000_4(this, 341), new ALambdaS888S0100000_4(this, 303));
            case -9998:
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final DuxTextView duxTextView = new DuxTextView(context, null, 0);
                duxTextView.setText("...");
                return new AnonymousClass0938(duxTextView) { // from class: X.093A
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(duxTextView);
                        Intrinsics.checkNotNullParameter(duxTextView, "v");
                    }
                };
            default:
                RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.b;
                RecyclerView.ViewHolder viewHolderOnCreateViewHolder = null;
                if (adapter != null) {
                    viewHolderOnCreateViewHolder = adapter.onCreateViewHolder(parent, i);
                }
                if (!(viewHolderOnCreateViewHolder instanceof AnonymousClass0938) || viewHolderOnCreateViewHolder == null) {
                    final View view2 = new View(parent.getContext());
                    return new AnonymousClass0938(view2) { // from class: X.093B
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(view2);
                            Intrinsics.checkNotNullParameter(view2, "v");
                        }
                    };
                }
                return viewHolderOnCreateViewHolder;
        }
    }
}
