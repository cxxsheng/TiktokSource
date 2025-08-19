package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component;

import X.C09EG;
import X.C1688800twJ;
import X.C1688830twM;
import X.C20279914Gs;
import X.InterfaceC1659530tB6;
import X.InterfaceC2382109Ey;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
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
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeFeedPlayModeExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapePlayModeExperiment;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class LandscapeFeedComponent extends LandscapeBaseComponent {

    /* renamed from: t, reason: collision with root package name */
    public ArrayList<Aweme> f9960t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public ILandscapeDataSource y;

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final void LJLLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LandscapeFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.f9960t = new ArrayList<>();
        this.u = -1;
    }

    @Subscribe
    public final void onDeleteAwemeEvent(DeleteAwemeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.isEmpty(event.LIZIZ)) {
            Intrinsics.areEqual(getEventType(), event.LIZIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final C09EG LJLJL(C09EG defaultPara, Aweme aweme) {
        String aid;
        Intrinsics.checkNotNullParameter(defaultPara, "defaultPara");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        boolean zBooleanValue = ((Boolean) LandscapePlayModeExperiment.LIZ.getValue()).booleanValue();
        this.y = LongerVideoProxyService.landscapeService().LIZLLL();
        C1688800twJ c1688800twJ = new C1688800twJ(defaultPara);
        ILandscapeDataSource iLandscapeDataSource = this.y;
        Intrinsics.checkNotNull(iLandscapeDataSource);
        c1688800twJ.LJ(iLandscapeDataSource);
        c1688800twJ.LIZIZ("from_page", getEventType());
        c1688800twJ.LIZIZ("enter_from", "landscape_mode");
        c1688800twJ.LIZJ("can_scroll", zBooleanValue);
        c1688800twJ.LIZ(((Number) LandscapeFeedPlayModeExperiment.LIZ.getValue()).intValue());
        c1688800twJ.LIZJ("landscape_enable_cache", true);
        c1688800twJ.LIZJ("landscape_remove_dislike", true);
        c1688800twJ.LJFF = new InterfaceC2382109Ey() { // from class: X.0twL
            @Override // X.InterfaceC2382109Ey
            public final void onCreate() {
            }

            @Override // X.InterfaceC2382109Ey
            public final void onDestroy() {
            }

            @Override // X.InterfaceC2382109Ey
            public final void onPause() {
            }

            @Override // X.InterfaceC2382109Ey
            public final void onResume() {
            }

            @Override // X.InterfaceC2382109Ey
            public final void onStart() {
            }

            @Override // X.InterfaceC2382109Ey
            public final void onStop() {
            }

            @Override // X.InterfaceC2382109Ey
            public final void LIZ(LandscapeListData landscapeListData, LandscapeListData landscapeListData2) {
                String aid2;
                String aid3 = null;
                QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZ.f9959m.getValue(), null);
                if (landscapeListData == null) {
                    return;
                }
                this.LIZ.getClass();
                if (landscapeListData2 != null && !landscapeListData2.LIZ.isEmpty() && !landscapeListData.LIZ.isEmpty() && landscapeListData2.LIZ.size() == landscapeListData.LIZ.size()) {
                    int size = landscapeListData2.LIZ.size();
                    for (int i = 0; i < size; i++) {
                        if (Intrinsics.areEqual(landscapeListData2.LIZ.get(i).getAid(), landscapeListData.LIZ.get(i).getAid())) {
                        }
                    }
                    System.currentTimeMillis();
                    IFeedDataContext iFeedDataContextFeedDataContext = this.LIZ.a.feedDataContext();
                    Aweme awemeLIZ = landscapeListData.LIZ();
                    if (awemeLIZ != null) {
                        aid3 = awemeLIZ.getAid();
                    }
                    this.LIZ.a.feedViewPagerContext().LJIILJJIL(iFeedDataContextFeedDataContext.getAwemePosition(aid3));
                    Aweme awemeLIZ2 = landscapeListData.LIZ();
                    if (awemeLIZ2 != null && (aid2 = awemeLIZ2.getAid()) != null) {
                        this.LIZ.a.feedPlayerContext().LJJIIJZLJL(aid2);
                        return;
                    }
                    return;
                }
                this.LIZ.x = true;
            }
        };
        int iIndexOf = this.f9960t.indexOf(aweme);
        if (iIndexOf >= 0) {
            return c1688800twJ.LIZLLL(new LandscapeListData(defaultPara.LIZIZ.LIZJ, false, iIndexOf, (List) this.f9960t, 24));
        }
        this.u = LJJLIL();
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && (aid = currentAweme.getAid()) != null && !aid.equals(aweme.getAid())) {
            this.w = true;
        }
        this.v = 0;
        return c1688800twJ.LIZLLL(C1688830twM.LIZ(aweme, defaultPara.LIZIZ.LIZJ, false));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent
    public final void LJLL(LandscapeListData listData, Intent intent) {
        final String aid;
        String aid2;
        Integer numValueOf;
        IFeedViewHolder currentViewHolderP;
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        String aid3;
        Aweme currentAweme;
        Intrinsics.checkNotNullParameter(listData, "listData");
        super.LJLL(listData, intent);
        if (this.x) {
            this.x = false;
            if (!listData.LIZ.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Aweme awemeLIZ = listData.LIZ();
                if (awemeLIZ == null || (aid = awemeLIZ.getAid()) == null) {
                    aid = "";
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
                    if (Intrinsics.areEqual(aweme.getAid(), aid)) {
                        size = arrayList.size() - 1;
                    }
                }
                if (!arrayList.isEmpty() && size >= 0) {
                    if (this.w) {
                        Aweme currentAweme2 = getCurrentAweme();
                        if (currentAweme2 != null && (aid3 = currentAweme2.getAid()) != null && !aid3.equals(((Aweme) arrayList.get(0)).getAid()) && (currentAweme = getCurrentAweme()) != null) {
                            arrayList.add(0, currentAweme);
                        }
                        this.w = false;
                    }
                    try {
                        C20279914Gs.LJII(getContext());
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.con6.lan.com3.lan45", "oexilan2", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i = this.u;
                    int i2 = i + this.v;
                    Aweme currentAweme3 = getCurrentAweme();
                    if (currentAweme3 != null) {
                        aid2 = currentAweme3.getAid();
                    } else {
                        aid2 = null;
                    }
                    Aweme currentAweme4 = getCurrentAweme();
                    int iLJJLIL = LJJLIL();
                    ReplaceResult replaceResultLJIIL = this.a.feedDataContext().LJIIL(i, i2, "landscape", true, arrayList);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("replaceItems result (");
                    if (replaceResultLJIIL != null) {
                        numValueOf = Integer.valueOf(replaceResultLJIIL.LIZ);
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append("), duration = ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    LJLLLL(StringBuilderCache.release(sb));
                    System.currentTimeMillis();
                    if (replaceResultLJIIL != null && replaceResultLJIIL.LIZ == 0) {
                        this.v = arrayList.size() - 1;
                        int awemePosition = this.a.feedDataContext().getAwemePosition(aid);
                        this.a.feedViewPagerContext().LJIILJJIL(awemePosition);
                        this.a.feedPlayerContext().LJJIIJZLJL(aid);
                        LJLJJLL(iLJJLIL, awemePosition, currentAweme4, listData.LIZ());
                        this.a.feedPlayerContext().observerForever(new FeedPlayContextObserver() { // from class: X.0mNt
                            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i3) {
                            }

                            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i3) {
                            }

                            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                            public final long getFeedPlayerContextFlags() {
                                return FeedPlayContextObserver.B0;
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
                            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                            }

                            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                                Intrinsics.checkNotNullParameter(param, "param");
                            }
                        });
                        if ((awemePosition != iLJJLIL || !TextUtils.equals(aid, aid2)) && (currentViewHolderP = this.a.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.d) != null) {
                            qLiveData.setValue(Boolean.TRUE);
                        }
                    }
                    this.f9960t = new ArrayList<>(listData.LIZ);
                }
            }
        }
    }
}
