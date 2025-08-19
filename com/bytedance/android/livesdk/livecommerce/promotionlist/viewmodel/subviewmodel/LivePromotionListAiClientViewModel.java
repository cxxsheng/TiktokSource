package com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.subviewmodel;

import X.AbstractC2345681Gl9;
import X.C0OV6;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LivePromotionListAiClientViewModel extends AbstractC2345681Gl9 {
    public final Function0<C0OV6> c;
    public final Lazy d;

    @Override // X.AbstractC2345681Gl9
    public final void LIZ() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePromotionListAiClientViewModel(Function0<C0OV6> roomContextController) {
        super(0);
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        this.c = roomContextController;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 120));
    }
}
