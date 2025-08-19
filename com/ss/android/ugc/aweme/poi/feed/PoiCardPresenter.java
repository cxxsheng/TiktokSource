package com.ss.android.ugc.aweme.poi.feed;

import X.C03FQ;
import X.C1670270tSQ;
import X.C818150VwQ;
import Y.AObserverS263S0100000_33;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiCardPresenter extends C818150VwQ {
    public FeedItemFragmentVM a;
    public View b;
    public ViewGroup c;

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        PoiServiceImpl.LLJJJJLIIL().LLIIZ(this.videoItemParams.getAweme());
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QArchLiveData<Boolean> qArchLiveData;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.a = feedItemFragmentVM;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.s) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 162));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.a;
        if (feedItemFragmentVM2 != null && (qArchLiveData = feedItemFragmentVM2.C3) != null) {
            qArchLiveData.observe(fragment, new C03FQ(new ALambdaS917S0100000_33(this, 599)));
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        FragmentActivity activity;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.bh4);
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.jm);
        Fragment fragment = QPresenterKt.getFragment(this);
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            ((C1670270tSQ) ViewModelProviders.of(activity).get(C1670270tSQ.class)).Yk1(this.videoItemParams.getAweme());
        }
    }
}
