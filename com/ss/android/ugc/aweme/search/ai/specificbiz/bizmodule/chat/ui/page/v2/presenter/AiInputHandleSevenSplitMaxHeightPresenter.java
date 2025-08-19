package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter;

import X.C1202670hIE;
import X.C1202960hIh;
import X.C1204110hKY;
import X.C859603Hj;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiInputHandleSevenSplitMaxHeightPresenter extends QFragmentPresenter {
    public C1204110hKY a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiInputHandleSevenSplitMaxHeightPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        Boolean value;
        NextLiveData<Boolean> nextLiveData3;
        this.a = C1202960hIh.LIZ(getQContext().activity());
        C1202670hIE c1202670hIE = (C1202670hIE) getQContext().vmOfManager(C1202670hIE.class);
        if (c1202670hIE != null && (nextLiveData2 = c1202670hIE.n) != null) {
            C1204110hKY c1204110hKY = this.a;
            if (c1204110hKY != null && (nextLiveData3 = c1204110hKY.d) != null) {
                value = nextLiveData3.getValue();
            } else {
                value = null;
            }
            nextLiveData2.postValue(value);
        }
        C1204110hKY c1204110hKY2 = this.a;
        if (c1204110hKY2 != null && (nextLiveData = c1204110hKY2.d) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C859603Hj(new ALambdaS910S0100000_26(c1202670hIE, 312)));
        }
    }
}
