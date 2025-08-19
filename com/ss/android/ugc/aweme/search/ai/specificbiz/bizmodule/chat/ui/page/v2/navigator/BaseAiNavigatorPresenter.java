package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.navigator;

import X.C0K21;
import X.C1200530hEm;
import X.C1203130hIy;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;

/* loaded from: classes20.dex */
public abstract class BaseAiNavigatorPresenter extends QPresenter {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 576));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 577));

    public final C1200530hEm T() {
        return (C1200530hEm) this.b.getValue();
    }

    public void U(boolean z) {
        if (z) {
            getView().setVisibility(8);
        } else {
            getView().setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        NextLiveData<Pair<Boolean, String>> nextLiveData;
        C1203130hIy c1203130hIy = (C1203130hIy) this.a.getValue();
        if (c1203130hIy != null && (nextLiveData = c1203130hIy.c) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C0K21(new ALambdaS910S0100000_26(this, 307)));
        }
    }
}
