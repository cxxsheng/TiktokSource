package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.banner.display;

import X.AbstractC2204171B8i;
import X.C2203431B5m;
import X.InterfaceC1688350tva;
import android.view.View;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public final class BannerDisplayPresenter extends AbstractC2204171B8i {
    public BannerDisplayPresenter(InterfaceC1688350tva config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C2203431B5m.class), new ALambdaS930S0100000_46(this, 617));
    }
}
