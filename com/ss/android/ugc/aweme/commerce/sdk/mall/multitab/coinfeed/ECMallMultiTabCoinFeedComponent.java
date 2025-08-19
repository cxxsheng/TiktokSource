package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed;

import X.C20199913u6;
import X.C594740NEf;
import X.InterfaceC1659530tB6;
import X.InterfaceC594700NEb;
import X.InterfaceC594710NEc;
import X.InterfaceC594720NEd;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.android.shopping.api.mall.multitab.ability.IMultiTabRefreshAbility;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.ECMallMultiTabCoinFeedComponent;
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
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class ECMallMultiTabCoinFeedComponent extends AbsFeedComponent implements InterfaceC594700NEb {
    public boolean j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9107m;
    public final Set<String> n;
    public boolean o;
    public boolean p;
    public String q;
    public final C20199913u6 r;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ECMallMultiTabCoinFeedComponent";
    }

    @Override // X.InterfaceC594700NEb
    public final boolean PA() {
        return this.f9107m;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onContentPrepared() {
        super.onContentPrepared();
    }

    @Override // X.InterfaceC594700NEb
    public final boolean aD() {
        if (this.k == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC594700NEb
    public final String getPreviousPage() {
        return this.a.getFeedParamP().getPreviousPage();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        this.a.feedPlayerContext().removeObserverForever(this.r);
    }

    public final boolean LJJZ() {
        String aid;
        Set<String> set = this.n;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || (aid = currentAweme.getAid()) == null) {
            aid = "";
        }
        if (!set.contains(aid) && !this.f9107m) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC594700NEb
    public final void FC(String str) {
        if (str != null) {
            this.a.getFeedParamP().setPreviousPage(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EzMallMultiTab.INSTANCE.getClass();
        EzMallMultiTab.LIZ(InterfaceC594700NEb.class, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.13u6] */
    public ECMallMultiTabCoinFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.l = true;
        this.n = new LinkedHashSet();
        this.o = true;
        this.r = new FeedPlayContextObserver() { // from class: X.13u6
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.B0 | FeedPlayContextObserver.G0 | FeedPlayContextObserver.FLAG_Playing | FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.C0;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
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
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, param);
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C0NF6.LIZIZ, "onPlaying");
                this.a.l = true;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C0NF6.LIZIZ, "onResumePlay");
                ECMallMultiTabCoinFeedComponent eCMallMultiTabCoinFeedComponent = this.a;
                eCMallMultiTabCoinFeedComponent.l = true;
                if (eCMallMultiTabCoinFeedComponent.LJJZ()) {
                    EzMallMultiTab.INSTANCE.getClass();
                    InterfaceC594720NEd interfaceC594720NEdLIZJ = EzMallMultiTab.LIZJ();
                    if (interfaceC594720NEdLIZJ != null) {
                        interfaceC594720NEdLIZJ.pd(null, "ecom.marketing.event.scrollStart");
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                if (this.a.LJJZ()) {
                    EzMallMultiTab.INSTANCE.getClass();
                    InterfaceC594720NEd interfaceC594720NEdLIZJ = EzMallMultiTab.LIZJ();
                    if (interfaceC594720NEdLIZJ != null) {
                        interfaceC594720NEdLIZJ.pd(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "play")), "ecom.marketing.event.scrolling");
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, param);
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C0NF6.LIZIZ, "onPausePlay");
                ECMallMultiTabCoinFeedComponent eCMallMultiTabCoinFeedComponent = this.a;
                if (eCMallMultiTabCoinFeedComponent.l) {
                    eCMallMultiTabCoinFeedComponent.l = false;
                    if (eCMallMultiTabCoinFeedComponent.LJJZ()) {
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "pause"));
                        if (!Intrinsics.areEqual(param.getId(), this.a.q)) {
                            mapMutableMapOf.put("pauseType", "slide");
                        }
                        EzMallMultiTab.INSTANCE.getClass();
                        InterfaceC594720NEd interfaceC594720NEdLIZJ = EzMallMultiTab.LIZJ();
                        if (interfaceC594720NEdLIZJ != null) {
                            interfaceC594720NEdLIZJ.pd(mapMutableMapOf, "ecom.marketing.event.scrollStop");
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam param) {
                String aid;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, param);
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C0NF6.LIZIZ, "onPlayCompletedFirst");
                if (this.a.LJJZ()) {
                    EzMallMultiTab.INSTANCE.getClass();
                    InterfaceC594720NEd interfaceC594720NEdLIZJ = EzMallMultiTab.LIZJ();
                    if (interfaceC594720NEdLIZJ != null) {
                        interfaceC594720NEdLIZJ.pd(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "complete")), "ecom.marketing.event.scrollStop");
                    }
                }
                Aweme currentAweme = this.a.getCurrentAweme();
                if (currentAweme != null && (aid = currentAweme.getAid()) != null) {
                    this.a.n.add(aid);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) throws JSONException {
                C594740NEf c594740NEf;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C0NF6.LIZIZ, "onRenderFirstFrame");
                ViewModel viewModel = null;
                if (this.a.LJJZ()) {
                    EzMallMultiTab.INSTANCE.getClass();
                    InterfaceC594720NEd interfaceC594720NEdLIZJ = EzMallMultiTab.LIZJ();
                    if (interfaceC594720NEdLIZJ != null) {
                        interfaceC594720NEdLIZJ.pd(null, "ecom.marketing.event.scrollStart");
                    }
                }
                ECMallMultiTabCoinFeedComponent eCMallMultiTabCoinFeedComponent = this.a;
                if (eCMallMultiTabCoinFeedComponent.o && !eCMallMultiTabCoinFeedComponent.p) {
                    eCMallMultiTabCoinFeedComponent.o = false;
                    EzMallMultiTab.INSTANCE.getClass();
                    InterfaceC594710NEc interfaceC594710NEcLIZLLL = EzMallMultiTab.LIZLLL();
                    if (interfaceC594710NEcLIZLLL != null) {
                        viewModel = interfaceC594710NEcLIZLLL.getViewModel();
                    }
                    if ((viewModel instanceof C594740NEf) && (c594740NEf = (C594740NEf) viewModel) != null) {
                        c594740NEf.e.LIZIZ = System.currentTimeMillis();
                        ECEventService eCEventService = ECEventService.INSTANCE;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("render_start", Long.valueOf(c594740NEf.e.LIZ));
                        jSONObject.putOpt("render_end", Long.valueOf(c594740NEf.e.LIZIZ));
                        jSONObject.putOpt("api_start", Long.valueOf(c594740NEf.e.LIZJ));
                        jSONObject.putOpt("api_end", Long.valueOf(c594740NEf.e.LIZLLL));
                        eCEventService.logV3("mall_coin_feed_first_screen_monitor", jSONObject);
                    }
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
    public final void onRefreshResult(List<? extends Aweme> list) {
        C594740NEf c594740NEf;
        Map<String, Object> map;
        String string;
        IMultiTabRefreshAbility iMultiTabRefreshAbilityLJFF;
        Intrinsics.checkNotNullParameter(list, "list");
        EzMallMultiTab.INSTANCE.getClass();
        InterfaceC594710NEc interfaceC594710NEcLIZLLL = EzMallMultiTab.LIZLLL();
        ViewModel viewModel = null;
        if (interfaceC594710NEcLIZLLL != null) {
            viewModel = interfaceC594710NEcLIZLLL.getViewModel();
        }
        if ((viewModel instanceof C594740NEf) && (c594740NEf = (C594740NEf) viewModel) != null && (map = c594740NEf.a) != null && (string = FormatExtensionKtKt.getString(map, "tab_id")) != null && (iMultiTabRefreshAbilityLJFF = EzMallMultiTab.LJFF()) != null) {
            iMultiTabRefreshAbilityLJFF.onFinishRefresh(string);
        }
    }

    @Override // X.InterfaceC594700NEb
    public final void cq(List<String> sceneIDList) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(sceneIDList, "sceneIDList");
        FeedParam feedParamP = this.a.getFeedParamP();
        try {
            jSONObject = new JSONObject(feedParamP.getTracker());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.mul.coi9.ecm48", "uecsceid", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("ecom_scene_id");
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() > 0) {
            for (Object obj : StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) {
                if (!((ArrayList) sceneIDList).contains(obj)) {
                    arrayList.add(obj);
                }
            }
        }
        arrayList.addAll(sceneIDList);
        jSONObject.put("ecom_scene_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        feedParamP.setTracker(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        String aid;
        boolean z;
        String aid2;
        C594740NEf c594740NEf;
        Map<String, Object> map;
        String string;
        super.onPageSelected(i);
        this.k = i;
        Aweme item = this.a.feedDataContext().getItem(i);
        ViewModel viewModel = null;
        if (item != null) {
            aid = item.getAid();
        } else {
            aid = null;
        }
        this.q = aid;
        EzMallMultiTab.INSTANCE.getClass();
        InterfaceC594720NEd interfaceC594720NEdLIZJ = EzMallMultiTab.LIZJ();
        if (interfaceC594720NEdLIZJ != null) {
            interfaceC594720NEdLIZJ.pd(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "scroll")), "ecom.marketing.event.scrolling");
        }
        Aweme item2 = this.a.feedDataContext().getItem(i);
        if (item2 != null && item2.isLive()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i == 0) {
                this.p = true;
            }
            this.f9107m = true;
            InterfaceC594720NEd interfaceC594720NEdLIZJ2 = EzMallMultiTab.LIZJ();
            if (interfaceC594720NEdLIZJ2 != null) {
                interfaceC594720NEdLIZJ2.pd(null, "ecom.marketing.event.scrollStart");
            }
        } else {
            Set<String> set = this.n;
            Aweme item3 = this.a.feedDataContext().getItem(i);
            if (item3 == null || (aid2 = item3.getAid()) == null) {
                aid2 = "";
            }
            if (set.contains(aid2)) {
                InterfaceC594720NEd interfaceC594720NEdLIZJ3 = EzMallMultiTab.LIZJ();
                if (interfaceC594720NEdLIZJ3 != null) {
                    interfaceC594720NEdLIZJ3.pd(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "complete")), "ecom.marketing.event.scrollStop");
                }
            } else {
                InterfaceC594720NEd interfaceC594720NEdLIZJ4 = EzMallMultiTab.LIZJ();
                if (interfaceC594720NEdLIZJ4 != null) {
                    interfaceC594720NEdLIZJ4.pd(null, "ecom.marketing.event.scrollStart");
                }
            }
            this.f9107m = false;
        }
        InterfaceC594710NEc interfaceC594710NEcLIZLLL = EzMallMultiTab.LIZLLL();
        if (interfaceC594710NEcLIZLLL != null) {
            viewModel = interfaceC594710NEcLIZLLL.getViewModel();
        }
        if ((viewModel instanceof C594740NEf) && (c594740NEf = (C594740NEf) viewModel) != null && (map = c594740NEf.a) != null && (string = FormatExtensionKtKt.getString(map, "tab_id")) != null) {
            if (i == 0) {
                IMultiTabRefreshAbility iMultiTabRefreshAbilityLJFF = EzMallMultiTab.LJFF();
                if (iMultiTabRefreshAbilityLJFF != null) {
                    iMultiTabRefreshAbilityLJFF.setRefreshEnable(string, true);
                }
                this.j = false;
                return;
            }
            if (this.j) {
                return;
            }
            IMultiTabRefreshAbility iMultiTabRefreshAbilityLJFF2 = EzMallMultiTab.LJFF();
            if (iMultiTabRefreshAbilityLJFF2 != null) {
                iMultiTabRefreshAbilityLJFF2.setRefreshEnable(string, false);
            }
            this.j = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        this.a.feedPlayerContext().observerForever(this.r);
    }
}
