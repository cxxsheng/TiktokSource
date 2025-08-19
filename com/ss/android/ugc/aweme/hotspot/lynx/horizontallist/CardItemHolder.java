package com.ss.android.ugc.aweme.hotspot.lynx.horizontallist;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class CardItemHolder extends RecyclerView.ViewHolder {
    public final View a;
    public final Lazy b;
    public final Lazy c;
    public boolean d;

    public final RemoteImageView h2() {
        return (RemoteImageView) this.b.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardItemHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 298));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 297));
    }
}
