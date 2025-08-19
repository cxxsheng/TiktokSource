package com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter;

import X.C09E8;
import X.C09EB;
import X.C09EM;
import X.C1025120cfr;
import X.C1348700l5l;
import X.C1693090u3E;
import X.C1693360u3f;
import X.C1695730u7U;
import X.C1701880uHP;
import X.InterfaceC2336808yx;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS144S0100000_4;
import Y.AObserverS238S0100000_4;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.IRelatedVideoActivityCallBack;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.viewmodel.PaidLVideoVideoModel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class PaidLVideoRootPresenter extends C1348700l5l {
    public float A;
    public final C09E8 B;
    public final DynamicVideoViewHolder u;
    public Aweme v;
    public FeedItemFragmentVM w;
    public PaidLVideoVideoModel x;
    public InterfaceC2336808yx y;
    public final AObjectS144S0100000_4 z;

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        this.A = -1.0f;
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS835S0100000_4(this, 230));
    }

    public final void LJJJJIZL() {
        String aid;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        if (C1693090u3E.LJIIJ(this.v)) {
            return;
        }
        PaidLVideoVideoModel paidLVideoVideoModel = this.x;
        if (paidLVideoVideoModel != null && (qLiveData2 = paidLVideoVideoModel.f) != null) {
            qLiveData2.setValue(Boolean.TRUE);
        }
        FeedItemFragmentVM feedItemFragmentVM = this.w;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.g5) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
        Aweme aweme = this.v;
        if (aweme != null) {
            aweme.setShouldStopAweme(true);
        }
        LJJJJJL(true);
        HashMap<String, Boolean> map = C09EB.LIZ;
        Aweme aweme2 = this.v;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        map.put(aid, Boolean.TRUE);
    }

    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS529S0200000_4(this, videoItemParams, 43));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.09E8] */
    public PaidLVideoRootPresenter(DynamicVideoViewHolder videoHolder) {
        Intrinsics.checkNotNullParameter(videoHolder, "videoHolder");
        this.u = videoHolder;
        this.z = new AObjectS144S0100000_4(this, 39);
        this.A = -1.0f;
        this.B = new IRelatedVideoActivityCallBack() { // from class: X.09E8
            @Override // com.ss.android.ugc.aweme.api.IRelatedVideoActivityCallBack
            public final void onAwemeChanged(Aweme aweme, Aweme aweme2, String str, float f) {
                IRelatedVideoActivityCallBack.DefaultImpls.onAwemeChanged(this, aweme, aweme2, str, f);
            }
        };
    }

    public final void LJJJJI(boolean z) {
        if (z && C1693090u3E.LJII(this.v)) {
            InterfaceC2336808yx interfaceC2336808yx = this.y;
            if (interfaceC2336808yx != null) {
                interfaceC2336808yx.Ht(this.z);
                return;
            }
            return;
        }
        InterfaceC2336808yx interfaceC2336808yx2 = this.y;
        if (interfaceC2336808yx2 == null) {
            return;
        }
        interfaceC2336808yx2.u71(this.z);
    }

    public final void LJJJJJL(boolean z) {
        if (!C1693090u3E.LJIIJ(this.g.getAweme()) && z) {
            getQuery().LJIIJ(R.id.s0d).LJIIL();
            getQuery().LJIIJ(R.id.s0p).LJJIJLIJ(0);
        } else {
            getQuery().LJIIJ(R.id.s0d).LJJIJLIJ(0);
            getQuery().LJIIJ(R.id.s0p).LJIIL();
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        QLiveData<String> qLiveData3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.w = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        IRelatedVideoService iRelatedVideoService = IRelatedVideoService.Companion.get();
        C1025120cfr feedItemFragment = this.g.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        this.y = iRelatedVideoService.LIZLLL(feedItemFragment);
        FeedItemFragmentVM feedItemFragmentVM = this.w;
        if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.p) != null) {
            qLiveData3.observe(fragment, new AObserverS238S0100000_4(this, 27));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.w;
        if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.k) != null) {
            qLiveData2.observe(fragment, new AObserverS238S0100000_4(this, 28));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.w;
        if (feedItemFragmentVM3 != null && (qLiveData = feedItemFragmentVM3.h) != null) {
            qLiveData.observe(fragment, new AObserverS238S0100000_4(this, 29));
        }
        PaidLVideoVideoModel paidLVideoVideoModel = (PaidLVideoVideoModel) new ViewModelLazy(Reflection.getOrCreateKotlinClass(PaidLVideoVideoModel.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4(fragment, 229), (Function0<Unit>) 915), AFLambdaS300S0000000_4.get$arr$(380)).getValue();
        this.x = paidLVideoVideoModel;
        Intrinsics.checkNotNull(paidLVideoVideoModel);
        paidLVideoVideoModel.c.observe(fragment, new AObserverS238S0100000_4(this, 30));
        PaidLVideoVideoModel paidLVideoVideoModel2 = this.x;
        Intrinsics.checkNotNull(paidLVideoVideoModel2);
        paidLVideoVideoModel2.e.observe(fragment, new AObserverS238S0100000_4(this, 31));
        getQuery().LJFF(new ACListenerS42S0100000_4(this, 262));
        Aweme aweme = this.g.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        C09EM.LIZIZ(aweme, "homepage_hot");
    }

    public final void LJJJIL(Aweme aweme) {
        String aid;
        String aid2;
        EpisodeInfoStructNew episodeInfoStructNew;
        EpisodeInfoStructNew episodeInfoStructNew2;
        if (aweme != null) {
            Aweme aweme2 = this.v;
            String str = null;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, aweme.getAid())) {
                if (C1693090u3E.LJII(aweme) && !C1695730u7U.LJJIIZI(aweme)) {
                    return;
                }
                HashMap<String, Boolean> map = C09EB.LIZ;
                Aweme aweme3 = this.v;
                if (aweme3 != null) {
                    aid2 = aweme3.getAid();
                } else {
                    aid2 = null;
                }
                map.remove(aid2);
                if (!C1695730u7U.LJJIIZI(aweme)) {
                    C1693360u3f.LJIIJJI(this.v, this.g.getEventType());
                }
                LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
                if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                    Aweme aweme4 = this.v;
                    if (aweme4 != null) {
                        Aweme aweme5 = (Aweme) aweme4.getOtherParam("paid_format_backup_aweme");
                        Aweme aweme6 = aweme5;
                        if (aweme5 == null) {
                            Aweme awemeM838clone = aweme4.m838clone();
                            awemeM838clone.update(aweme4);
                            aweme4.putOtherParams("paid_format_backup_aweme", awemeM838clone);
                            aweme6 = awemeM838clone;
                        }
                        LVideoBriefStruct lVideoBriefStruct2 = aweme6.lvideoBrief;
                        if (lVideoBriefStruct2 != null && (episodeInfoStructNew2 = lVideoBriefStruct2.episodeInfo) != null) {
                            str = episodeInfoStructNew2.feedTitle;
                        }
                    }
                    episodeInfoStructNew.feedTitle = str;
                }
                Aweme aweme7 = this.v;
                if (aweme7 != null) {
                    aweme7.removeOtherParam("paid_format_backup_aweme");
                }
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                if (iAwemeServiceLJIJI != null) {
                    iAwemeServiceLJIJI.LLIIIZ(aweme);
                }
                Aweme aweme8 = this.v;
                if (aweme8 != null) {
                    aweme8.update(aweme);
                }
                this.u.bind(this.v);
                TimonTransmit.android_view_View_postDelayed(getView(), new Runnable() { // from class: X.09EA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FeedPlayerContext feedPlayerContext = this.a.g.mFeedContext.feedPlayerContext();
                        PaidLVideoRootPresenter paidLVideoRootPresenter = this.a;
                        feedPlayerContext.LJJIJL(paidLVideoRootPresenter.v, true, paidLVideoRootPresenter.u);
                    }
                }, 50L);
            }
        }
    }

    public final void LJJJJ(final boolean z, final boolean z2) {
        LJJJJI(false);
        if (z && !AccountProxyService.get().userService().isLogin()) {
            AccountProxyService.showLogin(getQContext().activity(), "", "", null, new AccountProxyService.OnLoginCallback() { // from class: X.09E9
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    FragmentActivity fragmentActivityActivity = this.a.getQContext().activity();
                    VideoItemParams videoItemParams = this.a.g;
                    Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s-1207499221(...)");
                    C1701880uHP.LIZ(fragmentActivityActivity, videoItemParams, z, z2, this.a.B);
                }
            });
            return;
        }
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        VideoItemParams videoItemParams = this.g;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
        C1701880uHP.LIZ(fragmentActivityActivity, videoItemParams, z, z2, this.B);
    }
}
