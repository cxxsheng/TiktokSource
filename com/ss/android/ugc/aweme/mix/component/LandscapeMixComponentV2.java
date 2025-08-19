package com.ss.android.ugc.aweme.mix.component;

import X.AbstractC554310Lhq;
import X.C09EG;
import X.C1688800twJ;
import X.C1688830twM;
import X.C20279914Gs;
import X.C554280Lhn;
import X.C554400Lhz;
import X.C554420Li1;
import X.C979103lS;
import X.InterfaceC1659530tB6;
import X.InterfaceC1688750twE;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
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
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewpager.AsyncQListDataSource;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.component.LandscapeMixComponentV2;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import com.ss.android.ugc.aweme.mix.service.DetailMixOperatorServiceImpl;
import com.ss.android.ugc.aweme.mix.service.IDetailMixOperatorService;
import com.ss.android.ugc.aweme.mix.service.IMixDataService;
import com.ss.android.ugc.aweme.mix.service.MixDataService;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class LandscapeMixComponentV2 extends LandscapeBaseComponent {

    /* renamed from: t, reason: collision with root package name */
    public boolean f11294t;

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final void LJLLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LandscapeMixComponentV2";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeMixComponentV2(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    public final void LJZ(final float f, final String str) {
        this.a.feedViewPagerContext().LJIILJJIL(this.a.feedDataContext().getAwemePosition(str));
        this.a.feedPlayerContext().LJJIIJZLJL(str);
        this.a.feedPlayerContext().observerForever(new FeedPlayContextObserver() { // from class: X.0mNv
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str2, IResolution iResolution, int i) {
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
                if (Intrinsics.areEqual(param.getId(), str)) {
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
                if (Intrinsics.areEqual(param.getId(), str)) {
                    this.a.a.feedPlayerContext().LJIIJ().seek(f);
                    IFeedViewHolder currentViewHolder = this.a.getCurrentViewHolder();
                    if (currentViewHolder != null && (contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolder.getDelegateP(ContentConsumptionViewHolderDelegate.class)) != null) {
                        contentConsumptionViewHolderDelegate.hideCover("bg_play");
                    }
                    this.a.a.feedPlayerContext().removeObserverForever(this);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str2) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str2);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str2, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final C09EG LJLJL(C09EG defaultPara, Aweme aweme) {
        boolean z;
        String str;
        long j;
        IDetailMixOperatorService iDetailMixOperatorServiceLIZJ;
        String str2;
        CompilationPageParam compilationPageParam;
        Intrinsics.checkNotNullParameter(defaultPara, "defaultPara");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LongerVideoProxyService.landscapeService().LJIIJ(aweme) && Intrinsics.areEqual(getEventType(), "compilation_play")) {
            z = true;
        } else {
            z = false;
        }
        this.f11294t = z;
        C1688800twJ c1688800twJ = new C1688800twJ(defaultPara);
        c1688800twJ.LIZIZ("from_page", "compilation_play");
        c1688800twJ.LIZIZ("enter_from", "compilation_play_landscape_mode");
        String mixId = aweme.getMixId();
        String str3 = "";
        if (mixId == null) {
            mixId = "";
        }
        c1688800twJ.LIZIZ("mix_id", mixId);
        c1688800twJ.LIZJ("can_scroll", this.f11294t);
        c1688800twJ.LIZ(!this.f11294t ? 1 : 0);
        if (this.f11294t) {
            FeedParam feedParamP = this.a.getFeedParamP();
            MixVideoParam mixParam = null;
            if (!(feedParamP instanceof CompilationPageParam) || (compilationPageParam = (CompilationPageParam) feedParamP) == null || (mixParam = compilationPageParam.getMixParam()) == null || (str = mixParam.feedAid) == null) {
                str = "";
            }
            c1688800twJ.LIZIZ("feed_group_id", str);
            if (mixParam != null && (str2 = mixParam.feedAuthorId) != null) {
                str3 = str2;
            }
            c1688800twJ.LIZIZ("feed_author_id", str3);
            List<Aweme> listV3 = this.a.feedDataContext().v3();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listV3) {
                Aweme aweme2 = (Aweme) obj;
                if (Intrinsics.areEqual(aweme2.getMixId(), aweme.getMixId()) && !TextUtils.isEmpty(aweme2.getAid())) {
                    arrayList.add(obj);
                }
            }
            List<? extends Aweme> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Aweme) it.next()).getAid());
            }
            int iIndexOf = arrayList2.indexOf(aweme.getAid());
            if (iIndexOf < 0) {
                mutableList.clear();
                mutableList.add(aweme);
                iIndexOf = 0;
            }
            MixStruct mixInfo = aweme.getMixInfo();
            if (mixInfo == null) {
                return defaultPara;
            }
            IMixDataService iMixDataServiceLIZJ = MixDataService.LIZJ();
            String mixId2 = aweme.getMixId();
            Intrinsics.checkNotNullExpressionValue(mixId2, "getMixId(...)");
            MixStatisStruct mixStatisStruct = mixInfo.statis;
            if (mixStatisStruct != null) {
                j = mixStatisStruct.currentEpisode;
            } else {
                j = 1;
            }
            CompilationFlow compilationFlowLIZIZ = iMixDataServiceLIZJ.LIZIZ(mixId2, mixInfo, j, mutableList, null);
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDetailMixOperatorService.class, false);
            if (serviceFromMap != null) {
                iDetailMixOperatorServiceLIZJ = (IDetailMixOperatorService) serviceFromMap;
            } else {
                iDetailMixOperatorServiceLIZJ = DetailMixOperatorServiceImpl.LIZJ();
            }
            final C554280Lhn c554280LhnLIZIZ = iDetailMixOperatorServiceLIZJ.LIZIZ(compilationFlowLIZIZ);
            Intrinsics.checkNotNull(c554280LhnLIZIZ);
            final String mixId3 = aweme.getMixId();
            Intrinsics.checkNotNullExpressionValue(mixId3, "getMixId(...)");
            ILandscapeDataSource iLandscapeDataSource = new ILandscapeDataSource(c554280LhnLIZIZ, mixId3) { // from class: X.0i2K
                public final InterfaceC1351250l9s LIZ;
                public final String LIZIZ;
                public LandscapeListData LIZJ;
                public LandscapeListData LIZLLL;
                public final C20204813ut LJ;

                @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
                public final Object getKey() {
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
                public final Object loadLatest(Continuation<? super List<? extends QModel>> continuation) {
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
                public final Object loadMore(Continuation<? super List<? extends QModel>> continuation) {
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
                public final Object refresh(Continuation<? super List<? extends QModel>> continuation) {
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
                public final AsyncQListDataSource getAsyncQListDataSource() {
                    return this.LJ;
                }

                @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
                public final LandscapeListData getInputListData() {
                    return this.LIZJ;
                }

                @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
                public final LandscapeListData getOutputListData() {
                    return this.LIZLLL;
                }

                @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
                public final boolean hasMore() {
                    return !this.LIZ.cannotLoadMore();
                }

                @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
                public final boolean hasPre() {
                    return !this.LIZ.cannotLoadLatest();
                }

                @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
                public final void setInputListData(LandscapeListData landscapeListData) {
                    this.LIZJ = landscapeListData;
                }

                @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
                public final void setOutputListData(LandscapeListData landscapeListData) {
                    this.LIZLLL = landscapeListData;
                }

                @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
                public final boolean checkItemValid(Aweme aweme3) {
                    String mixId4;
                    if (aweme3 != null) {
                        mixId4 = aweme3.getMixId();
                    } else {
                        mixId4 = null;
                    }
                    return Intrinsics.areEqual(mixId4, this.LIZIZ);
                }

                {
                    Intrinsics.checkNotNullParameter(c554280LhnLIZIZ, "operator");
                    Intrinsics.checkNotNullParameter(mixId3, "mixId");
                    this.LIZ = c554280LhnLIZIZ;
                    this.LIZIZ = mixId3;
                    this.LJ = new C20204813ut(c554280LhnLIZIZ);
                }
            };
            Intrinsics.checkNotNull(iLandscapeDataSource);
            c1688800twJ.LIZLLL = iLandscapeDataSource;
            return c1688800twJ.LIZLLL(new LandscapeListData(defaultPara.LIZIZ.LIZJ, false, iIndexOf, (List) mutableList, 24));
        }
        return c1688800twJ.LIZLLL(C1688830twM.LIZ(aweme, defaultPara.LIZIZ.LIZJ, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final void LJLL(LandscapeListData listData, Intent intent) {
        int i;
        String mixId;
        String aid;
        Intrinsics.checkNotNullParameter(listData, "listData");
        super.LJLL(listData, intent);
        if (!listData.LIZ.isEmpty() && (i = listData.LIZIZ) >= 0 && i < listData.LIZ.size()) {
            String mixId2 = listData.LIZ.get(0).getMixId();
            String aid2 = null;
            if (mixId2 != null) {
                Aweme currentAweme = getCurrentAweme();
                if (currentAweme != null) {
                    mixId = currentAweme.getMixId();
                } else {
                    mixId = null;
                }
                if (mixId2.equals(mixId)) {
                    ArrayList arrayList = new ArrayList();
                    String aid3 = listData.LIZ.get(listData.LIZIZ).getAid();
                    if (aid3 == null) {
                        aid3 = "";
                    }
                    int size = -1;
                    for (Aweme aweme : listData.LIZ) {
                        if (this.a.feedStoryContext().LIZ(aweme.getAid())) {
                            Aweme awemeLJ = this.a.feedStoryContext().LJ();
                            if (awemeLJ != null) {
                                arrayList.add(awemeLJ);
                            }
                        } else {
                            arrayList.add(aweme);
                        }
                        if (Intrinsics.areEqual(aweme.getAid(), aid3)) {
                            size = arrayList.size() - 1;
                        }
                    }
                    if (!arrayList.isEmpty() && size >= 0) {
                        C20279914Gs.LJII(getContext());
                        if (this.f11294t) {
                            if (arrayList.isEmpty()) {
                                LJZ(0.0f, aid3);
                                return;
                            }
                            List<Aweme> listV3 = this.a.feedDataContext().v3();
                            if (listV3.size() == arrayList.size()) {
                                Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) listV3);
                                if (aweme2 != null) {
                                    aid = aweme2.getAid();
                                } else {
                                    aid = null;
                                }
                                Aweme aweme3 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                                if (aweme3 != null) {
                                    aid2 = aweme3.getAid();
                                }
                                if (Intrinsics.areEqual(aid, aid2)) {
                                    LJZ(0.0f, aid3);
                                    return;
                                }
                            }
                            Fragment fragmentP = this.a.getFragmentP();
                            if (fragmentP instanceof InterfaceC1688750twE) {
                                IBaseListFragmentPanel iBaseListFragmentPanelR2 = ((InterfaceC1688750twE) fragmentP).r2();
                                if (iBaseListFragmentPanelR2 instanceof BaseListFragmentPanel) {
                                    Object viewModel = ((BaseListFragmentPanel) iBaseListFragmentPanelR2).getViewModel();
                                    if (viewModel instanceof AbstractC554310Lhq) {
                                        AbstractC554310Lhq<?> abstractC554310Lhq = (AbstractC554310Lhq) viewModel;
                                        if (listV3.size() == ((ArrayList) abstractC554310Lhq.nl1()).size()) {
                                            if (listV3.size() > arrayList.size()) {
                                                LJZ(0.0f, aid3);
                                                return;
                                            }
                                            if (true ^ listV3.isEmpty()) {
                                                ArrayList arrayList2 = new ArrayList();
                                                int size2 = arrayList.size();
                                                for (int i2 = 0; i2 < size2; i2++) {
                                                    Aweme aweme4 = (Aweme) arrayList.get(i2);
                                                    if (!Intrinsics.areEqual(listV3.get(0), aweme4) && !Intrinsics.areEqual(listV3.get(0).getAid(), aweme4.getAid())) {
                                                        arrayList2.add(aweme4);
                                                    } else {
                                                        if (listV3.size() + i2 < arrayList.size()) {
                                                            BaseDataFlowViewModel.El1(abstractC554310Lhq, new C554400Lhz(listV3.size(), CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList.subList(i2 + listV3.size(), arrayList.size()))));
                                                        }
                                                        BaseDataFlowViewModel.El1(abstractC554310Lhq, new C554400Lhz(0, arrayList2));
                                                        abstractC554310Lhq.tl1();
                                                        LJZI(abstractC554310Lhq, fragmentP, aid3);
                                                        return;
                                                    }
                                                }
                                            }
                                            BaseDataFlowViewModel.El1(abstractC554310Lhq, new C554420Li1(arrayList));
                                            abstractC554310Lhq.tl1();
                                            LJZI(abstractC554310Lhq, fragmentP, aid3);
                                            return;
                                        }
                                        LJZ(0.0f, aid3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void LJZI(AbstractC554310Lhq<?> abstractC554310Lhq, Fragment fragment, final String str) {
        final float currentPosition = (this.a.feedPlayerContext().LJIIJ().getCurrentPosition() * 100.0f) / this.a.feedPlayerContext().LJIIJ().getDuration();
        C979103lS.LIZ(abstractC554310Lhq.ol1(), fragment, new Observer() { // from class: X.03H8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VerticalViewPager verticalViewPagerLJFF = this.a.a.feedViewPagerContext().LJFF();
                if (verticalViewPagerLJFF != null) {
                    final LandscapeMixComponentV2 landscapeMixComponentV2 = this.a;
                    final String str2 = str;
                    final float f = currentPosition;
                    TimonTransmit.android_view_View_post(verticalViewPagerLJFF, new Runnable() { // from class: X.03H9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            landscapeMixComponentV2.LJZ(f, str2);
                        }
                    });
                }
            }
        });
    }
}
