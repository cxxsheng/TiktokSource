package com.ss.android.ugc.aweme.memories.ui.adaptor;

import X.AbstractC1387130m5k;
import X.C0S48;
import X.C1387120m5j;
import X.C694510R5y;
import X.InterfaceC674680QRr;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.importpipeline.ImportProcessor;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryOptimize;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryWhiteSelectedBGEnable;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes24.dex */
public final class MemoriesAdapter extends RecyclerView.Adapter<MemoriesBaseViewHolder> {
    public final int a;
    public InterfaceC674680QRr b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final List<Memento> f;
    public boolean g;
    public final Lazy h;
    public final C694510R5y<AbstractC1387130m5k> i;

    static {
        Reflection.getOrCreateKotlinClass(MemoriesAdapter.class).getSimpleName();
    }

    public final HashSet<Memento> LLLLL() {
        return (HashSet) this.h.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.f).size();
    }

    public final void LLLLLIL() {
        if (!this.d) {
            return;
        }
        int itemCount = getItemCount() - 1;
        ((ArrayList) this.f).remove(itemCount);
        notifyItemRemoved(itemCount);
        this.d = false;
    }

    public final void LLLLLILLIL() {
        int itemCount;
        if (this.c && getItemCount() - 1 >= 0 && itemCount < ((ArrayList) this.f).size()) {
            ((ArrayList) this.f).remove(itemCount);
            notifyItemRemoved(itemCount);
            this.c = false;
        }
    }

    public final void LLLLLJIL() {
        int itemCount;
        if (this.e && getItemCount() - 1 >= 0 && itemCount < ((ArrayList) this.f).size()) {
            ((ArrayList) this.f).remove(itemCount);
            notifyItemRemoved(itemCount);
            this.e = false;
        }
    }

    public final void LLLLLLJ() {
        LLLLL().clear();
        notifyItemRangeChanged(0, ((ArrayList) this.f).size(), "payload_update_select_status");
        this.i.LJI(new AbstractC1387130m5k() { // from class: X.0m5n
        });
        C0S48 c0s48 = ImportProcessor.LJIILLIIL;
        String strLIZJ = MemoriesDataCenter.LIZJ();
        Intrinsics.checkNotNull(strLIZJ);
        c0s48.getClass();
        C0S48.LIZ(strLIZJ).LIZ();
    }

    public final void LLLLLLLLLL() {
        LLLLLILLIL();
        LLLLLJIL();
        if (!this.d) {
            this.d = true;
            ((ArrayList) this.f).add(new Memento(-1, null, null, null, 0L, null, null, null));
            notifyItemInserted(getItemCount() - 1);
        }
    }

    public final void LLLLLLLZIL() {
        if (this.e) {
            return;
        }
        LLLLLIL();
        LLLLLJIL();
        if (this.c) {
            return;
        }
        this.c = true;
        ((ArrayList) this.f).add(new Memento(-2, null, null, null, 0L, null, null, null));
        notifyItemInserted(getItemCount() - 1);
    }

    public final void LLLLLLZ() {
        LLLLLIL();
        LLLLLILLIL();
        if (this.e) {
            return;
        }
        this.e = true;
        ((ArrayList) this.f).add(new Memento(-4, null, null, null, 0L, null, null, null));
        notifyItemInserted(getItemCount() - 1);
    }

    public final void LLLLLL() {
        LLLLL().addAll(this.f);
        notifyItemRangeChanged(0, ((ArrayList) this.f).size(), "payload_update_select_status");
        this.i.LJI(new AbstractC1387130m5k() { // from class: X.0m5m
        });
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            Memento memento = (Memento) it.next();
            C0S48 c0s48 = ImportProcessor.LJIILLIIL;
            String strLIZJ = MemoriesDataCenter.LIZJ();
            Intrinsics.checkNotNull(strLIZJ);
            c0s48.getClass();
            C0S48.LIZ(strLIZJ).LJ(memento);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        MemoriesBaseViewHolder holder = (MemoriesBaseViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.k2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        MemoriesBaseViewHolder holder = (MemoriesBaseViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.l2();
    }

    public final void LLLLJI(boolean z) {
        ((ArrayList) this.f).clear();
        if (z) {
            notifyDataSetChanged();
            this.c = false;
            this.d = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i >= 0 && i < ((ArrayList) this.f).size()) {
            return ((Memento) ((ArrayList) this.f).get(i)).getItemType();
        }
        return -3;
    }

    public final void setData(List<Memento> list) {
        if (list == null) {
            return;
        }
        ((ArrayList) this.f).clear();
        ((ArrayList) this.f).addAll(list);
        notifyDataSetChanged();
        this.c = false;
        this.d = false;
    }

    public final void LLLLIL(List<Memento> list) {
        LLLLLIL();
        LLLLLILLIL();
        LLLLLJIL();
        if (list != null && !list.isEmpty()) {
            int itemCount = getItemCount();
            ((ArrayList) this.f).addAll(list);
            notifyItemRangeInserted(itemCount, list.size());
        }
    }

    public final void LLLLLLLLL(boolean z) {
        this.g = z;
        LLLLL().clear();
        C0S48 c0s48 = ImportProcessor.LJIILLIIL;
        String strLIZJ = MemoriesDataCenter.LIZJ();
        Intrinsics.checkNotNull(strLIZJ);
        c0s48.getClass();
        C0S48.LIZ(strLIZJ).LIZ();
        notifyItemRangeChanged(0, ((ArrayList) this.f).size(), "payload_update_select_status");
    }

    public MemoriesAdapter(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        this.f = new ArrayList();
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(418));
        this.i = new C694510R5y<>();
    }

    public final void LLLLLJLJLL(Memento item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        LLLLL().add(item);
        notifyItemChanged(i, "payload_update_select_status");
        this.i.LJI(new C1387120m5j(item));
        C0S48 c0s48 = ImportProcessor.LJIILLIIL;
        String strLIZJ = MemoriesDataCenter.LIZJ();
        Intrinsics.checkNotNull(strLIZJ);
        c0s48.getClass();
        C0S48.LIZ(strLIZJ).LJ(item);
    }

    public final void LLLLLLL(int i, int i2) {
        int i3;
        if (i >= 0 && i < ((ArrayList) this.f).size() && (i3 = i2 + i) <= ((ArrayList) this.f).size()) {
            ((ArrayList) this.f).subList(i, i3).clear();
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        MemoriesBaseViewHolder holder = (MemoriesBaseViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < ((ArrayList) this.f).size()) {
            holder.j2(this, (Memento) ((ArrayList) this.f).get(i), i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.a == 0) {
            if (i != -4 && i != -2 && i != -1) {
                int i5 = MemoriesThumbnailViewHolder.f;
                if (PastMemoryOptimize.LIZ()) {
                    i4 = R.layout.__res_0x7f0d246e;
                } else if (PastMemoryWhiteSelectedBGEnable.LIZ()) {
                    i4 = R.layout.__res_0x7f0d246f;
                } else {
                    i4 = R.layout.__res_0x7f0d246d;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i4, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new MemoriesThumbnailViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            int i6 = MemoriesThumbnailFooterViewHolder.e;
            if (PastMemoryOptimize.LIZ()) {
                if ((i != -4 && i != -2) || !PastMemoryWhiteSelectedBGEnable.LIZ()) {
                    i3 = R.layout.__res_0x7f0d2471;
                } else {
                    i3 = R.layout.__res_0x7f0d2473;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i3, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new MemoriesThumbnailFooterViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }
            if ((i != -4 && i != -2) || !PastMemoryWhiteSelectedBGEnable.LIZ()) {
                i2 = R.layout.__res_0x7f0d2470;
            } else {
                i2 = R.layout.__res_0x7f0d2472;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            return new MemoriesThumbnailFooterViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        }
        if (i != -2 && i != -1) {
            int i7 = MemoriesListViewHolder.k;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(parent, 615)).getValue(), R.layout.__res_0x7f0d2477, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            return new MemoriesListViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
        }
        int i8 = MemoriesListFooterViewHolder.e;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(parent, 614)).getValue(), R.layout.__res_0x7f0d2476, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
        return new MemoriesListFooterViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        MemoriesBaseViewHolder holder = (MemoriesBaseViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i, payloads);
        } else {
            holder.i2(this, (Memento) ((ArrayList) this.f).get(i), i, payloads);
        }
    }
}
