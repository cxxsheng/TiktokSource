package com.ss.android.ugc.aweme.discover.delegate.intermedaite;

import X.AbstractC1018040cUR;
import X.C0BCT;
import X.C1165650gKW;
import X.C1166070gLC;
import X.C1166080gLD;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchHistoryLastDelegate extends AbstractC1018040cUR<List<? extends Object>> {
    public final boolean LIZ;
    public C0BCT LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class HistoryLast {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HistoryLast[] $VALUES;
        public static final HistoryLast TYPE_CLEAR_ALL;
        public static final HistoryLast TYPE_NONE;
        public static final HistoryLast TYPE_NULL;
        public static final HistoryLast TYPE_SHOW_MORE;

        public static EnumEntries<HistoryLast> getEntries() {
            return $ENTRIES;
        }

        public static HistoryLast[] values() {
            return (HistoryLast[]) $VALUES.clone();
        }

        static {
            HistoryLast historyLast = new HistoryLast("TYPE_NULL", 0);
            TYPE_NULL = historyLast;
            HistoryLast historyLast2 = new HistoryLast("TYPE_NONE", 1);
            TYPE_NONE = historyLast2;
            HistoryLast historyLast3 = new HistoryLast("TYPE_SHOW_MORE", 2);
            TYPE_SHOW_MORE = historyLast3;
            HistoryLast historyLast4 = new HistoryLast("TYPE_CLEAR_ALL", 3);
            TYPE_CLEAR_ALL = historyLast4;
            HistoryLast[] historyLastArr = {historyLast, historyLast2, historyLast3, historyLast4};
            $VALUES = historyLastArr;
            $ENTRIES = EnumEntriesKt.enumEntries(historyLastArr);
        }

        public static HistoryLast valueOf(String str) {
            return (HistoryLast) Enum.valueOf(HistoryLast.class, str);
        }

        public HistoryLast(String str, int i) {
        }
    }

    public SearchHistoryLastDelegate(boolean z) {
        this.LIZ = z;
    }

    @Override // X.AbstractC1018040cUR
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C0BCT c0bct = this.LIZIZ;
        boolean z = this.LIZ;
        int i = C1166080gLD.g;
        C1166080gLD c1166080gLD = new C1166080gLD(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d307f, parent, false), c0bct);
        c1166080gLD.b = z;
        return c1166080gLD;
    }

    @Override // X.AbstractC1018040cUR
    public final boolean LIZ(int i, Object obj) {
        List items = (List) obj;
        Intrinsics.checkNotNullParameter(items, "items");
        return items.get(i) instanceof HistoryLast;
    }

    public final HistoryLast LIZLLL(List<? extends SearchHistory> list, ArrayList<SearchHistory> resultList, HistoryLast defLast) {
        int i;
        Intrinsics.checkNotNullParameter(resultList, "resultList");
        Intrinsics.checkNotNullParameter(defLast, "defLast");
        if (CollectionUtils.isEmpty(list)) {
            return HistoryLast.TYPE_NONE;
        }
        Intrinsics.checkNotNull(list);
        if (this.LIZ) {
            i = 5;
        } else {
            i = 2;
        }
        if (list.size() <= i) {
            resultList.addAll(list);
            return HistoryLast.TYPE_NONE;
        }
        if (defLast != HistoryLast.TYPE_NONE && defLast != HistoryLast.TYPE_SHOW_MORE) {
            resultList.addAll(list);
            return HistoryLast.TYPE_CLEAR_ALL;
        }
        resultList.addAll(list.subList(0, i));
        return HistoryLast.TYPE_SHOW_MORE;
    }

    @Override // X.AbstractC1018040cUR
    public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object obj, List payloads) {
        List items = (List) obj;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Object obj2 = items.get(i);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.delegate.intermedaite.SearchHistoryLastDelegate.HistoryLast");
        HistoryLast historyLast = (HistoryLast) obj2;
        C1166080gLD c1166080gLD = (C1166080gLD) holder;
        c1166080gLD.f = historyLast;
        if (C1165650gKW.LIZ) {
            c1166080gLD.d.setVisibility(0);
        } else {
            c1166080gLD.d.setVisibility(8);
        }
        if (c1166080gLD.b) {
            c1166080gLD.d.setVisibility(8);
        }
        int i2 = C1166070gLC.LIZ[historyLast.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    c1166080gLD.itemView.setVisibility(8);
                    return;
                } else {
                    c1166080gLD.c.setVisibility(0);
                    c1166080gLD.c.setText(c1166080gLD.itemView.getResources().getString(R.string.__res_0x7f111481));
                    return;
                }
            }
            c1166080gLD.c.setVisibility(0);
            c1166080gLD.c.setText(c1166080gLD.itemView.getResources().getString(R.string.__res_0x7f1105aa));
            return;
        }
        c1166080gLD.c.setVisibility(8);
    }
}
