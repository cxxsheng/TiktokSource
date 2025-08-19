package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall;

import X.AbstractC1321470kNq;
import X.AbstractC21647719h2;
import X.C1026570ciC;
import X.C1026770ciW;
import X.C1026780ciX;
import X.C1067410dm4;
import X.C1399660mPx;
import X.C14EF;
import X.C1655810t56;
import X.C1690660tzJ;
import X.C189800hR;
import X.C190500hY;
import X.C565630M0g;
import X.C852503Eq;
import X.InterfaceC1026760ciV;
import X.InterfaceC1026950cio;
import X.InterfaceC1659530tB6;
import Y.AObjectS162S0100000_24;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.ECCommerceComponent;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.ConvertGrassCenter;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.NoticeFeedAndStoreGrassParams;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.GrassType;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.RecommendFeedCardEventMachine;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.RecommendFeedGrassEventMachine;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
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
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business.BusinessTabLandGuide;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business.BusinessTabLandGuideEventParamsKey;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes18.dex */
public final class ECCommerceComponent extends AbsFeedComponent implements InterfaceC1026760ciV {
    public static final /* synthetic */ int u = 0;
    public final List<InterfaceC1026950cio> j;
    public C1026570ciC k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9064m;
    public final Lazy n;
    public int o;
    public boolean p;
    public final C1399660mPx q;
    public final C1026780ciX r;
    public final AObjectS162S0100000_24 s;

