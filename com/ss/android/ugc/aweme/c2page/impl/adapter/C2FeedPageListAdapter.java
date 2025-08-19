package com.ss.android.ugc.aweme.c2page.impl.adapter;

import X.C1231890i3M;
import X.C1B63;
import X.C1B9D;
import X.C1BCQ;
import X.C2203901B7h;
import X.InterfaceC2205021BBp;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.c2page.impl.context.RecyclerViewContextImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2FeedPageListAdapter extends C2Adapter {
    public final InterfaceC2205021BBp d;
    public final ArrayList<C1BCQ> e;
    public final Lazy f;
    public final Lazy g;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter, X.C14CV, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        onViewAttachedToWindow((C2ItemViewHolder) viewHolder);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        onViewDetachedFromWindow((C2ItemViewHolder) viewHolder);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        onViewRecycled((C2ItemViewHolder) viewHolder);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.e.clear();
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter
    /* renamed from: LLLLLLJ */
    public final void onViewRecycled(C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        Iterator<C1BCQ> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onViewRecycled(holder);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter
    /* renamed from: LLLLLL */
    public final void onViewDetachedFromWindow(C2ItemViewHolder holder) {
        RecyclerViewContextImpl recyclerViewContextImpl;
        String strLIZJ;
        C1B9D c1b9d;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        Iterator<C1BCQ> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().LIZ(holder);
        }
        C2Model mCurrentData = holder.getMCurrentData();
        Aweme aweme = null;
        if ((mCurrentData instanceof C1B9D) && (c1b9d = (C1B9D) mCurrentData) != null) {
            aweme = c1b9d.b;
        }
        C1B63 c1b63LJFF = this.d.LJFF();
        if ((c1b63LJFF instanceof RecyclerViewContextImpl) && (recyclerViewContextImpl = (RecyclerViewContextImpl) c1b63LJFF) != null && (strLIZJ = C1231890i3M.LIZJ(aweme)) != null) {
            ((HashMap) recyclerViewContextImpl.LIZIZ.getValue()).remove(strLIZJ);
            ((Set) recyclerViewContextImpl.LIZJ.getValue()).remove(strLIZJ);
        }
        holder.g = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter
    /* renamed from: LLLLLJLJLL */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewAttachedToWindow(com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder r15) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.adapter.C2FeedPageListAdapter.onViewAttachedToWindow(com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder):void");
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return onCreateViewHolder(i, viewGroup);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter
    /* renamed from: LLLLLJIL */
    public final C2ItemViewHolder onCreateViewHolder(int i, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C2ItemViewHolder c2ItemViewHolderOnCreateViewHolder = super.onCreateViewHolder(i, parent);
        Iterator<C1BCQ> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(c2ItemViewHolderOnCreateViewHolder);
        }
        return c2ItemViewHolderOnCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2FeedPageListAdapter(C2203901B7h cardManager, InterfaceC2205021BBp c2Context) {
        super(cardManager);
        Intrinsics.checkNotNullParameter(cardManager, "cardManager");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.d = c2Context;
        this.e = new ArrayList<>();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 171));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 170));
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter
    public final void LLLLJI(C2ItemViewHolder holder, int i, C2FeedPayloads c2FeedPayloads) {
        C2Model c2Model;
        List<C2Model> mDataList;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LLLLJI(holder, i, c2FeedPayloads);
        C2Feed c2FeedLIZIZ = this.d.LIZIZ();
        if (c2FeedLIZIZ != null && (mDataList = c2FeedLIZIZ.getMDataList()) != null) {
            c2Model = (C2Model) CollectionsKt___CollectionsKt.getOrNull(mDataList, i);
        } else {
            c2Model = null;
        }
        Iterator<C1BCQ> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(holder, c2Model, i);
        }
    }
}
