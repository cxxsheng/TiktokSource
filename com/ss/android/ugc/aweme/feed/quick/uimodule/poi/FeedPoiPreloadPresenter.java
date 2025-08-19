package com.ss.android.ugc.aweme.feed.quick.uimodule.poi;

import X.C1025120cfr;
import X.C1690660tzJ;
import X.C818150VwQ;
import Y.AObjectS177S0100000_40;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.poi.anchor.preload.PoiPreloadServiceImp;
import com.ss.android.ugc.aweme.poi.bean.LiveLifePitayaPreloadInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;

/* loaded from: classes36.dex */
public final class FeedPoiPreloadPresenter extends C818150VwQ {
    public FeedItemFragmentVM b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 135));
    public final AObjectS177S0100000_40 c = new AObjectS177S0100000_40(this, 47);
    public final AObjectS177S0100000_40 d = new AObjectS177S0100000_40(this, 46);

    public final boolean T() {
        Aweme aweme;
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null) {
            return false;
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null && (c1025120cfr = videoItemParams2.feedItemFragment) != null && !c1025120cfr.isAdded()) {
            ALog.d("FeedPoiPreloadPresenter", "onBindSafe feedItemFragment 未被 add");
            return false;
        }
        return PoiPreloadServiceImp.LJI().LJ(aweme, this.videoItemParams.getEventType());
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        QLiveData<C1690660tzJ> qLiveData;
        QLiveData<Boolean> qLiveData2;
        if (!T()) {
            return;
        }
        LiveData<LiveLifePitayaPreloadInfo> liveDataLIZJ = PoiPreloadServiceImp.LJI().LIZJ();
        if (liveDataLIZJ != null) {
            liveDataLIZJ.removeObserver((Observer) this.a.getValue());
        }
        FeedItemFragmentVM feedItemFragmentVM = this.b;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.b) != null) {
            qLiveData2.removeObserver(this.c);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.b;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.L4) != null) {
            qLiveData.removeObserver(this.d);
        }
        this.b = null;
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        QLiveData<C1690660tzJ> qLiveData;
        QLiveData<Boolean> qLiveData2;
        if (T() && (videoItemParams = this.videoItemParams) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            this.b = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
            LiveData<LiveLifePitayaPreloadInfo> liveDataLIZJ = PoiPreloadServiceImp.LJI().LIZJ();
            if (liveDataLIZJ != null) {
                liveDataLIZJ.observe(c1025120cfr, (Observer) this.a.getValue());
            }
            FeedItemFragmentVM feedItemFragmentVM = this.b;
            if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.b) != null) {
                qLiveData2.observe(c1025120cfr, this.c);
            }
            FeedItemFragmentVM feedItemFragmentVM2 = this.b;
            if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.L4) != null) {
                qLiveData.observe(c1025120cfr, this.d);
            }
        }
    }
}
