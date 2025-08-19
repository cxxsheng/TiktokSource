package kotlin.jvm.internal;

import X.C0Y11;
import X.C0Y3W;
import X.C0Y3X;
import X.C0Y9P;
import X.C0YN2;
import X.C0YOR;
import X.C0YOX;
import X.C0Z19;
import X.C0ZB0;
import X.C1570610qrg;
import X.C21403318ii;
import X.C21403418ij;
import X.C290220BIz;
import X.C861140XjZ;
import X.C864830XpW;
import X.C864840XpX;
import X.C877570YOa;
import X.C879230YUk;
import X.C879300YUr;
import X.C893560Yul;
import X.C893960YvP;
import X.C898700Z7h;
import X.InterfaceC872040Y2t;
import X.InterfaceC872300Y3t;
import X.InterfaceC883870Yf8;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.GlobalContext;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.keysegment.SearchKeySegmentDelegate;
import com.ss.android.ugc.aweme.commercialize.crash.CommercializeCrashDataManagerService;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdEggData;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.search.CommercialFlowFeedDelegateV2;
import com.ss.android.ugc.aweme.commercialize.search.experiment.SearchAdPerfOptimizationAB;
import com.ss.android.ugc.aweme.commercialize.search.util.SearchAdPerfMeasureUtilsKt;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdLynxView;
import com.ss.android.ugc.aweme.commercialize.search.viewmodel.SearchAdEggViewModel;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.SearchDoubleLineTextContainer;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.model.CommonInfo;
import com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.LiveTabMultiColumnAutoPlayModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.MultiColumnModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.VideoTabMultiColumnModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectHelper;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.helper.immersive.delegate.SearchImmersiveDelegate;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.SearchMultiColumnHittingArea;
import com.ss.android.ugc.aweme.search.common.SearchBtmProvider;
import com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.location.SearchLifeLocationRequest;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.contentfilter.ContentFilterResultParam;
import com.ss.android.ugc.aweme.search.music.video.SearchMusicMultiVideoSubHolder;
import com.ss.android.ugc.aweme.search.optimize.preload.PreloadCardConfig;
import com.ss.android.ugc.aweme.search.optimize.preload.SearchPreloadOptimize;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.viewholder.SearchBaseVideoViewHolder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class ALambdaS295S0300000_21 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS295S0300000_21(C893560Yul c893560Yul, SearchImmersiveConfig searchImmersiveConfig, SearchImmersiveDelegate searchImmersiveDelegate, int i) {
        super(0);
        this.$t = i;
        this.l0 = c893560Yul;
        this.l1 = searchImmersiveConfig;
        this.l2 = searchImmersiveDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS295S0300000_21(Fragment fragment, C0Z19 c0z19, InterfaceC883870Yf8 interfaceC883870Yf8, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
        this.l2 = c0z19;
        this.l1 = interfaceC883870Yf8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS295S0300000_21(SearchAdEggData searchAdEggData, SearchAdEggViewModel searchAdEggViewModel, Ref.IntRef intRef, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchAdEggData;
        this.l2 = searchAdEggViewModel;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS295S0300000_21(CommercialFlowFeedDelegateV2 commercialFlowFeedDelegateV2, Aweme aweme, C0YOR c0yor, int i) {
        super(0);
        this.$t = i;
        this.l2 = commercialFlowFeedDelegateV2;
        this.l1 = aweme;
        this.l0 = c0yor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS295S0300000_21(LiveTabMultiColumnAutoPlayModule liveTabMultiColumnAutoPlayModule, RecyclerView recyclerView, a0 a0Var, int i) {
        super(0);
        this.$t = i;
        this.l2 = liveTabMultiColumnAutoPlayModule;
        this.l1 = recyclerView;
        this.l0 = a0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS295S0300000_21(MultiColumnModule multiColumnModule, RecyclerView recyclerView, a0 a0Var, int i) {
        super(0);
        this.$t = i;
        this.l2 = multiColumnModule;
        this.l1 = recyclerView;
        this.l0 = a0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS295S0300000_21(VideoTabMultiColumnModule videoTabMultiColumnModule, RecyclerView recyclerView, a0 a0Var, int i) {
        super(0);
        this.$t = i;
        this.l2 = videoTabMultiColumnModule;
        this.l1 = recyclerView;
        this.l0 = a0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS295S0300000_21(SearchMusicMultiVideoSubHolder searchMusicMultiVideoSubHolder, C0Y11 c0y11, InterfaceC872300Y3t interfaceC872300Y3t, int i) {
        super(0);
        this.$t = i;
        this.l2 = searchMusicMultiVideoSubHolder;
        this.l1 = c0y11;
        this.l0 = interfaceC872300Y3t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS295S0300000_21(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function2<? super List<Word>, ? super SuggestWordResponse, Unit> function2, List<Word> list) {
        super(0);
        this.$t = list;
        this.l1 = booleanRef;
        this.l0 = booleanRef2;
        this.l2 = function2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        ((SearchKeySegmentDelegate) aLambdaS295S0300000_21.l2).LJII((SearchCardParams) aLambdaS295S0300000_21.l0, (Function0) aLambdaS295S0300000_21.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        MultiColumnModule multiColumnModule = (MultiColumnModule) aLambdaS295S0300000_21.l2;
        if (multiColumnModule.o == null) {
            multiColumnModule.o = new SearchMultiColumnHittingArea((RecyclerView) aLambdaS295S0300000_21.l1, (a0) aLambdaS295S0300000_21.l0);
        }
        return ((MultiColumnModule) aLambdaS295S0300000_21.l2).o;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        VideoTabMultiColumnModule videoTabMultiColumnModule = (VideoTabMultiColumnModule) aLambdaS295S0300000_21.l2;
        if (videoTabMultiColumnModule.f == null) {
            videoTabMultiColumnModule.f = new SearchMultiColumnHittingArea((RecyclerView) aLambdaS295S0300000_21.l1, (a0) aLambdaS295S0300000_21.l0);
        }
        return ((VideoTabMultiColumnModule) aLambdaS295S0300000_21.l2).f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        SearchAutoPlayScrollStateObserver searchAutoPlayScrollStateObserverLIZ = C0Y9P.LIZ(new ALambdaS244S0300000_21((InterfaceC872040Y2t) aLambdaS295S0300000_21.l0, (C0Y3X) aLambdaS295S0300000_21.l2, (C0Y3W) aLambdaS295S0300000_21.l1, 17));
        ((C0Y3X) aLambdaS295S0300000_21.l2).d = searchAutoPlayScrollStateObserverLIZ;
        return searchAutoPlayScrollStateObserverLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        return new SearchMultiVideoSubHolder(((SearchMusicMultiVideoSubHolder) aLambdaS295S0300000_21.l2).LJIIZILJ(), ((SearchMusicMultiVideoSubHolder) aLambdaS295S0300000_21.l2).LJIILL(), (C0Y11) aLambdaS295S0300000_21.l1, (InterfaceC872300Y3t) aLambdaS295S0300000_21.l0, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        SearchAutoPlayScrollStateObserver searchAutoPlayScrollStateObserverLIZ = C0Y9P.LIZ(new ALambdaS244S0300000_21((InterfaceC872040Y2t) aLambdaS295S0300000_21.l0, (SearchBaseVideoViewHolder) aLambdaS295S0300000_21.l2, (C0Y3W) aLambdaS295S0300000_21.l1, 20));
        ((SearchBaseVideoViewHolder) aLambdaS295S0300000_21.l2).h = searchAutoPlayScrollStateObserverLIZ;
        return searchAutoPlayScrollStateObserverLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS295S0300000_21.l1;
        if (!booleanRef.element) {
            booleanRef.element = true;
            ((Function2) aLambdaS295S0300000_21.l0).invoke((List) aLambdaS295S0300000_21.l2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        ((SearchKeySegmentDelegate) aLambdaS295S0300000_21.l2).LJII((SearchCardParams) aLambdaS295S0300000_21.l0, (Function0) aLambdaS295S0300000_21.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        LiveTabMultiColumnAutoPlayModule liveTabMultiColumnAutoPlayModule = (LiveTabMultiColumnAutoPlayModule) aLambdaS295S0300000_21.l2;
        if (liveTabMultiColumnAutoPlayModule.f == null) {
            liveTabMultiColumnAutoPlayModule.f = new SearchMultiColumnHittingArea((RecyclerView) aLambdaS295S0300000_21.l1, (a0) aLambdaS295S0300000_21.l0);
        }
        return ((LiveTabMultiColumnAutoPlayModule) aLambdaS295S0300000_21.l2).f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        if (((PreloadCardConfig) ((Pair) aLambdaS295S0300000_21.l0).getFirst()).getOnlyPreloadTemplate() != 1) {
            ((SearchPreloadOptimize) aLambdaS295S0300000_21.l2).LIZLLL((Pair) aLambdaS295S0300000_21.l0, (C898700Z7h) aLambdaS295S0300000_21.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        if (((PreloadCardConfig) ((Pair) aLambdaS295S0300000_21.l0).getFirst()).getOnlyPreloadTemplate() != 1) {
            ((SearchPreloadOptimize) aLambdaS295S0300000_21.l2).LIZLLL((Pair) aLambdaS295S0300000_21.l0, (C898700Z7h) aLambdaS295S0300000_21.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        CommercialFlowFeedDelegateV2 commercialFlowFeedDelegateV2 = (CommercialFlowFeedDelegateV2) aLambdaS295S0300000_21.l2;
        commercialFlowFeedDelegateV2.LJIIJJI = (Aweme) aLambdaS295S0300000_21.l0;
        EventBusWrapper.register(commercialFlowFeedDelegateV2);
        Aweme aweme = ((CommercialFlowFeedDelegateV2) aLambdaS295S0300000_21.l2).LJIIJJI;
        if (aweme != null) {
            C879300YUr.LIZIZ.LJ(aweme);
        }
        ((CommercialFlowFeedDelegateV2) aLambdaS295S0300000_21.l2).LJIILLIIL(new ALambdaS494S0200000_21((View) aLambdaS295S0300000_21.l1, (Aweme) aLambdaS295S0300000_21.l0, 2));
        CommercializeCrashDataManagerService.INSTANCE.onSelected((Aweme) aLambdaS295S0300000_21.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        C893560Yul c893560Yul = (C893560Yul) aLambdaS295S0300000_21.l0;
        DynamicCardData dynamicCardData = new DynamicCardData();
        SearchImmersiveConfig searchImmersiveConfig = (SearchImmersiveConfig) aLambdaS295S0300000_21.l1;
        SearchImmersiveDelegate searchImmersiveDelegate = (SearchImmersiveDelegate) aLambdaS295S0300000_21.l2;
        dynamicCardData.setDynamicPatch(searchImmersiveConfig.getDynamicPatch());
        searchImmersiveDelegate.getClass();
        SearchCardUiInfo searchCardUiInfo = new SearchCardUiInfo();
        searchCardUiInfo.setInBackGround(1);
        searchCardUiInfo.setInFloatingBgColor(1);
        dynamicCardData.setUiInfo(searchCardUiInfo);
        ItemMobParam.LJLIL.getClass();
        c893560Yul.t2(new C893960YvP(dynamicCardData, null, 0 == true ? 1 : 0, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("itemMobParam", new ItemMobParam()), TuplesKt.to("logData", ((SearchImmersiveConfig) aLambdaS295S0300000_21.l1).getLogExtra())), 0 == true ? 1 : 0, 109), 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [X.0ZAy] */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        final Fragment fragment = (Fragment) aLambdaS295S0300000_21.l0;
        final C0Z19 c0z19 = (C0Z19) aLambdaS295S0300000_21.l2;
        final InterfaceC883870Yf8 interfaceC883870Yf8 = (InterfaceC883870Yf8) aLambdaS295S0300000_21.l1;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        final FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            final long intValue = ABManager.getInstance().getIntValue(true, "search_try_to_locate_limit_time", 31744, 1000) * 1;
            if (c0z19 != null) {
                c0z19.showLoading();
            }
            boolean z = SearchLifeLocationRequest.LIZ;
            View view = fragment.getView();
            final ?? r10 = new C0ZB0() { // from class: X.0ZAy
                @Override // X.C0ZB0
                public final void onFailed() {
                    C0Z19 c0z192 = c0z19;
                    if (c0z192 != null) {
                        c0z192.LIZIZ();
                    }
                }

                @Override // X.C0ZB0
                public final void onSuccess() {
                    String str;
                    SearchResultParam searchResultParam;
                    ContentFilterResultParam contentFilterResultParam;
                    Fragment fragment2 = fragment;
                    if (fragment2 != null && fragment2.getActivity() != null && !fragment.isDetached()) {
                        FragmentActivity activity2 = fragment.getActivity();
                        if (activity2 != null && activity2.isFinishing()) {
                            return;
                        }
                        C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
                        String str2 = null;
                        if (c0z14LIZ != null && (searchResultParam = c0z14LIZ.a) != null && (contentFilterResultParam = searchResultParam.getContentFilterResultParam()) != null) {
                            contentFilterResultParam.setSortParams(null);
                        }
                        C899580ZAr value = ((SearchKeywordViewModel) ViewModelProviders.of(activity).get(SearchKeywordViewModel.class)).Yk1().getValue();
                        if (value != null) {
                            str2 = value.LIZ;
                        }
                        InterfaceC883870Yf8 interfaceC883870Yf82 = interfaceC883870Yf8;
                        if (interfaceC883870Yf82 == null) {
                            return;
                        }
                        Pair[] pairArr = new Pair[2];
                        if (str2 == null) {
                            str = "";
                        } else {
                            str = str2;
                        }
                        pairArr[0] = TuplesKt.to("keyword", str);
                        pairArr[1] = TuplesKt.to("is_after_locate", "true");
                        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                        C1172030gUo c1172030gUo = new C1172030gUo(SearchRequestTrigger.AFTER_LOCATE_REFETCH);
                        c1172030gUo.LIZLLL(str2);
                        c1172030gUo.LIZLLL = Boolean.TRUE;
                        interfaceC883870Yf82.LIZ(c1172030gUo.LIZIZ(), mapMapOf);
                    }
                }
            };
            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
            if (!companion.isLocationPermissionsGranted()) {
                r10.onFailed();
            }
            TokenCert tokenCertWith = TokenCert.Companion.with("bpea-search_poi_try_to_locate");
            tokenCertWith.auth("sktk");
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            companion.getINSTANCE().tryToLocate(tokenCertWith, new LocationCallback() { // from class: X.0ZB1
                @Override // com.ss.android.ugc.aweme.location.LocationCallback
                public final void onLocationError(LocationException locationException) {
                    Intrinsics.checkNotNullParameter(locationException, "locationException");
                    booleanRef2.element = false;
                    C0ZB0 c0zb0 = r10;
                    if (c0zb0 != null) {
                        locationException.getDetailMessage();
                        c0zb0.onFailed();
                    }
                    Lazy lazy = SearchTools.LIZ;
                    if (SearchTools.LJIJ()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(GlobalContext.getContext(), "定位失败", 0));
                    }
                }

                @Override // com.ss.android.ugc.aweme.location.LocationCallback
                public final void onLocationSuccess(LocationResult locationResult) {
                    booleanRef2.element = true;
                    if (booleanRef.element) {
                        return;
                    }
                    if (System.currentTimeMillis() - jCurrentTimeMillis <= intValue) {
                        C0ZB0 c0zb0 = r10;
                        if (c0zb0 != null) {
                            if (locationResult != null) {
                                locationResult.getAddress();
                            }
                            c0zb0.onSuccess();
                            return;
                        }
                        return;
                    }
                    C0ZB0 c0zb02 = r10;
                    if (c0zb02 != null) {
                        c0zb02.onFailed();
                    }
                    Lazy lazy = SearchTools.LIZ;
                    if (!SearchTools.LJIJ()) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(GlobalContext.getContext(), "time expired", 0));
                }
            });
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0ZAz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        booleanRef.element = true;
                        if (!booleanRef2.element) {
                            C0ZB0 c0zb0 = r10;
                            if (c0zb0 != null) {
                                c0zb0.onFailed();
                            }
                            Lazy lazy = SearchTools.LIZ;
                            if (SearchTools.LJIJ()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(GlobalContext.getContext(), "time expired", 0));
                            }
                        }
                    }
                }, intValue);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        Map mapYk1;
        IAwemeCollectEventDispatcher.CollectEventReason collectEventReason;
        ItemMobParam itemMobParamLIZJ;
        boolean zIsCollected = ((Aweme) aLambdaS295S0300000_21.l0).isCollected();
        if (((C864840XpX) aLambdaS295S0300000_21.l2).getQContext().vmOfManager(C861140XjZ.class) != null) {
            SearchCardParams searchCardParams = (SearchCardParams) ((C864840XpX) aLambdaS295S0300000_21.l2).a;
            if (searchCardParams != null) {
                itemMobParamLIZJ = searchCardParams.LIZJ();
            } else {
                itemMobParamLIZJ = null;
            }
            mapYk1 = C861140XjZ.Yk1((SearchCardParams) ((C864840XpX) aLambdaS295S0300000_21.l2).a, (Aweme) aLambdaS295S0300000_21.l0, itemMobParamLIZJ);
        } else {
            mapYk1 = null;
        }
        EventTrackingUtils.mergeBtmReportParams(mapYk1, SearchBtmProvider.INSTANCE.getCardCollectButtonBtm((Aweme) aLambdaS295S0300000_21.l0), ((C864830XpW) aLambdaS295S0300000_21.l1).LIZ.getRootView());
        EventTrackingUtils.mergeSearchParamsFromDcm(mapYk1, ((Aweme) aLambdaS295S0300000_21.l0).getDcmInfo(), Boolean.FALSE);
        if (zIsCollected) {
            CollectHelper collectHelper = ((C864840XpX) aLambdaS295S0300000_21.l2).b;
            if (collectHelper != null) {
                CollectHelper.sendUnCollectEvent$default(collectHelper, null, mapYk1, 1, null);
            }
        } else {
            CollectHelper collectHelper2 = ((C864840XpX) aLambdaS295S0300000_21.l2).b;
            if (collectHelper2 != null) {
                CollectHelper.sendCollectEvent$default(collectHelper2, null, mapYk1, 1, null);
            }
        }
        IAwemeService iAwemeService = ((C864840XpX) aLambdaS295S0300000_21.l2).d;
        Aweme aweme = (Aweme) aLambdaS295S0300000_21.l0;
        int i = !zIsCollected ? 1 : 0;
        if (zIsCollected) {
            collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.UN_COLLECT;
        } else {
            collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.COLLECT;
        }
        iAwemeService.LJIILL(aweme, i, collectEventReason);
        CollectActionPresenter collectActionPresenter = ((C864840XpX) aLambdaS295S0300000_21.l2).c;
        if (collectActionPresenter != null) {
            collectActionPresenter.sendRequest(2, ((Aweme) aLambdaS295S0300000_21.l0).getAid(), Integer.valueOf(i));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        boolean z;
        String templateUrl;
        String lynxRawData;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        String lynxButtonUrl;
        AwemeRawAd awemeRawAdLIZIZ3;
        List<AdLynxContainerModel> adLynxContainerModel;
        ((SearchAdLynxView) aLambdaS295S0300000_21.l2).a = (Aweme) aLambdaS295S0300000_21.l0;
        List list = (List) aLambdaS295S0300000_21.l1;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String lynxRawData2 = null;
        if (!z) {
            List list2 = (List) aLambdaS295S0300000_21.l1;
            Aweme aweme = (Aweme) aLambdaS295S0300000_21.l0;
            Iterator it = list2.iterator();
            templateUrl = null;
            lynxRawData = null;
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adLynxContainerModel = awemeRawAdLIZIZ3.getAdLynxContainerModel()) != null) {
                    for (AdLynxContainerModel adLynxContainerModel2 : adLynxContainerModel) {
                        if (adLynxContainerModel2.getLynxType() == iIntValue) {
                            templateUrl = adLynxContainerModel2.getTemplateUrl();
                            lynxRawData = adLynxContainerModel2.getLynxRawData();
                        }
                    }
                }
            }
            if (templateUrl == null || templateUrl.length() == 0) {
            }
            ((SearchAdLynxView) aLambdaS295S0300000_21.l2).LJJ((Aweme) aLambdaS295S0300000_21.l0, templateUrl, lynxRawData);
            return Unit.INSTANCE;
        }
        templateUrl = null;
        Aweme aweme2 = (Aweme) aLambdaS295S0300000_21.l0;
        if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (lynxButtonUrl = awemeRawAdLIZIZ2.getLynxButtonUrl()) != null) {
            templateUrl = lynxButtonUrl;
        }
        Aweme aweme3 = (Aweme) aLambdaS295S0300000_21.l0;
        if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
            lynxRawData2 = awemeRawAdLIZIZ.getLynxRawData();
        }
        lynxRawData = lynxRawData2;
        ((SearchAdLynxView) aLambdaS295S0300000_21.l2).LJJ((Aweme) aLambdaS295S0300000_21.l0, templateUrl, lynxRawData);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        int iIntValue;
        Integer materialType = ((SearchAdEggData) aLambdaS295S0300000_21.l1).getMaterialType();
        if (materialType != null) {
            iIntValue = materialType.intValue();
        } else {
            iIntValue = 1;
        }
        String materialUrl = ((SearchAdEggData) aLambdaS295S0300000_21.l1).getMaterialUrl();
        if (materialUrl == null) {
            materialUrl = "";
        }
        FrameLayout frameLayout = ((SearchAdEggViewModel) aLambdaS295S0300000_21.l2).d;
        Intrinsics.checkNotNull(frameLayout);
        Fragment fragment = ((SearchAdEggViewModel) aLambdaS295S0300000_21.l2).c;
        Intrinsics.checkNotNull(fragment);
        return new C1570610qrg(iIntValue, materialUrl, frameLayout, fragment, ((SearchAdEggData) aLambdaS295S0300000_21.l1).getCreativeId(), ((SearchAdEggData) aLambdaS295S0300000_21.l1).getLogExtra(), ((SearchAdEggData) aLambdaS295S0300000_21.l1).getLabel(), ((SearchAdEggData) aLambdaS295S0300000_21.l1).getOpenUrl(), ((SearchAdEggData) aLambdaS295S0300000_21.l1).getWebUrl(), ((SearchAdEggData) aLambdaS295S0300000_21.l1).getMpUrl(), ((SearchAdEggData) aLambdaS295S0300000_21.l1).getTrackUrlList(), ((SearchAdEggData) aLambdaS295S0300000_21.l1).getClickTrackUrlList(), ((SearchAdEggData) aLambdaS295S0300000_21.l1).getCountdownSecs(), Integer.valueOf(((Ref.IntRef) aLambdaS295S0300000_21.l0).element), ((SearchAdEggData) aLambdaS295S0300000_21.l1).getEggId(), ((SearchAdEggData) aLambdaS295S0300000_21.l1).getComplianceData(), ((SearchAdEggData) aLambdaS295S0300000_21.l1).getWidth(), ((SearchAdEggData) aLambdaS295S0300000_21.l1).getHeight(), ((SearchAdEggData) aLambdaS295S0300000_21.l1).getDisplayType());
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        boolean z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((SearchDoubleLineTextContainer) aLambdaS295S0300000_21.l2);
        SearchDoubleLineTextContainer searchDoubleLineTextContainer = (SearchDoubleLineTextContainer) aLambdaS295S0300000_21.l2;
        searchDoubleLineTextContainer.a = searchDoubleLineTextContainer.getMeasuredWidth();
        Iterator it = ((List) aLambdaS295S0300000_21.l0).iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            int i2 = i + 1;
            CommonInfo commonInfo = (CommonInfo) it.next();
            if (i > 3) {
                break;
            }
            Context context = ((SearchDoubleLineTextContainer) aLambdaS295S0300000_21.l2).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C290220BIz c290220BIz = new C290220BIz(context);
            if (i > 0) {
                z = true;
            } else {
                z = false;
            }
            c290220BIz.LIZ(commonInfo, z, false, (Integer) aLambdaS295S0300000_21.l1);
            int iIntValue = ((SearchDoubleLineTextContainer) aLambdaS295S0300000_21.l2).a - C0YN2.LJFF(c290220BIz).getFirst().intValue();
            if (iIntValue >= 0) {
                ((SearchDoubleLineTextContainer) aLambdaS295S0300000_21.l2).addView(c290220BIz, new LinearLayout.LayoutParams(-2, -2));
                ((SearchDoubleLineTextContainer) aLambdaS295S0300000_21.l2).a = iIntValue;
                i = i2;
            } else if (i == 1) {
                ((SearchDoubleLineTextContainer) aLambdaS295S0300000_21.l2).LIZ((CommonInfo) ((List) aLambdaS295S0300000_21.l0).get(0), (Integer) aLambdaS295S0300000_21.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS295S0300000_21 aLambdaS295S0300000_21) {
        String creativeIdStr;
        String string;
        String poiId;
        String extra;
        String spuId;
        SearchData searchAdData;
        String str;
        String string2;
        CommercialFlowFeedDelegateV2 commercialFlowFeedDelegateV2 = (CommercialFlowFeedDelegateV2) aLambdaS295S0300000_21.l2;
        commercialFlowFeedDelegateV2.LJIIJJI = (Aweme) aLambdaS295S0300000_21.l1;
        commercialFlowFeedDelegateV2.LIZJ.LJI();
        C0YOX c0yox = ((CommercialFlowFeedDelegateV2) aLambdaS295S0300000_21.l2).LJ;
        if (c0yox != null) {
            c0yox.LJ = (C0YOR) aLambdaS295S0300000_21.l0;
        }
        Map<String, C21403318ii> map = C21403418ij.LIZ;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) aLambdaS295S0300000_21.l1);
        if (awemeRawAdLIZIZ != null) {
            creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        C21403318ii c21403318ii = (C21403318ii) ((LinkedHashMap) map).get(creativeIdStr);
        if (c21403318ii != null) {
            Aweme aweme = (Aweme) aLambdaS295S0300000_21.l1;
            if (StringUtilsKt.isNonNullOrEmpty(C879230YUk.LIZIZ(aweme))) {
                c21403318ii.LJII = C879230YUk.LIZIZ(aweme);
            }
            Long lLIZJ = C879230YUk.LIZJ(aweme);
            if (lLIZJ != null) {
                string = lLIZJ.toString();
            } else {
                string = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(string)) {
                Long lLIZJ2 = C879230YUk.LIZJ(aweme);
                if (lLIZJ2 != null) {
                    string2 = lLIZJ2.toString();
                } else {
                    string2 = null;
                }
                c21403318ii.LJIIIIZZ = string2;
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null && (searchAdData = awemeRawAdLIZIZ2.getSearchAdData()) != null) {
                c21403318ii.LJIILL = searchAdData.isWeakStyle();
                Integer commentRaw = searchAdData.getCommentRaw();
                if (commentRaw != null && commentRaw.intValue() == 1) {
                    str = "fold";
                } else {
                    str = "unfold";
                }
                c21403318ii.LJIILLIIL = str;
            }
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null && (extra = anchorInfo.getExtra()) != null) {
                try {
                    PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.getGson().fromJson(extra, PoiTradeGoodsLifeComment.class);
                    if (poiTradeGoodsLifeComment != null) {
                        spuId = poiTradeGoodsLifeComment.getSpuId();
                    } else {
                        spuId = null;
                    }
                    c21403318ii.LJIIJ = spuId;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.CommercialFlowFeedDelegateV2$bindAd$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            PoiStruct poiStruct = aweme.getPoiStruct();
            if (poiStruct != null && (poiId = poiStruct.getPoiId()) != null) {
                c21403318ii.LJIIIZ = poiId;
            }
        }
        if (((SearchAdPerfOptimizationAB.LIZ() >> 8) & 1) != 0) {
            List<C877570YOa> list = ((CommercialFlowFeedDelegateV2) aLambdaS295S0300000_21.l2).LJI;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((C877570YOa) obj).LJIJ().getFirst().booleanValue()) {
                    arrayList.add(obj);
                }
            }
            Aweme aweme2 = (Aweme) aLambdaS295S0300000_21.l1;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C877570YOa) it.next()).LJIILL(aweme2);
            }
            Job job = ((CommercialFlowFeedDelegateV2) aLambdaS295S0300000_21.l2).LJIIL;
            if (job != null) {
                job.isActive();
                JobKt__JobKt.cancel$default(job, "bindAd", null, 2, null);
            }
            CommercialFlowFeedDelegateV2 commercialFlowFeedDelegateV22 = (CommercialFlowFeedDelegateV2) aLambdaS295S0300000_21.l2;
            commercialFlowFeedDelegateV22.LJIIL = SearchAdPerfMeasureUtilsKt.LIZLLL(commercialFlowFeedDelegateV22.LJI, new ALambdaS905S0100000_21((Aweme) aLambdaS295S0300000_21.l1, 17));
        } else {
            ((CommercialFlowFeedDelegateV2) aLambdaS295S0300000_21.l2).LJIILLIIL(new ALambdaS905S0100000_21((Aweme) aLambdaS295S0300000_21.l1, 18));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS295S0300000_21(CommercialFlowFeedDelegateV2 commercialFlowFeedDelegateV2, Aweme aweme, View view, int i) {
        super(0);
        this.$t = i;
        this.l2 = commercialFlowFeedDelegateV2;
        this.l0 = aweme;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS295S0300000_21(C0Y3X c0y3x, InterfaceC872040Y2t interfaceC872040Y2t, C0Y3W c0y3w, int i) {
        super(0);
        this.$t = i;
        this.l2 = c0y3x;
        this.l0 = interfaceC872040Y2t;
        this.l1 = c0y3w;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS295S0300000_21(SearchDoubleLineTextContainer searchDoubleLineTextContainer, SearchDoubleLineTextContainer searchDoubleLineTextContainer2, List<CommonInfo> list, Integer num) {
        super(0);
        this.$t = num;
        this.l2 = searchDoubleLineTextContainer;
        this.l0 = searchDoubleLineTextContainer2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS295S0300000_21(SearchKeySegmentDelegate searchKeySegmentDelegate, SearchKeySegmentDelegate searchKeySegmentDelegate2, SearchCardParams searchCardParams, Function0<? extends IPlayerManager> function0) {
        super(0);
        this.$t = function0;
        this.l2 = searchKeySegmentDelegate;
        this.l0 = searchKeySegmentDelegate2;
        this.l1 = searchCardParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS295S0300000_21(SearchAdLynxView searchAdLynxView, SearchAdLynxView searchAdLynxView2, Aweme aweme, List<Integer> list) {
        super(0);
        this.$t = list;
        this.l2 = searchAdLynxView;
        this.l0 = searchAdLynxView2;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS295S0300000_21(SearchBaseVideoViewHolder searchBaseVideoViewHolder, InterfaceC872040Y2t interfaceC872040Y2t, C0Y3W c0y3w, int i) {
        super(0);
        this.$t = i;
        this.l2 = searchBaseVideoViewHolder;
        this.l0 = interfaceC872040Y2t;
        this.l1 = c0y3w;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS295S0300000_21(Pair pair, Pair<? extends PreloadCardConfig, ? extends Object> pair2, SearchPreloadOptimize searchPreloadOptimize, C898700Z7h c898700Z7h) {
        super(0);
        this.$t = c898700Z7h;
        this.l0 = pair;
        this.l2 = pair2;
        this.l1 = searchPreloadOptimize;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS295S0300000_21(Aweme aweme, C864840XpX c864840XpX, C864830XpW c864830XpW, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l2 = c864840XpX;
        this.l1 = c864830XpW;
    }
}
