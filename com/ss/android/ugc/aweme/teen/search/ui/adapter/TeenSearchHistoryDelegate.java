package com.ss.android.ugc.aweme.teen.search.ui.adapter;

import X.AbstractC1018040cUR;
import X.C0BKH;
import X.C0BKI;
import X.C0BKJ;
import X.C0BKK;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class TeenSearchHistoryDelegate extends AbstractC1018040cUR<List<? extends Object>> {
    public final C0BKK LIZ;

    public TeenSearchHistoryDelegate(C0BKK c0bkk) {
        this.LIZ = c0bkk;
    }

    @Override // X.AbstractC1018040cUR
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36eb, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new TeenSearchHistoryViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ);
    }

    @Override // X.AbstractC1018040cUR
    public final boolean LIZ(int i, Object obj) {
        List list;
        List items = (List) obj;
        Intrinsics.checkNotNullParameter(items, "items");
        Object obj2 = items.get(i);
        if ((obj2 instanceof List) && (list = (List) obj2) != null) {
            return CollectionsKt___CollectionsKt.firstOrNull(list) instanceof C0BKJ;
        }
        return false;
    }

    public static final class TeenSearchHistoryViewHolder extends RecyclerView.ViewHolder {
        public final C0BKK a;
        public List<C0BKJ> b;
        public final C0BKI c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [X.0BKI, androidx.recyclerview.widget.RecyclerView$Adapter] */
        public TeenSearchHistoryViewHolder(View itemView, C0BKK c0bkk) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.a = c0bkk;
            this.b = CollectionsKt__CollectionsKt.emptyList();
            RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l8__res_0x7f0a525c);
            ?? r2 = new RecyclerView.Adapter<C0BKH>() { // from class: X.0BKI
                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a.b.size();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    C0BKH holder = (C0BKH) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    C0BKJ data = this.a.b.get(i);
                    holder.getClass();
                    Intrinsics.checkNotNullParameter(data, "data");
                    holder.c = data;
                    holder.b.setText(data.LIZ());
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36ed, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C0BKH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a.a);
                }
            };
            this.c = r2;
            final Context context = itemView.getContext();
            recyclerView.setLayoutManager(new GridLayoutManager(context) { // from class: com.ss.android.ugc.aweme.teen.search.ui.adapter.TeenSearchHistoryDelegate$TeenSearchHistoryViewHolder$1$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return false;
                }
            });
            recyclerView.setAdapter(r2);
        }
    }

    @Override // X.AbstractC1018040cUR
    public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object obj, List payloads) {
        List<C0BKJ> list;
        TeenSearchHistoryViewHolder teenSearchHistoryViewHolder;
        List items = (List) obj;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Object obj2 = items.get(i);
        if ((obj2 instanceof List) && (list = (List) obj2) != null && (holder instanceof TeenSearchHistoryViewHolder) && (teenSearchHistoryViewHolder = (TeenSearchHistoryViewHolder) holder) != null) {
            teenSearchHistoryViewHolder.b = list;
            teenSearchHistoryViewHolder.c.notifyDataSetChanged();
        }
    }
}
