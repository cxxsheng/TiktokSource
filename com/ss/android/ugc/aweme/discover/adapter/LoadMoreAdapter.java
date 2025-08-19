package com.ss.android.ugc.aweme.discover.adapter;

import X.AbstractC20287314Jo;
import X.C20287514Jq;
import X.InterfaceC20287414Jp;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.xiaomi.camera.sdk.bean.Mode;
import java.util.List;

/* loaded from: classes36.dex */
public final class LoadMoreAdapter<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public int a = 1;
    public final RecyclerView.Adapter<VH> b;
    public final InterfaceC20287414Jp c;
    public C20287514Jq d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.getItemCount() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z) {
        this.b.setHasStableIds(z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final boolean onFailedToRecycleView(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof AbstractC20287314Jo) {
            return super.onFailedToRecycleView(viewHolder);
        }
        return this.b.onFailedToRecycleView(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof AbstractC20287314Jo) {
            super.onViewAttachedToWindow(viewHolder);
        } else {
            this.b.onViewAttachedToWindow(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof AbstractC20287314Jo) {
            super.onViewDetachedFromWindow(viewHolder);
        } else {
            this.b.onViewDetachedFromWindow(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof AbstractC20287314Jo) {
            super.onViewRecycled(viewHolder);
        } else {
            this.b.onViewRecycled(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void registerAdapterDataObserver(RecyclerView.AdapterDataObserver adapterDataObserver) {
        super.registerAdapterDataObserver(adapterDataObserver);
        this.b.registerAdapterDataObserver(adapterDataObserver);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void unregisterAdapterDataObserver(RecyclerView.AdapterDataObserver adapterDataObserver) {
        super.unregisterAdapterDataObserver(adapterDataObserver);
        this.b.unregisterAdapterDataObserver(adapterDataObserver);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        if (i < this.b.getItemCount()) {
            return this.b.getItemId(i);
        }
        return super.getItemId(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i < this.b.getItemCount()) {
            return this.b.getItemViewType(i);
        }
        return Mode.BOKEH;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.b.onDetachedFromRecyclerView(recyclerView);
        C20287514Jq c20287514Jq = this.d;
        if (c20287514Jq != null) {
            c20287514Jq.getClass();
            this.d = null;
        }
        super.onDetachedFromRecyclerView(recyclerView);
    }

    public final void LLLLJI(int i) {
        if (i != 0 && i != 1 && i != 3 && i != 2) {
            throw new IllegalArgumentException("state must be one of STATE_OK, STATE_LOADING, STATE_EMPTY and STATE_ERROR.");
        }
        if (this.a != i) {
            this.a = i;
            notifyItemChanged(getItemCount() - 1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        if (this.d == null && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            C20287514Jq c20287514Jq = new C20287514Jq();
            this.d = c20287514Jq;
            c20287514Jq.LIZ = recyclerView;
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            c20287514Jq.LIZIZ = gridLayoutManager;
            c20287514Jq.LIZJ = gridLayoutManager.getSpanSizeLookup();
            c20287514Jq.LIZIZ.setSpanSizeLookup(c20287514Jq);
        }
        this.b.onAttachedToRecyclerView(recyclerView);
    }

    public LoadMoreAdapter(RecyclerView.Adapter adapter, InterfaceC20287414Jp interfaceC20287414Jp) {
        this.b = adapter;
        this.c = interfaceC20287414Jp;
    }

    public static <VH extends RecyclerView.ViewHolder> LoadMoreAdapter<VH> LLLLIL(RecyclerView.Adapter<VH> adapter, InterfaceC20287414Jp interfaceC20287414Jp) {
        adapter.getClass();
        if (!(adapter instanceof LoadMoreAdapter)) {
            if (interfaceC20287414Jp == null) {
                interfaceC20287414Jp = new InterfaceC20287414Jp() { // from class: X.14Jn
                    @Override // X.InterfaceC20287414Jp
                    public final AbstractC20287314Jo LIZ(ViewGroup viewGroup) {
                        return new AbstractC20287314Jo(new C04AV(viewGroup.getContext())) { // from class: X.14Jm
                            public final C04AV a;

                            {
                                super(c04av);
                                this.a = c04av;
                            }

                            @Override // X.AbstractC20287314Jo
                            public final void h2(int i) {
                                this.a.setState(i);
                            }
                        };
                    }
                };
            }
            return new LoadMoreAdapter<>(adapter, interfaceC20287414Jp);
        }
        throw new IllegalArgumentException("LoadMoreAdapter can't wrap itself.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (i < this.b.getItemCount()) {
            this.b.onBindViewHolder(viewHolder, i);
        } else {
            ((AbstractC20287314Jo) viewHolder).h2(this.a);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 65298) {
            return this.c.LIZ(viewGroup);
        }
        return this.b.onCreateViewHolder(viewGroup, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        if (i < this.b.getItemCount()) {
            this.b.onBindViewHolder(viewHolder, i, list);
        } else {
            super.onBindViewHolder(viewHolder, i, list);
        }
    }
}
