package com.bytedance.creativex.mediaimport.view.internal.viewholder;

import X.C1FV3;
import X.InterfaceC568000M9j;
import android.view.View;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SelectionListViewHolder extends C1FV3<InterfaceC568000M9j> {
    public final Lazy c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionListViewHolder(View itemView, View cancelView, Function3<? super InterfaceC568000M9j, ? super Integer, ? super MaterialSelectedState, Unit> contentClickListener, Function3<? super InterfaceC568000M9j, ? super Integer, ? super MaterialSelectedState, Unit> cancelClickListener) {
        super(itemView, cancelView, contentClickListener, cancelClickListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(cancelView, "cancelView");
        Intrinsics.checkNotNullParameter(contentClickListener, "contentClickListener");
        Intrinsics.checkNotNullParameter(cancelClickListener, "cancelClickListener");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 86));
    }
}
