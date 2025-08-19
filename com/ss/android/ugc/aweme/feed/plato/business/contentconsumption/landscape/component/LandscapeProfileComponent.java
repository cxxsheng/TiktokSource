package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component;

import X.AbstractC1023460cdB;
import X.C09EG;
import X.C1220840hlX;
import X.C1688800twJ;
import X.C1688830twM;
import X.C1688920twV;
import X.C21629519e6;
import X.InterfaceC1659530tB6;
import X.InterfaceC1688750twE;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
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
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.longvideoplus.settings.LongVideoAutoPlayNextSetting;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.service.IPersonalDataService;
import com.ss.android.ugc.aweme.service.PersonalDataService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LandscapeProfileComponent extends LandscapeBaseComponent {

    /* renamed from: t, reason: collision with root package name */
    public boolean f9962t;
    public ILandscapeDataSource u;
    public final String v;

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final void LJLLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LandscapeProfileComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final boolean LJLLI() {
        return ((C1688920twV) LongVideoAutoPlayNextSetting.LIZIZ.getValue()).LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeProfileComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        new ArrayList();
        this.v = feedContext.getFeedParamP().getTabName();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final void LJLL(LandscapeListData listData, Intent intent) {
        final String aid;
        Intrinsics.checkNotNullParameter(listData, "listData");
        super.LJLL(listData, intent);
        if (this.f9962t) {
            Aweme awemeLIZ = listData.LIZ();
            if (awemeLIZ != null && awemeLIZ.isCopyRightLongVideo()) {
                return;
            }
            Aweme awemeLIZ2 = listData.LIZ();
            if (awemeLIZ2 == null || (aid = awemeLIZ2.getAid()) == null) {
                aid = "";
            }
            final float currentPosition = (this.a.feedPlayerContext().LJIIJ().getCurrentPosition() * 100.0f) / this.a.feedPlayerContext().LJIIJ().getDuration();
            int awemePosition = this.a.feedDataContext().getAwemePosition(aid);
            if (awemePosition < 0) {
                return;
            }
            this.a.feedViewPagerContext().LJIILJJIL(awemePosition);
            this.a.feedPlayerContext().LJJIIJZLJL(aid);
            this.a.feedPlayerContext().observerForever(new FeedPlayContextObserver() { // from class: X.0mNx
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_RenderFirstFrame;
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
                public final void Na(FeedResumePlayParam param) {
                    ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                    if (Intrinsics.areEqual(param.getId(), aid)) {
                        IFeedViewHolder currentViewHolder = this.a.getCurrentViewHolder();
                        if (currentViewHolder != null && (contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolder.getDelegateP(ContentConsumptionViewHolderDelegate.class)) != null) {
                            contentConsumptionViewHolderDelegate.hideCover("bg_play");
                        }
                        this.a.a.feedPlayerContext().removeObserverForever(this);
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam param) {
                    ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                    if (Intrinsics.areEqual(param.getId(), aid)) {
                        this.a.a.feedPlayerContext().LJIIJ().seek(currentPosition);
                        IFeedViewHolder currentViewHolder = this.a.getCurrentViewHolder();
                        if (currentViewHolder != null && (contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolder.getDelegateP(ContentConsumptionViewHolderDelegate.class)) != null) {
                            contentConsumptionViewHolderDelegate.hideCover("bg_play");
                        }
                        this.a.a.feedPlayerContext().removeObserverForever(this);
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
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final C09EG LJLJL(C09EG defaultPara, Aweme aweme) {
        boolean z;
        String str;
        IPersonalDataService iPersonalDataServiceLIZIZ;
        Intrinsics.checkNotNullParameter(defaultPara, "defaultPara");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if ((Intrinsics.areEqual(getEventType(), "personal_homepage") || Intrinsics.areEqual(getEventType(), "others_homepage")) && Intrinsics.areEqual(this.v, "output")) {
            z = true;
        } else {
            z = false;
        }
        this.f9962t = z;
        String eventType = getEventType();
        if (Intrinsics.areEqual(eventType, "personal_homepage")) {
            str = "personal_homepage_landscape_mode";
        } else {
            if (!Intrinsics.areEqual(eventType, "others_homepage")) {
                return defaultPara;
            }
            str = "others_homepage_landscape_mode";
        }
        C1688800twJ c1688800twJ = new C1688800twJ(defaultPara);
        c1688800twJ.LIZIZ("from_page", getEventType());
        c1688800twJ.LIZIZ("enter_from", str);
        c1688800twJ.LIZJ("can_scroll", this.f9962t);
        c1688800twJ.LIZ(!this.f9962t ? 1 : 0);
        if (this.f9962t) {
            List<Aweme> listV3 = this.a.feedDataContext().v3();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listV3) {
                Aweme aweme2 = (Aweme) obj;
                if (!C21629519e6.LJJJIL(aweme2) && !LongerVideoSizeUtils.LIZJ(aweme2)) {
                    arrayList.add(obj);
                }
            }
            int iIndexOf = arrayList.indexOf(aweme);
            if (iIndexOf >= 0) {
                Fragment fragmentP = this.a.getFragmentP();
                if (fragmentP instanceof InterfaceC1688750twE) {
                    IBaseListFragmentPanel iBaseListFragmentPanelR2 = ((InterfaceC1688750twE) fragmentP).r2();
                    if (iBaseListFragmentPanelR2 instanceof BaseListFragmentPanel) {
                        Object viewModel = ((BaseListFragmentPanel) iBaseListFragmentPanelR2).getViewModel();
                        if ((viewModel instanceof AbstractC1023460cdB) && viewModel != null) {
                            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPersonalDataService.class, false);
                            if (serviceFromMap != null) {
                                iPersonalDataServiceLIZIZ = (IPersonalDataService) serviceFromMap;
                            } else {
                                iPersonalDataServiceLIZIZ = PersonalDataService.LIZIZ();
                            }
                            C1220840hlX c1220840hlXLIZ = iPersonalDataServiceLIZIZ.LIZ(aweme, this.v, listV3, str, this.a.feedDataContext().hasMore(), this.a.feedDataContext().LIZJ());
                            this.u = c1220840hlXLIZ;
                            Intrinsics.checkNotNull(c1220840hlXLIZ);
                            c1688800twJ.LJ(c1220840hlXLIZ);
                            return c1688800twJ.LIZLLL(new LandscapeListData(defaultPara.LIZIZ.LIZJ, false, iIndexOf, (List) arrayList, 24));
                        }
                    }
                }
            }
            return c1688800twJ.LIZLLL(C1688830twM.LIZ(aweme, defaultPara.LIZIZ.LIZJ, false));
        }
        return c1688800twJ.LIZLLL(C1688830twM.LIZ(aweme, defaultPara.LIZIZ.LIZJ, false));
    }
}
