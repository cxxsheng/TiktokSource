package com.ss.android.ugc.aweme.discover.commodity.recom;

import X.C886270Yj0;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import java.util.Collections;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class EcomRecomWordsViewHolder {
    public final View LIZ;
    public final C886270Yj0 LIZIZ;
    public final StaggeredGridLayoutManager LIZJ;
    public final RecyclerView LIZLLL;
    public final Lazy LJ;
    public int LJFF;
    public final String LJI;

    public final void LIZ() {
        C886270Yj0 c886270Yj0 = this.LIZIZ;
        List<Word> listEmptyList = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList(...)");
        c886270Yj0.getClass();
        c886270Yj0.a = listEmptyList;
        this.LIZIZ.notifyDataSetChanged();
        this.LIZ.setVisibility(8);
    }

    public EcomRecomWordsViewHolder(View rootView, C886270Yj0 adapter, StaggeredGridLayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        this.LIZ = rootView;
        this.LIZIZ = adapter;
        this.LIZJ = layoutManager;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.e1v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZLLL = recyclerView;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 177));
        this.LJFF = -1;
        this.LJI = "single";
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
        LIZ();
    }
}
