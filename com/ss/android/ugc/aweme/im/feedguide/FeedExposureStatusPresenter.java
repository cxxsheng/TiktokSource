package com.ss.android.ugc.aweme.im.feedguide;

import X.C1073070dvC;
import Y.ACallableS411S0100000_24;
import Y.AObserverS254S0100000_24;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.experiment.UnFeedStatusExposureSetting;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FeedExposureStatusPresenter extends FeedKtAsyncPresenter {
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        IExternalExperimentService experimentService;
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && (experimentService = iIMService.getExperimentService()) != null && experimentService.LJIIIIZZ(LJJIJLIJ(), this.h, null, false, false)) {
            IMProxy.get().getShareService().LJL(LJJIJLIJ(), this.h);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 615);
        if (((Boolean) UnFeedStatusExposureSetting.LIZ.getValue()).booleanValue()) {
            Task.callInBackground(new ACallableS411S0100000_24((Function0) aLambdaS855S0100000_24, 21));
        } else {
            aLambdaS855S0100000_24.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVM;
        IExternalExperimentService experimentService;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        IIMService iIMService = IMProxy.get();
        if (((iIMService != null && (experimentService = iIMService.getExperimentService()) != null && experimentService.LJIIIIZZ(LJJIJLIJ(), this.h, null, false, false)) || C1073070dvC.LIZIZ.LIZ(LJJIJLIJ(), this.h)) && (feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)) != null) {
            feedItemFragmentVM.v2.observe(fragment, new AObserverS254S0100000_24(this, 12));
        }
    }
}
