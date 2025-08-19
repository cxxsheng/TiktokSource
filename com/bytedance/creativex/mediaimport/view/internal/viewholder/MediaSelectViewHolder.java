package com.bytedance.creativex.mediaimport.view.internal.viewholder;

import X.C1CYP;
import X.C1FV6;
import X.C1FVR;
import X.C1FVV;
import X.InterfaceC568000M9j;
import android.view.View;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MediaSelectViewHolder extends C1FVR<InterfaceC568000M9j> {
    public final C1FVV f;
    public final Lazy g;

    @Override // X.C1FVR
    public final void h2(InterfaceC568000M9j mediaData, int i, C1CYP state) {
        Intrinsics.checkNotNullParameter(mediaData, "mediaData");
        Intrinsics.checkNotNullParameter(state, "state");
        C1FV6 c1fv6 = (C1FV6) this.g.getValue();
        if (c1fv6 != null) {
            c1fv6.LIZ(i, mediaData, state);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSelectViewHolder(View itemView, View selectorView, Function3<? super InterfaceC568000M9j, ? super Integer, ? super MaterialSelectedState, Unit> clickListener, Function3<? super InterfaceC568000M9j, ? super Integer, ? super MaterialSelectedState, Unit> selectorClickListener, Function1<? super C1FVV, Unit> function1) {
        super(itemView, selectorView, clickListener, selectorClickListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(selectorView, "selectorView");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(selectorClickListener, "selectorClickListener");
        C1FVV c1fvv = new C1FVV(0);
        this.f = c1fvv;
        if (function1 != null) {
            function1.invoke(c1fvv);
        }
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 85));
    }
}
