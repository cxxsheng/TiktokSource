package com.ss.android.ugc.aweme.common.adapter;

import X.AbstractC1334170kiK;
import Y.AObjectS745S0100000_26;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class BaseAdapter<T> extends AbstractC1334170kiK {
    public static final /* synthetic */ int w = 0;
    public List<T> mItems;
    public int v;

    public List<T> getData() {
        return this.mItems;
    }

    public BaseAdapter() {
        this(false);
    }

    public void clearData() {
        List<T> list = this.mItems;
        if (list != null) {
            list.clear();
            notifyDataSetChanged();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public int getBasicItemCount() {
        List<T> list = this.mItems;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void LLLLLZIL(List<T> list) {
        this.mItems = list;
    }

    public void setData(List<T> list) {
        this.mItems = list;
        notifyDataSetChanged();
    }

    public BaseAdapter(boolean z) {
        if (z && !hasObservers()) {
            setHasStableIds(true);
        }
        registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0hlV
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                BaseAdapter baseAdapter = this.LIZ;
                baseAdapter.v = baseAdapter.getItemCount();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                BaseAdapter baseAdapter = this.LIZ;
                baseAdapter.v = baseAdapter.getItemCount();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                BaseAdapter baseAdapter = this.LIZ;
                baseAdapter.v = baseAdapter.getItemCount();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                BaseAdapter baseAdapter = this.LIZ;
                baseAdapter.v = baseAdapter.getItemCount();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                BaseAdapter baseAdapter = this.LIZ;
                baseAdapter.v = baseAdapter.getItemCount();
            }
        });
    }

    public void LLLLZ(List<T> list) {
        this.mItems = list;
        int itemCount = getItemCount() - this.v;
        if (itemCount < 0) {
            notifyDataSetChanged();
        } else {
            notifyItemRangeInserted(0, itemCount);
        }
    }

    public void addData(List<T> list) {
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        if (this.mItems == null) {
            this.mItems = new ArrayList();
        }
        this.mItems.addAll(list);
        notifyDataSetChanged();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onShowFooterChanged(boolean z) {
        if (z) {
            notifyItemInserted(getItemCount() - 1);
        } else {
            notifyItemRemoved(getItemCount());
        }
        this.v = getItemCount();
    }

    public void LLLLZI(List<T> list) {
        this.mItems = list;
        int itemCount = getItemCount() - this.v;
        if (itemCount < 0) {
            notifyDataSetChanged();
        } else if (isShowFooter()) {
            notifyItemRangeInserted(this.v - 1, itemCount);
            notifyItemChanged(getItemCount() - 1);
        } else {
            notifyItemRangeInserted(this.v, itemCount);
        }
    }

    public final void LLLLLZ(int i, Object obj) {
        if (this.mItems == null) {
            this.mItems = new ArrayList();
        }
        this.mItems.add(i, obj);
        notifyItemInserted(i);
    }

    public void LLLLLZL(final List<T> list, Function2<T, T, Boolean> function2) {
        List<T> list2 = this.mItems;
        if (list2 != null && !list2.isEmpty()) {
            final List<T> list3 = this.mItems;
            Objects.requireNonNull(function2);
            final AObjectS745S0100000_26 aObjectS745S0100000_26 = new AObjectS745S0100000_26(function2, 1);
            DiffUtil.calculateDiff(new DiffUtil.Callback(list3, list, aObjectS745S0100000_26) { // from class: X.0hlU
                public final List<T> a;
                public final List<T> b;
                public final Function2<T, T, Boolean> c;

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areContentsTheSame(int i, int i2) {
                    return true;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getNewListSize() {
                    return this.b.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getOldListSize() {
                    return this.a.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areItemsTheSame(int i, int i2) {
                    return this.c.invoke(this.a.get(i), this.b.get(i2)).booleanValue();
                }

                {
                    Intrinsics.checkNotNullParameter(list3, "oldList");
                    Intrinsics.checkNotNullParameter(list, "items");
                    Intrinsics.checkNotNullParameter(aObjectS745S0100000_26, "callBack");
                    this.a = list3;
                    this.b = list;
                    this.c = aObjectS745S0100000_26;
                }
            }).dispatchUpdatesTo(this);
            LLLLLZIL(list);
            return;
        }
        setData(list);
    }
}
