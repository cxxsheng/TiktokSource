package com.bytedance.ies.ugc.aha.util.recyclerview;

import X.C2397609Kx;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SimpleListAdapter extends ListAdapter<Object, RecyclerView.ViewHolder> {
    public final Map<Class<? extends Object>, SimpleItemViewBinder<Object, RecyclerView.ViewHolder>> b;
    public final C2397609Kx c;
    public final Map<Integer, SimpleItemViewBinder<Object, RecyclerView.ViewHolder>> d;

    public final SimpleItemViewBinder<Object, RecyclerView.ViewHolder> LLLLIL(int i) {
        return (SimpleItemViewBinder) MapsKt__MapsKt.getValue(this.d, Integer.valueOf(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return CollectionsKt___CollectionsKt.indexOf(this.b.keySet(), super.getItem(i).getClass());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LLLLIL(holder.getItemViewType()).onViewAttachedToWindow(holder);
        super.onViewAttachedToWindow(holder);
        this.c.LIZIZ(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LLLLIL(holder.getItemViewType()).onViewDetachedFromWindow(holder);
        super.onViewDetachedFromWindow(holder);
        this.c.LIZJ(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LLLLIL(holder.getItemViewType()).onViewRecycled(holder);
        super.onViewRecycled(holder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SimpleListAdapter(final Map<Class<? extends Object>, ? extends SimpleItemViewBinder<Object, ? super RecyclerView.ViewHolder>> viewBinders) {
        super(new DiffUtil.ItemCallback<Object>(viewBinders) { // from class: X.09LS
            public final Map<Class<? extends Object>, SimpleItemViewBinder<Object, RecyclerView.ViewHolder>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(viewBinders, "viewBinders");
                this.LIZ = viewBinders;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(Object oldItem, Object newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                SimpleItemViewBinder<Object, RecyclerView.ViewHolder> simpleItemViewBinder = this.LIZ.get(oldItem.getClass());
                if (simpleItemViewBinder != null) {
                    return simpleItemViewBinder.areContentsTheSame(oldItem, newItem);
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(Object oldItem, Object newItem) {
                SimpleItemViewBinder<Object, RecyclerView.ViewHolder> simpleItemViewBinder;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if (oldItem.getClass() != newItem.getClass() || (simpleItemViewBinder = this.LIZ.get(oldItem.getClass())) == null) {
                    return false;
                }
                return simpleItemViewBinder.areItemsTheSame(oldItem, newItem);
            }
        });
        Intrinsics.checkNotNullParameter(viewBinders, "viewBinders");
        this.b = viewBinders;
        this.c = new C2397609Kx();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(viewBinders.size()));
        for (Map.Entry entry : viewBinders.entrySet()) {
            linkedHashMap.put(Integer.valueOf(CollectionsKt___CollectionsKt.indexOf(this.b.values(), entry.getValue())), entry.getValue());
        }
        this.d = linkedHashMap;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return LLLLIL(i).createViewHolder(parent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SimpleItemViewBinder<Object, RecyclerView.ViewHolder> simpleItemViewBinderLLLLIL = LLLLIL(getItemViewType(i));
        Object item = getItem(i);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        simpleItemViewBinderLLLLIL.bindViewHolder(item, holder);
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    public final void onCurrentListChanged(List<Object> previousList, List<Object> currentList) {
        Intrinsics.checkNotNullParameter(previousList, "previousList");
        Intrinsics.checkNotNullParameter(currentList, "currentList");
        super.onCurrentListChanged(previousList, currentList);
        this.c.LIZLLL(currentList.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        SimpleItemViewBinder<Object, RecyclerView.ViewHolder> simpleItemViewBinderLLLLIL = LLLLIL(getItemViewType(i));
        Object item = getItem(i);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        simpleItemViewBinderLLLLIL.bindViewHolder(item, holder, payloads);
    }
}
