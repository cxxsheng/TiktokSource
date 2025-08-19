package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter;

import X.C1202650hIC;
import X.C1203740hJx;
import X.C859503Hi;
import X.C893550Yuk;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiInputHandleKeyboardDrawerConflictPresenter extends QFragmentPresenter {
    public C1203740hJx a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiInputHandleKeyboardDrawerConflictPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Boolean> nextLiveData;
        this.a = C893550Yuk.LIZ(getQContext().activity());
        C1202650hIC c1202650hIC = (C1202650hIC) getQContext().vmOfManager(C1202650hIC.class);
        C1203740hJx c1203740hJx = this.a;
        if (c1203740hJx != null && (nextLiveData = c1203740hJx.j) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C859503Hi(new ALambdaS910S0100000_26(c1202650hIC, 311)));
        }
    }
}
