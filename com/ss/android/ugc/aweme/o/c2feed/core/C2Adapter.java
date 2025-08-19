package com.ss.android.ugc.aweme.o.c2feed.core;

import X.AbstractC988200biJ;
import X.AbstractC988210biK;
import X.C09CB;
import X.C0MES;
import X.C14CV;
import X.C1B85;
import X.C1B86;
import X.C2203901B7h;
import X.InterfaceC1700700uFV;
import X.InterfaceC986930bgG;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ContextExtKt;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.mob.C2FeedCardMonitor;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class C2Adapter extends C14CV<C2ItemViewHolder> {
    public final C2203901B7h b;
    public final ArrayList<C1B85> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<C2Model> mDataList = this.b.LIZ.getMDataList();
        if (mDataList != null) {
            return mDataList.size();
        }
        return 0;
    }

    public AbsCard LLLLL(int i) {
        return this.b.LIZIZ(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.c.clear();
    }

    public C2Adapter(C2203901B7h cardManager) {
        Intrinsics.checkNotNullParameter(cardManager, "cardManager");
        this.b = cardManager;
        this.c = new ArrayList<>();
    }

    public final void LLLLIL(C1B85 c1b85) {
        ArrayList<C1B85> arrayList = this.c;
        if (c1b85 != null && !arrayList.contains(c1b85)) {
            Intrinsics.checkNotNull(c1b85);
            arrayList.add(c1b85);
        }
    }

    public final void LLLLLLL(C1B85 c1b85) {
        ArrayList<C1B85> arrayList = this.c;
        if (c1b85 != null && arrayList.contains(c1b85)) {
            Intrinsics.checkNotNull(c1b85);
            arrayList.remove(c1b85);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        Object orNull;
        List<C2Model> mDataList = this.b.LIZ.getMDataList();
        if (mDataList != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(mDataList, i)) != null) {
            return orNull.hashCode();
        }
        return 0L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        C2Model c2Model;
        List<C2Model> mDataList = this.b.LIZ.getMDataList();
        if (mDataList != null) {
            c2Model = (C2Model) CollectionsKt___CollectionsKt.getOrNull(mDataList, i);
        } else {
            c2Model = null;
        }
        return this.b.LIZJ(c2Model);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLLLJ, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.i2();
        Iterator<C1B85> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onViewRecycled(holder);
        }
    }

    @Override // X.C14CV, androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLLJLJLL, reason: merged with bridge method [inline-methods] */
    public void onViewAttachedToWindow(C2ItemViewHolder holder) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
        if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
            AbsCard absCardLLLLL = LLLLL(getItemViewType(holder.getLayoutPosition()));
            absCardLLLLL.onViewAttachedToWindow(holder.getMCurrentData(), holder);
            if ((absCardLLLLL instanceof C0MES) || (absCardLLLLL instanceof C09CB) || (absCardLLLLL instanceof AbstractC988200biJ) || holder.h2()) {
                layoutParams.setFullSpan(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, layoutParams);
            }
        }
        ((PriorityQueue) this.b.LIZ.w.getValue()).add(Integer.valueOf(holder.getAdapterPosition()));
        Iterator<C1B85> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(holder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLLL, reason: merged with bridge method [inline-methods] */
    public void onViewDetachedFromWindow(C2ItemViewHolder holder) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        ((PriorityQueue) this.b.LIZ.w.getValue()).remove(Integer.valueOf(holder.getAdapterPosition()));
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if ((layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) && layoutParams != null) {
            Integer num = holder.c;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            LLLLL(getItemViewType(iIntValue)).onViewDetachedFromWindow(holder.getMCurrentData(), holder);
        }
        Iterator<C1B85> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZ(holder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLLIL, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C2ItemViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LLLLJI(holder, i, null);
        holder.bind();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLLJIL, reason: merged with bridge method [inline-methods] */
    public C2ItemViewHolder onCreateViewHolder(int i, ViewGroup parent) {
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        C2ItemViewHolder c2ItemViewHolder;
        Intrinsics.checkNotNullParameter(parent, "parent");
        System.currentTimeMillis();
        AbsCard absCardLLLLL = LLLLL(i);
        C2FeedCardMonitor c2FeedCardMonitor = absCardLLLLL.getC2FeedCardMonitor();
        if (c2FeedCardMonitor.LIZ != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            c2FeedCardMonitor.LIZJ = System.currentTimeMillis();
            c2FeedCardMonitor.LJI = false;
        }
        if (absCardLLLLL instanceof C1B86) {
            c2ItemViewHolder = ((C1B86) absCardLLLLL).LIZIZ(parent);
        } else {
            if (absCardLLLLL instanceof InterfaceC986930bgG) {
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = ((InterfaceC986930bgG) absCardLLLLL).LIZJ(context, parent);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), absCardLLLLL.layoutId(), parent, false);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            absCardLLLLL.onCreateCard(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            if (absCardLLLLL instanceof InterfaceC1700700uFV) {
                c2ItemViewHolder = ((InterfaceC1700700uFV) absCardLLLLL).LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, absCardLLLLL);
            } else if (absCardLLLLL instanceof AbstractC988210biK) {
                c2ItemViewHolder = ((AbstractC988210biK) absCardLLLLL).LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, absCardLLLLL);
                c2ItemViewHolder.e = absCardLLLLL;
                c2ItemViewHolder.f = absCardLLLLL;
            } else {
                c2ItemViewHolder = new C2ItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, absCardLLLLL);
                c2ItemViewHolder.e = absCardLLLLL;
                c2ItemViewHolder.f = absCardLLLLL;
            }
        }
        View itemView = c2ItemViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        absCardLLLLL.onHolderCreated(itemView, c2ItemViewHolder);
        Iterator<C1B85> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(c2ItemViewHolder);
        }
        C2FeedCardMonitor c2FeedCardMonitor2 = absCardLLLLL.getC2FeedCardMonitor();
        if (c2FeedCardMonitor2.LIZ != null) {
            c2FeedCardMonitor2.LIZLLL = System.currentTimeMillis();
        }
        return c2ItemViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLLILLIL, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C2ItemViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        Object obj = payloads.get(0);
        if (obj instanceof C2FeedPayloads) {
            LLLLJI(holder, i, (C2FeedPayloads) obj);
        } else {
            onBindViewHolder(holder, i);
        }
    }

    public void LLLLJI(C2ItemViewHolder holder, int i, C2FeedPayloads c2FeedPayloads) {
        C2Model c2Model;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(i);
        List<C2Model> mDataList = this.b.LIZ.getMDataList();
        LifecycleCoroutineScope lifecycleScope = null;
        if (mDataList != null) {
            c2Model = (C2Model) CollectionsKt___CollectionsKt.getOrNull(mDataList, i);
        } else {
            c2Model = null;
        }
        AbsCard absCardLLLLL = LLLLL(itemViewType);
        holder.b = c2Model;
        holder.c = Integer.valueOf(i);
        if (c2Model != null) {
            if (c2FeedPayloads == null) {
                C2FeedCardMonitor c2FeedCardMonitor = absCardLLLLL.getC2FeedCardMonitor();
                if (c2FeedCardMonitor.LIZ != null) {
                    c2FeedCardMonitor.LJ = System.currentTimeMillis();
                    absCardLLLLL.onBindData(c2Model, holder);
                    c2FeedCardMonitor.LJFF = System.currentTimeMillis();
                    if (holder.itemView.getTag() == null) {
                        c2FeedCardMonitor.LJI = false;
                        holder.itemView.setTag(Boolean.TRUE);
                    } else {
                        c2FeedCardMonitor.LJI = true;
                    }
                    Context context = holder.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
                    if (lifecycleOwner != null) {
                        lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner);
                    }
                    c2FeedCardMonitor.LIZ(lifecycleScope, new ALambdaS571S0200000_46(absCardLLLLL, c2Model, 87));
                } else {
                    absCardLLLLL.onBindData(c2Model, holder);
                }
            } else {
                absCardLLLLL.onBindData(c2Model, holder, c2FeedPayloads);
            }
        }
        Iterator<C1B85> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(holder, c2Model);
        }
    }
}
