package com.bytedance.ies.ugc.aweme.horizon.presenter;

import X.C03IR;
import X.C1659910tBi;
import X.C1659950tBm;
import X.InterfaceC1659940tBl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonPhotoLayoutPresenter extends BaseCommonHorizonPresenter {
    public FeedItemFragmentVM l;

    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
    public final void onBind(CommonHorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
        LJJIJIIJI();
    }

    public final void LJJIJIIJI() {
        CommonHorizonParams params = getParams();
        String str = C1659910tBi.LIZ;
        InterfaceC1659940tBl interfaceC1659940tBlLIZ = params.LIZ(str);
        if ((interfaceC1659940tBlLIZ instanceof C1659910tBi) && interfaceC1659940tBlLIZ != null) {
            boolean z = getParams().LIZ(str) instanceof C1659910tBi;
        } else {
            getParams().LJ(str, new C1659910tBi());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonPhotoLayoutPresenter(CommonHorizonParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void observeVM(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVM;
        MutableLiveData<Pair<String, Integer>> mutableLiveData;
        QContext qContext;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Fragment feedItemFragment = getParams().getFeedItemFragment();
        FeedItemFragmentVM feedItemFragmentVM2 = null;
        if (feedItemFragment != null && (qContext = getParams().LJJIIZ) != null) {
            feedItemFragmentVM2 = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        }
        this.l = feedItemFragmentVM2;
        LifecycleOwner lifecycleOwnerLIZIZ = C1659950tBm.LIZIZ(getParams());
        if (lifecycleOwnerLIZIZ != null && (feedItemFragmentVM = this.l) != null && (mutableLiveData = feedItemFragmentVM.I6) != null) {
            mutableLiveData.observe(lifecycleOwnerLIZIZ, new C03IR(new ALambdaS917S0100000_33(this, 44)));
        }
    }
}
