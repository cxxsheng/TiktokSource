package com.ss.android.ugc.aweme.shortvideo.payment.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LoadingViewHolder extends RecyclerView.ViewHolder {
    public final Function0<Unit> a;
    public final Lazy b;
    public final Lazy c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingViewHolder(View view, Function0<Unit> loadMoreCallback) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(loadMoreCallback, "loadMoreCallback");
        this.a = loadMoreCallback;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(view, 703));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(view, 702));
    }
}
