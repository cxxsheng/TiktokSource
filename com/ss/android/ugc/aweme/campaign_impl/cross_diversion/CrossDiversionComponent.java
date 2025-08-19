package com.ss.android.ugc.aweme.campaign_impl.cross_diversion;

import X.C1BN0;
import X.C964303j4;
import X.C964503j6;
import X.InterfaceC1234520i7b;
import X.InterfaceC1659530tB6;
import X.InterfaceC565180LzN;
import X.InterfaceC829820Wa9;
import X.InterfaceC964403j5;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionManager;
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
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CrossDiversionComponent extends AbsFeedComponent {
    public String j;
    public final C964303j4 k;
    public final C964503j6 l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "CrossDiversionComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        onDestroyView();
        CampaignLogger.INSTANCE.d("CrossDiversionComponent", "onDestroy");
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.bH0(this.k);
        }
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != null) {
            homeSideBarAbility.LJJJJZ(this.l);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.03j4] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.03j6] */
    public CrossDiversionComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = new InterfaceC1234520i7b() { // from class: X.03j4
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                Iterator<Map.Entry<String, InterfaceC964403j5>> it = CrossDiversionManager.LJIIJ.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().LIZLLL(tabId, otherTabChangeInfo);
                }
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a.LJJLIIJ());
                sb.append(" tab change to ");
                sb.append(tabId);
                campaignLogger.d("CrossDiversionComponent", StringBuilderCache.release(sb));
            }
        };
        this.l = new InterfaceC565180LzN() { // from class: X.03j6
            @Override // X.InterfaceC565180LzN
            public final void onClose() {
                CampaignLogger.INSTANCE.d("CrossDiversionComponent", "sideBar close");
            }

            @Override // X.InterfaceC565180LzN
            public final void onOpen() {
                Iterator<Map.Entry<String, InterfaceC964403j5>> it = CrossDiversionManager.LJIIJ.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().LIZIZ();
                }
                CampaignLogger.INSTANCE.d("CrossDiversionComponent", "sideBar open");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!((Boolean) CrossDiversionBuoyExperiment.LIZ.getValue()).booleanValue()) {
            return;
        }
        CampaignLogger.INSTANCE.d("CrossDiversionComponent", "onViewCreated CrossDiversionBuoyExperiment true");
        try {
            Fragment fragment = getFragment();
            if (fragment != null) {
                this.a.feedPlayerContext().observer(fragment, new FeedPlayContextObserver() { // from class: X.0mLs
                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                    public final long getFeedPlayerContextFlags() {
                        return FeedPlayContextObserver.FLAG_RenderFirstFrame;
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
                    public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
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
                    public final void j9(FeedFirstFrameParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                        Iterator<Map.Entry<String, InterfaceC964403j5>> it = CrossDiversionManager.LJIIJ.entrySet().iterator();
                        while (it.hasNext()) {
                            it.next().getValue().LJ(this.a.LJJLIIJ());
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
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.cro4.cro14", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreate ");
            sb.append(th.getMessage());
            campaignLogger.e("CrossDiversionComponent", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        String aid;
        String aid2;
        super.onPageSelected(i);
        Iterator<Map.Entry<String, InterfaceC964403j5>> it = CrossDiversionManager.LJIIJ.entrySet().iterator();
        while (true) {
            aid = null;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC964403j5 value = it.next().getValue();
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            }
            value.LIZ(aid, this.j, this.a.feedDataContext().v3());
        }
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null) {
            aid2 = currentAweme2.getAid();
        } else {
            aid2 = null;
        }
        this.j = aid2;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected curAid: ");
        Aweme currentAweme3 = getCurrentAweme();
        if (currentAweme3 != null) {
            aid = currentAweme3.getAid();
        }
        sb.append(aid);
        sb.append(", position: ");
        sb.append(i);
        campaignLogger.d("CrossDiversionComponent", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        CampaignLogger.INSTANCE.d("CrossDiversionComponent", "onViewCreated");
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.kf1(this.k);
        }
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != null) {
            homeSideBarAbility.LJLJJLL(this.l);
        }
    }
}
