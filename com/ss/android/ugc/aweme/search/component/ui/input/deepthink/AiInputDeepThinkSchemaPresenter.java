package com.ss.android.ugc.aweme.search.component.ui.input.deepthink;

import X.C03KK;
import X.C1202630hIA;
import X.C1202670hIE;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.ai.data.DeepThinkSelectedMode;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;

/* loaded from: classes20.dex */
public final class AiInputDeepThinkSchemaPresenter extends BaseAiInputPresenter {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        int value;
        int value2;
        NextLiveData<Integer> nextLiveData;
        NextLiveData<Integer> nextLiveData2;
        NextLiveData<Integer> nextLiveData3;
        Integer value3;
        NextLiveData<Integer> nextLiveData4;
        Integer value4;
        C1202670hIE c1202670hIEX = X();
        if (c1202670hIEX != null && (nextLiveData4 = c1202670hIEX.k) != null && (value4 = nextLiveData4.getValue()) != null) {
            value = value4.intValue();
        } else {
            value = DeepThinkSelectedMode.LOCAL.getValue();
        }
        C1202630hIA.LIZIZ(value);
        C1202670hIE c1202670hIEX2 = X();
        if (c1202670hIEX2 != null && (nextLiveData3 = c1202670hIEX2.l) != null && (value3 = nextLiveData3.getValue()) != null) {
            value2 = value3.intValue();
        } else {
            value2 = DeepThinkSelectedMode.LOCAL.getValue();
        }
        C1202630hIA.LIZ(value2);
        C1202670hIE c1202670hIEX3 = X();
        if (c1202670hIEX3 != null && (nextLiveData2 = c1202670hIEX3.k) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C03KK(AFLambdaS384S0000000_26.get$arr$(93)));
        }
        C1202670hIE c1202670hIEX4 = X();
        if (c1202670hIEX4 != null && (nextLiveData = c1202670hIEX4.l) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C03KK(new ALambdaS910S0100000_26(this, 470)));
        }
    }
}
