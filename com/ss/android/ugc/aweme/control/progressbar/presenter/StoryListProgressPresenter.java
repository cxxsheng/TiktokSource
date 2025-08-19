package com.ss.android.ugc.aweme.control.progressbar.presenter;

import X.C1028270ckw;
import X.C1075890dzk;
import X.C1655810t56;
import X.C21629519e6;
import X.InterfaceC1657860t8P;
import Y.AObjectS170S0100000_33;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.StoryListProgressBar;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class StoryListProgressPresenter extends BaseStoryProgressPresenter {
    public int L;
    public final String M = "StoryListProgress";

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter
    public final String b0() {
        return this.M;
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter, com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter, X.C818380Vwn
    public final void unBind() throws JSONException {
        super.unBind();
        StoryListProgressBar storyListProgressBar = this.f9278m;
        if (storyListProgressBar != null) {
            storyListProgressBar.reset();
        }
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter, X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.initView(rootView);
        StoryListProgressBar storyListProgressBar = this.f9278m;
        if (storyListProgressBar != null) {
            storyListProgressBar.setOnProgressBarSelected(new ALambdaS913S0100000_29(this, 289));
        }
        StoryListProgressBar storyListProgressBar2 = this.f9278m;
        if (storyListProgressBar2 != null) {
            storyListProgressBar2.setClickEnabled(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter
    public final void i0(C1028270ckw event) {
        int iIntValue;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Integer> qLiveData;
        Integer value;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1657860t8P interfaceC1657860t8P = this.o;
        if (interfaceC1657860t8P != null) {
            int iVq = interfaceC1657860t8P.Vq(this.k);
            if (C21629519e6.LJJJIL(interfaceC1657860t8P.sw(this.k)) && (feedItemFragmentVM = this.e) != null && (qLiveData = feedItemFragmentVM.H3) != null && (value = qLiveData.getValue()) != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            InterfaceC1657860t8P interfaceC1657860t8P2 = this.o;
            if (interfaceC1657860t8P2 != null) {
                iVq = interfaceC1657860t8P2.X80(iVq, iIntValue, this.k);
            }
            o0((float) event.LIZ, iVq, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter, com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter, X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<C1075890dzk> qLiveData;
        QArchLiveData<C1075890dzk> qArchLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.b) != null) {
            qLiveData3.observe(fragment, new AObjectS170S0100000_33(this, 120));
        }
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData2 = c1655810t56.h) != null) {
            qLiveData2.observe(fragment, new AObjectS170S0100000_33(this, BuildConfig.VERSION_CODE));
        }
        C1655810t56 c1655810t562 = this.f;
        if (c1655810t562 != null && (qArchLiveData = c1655810t562.s) != null) {
            qArchLiveData.observe(fragment, new AObjectS170S0100000_33(this, 122));
        }
        C1655810t56 c1655810t563 = this.f;
        if (c1655810t563 != null && (qLiveData = c1655810t563.b) != null) {
            qLiveData.observe(fragment, new AObjectS170S0100000_33(this, 123));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x014b  */
    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter, X.C818380Vwn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.control.progressbar.presenter.StoryListProgressPresenter.bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }
}
