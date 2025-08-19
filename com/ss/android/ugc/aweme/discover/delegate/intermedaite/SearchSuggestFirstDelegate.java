package com.ss.android.ugc.aweme.discover.delegate.intermedaite;

import X.AbstractC1018040cUR;
import X.C880210YYe;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.SearchSquareAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchSuggestFirstDelegate extends AbstractC1018040cUR<List<? extends Object>> {
    public final SearchSquareAdapter<?> LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes12.dex */
    public static final class SuggestFirst {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SuggestFirst[] $VALUES;
        public static final SuggestFirst TYPE_LIST;

        public static EnumEntries<SuggestFirst> getEntries() {
            return $ENTRIES;
        }

        public static SuggestFirst[] values() {
            return (SuggestFirst[]) $VALUES.clone();
        }

        static {
            SuggestFirst suggestFirst = new SuggestFirst();
            TYPE_LIST = suggestFirst;
            SuggestFirst[] suggestFirstArr = {suggestFirst};
            $VALUES = suggestFirstArr;
            $ENTRIES = EnumEntriesKt.enumEntries(suggestFirstArr);
        }

        public static SuggestFirst valueOf(String str) {
            return (SuggestFirst) Enum.valueOf(SuggestFirst.class, str);
        }
    }

    public SearchSuggestFirstDelegate(SearchSquareAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LIZ = adapter;
    }

    @Override // X.AbstractC1018040cUR
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = C880210YYe.c;
        SearchSquareAdapter<?> adapter = this.LIZ;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d309b, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C880210YYe(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, adapter);
    }

    @Override // X.AbstractC1018040cUR
    public final boolean LIZ(int i, Object obj) {
        List items = (List) obj;
        Intrinsics.checkNotNullParameter(items, "items");
        return items.get(i) instanceof SuggestFirst;
    }

    @Override // X.AbstractC1018040cUR
    public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object items, List payloads) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        C880210YYe c880210YYe = (C880210YYe) holder;
        c880210YYe.b.setAlpha(0.2f);
        if (((ArrayList) c880210YYe.a.LLLLJI().LIZIZ.getValue()).size() > 0) {
            c880210YYe.b.setVisibility(0);
        } else {
            c880210YYe.b.setVisibility(8);
        }
    }
}
