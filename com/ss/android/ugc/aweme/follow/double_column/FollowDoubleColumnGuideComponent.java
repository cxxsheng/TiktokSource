package com.ss.android.ugc.aweme.follow.double_column;

import X.C039G;
import X.C0O4K;
import X.C1400250mQu;
import X.C140P;
import X.C20206113v6;
import X.InterfaceC1400260mQv;
import X.InterfaceC1400270mQw;
import X.InterfaceC1659530tB6;
import X.InterfaceC20137713k4;
import X.InterfaceC927910a94;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.double_column.experiment.DoubleColumnEntranceExperiment;
import com.ss.android.ugc.aweme.feed.double_column.guide.PinchEntranceTrigger;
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
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.follow.double_column.FollowDoubleColumnGuideComponent;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FollowDoubleColumnGuideComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection j;
    public InterfaceC927910a94 f;
    public InterfaceC1400260mQv g;
    public InterfaceC1400270mQw h;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 365));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 364));
    public final C1400250mQu i = new FeedPlayContextObserver() { // from class: X.0mQu
        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.C0;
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
        public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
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
            InterfaceC927910a94 interfaceC927910a94;
            InterfaceC1400270mQw interfaceC1400270mQw;
            InterfaceC1400260mQv interfaceC1400260mQv;
            IFeedDataContext iFeedDataContextFeedDataContext;
            Aweme currentItem;
            FeedPlayerContext feedPlayerContext;
            IFeedDataContext iFeedDataContextFeedDataContext2;
            Aweme currentItem2;
            Intrinsics.checkNotNullParameter(param, "param");
            if ((param.LIZLLL() * param.LJFF()) / 100 > 2000.0f && (interfaceC927910a94 = this.a.f) != null && !interfaceC927910a94.isSkylightShowing()) {
                if ((!C1399880mQJ.LIZJ && !Intrinsics.areEqual(C1399880mQJ.LIZLLL, C1399880mQJ.LIZ) && C1399880mQJ.LIZIZ < 3) || (interfaceC1400270mQw = this.a.h) == null || interfaceC1400270mQw.LIZ() || (interfaceC1400260mQv = this.a.g) == null || interfaceC1400260mQv.RI()) {
                    return;
                }
                FollowDoubleColumnGuideComponent followDoubleColumnGuideComponent = this.a;
                InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) followDoubleColumnGuideComponent.e.getValue();
                if (interfaceC1659530tB6 == null || (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) == null || (currentItem = iFeedDataContextFeedDataContext.getCurrentItem()) == null || currentItem.getAwemeType() != 0) {
                    return;
                }
                InterfaceC1659530tB6 interfaceC1659530tB62 = (InterfaceC1659530tB6) followDoubleColumnGuideComponent.e.getValue();
                if ((interfaceC1659530tB62 != null && (iFeedDataContextFeedDataContext2 = interfaceC1659530tB62.feedDataContext()) != null && (currentItem2 = iFeedDataContextFeedDataContext2.getCurrentItem()) != null && currentItem2.isStory()) || (((Number) DoubleColumnEntranceExperiment.LIZ.getValue()).intValue() & 2) != 2 || ComplianceServiceProvider.businessService().isGuestMode()) {
                    return;
                }
                Keva keva = ViewOnTouchListenerC1079020e4n.j;
                if (!C03AT.LIZ("homepage_follow")) {
                    return;
                }
                FragmentActivity fragmentActivityLJIILIIL = followDoubleColumnGuideComponent.LJIILIIL();
                Intrinsics.checkNotNull(fragmentActivityLJIILIIL);
                PopViewManager.LJIIIIZZ(fragmentActivityLJIILIIL, new String[]{"PinchEntranceTrigger"}, new ALambdaS855S0100000_24(followDoubleColumnGuideComponent, 563));
                C112K c112k = C112J.LIZJ;
                FragmentActivity fragmentActivityLJIILIIL2 = followDoubleColumnGuideComponent.LJIILIIL();
                Intrinsics.checkNotNull(fragmentActivityLJIILIIL2);
                FragmentActivity fragmentActivityLJIILIIL3 = followDoubleColumnGuideComponent.LJIILIIL();
                Intrinsics.checkNotNull(fragmentActivityLJIILIIL3);
                PopViewManager.LJIIJJI(C112K.LIZ(c112k, fragmentActivityLJIILIIL2, fragmentActivityLJIILIIL3), PinchEntranceTrigger.LIZ);
                InterfaceC1659530tB6 interfaceC1659530tB63 = (InterfaceC1659530tB6) followDoubleColumnGuideComponent.e.getValue();
                if (interfaceC1659530tB63 == null || (feedPlayerContext = interfaceC1659530tB63.feedPlayerContext()) == null) {
                    return;
                }
                feedPlayerContext.removeObserverForever(followDoubleColumnGuideComponent.i);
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

    static {
        ArrayList arrayList = new ArrayList(2);
        j = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_HANDLE_RESUME_P, false, "handleResumeP"));
        arrayList.add(new C0O4K(102, 0, FollowPageState.ON_HANDLE_PAUSE_P, false, "handlePauseP"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return j;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowDoubleColumnGuideComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        C20206113v6 c20206113v6LIZJ;
        FeedPlayerContext feedPlayerContext2;
        InterfaceC20137713k4 interfaceC20137713k4GZ0;
        if (i == 101) {
            this.f = (InterfaceC927910a94) LJIIJ(InterfaceC927910a94.class);
            this.g = (InterfaceC1400260mQv) LJIIJ(InterfaceC1400260mQv.class);
            C140P c140p = (C140P) LJIIJ(C140P.class);
            if (c140p != null && (interfaceC20137713k4GZ0 = c140p.gZ0()) != null) {
                c20206113v6LIZJ = interfaceC20137713k4GZ0.LIZJ();
            } else {
                c20206113v6LIZJ = null;
            }
            this.h = c20206113v6LIZJ;
            InterfaceC1659530tB6 interfaceC1659530tB62 = (InterfaceC1659530tB6) this.e.getValue();
            if (interfaceC1659530tB62 != null && (feedPlayerContext2 = interfaceC1659530tB62.feedPlayerContext()) != null) {
                feedPlayerContext2.observerForever(this.i);
                return;
            }
            return;
        }
        if (i == 102 && (interfaceC1659530tB6 = (InterfaceC1659530tB6) this.e.getValue()) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this.i);
        }
    }
}