    /* renamed from: t, reason: collision with root package name */
    public final C1026770ciW f9065t;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ECCommerceComponent";
    }

    public final FeedParam LJJZ() {
        return (FeedParam) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
        Aweme aweme = NoticeFeedAndStoreGrassParams.LIZ;
        Aweme currentAweme = getCurrentAweme();
        C1026570ciC c1026570ciC = this.k;
        String eventType = LJJZ().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        NoticeFeedAndStoreGrassParams.LIZIZ(currentAweme, c1026570ciC, eventType);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        String aid;
        FragmentActivity activity;
        C1655810t56 feedFamiliarVM;
        QLiveData<Integer> qLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy, aid: ");
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            ((InterfaceC1026950cio) it.next()).onDestroy();
        }
        this.a.feedPlayerContext().removeObserverForever(this.q);
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null && (feedFamiliarVM = currentViewHolder.getFeedFamiliarVM()) != null && (qLiveData = feedFamiliarVM.z) != null) {
            qLiveData.removeObserver(this.r);
        }
        if (C190500hY.LIZ) {
            C1067410dm4.LIZIZ.LIZLLL(this.f9065t);
        }
        Fragment fragment = getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            AObjectS162S0100000_24 observer = this.s;
            abstractC21647719h2LIZ.getClass();
            Intrinsics.checkNotNullParameter(observer, "observer");
            abstractC21647719h2LIZ.b.removeObserver(observer);
            AbstractC21647719h2 abstractC21647719h2LIZ2 = C565630M0g.LIZ(activity);
            AObjectS162S0100000_24 observer2 = this.s;
            abstractC21647719h2LIZ2.getClass();
            Intrinsics.checkNotNullParameter(observer2, "observer");
            abstractC21647719h2LIZ2.l.removeObserver(observer2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            ((InterfaceC1026950cio) it.next()).LIZLLL(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        C1067410dm4.LIZIZ.LIZLLL(this.f9065t);
        Iterator<InterfaceC1026950cio> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        Aweme aweme = NoticeFeedAndStoreGrassParams.LIZ;
        Aweme currentAweme = getCurrentAweme();
        C1026570ciC c1026570ciC = this.k;
        String eventType = LJJZ().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        NoticeFeedAndStoreGrassParams.LIZIZ(currentAweme, c1026570ciC, eventType);
        C1067410dm4.LIZIZ.LIZJ(this.f9065t);
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            ((InterfaceC1026950cio) it.next()).onResume();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0mPx] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0ciX] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0ciW] */
    public ECCommerceComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new ArrayList();
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(feedContext, 425));
        this.f9064m = LazyKt__LazyJVMKt.lazy((ECCommerceComponent$liveToMallConfig$2) new Function0<C1026570ciC>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.ECCommerceComponent$liveToMallConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C1026570ciC invoke() {
                return C189800hR.LIZ;
            }
        });
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(245));
        this.q = new FeedPlayContextObserver() { // from class: X.0mPx
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.C0 | FeedPlayContextObserver.F0 | FeedPlayContextObserver.FLAG_Playing;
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
            public final void eN(FeedPlayingParam param) {
                Long l;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, param);
                Aweme aweme = NoticeFeedAndStoreGrassParams.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1026620ciH c1026620ciH = NoticeFeedAndStoreGrassParams.LJI;
                if (c1026620ciH != null) {
                    l = c1026620ciH.LJIILJJIL;
                } else {
                    l = null;
                }
                Integer numLJI = ((C1026580ciD) NoticeFeedAndStoreGrassParams.LJIIJ.getValue()).LJI();
                if (l != null && numLJI != null && ((jCurrentTimeMillis - l.longValue()) / 1000) / 60 > numLJI.intValue()) {
                    NoticeFeedAndStoreGrassParams.LJI = null;
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                float fLJFF;
                Music music;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                ECCommerceComponent eCCommerceComponent = this.a;
                int duration = 0;
                if (!C21629519e6.LJJJIL(eCCommerceComponent.getCurrentAweme()) && !C21629519e6.LJJIJ(eCCommerceComponent.getCurrentAweme())) {
                    duration = (int) (param.LIZLLL() / 1000);
                    fLJFF = param.LJFF();
                } else {
                    Aweme currentAweme = this.a.getCurrentAweme();
                    if (currentAweme != null && (music = currentAweme.getMusic()) != null) {
                        duration = music.getDuration();
                    }
                    fLJFF = param.LJFF();
                }
                int i = (int) ((fLJFF / 100) * duration);
                Iterator it = ((ArrayList) this.a.j).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1026950cio) it.next()).LJIIIZ(duration, i);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam param) throws JSONException {
                String authorUid;
                String aid;
                String string;
                String string2;
                AnchorInfo anchorInfo;
                Integer type;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, param);
                ECCommerceComponent eCCommerceComponent = this.a;
                eCCommerceComponent.o++;
                String eventType = eCCommerceComponent.LJJZ().getEventType();
                Aweme currentAweme = this.a.getCurrentAweme();
                String ecomJsonStr = null;
                if (currentAweme != null) {
                    authorUid = currentAweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                Aweme currentAweme2 = this.a.getCurrentAweme();
                if (currentAweme2 != null) {
                    aid = currentAweme2.getAid();
                } else {
                    aid = null;
                }
                String strValueOf = String.valueOf(this.a.o);
                Aweme currentAweme3 = this.a.getCurrentAweme();
                if (currentAweme3 != null) {
                    string = Integer.valueOf(currentAweme3.getAwemeType()).toString();
                } else {
                    string = null;
                }
                Aweme currentAweme4 = this.a.getCurrentAweme();
                if (currentAweme4 != null && (anchorInfo = currentAweme4.getAnchorInfo()) != null && (type = anchorInfo.getType()) != null) {
                    string2 = type.toString();
                } else {
                    string2 = null;
                }
                String strValueOf2 = String.valueOf(CommonAdDataBaseUtils.LJIIIZ(this.a.getCurrentAweme()));
                Aweme currentAweme5 = this.a.getCurrentAweme();
                if (currentAweme5 != null) {
                    ecomJsonStr = currentAweme5.getEcomJsonStr();
                }
                Map<String, String> commerceEventParams = C1027220cjF.LIZIZ().getCommerceEventParams(this.a.getCurrentAweme());
                C1399680mPz c1399680mPz = new C1399680mPz();
                c1399680mPz.LJ = eventType;
                c1399680mPz.LJFF = authorUid;
                c1399680mPz.LJI = aid;
                c1399680mPz.LJII = strValueOf;
                c1399680mPz.LJIIIIZZ = string;
                c1399680mPz.LJIIIZ = string2;
                c1399680mPz.LJIIJ = strValueOf2;
                c1399680mPz.LJIIJJI = ecomJsonStr;
                c1399680mPz.LJIIL = commerceEventParams;
                c1399680mPz.LJI();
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
        this.r = new AbstractC1321470kNq<Integer>() { // from class: X.0ciX
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Integer num) {
                int iIntValue;
                Aweme currentAweme;
                String aid;
                Map<String, C1026630ciI> mapLJI;
                C1026630ciI c1026630ciI;
                Integer numLJFF;
                int iIntValue2 = num.intValue();
                C1026570ciC c1026570ciC = this.a.k;
                if (c1026570ciC != null && (mapLJI = c1026570ciC.LJI()) != null && (c1026630ciI = mapLJI.get(GrassType.IMAGE_PLAY.getGrassName())) != null && (numLJFF = c1026630ciI.LJFF()) != null) {
                    iIntValue = numLJFF.intValue();
                } else {
                    iIntValue = -1;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("currentPageNum -> ");
                sb.append(iIntValue2);
                sb.append(" serverPlayNum -> ");
                sb.append(iIntValue);
                StringBuilderCache.release(sb);
                if (iIntValue != -1 && iIntValue == iIntValue2 + 1 && (currentAweme = this.a.getCurrentAweme()) != null && (aid = currentAweme.getAid()) != null) {
                    this.a.LJIILL(GrassType.IMAGE_PLAY.getGrassName(), aid);
                }
            }
        };
        this.s = new AObjectS162S0100000_24(this, 56);
        this.f9065t = new C14EF() { // from class: X.0ciW
            @Override // X.C14EF
            public final String LIZ() {
                return "homepage_mall";
            }

            @Override // X.C14EF
            public final Map<String, String> LIZJ(String schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                return new LinkedHashMap();
            }

            @Override // X.C14EF
            public final Map<String, String> LIZIZ(String schema) {
                String strLIZJ;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Aweme currentAweme = this.LIZ.getCurrentAweme();
                if (currentAweme != null) {
                    strLIZJ = AwemeRawAdExtensions.LIZJ(currentAweme);
                } else {
                    strLIZJ = "";
                }
                String eventType = this.LIZ.LJJZ().getEventType();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("processButtonLanding: cid=");
                sb.append(strLIZJ);
                sb.append(",enter_from=");
                sb.append(eventType);
                StringBuilderCache.release(sb);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String value = BusinessTabLandGuideEventParamsKey.KEY_CHNID.getValue();
                Intrinsics.checkNotNull(eventType);
                linkedHashMap.put(value, eventType);
                linkedHashMap.put(BusinessTabLandGuideEventParamsKey.KEY_CID.getValue(), strLIZJ);
                linkedHashMap.put(BusinessTabLandGuideEventParamsKey.KEY_MASK_IS_GUIDE_TAB.getValue(), ProfileManager.VERSION);
                return linkedHashMap;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJL(X.C1026620ciH r34) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.ECCommerceComponent.LJL(X.0ciH):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0117 A[EXC_TOP_SPLITTER, PHI: r2
      0x0117: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:42:0x0112, B:40:0x0108] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r8) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.ECCommerceComponent.onPageSelected(int):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            ((InterfaceC1026950cio) it.next()).LIZIZ(list);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            ((InterfaceC1026950cio) it.next()).LJIIJ(list);
        }
    }

    @Override // X.InterfaceC1026760ciV
    public final void LJIILL(String grassName, String aid) {
        String aid2;
        ConvertGrassCenter convertGrassCenter;
        Intrinsics.checkNotNullParameter(grassName, "grassName");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid2 = currentAweme.getAid();
        } else {
            aid2 = null;
        }
        if (Intrinsics.areEqual(aid, aid2) && !RecommendFeedGrassEventMachine.LJI.containsKey(aid) && (convertGrassCenter = (ConvertGrassCenter) this.n.getValue()) != null) {
            convertGrassCenter.LIZJ(this.k, getCurrentAweme(), LJJZ(), new ECCommerceComponent$sendGrassEvent$1(this), grassName, null, -1);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP == null) {
            return;
        }
        RecommendFeedGrassEventMachine.LIZIZ.observe(fragmentP, new C852503Eq(new ALambdaS908S0100000_24(this, 357)));
        RecommendFeedCardEventMachine.LIZ.observe(fragmentP, new C852503Eq(new ALambdaS908S0100000_24(this, 358)));
        this.a.feedPlayerContext().observerForever(this.q);
        FragmentActivity activity = fragmentP.getActivity();
        if (activity != null) {
            AbstractC21647719h2.w.getClass();
            C565630M0g.LIZ(activity).rl1(fragmentP, this.s);
            C565630M0g.LIZ(activity).Al1(fragmentP, this.s);
        }
        if (Intrinsics.areEqual(LJJZ().getEventType(), "homepage_hot")) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.ECCommerceComponent.onViewCreated.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HostSetupWatcher.INSTANCE.registerHostSetupListener(new HostSetupListener() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.ECCommerceComponent.onViewCreated.4.1
                        @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
                        public void onHostSetup(boolean z) {
                            if (z) {
                                BusinessTabLandGuide.LIZIZ().storeInt("cold_start_times", BusinessTabLandGuide.LIZIZ().getInt("cold_start_times", 0) + 1);
                            }
                        }
                    });
                }
            });
        }
    }
}
