package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter;

import X.C1203440hJT;
import X.C1203740hJx;
import X.C859703Hk;
import X.C893550Yuk;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiKeepLivePresenter extends QFragmentPresenter {
    public C1203740hJx a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiKeepLivePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Long> nextLiveData2;
        NextLiveData<C1203440hJT> nextLiveData3;
        C1203740hJx c1203740hJxLIZ = C893550Yuk.LIZ(getQContext().activity());
        this.a = c1203740hJxLIZ;
        if (c1203740hJxLIZ != null && (nextLiveData3 = c1203740hJxLIZ.e) != null) {
            nextLiveData3.observe(getFragment(), new C859703Hk(AFLambdaS384S0000000_26.get$arr$(77)));
        }
        C1203740hJx c1203740hJx = this.a;
        if (c1203740hJx != null && (nextLiveData2 = c1203740hJx.f) != null) {
            nextLiveData2.observe(getFragment(), new C859703Hk(AFLambdaS384S0000000_26.get$arr$(78)));
        }
        C1203740hJx c1203740hJx2 = this.a;
        if (c1203740hJx2 != null && (nextLiveData = c1203740hJx2.g) != null) {
            nextLiveData.observe(getFragment(), new C859703Hk(AFLambdaS384S0000000_26.get$arr$(79)));
        }
    }
}
