package com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.component;

import X.C1001030c30;
import X.C1007550cDW;
import X.C1399630mPu;
import X.C1690660tzJ;
import X.C1IJS;
import X.C1IJW;
import X.C992520bpH;
import X.C992980bq1;
import X.C999310c0E;
import X.InterfaceC1659530tB6;
import Y.AObjectS187S0100000_52;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.portrait.DiamondUserPortraitViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class NearbyDiamondComponent extends AbsFeedComponent {
    public final C1399630mPu j;
    public C999310c0E k;
    public DiamondUserPortraitViewModel l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "NearbyDiamondComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStart() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
        super.onPause();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        this.a.feedPlayerContext().removeObserverForever(this.j);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0mPu] */
    public NearbyDiamondComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = new FeedPlayContextObserver() { // from class: X.0mPu
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.G0 | FeedPlayContextObserver.C0;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam feedPausePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                NearbyVideoAttribute nearbyVideoAttribute;
                DiamondUserPortraitViewModel diamondUserPortraitViewModel;
                C1007550cDW c1007550cDWBl1;
                Aweme currentAweme;
                String aid;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                Aweme currentAweme2 = this.a.getCurrentAweme();
                if (currentAweme2 != null && (nearbyVideoAttribute = currentAweme2.nearbyVideoAttribute) != null && nearbyVideoAttribute.isLocalLifeVideo == 1 && param.LJFF() >= 50.0f && (diamondUserPortraitViewModel = this.a.l) != null && (c1007550cDWBl1 = diamondUserPortraitViewModel.bl1()) != null && (currentAweme = this.a.getCurrentAweme()) != null && (aid = currentAweme.getAid()) != null && !((ArrayList) c1007550cDWBl1.LIZLLL).contains(aid)) {
                    c1007550cDWBl1.LIZJ++;
                    ((ArrayList) c1007550cDWBl1.LIZLLL).add(aid);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam param) {
                NearbyVideoAttribute nearbyVideoAttribute;
                DiamondUserPortraitViewModel diamondUserPortraitViewModel;
                C1007550cDW c1007550cDWBl1;
                Aweme currentAweme;
                String aid;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, param);
                Aweme currentAweme2 = this.a.getCurrentAweme();
                if (currentAweme2 != null && (nearbyVideoAttribute = currentAweme2.nearbyVideoAttribute) != null && nearbyVideoAttribute.isLocalLifeVideo == 1 && (diamondUserPortraitViewModel = this.a.l) != null && (c1007550cDWBl1 = diamondUserPortraitViewModel.bl1()) != null && (currentAweme = this.a.getCurrentAweme()) != null && (aid = currentAweme.getAid()) != null && !((ArrayList) c1007550cDWBl1.LIZLLL).contains(aid)) {
                    c1007550cDWBl1.LIZJ++;
                    ((ArrayList) c1007550cDWBl1.LIZLLL).add(aid);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        C1IJW c1ijwAl1;
        long j;
        C1IJS c1ijsYk1;
        long j2;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        DiamondUserPortraitViewModel diamondUserPortraitViewModel = this.l;
        if (diamondUserPortraitViewModel != null) {
            if (diamondUserPortraitViewModel.a > 0 && (c1ijsYk1 = diamondUserPortraitViewModel.Yk1()) != null) {
                C1IJS c1ijsYk12 = diamondUserPortraitViewModel.Yk1();
                if (c1ijsYk12 != null) {
                    j2 = c1ijsYk12.LIZ;
                } else {
                    j2 = 0;
                }
                c1ijsYk1.LIZ = (j2 + System.currentTimeMillis()) - diamondUserPortraitViewModel.a;
            }
            diamondUserPortraitViewModel.a = 0L;
            if (diamondUserPortraitViewModel.b > 0 && (c1ijwAl1 = diamondUserPortraitViewModel.al1()) != null) {
                C1IJW c1ijwAl12 = diamondUserPortraitViewModel.al1();
                if (c1ijwAl12 != null) {
                    j = c1ijwAl12.LIZ;
                } else {
                    j = 0;
                }
                c1ijwAl1.LIZ = j + (System.currentTimeMillis() - diamondUserPortraitViewModel.b);
            }
            diamondUserPortraitViewModel.b = 0L;
            int i = params.LIZ;
            if (i != -1 && i != 1 && diamondUserPortraitViewModel.d) {
                diamondUserPortraitViewModel.dl1();
            }
            diamondUserPortraitViewModel.d = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        DiamondUserPortraitViewModel diamondUserPortraitViewModel = this.l;
        if (diamondUserPortraitViewModel != null) {
            diamondUserPortraitViewModel.a = System.currentTimeMillis();
            int i = params.LIZ;
            long j = 0;
            if (i != -1 && i != 1 && !diamondUserPortraitViewModel.d) {
                diamondUserPortraitViewModel.cl1("enter");
                diamondUserPortraitViewModel.h = new C1IJS();
                C1IJW c1ijw = new C1IJW();
                C1IJW c1ijwAl1 = diamondUserPortraitViewModel.al1();
                if (c1ijwAl1 != null) {
                    j = c1ijwAl1.LJ;
                }
                c1ijw.LJ = j;
                diamondUserPortraitViewModel.i = c1ijw;
                diamondUserPortraitViewModel.j = new C1007550cDW();
                diamondUserPortraitViewModel.b = System.currentTimeMillis();
            } else if (diamondUserPortraitViewModel.c && diamondUserPortraitViewModel.b <= 0) {
                diamondUserPortraitViewModel.b = System.currentTimeMillis();
            }
            diamondUserPortraitViewModel.d = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragmentP;
        FragmentActivity activity;
        Fragment fragmentP2;
        MutableLiveData<C1001030c30> mutableLiveData;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
        if (interfaceC1659530tB6 != null && (fragmentP2 = interfaceC1659530tB6.getFragmentP()) != null) {
            FeedPlayerContext feedPlayerContext = this.a.feedPlayerContext();
            if (feedPlayerContext != null) {
                feedPlayerContext.observer(fragmentP2, this.j);
            }
            C999310c0E c999310c0ELIZ = C992520bpH.LIZ(fragmentP2);
            this.k = c999310c0ELIZ;
            if (c999310c0ELIZ != null && (mutableLiveData = c999310c0ELIZ.A) != null) {
                mutableLiveData.observe(fragmentP2, new AObjectS187S0100000_52(this, 9));
            }
        }
        InterfaceC1659530tB6 interfaceC1659530tB62 = this.a;
        if (interfaceC1659530tB62 != null && (fragmentP = interfaceC1659530tB62.getFragmentP()) != null && (activity = fragmentP.getActivity()) != null) {
            this.l = C992980bq1.LIZ(activity);
        }
    }
}
