package com.ss.android.ugc.aweme.search.visualsearch.adapter;

import X.AbstractC1033600ctX;
import android.view.View;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VisualSearchHistoryCardNormalViewHolder extends AbstractC1033600ctX {
    public List<ScanHistory> b;
    public final Lazy c;
    public final Lazy d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSearchHistoryCardNormalViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 704));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 703));
    }
}
