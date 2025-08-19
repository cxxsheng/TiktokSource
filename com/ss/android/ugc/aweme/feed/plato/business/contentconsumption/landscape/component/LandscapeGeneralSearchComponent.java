package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component;

import X.C09EG;
import X.C1688800twJ;
import X.C1688830twM;
import X.C1688880twR;
import X.C1688920twV;
import X.C21629519e6;
import X.InterfaceC1659530tB6;
import android.content.Intent;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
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
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.longvideoplus.settings.LongVideoAutoPlayNextSetting;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.service.IGeneralSearchDataService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS609S0200000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LandscapeGeneralSearchComponent extends LandscapeBaseComponent {

    /* renamed from: t, reason: collision with root package name */
    public static final Lazy<Boolean> f9961t = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(329));
    public static final Lazy<Boolean> u = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(330));

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LandscapeGeneralSearchComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final boolean LJLLI() {
        return ((C1688920twV) LongVideoAutoPlayNextSetting.LIZIZ.getValue()).LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeGeneralSearchComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final void LJLL(LandscapeListData listData, Intent intent) {
        Aweme awemeLIZ;
        final String aid;
        Intrinsics.checkNotNullParameter(listData, "listData");
        super.LJLL(listData, intent);
        if (!C1688880twR.LIZ() || !u.getValue().booleanValue()) {
            return;
        }
        Aweme awemeLIZ2 = listData.LIZ();
        if ((awemeLIZ2 == null || !awemeLIZ2.isCopyRightLongVideo()) && (awemeLIZ = listData.LIZ()) != null && (aid = awemeLIZ.getAid()) != null) {
            final float currentPosition = (this.a.feedPlayerContext().LJIIJ().getCurrentPosition() * 100.0f) / this.a.feedPlayerContext().LJIIJ().getDuration();
            int awemePosition = this.a.feedDataContext().getAwemePosition(aid);
            if (awemePosition >= 0) {
                this.a.feedViewPagerContext().LJIILJJIL(awemePosition);
                this.a.feedPlayerContext().LJJIIJZLJL(aid);
                this.a.feedPlayerContext().observerForever(new FeedPlayContextObserver() { // from class: X.0mNy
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
                        if (Intrinsics.areEqual(param.getId(), aid)) {
                            IFeedViewHolder currentViewHolder = this.getCurrentViewHolder();
                            if (currentViewHolder != null && (contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolder.getDelegateP(ContentConsumptionViewHolderDelegate.class)) != null) {
                                contentConsumptionViewHolderDelegate.hideCover("bg_play");
                            }
                            this.a.feedPlayerContext().removeObserverForever(this);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void j9(FeedFirstFrameParam param) {
                        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
                        Intrinsics.checkNotNullParameter(param, "param");
                        if (Intrinsics.areEqual(param.getId(), aid)) {
                            this.a.feedPlayerContext().LJIIJ().seek(currentPosition);
                            IFeedViewHolder currentViewHolder = this.getCurrentViewHolder();
                            if (currentViewHolder != null && (contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolder.getDelegateP(ContentConsumptionViewHolderDelegate.class)) != null) {
                                contentConsumptionViewHolderDelegate.hideCover("bg_play");
                            }
                            this.a.feedPlayerContext().removeObserverForever(this);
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
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final C09EG LJLJL(C09EG defaultPara, Aweme aweme) {
        LandscapeListData landscapeListDataLIZ;
        Intrinsics.checkNotNullParameter(defaultPara, "defaultPara");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ISearchService.LIZ.getClass();
        String str = "";
        if (ISearchService.Companion.LIZJ() && C1688880twR.LIZ()) {
            C1688800twJ c1688800twJ = new C1688800twJ(defaultPara);
            c1688800twJ.LIZIZ("from_page", "general_search");
            c1688800twJ.LIZIZ("enter_from", "general_search");
            c1688800twJ.LIZJ("can_scroll", C1688880twR.LIZ());
            c1688800twJ.LIZ(!C1688880twR.LIZ() ? 1 : 0);
            if (ICastInnerService.LIZ.getInstance().LIZ()) {
                String searchKeyword = this.a.getFeedParamP().getSearchKeyword();
                if (searchKeyword == null) {
                    searchKeyword = "";
                }
                c1688800twJ.LIZIZ("search_keyword", searchKeyword);
                String searchId = this.a.getFeedParamP().getSearchId();
                if (searchId != null) {
                    str = searchId;
                }
                c1688800twJ.LIZIZ("search_id", str);
            }
            Hive.INSTANCE.loadServiceByUser(IGeneralSearchDataService.class, "general_search", new ALambdaS609S0200000_33(this, c1688800twJ, 5));
            List<Aweme> listV3 = this.a.feedDataContext().v3();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listV3) {
                Aweme aweme2 = (Aweme) obj;
                if (!C21629519e6.LJJLIIIJLLLLLLLZ(aweme2) && !C21629519e6.LJJJIL(aweme2) && LongerVideoSizeUtils.isHorizontal(aweme2)) {
                    arrayList.add(obj);
                }
            }
            int iIndexOf = arrayList.indexOf(aweme);
            if (iIndexOf >= 0 && iIndexOf < arrayList.size()) {
                landscapeListDataLIZ = new LandscapeListData(defaultPara.LIZIZ.LIZJ, false, iIndexOf, (List) arrayList, 24);
            } else {
                landscapeListDataLIZ = C1688830twM.LIZ(aweme, defaultPara.LIZIZ.LIZJ, false);
            }
            return c1688800twJ.LIZLLL(landscapeListDataLIZ);
        }
        if (ICastInnerService.LIZ.getInstance().LIZ()) {
            C1688800twJ c1688800twJ2 = new C1688800twJ(defaultPara);
            String searchKeyword2 = this.a.getFeedParamP().getSearchKeyword();
            if (searchKeyword2 == null) {
                searchKeyword2 = "";
            }
            c1688800twJ2.LIZIZ("search_keyword", searchKeyword2);
            String searchId2 = this.a.getFeedParamP().getSearchId();
            if (searchId2 != null) {
                str = searchId2;
            }
            c1688800twJ2.LIZIZ("search_id", str);
            return c1688800twJ2.LIZLLL(defaultPara.LIZIZ);
        }
        super.LJLJL(defaultPara, aweme);
        return defaultPara;
    }
}
