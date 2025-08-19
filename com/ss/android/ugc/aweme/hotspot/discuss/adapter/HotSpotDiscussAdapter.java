package com.ss.android.ugc.aweme.hotspot.discuss.adapter;

import X.AbstractC1073720dwF;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hotspot.discuss.view.HotSpotDiscussView;
import com.ss.android.ugc.aweme.hotspot.discuss.view.discuss.HotSpotDiscussOriginDiscussViewHolder;
import com.ss.android.ugc.aweme.hotspot.discuss.view.discuss.HotSpotDiscussOriginTitleVieHolder;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class HotSpotDiscussAdapter extends RecyclerView.Adapter<AbstractC1073720dwF> {
    public final HotSpotDiscussView a;
    public int b;
    public List<? extends Comment> c;
    public final ArrayList<Comment> d;
    public final ItemType e;
    public final ItemType f;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ItemType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ItemType[] $VALUES;
        public static final ItemType EXCELLENT_TITLE;
        public static final ItemType NORMAL_COMMENT;
        public static final ItemType SIMPLE_STYLE_COMMENT;
        public static final ItemType TITLE;

        public static EnumEntries<ItemType> getEntries() {
            return $ENTRIES;
        }

        public static ItemType[] values() {
            return (ItemType[]) $VALUES.clone();
        }

        static {
            ItemType itemType = new ItemType("NORMAL_COMMENT", 0);
            NORMAL_COMMENT = itemType;
            ItemType itemType2 = new ItemType("SIMPLE_STYLE_COMMENT", 1);
            SIMPLE_STYLE_COMMENT = itemType2;
            ItemType itemType3 = new ItemType("TITLE", 2);
            TITLE = itemType3;
            ItemType itemType4 = new ItemType("EXCELLENT_TITLE", 3);
            EXCELLENT_TITLE = itemType4;
            ItemType[] itemTypeArr = {itemType, itemType2, itemType3, itemType4};
            $VALUES = itemTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(itemTypeArr);
        }

        public static ItemType valueOf(String str) {
            return (ItemType) Enum.valueOf(ItemType.class, str);
        }

        public ItemType(String str, int i) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size() + 1;
    }

    public final void LLLLIL() {
        int size;
        List<? extends Comment> list;
        Comment comment;
        List<? extends Comment> list2 = this.c;
        if (list2 != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        if (size > this.d.size() && (list = this.c) != null && (comment = list.get(this.d.size())) != null) {
            this.d.add(comment);
            notifyItemInserted(this.d.size());
        }
    }

    public final void LLLLL() {
        int size;
        Comment comment;
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "HotSpotDiscussAdapter_syncCommentList");
            transmitHandler.post(new Runnable() { // from class: X.0dwJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LLLLL();
                }
            });
            CrashlyticsWrapper.log(5, "HotSpotDiscussAdapter not in mainThread syncCommentList", Log.getStackTraceString(new Throwable()));
            return;
        }
        List<? extends Comment> list = this.c;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        for (int size2 = this.d.size(); size2 < size; size2++) {
            List<? extends Comment> list2 = this.c;
            if (list2 != null && (comment = list2.get(size2)) != null) {
                this.d.add(comment);
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == 0) {
            return this.e.ordinal();
        }
        return this.f.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC1073720dwF holder = (AbstractC1073720dwF) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.i2();
    }

    public HotSpotDiscussAdapter(HotSpotDiscussView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = 5;
        this.d = new ArrayList<>();
        this.e = ItemType.TITLE;
        this.f = ItemType.NORMAL_COMMENT;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) throws Throwable {
        int size;
        AbstractC1073720dwF holder = (AbstractC1073720dwF) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        int adapterPosition = holder.getAdapterPosition();
        List<? extends Comment> list = this.c;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (adapterPosition == size - 5) {
            this.a.LJFF();
        }
        holder.onAttach();
    }

    public final void LLLLJI(final int i) {
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "HotSpotDiscussAdapter_resetCommentList");
            transmitHandler.post(new Runnable() { // from class: X.0dwI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LLLLJI(i);
                }
            });
            CrashlyticsWrapper.log(5, "HotSpotDiscussAdapter not in mainThread resetCommentList", Log.getStackTraceString(new Throwable()));
            return;
        }
        int size = this.d.size() - i;
        for (int i2 = 0; i2 < size; i2++) {
            int size2 = this.d.size() - 1;
            if (size2 >= 0 && size2 < this.d.size()) {
                ArrayList<Comment> arrayList = this.d;
                arrayList.remove(arrayList.size() - 1);
            }
        }
        notifyDataSetChanged();
    }

    public final void setData(final List<? extends Comment> list) {
        int size;
        Comment comment;
        if (list != null && !list.isEmpty()) {
            if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "HotSpotDiscussAdapter_setData");
                transmitHandler.post(new Runnable() { // from class: X.0dwG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.setData(list);
                    }
                });
                CrashlyticsWrapper.log(5, "HotSpotDiscussAdapter not in mainThread setData", Log.getStackTraceString(new Throwable()));
                return;
            }
            this.c = list;
            int i = this.b;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            int iMin = Math.min(i, size);
            ArrayList<Comment> arrayList = this.d;
            if (arrayList == null || arrayList.isEmpty() || this.d.size() <= iMin) {
                this.d.clear();
                for (int i2 = 0; i2 < iMin; i2++) {
                    List<? extends Comment> list2 = this.c;
                    if (list2 != null && (comment = list2.get(i2)) != null) {
                        this.d.add(comment);
                    }
                }
                notifyDataSetChanged();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC1073720dwF holder = (AbstractC1073720dwF) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2((Comment) CollectionsKt___CollectionsKt.getOrNull(this.d, i - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == ItemType.NORMAL_COMMENT.ordinal()) {
            int i2 = HotSpotDiscussOriginDiscussViewHolder.q;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d15d8, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new HotSpotDiscussOriginDiscussViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        int i3 = HotSpotDiscussOriginTitleVieHolder.b;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d15da, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new HotSpotDiscussOriginTitleVieHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }
}
