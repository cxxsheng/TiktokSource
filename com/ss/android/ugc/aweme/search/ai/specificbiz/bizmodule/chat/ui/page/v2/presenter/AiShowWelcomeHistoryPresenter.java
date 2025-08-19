package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter;

import X.C1182204d7;
import X.C1203740hJx;
import X.C1203850hK8;
import X.C1204650hLQ;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;

/* loaded from: classes20.dex */
public final class AiShowWelcomeHistoryPresenter extends QPresenter {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 588));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 589));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        AiPageStateV2 value;
        NextLiveData<C1203850hK8> nextLiveData;
        C1204650hLQ c1204650hLQ;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<AiPageStateV2> nextLiveData3;
        C1203740hJx c1203740hJx = (C1203740hJx) this.a.getValue();
        if (c1203740hJx != null && (nextLiveData3 = c1203740hJx.i) != null) {
            value = nextLiveData3.getValue();
        } else {
            value = null;
        }
        if (value == AiPageStateV2.CONVERSATION && (c1204650hLQ = (C1204650hLQ) this.b.getValue()) != null && (nextLiveData2 = c1204650hLQ.b) != null) {
            nextLiveData2.setValue(Boolean.TRUE);
        }
        C1203740hJx c1203740hJx2 = (C1203740hJx) this.a.getValue();
        if (c1203740hJx2 != null && (nextLiveData = c1203740hJx2.c) != null) {
            nextLiveData.observe(QPresenterKt.getActivity(this), new C1182204d7(new ALambdaS910S0100000_26(this, 316)));
        }
    }
}
