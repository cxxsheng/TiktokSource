package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel;

import X.C1069070dok;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS567S0200000_42;

/* loaded from: classes38.dex */
public final class EcomActivityPosterPresenter extends QPresenter {
    public boolean a;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        if (qModel instanceof C1069070dok) {
            GifImageSpanUtilsKt.tryCatch(new ALambdaS567S0200000_42(qModel, this, 20), AFLambdaS353S0000000_1.get$arr$(280));
        }
    }
}
