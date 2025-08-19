package com.ss.android.ugc.aweme.search.component.ui.input.keyboard;

import X.C03KL;
import X.C1202670hIE;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import kotlin.jvm.internal.ALambdaS910S0100000_26;

/* loaded from: classes20.dex */
public final class AiInputAutoOpenKeyboardPresenter extends BaseAiInputPresenter {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Boolean> nextLiveData;
        C1202670hIE c1202670hIEX = X();
        if (c1202670hIEX != null && (nextLiveData = c1202670hIEX.i) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C03KL(new ALambdaS910S0100000_26(this, 477)));
        }
    }
}
