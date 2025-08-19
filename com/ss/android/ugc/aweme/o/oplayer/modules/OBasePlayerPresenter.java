package com.ss.android.ugc.aweme.o.oplayer.modules;

import X.C872460Y4j;
import X.InterfaceC1684230tow;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;

/* loaded from: classes45.dex */
public abstract class OBasePlayerPresenter extends QPresenter {
    public InterfaceC1684230tow a;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        this.a = null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        this.a = C872460Y4j.LIZIZ(getQContext().getUiManager());
    }
}
