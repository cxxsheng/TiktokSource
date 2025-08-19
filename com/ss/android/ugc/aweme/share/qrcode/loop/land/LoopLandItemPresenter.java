package com.ss.android.ugc.aweme.share.qrcode.loop.land;

import X.AbstractC1066610dkm;
import X.C1069070dok;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS549S0200000_24;

/* loaded from: classes18.dex */
public final class LoopLandItemPresenter extends AbstractC1066610dkm {
    public LoopItemLandModel c;

    @Override // X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        if (qModel instanceof C1069070dok) {
            GifImageSpanUtilsKt.tryCatch(new ALambdaS549S0200000_24(this, qModel, 96), AFLambdaS353S0000000_1.get$arr$(280));
        }
    }
}
