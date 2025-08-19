package com.ss.android.ugc.aweme.challenge.ui.viewholder;

import X.InterfaceC926470a6k;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class AbsChallengeViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;

    public final InterfaceC926470a6k h2() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InterfaceC926470a6k) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsChallengeViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 280));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 279));
    }
}
