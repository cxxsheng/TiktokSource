package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component;

import X.C094F;
import X.C09EG;
import X.C1229170hyy;
import X.C1229180hyz;
import X.C1319020kJt;
import X.C1328480kZ9;
import X.C1328490kZA;
import X.C13QB;
import X.C1656390t62;
import X.C1670630tT0;
import X.C1679780thl;
import X.C1691440u0Z;
import X.C1693090u3E;
import X.C1694470u5S;
import X.C1694610u5g;
import X.C1695730u7U;
import X.C1697090u9g;
import X.C16EO;
import X.C1972707hK;
import X.C2051407u1;
import X.C21629419e5;
import X.C2264931DeC;
import X.C23646098f;
import X.C540901wy;
import X.C840690Wrg;
import X.InterfaceC1659530tB6;
import X.InterfaceC1685090tqK;
import X.InterfaceC2386109Gm;
import X.InterfaceC860503Hs;
import X.InterfaceC861103Hy;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.continueplay.RevisitSceneStrategy;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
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
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeManager;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationExp;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.ui.seekbar.PlayerControllerVideoStatusEvent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.longervideo.LandscapeClickPaymentReturnFeedData;
import com.ss.android.ugc.aweme.longervideo.LandscapeNavigator;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import com.ss.android.ugc.aweme.longvideoplus.settings.LongVideoRelateFixSetting;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.DaspSignal;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS168S0110000_33;
import kotlin.jvm.internal.ALambdaS609S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public abstract class LandscapeBaseComponent extends IExtendBusinessFeedComponent<InterfaceC2386109Gm, InterfaceC860503Hs> {

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9959m;
    public boolean n;
    public boolean o;
    public final ICastService p;
    public final C094F q;
    public final C1319020kJt r;
    public final List<String> s;

    public C09EG LJLJL(C09EG defaultPara, Aweme aweme) {
        Intrinsics.checkNotNullParameter(defaultPara, "defaultPara");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return defaultPara;
    }

    public boolean LJLLI() {
        return false;
    }

    public void LJLLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent
    public final Class<InterfaceC2386109Gm> LJL() {
        return InterfaceC2386109Gm.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent
    public final Class<InterfaceC860503Hs> LJLIL() {
        return InterfaceC860503Hs.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent
    public final InterfaceC861103Hy LJJZ() {
        return new InterfaceC2386109Gm() { // from class: X.0tpy
            @Override // X.InterfaceC2386109Gm
            public final void LLLFFI(final Aweme aweme, final String enterType, final Bundle createLandscapeParams, final Map clickLandscapeMobParam, Function0 onExitLandScape) {
                IFeedPlayerView feedPlayerView;
                BaseFeedPlayerView baseFeedPlayerView;
                VideoSurfaceHolder videoSurfaceHolderLJ;
                Intrinsics.checkNotNullParameter(enterType, "enterType");
                Intrinsics.checkNotNullParameter(createLandscapeParams, "createLandscapeParams");
                Intrinsics.checkNotNullParameter(clickLandscapeMobParam, "clickLandscapeMobParam");
                Intrinsics.checkNotNullParameter(onExitLandScape, "onExitLandScape");
                final LandscapeBaseComponent landscapeBaseComponent = this.a;
                final String eventType = landscapeBaseComponent.getEventType();
                LandscapeNavigator landscapeNavigator = new LandscapeNavigator(landscapeBaseComponent.LJJLIIJ(), eventType);
                final boolean z = true;
                landscapeNavigator.LIZLLL = new Function2<C09EG, Aweme, C09EG>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent$gotoLandscapePageInnerV2$navigator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ C09EG invoke(C09EG c09eg, Aweme aweme2) {
                        C09EG landscapeParams = c09eg;
                        Aweme aweme3 = aweme2;
                        Intrinsics.checkNotNullParameter(landscapeParams, "landscapeParams");
                        Intrinsics.checkNotNullParameter(aweme3, "aweme");
                        LandscapeBaseComponent landscapeBaseComponent2 = landscapeBaseComponent;
                        String str = enterType;
                        boolean z2 = z;
                        Bundle bundle = createLandscapeParams;
                        landscapeBaseComponent2.getClass();
                        landscapeParams.LJII.putInt("landscape_follow_from", BaseListFragmentPanel.getFollowFrom(aweme3, landscapeBaseComponent2.a.getFeedParamP(), landscapeBaseComponent2.LJJLIIJ()));
                        landscapeParams.LJII.putInt("landscape_follow_from_previous_page", BaseListFragmentPanel.getFollowFromPre(aweme3, landscapeBaseComponent2.a.getFeedParamP(), landscapeBaseComponent2.LJJLIIJ()));
                        landscapeParams.LJII.putString("landscape_enter_type", str);
                        landscapeParams.LJII.putBoolean("landscape_direct_clean_mode", z2);
                        if (aweme3.isSeriesAweme()) {
                            landscapeParams.LJII.putString("playlet_schema_transfer_params", landscapeBaseComponent2.a.getFeedParamP().getPlayletSchemaTransferParams());
                            landscapeParams.LJII.putString("playlet_schema_biz_param", landscapeBaseComponent2.a.getFeedParamP().getPlayletSchemaBizParam());
                        }
                        landscapeParams.LJII.putAll(bundle);
                        if (landscapeBaseComponent2.s.contains(landscapeBaseComponent2.getEventType())) {
                            landscapeParams.LJII.putString("from_group_id", aweme3.getAid());
                        }
                        landscapeBaseComponent2.o = false;
                        C1670630tT0.LIZ.getClass();
                        boolean zBooleanValue = true;
                        C1670630tT0.LIZIZ++;
                        Boolean bool = (Boolean) landscapeBaseComponent2.a.feedPlayerContext().LJIIJ().LLIIJLIL().execCommand(C13QB.e);
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        }
                        landscapeBaseComponent2.n = zBooleanValue;
                        return landscapeBaseComponent2.LJLJL(landscapeParams, aweme3);
                    }
                };
                landscapeNavigator.LJ = new ALambdaS609S0200000_33(onExitLandScape, (Function0<Unit>) landscapeBaseComponent, (LandscapeBaseComponent) 4);
                landscapeNavigator.LJFF = new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent$gotoLandscapePageInnerV2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        Map<String, String> mapLJII;
                        EventMapBuilder builder = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        Map<String, String> map = clickLandscapeMobParam;
                        if (map != null) {
                            for (Map.Entry<String, String> entry : map.entrySet()) {
                                builder.appendParam(entry.getKey(), entry.getValue());
                            }
                        }
                        Aweme aweme2 = aweme;
                        if (aweme2 != null && C1697090u9g.LJIIJJI(aweme2) && (mapLJII = C1697090u9g.LJII(eventType, "click_landscape", null, aweme, null, Boolean.FALSE)) != null) {
                            builder.appendParam(mapLJII);
                        }
                        return Unit.INSTANCE;
                    }
                };
                boolean zLJIJI = landscapeBaseComponent.a.feedPlayerContext().LJIJI(aweme);
                IFeedViewHolder currentViewHolderP = landscapeBaseComponent.a.getCurrentViewHolderP();
                View viewLJIJJLI = null;
                if (currentViewHolderP != null) {
                    feedPlayerView = currentViewHolderP.getFeedPlayerView();
                } else {
                    feedPlayerView = null;
                }
                if ((feedPlayerView instanceof BaseFeedPlayerView) && (baseFeedPlayerView = (BaseFeedPlayerView) feedPlayerView) != null && (videoSurfaceHolderLJ = baseFeedPlayerView.LJ()) != null) {
                    viewLJIJJLI = videoSurfaceHolderLJ.LJIJJLI();
                }
                LandscapeNavigator.LIZIZ(landscapeNavigator, aweme, zLJIJI, viewLJIJJLI, enterType, false, 16);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onDestroyView() {
        super.onDestroyView();
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null) {
            C1328480kZ9.LIZ(fragmentP).LIZLLL(C1328490kZA.class, this.r);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent, X.InterfaceC2238708j8
    public /* bridge */ /* synthetic */ void onInternalEvent(Object obj) {
        onInternalEvent((C21629419e5) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0kJt] */
    public LandscapeBaseComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.f9959m = LazyKt__LazyJVMKt.lazy((LandscapeBaseComponent$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LandscapeBaseComponent$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.n = true;
        ICastService.Companion companion = ICastService.LIZ;
        this.p = companion.getInstance();
        this.q = companion.getInstance().getViewModel();
        this.r = new C1328490kZA() { // from class: X.0kJt
            @Override // X.C1328490kZA
            public final HashMap LJJJJL(Aweme aweme, String key, String str) {
                HashMap mapHashMapOf;
                Intrinsics.checkNotNullParameter(key, "key");
                C1670630tT0.LIZ.getClass();
                if (C1670630tT0.LIZJ(aweme)) {
                    mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("fullscreen_enter_cnt", Integer.valueOf(C1670630tT0.LIZIZ)), TuplesKt.to("fullscreen_exit_cnt", Integer.valueOf(C1670630tT0.LIZJ)));
                } else {
                    mapHashMapOf = null;
                }
                C1670630tT0.LIZIZ = 0;
                C1670630tT0.LIZJ = 0;
                return mapHashMapOf;
            }
        };
        this.s = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_follow", "homepage_fresh", "homepage_familiar"});
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent
    public void onInternalEvent(C21629419e5 c21629419e5) {
        Integer numValueOf;
        String aid;
        IFeedPlayerView feedPlayerView;
        BaseFeedPlayerView baseFeedPlayerView;
        VideoSurfaceHolder videoSurfaceHolderLJ;
        C094F c094f;
        C2264931DeC c2264931DeCLJIJ;
        super.onInternalEvent(c21629419e5);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInternalEvent (");
        View viewLJIJJLI = null;
        if (c21629419e5 != null) {
            numValueOf = Integer.valueOf(c21629419e5.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(')');
        LJLLLL(StringBuilderCache.release(sb));
        final boolean z = false;
        if (c21629419e5 != null && c21629419e5.LIZ == 1004) {
            final Aweme currentAweme = getCurrentAweme();
            final String eventType = getEventType();
            final String str = c21629419e5.LJIIL;
            Intrinsics.checkNotNullExpressionValue(str, "getEnterMethod(...)");
            LandscapeNavigator landscapeNavigator = new LandscapeNavigator(LJJLIIJ(), eventType);
            landscapeNavigator.LIZLLL = new Function2<C09EG, Aweme, C09EG>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent$gotoLandscapePageInner$navigator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ C09EG invoke(C09EG c09eg, Aweme aweme) {
                    C09EG landscapeParams = c09eg;
                    Aweme aweme2 = aweme;
                    Intrinsics.checkNotNullParameter(landscapeParams, "landscapeParams");
                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                    LandscapeBaseComponent landscapeBaseComponent = this.this$0;
                    String str2 = str;
                    boolean z2 = z;
                    landscapeBaseComponent.getClass();
                    landscapeParams.LJII.putInt("landscape_follow_from", BaseListFragmentPanel.getFollowFrom(aweme2, landscapeBaseComponent.a.getFeedParamP(), landscapeBaseComponent.LJJLIIJ()));
                    landscapeParams.LJII.putInt("landscape_follow_from_previous_page", BaseListFragmentPanel.getFollowFromPre(aweme2, landscapeBaseComponent.a.getFeedParamP(), landscapeBaseComponent.LJJLIIJ()));
                    landscapeParams.LJII.putString("landscape_enter_type", str2);
                    landscapeParams.LJII.putBoolean("landscape_direct_clean_mode", z2);
                    landscapeParams.LJII.putBoolean("is_from_pinchview", z2);
                    boolean zBooleanValue = true;
                    landscapeParams.LJII.putBoolean("is_from_lvp_feed", true);
                    landscapeParams.LJII.putString("long_video_plus_share_key", String.valueOf(landscapeBaseComponent.LJJLIIJ().hashCode()));
                    if (aweme2.isSeriesAweme()) {
                        landscapeParams.LJII.putString("playlet_schema_transfer_params", landscapeBaseComponent.a.getFeedParamP().getPlayletSchemaTransferParams());
                        landscapeParams.LJII.putString("playlet_schema_biz_param", landscapeBaseComponent.a.getFeedParamP().getPlayletSchemaBizParam());
                    }
                    if (landscapeBaseComponent.s.contains(landscapeBaseComponent.getEventType())) {
                        landscapeParams.LJII.putString("from_group_id", aweme2.getAid());
                    }
                    C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
                    landscapeParams.LJII.putString("url_query", c1694610u5g.LJIIIIZZ(landscapeBaseComponent.a.getFeedParamP(), c1694610u5g.LJIILLIIL(aweme2)));
                    landscapeBaseComponent.o = false;
                    C1670630tT0.LIZ.getClass();
                    C1670630tT0.LIZIZ++;
                    Boolean bool = (Boolean) landscapeBaseComponent.a.feedPlayerContext().LJIIJ().LLIIJLIL().execCommand(C13QB.e);
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                    landscapeBaseComponent.n = zBooleanValue;
                    return landscapeBaseComponent.LJLJL(landscapeParams, aweme2);
                }
            };
            landscapeNavigator.LJ = new ALambdaS168S0110000_33(this, false, 4);
            landscapeNavigator.LJFF = new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent$gotoLandscapePageInner$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    Map<String, String> mapLJII;
                    EventMapBuilder builder = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    if (z) {
                        builder.appendParam("is_show_in_pinchview", 1);
                    }
                    if (FeedVideoPlayerCtrlModeManager.LIZLLL(this.a)) {
                        builder.appendParam("is_pause_mode", ProfileManager.VERSION);
                    }
                    Aweme aweme = currentAweme;
                    if (aweme != null && C1697090u9g.LJIIJJI(aweme) && (mapLJII = C1697090u9g.LJII(eventType, "click_landscape", null, currentAweme, null, Boolean.FALSE)) != null) {
                        builder.appendParam(mapLJII);
                    }
                    return Unit.INSTANCE;
                }
            };
            ICastService iCastService = this.p;
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            if (iCastService.LJIIL(aid) && (c094f = this.q) != null && (c2264931DeCLJIJ = c094f.LJIJ()) != null) {
                c2264931DeCLJIJ.setValue(Boolean.TRUE);
            }
            boolean zLJIJI = this.a.feedPlayerContext().LJIJI(currentAweme);
            IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
            if (currentViewHolderP != null) {
                feedPlayerView = currentViewHolderP.getFeedPlayerView();
            } else {
                feedPlayerView = null;
            }
            if ((feedPlayerView instanceof BaseFeedPlayerView) && (baseFeedPlayerView = (BaseFeedPlayerView) feedPlayerView) != null && (videoSurfaceHolderLJ = baseFeedPlayerView.LJ()) != null) {
                viewLJIJJLI = videoSurfaceHolderLJ.LJIJJLI();
            }
            LandscapeNavigator.LIZIZ(landscapeNavigator, currentAweme, zLJIJI, viewLJIJJLI, str, false, 16);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onViewCreated(View view, Bundle bundle) {
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null) {
            C1328480kZ9.LIZ(fragmentP).LIZIZ(C1328490kZA.class, this.r);
        }
    }

    public void LJLL(LandscapeListData listData, Intent intent) {
        Serializable serializableExtra;
        LandscapeClickPaymentReturnFeedData landscapeClickPaymentReturnFeedData;
        FragmentActivity fragmentActivity;
        String aid;
        String longVideoVipSchema;
        Aweme aweme;
        IFeedViewHolder currentViewHolderP;
        String seriesId;
        String aid2;
        long seriesCurrentEpisode;
        String seriesId2;
        String aid3;
        String seriesVipCardSchema;
        Aweme aweme2;
        IFeedViewHolder currentViewHolderP2;
        IPaymentService iPaymentServiceLJIILJJIL;
        String aid4;
        IPaymentService iPaymentServiceLJIILJJIL2;
        String aid5;
        String paymentSchema;
        String str;
        String strLJIIIIZZ;
        Long lValueOf;
        Long lValueOf2;
        String string;
        String seriesId3;
        Aweme aweme3;
        IFeedViewHolder currentViewHolderP3;
        PreviewConfig previewConfigLIZIZ;
        PreviewConfig previewConfigLIZIZ2;
        final String aid6;
        QArchLiveData<String> qArchLiveData;
        FeedItemFragmentVM feedVM;
        MutableLiveData<String> mutableLiveData;
        FragmentActivity activity;
        Resources resources;
        DisplayMetrics displayMetrics;
        Configuration configuration;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(listData, "listData");
        Activity activityP = this.a.getActivityP();
        String eventType = this.a.getFeedParamP().getEventType();
        String previousPage = this.a.getFeedParamP().getPreviousPage();
        if (!PadCommonServiceImpl.LIZJ().isPad() && activityP != null && (resources = activityP.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null && (configuration = resources.getConfiguration()) != null) {
            int i3 = configuration.orientation;
            if (i3 == 1) {
                int i4 = displayMetrics.heightPixels;
                int i5 = displayMetrics.widthPixels;
                if (i4 < i5) {
                    C540901wy.LIZ(i4, i5, "vertical", eventType, previousPage);
                }
            } else if (i3 == 2 && (i = displayMetrics.widthPixels) < (i2 = displayMetrics.heightPixels)) {
                C540901wy.LIZ(i2, i, "landscape", eventType, previousPage);
            }
        }
        this.a.feedPlayerContext().observerForever(new FeedPlayContextObserver() { // from class: X.0twS
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i6) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str2, IResolution iResolution, int i6) {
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
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                int[] iArrLJIIL = ((C1312000k8Z) this.a.a.feedPlayerContext().LJIIJJI().getLegacy()).LIZ.mPlayer.LJIIL();
                if (iArrLJIIL != null && iArrLJIIL.length == 2) {
                    C138O.LJFF(new DaspSignal("surface_width", iArrLJIIL[0]), new DaspSignal("surface_height", iArrLJIIL[1]));
                }
                this.a.a.feedPlayerContext().removeObserverForever(this);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                int[] iArrLJIIL = ((C1312000k8Z) this.a.a.feedPlayerContext().LJIIJJI().getLegacy()).LIZ.mPlayer.LJIIL();
                if (iArrLJIIL != null && iArrLJIIL.length == 2) {
                    C138O.LJFF(new DaspSignal("surface_width", iArrLJIIL[0]), new DaspSignal("surface_height", iArrLJIIL[1]));
                }
                this.a.a.feedPlayerContext().removeObserverForever(this);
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
        if (intent != null) {
            Boolean boolValueOf = Boolean.valueOf(intent.getBooleanExtra("landscape_exit_sync_pause", true));
            if (boolValueOf.booleanValue() && listData.LIZJ) {
                boolValueOf.booleanValue();
                Aweme awemeLIZ = listData.LIZ();
                if (awemeLIZ != null && (aid6 = awemeLIZ.getAid()) != null) {
                    Fragment fragmentP = this.a.getFragmentP();
                    if (fragmentP != null && (activity = fragmentP.getActivity()) != null) {
                        ((C1679780thl) ViewModelProviders.of(activity).get(C1679780thl.class)).l.setValue(Float.valueOf(this.a.feedPlayerContext().LJFF() / this.a.feedPlayerContext().LJIIIIZZ()));
                    }
                    IFeedViewHolder currentViewHolderP4 = this.a.getCurrentViewHolderP();
                    if (currentViewHolderP4 != null && (feedVM = currentViewHolderP4.getFeedVM()) != null && (mutableLiveData = feedVM.q6) != null) {
                        mutableLiveData.setValue(aid6);
                    }
                    this.a.feedPlayerContext().observerForever(new FeedPlayContextObserver() { // from class: X.0mNo
                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i6) {
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void onVideoBitrateChanged(String str2, IResolution iResolution, int i6) {
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                        public final long getFeedPlayerContextFlags() {
                            return FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.FLAG_PausePlay;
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
                        public final void LI(FeedPausePlayParam param) {
                            FeedItemFragmentVM feedVM2;
                            MutableLiveData<String> mutableLiveData2;
                            Intrinsics.checkNotNullParameter(param, "param");
                            FeedPlayContextObserver.DefaultImpls.onPausePlay(this, param);
                            if (!this.a.o) {
                                return;
                            }
                            if (Intrinsics.areEqual(param.getId(), aid6)) {
                                LandscapeBaseComponent landscapeBaseComponent = this.a;
                                landscapeBaseComponent.o = false;
                                Handler handler = (Handler) landscapeBaseComponent.f9959m.getValue();
                                final LandscapeBaseComponent landscapeBaseComponent2 = this.a;
                                handler.postDelayed(new Runnable() { // from class: X.0mNp
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        landscapeBaseComponent2.a.feedPlayerContext().LJ().LIZJ();
                                    }
                                }, C415410GAm.LIZLLL);
                                Aweme currentAweme = this.a.getCurrentAweme();
                                String eventType2 = this.a.getEventType();
                                this.a.a.getPageTypeP();
                                Boolean bool = Boolean.TRUE;
                                EventBusWrapper.post(new PlayerControllerVideoStatusEvent(currentAweme, eventType2, 1, null, bool, bool));
                            }
                            this.a.a.feedPlayerContext().removeObserverForever(this);
                            IFeedViewHolder currentViewHolderP5 = this.a.a.getCurrentViewHolderP();
                            if (currentViewHolderP5 != null && (feedVM2 = currentViewHolderP5.getFeedVM()) != null && (mutableLiveData2 = feedVM2.q6) != null) {
                                mutableLiveData2.setValue(null);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void Na(FeedResumePlayParam param) {
                            FeedItemFragmentVM feedVM2;
                            MutableLiveData<String> mutableLiveData2;
                            Intrinsics.checkNotNullParameter(param, "param");
                            FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                            if (Intrinsics.areEqual(param.getId(), aid6)) {
                                this.a.a.feedPlayerContext().LJ().hidePlayIcon();
                                LandscapeBaseComponent landscapeBaseComponent = this.a;
                                landscapeBaseComponent.o = true;
                                landscapeBaseComponent.a.feedPlayerContext().LJJIJIL(this.a.getCurrentAweme(), false);
                                return;
                            }
                            this.a.a.feedPlayerContext().removeObserverForever(this);
                            IFeedViewHolder currentViewHolderP5 = this.a.a.getCurrentViewHolderP();
                            if (currentViewHolderP5 == null || (feedVM2 = currentViewHolderP5.getFeedVM()) == null || (mutableLiveData2 = feedVM2.q6) == null) {
                                return;
                            }
                            mutableLiveData2.setValue(null);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void j9(FeedFirstFrameParam param) {
                            FeedItemFragmentVM feedVM2;
                            MutableLiveData<String> mutableLiveData2;
                            Intrinsics.checkNotNullParameter(param, "param");
                            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                            if (Intrinsics.areEqual(param.getId(), aid6)) {
                                this.a.a.feedPlayerContext().LJ().hidePlayIcon();
                                LandscapeBaseComponent landscapeBaseComponent = this.a;
                                landscapeBaseComponent.o = true;
                                landscapeBaseComponent.a.feedPlayerContext().LJJIJIL(this.a.getCurrentAweme(), false);
                                return;
                            }
                            this.a.a.feedPlayerContext().removeObserverForever(this);
                            IFeedViewHolder currentViewHolderP5 = this.a.a.getCurrentViewHolderP();
                            if (currentViewHolderP5 == null || (feedVM2 = currentViewHolderP5.getFeedVM()) == null || (mutableLiveData2 = feedVM2.q6) == null) {
                                return;
                            }
                            mutableLiveData2.setValue(null);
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
                    C1229180hyz c1229180hyzLIZ = C1229170hyy.LIZ(this.a.getActivityP());
                    if (c1229180hyzLIZ != null && (qArchLiveData = c1229180hyzLIZ.a) != null) {
                        qArchLiveData.setValue(aid6);
                    }
                } else {
                    return;
                }
            }
        }
        C1670630tT0.LIZ.getClass();
        C1670630tT0.LIZJ++;
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("landscape_click_pay_return_feed");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof LandscapeClickPaymentReturnFeedData) {
            landscapeClickPaymentReturnFeedData = (LandscapeClickPaymentReturnFeedData) serializableExtra;
        } else {
            landscapeClickPaymentReturnFeedData = null;
        }
        if (landscapeClickPaymentReturnFeedData != null) {
            if (landscapeClickPaymentReturnFeedData.isLandscapeClickPaymentReturnFeed() && (paymentSchema = landscapeClickPaymentReturnFeedData.getPaymentSchema()) != null) {
                C1694470u5S c1694470u5S = C1694470u5S.LIZIZ;
                FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
                Pair[] pairArr = new Pair[7];
                String landscapeEnterFrom = landscapeClickPaymentReturnFeedData.getLandscapeEnterFrom();
                if (landscapeEnterFrom == null) {
                    landscapeEnterFrom = "";
                }
                pairArr[0] = TuplesKt.to("enter_from", landscapeEnterFrom);
                String landscapePreviousPage = landscapeClickPaymentReturnFeedData.getLandscapePreviousPage();
                if (landscapePreviousPage == null) {
                    landscapePreviousPage = "";
                }
                pairArr[1] = TuplesKt.to("previous_page", landscapePreviousPage);
                String clickEntrance = landscapeClickPaymentReturnFeedData.getClickEntrance();
                if (clickEntrance == null) {
                    clickEntrance = "";
                }
                pairArr[2] = TuplesKt.to("ticket_entrance", clickEntrance);
                String landscapeFromGroupId = landscapeClickPaymentReturnFeedData.getLandscapeFromGroupId();
                if (landscapeFromGroupId == null) {
                    landscapeFromGroupId = "";
                }
                pairArr[3] = TuplesKt.to("from_group_id", landscapeFromGroupId);
                if (landscapeClickPaymentReturnFeedData.isLandscapeClickPaymentReturnFeed()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                pairArr[4] = TuplesKt.to("is_landscape_status", str);
                C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
                Aweme currentAweme = getCurrentAweme();
                if (currentAweme != null) {
                    strLJIIIIZZ = C1695730u7U.LJIIIIZZ(currentAweme);
                } else {
                    strLJIIIIZZ = null;
                }
                Aweme currentAweme2 = getCurrentAweme();
                if (currentAweme2 != null && (previewConfigLIZIZ2 = C1693090u3E.LIZIZ(currentAweme2)) != null) {
                    lValueOf = Long.valueOf(previewConfigLIZIZ2.startTime);
                } else {
                    lValueOf = null;
                }
                Aweme currentAweme3 = getCurrentAweme();
                if (currentAweme3 != null && (previewConfigLIZIZ = C1693090u3E.LIZIZ(currentAweme3)) != null) {
                    lValueOf2 = Long.valueOf(previewConfigLIZIZ.endTime);
                } else {
                    lValueOf2 = null;
                }
                JSONObject jSONObjectLIZJ = c1694610u5g.LIZJ(Boolean.FALSE, null, null, strLJIIIIZZ, "click", lValueOf, lValueOf2, false, null, null);
                C1691440u0Z.LIZIZ(jSONObjectLIZJ, getCurrentAweme());
                pairArr[5] = TuplesKt.to("track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ));
                Integer numIsShowLimitedFreeNotice = landscapeClickPaymentReturnFeedData.isShowLimitedFreeNotice();
                if (numIsShowLimitedFreeNotice == null || (string = numIsShowLimitedFreeNotice.toString()) == null) {
                    string = "";
                }
                pairArr[6] = TuplesKt.to("is_show_limited_free_notice", string);
                HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                mapHashMapOf.putAll(c1694610u5g.LJIJI(this.a.getFeedParamP()));
                FeedParam feedParamP = this.a.getFeedParamP();
                Aweme currentAweme4 = getCurrentAweme();
                if (currentAweme4 != null) {
                    seriesId3 = currentAweme4.getSeriesId();
                } else {
                    seriesId3 = null;
                }
                mapHashMapOf.putAll(c1694610u5g.LJJIFFI(feedParamP, seriesId3));
                mapHashMapOf.putAll(c1694610u5g.LJIJ(this.a.getFeedParamP()));
                c1694610u5g.LJIIZILJ(getCurrentAweme(), mapHashMapOf);
                c1694610u5g.LJIL(getCurrentAweme(), mapHashMapOf);
                mapHashMapOf.putAll(landscapeClickPaymentReturnFeedData.getMobMap());
                Pair[] pairArr2 = new Pair[2];
                String landscapeEnterFrom2 = landscapeClickPaymentReturnFeedData.getLandscapeEnterFrom();
                if (landscapeEnterFrom2 == null) {
                    landscapeEnterFrom2 = "";
                }
                pairArr2[0] = TuplesKt.to("enter_from", landscapeEnterFrom2);
                String logPb = landscapeClickPaymentReturnFeedData.getLogPb();
                if (logPb == null) {
                    logPb = "";
                }
                pairArr2[1] = TuplesKt.to("logid", logPb);
                HashMap<String, String> mapHashMapOf2 = MapsKt__MapsKt.hashMapOf(pairArr2);
                InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
                if (interfaceC1659530tB6 != null && (currentViewHolderP3 = interfaceC1659530tB6.getCurrentViewHolderP()) != null) {
                    aweme3 = currentViewHolderP3.getAweme();
                } else {
                    aweme3 = null;
                }
                c1694470u5S.LIZ(fragmentActivityLJJLIIJ, paymentSchema, mapHashMapOf, mapHashMapOf2, aweme3, null, null);
            }
            if (landscapeClickPaymentReturnFeedData.isLandscapeClickAdsUnlockReturnFeed() && (iPaymentServiceLJIILJJIL2 = PaymentService.LJIILJJIL()) != null) {
                Aweme currentAweme5 = getCurrentAweme();
                if (currentAweme5 != null) {
                    aid5 = currentAweme5.getAid();
                } else {
                    aid5 = null;
                }
                String strValueOf = String.valueOf(aid5);
                String paymentEntranceKey = this.a.getFeedParamP().getPaymentEntranceKey();
                Intrinsics.checkNotNullExpressionValue(paymentEntranceKey, "getPaymentEntranceKey(...)");
                InterfaceC1685090tqK interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL2.LJI(strValueOf, paymentEntranceKey);
                if (interfaceC1685090tqKLJI != null) {
                    interfaceC1685090tqKLJI.LJJIII(MapsKt__MapsKt.toMutableMap(landscapeClickPaymentReturnFeedData.getMobMap()), Boolean.TRUE, false, AFLambdaS391S0000000_33.get$arr$(NitaOptAB.OPEN_ALL));
                }
            }
            if (landscapeClickPaymentReturnFeedData.isLandscapeClickLVideoAdsUnlockReturnFeed() && (iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL()) != null) {
                Aweme currentAweme6 = getCurrentAweme();
                if (currentAweme6 != null) {
                    aid4 = currentAweme6.getAid();
                } else {
                    aid4 = null;
                }
                String strValueOf2 = String.valueOf(aid4);
                String paymentEntranceKey2 = this.a.getFeedParamP().getPaymentEntranceKey();
                Intrinsics.checkNotNullExpressionValue(paymentEntranceKey2, "getPaymentEntranceKey(...)");
                InterfaceC1685090tqK interfaceC1685090tqKLJI2 = iPaymentServiceLJIILJJIL.LJI(strValueOf2, paymentEntranceKey2);
                if (interfaceC1685090tqKLJI2 != null) {
                    interfaceC1685090tqKLJI2.LJJIII(MapsKt__MapsKt.toMutableMap(landscapeClickPaymentReturnFeedData.getMobMap()), Boolean.TRUE, false, AFLambdaS391S0000000_33.get$arr$(128));
                }
            }
            if (landscapeClickPaymentReturnFeedData.isLandscapeClickBuySeriesVipCardReturnFeed() && (seriesVipCardSchema = landscapeClickPaymentReturnFeedData.getSeriesVipCardSchema()) != null) {
                C1694470u5S c1694470u5S2 = C1694470u5S.LIZIZ;
                FragmentActivity fragmentActivityLJJLIIJ2 = LJJLIIJ();
                HashMap<String, String> map = new HashMap<>(landscapeClickPaymentReturnFeedData.getMobMap());
                Pair[] pairArr3 = new Pair[2];
                String str2 = landscapeClickPaymentReturnFeedData.getMobMap().get("enter_from");
                if (str2 == null) {
                    str2 = "";
                }
                pairArr3[0] = TuplesKt.to("enter_from", str2);
                String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(getCurrentAweme()));
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                pairArr3[1] = TuplesKt.to("logid", strLIZIZ);
                HashMap<String, String> mapHashMapOf3 = MapsKt__MapsKt.hashMapOf(pairArr3);
                InterfaceC1659530tB6 interfaceC1659530tB62 = this.a;
                if (interfaceC1659530tB62 != null && (currentViewHolderP2 = interfaceC1659530tB62.getCurrentViewHolderP()) != null) {
                    aweme2 = currentViewHolderP2.getAweme();
                } else {
                    aweme2 = null;
                }
                c1694470u5S2.LIZ(fragmentActivityLJJLIIJ2, seriesVipCardSchema, map, mapHashMapOf3, aweme2, null, null);
            }
            if (landscapeClickPaymentReturnFeedData.isLandscapeClickPlayAheadReturnFeed()) {
                String str3 = landscapeClickPaymentReturnFeedData.getMobMap().get("previous_page");
                if (str3 == null) {
                    str3 = "";
                }
                if (!Intrinsics.areEqual(str3, "playlet")) {
                    PlayletVideoParam playletVideoParam = new PlayletVideoParam();
                    Aweme currentAweme7 = getCurrentAweme();
                    if (currentAweme7 != null) {
                        seriesId = currentAweme7.getSeriesId();
                    } else {
                        seriesId = null;
                    }
                    playletVideoParam.setPlayletId(seriesId);
                    playletVideoParam.setShowDialogPlayletList(false);
                    playletVideoParam.setEnterMethod(UGCMonitor.TYPE_VIDEO);
                    Aweme currentAweme8 = getCurrentAweme();
                    if (currentAweme8 != null) {
                        aid2 = currentAweme8.getAid();
                    } else {
                        aid2 = null;
                    }
                    playletVideoParam.setAid(aid2);
                    playletVideoParam.setPopupSchema(landscapeClickPaymentReturnFeedData.getSeriesPlayAheadTaskSchema());
                    String str4 = landscapeClickPaymentReturnFeedData.getMobMap().get("enter_from");
                    if (str4 == null) {
                        str4 = "";
                    }
                    playletVideoParam.setEventType(str4);
                    Aweme currentAweme9 = getCurrentAweme();
                    long seriesCurrentEpisode2 = 0;
                    if (currentAweme9 != null) {
                        seriesCurrentEpisode = currentAweme9.getSeriesCurrentEpisode();
                    } else {
                        seriesCurrentEpisode = 0;
                    }
                    playletVideoParam.setEnterEpisode(seriesCurrentEpisode);
                    SeriesStructV2 seriesStructV2 = new SeriesStructV2();
                    Aweme currentAweme10 = getCurrentAweme();
                    if (currentAweme10 != null) {
                        seriesId2 = currentAweme10.getSeriesId();
                    } else {
                        seriesId2 = null;
                    }
                    seriesStructV2.seriesId = seriesId2;
                    SeriesStatsStruct seriesStatsStruct = new SeriesStatsStruct();
                    Aweme currentAweme11 = getCurrentAweme();
                    if (currentAweme11 != null) {
                        seriesCurrentEpisode2 = currentAweme11.getSeriesCurrentEpisode();
                    }
                    seriesStatsStruct.currentEpisode = seriesCurrentEpisode2;
                    seriesStructV2.stats = seriesStatsStruct;
                    playletVideoParam.setSeriesInfo(seriesStructV2);
                    IPlayletActivityStartService iPlayletActivityStartServiceActivity = PlayletServiceProvider.INSTANCE.activity();
                    FragmentActivity fragmentActivityLJJLIIJ3 = LJJLIIJ();
                    Aweme currentAweme12 = getCurrentAweme();
                    if (currentAweme12 != null) {
                        aid3 = currentAweme12.getAid();
                    } else {
                        aid3 = null;
                    }
                    iPlayletActivityStartServiceActivity.startVideoPlayActivity(fragmentActivityLJJLIIJ3, playletVideoParam, aid3);
                } else {
                    String seriesPlayAheadTaskSchema = landscapeClickPaymentReturnFeedData.getSeriesPlayAheadTaskSchema();
                    if (seriesPlayAheadTaskSchema != null) {
                        C1694470u5S c1694470u5S3 = C1694470u5S.LIZIZ;
                        FragmentActivity fragmentActivityLJJLIIJ4 = LJJLIIJ();
                        HashMap<String, String> map2 = new HashMap<>(landscapeClickPaymentReturnFeedData.getMobMap());
                        Pair[] pairArr4 = new Pair[2];
                        String str5 = landscapeClickPaymentReturnFeedData.getMobMap().get("enter_from");
                        if (str5 == null) {
                            str5 = "";
                        }
                        pairArr4[0] = TuplesKt.to("enter_from", str5);
                        String strLIZIZ2 = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(getCurrentAweme()));
                        if (strLIZIZ2 == null) {
                            strLIZIZ2 = "";
                        }
                        pairArr4[1] = TuplesKt.to("logid", strLIZIZ2);
                        c1694470u5S3.LIZ(fragmentActivityLJJLIIJ4, seriesPlayAheadTaskSchema, map2, MapsKt__MapsKt.hashMapOf(pairArr4), getCurrentAweme(), null, null);
                    }
                }
            }
            if (landscapeClickPaymentReturnFeedData.isLandscapeClickLongVideoVipReturnFeed() && (longVideoVipSchema = landscapeClickPaymentReturnFeedData.getLongVideoVipSchema()) != null) {
                C1694470u5S c1694470u5S4 = C1694470u5S.LIZIZ;
                FragmentActivity fragmentActivityLJJLIIJ5 = LJJLIIJ();
                HashMap<String, String> map3 = new HashMap<>(landscapeClickPaymentReturnFeedData.getMobMap());
                Pair[] pairArr5 = new Pair[2];
                String str6 = landscapeClickPaymentReturnFeedData.getMobMap().get("enter_from");
                if (str6 == null) {
                    str6 = "";
                }
                pairArr5[0] = TuplesKt.to("enter_from", str6);
                String strLIZIZ3 = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(getCurrentAweme()));
                if (strLIZIZ3 == null) {
                    strLIZIZ3 = "";
                }
                pairArr5[1] = TuplesKt.to("logid", strLIZIZ3);
                HashMap<String, String> mapHashMapOf4 = MapsKt__MapsKt.hashMapOf(pairArr5);
                InterfaceC1659530tB6 interfaceC1659530tB63 = this.a;
                if (interfaceC1659530tB63 != null && (currentViewHolderP = interfaceC1659530tB63.getCurrentViewHolderP()) != null) {
                    aweme = currentViewHolderP.getAweme();
                } else {
                    aweme = null;
                }
                c1694470u5S4.LIZ(fragmentActivityLJJLIIJ5, longVideoVipSchema, map3, mapHashMapOf4, aweme, null, null);
            }
        }
        this.a.feedPlayerContext().LJIIJ().LLIIJLIL().setLoop(this.n);
        Activity activityP2 = this.a.getActivityP();
        if ((activityP2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP2) != null) {
            NextLiveData<Triple<String, String, Float>> nextLiveData = ((C1656390t62) ViewModelProviders.of(fragmentActivity).get(C1656390t62.class)).a;
            Aweme currentAweme13 = getCurrentAweme();
            if (currentAweme13 != null) {
                aid = currentAweme13.getAid();
            } else {
                aid = null;
            }
            nextLiveData.setValue(new Triple<>(aid, this.a.getFeedParamP().getEventType(), Float.valueOf(this.a.feedPlayerContext().LJII())));
        }
        if (LJLLI()) {
            IFeedDataContext iFeedDataContextFeedDataContext = this.a.feedDataContext();
            List<Aweme> listV3 = iFeedDataContextFeedDataContext.v3();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listV3) {
                if (StringExtKt.isNotNullOrEmpty(((Aweme) obj).getAid())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String aid7 = ((Aweme) it.next()).getAid();
                Intrinsics.checkNotNull(aid7);
                arrayList2.add(aid7);
            }
            HashSet hashSet = CollectionsKt___CollectionsKt.toHashSet(arrayList2);
            List<Aweme> list = listData.LJ;
            if (list != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : list) {
                    String aid8 = ((Aweme) obj2).getAid();
                    if (aid8 == null) {
                        aid8 = "";
                    }
                    if (!hashSet.contains(aid8)) {
                        arrayList3.add(obj2);
                    }
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
                int iLJJLIL = LJJLIL();
                Aweme currentAweme14 = getCurrentAweme();
                if (mutableList.isEmpty()) {
                    LJLLJ(iLJJLIL, currentAweme14, listData);
                } else {
                    InsertResult insertResultLJ = iFeedDataContextFeedDataContext.LJ(LJJLIL() + 1, "long_video", mutableList);
                    if ((insertResultLJ != null && insertResultLJ.getStatusCode() == 0) || iFeedDataContextFeedDataContext.LJIIIIZZ(LJJLIL() + 1, "long_video", mutableList)) {
                        LJLLJ(iLJJLIL, currentAweme14, listData);
                    }
                }
            }
        }
        if (SubtitleAndTranslationExp.LIZIZ()) {
            C840690Wrg c840690Wrg = (C840690Wrg) ViewModelProviders.of(LJJLIIJ()).get(C840690Wrg.class);
            boolean zLIZ = C23646098f.LIZ();
            if (!Intrinsics.areEqual(c840690Wrg.a.getValue(), Boolean.valueOf(zLIZ))) {
                c840690Wrg.a.setValue(Boolean.valueOf(zLIZ));
            }
        }
    }

    public final void LJLLJ(int i, Aweme aweme, LandscapeListData landscapeListData) {
        String eventType;
        Aweme awemeLIZ = landscapeListData.LIZ();
        if (awemeLIZ != null && awemeLIZ.isCopyRightLongVideo()) {
            RevisitSceneStrategy revisitSceneStrategy = RevisitSceneStrategy.LIZ;
            FeedParam paramP = this.a.getParamP();
            String eventType2 = null;
            if (paramP != null) {
                eventType = paramP.getEventType();
            } else {
                eventType = null;
            }
            if (Intrinsics.areEqual(eventType, "personal_homepage")) {
                FeedParam paramP2 = this.a.getParamP();
                if (paramP2 != null) {
                    eventType2 = paramP2.getTabName();
                }
            } else {
                FeedParam paramP3 = this.a.getParamP();
                if (paramP3 != null) {
                    eventType2 = paramP3.getEventType();
                }
            }
            revisitSceneStrategy.getClass();
            RevisitSceneStrategy.LIZJ(awemeLIZ, eventType2);
            String aid = awemeLIZ.getAid();
            final String str = "";
            if (aid == null) {
                aid = "";
            }
            int awemePosition = this.a.feedDataContext().getAwemePosition(aid);
            if (awemePosition >= 0) {
                final float currentPosition = (this.a.feedPlayerContext().LJIIJ().getCurrentPosition() * 100.0f) / this.a.feedPlayerContext().LJIIJ().getDuration();
                this.a.feedViewPagerContext().LJIILJJIL(awemePosition);
                String aid2 = awemeLIZ.getAid();
                if (aid2 != null) {
                    str = aid2;
                }
                this.a.feedPlayerContext().LJJIIJZLJL(str);
                LJLJJLL(i, awemePosition, aweme, awemeLIZ);
                this.a.feedPlayerContext().observerForever(new FeedPlayContextObserver() { // from class: X.0mNu
                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i2) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onVideoBitrateChanged(String str2, IResolution iResolution, int i2) {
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
                            this.a.a.feedPlayerContext().LJIIJ().seek(currentPosition);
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
        }
    }

    public final void LJLJJLL(int i, int i2, Aweme aweme, Aweme aweme2) {
        String aid;
        C2051407u1 c2051407u1 = LongVideoRelateFixSetting.LIZ;
        if (((C2051407u1) LongVideoRelateFixSetting.LIZIZ.getValue()).LIZ() && i == i2) {
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (!Intrinsics.areEqual(aid, aid2) && aweme2 != null && aweme2.isCopyRightLongVideo()) {
                IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
                if (currentViewHolderP != null) {
                    currentViewHolderP.onViewHolderDataChanged();
                }
                IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
                if (currentViewHolderP2 != null) {
                    currentViewHolderP2.onViewHolderSelected(i2);
                }
            }
        }
    }
}
