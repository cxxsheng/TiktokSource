package com.ss.android.ugc.aweme.rewarded_ad.draw.v1.presenter;

import X.C03JY;
import X.C920303by;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.ALambdaS885S0100000_1;

/* loaded from: classes12.dex */
public final class DrawPendantProgressPresenter extends QPresenter {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C920303by.LIZIZ(getQContext().activity()).c.observe(getQContext().activity(), new C03JY(new ALambdaS885S0100000_1(this, 254)));
    }
}
