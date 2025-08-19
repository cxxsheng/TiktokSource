package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.presenter;

import X.C03KI;
import X.C1201600hGV;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.ALambdaS885S0100000_1;

/* loaded from: classes12.dex */
public final class HandleRSInvisiblePresenter extends BaseAiPauseMiddlePresenter {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Boolean> nextLiveData;
        C1201600hGV c1201600hGVT = T();
        if (c1201600hGVT != null && (nextLiveData = c1201600hGVT.k) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C03KI(new ALambdaS885S0100000_1(this, 265)));
        }
    }
}
