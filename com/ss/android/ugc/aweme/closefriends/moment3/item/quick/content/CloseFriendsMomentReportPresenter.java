package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content;

import X.C1400610mRU;
import X.C1401330mSe;
import X.C1401370mSi;
import X.C1401650mTA;
import X.C1402410mUO;
import X.C1402430mUQ;
import X.C1402880mV9;
import X.C1404260mXN;
import X.C508110JpW;
import X.InterfaceC1400690mRc;
import Y.ACallableS135S0200000_42;
import Y.AConsumerS116S0100000_29;
import Y.AObjectS166S0100000_29;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurManager;
import com.ss.android.ugc.aweme.closefriends.moment.api.VisitorListForVideo;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CloseFriendsMomentReportPresenter extends MomentSyncPresenter {
    public C1401370mSi n;
    public final AObjectS166S0100000_29 o;

    public final FeedParam getFeedParam() {
        return this.d.LJJ();
    }

    public CloseFriendsMomentReportPresenter() {
        super(0);
        this.o = new AObjectS166S0100000_29(this, 74);
    }

    public final void Z() {
        boolean zAreEqual;
        String value;
        C1402880mV9 c1402880mV9;
        QArchLiveData<String> qArchLiveData;
        QArchLiveData<String> qArchLiveData2;
        Aweme awemeLJJJJI;
        String previousPage;
        String eventType;
        long jLongValue;
        QArchLiveData<Long> qArchLiveData3;
        Long value2;
        QArchLiveData<MomentFeedPageParam> qArchLiveData4;
        MomentFeedPageParam value3;
        String enterMethodValue;
        InterfaceC1400690mRc interfaceC1400690mRc;
        Aweme awemeLJII;
        String previousPage2;
        String enterFrom;
        QArchLiveData<MomentFeedPageParam> qArchLiveData5;
        MomentFeedPageParam value4;
        QArchLiveData<Boolean> qArchLiveData6;
        C1400610mRU c1400610mRU = this.a;
        C1402430mUQ c1402430mUQ = c1400610mRU.LJFF;
        if (c1402430mUQ == null) {
            return;
        }
        C1401650mTA c1401650mTA = c1400610mRU.LIZIZ;
        boolean zIsFromUpdateNoticeBobble = false;
        if (c1401650mTA != null && (qArchLiveData6 = c1401650mTA.g) != null) {
            zAreEqual = Intrinsics.areEqual(qArchLiveData6.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String str = null;
        if (zAreEqual && (interfaceC1400690mRc = this.a.LJI) != null && (awemeLJII = interfaceC1400690mRc.LJII()) != null) {
            FeedParam feedParam = getFeedParam();
            if (feedParam != null) {
                previousPage2 = feedParam.getPreviousPage();
            } else {
                previousPage2 = null;
            }
            C1402880mV9 c1402880mV92 = this.a.LIZ;
            if (c1402880mV92 != null && (qArchLiveData5 = c1402880mV92.h) != null && (value4 = qArchLiveData5.getValue()) != null) {
                enterFrom = value4.getEnterFrom();
            } else {
                enterFrom = null;
            }
            C1402410mUO.LJIILLIIL(awemeLJII, previousPage2, enterFrom, null, 24);
        }
        FeedParam feedParam2 = getFeedParam();
        if (feedParam2 == null || (enterMethodValue = feedParam2.getEnterMethodValue()) == null || !enterMethodValue.equals("token_find_popup")) {
            C1402880mV9 c1402880mV93 = this.a.LIZ;
            if (c1402880mV93 != null && (qArchLiveData2 = c1402880mV93.i) != null) {
                value = qArchLiveData2.getValue();
            } else {
                value = null;
            }
            if (Intrinsics.areEqual(value, "") || (c1402880mV9 = this.a.LIZ) == null || (qArchLiveData = c1402880mV9.i) == null || qArchLiveData.getValue() != null) {
            }
        }
        boolean zLJIIIZ = c1402430mUQ.LJIIIZ();
        VideoItemParams videoItemParams = this.d;
        if (videoItemParams != null) {
            awemeLJJJJI = videoItemParams.LJJJJI();
        } else {
            awemeLJJJJI = null;
        }
        boolean zLIZLLL = C1404260mXN.LIZLLL(awemeLJJJJI);
        FeedParam feedParam3 = getFeedParam();
        if (feedParam3 != null) {
            previousPage = feedParam3.getPreviousPage();
        } else {
            previousPage = null;
        }
        FeedParam feedParam4 = getFeedParam();
        if (feedParam4 == null || (eventType = feedParam4.getEnterFrom()) == null) {
            FeedParam feedParam5 = getFeedParam();
            if (feedParam5 != null) {
                eventType = feedParam5.getEventType();
            } else {
                eventType = null;
            }
        }
        C1402880mV9 c1402880mV94 = this.a.LIZ;
        if (c1402880mV94 != null && (qArchLiveData4 = c1402880mV94.h) != null && (value3 = qArchLiveData4.getValue()) != null) {
            zIsFromUpdateNoticeBobble = value3.isFromUpdateNoticeBobble();
        }
        if (c1402430mUQ.LJIIJJI() && TextUtils.equals("close_friends_moment", this.j)) {
            str = "auto";
        }
        C1401650mTA c1401650mTA2 = this.a.LIZIZ;
        if (c1401650mTA2 != null && (qArchLiveData3 = c1401650mTA2.h) != null && (value2 = qArchLiveData3.getValue()) != null) {
            jLongValue = value2.longValue();
        } else {
            jLongValue = -1;
        }
        C1402410mUO.LJIIJJI(c1402430mUQ, previousPage, zLJIIIZ ? 1 : 0, eventType, zIsFromUpdateNoticeBobble, str, Long.valueOf(jLongValue), zLIZLLL);
        VisitorListForVideo visitorListForVideo = c1402430mUQ.LIZIZ;
        if (visitorListForVideo != null) {
            C1402410mUO.LJIILL(visitorListForVideo.getPlayUvCount());
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        this.n = C1401330mSe.LIZ(getQContext().activity());
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData = c1401650mTA.a) != null) {
            qArchLiveData.observe(fragment, new C508110JpW(new ALambdaS502S0200000_29(this, fragment, 19)), true);
        }
    }

    public final void a0(IMomentPost iMomentPost) {
        Aweme aweme = this.l;
        if (aweme != null && !GaussianBlurManager.LJ(iMomentPost)) {
            this.b.add(Observable.fromCallable(new ACallableS135S0200000_42(iMomentPost, aweme, 2)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS502S0200000_29(this, aweme, 20), 39), new AConsumerS116S0100000_29((Function1) new ALambdaS485S0200000_12(this, aweme, 56), 39)));
        }
    }
}
