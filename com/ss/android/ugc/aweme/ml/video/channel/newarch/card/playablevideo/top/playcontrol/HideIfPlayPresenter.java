package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol;

import X.AbstractC2204171B8i;
import X.C1686130ts0;
import X.C1686140ts1;
import android.view.View;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public final class HideIfPlayPresenter extends AbstractC2204171B8i {
    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1686130ts0.class), new ALambdaS917S0100000_33(this, 450));
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1686140ts1.class), new ALambdaS917S0100000_33(this, 451));
    }
}
