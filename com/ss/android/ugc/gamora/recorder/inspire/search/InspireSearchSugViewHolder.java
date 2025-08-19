package com.ss.android.ugc.gamora.recorder.inspire.search;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InspireSearchSugViewHolder extends RecyclerView.ViewHolder {
    public final View a;
    public final Lazy b;
    public final Lazy c;
    public final int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspireSearchSugViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 616));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 617));
        this.d = 15;
    }
}
