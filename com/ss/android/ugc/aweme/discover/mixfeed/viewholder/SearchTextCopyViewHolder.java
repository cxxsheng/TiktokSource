package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.search.SearchTextCopyItem;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SearchTextCopyViewHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int e = 0;
    public final List<Integer> a;
    public SearchTextCopyItem b;
    public final Lazy c;
    public final Lazy d;

    public final DmtTextView h2() {
        return (DmtTextView) this.c.getValue();
    }

    public final void i2() {
        SearchTextCopyItem searchTextCopyItem = this.b;
        if (searchTextCopyItem != null && searchTextCopyItem.LIZLLL()) {
            View view = this.itemView;
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060080));
            ((ImageView) this.d.getValue()).setVisibility(0);
            h2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.ConstTextInverse));
            h2().setTypeface(Typeface.defaultFromStyle(1));
            return;
        }
        this.itemView.setBackgroundColor(0);
        ((ImageView) this.d.getValue()).setVisibility(4);
        h2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060096));
        h2().setTypeface(Typeface.defaultFromStyle(0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchTextCopyViewHolder(View itemView, List<Integer> selectedIndexList) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(selectedIndexList, "selectedIndexList");
        this.a = selectedIndexList;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(itemView, 183));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(itemView, 182));
    }
}
