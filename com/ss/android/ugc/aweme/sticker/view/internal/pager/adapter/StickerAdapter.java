package com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter;

import X.C0RWZ;
import X.C1825290xUS;
import X.C1825610xUy;
import X.C2314321Fbf;
import X.InterfaceC1825220xUL;
import X.InterfaceC1825620xUz;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class StickerAdapter<T> extends RecyclerView.Adapter<BaseStickerViewHolder<T>> {
    public final InterfaceC1825220xUL<T> a;
    public final C1825290xUS b;
    public final StickerAdapterManager<T, BaseStickerViewHolder<T>> c;
    public List<T> d;
    public int e;
    public T f;

    public void LLLLIL(BaseStickerViewHolder<T> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public final InterfaceC1825220xUL<T> getListViewModel() {
        return this.a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.d.size() + 2;
    }

    public final int LLLLJI(T t2) {
        return this.a.Zg(t2);
    }

    public boolean LLLLL(int i) {
        if (i == 0 || i == getItemCount() - 1) {
            return true;
        }
        return false;
    }

    public void LLLLLL(StickerAdapterManager registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        registerHeaderAndFooter(registry);
    }

    public void setData(List<? extends T> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.d = CollectionsKt___CollectionsKt.toMutableList((Collection) data);
        notifyDataSetChanged();
    }

    public BaseStickerViewHolder<T> LLLLLJLJLL(ViewGroup parent) {
        Function1<? super ViewGroup, ? extends View> function1;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1825290xUS c1825290xUS = this.b;
        if (c1825290xUS != null && (function1 = c1825290xUS.LJIIJ) != null) {
            return new BaseStickerViewHolder<>(function1.invoke(parent));
        }
        return new C0RWZ(parent, 5);
    }

    public BaseStickerViewHolder<T> LLLLLJIL(ViewGroup parent) {
        Function1<? super ViewGroup, ? extends View> function1;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1825290xUS c1825290xUS = this.b;
        if (c1825290xUS != null && (function1 = c1825290xUS.LJIIJJI) != null) {
            return new BaseStickerViewHolder<>(function1.invoke(parent));
        }
        return new C0RWZ(parent, 10);
    }

    public T getItem(int i) {
        if (i >= getItemCount()) {
            return null;
        }
        List<T> list = this.d;
        int i2 = 0;
        if (list == null || list.isEmpty()) {
            return null;
        }
        int iMin = Math.min(i - 1, this.d.size() - 1);
        List<T> list2 = this.d;
        if (iMin >= 0) {
            i2 = iMin;
        }
        return list2.get(i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        C1825290xUS c1825290xUS = this.b;
        if (c1825290xUS != null && c1825290xUS.LJIIL) {
            return;
        }
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup(this) { // from class: X.0xV0
                public final /* synthetic */ StickerAdapter<T> LIZ;

                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZ.LLLLL(i)) {
                        return ((GridLayoutManager) layoutManager).getSpanCount();
                    }
                    return 1;
                }

                {
                    this.LIZ = this;
                }
            });
        }
    }

    public final void registerHeaderAndFooter(InterfaceC1825620xUz<T, BaseStickerViewHolder<T>> registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        registry.LIZ(AFLambdaS353S0000000_1.get$arr$(427), new ALambdaS920S0100000_36(this, 499));
        registry.LIZ(new ALambdaS920S0100000_36(this, LivePhotoEditExperiments.DEFAULT), new ALambdaS920S0100000_36(this, 501));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Object next;
        StickerAdapterManager<T, BaseStickerViewHolder<T>> stickerAdapterManager = this.c;
        Iterator<T> it = stickerAdapterManager.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1825610xUy) next).LIZIZ.invoke(Integer.valueOf(i)).booleanValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1825610xUy c1825610xUy = (C1825610xUy) next;
        if (c1825610xUy != null) {
            Function function = c1825610xUy.LIZ;
            int i2 = c1825610xUy.LIZJ;
            if (stickerAdapterManager.LIZIZ.get(i2) == null) {
                stickerAdapterManager.LIZIZ.put(i2, function);
            }
            return i2;
        }
        "no factory is registered for this item type".toString();
        throw new IllegalArgumentException("no factory is registered for this item type");
    }

    public StickerAdapter(InterfaceC1825220xUL<T> listViewModel, C1825290xUS c1825290xUS) {
        Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
        this.a = listViewModel;
        this.b = c1825290xUS;
        StickerAdapterManager<T, BaseStickerViewHolder<T>> stickerAdapterManager = new StickerAdapterManager<>();
        LLLLLL(stickerAdapterManager);
        this.c = stickerAdapterManager;
        this.d = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLLIL, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(BaseStickerViewHolder<T> holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        T item = getItem(i);
        if (item == null) {
            return;
        }
        Pair<CommonDataState, Integer> pairUz0 = this.a.Uz0(item, C2314321Fbf.LIZIZ.LJIIL());
        holder.bind(item, pairUz0.getFirst(), pairUz0.getSecond(), i, this.e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        StickerAdapterManager<T, BaseStickerViewHolder<T>> stickerAdapterManager = this.c;
        stickerAdapterManager.getClass();
        if (stickerAdapterManager.LIZIZ.indexOfKey(i) >= 0) {
            Object obj = stickerAdapterManager.LIZIZ.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            BaseStickerViewHolder<T> baseStickerViewHolder = (BaseStickerViewHolder) ((Function1) obj).invoke(parent);
            LLLLIL(baseStickerViewHolder);
            return baseStickerViewHolder;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("no factory for viewType ");
        sb.append(i);
        sb.append(" is registered");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLLILLIL, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(BaseStickerViewHolder<T> holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!payloads.isEmpty()) {
            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) payloads);
            Pair<CommonDataState, Integer> pairUz0 = this.a.Uz0(objFirstOrNull, C2314321Fbf.LIZIZ.LJIIL());
            holder.bindWithPayloads(objFirstOrNull, pairUz0.getFirst(), pairUz0.getSecond());
            return;
        }
        super.onBindViewHolder(holder, i, payloads);
    }
}
