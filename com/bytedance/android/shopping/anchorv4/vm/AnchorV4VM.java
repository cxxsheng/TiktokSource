package com.bytedance.android.shopping.anchorv4.vm;

import X.C01N8;
import X.C0CT3;
import X.C0CU9;
import X.C0CVI;
import X.C0CWH;
import X.C0CWI;
import X.C0CWJ;
import X.C0CWK;
import X.C0CWL;
import X.C0CWM;
import X.C0CWO;
import X.C0CWW;
import X.C0CWZ;
import X.C0CXE;
import X.C0CXG;
import X.C0CZX;
import X.C0CZY;
import X.C0D03;
import X.C0D0X;
import X.C0D1E;
import X.C0D1F;
import X.C0D2J;
import X.C0D3Q;
import X.C0D3R;
import X.C0DOI;
import X.C283880Axj;
import X.C283950Axq;
import X.C319100CWb;
import X.C319280CWt;
import X.C319600CXz;
import X.C320440CaV;
import X.C320450CaW;
import X.C320460CaX;
import X.C320470CaY;
import X.C320480CaZ;
import X.C320490Caa;
import X.C320500Cab;
import X.C320510Cac;
import X.C320520Cad;
import X.C320530Cae;
import X.C320540Caf;
import X.C320550Cag;
import X.C320560Cah;
import X.C320580Caj;
import X.C320590Cak;
import X.C320600Cal;
import X.C320950CbK;
import X.C321040CbT;
import X.C322320CdX;
import X.C322570Cdw;
import X.C322640Ce3;
import X.C323990CgE;
import X.C324970Cho;
import X.C325400CiV;
import X.C326200Cjn;
import X.C326230Cjq;
import X.C326260Cjt;
import X.C326270Cju;
import X.C326320Cjz;
import X.C326330Ck0;
import X.C326360Ck3;
import X.C326370Ck4;
import X.C326790Ckk;
import X.C326810Ckm;
import X.C326980Cl3;
import X.C327570Cm0;
import X.C327620Cm5;
import X.C328180Cmz;
import X.C328220Cn3;
import X.C328240Cn5;
import X.C328290CnA;
import X.C328320CnD;
import X.C328360CnH;
import X.C328370CnI;
import X.C328380CnJ;
import X.C328440CnP;
import X.C328450CnQ;
import X.C328460CnR;
import X.C328490CnU;
import X.C328570Cnc;
import X.C328610Cng;
import X.C328640Cnj;
import X.C328650Cnk;
import X.C328670Cnm;
import X.C328690Cno;
import X.C328710Cnq;
import X.C328720Cnr;
import X.C328730Cns;
import X.C328890Co8;
import X.C328910CoA;
import X.C328920CoB;
import X.C329240Coh;
import X.C329320Cop;
import X.C329330Coq;
import X.C329450Cp2;
import X.C329650CpM;
import X.C329670CpO;
import X.C329680CpP;
import X.C331190Crq;
import X.C332130CtM;
import X.C332620Cu9;
import X.C333640Cvn;
import X.C334320Cwt;
import X.C334970Cxw;
import X.C335000Cxz;
import X.C335480Cyl;
import X.C335990Cza;
import X.C336450D0u;
import X.C336460D0v;
import X.C336470D0w;
import X.C337140D3l;
import X.C337150D3m;
import X.C337620D5h;
import X.C599240NVn;
import X.InterfaceC317730CQu;
import X.InterfaceC321780Ccf;
import X.InterfaceC322340CdZ;
import X.InterfaceC322940CeX;
import X.InterfaceC326920Ckx;
import X.InterfaceC327280ClX;
import X.InterfaceC327940Cmb;
import X.InterfaceC328160Cmx;
import X.InterfaceC328280Cn9;
import X.InterfaceC328310CnC;
import X.InterfaceC328340CnF;
import X.InterfaceC328350CnG;
import X.InterfaceC328420CnN;
import X.InterfaceC328590Cne;
import X.InterfaceC328930CoC;
import X.InterfaceC329310Coo;
import X.InterfaceC329730CpU;
import X.InterfaceC330420Cqb;
import X.InterfaceC333710Cvu;
import X.InterfaceC333750Cvy;
import X.InterfaceC335580Cyv;
import X.InterfaceC336240Czz;
import X.RunnableC328230Cn4;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.api.IPageStateListenerHelper;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOpt;
import com.bytedance.android.ec.core.anchorv3.PdpTaskManager;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECBusinessMonitor;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.utils.ActivityCountDownTimer;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.ObservableCompat;
import com.bytedance.android.ec.core.utils.RxCompatKt;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.host.api.player.IVideoPlayStateUpdateService;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ProductPriceInfo;
import com.bytedance.android.ec.model.ProductPriceInfoKt;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.response.anchorv3.PromotionLogPbData;
import com.bytedance.android.ec.model.response.anchorv3.PromotionSubsidizedActivity;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.model.sku.SkuStateAddCartGuideInfo;
import com.bytedance.android.ec.opt.messagequeue.ForceDoFrameMessage;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ecom.arch.slice.BaseSlice;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.SliceGroup;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.anchorv3.compat.UserInteractFrameLayout;
import com.bytedance.android.shopping.anchorv3.detail.utils.Device;
import com.bytedance.android.shopping.anchorv3.guessulike.model.GULFeedbackResponseDTO;
import com.bytedance.android.shopping.anchorv3.guessulike.model.GuessULikeExtraInfo;
import com.bytedance.android.shopping.anchorv3.guessulike.model.GuessULikeResponseDTO;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardLiveStruct;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardProductStruct;
import com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.ProductDetailRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionProductDetailResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionRecommendResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionSearchSuggestWord;
import com.bytedance.android.shopping.anchorv3.repository.dto.SearchSuggestRequestParams;
import com.bytedance.android.shopping.anchorv3.repository.dto.SearchSuggestWord;
import com.bytedance.android.shopping.anchorv3.repository.dto.SearchSuggestWordResponse;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonMeta;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO;
import com.bytedance.android.shopping.anchorv4.bottomnav.BottomNavVO;
import com.bytedance.android.shopping.anchorv4.components.PendantsComponentVO;
import com.bytedance.android.shopping.anchorv4.components.ShopFloatEntryVO;
import com.bytedance.android.shopping.anchorv4.components.SmallVideoWindowVO;
import com.bytedance.android.shopping.anchorv4.components.topbanner.HalfStrandVO;
import com.bytedance.android.shopping.anchorv4.containers.page.PdContext;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4FissionBackFlowReq;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository;
import com.bytedance.android.shopping.anchorv4.data.FindSameSource;
import com.bytedance.android.shopping.anchorv4.dto.Control;
import com.bytedance.android.shopping.anchorv4.dto.ErrorPackResponseDTO;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.dto.PageConfig;
import com.bytedance.android.shopping.anchorv4.dto.PendantContainer;
import com.bytedance.android.shopping.anchorv4.dto.QuestionnaireEntrance;
import com.bytedance.android.shopping.anchorv4.dto.ScrollNode;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.FindSameGoodsStruct;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO;
import com.bytedance.android.shopping.anchorv4.dto.business.HeadMoreVideo;
import com.bytedance.android.shopping.anchorv4.dto.business.IFindSameGoodsResponseWrapperDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.PicSearchGoodsResponseWrapperDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.ShopGuideInfoResponse;
import com.bytedance.android.shopping.anchorv4.dto.business.SkuBaseInfoDataModel;
import com.bytedance.android.shopping.anchorv4.dto.business.SkuSpecInfo;
import com.bytedance.android.shopping.anchorv4.dto.business.UI;
import com.bytedance.android.shopping.anchorv4.dto.elements.PriceElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.PriceInfo;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.dto.meta.PageMeta;
import com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerVO;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.PlayBackEntryVO;
import com.bytedance.android.shopping.anchorv4.helper.GlobalActionHandler;
import com.bytedance.android.shopping.anchorv4.helper.JisooManager;
import com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideVO;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.log.GULShowManager;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.monitor.PdpOpenMonitor;
import com.bytedance.android.shopping.anchorv4.nav.ShareMeta;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsMeta;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsVO;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.perf.PdpPerfOptManager;
import com.bytedance.android.shopping.anchorv4.perf.preload.PdpPreloadController;
import com.bytedance.android.shopping.anchorv4.productlist.ProductListManager;
import com.bytedance.android.shopping.anchorv4.topbanner.TopBannerVO;
import com.bytedance.android.shopping.anchorv4.topnav.TopNavVO;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.ComponentIDs;
import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.ActivityTime;
import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.ActivityVO;
import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4BaseInfoDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadVO;
import com.bytedance.android.shopping.anchorv4.voavhs.head.SlidesGroup;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderPreviewMeta;
import com.bytedance.android.shopping.anchorv4.widgets.ECCoordinatorRecyclerView;
import com.bytedance.android.shopping.api.anchorv3.ECShareFission;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import com.bytedance.android.shopping.events.UserBehavior;
import com.bytedance.android.shopping.utils.AnchorGaussUtils;
import com.bytedance.android.shopping.utils.PdpSchemaSkuEventCenter;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS112S0101000_7;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS40S1300000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS87S0400000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class AnchorV4VM extends JediViewModel<AnchorV4State> implements IDisposableScope, C0CU9, InterfaceC328930CoC, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int k4 = 0;
    public boolean A;
    public boolean C;
    public Function1<? super String, Unit> C1;
    public LifecycleOwner C2;
    public boolean C3;
    public volatile Map<String, ? extends IAction> G;
    public IPageStateListenerHelper G2;
    public final PdpOpenMonitor G3;
    public BottomButtonVO H;
    public AnchorV4TrackerImpl H0;
    public final List<InterfaceC328350CnG> H1;
    public GlobalActionHandler H2;
    public boolean H3;
    public TopRightControlsVO I;
    public long K;
    public PdContext L;
    public final Lazy L0;
    public InterfaceC328280Cn9 L1;
    public boolean M;
    public final Map<String, ISlcAdapterItem> N;

    /* renamed from: O, reason: collision with root package name */
    public final C328610Cng f7053O;
    public final C328360CnH P;
    public Function1<? super String, Unit> P0;
    public InterfaceC327940Cmb P1;
    public final PdpTaskManager P2;
    public final HashMap<String, Boolean> P3;
    public final Lazy Q;
    public BottomButtonMeta R;
    public PackResponseDTO S;
    public boolean T;
    public InterfaceC336240Czz T1;
    public final PdpPerfOptManager T2;
    public List<? extends ISlcAdapterItem> U;
    public PackResponseDTO V;
    public Function0<Unit> V0;
    public InterfaceC328160Cmx V1;
    public final Lazy V2;
    public final Set<String> V3;
    public final Lazy W;

    /* renamed from: X, reason: collision with root package name */
    public InterfaceC333750Cvy f7054X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f7055Y;
    public final Lazy Z;
    public boolean b1;
    public C0D03 b2;
    public long b4;
    public String c;
    public String d;
    public AnchorV4Param e;
    public int g1;
    public final C327570Cm0 g2;
    public PageMeta j;
    public SkuRestoreState k;
    public InterfaceC327280ClX l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC322940CeX f7056m;
    public C0CXE o;
    public String o3;
    public InterfaceC322340CdZ p;
    public boolean p1;
    public final PdpSchemaSkuEventCenter p2;
    public Disposable u;
    public boolean u1;
    public final Lazy u2;
    public Control v;
    public boolean v1;
    public final C328890Co8 v2;
    public boolean w;
    public boolean x1;
    public final C329650CpM x2;
    public long y1;
    public final C329670CpO y2;
    public final /* synthetic */ DisposableScope a = new DisposableScope();
    public final /* synthetic */ EventActionImpl b = new EventActionImpl();
    public final Lazy f = LazyKt__LazyJVMKt.lazy((AnchorV4VM$pageStatus$2) new Function0<C328220Cn3>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$pageStatus$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C328220Cn3 invoke() {
            return new C328220Cn3(null);
        }
    });
    public final Lazy g = LazyKt__LazyJVMKt.lazy((AnchorV4VM$shareParams$2) new Function0<C0CVI>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$shareParams$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C0CVI invoke() {
            return new C0CVI(0);
        }
    });
    public final Lazy h = LazyKt__LazyJVMKt.lazy((AnchorV4VM$controlParams$2) new Function0<C320950CbK>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$controlParams$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C320950CbK invoke() {
            return new C320950CbK(0);
        }
    });
    public final Lazy i = LazyKt__LazyJVMKt.lazy((AnchorV4VM$pathParams$2) new Function0<C322320CdX>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$pathParams$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C322320CdX invoke() {
            return new C322320CdX(0);
        }
    });
    public final Lazy n = LazyKt__LazyJVMKt.lazy((AnchorV4VM$activityTimer$2) new Function0<ActivityCountDownTimer>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$activityTimer$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ActivityCountDownTimer invoke() {
            return new ActivityCountDownTimer();
        }
    });
    public final Set<InterfaceC328310CnC> q = new LinkedHashSet();
    public final Set<InterfaceC317730CQu> r = new LinkedHashSet();
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new Function0<VisibleLogManager>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$visibleLogManager$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ VisibleLogManager invoke() {
            return new VisibleLogManager(this.this$0);
        }
    });

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7057t = LazyKt__LazyJVMKt.lazy((AnchorV4VM$gulShowManager$2) new Function0<GULShowManager>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$gulShowManager$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ GULShowManager invoke() {
            return new GULShowManager();
        }
    });
    public Map<String, Object> x = new LinkedHashMap();
    public final Map<String, Object> y = new LinkedHashMap();
    public final Map<String, Object> z = new LinkedHashMap();
    public final Map<String, String> B = new LinkedHashMap();
    public final Set<Function1<SkuProductDetailInfo, Unit>> D = new LinkedHashSet();
    public final Set<Function1<Object, Unit>> E = new LinkedHashSet();
    public final Set<Function1<Object, Unit>> F = new LinkedHashSet();

    /* renamed from: J, reason: collision with root package name */
    public final List<SecKillCountDownTimer.CountDownTimerListener> f7052J = new ArrayList();

    @Override // X.InterfaceC328930CoC
    public final void X91(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.b.X91(value);
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope, X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void clearDisposable() {
        this.a.clearDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final CompositeDisposable compositeDisposable() {
        return this.a.compositeDisposable();
    }

    @Override // X.InterfaceC328930CoC
    public final void doEventAction(String actionName, Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.b.doEventAction(actionName, params);
    }

    @Override // X.InterfaceC328930CoC
    public final void initEventContext(Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.b.initEventContext(params);
    }

    @Override // X.InterfaceC328930CoC
    public final void nk0(PageFinder pageFinder, String actionName, Map params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.b.nk0(pageFinder, actionName, params);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            resumeCountDown();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            pauseCountDown();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            stopCountDown();
        }
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.remove(disposable);
    }

    @Override // X.InterfaceC328930CoC
    public final Map<String, Object> getEventParams() {
        return this.b.LIZLLL();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void pauseCountDown() {
        il1().pauseCountDown();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void resumeCountDown() {
        il1().resumeCountDown();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void stopCountDown() {
        il1().stopCountDown();
    }

    public final void Cl1() {
        withState(new ALambdaS891S0100000_7(this, 188));
    }

    public final CommonMeta bl1() {
        PageMeta pageMeta = this.j;
        if (pageMeta != null) {
            return pageMeta.getCommonMeta();
        }
        return null;
    }

    @Deprecated(message = "后续删除:gul")
    public final void dm1() {
        if (C334320Cwt.LJI) {
            return;
        }
        withState(new ALambdaS891S0100000_7(this, 199));
    }

    public final ActivityCountDownTimer il1() {
        return (ActivityCountDownTimer) this.n.getValue();
    }

    public final LinkedTreeMap<String, Object> im1() {
        PageMeta pageMeta = this.j;
        if (pageMeta != null) {
            return pageMeta.getTrackMeta();
        }
        return null;
    }

    public final C320950CbK jl1() {
        return (C320950CbK) this.h.getValue();
    }

    public final long kl1() {
        return SystemClock.uptimeMillis() - pl1().LIZ;
    }

    public final GULShowManager ll1() {
        return (GULShowManager) this.f7057t.getValue();
    }

    public final InterfaceC330420Cqb ml1() {
        InterfaceC328280Cn9 interfaceC328280Cn9 = this.L1;
        if (interfaceC328280Cn9 instanceof InterfaceC330420Cqb) {
            return (InterfaceC330420Cqb) interfaceC328280Cn9;
        }
        return null;
    }

    public final C328220Cn3 pl1() {
        return (C328220Cn3) this.f.getValue();
    }

    public final C322320CdX sl1() {
        return (C322320CdX) this.i.getValue();
    }

    public final C329320Cop tl1() {
        return (C329320Cop) this.f7055Y.getValue();
    }

    public final VisibleLogManager tm1() {
        return (VisibleLogManager) this.s.getValue();
    }

    public final C0CVI vl1() {
        return (C0CVI) this.g.getValue();
    }

    public final C322640Ce3 zl1() {
        return (C322640Ce3) this.u2.getValue();
    }

    @Override // X.C0CU9
    public final void EC() {
        Iterator<InterfaceC317730CQu> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().LJJJJJL(-1);
        }
    }

    public final void Kl1() {
        withState(new ALambdaS891S0100000_7(this, BuildConfig.VERSION_CODE));
        pl1().LJIL = true;
    }

    public final void Zk1() {
        this.y1 += SystemClock.uptimeMillis() - pl1().LIZ;
    }

    public final boolean fl1() {
        AnchorV4Param anchorV4Param = this.e;
        if (anchorV4Param == null || !C328460CnR.LIZ(anchorV4Param)) {
            Map<String, Boolean> map = C329320Cop.LJIILJJIL;
            if (!C329330Coq.LIZIZ()) {
                return false;
            }
        }
        return true;
    }

    public final void fm1() {
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        LinkedTreeMap<String, Object> linkedTreeMapIm1 = im1();
        c326810Ckm.getClass();
        this.b.LIZLLL().clear();
        if (linkedTreeMapIm1 != null) {
            this.b.LJ(linkedTreeMapIm1);
        }
    }

    public final void jm1() {
        if (!pl1().LJIILIIL.isEmpty()) {
            Zl1(false);
            cm1("back_to_pdp", null);
        }
    }

    @Override // X.C0CU9
    public final void w00() {
        jl1().LIZIZ = false;
        setState((AnchorV4VM$onGetGULError$1) new Function1<AnchorV4State, AnchorV4State>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$onGetGULError$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ AnchorV4State invoke(AnchorV4State anchorV4State) {
                AnchorV4State setState = anchorV4State;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return setState.copy(setState.componentVOS, setState.templates, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, setState.guessUVOS, setState.showGuessULike, setState.bottomButtonVO, setState.topRightControlsVO, setState.halfStrandVO, setState.questionnaireEntrance, setState.pendantContainerVO, setState.showMoreEntrance, setState.smallVideoWindowVO, setState.shopFloatEntry, setState.playBackEntryVO, setState.headV2, setState.shopRecommends, setState.IFindSameGoods, setState.searchSuggest, setState.scrollNodes, setState.collapseInfo, false, true, setState.lastPageState, setState.pendantsVOS, setState.leftPanGuideVO, setState.interactTime, setState.addCartGuide, setState.bottomTipsVisible, setState.globalAction, setState.pdpLynxDataAfterPack, setState.detailImageList, setState.supermarketCartBarData, setState.topNavVO, setState.bottomNavVO, setState.topBannerVO, setState.titleSingleLineData, setState.galleryVO, setState.commentPreloadData, setState.instantRevisionRecommendData, setState.moreVideo, setState.containerLayout);
            }
        });
    }

    public final void Pl1() {
        PdpTaskManager pdpTaskManager = this.P2;
        synchronized (pdpTaskManager) {
            pdpTaskManager.LIZJ(2, null, null);
            pdpTaskManager.LIZLLL = true;
        }
        pl1().LJJIFFI = true;
        GlobalActionHandler globalActionHandler = this.H2;
        if (globalActionHandler != null) {
            globalActionHandler.LIZJ();
        }
        yl1(new ALambdaS891S0100000_7(this, 193));
    }

    public final String Ul1() {
        C01N8 skuMeta;
        Map<String, String> mapLIZ;
        String strJoinedKey;
        PageMeta pageMeta = this.j;
        if (pageMeta != null && (skuMeta = pageMeta.getSkuMeta()) != null && (mapLIZ = skuMeta.LIZ()) != null) {
            SkuRestoreState skuRestoreState = this.k;
            if (skuRestoreState == null || (strJoinedKey = skuRestoreState.joinedKey()) == null) {
                strJoinedKey = "";
            }
            String str = mapLIZ.get(strJoinedKey);
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    public final void Yl1() throws JSONException {
        ECProcessMonitor.LIZ.getClass();
        ECProcessMonitor.LJIILIIL().LJIIIZ.invoke();
        C335480Cyl c335480CylLJIILIIL = ECProcessMonitor.LJIILIIL();
        c335480CylLJIILIIL.LJIIIIZZ = "retry_page";
        c335480CylLJIILIIL.LIZLLL();
        withState(new AnchorV4VM$clientStorage$1(new ALambdaS891S0100000_7(this, 196), this));
    }

    public final void el1() {
        C328450CnQ.LIZ.getClass();
        if (BusinessSample.LJFF()) {
            setState((AnchorV4VM$decreaseUserInteraction$1) new Function1<AnchorV4State, AnchorV4State>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$decreaseUserInteraction$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ AnchorV4State invoke(AnchorV4State anchorV4State) {
                    AnchorV4State setState = anchorV4State;
                    Intrinsics.checkNotNullParameter(setState, "$this$setState");
                    return setState.copy(setState.componentVOS, setState.templates, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, setState.guessUVOS, setState.showGuessULike, setState.bottomButtonVO, setState.topRightControlsVO, setState.halfStrandVO, setState.questionnaireEntrance, setState.pendantContainerVO, setState.showMoreEntrance, setState.smallVideoWindowVO, setState.shopFloatEntry, setState.playBackEntryVO, setState.headV2, setState.shopRecommends, setState.IFindSameGoods, setState.searchSuggest, setState.scrollNodes, setState.collapseInfo, setState.loadingMore, setState.hasMore, setState.lastPageState, setState.pendantsVOS, setState.leftPanGuideVO, setState.getInteractTime() - 1, setState.addCartGuide, setState.bottomTipsVisible, setState.globalAction, setState.pdpLynxDataAfterPack, setState.detailImageList, setState.supermarketCartBarData, setState.topNavVO, setState.bottomNavVO, setState.topBannerVO, setState.titleSingleLineData, setState.galleryVO, setState.commentPreloadData, setState.instantRevisionRecommendData, setState.moreVideo, setState.containerLayout);
                }
            });
        } else {
            C328220Cn3 c328220Cn3Pl1 = pl1();
            c328220Cn3Pl1.LJIIL--;
        }
    }

    public final void em1() {
        pl1().LIZ = SystemClock.uptimeMillis();
        if (!pl1().LJFF) {
            pl1().LIZJ = SystemClock.uptimeMillis();
        } else {
            pl1().LIZJ = 0L;
        }
    }

    public final int ql1() {
        V4NativeParams nativeParams;
        V4NativeParams nativeParams2;
        int panelHeight;
        AnchorV4Param anchorV4Param = this.e;
        if (anchorV4Param == null || (nativeParams2 = anchorV4Param.getNativeParams()) == null || (panelHeight = nativeParams2.getPanelHeight()) <= 0) {
            SharedUtils.Companion companion = SharedUtils.Companion;
            AnchorV4Param anchorV4Param2 = this.e;
            Integer panelHeightPercent = null;
            if (anchorV4Param2 != null && (nativeParams = anchorV4Param2.getNativeParams()) != null) {
                panelHeightPercent = nativeParams.getPanelHeightPercent();
            }
            return companion.getHeightByPercent(panelHeightPercent, 0);
        }
        return panelHeight;
    }

    public final int rl1() {
        boolean fullMode;
        AnchorV4Param anchorV4Param;
        V4NativeParams nativeParams;
        Integer panelHeightPercent;
        V4NativeParams nativeParams2;
        AnchorV4Param anchorV4Param2 = this.e;
        if (anchorV4Param2 != null && (nativeParams2 = anchorV4Param2.getNativeParams()) != null) {
            fullMode = nativeParams2.getFullMode();
        } else {
            fullMode = true;
        }
        if (fullMode || (anchorV4Param = this.e) == null || (nativeParams = anchorV4Param.getNativeParams()) == null || (panelHeightPercent = nativeParams.getPanelHeightPercent()) == null) {
            return 0;
        }
        return panelHeightPercent.intValue();
    }

    public final int ul1() {
        boolean fullMode;
        AnchorV4Param anchorV4Param;
        V4NativeParams nativeParams;
        Integer panelHeightPercent;
        V4NativeParams nativeParams2;
        AnchorV4Param anchorV4Param2 = this.e;
        if (anchorV4Param2 != null && (nativeParams2 = anchorV4Param2.getNativeParams()) != null) {
            fullMode = nativeParams2.getFullMode();
        } else {
            fullMode = true;
        }
        if (fullMode || (anchorV4Param = this.e) == null || (nativeParams = anchorV4Param.getNativeParams()) == null || (panelHeightPercent = nativeParams.getPanelHeightPercent()) == null) {
            return 73;
        }
        return panelHeightPercent.intValue();
    }

    public final Observable<ShopGuideInfoResponse> wl1() {
        String str = this.c;
        if (str != null) {
            AnchorV4DataManager.LIZ.getClass();
            return SchedulerUtilKt.io2main(((AbstractFetcher) AnchorV4DataManager.LJII(str).l.getValue()).request(Unit.INSTANCE));
        }
        return null;
    }

    @Deprecated(message = "后续删除")
    public final void Bl1() {
        Boolean boolValueOf;
        PageConfig pageConfig;
        if (C334320Cwt.LIZIZ) {
            return;
        }
        this.T = true;
        PackResponseDTO packResponseDTO = this.S;
        if (packResponseDTO == null) {
            return;
        }
        PackParsedDTO parsedDTO = packResponseDTO.getParsedDTO();
        if (parsedDTO != null && (pageConfig = parsedDTO.getPageConfig()) != null) {
            boolValueOf = Boolean.valueOf(pageConfig.getCollapseDetail());
        } else {
            boolValueOf = null;
        }
        List<? extends ISlcAdapterItem> listLIZ = C326260Cjt.LIZ(this.N, packResponseDTO, C337620D5h.LJIIIIZZ(boolValueOf));
        ArrayList arrayList = new ArrayList();
        List<? extends ISlcAdapterItem> list = this.U;
        if (list != null) {
            arrayList.addAll(list);
        }
        arrayList.addAll(listLIZ);
        C328220Cn3 c328220Cn3Pl1 = pl1();
        c328220Cn3Pl1.getClass();
        Intrinsics.checkNotNullParameter(listLIZ, "<set-?>");
        c328220Cn3Pl1.LJIILIIL = listLIZ;
        setState(new ALambdaS230S0300000_7((List) arrayList, (List<ISlcAdapterItem>) packResponseDTO, (PackResponseDTO) this, (AnchorV4VM) 6));
        Wl1(2);
    }

    public final void Jl1() {
        C328450CnQ.LIZ.getClass();
        if (BusinessSample.LJFF()) {
            withState(new Function1<AnchorV4State, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$logUserInteract$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AnchorV4State anchorV4State) {
                    AnchorV4State state = anchorV4State;
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (state.getInteractTime() <= 0) {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = this.this$0;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm", "a1.b8094.c0.d0"));
                            anchorV4TrackerImplLIZIZ.LIZ("pd_no_action", true, "", false, PageFinder.via(this.this$0.d));
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (pl1().LJIIL > 0) {
            return;
        }
        C326810Ckm.LIZ.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(this);
        if (anchorV4TrackerImplLIZIZ == null) {
            return;
        }
        anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm", "a1.b8094.c0.d0"));
        anchorV4TrackerImplLIZIZ.LIZ("pd_no_action", true, "", false, PageFinder.via(this.d));
    }

    public final void Vl1() {
        ECShareFission shareFission;
        String shareScene;
        V4NativeParams nativeParams;
        AnchorV4Param anchorV4Param = this.e;
        String secActivityInfo = null;
        if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
            shareFission = nativeParams.getShareFission();
        } else {
            shareFission = null;
        }
        String str = this.c;
        if (shareFission != null) {
            shareScene = shareFission.getShareScene();
            secActivityInfo = shareFission.getSecActivityInfo();
        } else {
            shareScene = null;
        }
        if (str != null && shareScene != null && secActivityInfo != null && Intrinsics.areEqual(shareScene, "product_detail_fission")) {
            AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
            AnchorV4FissionBackFlowReq anchorV4FissionBackFlowReq = new AnchorV4FissionBackFlowReq(shareScene, secActivityInfo);
            anchorV4DataManager.getClass();
            AnchorV4Repository anchorV4RepositoryLJII = AnchorV4DataManager.LJII(str);
            anchorV4RepositoryLJII.LJJIIJ().add(((AbstractFetcher) anchorV4RepositoryLJII.v.getValue()).request(anchorV4FissionBackFlowReq).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7(new Function1<CommerceBaseResponse, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$postShareFissionBackFlow$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CommerceBaseResponse commerceBaseResponse) {
                    return Unit.INSTANCE;
                }
            }, 27), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$postShareFissionBackFlow$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    Intrinsics.checkNotNull(th2);
                    ECExceptionMonitor.ensureNotReachHere(th2);
                    return Unit.INSTANCE;
                }
            }, 27)));
        }
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new AnchorV4State(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final String ol1() {
        JSONObject jSONObjectLIZIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (ECSettingKeys.getECOM_TRAXEX_EVENT_SCHEMA()) {
            try {
                Map<String, ECParamTracker> map = ECParamTrackerCenter.LIZ;
                InterfaceC335580Cyv interfaceC335580CyvLIZJ = ECParamTrackerCenter.LIZJ(this.c);
                if (interfaceC335580CyvLIZJ != null) {
                    jSONObjectLIZIZ = interfaceC335580CyvLIZJ.LIZIZ();
                } else {
                    jSONObjectLIZIZ = null;
                }
                ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
                if (jSONObjectLIZIZ != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                eCProcessMonitor.getClass();
                return ECProcessMonitor.LJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vm.anc9", "gorisc", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                }
            }
        }
        return null;
    }

    public final void onPause() {
        Boolean boolHasLivePlayingMute;
        InterfaceC329730CpU interfaceC329730CpU;
        pl1().LJJI = false;
        C329320Cop c329320CopTl1 = tl1();
        c329320CopTl1.LIZJ = false;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            boolHasLivePlayingMute = iAdapterService.hasLivePlayingMute();
        } else {
            boolHasLivePlayingMute = null;
        }
        c329320CopTl1.LJIIIZ = boolHasLivePlayingMute;
        Iterator it = ((ArrayList) c329320CopTl1.LJIIIIZZ).iterator();
        while (it.hasNext()) {
            InterfaceC329310Coo interfaceC329310Coo = (InterfaceC329310Coo) it.next();
            if (interfaceC329310Coo.LIZLLL() && interfaceC329310Coo.isPlaying()) {
                interfaceC329310Coo.LJIIIZ();
                ((ArrayList) c329320CopTl1.LJIIJJI).add(interfaceC329310Coo);
            }
        }
        C329680CpP c329680CpP = this.x2.LIZJ;
        if (c329680CpP != null && (interfaceC329730CpU = c329680CpP.LIZ) != null) {
            interfaceC329730CpU.LIZ();
        }
        InterfaceC328280Cn9 interfaceC328280Cn9 = this.L1;
        if (interfaceC328280Cn9 != null) {
            interfaceC328280Cn9.LIZIZ();
        }
        IPageStateListenerHelper iPageStateListenerHelper = this.G2;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onPause();
        }
    }

    public final void onResume() {
        Object next;
        pl1().LJJI = true;
        C329320Cop c329320CopTl1 = tl1();
        c329320CopTl1.LIZJ = true;
        Iterator it = ((ArrayList) c329320CopTl1.LJIIJJI).iterator();
        while (it.hasNext()) {
            ((InterfaceC329310Coo) it.next()).LJ();
        }
        ((ArrayList) c329320CopTl1.LJIIJJI).clear();
        if (ECExperiments.LJIIZILJ() && !Intrinsics.areEqual(c329320CopTl1.LJIIJ(), Boolean.FALSE)) {
            Iterator it2 = ((ArrayList) c329320CopTl1.LJIIIIZZ).iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (C328910CoA.LIZ((InterfaceC329310Coo) next)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC329310Coo interfaceC329310Coo = (InterfaceC329310Coo) next;
            Map<String, Boolean> map = C329320Cop.LJIILJJIL;
            if (C329330Coq.LIZIZ()) {
                if (Intrinsics.areEqual(c329320CopTl1.LJIIIZ, Boolean.FALSE) && interfaceC329310Coo != null) {
                    interfaceC329310Coo.LJFF(false);
                }
            } else if (interfaceC329310Coo != null) {
                interfaceC329310Coo.LJFF(false);
            }
        }
        InterfaceC328280Cn9 interfaceC328280Cn9 = this.L1;
        if (interfaceC328280Cn9 != null) {
            interfaceC328280Cn9.onResume();
        }
        IPageStateListenerHelper iPageStateListenerHelper = this.G2;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onResume();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v67, types: [X.0CnH] */
    public AnchorV4VM() {
        C328360CnH c328360CnH;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.N = linkedHashMap;
        this.f7053O = new C328610Cng(this, linkedHashMap);
        if (JisooManager.LIZLLL.LIZ()) {
            c328360CnH = new InterfaceC328420CnN() { // from class: X.0CnH
                @Override // X.InterfaceC328420CnN
                public final void LIZ(PackResponseDTO dto) throws JSONException, NoSuchFieldException, NoSuchMethodException, Resources.NotFoundException, SecurityException {
                    Intrinsics.checkNotNullParameter(dto, "dto");
                    this.LIZ.Up0(dto, true);
                }
            };
        } else {
            c328360CnH = null;
        }
        this.P = c328360CnH;
        this.Q = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(324));
        this.W = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(325));
        this.f7055Y = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 417));
        this.Z = LazyKt__LazyJVMKt.lazy(new Function0<C329450Cp2>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$collisionNegotiator$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C329450Cp2 invoke() {
                return new C329450Cp2(this.this$0.tl1());
            }
        });
        this.L0 = LazyKt__LazyJVMKt.lazy((AnchorV4VM$guessYouLikeMonitorHelper$2) new Function0<C328380CnJ>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$guessYouLikeMonitorHelper$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C328380CnJ invoke() {
                return new C328380CnJ();
            }
        });
        this.H1 = new ArrayList();
        this.g2 = new C327570Cm0(this);
        this.p2 = new PdpSchemaSkuEventCenter(this);
        this.u2 = LazyKt__LazyJVMKt.lazy(new Function0<C322640Ce3>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$timeline$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C322640Ce3 invoke() {
                AnchorV4VM anchorV4VM = this.this$0;
                return new C322640Ce3(anchorV4VM, anchorV4VM, anchorV4VM.N);
            }
        });
        this.v2 = new C328890Co8();
        this.x2 = new C329650CpM(this);
        this.y2 = new C329670CpO(this);
        this.P2 = new PdpTaskManager();
        this.T2 = new PdpPerfOptManager();
        this.V2 = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 416));
        this.G3 = new PdpOpenMonitor(this);
        this.P3 = new HashMap<>();
        this.V3 = new LinkedHashSet();
    }

    public final void hl1() throws JSONException {
        String productId;
        String metaParam;
        Boolean boolValueOf;
        Integer width;
        Integer height;
        String authorId;
        String shopId;
        String string;
        String strOptString;
        JSONObject jSONObjectLJIJI;
        String strOptString2;
        String entranceInfo;
        JSONObject jSONObjectLJIJI2;
        Object objOpt;
        V4NativeParams nativeParams;
        V4NativeParams nativeParams2;
        Control control;
        if (jl1().LIZIZ) {
            return;
        }
        int i = 0;
        if (C334320Cwt.LIZLLL && (control = this.v) != null && control.getGulControl()) {
            if (!C334320Cwt.LJI) {
                withState(new ALambdaS891S0100000_7(this, 185));
                return;
            }
            return;
        }
        Control control2 = this.v;
        if (control2 != null && control2.getGulControl()) {
            String str = this.c;
            if (str != null) {
                ll1().LIZ();
                ECProcessMonitor.LIZ.getClass();
                ECProcessMonitor.LIZIZ("ec_product_detail", "/aweme/v2/commerce/common/favorite/feed/").LIZLLL();
                AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
                CommonMeta commonMetaBl1 = bl1();
                String str2 = null;
                if (commonMetaBl1 == null || (productId = commonMetaBl1.getProductId()) == null) {
                    productId = "";
                }
                CommonMeta commonMetaBl12 = bl1();
                if (commonMetaBl12 != null) {
                    metaParam = commonMetaBl12.getMetaParam();
                } else {
                    metaParam = null;
                }
                String metaParam2 = C337620D5h.LJIIIZ(metaParam);
                CommonMeta commonMetaBl13 = bl1();
                if (commonMetaBl13 != null) {
                    boolValueOf = Boolean.valueOf(commonMetaBl13.getProductIsInvalid());
                } else {
                    boolValueOf = null;
                }
                boolean zLJIIIIZZ = C337620D5h.LJIIIIZZ(boolValueOf);
                AnchorV4Param anchorV4Param = this.e;
                if (anchorV4Param != null && (nativeParams2 = anchorV4Param.getNativeParams()) != null) {
                    width = nativeParams2.getWidth();
                } else {
                    width = null;
                }
                int iLJI = C337620D5h.LJI(width);
                AnchorV4Param anchorV4Param2 = this.e;
                if (anchorV4Param2 != null && (nativeParams = anchorV4Param2.getNativeParams()) != null) {
                    height = nativeParams.getHeight();
                } else {
                    height = null;
                }
                int iLJI2 = C337620D5h.LJI(height);
                CommonMeta commonMetaBl14 = bl1();
                if (commonMetaBl14 != null) {
                    authorId = commonMetaBl14.getAuthorId();
                } else {
                    authorId = null;
                }
                CommonMeta commonMetaBl15 = bl1();
                if (commonMetaBl15 != null) {
                    shopId = commonMetaBl15.getShopId();
                } else {
                    shopId = null;
                }
                CommonMeta commonMetaBl16 = bl1();
                if (commonMetaBl16 != null && (entranceInfo = commonMetaBl16.getEntranceInfo()) != null && (jSONObjectLJIJI2 = C337620D5h.LJIJI(entranceInfo)) != null && (objOpt = jSONObjectLJIJI2.opt("ecom_scene_id")) != null) {
                    string = objOpt.toString();
                } else {
                    string = null;
                }
                anchorV4DataManager.getClass();
                Intrinsics.checkNotNullParameter(metaParam2, "metaParam");
                final AnchorV4Repository anchorV4RepositoryLJII = AnchorV4DataManager.LJII(str);
                JSONObject jSONObjectLJIJI3 = C337620D5h.LJIJI(metaParam2);
                if (jSONObjectLJIJI3 == null || (strOptString = jSONObjectLJIJI3.optString("entrance_info")) == null || (jSONObjectLJIJI = C337620D5h.LJIJI(strOptString)) == null || (strOptString2 = jSONObjectLJIJI.optString("previous_page")) == null || (!StringsKt__StringsKt.contains$default((CharSequence) strOptString2, (CharSequence) "homepage_top_tab", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) strOptString2, (CharSequence) "homepage_bottom_tab", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) strOptString2, (CharSequence) "homepage_bottom_3tab", false, 2, (Object) null))) {
                    str2 = "product_detail_coupon";
                }
                int i2 = anchorV4RepositoryLJII.c;
                int i3 = anchorV4RepositoryLJII.b;
                C324970Cho.LIZ.getClass();
                String strLIZ = C324970Cho.LIZ();
                C328920CoB.LIZ.getClass();
                StringBuilder sb = new StringBuilder();
                Iterator<String> it = C328920CoB.LIZIZ.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    int i4 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    sb.append(next);
                    if (i < C328920CoB.LIZIZ.size() - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    i = i4;
                }
                String string2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                anchorV4RepositoryLJII.LJJIIJ().add(anchorV4RepositoryLJII.o.request(new C0D2J(productId, i2, i3, strLIZ, string2, metaParam2, zLJIIIIZZ, iLJI, iLJI2, authorId, shopId, null, string, str2, str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<GuessULikeResponseDTO, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchGUL$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(GuessULikeResponseDTO guessULikeResponseDTO) throws JSONException {
                        String imprId;
                        GuessULikeResponseDTO guessULikeResponseDTO2 = guessULikeResponseDTO;
                        anchorV4RepositoryLJII.b = guessULikeResponseDTO2.getCursor();
                        AnchorV4Repository anchorV4Repository = anchorV4RepositoryLJII;
                        anchorV4Repository.c++;
                        Intrinsics.checkNotNull(guessULikeResponseDTO2);
                        Iterator<T> it2 = anchorV4Repository.LJJIIJZLJL().iterator();
                        while (it2.hasNext()) {
                            ((C0CU9) it2.next()).j80(guessULikeResponseDTO2);
                        }
                        ECProcessMonitor.LIZ.getClass();
                        C335990Cza c335990CzaLIZIZ = ECProcessMonitor.LIZIZ("ec_product_detail", "/aweme/v2/commerce/common/favorite/feed/");
                        Pair<String, String>[] pairArr = new Pair[1];
                        PromotionLogPbData logPb = guessULikeResponseDTO2.getLogPb();
                        if (logPb != null) {
                            imprId = logPb.getImprId();
                        } else {
                            imprId = null;
                        }
                        String str3 = "";
                        if (imprId == null) {
                            imprId = "";
                        }
                        pairArr[0] = TuplesKt.to("log_id", imprId);
                        c335990CzaLIZIZ.LIZIZ(pairArr);
                        if (guessULikeResponseDTO2.getStatusCode() == 0) {
                            c335990CzaLIZIZ.LJI();
                        } else {
                            int statusCode = guessULikeResponseDTO2.getStatusCode();
                            String statusMsg = guessULikeResponseDTO2.getStatusMsg();
                            if (statusMsg != null) {
                                str3 = statusMsg;
                            }
                            c335990CzaLIZIZ.LJIIIIZZ(statusCode, str3);
                        }
                        return Unit.INSTANCE;
                    }
                }, 27), new AConsumerS95S0100000_7((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchGUL$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Iterator<T> it2 = anchorV4RepositoryLJII.LJJIIJZLJL().iterator();
                        while (it2.hasNext()) {
                            ((C0CU9) it2.next()).w00();
                        }
                        ECProcessMonitor.LIZ.getClass();
                        ECProcessMonitor.LIZIZ("ec_product_detail", "/aweme/v2/commerce/common/favorite/feed/").LJIIIIZZ(-1, "");
                        return Unit.INSTANCE;
                    }
                }, 27)));
                jl1().LIZIZ = true;
            }
            C328380CnJ c328380CnJ = (C328380CnJ) this.L0.getValue();
            if (c328380CnJ.LIZ) {
                C0DOI c0doiLJFF = C0DOI.LJFF(c328380CnJ.LIZIZ);
                C328440CnP.LIZ.getClass();
                c0doiLJFF.LJIIIIZZ("tech_version", "anchor_v4");
                c0doiLJFF.LIZ("duration");
                c0doiLJFF.LIZ("guessulike_api_duration");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00ce A[PHI: r0
      0x00ce: PHI (r0v22 java.lang.Object) = (r0v15 java.lang.Object), (r0v24 java.lang.Object) binds: [B:72:0x00ff, B:59:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean hm1() {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM.hm1():boolean");
    }

    public final void onDestroy() {
        MonitorScenes monitorScenes;
        V4NativeParams nativeParams;
        C328370CnI next;
        InterfaceC329730CpU interfaceC329730CpU;
        AnchorV4TrackerImpl anchorV4TrackerImpl;
        ((CompositeDisposable) AnchorGaussUtils.LIZ.getValue()).clear();
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest() && ((ECSettingKeys.getPDP_FILTER_STD_EVENT() || ECSettingKeys.getPDP_SAVE_BTM_EVENT_RELATIONS()) && (anchorV4TrackerImpl = this.H0) != null)) {
            anchorV4TrackerImpl.LIZJ();
        }
        String str = this.c;
        if (str != null) {
            AnchorV4DataManager.LIZ.getClass();
            AnchorV4DataManager.LJIIIZ(str, true);
            boolean z = PdpMessageOpt.LIZ;
            if (Intrinsics.areEqual(this.c, PdpMessageOpt.LIZJ)) {
                BasePdpMessageOptWorker basePdpMessageOptWorker = PdpMessageOpt.LIZLLL;
                if (basePdpMessageOptWorker != null) {
                    Field field = BasePdpMessageOptWorker.LJFF;
                    basePdpMessageOptWorker.LJIIIIZZ();
                }
                PdpMessageOpt.LIZLLL = null;
            }
        }
        this.V0 = null;
        Disposable disposable = this.u;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        C328920CoB.LIZ.getClass();
        C328920CoB.LIZIZ.clear();
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        if (sl1().LIZ) {
            monitorScenes = MonitorScenes.FPS_SCENE_ANCHOR_V3_DETAIL_FULL_SCREEN;
        } else {
            AnchorV4Param anchorV4Param = this.e;
            if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null && nativeParams.getFromLive()) {
                monitorScenes = MonitorScenes.FPS_SCENE_ANCHOR_V3_DETAIL_HALF_SCREEN_LIVE;
            } else {
                monitorScenes = MonitorScenes.FPS_SCENE_ANCHOR_V3_DETAIL_HALF_SCREEN_FEED;
            }
        }
        String sceneName = monitorScenes.getSceneName();
        companion.getClass();
        FpsMonitorFactory.Companion.LIZ(sceneName);
        tl1().LJIILIIL();
        C329680CpP c329680CpP = this.x2.LIZJ;
        if (c329680CpP != null && (interfaceC329730CpU = c329680CpP.LIZ) != null) {
            interfaceC329730CpU.onPageDestroy();
        }
        C329670CpO c329670CpO = this.y2;
        c329670CpO.getClass();
        IVideoPlayStateUpdateService iVideoPlayStateUpdateService = (IVideoPlayStateUpdateService) ECSdk.INSTANCE.getService(IVideoPlayStateUpdateService.class);
        if (iVideoPlayStateUpdateService != null) {
            iVideoPlayStateUpdateService.removeListener(c329670CpO.f1471m);
        }
        IPageStateListenerHelper iPageStateListenerHelper = this.G2;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onDestroy();
        }
        C326230Cjq c326230Cjq = (C326230Cjq) this.V2.getValue();
        if (c326230Cjq != null) {
            Iterator<Map.Entry<String, C326200Cjn>> it = c326230Cjq.LIZIZ.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().LIZ.LIZJ();
            }
            c326230Cjq.LIZIZ.clear();
        }
        Disposable disposable2 = JisooManager.LIZ;
        C328360CnH c328360CnH = this.P;
        if (c328360CnH != null) {
            LinkedList<C328370CnI> linkedList = JisooManager.LIZIZ;
            if (linkedList.size() != 0) {
                Iterator<C328370CnI> it2 = linkedList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(next.LIZ, c328360CnH)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                TypeIntrinsics.asMutableCollection(JisooManager.LIZIZ).remove(next);
                JisooManager.LIZLLL();
            }
        }
        RunnableC328230Cn4 runnableC328230Cn4 = this.G3.LIZJ;
        if (runnableC328230Cn4 != null) {
            Lazy lazy = UIUtils.LIZ;
            QmiHandler.removeCallbacks2(UIUtils.LIZIZ(), runnableC328230Cn4);
        }
        C0D3R c0d3r = this.P2.LJIIIIZZ;
        if (c0d3r != null) {
            Looper.myQueue().removeIdleHandler(c0d3r);
        }
        this.V1 = null;
        this.P3.clear();
        this.V3.clear();
        PdpSchemaSkuEventCenter pdpSchemaSkuEventCenter = this.p2;
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.sku.buynow", (C336450D0u) pdpSchemaSkuEventCenter.LJI.getValue());
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.sku.show", (C336460D0v) pdpSchemaSkuEventCenter.LIZLLL.getValue());
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.sku.dismiss", (C336470D0w) pdpSchemaSkuEventCenter.LJFF.getValue());
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.sku.spec.change", (C0D1E) pdpSchemaSkuEventCenter.LJ.getValue());
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.sku.add.cart", (C0D1F) pdpSchemaSkuEventCenter.LJII.getValue());
        for (Map.Entry entry : ((LinkedHashMap) pdpSchemaSkuEventCenter.LIZIZ).entrySet()) {
            ECLiveHybridUtil.unregisterJsEventSubscriber((String) entry.getKey(), (IECJsEventSubscriber) entry.getValue());
        }
        ((LinkedHashMap) pdpSchemaSkuEventCenter.LIZIZ).clear();
        ((LinkedHashMap) pdpSchemaSkuEventCenter.LIZJ).clear();
        ((ArrayList) this.f7052J).clear();
        il1().stopCountDown();
        InterfaceC328340CnF interfaceC328340CnF = this.T2.LIZ;
        if (interfaceC328340CnF != null) {
            interfaceC328340CnF.onDestroy();
        }
    }

    @Override // X.C0CU9
    public final void Nw(final InterfaceC321780Ccf sameGoodsDTOI) {
        Intrinsics.checkNotNullParameter(sameGoodsDTOI, "sameGoodsDTOI");
        setState(new Function1<AnchorV4State, AnchorV4State>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$onGetFindSameGoods$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ AnchorV4State invoke(AnchorV4State anchorV4State) {
                AnchorV4State setState = anchorV4State;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return setState.copy(setState.componentVOS, setState.templates, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, setState.guessUVOS, setState.showGuessULike, setState.bottomButtonVO, setState.topRightControlsVO, setState.halfStrandVO, setState.questionnaireEntrance, setState.pendantContainerVO, setState.showMoreEntrance, setState.smallVideoWindowVO, setState.shopFloatEntry, setState.playBackEntryVO, setState.headV2, setState.shopRecommends, sameGoodsDTOI, setState.searchSuggest, setState.scrollNodes, setState.collapseInfo, setState.loadingMore, setState.hasMore, setState.lastPageState, setState.pendantsVOS, setState.leftPanGuideVO, setState.interactTime, setState.addCartGuide, setState.bottomTipsVisible, setState.globalAction, setState.pdpLynxDataAfterPack, setState.detailImageList, setState.supermarketCartBarData, setState.topNavVO, setState.bottomNavVO, setState.topBannerVO, setState.titleSingleLineData, setState.galleryVO, setState.commentPreloadData, setState.instantRevisionRecommendData, setState.moreVideo, setState.containerLayout);
            }
        });
    }

    @Override // X.C0CU9
    public final void W20(final PromotionRecommendResponse shopRecDTO) {
        Intrinsics.checkNotNullParameter(shopRecDTO, "shopRecDTO");
        setState(new Function1<AnchorV4State, AnchorV4State>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$onGetShopRecommends$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ AnchorV4State invoke(AnchorV4State anchorV4State) {
                AnchorV4State setState = anchorV4State;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return setState.copy(setState.componentVOS, setState.templates, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, setState.guessUVOS, setState.showGuessULike, setState.bottomButtonVO, setState.topRightControlsVO, setState.halfStrandVO, setState.questionnaireEntrance, setState.pendantContainerVO, setState.showMoreEntrance, setState.smallVideoWindowVO, setState.shopFloatEntry, setState.playBackEntryVO, setState.headV2, shopRecDTO, setState.IFindSameGoods, setState.searchSuggest, setState.scrollNodes, setState.collapseInfo, setState.loadingMore, setState.hasMore, setState.lastPageState, setState.pendantsVOS, setState.leftPanGuideVO, setState.interactTime, setState.addCartGuide, setState.bottomTipsVisible, setState.globalAction, setState.pdpLynxDataAfterPack, setState.detailImageList, setState.supermarketCartBarData, setState.topNavVO, setState.bottomNavVO, setState.topBannerVO, setState.titleSingleLineData, setState.galleryVO, setState.commentPreloadData, setState.instantRevisionRecommendData, setState.moreVideo, setState.containerLayout);
            }
        });
    }

    public final void Xl1(Function1<? super Map<String, ? extends Object>, Unit> calcCB) {
        Intrinsics.checkNotNullParameter(calcCB, "calcCB");
        withState(new ALambdaS891S0100000_7(calcCB, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 195));
    }

    public final void bm1(Function1<? super SkuProductDetailInfo, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.D.add(listener);
    }

    public final void km1(Boolean bool) {
        withState(new ALambdaS480S0200000_7(this, bool, 71));
    }

    public final void nm1(int i) {
        Xl1(new ALambdaS112S0101000_7(i, this, 1));
    }

    public final void rm1(C319600CXz titleSingleLineData) {
        Intrinsics.checkNotNullParameter(titleSingleLineData, "titleSingleLineData");
        withState(new ALambdaS480S0200000_7(this, titleSingleLineData, 72));
    }

    public final void sm1(List<String> extraElementId) {
        Intrinsics.checkNotNullParameter(extraElementId, "extraElementId");
        withState(new ALambdaS480S0200000_7(this, (AnchorV4VM) extraElementId, (List<String>) 73));
    }

    public final void um1(InterfaceC317730CQu networkFlowWatch) {
        Intrinsics.checkNotNullParameter(networkFlowWatch, "networkFlowWatch");
        this.r.add(networkFlowWatch);
    }

    public final <T> T xl1(Function1<? super AnchorV4State, ? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return block.invoke(getState());
    }

    public final void yl1(Function1<? super AnchorV4State, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(getState());
    }

    public static void al1(UserInteractFrameLayout userInteractFrameLayout) {
        C328450CnQ.LIZ.getClass();
        if (BusinessSample.LJFF() && userInteractFrameLayout != null) {
            AnchorV4VM$breakFromUserAction$1 trackCB = (AnchorV4VM$breakFromUserAction$1) new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$breakFromUserAction$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    return Unit.INSTANCE;
                }
            };
            Intrinsics.checkNotNullParameter(trackCB, "trackCB");
            userInteractFrameLayout.a = trackCB;
        }
    }

    public final <T extends ISlcAdapterItem> T Al1(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Object obj = ((LinkedHashMap) this.N).get(componentId);
        if (obj instanceof ISlcAdapterItem) {
            return (T) obj;
        }
        return null;
    }

    public final void Hl1(SecKillCountDownTimer.CountDownTimerListener tickWatch) {
        Intrinsics.checkNotNullParameter(tickWatch, "tickWatch");
        if (!this.w) {
            ((ArrayList) this.f7052J).add(tickWatch);
        }
    }

    public final ActivityVO Tl1(C0CWW c0cww) {
        ActivityVO activityInfo;
        AnchorV4BaseInfoDisplay anchorV4BaseInfoDisplay;
        CommonMeta commonMeta;
        PageMeta pageMeta = this.j;
        ActivityVO activityInfo2 = null;
        if (pageMeta != null && (commonMeta = pageMeta.getCommonMeta()) != null) {
            activityInfo = commonMeta.getActivityInfo();
        } else {
            activityInfo = null;
        }
        if (c0cww != null && (anchorV4BaseInfoDisplay = c0cww.b) != null) {
            activityInfo2 = anchorV4BaseInfoDisplay.getActivityInfo();
        }
        if (activityInfo == null) {
            return activityInfo2;
        }
        return activityInfo;
    }

    public final void Zl1(final boolean z) {
        pl1().LIZLLL++;
        this.V3.clear();
        withState(new AnchorV4VM$clientStorage$1(new Function1<C321040CbT, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$refresh$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C321040CbT c321040CbT) {
                List list;
                String[] selectSkuKeys;
                C321040CbT clientStorage = c321040CbT;
                Intrinsics.checkNotNullParameter(clientStorage, "clientStorage");
                AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
                AnchorV4VM anchorV4VM = this.this$0;
                String str = anchorV4VM.c;
                if (str == null) {
                    str = "";
                }
                String str2 = anchorV4VM.vl1().LIZ;
                Integer num = this.this$0.vl1().LIZJ;
                clientStorage.getClass();
                String json = GsonUtil.toJson(clientStorage);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                String strUl1 = this.this$0.Ul1();
                SkuRestoreState skuRestoreState = this.this$0.k;
                String forbidSkuSwitch = null;
                if (skuRestoreState != null && (selectSkuKeys = skuRestoreState.getSelectSkuKeys()) != null) {
                    list = ArraysKt___ArraysKt.toList(selectSkuKeys);
                } else {
                    list = null;
                }
                CommonMeta commonMetaBl1 = this.this$0.bl1();
                if (commonMetaBl1 != null) {
                    forbidSkuSwitch = commonMetaBl1.getForbidSkuSwitch();
                }
                boolean zAreEqual = Intrinsics.areEqual(forbidSkuSwitch, ProfileManager.VERSION);
                Integer num2 = this.this$0.vl1().LIZLLL;
                anchorV4DataManager.getClass();
                Disposable disposableSubscribe = SchedulerUtilKt.io2main(AnchorV4DataManager.LIZ(str, str2, num, json, strUl1, list, zAreEqual, num2)).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this.this$0, 197), 37), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(100), 37));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                DisposableScopeKt.addTo(disposableSubscribe, this.this$0);
                return Unit.INSTANCE;
            }
        }, this));
    }

    public final void vm1(InterfaceC328310CnC watch) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        this.q.add(watch);
        watch.g1(pl1().LJFF);
    }

    public final void Dl1(UserInteractFrameLayout view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C328450CnQ.LIZ.getClass();
        if (BusinessSample.LJFF()) {
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$hookToUserAction$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    this.this$0.setState(AFLambdaS359S0000000_7.get$arr$(97));
                    return Unit.INSTANCE;
                }
            };
            view.getClass();
            view.a = function0;
        } else {
            Function0<Unit> function02 = new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$hookToUserAction$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    this.this$0.pl1().LJIIL++;
                    return Unit.INSTANCE;
                }
            };
            view.getClass();
            view.a = function02;
        }
    }

    public final void Nl1(InterfaceC328590Cne watcher) {
        Intrinsics.checkNotNullParameter(watcher, "watcher");
        String str = this.c;
        if (str != null) {
            AnchorV4DataManager.LIZ.getClass();
            AnchorV4DataManager.LJIIL(str, this);
            AnchorV4DataManager.LJIIL(str, new C328570Cnc(watcher, this.P2));
            AnchorV4Repository anchorV4RepositoryLJII = AnchorV4DataManager.LJII(str);
            PackResponseDTO packResponseDTO = anchorV4RepositoryLJII.e;
            if (packResponseDTO != null) {
                os0(packResponseDTO);
            }
            ((List) anchorV4RepositoryLJII.h.getValue()).add(this);
        }
    }

    public final void Rl1(final ActivityVO activityVO) {
        if (activityVO != null) {
            if (activityVO.getAuctionStatus() == 1 || activityVO.getAuctionStatus() == 2) {
                withState(new AnchorV4VM$clientStorage$1(new Function1<C321040CbT, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$pollingDynamicForAuction$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C321040CbT c321040CbT) {
                        C321040CbT clientStorage = c321040CbT;
                        Intrinsics.checkNotNullParameter(clientStorage, "clientStorage");
                        this.this$0.Sl1(3L);
                        return Unit.INSTANCE;
                    }
                }, this));
            }
        }
    }

    public final void mm1(List<? extends ISlcAdapterItem> list) {
        List list2 = (List) xl1(AFLambdaS359S0000000_7.get$arr$(104));
        ArrayList arrayList = new ArrayList();
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        arrayList.addAll(list);
        setState(new ALambdaS891S0100000_7(arrayList, (List<C0D3Q>) 203));
    }

    @Override // X.C0CU9
    public final void u61(SearchSuggestWordResponse searchDTO) {
        PromotionSearchSuggestWord promotionSearchSuggestWord;
        List<SearchSuggestWord> words;
        SearchSuggestWord searchSuggestWord;
        String word;
        Intrinsics.checkNotNullParameter(searchDTO, "searchDTO");
        List<PromotionSearchSuggestWord> data = searchDTO.getData();
        if (data == null || (promotionSearchSuggestWord = (PromotionSearchSuggestWord) CollectionsKt___CollectionsKt.firstOrNull((List) data)) == null || (words = promotionSearchSuggestWord.getWords()) == null || (searchSuggestWord = (SearchSuggestWord) CollectionsKt___CollectionsKt.firstOrNull((List) words)) == null || (word = searchSuggestWord.getWord()) == null) {
            return;
        }
        setState(new ALambdaS40S1300000_7(word, searchSuggestWord, searchDTO, this, 2));
    }

    public static boolean Fl1(PackResponseDTO packResponseDTO) {
        List<ISlice> components;
        Object next;
        ComponentDTO componentDTO;
        PackParsedDTO parsedDTO = packResponseDTO.getParsedDTO();
        if (parsedDTO == null || (components = parsedDTO.getComponents()) == null) {
            return false;
        }
        Iterator<T> it = components.iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            ISlice iSlice = (ISlice) next;
            if ((iSlice instanceof ComponentDTO) && Intrinsics.areEqual(((ComponentDTO) iSlice).getComponentId(), ComponentIDs.HEAD_SLIDES.getId())) {
                break;
            }
        }
        ISlice iSlice2 = (ISlice) next;
        if (iSlice2 == null || !(iSlice2 instanceof ComponentDTO) || (componentDTO = (ComponentDTO) iSlice2) == null) {
            return false;
        }
        AnchorV4HeadVO.Companion.getClass();
        AnchorV4HeadVO anchorV4HeadVOLIZ = C320510Cac.LIZ(componentDTO);
        if (anchorV4HeadVOLIZ == null) {
            return false;
        }
        return anchorV4HeadVOLIZ.isLengthenedPicture();
    }

    public final void Il1(boolean z) {
        String strLIZIZ;
        Map<String, Object> mapLIZ;
        String entranceInfo;
        JSONObject jSONObjectLJIJI;
        ECAdLogExtra adLogExtra;
        String logExtra;
        CommonMeta commonMetaBl1 = bl1();
        if (commonMetaBl1 != null && (strLIZIZ = C328180Cmz.LIZIZ(commonMetaBl1)) != null) {
            CommonMeta commonMetaBl12 = bl1();
            String strOptString = null;
            if (commonMetaBl12 != null && (mapLIZ = C328180Cmz.LIZ(commonMetaBl12)) != null) {
                mapLIZ.put("duration", String.valueOf(this.y1));
            } else {
                mapLIZ = null;
            }
            CommonMeta commonMetaBl13 = bl1();
            if (commonMetaBl13 != null && (adLogExtra = commonMetaBl13.getAdLogExtra()) != null && (logExtra = adLogExtra.getLogExtra()) != null) {
                strOptString = logExtra;
            } else {
                CommonMeta commonMetaBl14 = bl1();
                if (commonMetaBl14 != null && (entranceInfo = commonMetaBl14.getEntranceInfo()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null) {
                    strOptString = jSONObjectLJIJI.optString("log_extra");
                }
            }
            AdLogUtils.LIZ.getClass();
            AdLogUtils.LJIILL(strLIZIZ, strOptString, "product_detail_ad", mapLIZ);
            if (!z) {
                AdLogUtils.LJIILL(strLIZIZ, strOptString, "landing_ad", mapLIZ);
            }
        }
    }

    public final void Ql1(Bundle bundle) {
        String sessionId;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
        AnchorV4Param anchorV4Param = this.e;
        String sessionId2 = null;
        if (anchorV4Param != null) {
            sessionId = anchorV4Param.getSessionId();
        } else {
            sessionId = null;
        }
        anchorV4DataManager.getClass();
        AnchorV4DataManager.LJIIIIZZ(bundle, sessionId, true);
        if (PdpOpenMonitor.LJI) {
            AnchorV4Param anchorV4Param2 = this.e;
            if (anchorV4Param2 != null) {
                sessionId2 = anchorV4Param2.getSessionId();
            }
            PdpPackRequestParam pdpPackRequestParamLJFF = AnchorV4DataManager.LJFF(sessionId2);
            if (pdpPackRequestParamLJFF != null) {
                this.G3.LIZ("call onSaveInstanceState put requestParam", false);
                try {
                    C328240Cn5.LIZ(bundle, pdpPackRequestParamLJFF);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vm.anc9", "osains1sta1", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        }
    }

    public final void Sl1(long j) {
        Disposable disposable = this.u;
        if (disposable != null && !disposable.isDisposed()) {
            if (this.b4 <= j) {
                return;
            }
            Disposable disposable2 = this.u;
            if (disposable2 != null) {
                disposable2.dispose();
            }
        }
        this.b4 = j;
        cm1("activity_change", null);
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(RxCompatKt.concatMapCompat(ObservableCompat.INSTANCE.interval(j, TimeUnit.SECONDS), new Function1<Long, ObservableSource<PackResponseDTO>>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$pollingDynamicIfAuctionReal$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ObservableSource<PackResponseDTO> invoke(Long l) {
                l.longValue();
                String str = "";
                if (this.this$0.bl1() == null) {
                    Observable observableError = Observable.error(new IllegalArgumentException(""));
                    Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
                    return observableError;
                }
                this.this$0.pl1().LIZLLL++;
                AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
                AnchorV4VM anchorV4VM = this.this$0;
                String str2 = anchorV4VM.c;
                if (str2 != null) {
                    str = str2;
                }
                String str3 = anchorV4VM.vl1().LIZ;
                String json = GsonUtil.toJson(new C321040CbT(this.this$0.pl1().LJI, this.this$0.pl1().LJFF));
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                String strUl1 = this.this$0.Ul1();
                anchorV4DataManager.getClass();
                return AnchorV4DataManager.LIZ(str, str3, null, json, strUl1, null, false, null);
            }
        })).onErrorReturnItem(ErrorPackResponseDTO.INSTANCE).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<PackResponseDTO, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$pollingDynamicIfAuctionReal$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PackResponseDTO packResponseDTO) throws JSONException, NoSuchFieldException, NoSuchMethodException, Resources.NotFoundException, SecurityException {
                PackResponseDTO response = packResponseDTO;
                Intrinsics.checkNotNullParameter(response, "response");
                if (!(response instanceof ErrorPackResponseDTO)) {
                    this.this$0.Up0(response, true);
                } else {
                    ECExceptionMonitor.ensureNotReachHere("dynamic fetch error");
                }
                return Unit.INSTANCE;
            }
        }, 37), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$pollingDynamicIfAuctionReal$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Intrinsics.checkNotNull(th2);
                ECExceptionMonitor.ensureNotReachHere(th2, "dynamic fetch error");
                return Unit.INSTANCE;
            }
        }, 37));
        this.u = disposableSubscribe;
        if (disposableSubscribe != null) {
            DisposableScopeKt.addTo(disposableSubscribe, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void am1(String specId) {
        List<SkuSpecInfo> skuSpecInfo;
        Intrinsics.checkNotNullParameter(specId, "specId");
        setState(AFLambdaS359S0000000_7.get$arr$(101));
        CommonMeta commonMetaBl1 = bl1();
        if (commonMetaBl1 != null && (skuSpecInfo = commonMetaBl1.getSkuSpecInfo()) != null) {
            int size = skuSpecInfo.size();
            SkuRestoreState skuRestoreState = this.k;
            if (skuRestoreState != null) {
                String[] selectSkuKeys = skuRestoreState.getSelectSkuKeys();
                if (selectSkuKeys != null && selectSkuKeys.length != 0) {
                    skuRestoreState.getSelectSkuKeys()[0] = specId;
                }
                Gl1(skuRestoreState, true);
            } else {
                SkuRestoreState skuRestoreState2 = new SkuRestoreState(size);
                String[] selectSkuKeys2 = skuRestoreState2.getSelectSkuKeys();
                if (selectSkuKeys2 != null && selectSkuKeys2.length != 0) {
                    skuRestoreState2.getSelectSkuKeys()[0] = specId;
                }
                Gl1(skuRestoreState2, true);
            }
        }
        Ml1(new SkuProductDetailInfo(0 == true ? 1 : 0, new ProductPriceInfo(null, 0 == true ? 1 : 0, new PromotionDiscountPrice(null, null, "", ""), 0 == true ? 1 : 0, 0 == true ? 1 : 0, 24, 0 == true ? 1 : 0), 0 == true ? 1 : 0, 0 == true ? 1 : 0, true, 0 == true ? 1 : 0, false, 108, 0 == true ? 1 : 0));
    }

    public final void gm1(SkuRestoreState skuRestoreState) {
        SkuStateAddCartGuideInfo addCartGuide;
        SkuStateAddCartGuideInfo addCartGuide2;
        String hintText;
        if (skuRestoreState != null && (addCartGuide = skuRestoreState.getAddCartGuide()) != null && addCartGuide.getGuideType() == 2 && (addCartGuide2 = skuRestoreState.getAddCartGuide()) != null && (hintText = addCartGuide2.getHintText()) != null && hintText.length() != 0 && Intrinsics.areEqual(skuRestoreState.getLastBehavior(), "click")) {
            setState(new ALambdaS891S0100000_7(skuRestoreState, CameraPositionSearchWaitTime.DEFAULT));
        } else {
            setState(AFLambdaS359S0000000_7.get$arr$(103));
        }
    }

    public final void lm1(boolean z) {
        pl1().LJFF = z;
        Iterator<InterfaceC328310CnC> it = this.q.iterator();
        while (it.hasNext()) {
            it.next().g1(z);
        }
        if (z) {
            if (pl1().LIZJ > 0) {
                pl1().LIZIZ += SystemClock.uptimeMillis() - pl1().LIZJ;
            }
            pl1().LIZJ = 0L;
            return;
        }
        pl1().LIZJ = SystemClock.uptimeMillis();
    }

    @Override // X.C0CU9
    public final void os0(final PackResponseDTO packDTO) {
        C0CXG actionStorage;
        Map<String, IAction> mapLIZ;
        Intrinsics.checkNotNullParameter(packDTO, "packDTO");
        if (C334320Cwt.LIZIZ) {
            PackParsedDTO parsedDTO = packDTO.getParsedDTO();
            if (parsedDTO != null && (actionStorage = parsedDTO.getActionStorage()) != null && (mapLIZ = actionStorage.LIZ()) != null && (!mapLIZ.isEmpty())) {
                this.G = mapLIZ;
            }
            PdpTaskManager pdpTaskManager = this.P2;
            C0D3Q c0d3q = new C0D3Q() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$onGetExtraChunkPack$3
                @Override // X.C0D3Q
                public final void LIZLLL() {
                    C328670Cnm c328670CnmLIZ = this.LJ.f7053O.LIZ(packDTO);
                    this.LJ.setState(new ALambdaS891S0100000_7(c328670CnmLIZ, 194));
                    C328220Cn3 c328220Cn3Pl1 = this.LJ.pl1();
                    List<ISlcAdapterItem> listEmptyList = c328670CnmLIZ.LJII;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    c328220Cn3Pl1.getClass();
                    Intrinsics.checkNotNullParameter(listEmptyList, "<set-?>");
                    c328220Cn3Pl1.LJIILIIL = listEmptyList;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }
            };
            synchronized (pdpTaskManager) {
                if (pdpTaskManager.LIZLLL) {
                    c0d3q.LIZIZ();
                } else {
                    pdpTaskManager.LIZ(c0d3q, 2);
                }
            }
            return;
        }
        this.S = packDTO;
        if (this.T) {
            Bl1();
        }
    }

    public final void pm1(int i) {
        boolean z = true;
        if (i == 0 && pl1().LJJ) {
            pl1().LJJ = false;
        } else if (i == ProductListManager.z && !pl1().LJJ) {
            pl1().LJJ = true;
        } else {
            z = false;
        }
        for (InterfaceC328310CnC interfaceC328310CnC : this.q) {
            interfaceC328310CnC.LJJIJL(i);
            if (z) {
                interfaceC328310CnC.LJIIJ(pl1().LJJ);
            }
        }
    }

    public final void Ml1(SkuProductDetailInfo skuProductDetailInfo) {
        Boolean boolValueOf;
        CommonMeta commonMetaBl1 = bl1();
        if (commonMetaBl1 != null) {
            boolValueOf = Boolean.valueOf(commonMetaBl1.getEnablePDPOptimize());
        } else {
            boolValueOf = null;
        }
        if (C337620D5h.LJIIIIZZ(boolValueOf)) {
            Iterator<Function1<SkuProductDetailInfo, Unit>> it = this.D.iterator();
            while (it.hasNext()) {
                it.next().invoke(skuProductDetailInfo);
            }
            return;
        }
        if (skuProductDetailInfo != null) {
            if (skuProductDetailInfo.isSkuInfo()) {
                Iterator<Function1<SkuProductDetailInfo, Unit>> it2 = this.D.iterator();
                while (it2.hasNext()) {
                    it2.next().invoke(skuProductDetailInfo);
                }
                return;
            }
            String skuBigImageUrl = skuProductDetailInfo.getSkuBigImageUrl();
            if (skuBigImageUrl != null && StringUtilsKt.isNonNullOrEmpty(skuBigImageUrl) && ProductPriceInfoKt.isPriceValid(skuProductDetailInfo.getSkuPrice())) {
                Iterator<Function1<SkuProductDetailInfo, Unit>> it3 = this.D.iterator();
                while (it3.hasNext()) {
                    it3.next().invoke(skuProductDetailInfo);
                }
                pl1().LJIIIZ = true;
                return;
            }
        }
        if (pl1().LJIIIZ) {
            pl1().LJIIIZ = false;
            Iterator<Function1<SkuProductDetailInfo, Unit>> it4 = this.D.iterator();
            while (it4.hasNext()) {
                it4.next().invoke(null);
            }
        }
    }

    @Deprecated(message = "后续删除")
    public final void Wl1(int i) {
        PackResponseDTO packResponseDTO;
        List<ISlice> components;
        List<ISlice> components2;
        Integer chunkCount;
        Integer chunkCount2;
        if (ECSettingKeys.getPDP_CHUNK_CACHE_FIX()) {
            PackResponseDTO packResponseDTO2 = this.V;
            boolean z = true;
            if (packResponseDTO2 != null && (chunkCount2 = packResponseDTO2.getChunkCount()) != null && chunkCount2.intValue() == 2 && i == 1) {
                return;
            }
            PackResponseDTO packResponseDTO3 = this.V;
            if (packResponseDTO3 == null || (chunkCount = packResponseDTO3.getChunkCount()) == null || chunkCount.intValue() != 2) {
                z = false;
            }
            String sessionId = null;
            if (z) {
                packResponseDTO = this.V;
                PackResponseDTO packResponseDTO4 = this.S;
                if (packResponseDTO != null && packResponseDTO4 != null) {
                    ArrayList arrayList = new ArrayList();
                    PackParsedDTO parsedDTO = packResponseDTO.getParsedDTO();
                    if (parsedDTO != null && (components2 = parsedDTO.getComponents()) != null) {
                        Iterator<T> it = components2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next());
                        }
                    }
                    PackParsedDTO parsedDTO2 = packResponseDTO4.getParsedDTO();
                    if (parsedDTO2 != null && (components = parsedDTO2.getComponents()) != null) {
                        Iterator<T> it2 = components.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(it2.next());
                        }
                    }
                    PackParsedDTO parsedDTO3 = packResponseDTO.getParsedDTO();
                    if (parsedDTO3 != null) {
                        parsedDTO3.setComponents(arrayList);
                    }
                } else {
                    return;
                }
            } else {
                packResponseDTO = this.V;
                if (packResponseDTO == null) {
                    return;
                }
            }
            AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
            AnchorV4Param anchorV4Param = this.e;
            if (anchorV4Param != null) {
                sessionId = anchorV4Param.getSessionId();
            }
            anchorV4DataManager.getClass();
            PdpPackRequestParam pdpPackRequestParamLJFF = AnchorV4DataManager.LJFF(sessionId);
            C328490CnU c328490CnU = C328490CnU.LIZ;
            Boolean boolValueOf = Boolean.valueOf(AnchorV4DataManager.LJI(pdpPackRequestParamLJFF));
            c328490CnU.getClass();
            if (C328490CnU.LIZ(boolValueOf) && pdpPackRequestParamLJFF != null) {
                packResponseDTO.setTimestamp(System.currentTimeMillis());
                AnchorV4DataManager.LIZIZ.put(pdpPackRequestParamLJFF, packResponseDTO);
            }
        }
    }

    public final void om1(PageMeta pageMeta) {
        Object obj;
        String str;
        String productId;
        String promotionId;
        String bcmParams;
        String strOptString;
        Map<String, ? extends Object> pdpBcmParams;
        PageMeta pageMetaCopy;
        CommonMeta commonMeta;
        CommonMeta commonMeta2;
        V4NativeParams nativeParams;
        CommonMeta commonMeta3;
        CommonMeta commonMeta4;
        LinkedTreeMap<String, Object> trackMeta;
        PageFinder pageFinderVia = PageFinder.via(this.d);
        String userAddrId = null;
        if (pageMeta != null && (trackMeta = pageMeta.getTrackMeta()) != null) {
            obj = trackMeta.get("entrance_info");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        String strAppendEntranceInfo = EcomBcmTracker.appendEntranceInfo(pageFinderVia, str);
        PageFinder pageFinderVia2 = PageFinder.via(this.d);
        BcmParams bcmParams2 = new BcmParams();
        if (pageMeta != null && (commonMeta4 = pageMeta.getCommonMeta()) != null) {
            productId = commonMeta4.getProductId();
        } else {
            productId = null;
        }
        bcmParams2.put("product_id", productId);
        if (pageMeta != null && (commonMeta3 = pageMeta.getCommonMeta()) != null) {
            promotionId = commonMeta3.getPromotionId();
        } else {
            promotionId = null;
        }
        bcmParams2.put("commodity_id", promotionId);
        AnchorV4Param anchorV4Param = this.e;
        if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
            bcmParams = nativeParams.getBcmParams();
        } else {
            bcmParams = null;
        }
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(bcmParams);
        if (jSONObjectLJIJI != null) {
            strOptString = jSONObjectLJIJI.optString("bcm_share_id");
        } else {
            strOptString = null;
        }
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(strOptString);
        if (strTakeIfNotEmpty != null) {
            bcmParams2.put("bcm_share_id", strTakeIfNotEmpty);
        }
        BcmSDK.setPageParams(pageFinderVia2, "page_show", bcmParams2);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia3 = PageFinder.via(this.d);
        BcmParams.Companion companion = BcmParams.Companion;
        if (pageMeta != null && (commonMeta2 = pageMeta.getCommonMeta()) != null) {
            pdpBcmParams = commonMeta2.getPdpBcmParams();
        } else {
            pdpBcmParams = null;
        }
        btmSDK.setBcmPageParams(pageFinderVia3, companion.fromMap(pdpBcmParams), true);
        if (pageMeta != null) {
            LinkedTreeMap<String, Object> trackMeta2 = pageMeta.getTrackMeta();
            if (trackMeta2 != null) {
                trackMeta2.put("entrance_info", strAppendEntranceInfo);
                trackMeta2.put("gecko_channel_version", Long.valueOf(C599240NVn.LIZ("ecom_pdp_card_template")));
            } else {
                trackMeta2 = null;
            }
            pageMetaCopy = pageMeta.copy(pageMeta.commonMeta, trackMeta2, pageMeta.skuMeta, pageMeta.serverMonitorMeta);
        } else {
            pageMetaCopy = null;
        }
        this.j = pageMetaCopy;
        C0CVI c0cviVl1 = vl1();
        if (pageMeta != null && (commonMeta = pageMeta.getCommonMeta()) != null) {
            userAddrId = commonMeta.getUserAddrId();
        }
        c0cviVl1.LIZ = userAddrId;
    }

    @Override // X.C0CU9
    public final void j80(final GuessULikeResponseDTO gulDTO) {
        String logId;
        String imprId;
        String roomId;
        String productId;
        Intrinsics.checkNotNullParameter(gulDTO, "gulDTO");
        jl1().LIZIZ = false;
        final List<C332620Cu9> productList = gulDTO.getProductList();
        GuessULikeExtraInfo extra = gulDTO.getExtra();
        if (extra != null) {
            logId = extra.getLogId();
        } else {
            logId = null;
        }
        final Function1<List<? extends C332620Cu9>, Unit> function1 = new Function1<List<? extends C332620Cu9>, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$onGetGUL$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends C332620Cu9> list) {
                final List<? extends C332620Cu9> it = list;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorV4VM anchorV4VM = this.this$0;
                final GuessULikeResponseDTO guessULikeResponseDTO = gulDTO;
                anchorV4VM.setState(new Function1<AnchorV4State, AnchorV4State>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$onGetGUL$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ AnchorV4State invoke(AnchorV4State anchorV4State) {
                        AnchorV4State setState = anchorV4State;
                        Intrinsics.checkNotNullParameter(setState, "$this$setState");
                        return setState.copy(setState.componentVOS, setState.templates, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, it, setState.showGuessULike, setState.bottomButtonVO, setState.topRightControlsVO, setState.halfStrandVO, setState.questionnaireEntrance, setState.pendantContainerVO, setState.showMoreEntrance, setState.smallVideoWindowVO, setState.shopFloatEntry, setState.playBackEntryVO, setState.headV2, setState.shopRecommends, setState.IFindSameGoods, setState.searchSuggest, setState.scrollNodes, setState.collapseInfo, false, guessULikeResponseDTO.getHasMore(), setState.lastPageState, setState.pendantsVOS, setState.leftPanGuideVO, setState.interactTime, setState.addCartGuide, setState.bottomTipsVisible, setState.globalAction, setState.pdpLynxDataAfterPack, setState.detailImageList, setState.supermarketCartBarData, setState.topNavVO, setState.bottomNavVO, setState.topBannerVO, setState.titleSingleLineData, setState.galleryVO, setState.commentPreloadData, setState.instantRevisionRecommendData, setState.moreVideo, setState.containerLayout);
                    }
                });
                return Unit.INSTANCE;
            }
        };
        int i = 0;
        for (Object obj : productList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C332620Cu9 c332620Cu9 = (C332620Cu9) obj;
            c332620Cu9.setRequestId(logId);
            c332620Cu9.k = i;
            i = i2;
        }
        final ArrayList arrayList = new ArrayList();
        withState(new Function1<AnchorV4State, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$constructAppendedGUL$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AnchorV4State anchorV4State) {
                AnchorV4State it = anchorV4State;
                Intrinsics.checkNotNullParameter(it, "it");
                List<C332620Cu9> guessUVOS = it.getGuessUVOS();
                if (guessUVOS != null) {
                    arrayList.addAll(guessUVOS);
                }
                arrayList.addAll(productList);
                this.g1 = arrayList.size();
                function1.invoke(arrayList);
                return Unit.INSTANCE;
            }
        });
        C328380CnJ c328380CnJ = (C328380CnJ) this.L0.getValue();
        if (c328380CnJ.LIZ) {
            C0DOI.LJFF(c328380CnJ.LIZIZ).LIZLLL("guessulike_api_duration");
        }
        C328920CoB c328920CoB = C328920CoB.LIZ;
        List<C332620Cu9> productList2 = gulDTO.getProductList();
        c328920CoB.getClass();
        Intrinsics.checkNotNullParameter(productList2, "productList");
        ArrayList<String> arrayList2 = C328920CoB.LIZIZ;
        int size = arrayList2.size();
        if (productList2.size() + size > 100) {
            List<String> listSubList = arrayList2.subList(0, size - productList2.size());
            Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
            arrayList2.removeAll(listSubList);
        }
        for (C332620Cu9 c332620Cu92 : productList2) {
            Integer numLJIIJJI = c332620Cu92.LJIIJJI();
            if (numLJIIJJI != null) {
                if (numLJIIJJI.intValue() == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("1_");
                    ItemCardLiveStruct itemCardLiveStructLIZIZ = c332620Cu92.LIZIZ();
                    if (itemCardLiveStructLIZIZ != null) {
                        roomId = itemCardLiveStructLIZIZ.getRoomId();
                    } else {
                        roomId = null;
                    }
                    sb.append(roomId);
                    C328920CoB.LIZIZ.add(StringBuilderCache.release(sb));
                } else if (numLJIIJJI.intValue() == 2) {
                    ItemCardProductStruct itemCardProductStructLJFF = c332620Cu92.LJFF();
                    if (itemCardProductStructLJFF != null) {
                        productId = itemCardProductStructLJFF.getProductId();
                    } else {
                        productId = null;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("2_");
                    sb2.append(productId);
                    C328920CoB.LIZIZ.add(StringBuilderCache.release(sb2));
                }
            }
        }
        C324970Cho.LIZ.getClass();
        C324970Cho.LIZIZ.clear();
        PromotionLogPbData logPb = gulDTO.getLogPb();
        if (logPb == null || (imprId = logPb.getImprId()) == null) {
            imprId = "";
        }
        List<C332620Cu9> productList3 = gulDTO.getProductList();
        if (productList3 == null || productList3.isEmpty()) {
            ECBusinessMonitor.INSTANCE.monitorApiResponseWithWrongField("/aweme/v2/commerce/favorite/feed/", imprId, "item_cards", "presence", null, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x020e  */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.ArrayList] */
    @Override // X.C0CU9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f20(com.bytedance.android.shopping.anchorv3.repository.dto.PromotionProductDetailResponse r26) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM.f20(com.bytedance.android.shopping.anchorv3.repository.dto.PromotionProductDetailResponse):void");
    }

    public final void Gl1(SkuRestoreState state, boolean z) {
        Intrinsics.checkNotNullParameter(state, "state");
        state.setSelectedSkuId(null);
        qm1(state, z);
    }

    public final void cm1(String refreshType, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        AnchorV4TrackerImpl anchorV4TrackerImpl = this.H0;
        if (anchorV4TrackerImpl != null) {
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("refresh_type", refreshType));
            if (map != null) {
                mapMutableMapOf.putAll(map);
            }
            anchorV4TrackerImpl.LIZLLL = mapMutableMapOf;
            anchorV4TrackerImpl.LIZ("pdp_refresh_pack", true, "", false, null);
        }
    }

    public static PromotionSubsidizedActivity nl1(PromotionSubsidizedActivity promotionSubsidizedActivity, SkuBaseInfoDataModel skuBaseInfoDataModel) {
        PriceElement discountPrice;
        Long minPrice;
        PriceInfo priceInfo;
        PriceInfo priceInfo2;
        if (skuBaseInfoDataModel != null && promotionSubsidizedActivity != null) {
            if (skuBaseInfoDataModel.getMarketPrice() != null) {
                discountPrice = skuBaseInfoDataModel.getEffectivePrice();
            } else {
                discountPrice = skuBaseInfoDataModel.getDiscountPrice();
            }
            PromotionSubsidizedActivity promotionSubsidizedActivity2 = new PromotionSubsidizedActivity();
            promotionSubsidizedActivity2.setType(promotionSubsidizedActivity.getType());
            promotionSubsidizedActivity2.setBeltBackground(promotionSubsidizedActivity.getBeltBackground());
            promotionSubsidizedActivity2.setLogoBackground(promotionSubsidizedActivity.getLogoBackground());
            Long maxPrice = null;
            if (discountPrice != null && (priceInfo2 = discountPrice.getPriceInfo()) != null) {
                minPrice = priceInfo2.getMinPrice();
            } else {
                minPrice = null;
            }
            promotionSubsidizedActivity2.setSellPrice(minPrice);
            promotionSubsidizedActivity2.setSellPriceDesc(promotionSubsidizedActivity.getSellPriceDesc());
            promotionSubsidizedActivity2.setMarketPriceDesc(promotionSubsidizedActivity.getMarketPriceDesc());
            promotionSubsidizedActivity2.setSubsidizedPriceDesc(promotionSubsidizedActivity.getSubsidizedPriceDesc());
            if (discountPrice != null && (priceInfo = discountPrice.getPriceInfo()) != null) {
                maxPrice = priceInfo.getMaxPrice();
            }
            promotionSubsidizedActivity2.setMaxSellPrice(maxPrice);
            promotionSubsidizedActivity2.setSellPriceIcon(promotionSubsidizedActivity.getSellPriceIcon());
            return promotionSubsidizedActivity2;
        }
        return promotionSubsidizedActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean El1(kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r9, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r10) {
        /*
            r8 = this;
            java.lang.String r0 = "popAction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "jumpAction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.bytedance.android.shopping.anchorv4.dto.Control r0 = r8.v
            r3 = 0
            if (r0 == 0) goto L42
            X.0Cn7 r7 = r0.getPopupWithClose()
            if (r7 == 0) goto L42
            java.lang.String r0 = r7.LIZJ()
            boolean r0 = com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt.isNotNullOrEmpty(r0)
            r2 = 1
            if (r0 != 0) goto L9a
            java.lang.String r0 = r7.LIZ()
            boolean r0 = com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt.isNotNullOrEmpty(r0)
            if (r0 != 0) goto L9a
            r6 = 0
        L2b:
            java.lang.String r5 = r7.LIZIZ()
            boolean r0 = com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt.isNotNullOrEmpty(r5)
            java.lang.String r1 = ""
            if (r0 == 0) goto L45
            com.bytedance.android.ec.sdk.helper.ECSPService r4 = com.bytedance.android.ec.sdk.helper.ECSPService.INSTANCE
            if (r5 != 0) goto L43
            r0 = r1
        L3c:
            int r0 = r4.getInt(r0, r3)
            if (r0 <= 0) goto L45
        L42:
            return r3
        L43:
            r0 = r5
            goto L3c
        L45:
            if (r6 == 0) goto L42
            boolean r0 = com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt.isNotNullOrEmpty(r5)
            if (r0 == 0) goto L75
            com.bytedance.android.ec.sdk.helper.ECSPService r4 = com.bytedance.android.ec.sdk.helper.ECSPService.INSTANCE
            if (r5 != 0) goto L73
            r0 = r1
        L52:
            int r0 = r4.getInt(r0, r3)
            int r0 = r0 + 1
            if (r5 != 0) goto L5b
            r5 = r1
        L5b:
            r4.setInt(r5, r0)
        L5e:
            java.lang.String r0 = r7.LIZJ()
            boolean r0 = com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L85
            java.lang.String r0 = r7.LIZJ()
            if (r0 == 0) goto L6f
            r1 = r0
        L6f:
            r9.invoke(r1)
            return r2
        L73:
            r0 = r5
            goto L52
        L75:
            X.0Cn3 r0 = r8.pl1()
            boolean r0 = r0.LJIIZILJ
            if (r0 == 0) goto L7e
            return r3
        L7e:
            X.0Cn3 r0 = r8.pl1()
            r0.LJIIZILJ = r2
            goto L5e
        L85:
            java.lang.String r0 = r7.LIZ()
            boolean r0 = com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L42
            java.lang.String r0 = r7.LIZ()
            if (r0 == 0) goto L96
            r1 = r0
        L96:
            r10.invoke(r1)
            return r2
        L9a:
            r6 = 1
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM.El1(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):boolean");
    }

    public final void Yk1(final PackResponseDTO packResponseDTO, final boolean z) {
        Control control;
        int statusCode;
        String statusMsg;
        PackParsedDTO parsedDTO;
        String statusMsg2 = null;
        if (packResponseDTO != null && (parsedDTO = packResponseDTO.getParsedDTO()) != null) {
            control = parsedDTO.getControl();
        } else {
            control = null;
        }
        this.v = control;
        Iterator<InterfaceC317730CQu> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().LJJJJJ();
        }
        if (packResponseDTO == null || packResponseDTO.getStatusCode() != 0) {
            if (ECExperiments.LJIIIZ()) {
                if (packResponseDTO != null && (statusMsg = packResponseDTO.getStatusMsg()) != null && statusMsg.length() > 0) {
                    ECHostUIService.INSTANCE.showToast(ECAppInfoService.INSTANCE.getCurrentActivity(), statusMsg, true, false);
                }
            } else {
                ECHostUIService eCHostUIService = ECHostUIService.INSTANCE;
                Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                if (packResponseDTO != null) {
                    statusMsg2 = packResponseDTO.getStatusMsg();
                }
                String strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f116154);
                Intrinsics.checkNotNullParameter(strLIZJ, "default");
                if (statusMsg2 == null) {
                    statusMsg2 = strLIZJ;
                }
                eCHostUIService.showToast(currentActivity, statusMsg2, true, false);
            }
            for (InterfaceC317730CQu interfaceC317730CQu : this.r) {
                if (packResponseDTO != null) {
                    statusCode = packResponseDTO.getStatusCode();
                } else {
                    statusCode = 0;
                }
                interfaceC317730CQu.LJJJJJL(statusCode);
            }
        }
        C0D3Q c0d3q = new C0D3Q() { // from class: X.0Cn1
            @Override // X.C0D3Q
            public final void LIZLLL() throws JSONException {
                boolean z2;
                Integer numValueOf;
                Integer numValueOf2;
                String promotionId;
                String productId;
                String productBizIdentifier;
                String channelId;
                Integer channelType;
                String authorId;
                String liveRoomId;
                String itemId;
                String creativeId;
                String cpsTrack;
                String cBizCombo;
                String buyinTrack;
                String requestAdditions;
                String sourcePage;
                String entranceInfo;
                String ecomSceneId;
                String footPrint;
                ShareMeta shareMeta;
                Object objCreateFailure;
                PackParsedDTO parsedDTO2;
                TopRightControlsMeta topRightControlsMeta;
                String entranceInfo2;
                ECAdLogExtra adLogExtra;
                PackResponseDTO packResponseDTO2;
                PackParsedDTO parsedDTO3;
                PageMeta pageMeta;
                CommonMeta commonMeta;
                List<SkuSpecInfo> skuSpecInfo;
                SkuRestoreState skuRestoreState;
                String[] selectSkuKeys;
                String[] selectSkuKeys2;
                PackParsedDTO parsedDTO4;
                PageMeta pageMeta2;
                CommonMeta commonMeta2;
                List<SkuSpecInfo> skuSpecInfo2;
                PackParsedDTO parsedDTO5;
                PageConfig pageConfig;
                AnchorV4VM anchorV4VM;
                String str;
                String promotionId2;
                String sourcePage2;
                String metaParam;
                Map<String, String> detailApiImagesConstraint;
                Boolean boolValueOf;
                String channelId2;
                Integer channelType2;
                String tagGuaranteeHeader;
                V4NativeParams nativeParams;
                AnchorV4VM anchorV4VM2;
                String str2;
                String productId2;
                String carrierSource;
                String sourceMethod;
                String string;
                String liveRoomId2;
                String itemId2;
                Map<String, String> storeRecommendApiImageConstraints;
                V4NativeParams nativeParams2;
                Object obj;
                FindSameGoodsStruct fullScreenFindSame;
                String sourcePage3;
                String productId3;
                String str3;
                String requestAdditions2;
                JSONObject jSONObjectLJIJI;
                Control control2 = this.LJ.v;
                if (control2 != null && control2.getSearchWordsControl()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String str4 = "";
                TopNavVO topNavVO = null;
                if (z2) {
                    AnchorV4VM anchorV4VM3 = this.LJ;
                    CommonMeta commonMetaBl1 = anchorV4VM3.bl1();
                    if (commonMetaBl1 == null || (requestAdditions2 = commonMetaBl1.getRequestAdditions()) == null || (jSONObjectLJIJI = C337620D5h.LJIJI(requestAdditions2)) == null || (sourcePage3 = jSONObjectLJIJI.optString("enter_from")) == null) {
                        CommonMeta commonMetaBl12 = anchorV4VM3.bl1();
                        if (commonMetaBl12 != null) {
                            sourcePage3 = commonMetaBl12.getSourcePage();
                        } else {
                            sourcePage3 = null;
                        }
                    }
                    String str5 = anchorV4VM3.c;
                    if (str5 != null) {
                        AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
                        CommonMeta commonMetaBl13 = anchorV4VM3.bl1();
                        if (commonMetaBl13 == null || (productId3 = commonMetaBl13.getProductId()) == null) {
                            productId3 = "";
                        }
                        if (sourcePage3 == null) {
                            sourcePage3 = "";
                        }
                        if (anchorV4VM3.hm1()) {
                            str3 = "90118";
                        } else {
                            str3 = "30030";
                        }
                        anchorV4DataManager.getClass();
                        final AnchorV4Repository anchorV4RepositoryLJII = AnchorV4DataManager.LJII(str5);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("related_channel_source", sourcePage3);
                        anchorV4RepositoryLJII.LJJIIJ().add(((AbstractFetcher) anchorV4RepositoryLJII.r.getValue()).request(new SearchSuggestRequestParams(str3, "search_product_detail", "search_product_detail", "search_product_detail", productId3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<SearchSuggestWordResponse, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchSearchWords$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(SearchSuggestWordResponse searchSuggestWordResponse) {
                                SearchSuggestWordResponse searchSuggestWordResponse2 = searchSuggestWordResponse;
                                AnchorV4Repository anchorV4Repository = anchorV4RepositoryLJII;
                                Intrinsics.checkNotNull(searchSuggestWordResponse2);
                                Iterator<T> it2 = anchorV4Repository.LJJIIJZLJL().iterator();
                                while (it2.hasNext()) {
                                    ((C0CU9) it2.next()).u61(searchSuggestWordResponse2);
                                }
                                return Unit.INSTANCE;
                            }
                        }, 27), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchSearchWords$2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                return Unit.INSTANCE;
                            }
                        }, 27)));
                    }
                }
                CommonMeta commonMetaBl14 = this.LJ.bl1();
                if (commonMetaBl14 != null && (fullScreenFindSame = commonMetaBl14.getFullScreenFindSame()) != null) {
                    this.LJ.gl1(fullScreenFindSame, FindSameSource.DIALOG);
                }
                if (!z) {
                    PackResponseDTO packResponseDTO3 = packResponseDTO;
                    if (packResponseDTO3 != null && packResponseDTO3.getFromCache()) {
                        return;
                    }
                    Control control3 = this.LJ.v;
                    if (control3 != null && control3.getShopRecommendsControl() && (str2 = (anchorV4VM2 = this.LJ).c) != null) {
                        AnchorV4DataManager anchorV4DataManager2 = AnchorV4DataManager.LIZ;
                        CommonMeta commonMetaBl15 = anchorV4VM2.bl1();
                        if (commonMetaBl15 == null || (productId2 = commonMetaBl15.getProductId()) == null) {
                            productId2 = "";
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        CommonMeta commonMetaBl16 = anchorV4VM2.bl1();
                        if (commonMetaBl16 == null || (carrierSource = commonMetaBl16.getCarrierSource()) == null) {
                            carrierSource = "";
                        }
                        sb.append(carrierSource);
                        sb.append('-');
                        CommonMeta commonMetaBl17 = anchorV4VM2.bl1();
                        if (commonMetaBl17 == null || (sourceMethod = commonMetaBl17.getSourceMethod()) == null) {
                            sourceMethod = "";
                        }
                        sb.append(sourceMethod);
                        String source = StringBuilderCache.release(sb);
                        LinkedTreeMap<String, Object> linkedTreeMapIm1 = anchorV4VM2.im1();
                        if (linkedTreeMapIm1 == null || (obj = linkedTreeMapIm1.get("ecom_group_type")) == null || (string = obj.toString()) == null) {
                            string = "";
                        }
                        CommonMeta commonMetaBl18 = anchorV4VM2.bl1();
                        if (commonMetaBl18 == null || (liveRoomId2 = commonMetaBl18.getLiveRoomId()) == null) {
                            liveRoomId2 = "";
                        }
                        CommonMeta commonMetaBl19 = anchorV4VM2.bl1();
                        if (commonMetaBl19 == null || (itemId2 = commonMetaBl19.getItemId()) == null) {
                            itemId2 = "";
                        }
                        AnchorV4Param anchorV4Param = anchorV4VM2.e;
                        if (anchorV4Param != null && (nativeParams2 = anchorV4Param.getNativeParams()) != null) {
                            storeRecommendApiImageConstraints = nativeParams2.getStoreRecommendApiImageConstraints();
                        } else {
                            storeRecommendApiImageConstraints = null;
                        }
                        anchorV4DataManager2.getClass();
                        Intrinsics.checkNotNullParameter(source, "source");
                        final AnchorV4Repository anchorV4RepositoryLJII2 = AnchorV4DataManager.LJII(str2);
                        anchorV4RepositoryLJII2.LJJIIJ().add(((AbstractFetcher) anchorV4RepositoryLJII2.q.getValue()).request(new C328060Cmn(productId2, source, string, liveRoomId2, itemId2, storeRecommendApiImageConstraints)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<PromotionRecommendResponse, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchShopRecommends$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(PromotionRecommendResponse promotionRecommendResponse) {
                                PromotionRecommendResponse promotionRecommendResponse2 = promotionRecommendResponse;
                                AnchorV4Repository anchorV4Repository = anchorV4RepositoryLJII2;
                                Intrinsics.checkNotNull(promotionRecommendResponse2);
                                Iterator<T> it2 = anchorV4Repository.LJJIIJZLJL().iterator();
                                while (it2.hasNext()) {
                                    ((C0CU9) it2.next()).W20(promotionRecommendResponse2);
                                }
                                return Unit.INSTANCE;
                            }
                        }, 27), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchShopRecommends$2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                return Unit.INSTANCE;
                            }
                        }, 27)));
                    }
                    Control control4 = this.LJ.v;
                    if (control4 != null && control4.getDetailControl() && (str = (anchorV4VM = this.LJ).c) != null) {
                        AnchorV4DataManager anchorV4DataManager3 = AnchorV4DataManager.LIZ;
                        CommonMeta commonMetaBl110 = anchorV4VM.bl1();
                        if (commonMetaBl110 == null || (promotionId2 = commonMetaBl110.getPromotionId()) == null) {
                            promotionId2 = "";
                        }
                        CommonMeta commonMetaBl111 = anchorV4VM.bl1();
                        if (commonMetaBl111 != null) {
                            sourcePage2 = commonMetaBl111.getSourcePage();
                        } else {
                            sourcePage2 = null;
                        }
                        CommonMeta commonMetaBl112 = anchorV4VM.bl1();
                        if (commonMetaBl112 != null) {
                            metaParam = commonMetaBl112.getMetaParam();
                        } else {
                            metaParam = null;
                        }
                        String strLJIIIZ = C337620D5h.LJIIIZ(metaParam);
                        AnchorV4Param anchorV4Param2 = anchorV4VM.e;
                        if (anchorV4Param2 != null && (nativeParams = anchorV4Param2.getNativeParams()) != null) {
                            detailApiImagesConstraint = nativeParams.getDetailApiImagesConstraint();
                        } else {
                            detailApiImagesConstraint = null;
                        }
                        CommonMeta commonMetaBl113 = anchorV4VM.bl1();
                        if (commonMetaBl113 != null && (tagGuaranteeHeader = commonMetaBl113.getTagGuaranteeHeader()) != null) {
                            str4 = tagGuaranteeHeader;
                        }
                        CommonMeta commonMetaBl114 = anchorV4VM.bl1();
                        if (commonMetaBl114 != null) {
                            boolValueOf = Boolean.valueOf(commonMetaBl114.getEnablePDPOptimize());
                        } else {
                            boolValueOf = null;
                        }
                        boolean zLJIIIIZZ = C337620D5h.LJIIIIZZ(boolValueOf);
                        CommonMeta commonMetaBl115 = anchorV4VM.bl1();
                        if (commonMetaBl115 != null) {
                            channelId2 = commonMetaBl115.getChannelId();
                        } else {
                            channelId2 = null;
                        }
                        CommonMeta commonMetaBl116 = anchorV4VM.bl1();
                        if (commonMetaBl116 != null) {
                            channelType2 = commonMetaBl116.getChannelType();
                        } else {
                            channelType2 = null;
                        }
                        anchorV4DataManager3.getClass();
                        final AnchorV4Repository anchorV4RepositoryLJII3 = AnchorV4DataManager.LJII(str);
                        CompositeDisposable compositeDisposableLJJIIJ = anchorV4RepositoryLJII3.LJJIIJ();
                        AbstractFetcher abstractFetcher = (AbstractFetcher) anchorV4RepositoryLJII3.p.getValue();
                        Device.LIZ.getClass();
                        compositeDisposableLJJIIJ.add(abstractFetcher.request(new ProductDetailRequestParam(promotionId2, sourcePage2, strLJIIIZ, detailApiImagesConstraint, str4, zLJIIIIZZ ? 1 : 0, Device.LIZ() ? 1 : 0, channelId2, channelType2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<PromotionProductDetailResponse, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchDetail$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(PromotionProductDetailResponse promotionProductDetailResponse) {
                                PromotionProductDetailResponse promotionProductDetailResponse2 = promotionProductDetailResponse;
                                AnchorV4Repository anchorV4Repository = anchorV4RepositoryLJII3;
                                Intrinsics.checkNotNull(promotionProductDetailResponse2);
                                Iterator<T> it2 = anchorV4Repository.LJJIIJZLJL().iterator();
                                while (it2.hasNext()) {
                                    ((C0CU9) it2.next()).f20(promotionProductDetailResponse2);
                                }
                                return Unit.INSTANCE;
                            }
                        }, 27), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchDetail$2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                return Unit.INSTANCE;
                            }
                        }, 27)));
                    }
                    PackResponseDTO packResponseDTO4 = packResponseDTO;
                    if (packResponseDTO4 != null && (parsedDTO5 = packResponseDTO4.getParsedDTO()) != null && (pageConfig = parsedDTO5.getPageConfig()) != null && pageConfig.getCollapseDetail()) {
                        this.LJ.hl1();
                    }
                    PackResponseDTO packResponseDTO5 = packResponseDTO;
                    if (packResponseDTO5 != null && (parsedDTO4 = packResponseDTO5.getParsedDTO()) != null && (pageMeta2 = parsedDTO4.getPageMeta()) != null && (commonMeta2 = pageMeta2.getCommonMeta()) != null && (skuSpecInfo2 = commonMeta2.getSkuSpecInfo()) != null) {
                        numValueOf = Integer.valueOf(skuSpecInfo2.size());
                    } else {
                        numValueOf = null;
                    }
                    SkuRestoreState skuRestoreState2 = this.LJ.k;
                    if (skuRestoreState2 != null && (selectSkuKeys2 = skuRestoreState2.getSelectSkuKeys()) != null) {
                        numValueOf2 = Integer.valueOf(selectSkuKeys2.length);
                    } else {
                        numValueOf2 = null;
                    }
                    if (Intrinsics.areEqual(numValueOf, numValueOf2) && ECSettingKeys.getEC_FIX_SKU_DEFAULT_SWITCH() && (packResponseDTO2 = packResponseDTO) != null && (parsedDTO3 = packResponseDTO2.getParsedDTO()) != null && (pageMeta = parsedDTO3.getPageMeta()) != null && (commonMeta = pageMeta.getCommonMeta()) != null && (skuSpecInfo = commonMeta.getSkuSpecInfo()) != null) {
                        AnchorV4VM anchorV4VM4 = this.LJ;
                        int i = 0;
                        for (Object obj2 : skuSpecInfo) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            SkuSpecInfo skuSpecInfo3 = (SkuSpecInfo) obj2;
                            if (AnchorV3ParamKt.isNotNullOrEmpty(skuSpecInfo3.getSelectSpecId()) && (skuRestoreState = anchorV4VM4.k) != null && (selectSkuKeys = skuRestoreState.getSelectSkuKeys()) != null) {
                                selectSkuKeys[i] = skuSpecInfo3.getSelectSpecId();
                            }
                            i = i2;
                        }
                    }
                    AnchorV4DataManager.LIZ.getClass();
                    ((ArrayList) AnchorV4DataManager.LIZIZ.getAllActual()).size();
                    AnchorV4VM anchorV4VM5 = this.LJ;
                    anchorV4VM5.getClass();
                    C317850CRg c317850CRg = C317850CRg.LIZ;
                    CommonMeta commonMetaBl117 = anchorV4VM5.bl1();
                    if (commonMetaBl117 != null) {
                        promotionId = commonMetaBl117.getPromotionId();
                    } else {
                        promotionId = null;
                    }
                    CommonMeta commonMetaBl118 = anchorV4VM5.bl1();
                    if (commonMetaBl118 != null) {
                        productId = commonMetaBl118.getProductId();
                    } else {
                        productId = null;
                    }
                    CommonMeta commonMetaBl119 = anchorV4VM5.bl1();
                    if (commonMetaBl119 != null) {
                        productBizIdentifier = commonMetaBl119.getProductBizIdentifier();
                    } else {
                        productBizIdentifier = null;
                    }
                    CommonMeta commonMetaBl120 = anchorV4VM5.bl1();
                    if (commonMetaBl120 != null) {
                        channelId = commonMetaBl120.getChannelId();
                    } else {
                        channelId = null;
                    }
                    CommonMeta commonMetaBl121 = anchorV4VM5.bl1();
                    if (commonMetaBl121 != null) {
                        channelType = commonMetaBl121.getChannelType();
                    } else {
                        channelType = null;
                    }
                    CommonMeta commonMetaBl122 = anchorV4VM5.bl1();
                    if (commonMetaBl122 != null) {
                        authorId = commonMetaBl122.getAuthorId();
                    } else {
                        authorId = null;
                    }
                    CommonMeta commonMetaBl123 = anchorV4VM5.bl1();
                    if (commonMetaBl123 != null) {
                        liveRoomId = commonMetaBl123.getLiveRoomId();
                    } else {
                        liveRoomId = null;
                    }
                    CommonMeta commonMetaBl124 = anchorV4VM5.bl1();
                    if (commonMetaBl124 != null) {
                        itemId = commonMetaBl124.getItemId();
                    } else {
                        itemId = null;
                    }
                    CommonMeta commonMetaBl125 = anchorV4VM5.bl1();
                    if (commonMetaBl125 != null && (adLogExtra = commonMetaBl125.getAdLogExtra()) != null) {
                        creativeId = adLogExtra.getCreativeId();
                    } else {
                        creativeId = null;
                    }
                    String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(creativeId);
                    if (strTakeIfNotEmpty == null) {
                        CommonMeta commonMetaBl126 = anchorV4VM5.bl1();
                        if (commonMetaBl126 != null) {
                            entranceInfo2 = commonMetaBl126.getEntranceInfo();
                        } else {
                            entranceInfo2 = null;
                        }
                        JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI(entranceInfo2);
                        if (jSONObjectLJIJI2 != null) {
                            strTakeIfNotEmpty = jSONObjectLJIJI2.optString("creative_id");
                        } else {
                            strTakeIfNotEmpty = null;
                        }
                    }
                    CommonMeta commonMetaBl127 = anchorV4VM5.bl1();
                    if (commonMetaBl127 != null) {
                        cpsTrack = commonMetaBl127.getCpsTrack();
                    } else {
                        cpsTrack = null;
                    }
                    CommonMeta commonMetaBl128 = anchorV4VM5.bl1();
                    if (commonMetaBl128 != null) {
                        cBizCombo = commonMetaBl128.getCBizCombo();
                    } else {
                        cBizCombo = null;
                    }
                    CommonMeta commonMetaBl129 = anchorV4VM5.bl1();
                    if (commonMetaBl129 != null) {
                        buyinTrack = commonMetaBl129.getBuyinTrack();
                    } else {
                        buyinTrack = null;
                    }
                    CommonMeta commonMetaBl130 = anchorV4VM5.bl1();
                    if (commonMetaBl130 != null) {
                        requestAdditions = commonMetaBl130.getRequestAdditions();
                    } else {
                        requestAdditions = null;
                    }
                    JSONObject jSONObjectLJIJI3 = C337620D5h.LJIJI(requestAdditions);
                    if (jSONObjectLJIJI3 == null || (sourcePage = jSONObjectLJIJI3.optString("enter_from")) == null) {
                        CommonMeta commonMetaBl131 = anchorV4VM5.bl1();
                        if (commonMetaBl131 != null) {
                            sourcePage = commonMetaBl131.getSourcePage();
                        } else {
                            sourcePage = null;
                        }
                    }
                    CommonMeta commonMetaBl132 = anchorV4VM5.bl1();
                    if (commonMetaBl132 != null) {
                        entranceInfo = commonMetaBl132.getEntranceInfo();
                    } else {
                        entranceInfo = null;
                    }
                    CommonMeta commonMetaBl133 = anchorV4VM5.bl1();
                    if (commonMetaBl133 != null) {
                        ecomSceneId = commonMetaBl133.getEcomSceneId();
                    } else {
                        ecomSceneId = null;
                    }
                    CommonMeta commonMetaBl134 = anchorV4VM5.bl1();
                    if (commonMetaBl134 != null) {
                        footPrint = commonMetaBl134.getFootPrint();
                    } else {
                        footPrint = null;
                    }
                    c317850CRg.getClass();
                    UserBehavior userBehavior = new UserBehavior();
                    String currentUserId = ECUserService.INSTANCE.getCurrentUserId();
                    ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                    userBehavior.LIZIZ(new C0D2G(currentUserId, eCAppInfoService.getAppId(), eCAppInfoService.getECAppHostId(), promotionId, productId, productBizIdentifier, channelId, channelType));
                    userBehavior.LIZJ(new C0D2K(authorId, liveRoomId, itemId, strTakeIfNotEmpty, cpsTrack, cBizCombo, buyinTrack, sourcePage, entranceInfo, ecomSceneId, footPrint));
                    userBehavior.LIZ();
                    String str6 = this.LJ.c;
                    if (str6 != null) {
                        AnchorV4Repository anchorV4RepositoryLJII4 = AnchorV4DataManager.LJII(str6);
                        anchorV4RepositoryLJII4.LJJIIJ().add(((AbstractFetcher) anchorV4RepositoryLJII4.f7047t.getValue()).request(Unit.INSTANCE).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7(new Function1<GULFeedbackResponseDTO, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchGULFeedback$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(GULFeedbackResponseDTO gULFeedbackResponseDTO) {
                                GULFeedbackResponseDTO gulFeedbackData = gULFeedbackResponseDTO;
                                C324970Cho c324970Cho = C324970Cho.LIZ;
                                Intrinsics.checkNotNull(gulFeedbackData);
                                c324970Cho.getClass();
                                Intrinsics.checkNotNullParameter(gulFeedbackData, "gulFeedbackData");
                                C324970Cho.LIZLLL = gulFeedbackData;
                                return Unit.INSTANCE;
                            }
                        }, 27), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchGULFeedback$2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                Throwable th2 = th;
                                Intrinsics.checkNotNull(th2);
                                ECExceptionMonitor.ensureNotReachHere(th2);
                                return Unit.INSTANCE;
                            }
                        }, 27)));
                    }
                    PackResponseDTO packResponseDTO6 = packResponseDTO;
                    if (packResponseDTO6 != null && packResponseDTO6.isTraxex()) {
                        this.LJ.c = AnchorV4DataManager.LJ;
                    }
                    AnchorV4VM anchorV4VM6 = this.LJ;
                    TopRightControlsVO topRightControlsVO = anchorV4VM6.I;
                    if (topRightControlsVO != null && (topRightControlsMeta = topRightControlsVO.getTopRightControlsMeta()) != null) {
                        shareMeta = topRightControlsMeta.getShareMeta();
                    } else {
                        shareMeta = null;
                    }
                    PackResponseDTO packResponseDTO7 = packResponseDTO;
                    if (packResponseDTO7 != null && (parsedDTO2 = packResponseDTO7.getParsedDTO()) != null) {
                        topNavVO = parsedDTO2.getTopNavVO();
                    }
                    try {
                        if (ECSettingKeys.getECOM_PDP_SHARE_BUTTON_TOUCH_POINT_COUNT()) {
                            String str7 = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(new Date(System.currentTimeMillis()));
                            ECSPService eCSPService = ECSPService.INSTANCE;
                            Intrinsics.checkNotNull(str7);
                            if (!Intrinsics.areEqual(eCSPService.getString("share_button_bubble_date", str7), str7)) {
                                eCSPService.setInt("share_button_bubble_times", 0);
                            }
                            if ((shareMeta != null && Intrinsics.areEqual(shareMeta.getDisplayShareTouchPoint(), Boolean.TRUE)) || (topNavVO != null && Intrinsics.areEqual(topNavVO.isDisplayShareTouchPoint(), Boolean.TRUE))) {
                                Integer numValueOf3 = Integer.valueOf(anchorV4VM6.pl1().LIZLLL);
                                if (numValueOf3.intValue() == 0) {
                                    numValueOf3.intValue();
                                    eCSPService.setInt("share_button_bubble_times", eCSPService.getInt("share_button_bubble_times", 0) + 1);
                                }
                            }
                            eCSPService.putString("share_button_bubble_date", str7);
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vm.anc9", "prshbut", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl == null) {
                        return;
                    }
                    ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        };
        if (C337140D3l.LIZJ()) {
            PdpTaskManager pdpTaskManager = this.P2;
            TransmitHandler transmitHandler = PdpTaskManager.LJIIJ;
            pdpTaskManager.LJII(c0d3q, false);
        } else {
            c0d3q.LIZIZ();
        }
        PdpTaskManager pdpTaskManager2 = this.P2;
        C0D3Q c0d3q2 = new C0D3Q() { // from class: X.0ClJ
            @Override // X.C0D3Q
            public final void LIZLLL() throws JSONException {
                boolean z2 = ECCoordinatorRecyclerView.f7076t;
                if (ECCoordinatorRecyclerView.f7076t) {
                    boolean z3 = C334320Cwt.LIZ;
                    if (C334320Cwt.LIZLLL) {
                        this.LJ.hl1();
                    }
                }
            }

            {
                super(3);
            }
        };
        TransmitHandler transmitHandler2 = PdpTaskManager.LJIIJ;
        pdpTaskManager2.LJII(c0d3q2, false);
    }

    public final void gl1(InterfaceC326920Ckx req, final FindSameSource source) {
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(source, "source");
        String str = this.c;
        if (str != null) {
            AnchorV4DataManager.LIZ.getClass();
            final AnchorV4Repository anchorV4RepositoryLJII = AnchorV4DataManager.LJII(str);
            int typeInt = req.getTypeInt();
            if (typeInt != 0) {
                if (typeInt == 1) {
                    anchorV4RepositoryLJII.LJJIIJ().add(((AbstractFetcher) anchorV4RepositoryLJII.n.getValue()).request(req).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<PicSearchGoodsResponseWrapperDTO, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchFindSameGoods$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(PicSearchGoodsResponseWrapperDTO picSearchGoodsResponseWrapperDTO) {
                            PicSearchGoodsResponseWrapperDTO picSearchGoodsResponseWrapperDTO2 = picSearchGoodsResponseWrapperDTO;
                            picSearchGoodsResponseWrapperDTO2.setSource(source);
                            AnchorV4Repository anchorV4Repository = anchorV4RepositoryLJII;
                            Intrinsics.checkNotNull(picSearchGoodsResponseWrapperDTO2);
                            Iterator<T> it = anchorV4Repository.LJJIIJZLJL().iterator();
                            while (it.hasNext()) {
                                ((C0CU9) it.next()).Nw(picSearchGoodsResponseWrapperDTO2);
                            }
                            return Unit.INSTANCE;
                        }
                    }, 27), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchFindSameGoods$4
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            Throwable th2 = th;
                            Intrinsics.checkNotNull(th2);
                            ECExceptionMonitor.ensureNotReachHere(th2);
                            return Unit.INSTANCE;
                        }
                    }, 27)));
                    return;
                }
                return;
            }
            anchorV4RepositoryLJII.LJJIIJ().add(((AbstractFetcher) anchorV4RepositoryLJII.f7046m.getValue()).request(req).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<IFindSameGoodsResponseWrapperDTO, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchFindSameGoods$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IFindSameGoodsResponseWrapperDTO iFindSameGoodsResponseWrapperDTO) {
                    IFindSameGoodsResponseWrapperDTO iFindSameGoodsResponseWrapperDTO2 = iFindSameGoodsResponseWrapperDTO;
                    iFindSameGoodsResponseWrapperDTO2.setSource(source);
                    AnchorV4Repository anchorV4Repository = anchorV4RepositoryLJII;
                    Intrinsics.checkNotNull(iFindSameGoodsResponseWrapperDTO2);
                    Iterator<T> it = anchorV4Repository.LJJIIJZLJL().iterator();
                    while (it.hasNext()) {
                        ((C0CU9) it.next()).Nw(iFindSameGoodsResponseWrapperDTO2);
                    }
                    return Unit.INSTANCE;
                }
            }, 27), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$fetchFindSameGoods$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    Intrinsics.checkNotNull(th2);
                    ECExceptionMonitor.ensureNotReachHere(th2);
                    return Unit.INSTANCE;
                }
            }, 27)));
        }
    }

    public final void qm1(SkuRestoreState state, boolean z) {
        String forbidSkuSwitch;
        String str;
        CommonMeta commonMetaBl1;
        List<SkuSpecInfo> skuSpecInfo;
        CommonMeta commonMetaBl12;
        List<SkuSpecInfo> skuSpecInfo2;
        Intrinsics.checkNotNullParameter(state, "state");
        boolean z2 = false;
        if (this.k == null && (commonMetaBl1 = bl1()) != null && (skuSpecInfo = commonMetaBl1.getSkuSpecInfo()) != null && skuSpecInfo.size() == state.getSelectSkuKeys().length && ECSettingKeys.getEC_FIX_SKU_DEFAULT_SWITCH() && (commonMetaBl12 = bl1()) != null && (skuSpecInfo2 = commonMetaBl12.getSkuSpecInfo()) != null) {
            int i = 0;
            for (Object obj : skuSpecInfo2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                SkuSpecInfo skuSpecInfo3 = (SkuSpecInfo) obj;
                if (AnchorV3ParamKt.isNotNullOrEmpty(skuSpecInfo3.getSelectSpecId())) {
                    state.getSelectSkuKeys()[i] = skuSpecInfo3.getSelectSpecId();
                    pl1().LJIJ = state.joinedKey();
                }
                i = i2;
            }
        }
        this.k = state;
        String strJoinedKey = state.joinedKey();
        if (Intrinsics.areEqual(pl1().LJIJ, strJoinedKey) || (pl1().LJIJ == null && Intrinsics.areEqual(strJoinedKey, "") && ECSettingKeys.getEC_FIX_SKU_DEFAULT_SWITCH())) {
            z2 = true;
        }
        pl1().LJIJ = strJoinedKey;
        if (!z2) {
            CommonMeta commonMetaBl13 = bl1();
            if (commonMetaBl13 != null) {
                forbidSkuSwitch = commonMetaBl13.getForbidSkuSwitch();
            } else {
                forbidSkuSwitch = null;
            }
            if (!Intrinsics.areEqual(forbidSkuSwitch, ProfileManager.VERSION) && ((Boolean) this.W.getValue()).booleanValue() && z) {
                if (ECExperiments.LJJIJIL()) {
                    str = "sku_select_finish";
                } else {
                    str = "sku_select";
                }
                cm1(str, null);
                Zl1(true);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ca, code lost:
    
        com.bytedance.android.shopping.anchorv4.helper.JisooManager.LIZIZ.addFirst(new X.C328370CnI(r3));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ol1(android.content.Context r13, android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM.Ol1(android.content.Context, android.os.Bundle):void");
    }

    @Deprecated(message = "后续删除")
    public final List<ISlcAdapterItem> dl1(PackResponseDTO packDTO, boolean z) {
        List<ISlice> components;
        List<ISlice> listFilterNotNull;
        String containerType;
        AnchorV4HeadV2VO headerV2;
        Intrinsics.checkNotNullParameter(packDTO, "packDTO");
        ArrayList arrayList = new ArrayList();
        PackParsedDTO parsedDTO = packDTO.getParsedDTO();
        if (parsedDTO != null && (headerV2 = parsedDTO.getHeaderV2()) != null) {
            arrayList.add(headerV2);
        }
        PackParsedDTO parsedDTO2 = packDTO.getParsedDTO();
        if (parsedDTO2 != null && (components = parsedDTO2.getComponents()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(components)) != null) {
            for (ISlice iSlice : listFilterNotNull) {
                if (iSlice instanceof ComponentDTO) {
                    ComponentDTO componentDTO = (ComponentDTO) iSlice;
                    String componentId = componentDTO.getComponentId();
                    ComponentIDs componentIDs = ComponentIDs.HEAD_SLIDES;
                    if (Intrinsics.areEqual(componentId, componentIDs.getId())) {
                        AnchorV4HeadVO.Companion.getClass();
                        AnchorV4HeadVO anchorV4HeadVOLIZ = C320510Cac.LIZ(componentDTO);
                        if (anchorV4HeadVOLIZ != null) {
                            this.N.put(componentIDs.getId(), anchorV4HeadVOLIZ);
                            arrayList.add(anchorV4HeadVOLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.RECEIVING_NOTICE.getId())) {
                        C0CWH.e.getClass();
                        C0CWH c0cwhLIZ = C320490Caa.LIZ(componentDTO);
                        if (c0cwhLIZ != null) {
                            arrayList.add(c0cwhLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.BASE_INFO.getId())) {
                        C0CWW.f.getClass();
                        C0CWW c0cwwLIZ = C320450CaW.LIZ(componentDTO, z);
                        if (c0cwwLIZ != null) {
                            arrayList.add(c0cwwLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.LOGISTICS_AND_COUPON.getId())) {
                        C0CWO.e.getClass();
                        C0CWO c0cwoLIZ = C320480CaZ.LIZ(componentDTO);
                        if (c0cwoLIZ != null) {
                            arrayList.add(c0cwoLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.CAR_ADDRESS.getId())) {
                        C0CWM.e.getClass();
                        C0CWM c0cwmLIZ = C320440CaV.LIZ(componentDTO);
                        if (c0cwmLIZ != null) {
                            arrayList.add(c0cwmLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.COMMENTS.getId())) {
                        C319100CWb.e.getClass();
                        C319100CWb c319100CWbLIZIZ = C320560Cah.LIZIZ(componentDTO);
                        if (c319100CWbLIZIZ != null) {
                            arrayList.add(c319100CWbLIZIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.SHOP_AND_STORE.getId())) {
                        C319280CWt.f.getClass();
                        C319280CWt c319280CWtLIZ = C320540Caf.LIZ(componentDTO);
                        if (c319280CWtLIZ != null) {
                            arrayList.add(c319280CWtLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.AUCTION_FLOW.getId())) {
                        C0CWJ.e.getClass();
                        C0CWJ c0cwjLIZ = C320470CaY.LIZ(componentDTO);
                        if (c0cwjLIZ != null) {
                            arrayList.add(c0cwjLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.OFFER_RECORDS.getId())) {
                        C0CWI.e.getClass();
                        C0CWI c0cwiLIZ = C320460CaX.LIZ(componentDTO);
                        if (c0cwiLIZ != null) {
                            arrayList.add(c0cwiLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.SHOP_COUPONS.getId())) {
                        C0CZY.g.getClass();
                        arrayList.add(C326320Cjz.LIZ(componentDTO));
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.EP_COURSES.getId())) {
                        C0CZY.g.getClass();
                        arrayList.add(C326320Cjz.LIZ(componentDTO));
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.EP_REGISTER.getId())) {
                        C0CZY.g.getClass();
                        arrayList.add(C326320Cjz.LIZ(componentDTO));
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.EP_TEACHER.getId())) {
                        C0CZY.g.getClass();
                        arrayList.add(C326320Cjz.LIZ(componentDTO));
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.SHOP_CONFIGURED_GOODS.getId())) {
                        C0CZY.g.getClass();
                        arrayList.add(C326320Cjz.LIZ(componentDTO));
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.DELETED_PRODUCT_TIP.getId())) {
                        C0CWK.d.getClass();
                        C0CWK c0cwkLIZ = C320520Cad.LIZ(componentDTO);
                        if (c0cwkLIZ != null) {
                            arrayList.add(c0cwkLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.KOL_EVALUATION.getId())) {
                        C0CWL.e.getClass();
                        C0CWL c0cwlLIZ = C320500Cab.LIZ(componentDTO);
                        if (c0cwlLIZ != null) {
                            arrayList.add(c0cwlLIZ);
                        }
                    } else if (Intrinsics.areEqual(componentId, ComponentIDs.COMBINE.getId())) {
                        C0CWZ c0cwzLIZ = C320550Cag.LIZ(componentDTO);
                        if (c0cwzLIZ != null) {
                            arrayList.add(c0cwzLIZ);
                        }
                    } else {
                        UI ui = componentDTO.getUi();
                        String containerType2 = null;
                        if (ui != null) {
                            containerType = ui.getContainerType();
                        } else {
                            containerType = null;
                        }
                        if (Intrinsics.areEqual(containerType, "lynx")) {
                            C0CZY.g.getClass();
                            arrayList.add(C326320Cjz.LIZ(componentDTO));
                        }
                        UI ui2 = componentDTO.getUi();
                        if (ui2 != null) {
                            containerType2 = ui2.getContainerType();
                        }
                        if (Intrinsics.areEqual(containerType2, "lynx-air")) {
                            C0CZX.g.getClass();
                            arrayList.add(C326330Ck0.LIZ(componentDTO));
                        }
                    }
                } else {
                    arrayList.add(iSlice);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v46, types: [T, java.util.List] */
    @Override // X.C0CU9
    public final void Up0(final PackResponseDTO packDTO, boolean z) throws JSONException, NoSuchFieldException, NoSuchMethodException, Resources.NotFoundException, SecurityException {
        boolean z2;
        boolean z3;
        boolean z4;
        Boolean boolValueOf;
        final boolean z5;
        ComponentDTO playBackFloatEntry;
        AnchorV4HeadV2VO headerV2;
        PageConfig pageConfig;
        V4NativeParams nativeParams;
        String imprId;
        boolean z6;
        boolean z7;
        boolean z8;
        final PageMeta pageMeta;
        C328320CnD c328320CnD;
        Boolean boolValueOf2;
        ComponentDTO bottomButton;
        V4NativeParams nativeParams2;
        boolean zLJ;
        ComponentDTO topRightControls;
        List<String> collapseIgnoreList;
        PageConfig pageConfig2;
        PageConfig pageConfig3;
        String imprId2;
        C328640Cnj c328640Cnj;
        InterfaceC333710Cvu interfaceC333710Cvu;
        boolean z9;
        boolean z10;
        String imprId3;
        boolean z11;
        final PageMeta pageMeta2;
        C328320CnD c328320CnD2;
        PackParsedDTO parsedDTO;
        PageMeta pageMeta3;
        CommonMeta commonMeta;
        ActivityVO activityInfo;
        ActivityTime activityTime;
        PdContext pdContext;
        SlcContext slcContext;
        BasePdpMessageOptWorker basePdpMessageOptWorker;
        String productId;
        AnchorV4HeadV2VO headerV22;
        AnchorV4HeadV2VO headerV23;
        boolean zBooleanValue;
        PageMeta pageMeta4;
        CommonMeta commonMeta2;
        Boolean hasGirdle;
        PageMeta pageMeta5;
        CommonMeta commonMeta3;
        Intrinsics.checkNotNullParameter(packDTO, "packDTO");
        if (PdpPreloadController.LJ) {
            final AnchorV4VM anchorV4VM = this;
            anchorV4VM.pl1().LJJIIJ = true;
            InterfaceC328340CnF interfaceC328340CnF = anchorV4VM.T2.LIZ;
            if (interfaceC328340CnF != null) {
                interfaceC328340CnF.LIZIZ();
            }
            C334970Cxw c334970CxwLIZ = C328290CnA.LIZ(anchorV4VM);
            PageMeta pageMeta6 = null;
            String str = "";
            if (c334970CxwLIZ != null && !c334970CxwLIZ.LJI) {
                c334970CxwLIZ.LJI = true;
                c334970CxwLIZ.LIZJ.LIZ = packDTO.getFromCache();
                C335000Cxz c335000Cxz = c334970CxwLIZ.LIZJ;
                PackParsedDTO parsedDTO2 = packDTO.getParsedDTO();
                if (parsedDTO2 == null || (pageMeta5 = parsedDTO2.getPageMeta()) == null || (commonMeta3 = pageMeta5.getCommonMeta()) == null || (productId = commonMeta3.getProductId()) == null) {
                    productId = "";
                }
                c335000Cxz.LJIILIIL = productId;
                C331190Crq c331190Crq = c334970CxwLIZ.LIZLLL;
                PackParsedDTO parsedDTO3 = packDTO.getParsedDTO();
                C332130CtM c332130CtM = c331190Crq.LIZJ;
                if (parsedDTO3 != null) {
                    headerV22 = parsedDTO3.getHeaderV2();
                } else {
                    headerV22 = null;
                }
                c332130CtM.LJFF = C331190Crq.LIZJ(headerV22);
                C332130CtM c332130CtM2 = c331190Crq.LIZJ;
                if (parsedDTO3 != null) {
                    headerV23 = parsedDTO3.getHeaderV2();
                } else {
                    headerV23 = null;
                }
                c332130CtM2.LJI = C331190Crq.LIZLLL(headerV23);
                C332130CtM c332130CtM3 = c331190Crq.LIZJ;
                if (parsedDTO3 != null && (pageMeta4 = parsedDTO3.getPageMeta()) != null && (commonMeta2 = pageMeta4.getCommonMeta()) != null && (hasGirdle = commonMeta2.getHasGirdle()) != null) {
                    zBooleanValue = hasGirdle.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                c332130CtM3.LJII = zBooleanValue;
                c331190Crq.LIZJ.LJIIJJI = parsedDTO3;
            }
            boolean z12 = PdpMessageOpt.LIZ;
            String str2 = anchorV4VM.c;
            boolean fromCache = packDTO.getFromCache();
            if (Intrinsics.areEqual(str2, PdpMessageOpt.LIZJ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call onGetPack isCache=");
                sb.append(fromCache);
                PdpMessageOpt.LIZLLL(StringBuilderCache.release(sb));
                if (fromCache && !PdpMessageOpt.LIZIZ.LJFF() && (basePdpMessageOptWorker = PdpMessageOpt.LIZLLL) != null) {
                    basePdpMessageOptWorker.LJIIIIZZ();
                }
            }
            anchorV4VM.jl1().LIZJ = packDTO.getFromCache();
            anchorV4VM.x1 = packDTO.getFromCache();
            ((ArrayList) anchorV4VM.f7052J).clear();
            anchorV4VM.il1().stopCountDown();
            if (!packDTO.getFromCache() && ECSettingKeys.getIESEC_PDP_UPDATE_SERVER_TIME() && (parsedDTO = packDTO.getParsedDTO()) != null && (pageMeta3 = parsedDTO.getPageMeta()) != null && (commonMeta = pageMeta3.getCommonMeta()) != null && (activityInfo = commonMeta.getActivityInfo()) != null && (activityTime = activityInfo.getActivityTime()) != null) {
                long serverTime = activityTime.getServerTime();
                if (serverTime > 0 && (pdContext = anchorV4VM.L) != null && (slcContext = pdContext.LJII) != null) {
                    slcContext.setServerTime(serverTime);
                }
            }
            if (C334320Cwt.LIZIZ) {
                C327570Cm0 c327570Cm0 = anchorV4VM.g2;
                PackParsedDTO parsedDTO4 = packDTO.getParsedDTO();
                if (parsedDTO4 != null && parsedDTO4.getTopNavVO() != null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                PackParsedDTO parsedDTO5 = packDTO.getParsedDTO();
                if (parsedDTO5 != null && parsedDTO5.getBottomNavVO() != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                c327570Cm0.LJ(z9, z10);
                C0CVI c0cviVl1 = anchorV4VM.vl1();
                PromotionLogPbData logPb = packDTO.getLogPb();
                if (logPb != null) {
                    imprId3 = logPb.getImprId();
                } else {
                    imprId3 = null;
                }
                c0cviVl1.LIZIZ = imprId3;
                C328220Cn3 c328220Cn3Pl1 = anchorV4VM.pl1();
                PackParsedDTO parsedDTO6 = packDTO.getParsedDTO();
                if (parsedDTO6 != null && parsedDTO6.getSmallVideoVO() != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                c328220Cn3Pl1.LJIILL = z11;
                PackParsedDTO parsedDTO7 = packDTO.getParsedDTO();
                if (parsedDTO7 != null) {
                    pageMeta2 = parsedDTO7.getPageMeta();
                } else {
                    pageMeta2 = null;
                }
                C337150D3m c337150D3m = C337140D3l.LIZ;
                if (!PdpMessageOpt.LIZIZ.LJ()) {
                    c328320CnD2 = 0;
                } else {
                    C0D3Q c0d3q = new C0D3Q() { // from class: X.0CnD
                        @Override // X.C0D3Q
                        public final void LIZLLL() {
                            this.LJ.om1(pageMeta2);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(-1);
                        }
                    };
                    anchorV4VM.P2.LJIIIIZZ(c0d3q);
                    c328320CnD2 = c0d3q;
                }
                C328670Cnm c328670CnmLIZ = anchorV4VM.f7053O.LIZ(packDTO);
                if (anchorV4VM.pl1().LIZLLL == 0) {
                    C328220Cn3 c328220Cn3Pl12 = anchorV4VM.pl1();
                    List<ISlcAdapterItem> listEmptyList = c328670CnmLIZ.LJII;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    c328220Cn3Pl12.getClass();
                    Intrinsics.checkNotNullParameter(listEmptyList, "<set-?>");
                    c328220Cn3Pl12.LJIILIIL = listEmptyList;
                }
                anchorV4VM.I = c328670CnmLIZ.LJFF;
                anchorV4VM.H = c328670CnmLIZ.LJ;
                if (packDTO.isFirstChunk() && PdpMessageOpt.LIZIZ() && anchorV4VM.C3) {
                    anchorV4VM.setStateImmediate(new ALambdaS891S0100000_7(c328670CnmLIZ, 186));
                    ForceDoFrameMessage.INSTANCE.forceDoFrame();
                }
                anchorV4VM.setState(new ALambdaS891S0100000_7(c328670CnmLIZ, 187));
                anchorV4VM.withState(new Function1<AnchorV4State, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$updateHasSpecImage$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AnchorV4State anchorV4State) {
                        boolean z13;
                        List<String> skuTabs;
                        AnchorV4State it = anchorV4State;
                        Intrinsics.checkNotNullParameter(it, "it");
                        List<ISlcAdapterItem> componentVOS = it.getComponentVOS();
                        if (componentVOS != null) {
                            AnchorV4VM anchorV4VM2 = this.this$0;
                            for (ISlcAdapterItem iSlcAdapterItem : componentVOS) {
                                boolean z14 = false;
                                if (iSlcAdapterItem instanceof AnchorV4HeadVO) {
                                    List<SlidesGroup> skuTabItems = ((AnchorV4HeadVO) iSlcAdapterItem).getSkuTabItems();
                                    if (skuTabItems == null || skuTabItems.isEmpty()) {
                                        z14 = true;
                                    }
                                    anchorV4VM2.p1 = !z14;
                                } else if (iSlcAdapterItem instanceof AnchorV4HeadV2VO) {
                                    AnchorV4HeadV2VO anchorV4HeadV2VO = (AnchorV4HeadV2VO) iSlcAdapterItem;
                                    HeaderPreviewMeta previewMeta = anchorV4HeadV2VO.getPreviewMeta();
                                    if (previewMeta != null && (skuTabs = previewMeta.getSkuTabs()) != null && !skuTabs.isEmpty()) {
                                        z13 = false;
                                    } else {
                                        z13 = true;
                                    }
                                    anchorV4VM2.p1 = !z13;
                                    C328220Cn3 c328220Cn3Pl13 = anchorV4VM2.pl1();
                                    if (anchorV4HeadV2VO.getSizeType() == 1) {
                                        z14 = true;
                                    }
                                    c328220Cn3Pl13.LJIILLIIL = z14;
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
                if (c328320CnD2 == 0 || !C0D3Q.LIZ(c328320CnD2)) {
                    PackParsedDTO parsedDTO8 = packDTO.getParsedDTO();
                    if (parsedDTO8 != null) {
                        pageMeta6 = parsedDTO8.getPageMeta();
                    }
                    anchorV4VM.om1(pageMeta6);
                }
                anchorV4VM.withState(new Function1<AnchorV4State, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$checkAuctionPolling$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AnchorV4State anchorV4State) {
                        ISlcAdapterItem iSlcAdapterItem;
                        C0CWW c0cww;
                        Long lValueOf;
                        Disposable disposable;
                        CommonMeta commonMeta4;
                        Object next;
                        AnchorV4State state = anchorV4State;
                        Intrinsics.checkNotNullParameter(state, "state");
                        AnchorV4VM anchorV4VM2 = this.this$0;
                        List<ISlcAdapterItem> componentVOS = state.getComponentVOS();
                        final ActivityVO activityInfo2 = null;
                        if (componentVOS != null) {
                            Iterator<T> it = componentVOS.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (next instanceof C0CWW) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            iSlcAdapterItem = (ISlcAdapterItem) next;
                        } else {
                            iSlcAdapterItem = null;
                        }
                        if (iSlcAdapterItem instanceof C0CWW) {
                            c0cww = (C0CWW) iSlcAdapterItem;
                        } else {
                            c0cww = null;
                        }
                        ActivityVO activityVOTl1 = anchorV4VM2.Tl1(c0cww);
                        if (activityVOTl1 != null) {
                            lValueOf = Long.valueOf(activityVOTl1.getAuctionStatus());
                        } else {
                            lValueOf = null;
                        }
                        if ((lValueOf == null || (lValueOf.longValue() != 2 && lValueOf.longValue() != 1)) && (disposable = this.this$0.u) != null && (!disposable.isDisposed())) {
                            disposable.dispose();
                        }
                        PageMeta pageMeta7 = this.this$0.j;
                        if (pageMeta7 != null && (commonMeta4 = pageMeta7.getCommonMeta()) != null) {
                            activityInfo2 = commonMeta4.getActivityInfo();
                        }
                        this.this$0.Rl1(activityInfo2);
                        final AnchorV4VM anchorV4VM3 = this.this$0;
                        anchorV4VM3.getClass();
                        if (activityInfo2 != null && activityInfo2.isGroupBuying()) {
                            final long j = 15;
                            anchorV4VM3.withState(new AnchorV4VM$clientStorage$1(new Function1<C321040CbT, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$pollingDynamicIfAuction$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(C321040CbT c321040CbT) {
                                    C321040CbT clientStorage = c321040CbT;
                                    Intrinsics.checkNotNullParameter(clientStorage, "clientStorage");
                                    anchorV4VM3.Sl1(j);
                                    return Unit.INSTANCE;
                                }
                            }, anchorV4VM3));
                        }
                        return Unit.INSTANCE;
                    }
                });
                anchorV4VM.fm1();
                anchorV4VM.withState(new Function1<AnchorV4State, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$startPossibleTicker$1
                    {
                        super(1);
                    }

                    /* JADX WARN: Type inference failed for: r12v0, types: [X.0CiB] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AnchorV4State anchorV4State) {
                        Object obj;
                        long countdownInterval;
                        Object next;
                        AnchorV4State it = anchorV4State;
                        Intrinsics.checkNotNullParameter(it, "it");
                        AnchorV4VM anchorV4VM2 = this.this$0;
                        List<ISlcAdapterItem> componentVOS = it.getComponentVOS();
                        C0CWW c0cww = null;
                        if (componentVOS != null) {
                            Iterator<T> it2 = componentVOS.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    if (next instanceof C0CWW) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            obj = (ISlcAdapterItem) next;
                        } else {
                            obj = null;
                        }
                        if (obj instanceof C0CWW) {
                            c0cww = (C0CWW) obj;
                        }
                        ActivityVO activityVOTl1 = anchorV4VM2.Tl1(c0cww);
                        if (activityVOTl1 != null) {
                            final AnchorV4VM anchorV4VM3 = this.this$0;
                            C323990CgE c323990CgE = C323990CgE.LIZ;
                            ?? r12 = new SecKillCountDownTimer.CountDownTimerListener() { // from class: X.0CiB
                                @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
                                public final void onFinish() {
                                    for (SecKillCountDownTimer.CountDownTimerListener countDownTimerListener : anchorV4VM3.f7052J) {
                                        if (countDownTimerListener != null) {
                                            countDownTimerListener.onFinish();
                                        }
                                    }
                                }

                                @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
                                public final void onStart() {
                                    for (SecKillCountDownTimer.CountDownTimerListener countDownTimerListener : anchorV4VM3.f7052J) {
                                        if (countDownTimerListener != null) {
                                            countDownTimerListener.onStart();
                                        }
                                    }
                                }

                                @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
                                public final void onTick(long j) {
                                    AnchorV4VM anchorV4VM4 = anchorV4VM3;
                                    anchorV4VM4.w = true;
                                    for (SecKillCountDownTimer.CountDownTimerListener countDownTimerListener : anchorV4VM4.f7052J) {
                                        if (countDownTimerListener != null) {
                                            countDownTimerListener.onTick(j);
                                        }
                                    }
                                    anchorV4VM3.w = false;
                                }
                            };
                            ActivityTime activityTime2 = activityVOTl1.getActivityTime();
                            if (activityTime2 != null) {
                                countdownInterval = activityTime2.getCountdownInterval();
                            } else {
                                countdownInterval = 1000;
                            }
                            c323990CgE.getClass();
                            Intrinsics.checkNotNullParameter(anchorV4VM3, "anchorV4VM");
                            ActivityTime activityTime3 = activityVOTl1.getActivityTime();
                            if (activityTime3 != null) {
                                C323990CgE.LIZIZ = activityTime3.getServerTime() - (SystemClock.elapsedRealtime() / 1000);
                                if (activityTime3.getServerTime() > 0 && activityTime3.getPreStartTime() > 0 && activityTime3.getStartTime() > 0 && activityTime3.getEndTime() > 0) {
                                    if (activityTime3.getServerTime() >= activityTime3.getPreStartTime() && activityTime3.getServerTime() <= activityTime3.getEndTime()) {
                                        if (activityTime3.getServerTime() >= activityTime3.getPreStartTime() && activityTime3.getServerTime() < activityTime3.getStartTime()) {
                                            long startTime = activityTime3.getStartTime();
                                            c323990CgE.getClass();
                                            C323990CgE.LIZ(anchorV4VM3, startTime, r12, countdownInterval);
                                        } else if (activityTime3.getServerTime() >= activityTime3.getStartTime() && activityTime3.getServerTime() < activityTime3.getEndTime()) {
                                            long endTime = activityTime3.getEndTime();
                                            c323990CgE.getClass();
                                            C323990CgE.LIZ(anchorV4VM3, endTime, r12, countdownInterval);
                                        }
                                    }
                                } else if (activityTime3.getPreStartTime() <= 0 && activityTime3.getEndTime() > 0 && activityTime3.getStartTime() <= 0) {
                                    if (activityTime3.getServerTime() < activityTime3.getEndTime()) {
                                        long endTime2 = activityTime3.getEndTime();
                                        c323990CgE.getClass();
                                        C323990CgE.LIZ(anchorV4VM3, endTime2, r12, countdownInterval);
                                    }
                                } else if (activityTime3.getPreStartTime() <= 0 && activityTime3.getEndTime() <= 0) {
                                    if (activityTime3.getStartTime() >= activityTime3.getServerTime()) {
                                        long startTime2 = activityTime3.getStartTime();
                                        c323990CgE.getClass();
                                        C323990CgE.LIZ(anchorV4VM3, startTime2, r12, countdownInterval);
                                    }
                                } else if (activityTime3.getServerTime() > 0 && activityTime3.getStartTime() > 0 && activityTime3.getEndTime() > 0 && activityTime3.getPreStartTime() <= 0) {
                                    if (activityTime3.getStartTime() < activityTime3.getServerTime() && activityTime3.getServerTime() < activityTime3.getEndTime()) {
                                        long endTime3 = activityTime3.getEndTime();
                                        c323990CgE.getClass();
                                        C323990CgE.LIZ(anchorV4VM3, endTime3, r12, countdownInterval);
                                    }
                                } else if (activityTime3.getPreStartTime() > 0 && activityTime3.getServerTime() > 0 && activityTime3.getStartTime() <= 0 && activityTime3.getEndTime() <= 0 && activityTime3.getPreStartTime() >= activityTime3.getServerTime()) {
                                    long preStartTime = activityTime3.getPreStartTime();
                                    c323990CgE.getClass();
                                    C323990CgE.LIZ(anchorV4VM3, preStartTime, r12, countdownInterval);
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
                anchorV4VM.Vl1();
                anchorV4VM.Yk1(packDTO, z);
            } else if (packDTO.isChunk() && !packDTO.getFromCache()) {
                anchorV4VM.V = packDTO;
                C327570Cm0 c327570Cm02 = anchorV4VM.g2;
                PackParsedDTO parsedDTO9 = packDTO.getParsedDTO();
                if (parsedDTO9 != null && parsedDTO9.getTopNavVO() != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                PackParsedDTO parsedDTO10 = packDTO.getParsedDTO();
                if (parsedDTO10 != null && parsedDTO10.getBottomNavVO() != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                c327570Cm02.LJ(z6, z7);
                C0CVI c0cviVl12 = anchorV4VM.vl1();
                PromotionLogPbData logPb2 = packDTO.getLogPb();
                if (logPb2 != null && (imprId2 = logPb2.getImprId()) != null) {
                    str = imprId2;
                }
                C328890Co8 c328890Co8 = anchorV4VM.v2;
                c328890Co8.getClass();
                JSONArray jSONArray = c328890Co8.LIZJ;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(String.valueOf(SystemClock.elapsedRealtime()), str);
                jSONArray.put(jSONObject);
                c0cviVl12.LIZIZ = str;
                anchorV4VM.pl1().LJIILLIIL = Fl1(packDTO);
                C328220Cn3 c328220Cn3Pl13 = anchorV4VM.pl1();
                PackParsedDTO parsedDTO11 = packDTO.getParsedDTO();
                if (parsedDTO11 != null && parsedDTO11.getSmallVideoVO() != null) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                c328220Cn3Pl13.LJIILL = z8;
                PackParsedDTO parsedDTO12 = packDTO.getParsedDTO();
                if (parsedDTO12 != null) {
                    pageMeta = parsedDTO12.getPageMeta();
                } else {
                    pageMeta = null;
                }
                C337150D3m c337150D3m2 = C337140D3l.LIZ;
                if (!PdpMessageOpt.LIZIZ.LJ()) {
                    c328320CnD = 0;
                } else {
                    C0D3Q c0d3q2 = new C0D3Q() { // from class: X.0CnD
                        @Override // X.C0D3Q
                        public final void LIZLLL() {
                            this.LJ.om1(pageMeta);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(-1);
                        }
                    };
                    anchorV4VM.P2.LJIIIIZZ(c0d3q2);
                    c328320CnD = c0d3q2;
                }
                PackParsedDTO parsedDTO13 = packDTO.getParsedDTO();
                if (parsedDTO13 != null && (pageConfig3 = parsedDTO13.getPageConfig()) != null) {
                    boolValueOf2 = Boolean.valueOf(pageConfig3.getCollapseDetail());
                } else {
                    boolValueOf2 = null;
                }
                boolean zLJIIIIZZ = C337620D5h.LJIIIIZZ(boolValueOf2);
                List<? extends ISlcAdapterItem> listLIZ = C326260Cjt.LIZ(anchorV4VM.N, packDTO, zLJIIIIZZ);
                anchorV4VM.U = listLIZ;
                C325400CiV c325400CiV = BottomButtonVO.Companion;
                PackParsedDTO parsedDTO14 = packDTO.getParsedDTO();
                if (parsedDTO14 != null) {
                    bottomButton = parsedDTO14.getBottomButton();
                } else {
                    bottomButton = null;
                }
                AnchorV4Param anchorV4Param = anchorV4VM.e;
                if (anchorV4Param != null) {
                    nativeParams2 = anchorV4Param.getNativeParams();
                } else {
                    nativeParams2 = null;
                }
                c325400CiV.getClass();
                anchorV4VM.H = C325400CiV.LIZ(bottomButton, nativeParams2, null);
                Boolean boolLJIIL = C337140D3l.LIZIZ.LJIIL();
                if (boolLJIIL != null) {
                    zLJ = boolLJIIL.booleanValue();
                } else {
                    zLJ = C337140D3l.LJ();
                }
                if (zLJ) {
                    anchorV4VM.P2.LJIIIIZZ(new C0D3Q() { // from class: X.0CnB
                        @Override // X.C0D3Q
                        public final void LIZLLL() {
                            BottomButtonMeta bottomButtonMeta;
                            BottomButtonVO bottomButtonVO = this.LJ.H;
                            if (bottomButtonVO != null && (bottomButtonMeta = bottomButtonVO.getBottomButtonMeta()) != null) {
                                bottomButtonMeta.doNothing();
                            }
                        }

                        {
                            super(-1);
                        }
                    });
                }
                C320580Caj c320580Caj = TopRightControlsVO.Companion;
                PackParsedDTO parsedDTO15 = packDTO.getParsedDTO();
                if (parsedDTO15 != null) {
                    topRightControls = parsedDTO15.getTopRightControls();
                } else {
                    topRightControls = null;
                }
                c320580Caj.getClass();
                anchorV4VM.I = C320580Caj.LIZ(topRightControls);
                PackParsedDTO parsedDTO16 = packDTO.getParsedDTO();
                if (parsedDTO16 != null && (pageConfig2 = parsedDTO16.getPageConfig()) != null) {
                    collapseIgnoreList = pageConfig2.getCollapseIgnoreList();
                } else {
                    collapseIgnoreList = null;
                }
                C326790Ckk c326790Ckk = new C326790Ckk(zLJIIIIZZ, collapseIgnoreList);
                if (PdpMessageOpt.LIZIZ() && anchorV4VM.C3) {
                    anchorV4VM = anchorV4VM;
                    anchorV4VM.setStateImmediate(new ALambdaS87S0400000_7(anchorV4VM, (AnchorV4VM) packDTO, (PackResponseDTO) listLIZ, (List<? extends ISlcAdapterItem>) c326790Ckk, (C326790Ckk) 5));
                    ForceDoFrameMessage.INSTANCE.forceDoFrame();
                }
                anchorV4VM = anchorV4VM;
                anchorV4VM.setState(new ALambdaS87S0400000_7(anchorV4VM, (AnchorV4VM) packDTO, (PackResponseDTO) listLIZ, (List<? extends ISlcAdapterItem>) c326790Ckk, (C326790Ckk) 6));
                anchorV4VM.Wl1(1);
                anchorV4VM.withState(new Function1<AnchorV4State, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$updateHasSpecImage$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AnchorV4State anchorV4State) {
                        boolean z13;
                        List<String> skuTabs;
                        AnchorV4State it = anchorV4State;
                        Intrinsics.checkNotNullParameter(it, "it");
                        List<ISlcAdapterItem> componentVOS = it.getComponentVOS();
                        if (componentVOS != null) {
                            AnchorV4VM anchorV4VM2 = this.this$0;
                            for (ISlcAdapterItem iSlcAdapterItem : componentVOS) {
                                boolean z14 = false;
                                if (iSlcAdapterItem instanceof AnchorV4HeadVO) {
                                    List<SlidesGroup> skuTabItems = ((AnchorV4HeadVO) iSlcAdapterItem).getSkuTabItems();
                                    if (skuTabItems == null || skuTabItems.isEmpty()) {
                                        z14 = true;
                                    }
                                    anchorV4VM2.p1 = !z14;
                                } else if (iSlcAdapterItem instanceof AnchorV4HeadV2VO) {
                                    AnchorV4HeadV2VO anchorV4HeadV2VO = (AnchorV4HeadV2VO) iSlcAdapterItem;
                                    HeaderPreviewMeta previewMeta = anchorV4HeadV2VO.getPreviewMeta();
                                    if (previewMeta != null && (skuTabs = previewMeta.getSkuTabs()) != null && !skuTabs.isEmpty()) {
                                        z13 = false;
                                    } else {
                                        z13 = true;
                                    }
                                    anchorV4VM2.p1 = !z13;
                                    C328220Cn3 c328220Cn3Pl132 = anchorV4VM2.pl1();
                                    if (anchorV4HeadV2VO.getSizeType() == 1) {
                                        z14 = true;
                                    }
                                    c328220Cn3Pl132.LJIILLIIL = z14;
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
                if (c328320CnD == 0 || !C0D3Q.LIZ(c328320CnD)) {
                    PackParsedDTO parsedDTO17 = packDTO.getParsedDTO();
                    if (parsedDTO17 != null) {
                        pageMeta6 = parsedDTO17.getPageMeta();
                    }
                    anchorV4VM.om1(pageMeta6);
                }
                anchorV4VM.withState(new Function1<AnchorV4State, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$checkAuctionPolling$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AnchorV4State anchorV4State) {
                        ISlcAdapterItem iSlcAdapterItem;
                        C0CWW c0cww;
                        Long lValueOf;
                        Disposable disposable;
                        CommonMeta commonMeta4;
                        Object next;
                        AnchorV4State state = anchorV4State;
                        Intrinsics.checkNotNullParameter(state, "state");
                        AnchorV4VM anchorV4VM2 = this.this$0;
                        List<ISlcAdapterItem> componentVOS = state.getComponentVOS();
                        final ActivityVO activityInfo2 = null;
                        if (componentVOS != null) {
                            Iterator<T> it = componentVOS.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (next instanceof C0CWW) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            iSlcAdapterItem = (ISlcAdapterItem) next;
                        } else {
                            iSlcAdapterItem = null;
                        }
                        if (iSlcAdapterItem instanceof C0CWW) {
                            c0cww = (C0CWW) iSlcAdapterItem;
                        } else {
                            c0cww = null;
                        }
                        ActivityVO activityVOTl1 = anchorV4VM2.Tl1(c0cww);
                        if (activityVOTl1 != null) {
                            lValueOf = Long.valueOf(activityVOTl1.getAuctionStatus());
                        } else {
                            lValueOf = null;
                        }
                        if ((lValueOf == null || (lValueOf.longValue() != 2 && lValueOf.longValue() != 1)) && (disposable = this.this$0.u) != null && (!disposable.isDisposed())) {
                            disposable.dispose();
                        }
                        PageMeta pageMeta7 = this.this$0.j;
                        if (pageMeta7 != null && (commonMeta4 = pageMeta7.getCommonMeta()) != null) {
                            activityInfo2 = commonMeta4.getActivityInfo();
                        }
                        this.this$0.Rl1(activityInfo2);
                        final AnchorV4VM anchorV4VM3 = this.this$0;
                        anchorV4VM3.getClass();
                        if (activityInfo2 != null && activityInfo2.isGroupBuying()) {
                            final long j = 15;
                            anchorV4VM3.withState(new AnchorV4VM$clientStorage$1(new Function1<C321040CbT, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$pollingDynamicIfAuction$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(C321040CbT c321040CbT) {
                                    C321040CbT clientStorage = c321040CbT;
                                    Intrinsics.checkNotNullParameter(clientStorage, "clientStorage");
                                    anchorV4VM3.Sl1(j);
                                    return Unit.INSTANCE;
                                }
                            }, anchorV4VM3));
                        }
                        return Unit.INSTANCE;
                    }
                });
                anchorV4VM.fm1();
                anchorV4VM.withState(new Function1<AnchorV4State, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$startPossibleTicker$1
                    {
                        super(1);
                    }

                    /* JADX WARN: Type inference failed for: r12v0, types: [X.0CiB] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AnchorV4State anchorV4State) {
                        Object obj;
                        long countdownInterval;
                        Object next;
                        AnchorV4State it = anchorV4State;
                        Intrinsics.checkNotNullParameter(it, "it");
                        AnchorV4VM anchorV4VM2 = this.this$0;
                        List<ISlcAdapterItem> componentVOS = it.getComponentVOS();
                        C0CWW c0cww = null;
                        if (componentVOS != null) {
                            Iterator<T> it2 = componentVOS.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    if (next instanceof C0CWW) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            obj = (ISlcAdapterItem) next;
                        } else {
                            obj = null;
                        }
                        if (obj instanceof C0CWW) {
                            c0cww = (C0CWW) obj;
                        }
                        ActivityVO activityVOTl1 = anchorV4VM2.Tl1(c0cww);
                        if (activityVOTl1 != null) {
                            final AnchorV4VM anchorV4VM3 = this.this$0;
                            C323990CgE c323990CgE = C323990CgE.LIZ;
                            ?? r12 = new SecKillCountDownTimer.CountDownTimerListener() { // from class: X.0CiB
                                @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
                                public final void onFinish() {
                                    for (SecKillCountDownTimer.CountDownTimerListener countDownTimerListener : anchorV4VM3.f7052J) {
                                        if (countDownTimerListener != null) {
                                            countDownTimerListener.onFinish();
                                        }
                                    }
                                }

                                @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
                                public final void onStart() {
                                    for (SecKillCountDownTimer.CountDownTimerListener countDownTimerListener : anchorV4VM3.f7052J) {
                                        if (countDownTimerListener != null) {
                                            countDownTimerListener.onStart();
                                        }
                                    }
                                }

                                @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
                                public final void onTick(long j) {
                                    AnchorV4VM anchorV4VM4 = anchorV4VM3;
                                    anchorV4VM4.w = true;
                                    for (SecKillCountDownTimer.CountDownTimerListener countDownTimerListener : anchorV4VM4.f7052J) {
                                        if (countDownTimerListener != null) {
                                            countDownTimerListener.onTick(j);
                                        }
                                    }
                                    anchorV4VM3.w = false;
                                }
                            };
                            ActivityTime activityTime2 = activityVOTl1.getActivityTime();
                            if (activityTime2 != null) {
                                countdownInterval = activityTime2.getCountdownInterval();
                            } else {
                                countdownInterval = 1000;
                            }
                            c323990CgE.getClass();
                            Intrinsics.checkNotNullParameter(anchorV4VM3, "anchorV4VM");
                            ActivityTime activityTime3 = activityVOTl1.getActivityTime();
                            if (activityTime3 != null) {
                                C323990CgE.LIZIZ = activityTime3.getServerTime() - (SystemClock.elapsedRealtime() / 1000);
                                if (activityTime3.getServerTime() > 0 && activityTime3.getPreStartTime() > 0 && activityTime3.getStartTime() > 0 && activityTime3.getEndTime() > 0) {
                                    if (activityTime3.getServerTime() >= activityTime3.getPreStartTime() && activityTime3.getServerTime() <= activityTime3.getEndTime()) {
                                        if (activityTime3.getServerTime() >= activityTime3.getPreStartTime() && activityTime3.getServerTime() < activityTime3.getStartTime()) {
                                            long startTime = activityTime3.getStartTime();
                                            c323990CgE.getClass();
                                            C323990CgE.LIZ(anchorV4VM3, startTime, r12, countdownInterval);
                                        } else if (activityTime3.getServerTime() >= activityTime3.getStartTime() && activityTime3.getServerTime() < activityTime3.getEndTime()) {
                                            long endTime = activityTime3.getEndTime();
                                            c323990CgE.getClass();
                                            C323990CgE.LIZ(anchorV4VM3, endTime, r12, countdownInterval);
                                        }
                                    }
                                } else if (activityTime3.getPreStartTime() <= 0 && activityTime3.getEndTime() > 0 && activityTime3.getStartTime() <= 0) {
                                    if (activityTime3.getServerTime() < activityTime3.getEndTime()) {
                                        long endTime2 = activityTime3.getEndTime();
                                        c323990CgE.getClass();
                                        C323990CgE.LIZ(anchorV4VM3, endTime2, r12, countdownInterval);
                                    }
                                } else if (activityTime3.getPreStartTime() <= 0 && activityTime3.getEndTime() <= 0) {
                                    if (activityTime3.getStartTime() >= activityTime3.getServerTime()) {
                                        long startTime2 = activityTime3.getStartTime();
                                        c323990CgE.getClass();
                                        C323990CgE.LIZ(anchorV4VM3, startTime2, r12, countdownInterval);
                                    }
                                } else if (activityTime3.getServerTime() > 0 && activityTime3.getStartTime() > 0 && activityTime3.getEndTime() > 0 && activityTime3.getPreStartTime() <= 0) {
                                    if (activityTime3.getStartTime() < activityTime3.getServerTime() && activityTime3.getServerTime() < activityTime3.getEndTime()) {
                                        long endTime3 = activityTime3.getEndTime();
                                        c323990CgE.getClass();
                                        C323990CgE.LIZ(anchorV4VM3, endTime3, r12, countdownInterval);
                                    }
                                } else if (activityTime3.getPreStartTime() > 0 && activityTime3.getServerTime() > 0 && activityTime3.getStartTime() <= 0 && activityTime3.getEndTime() <= 0 && activityTime3.getPreStartTime() >= activityTime3.getServerTime()) {
                                    long preStartTime = activityTime3.getPreStartTime();
                                    c323990CgE.getClass();
                                    C323990CgE.LIZ(anchorV4VM3, preStartTime, r12, countdownInterval);
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
                anchorV4VM.Vl1();
                anchorV4VM.Yk1(packDTO, false);
            } else {
                C327570Cm0 c327570Cm03 = anchorV4VM.g2;
                PackParsedDTO parsedDTO18 = packDTO.getParsedDTO();
                if (parsedDTO18 != null && parsedDTO18.getTopNavVO() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                PackParsedDTO parsedDTO19 = packDTO.getParsedDTO();
                if (parsedDTO19 != null && parsedDTO19.getBottomNavVO() != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c327570Cm03.LJ(z2, z3);
                C322640Ce3 c322640Ce3Zl1 = anchorV4VM.zl1();
                boolean fromCache2 = packDTO.getFromCache();
                ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(anchorV4VM, 415);
                c322640Ce3Zl1.getClass();
                if (fromCache2) {
                    c322640Ce3Zl1.LIZLLL = false;
                }
                if (c322640Ce3Zl1.LIZLLL) {
                    aLambdaS838S0100000_7.invoke();
                }
                anchorV4VM.jl1().LIZJ = packDTO.getFromCache();
                C0CVI c0cviVl13 = anchorV4VM.vl1();
                PromotionLogPbData logPb3 = packDTO.getLogPb();
                if (logPb3 != null && (imprId = logPb3.getImprId()) != null) {
                    str = imprId;
                }
                C328890Co8 c328890Co82 = anchorV4VM.v2;
                c328890Co82.getClass();
                JSONArray jSONArray2 = c328890Co82.LIZJ;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(String.valueOf(SystemClock.elapsedRealtime()), str);
                jSONArray2.put(jSONObject2);
                c0cviVl13.LIZIZ = str;
                anchorV4VM.x1 = packDTO.getFromCache();
                anchorV4VM.pl1().LJIILLIIL = Fl1(packDTO);
                C328220Cn3 c328220Cn3Pl14 = anchorV4VM.pl1();
                PackParsedDTO parsedDTO20 = packDTO.getParsedDTO();
                if (parsedDTO20 != null && parsedDTO20.getSmallVideoVO() != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                c328220Cn3Pl14.LJIILL = z4;
                if (anchorV4VM.zl1().LIZLLL) {
                    if (anchorV4VM.pl1().LIZLLL == 0) {
                        final C322640Ce3 c322640Ce3Zl12 = anchorV4VM.zl1();
                        AnchorV4Param anchorV4Param2 = anchorV4VM.e;
                        if (anchorV4Param2 != null) {
                            nativeParams = anchorV4Param2.getNativeParams();
                        } else {
                            nativeParams = null;
                        }
                        c322640Ce3Zl12.getClass();
                        c322640Ce3Zl12.LJFF = packDTO;
                        c322640Ce3Zl12.LJI = nativeParams;
                        IDisposableScope iDisposableScope = c322640Ce3Zl12.LIZIZ;
                        Disposable disposableSubscribe = Observable.create(new ObservableOnSubscribe() { // from class: X.0Cjw
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List<? extends com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem>] */
                            /* JADX WARN: Type inference failed for: r5v2 */
                            /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
                            /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList] */
                            @Override // io.reactivex.ObservableOnSubscribe
                            public final void subscribe(ObservableEmitter<C327620Cm5> it) {
                                Boolean boolValueOf3;
                                ?? EmptyList;
                                List<ISlice> components;
                                List<ISlice> listFilterNotNull;
                                AnchorV4HeadV2VO headerV24;
                                List<String> collapseIgnoreList2;
                                ComponentDTO bottomButton2;
                                ComponentDTO topRightControls2;
                                TopNavVO topNavVO;
                                BottomNavVO bottomNavVO;
                                PageConfig pageConfig4;
                                Map<String, Object> config;
                                PageConfig pageConfig5;
                                Intrinsics.checkNotNullParameter(it, "it");
                                PackParsedDTO parsedDTO21 = packDTO.getParsedDTO();
                                TopBannerVO topBannerVO = null;
                                if (parsedDTO21 != null && (pageConfig5 = parsedDTO21.getPageConfig()) != null) {
                                    boolValueOf3 = Boolean.valueOf(pageConfig5.getCollapseDetail());
                                } else {
                                    boolValueOf3 = null;
                                }
                                boolean zLJIIIIZZ2 = C337620D5h.LJIIIIZZ(boolValueOf3);
                                int i = C332540Cu1.LIZ;
                                if (i != 3 && i != 4) {
                                    C322640Ce3 c322640Ce3 = c322640Ce3Zl12;
                                    c322640Ce3.LJII = c322640Ce3.LIZ.dl1(packDTO, zLJIIIIZZ2);
                                    List<? extends ISlcAdapterItem> list = c322640Ce3Zl12.LJII;
                                    if (list != null) {
                                        EmptyList = new ArrayList();
                                        for (ISlcAdapterItem iSlcAdapterItem : list) {
                                            ISlcAdapterItem iSlcAdapterItem2 = iSlcAdapterItem;
                                            if ((iSlcAdapterItem2 instanceof AnchorV4HeadVO) || (iSlcAdapterItem2 instanceof AnchorV4HeadV2VO) || (iSlcAdapterItem2 instanceof C0CWW) || (iSlcAdapterItem2 instanceof C0CWO) || (iSlcAdapterItem2 instanceof C0CWH) || (iSlcAdapterItem2 instanceof C0CWK) || ((iSlcAdapterItem2 instanceof SliceGroup) && ((config = ((BaseSlice) iSlcAdapterItem2).getConfig()) == null || !Intrinsics.areEqual(config.get("second_screen"), Boolean.TRUE)))) {
                                                EmptyList.add(iSlcAdapterItem);
                                            }
                                        }
                                    } else {
                                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                } else {
                                    C322640Ce3 c322640Ce32 = c322640Ce3Zl12;
                                    PackResponseDTO packResponseDTO = packDTO;
                                    c322640Ce32.getClass();
                                    ArrayList arrayList = new ArrayList();
                                    PackParsedDTO parsedDTO22 = packResponseDTO.getParsedDTO();
                                    if (parsedDTO22 != null && (headerV24 = parsedDTO22.getHeaderV2()) != null) {
                                        arrayList.add(headerV24);
                                    }
                                    PackParsedDTO parsedDTO23 = packResponseDTO.getParsedDTO();
                                    if (parsedDTO23 != null && (components = parsedDTO23.getComponents()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(components)) != null) {
                                        for (ISlice iSlice : listFilterNotNull) {
                                            if (iSlice instanceof ComponentDTO) {
                                                ComponentDTO componentDTO = (ComponentDTO) iSlice;
                                                String componentId = componentDTO.getComponentId();
                                                if (Intrinsics.areEqual(componentId, ComponentIDs.HEAD_SLIDES.getId())) {
                                                    AnchorV4HeadVO.Companion.getClass();
                                                    AnchorV4HeadVO anchorV4HeadVOLIZ = C320510Cac.LIZ(componentDTO);
                                                    if (anchorV4HeadVOLIZ != null) {
                                                        c322640Ce32.LIZJ.put(componentDTO.getComponentId(), anchorV4HeadVOLIZ);
                                                        arrayList.add(anchorV4HeadVOLIZ);
                                                    }
                                                } else if (Intrinsics.areEqual(componentId, ComponentIDs.BASE_INFO.getId())) {
                                                    C0CWW.f.getClass();
                                                    C0CWW c0cwwLIZ = C320450CaW.LIZ(componentDTO, zLJIIIIZZ2);
                                                    if (c0cwwLIZ != null) {
                                                        c322640Ce32.LIZJ.put(componentDTO.getComponentId(), c0cwwLIZ);
                                                        arrayList.add(c0cwwLIZ);
                                                    }
                                                } else if (Intrinsics.areEqual(componentId, ComponentIDs.LOGISTICS_AND_COUPON.getId())) {
                                                    C0CWO.e.getClass();
                                                    C0CWO c0cwoLIZ = C320480CaZ.LIZ(componentDTO);
                                                    if (c0cwoLIZ != null) {
                                                        c322640Ce32.LIZJ.put(componentDTO.getComponentId(), c0cwoLIZ);
                                                        arrayList.add(c0cwoLIZ);
                                                    }
                                                } else if (Intrinsics.areEqual(componentId, ComponentIDs.RECEIVING_NOTICE.getId())) {
                                                    C0CWH.e.getClass();
                                                    C0CWH c0cwhLIZ = C320490Caa.LIZ(componentDTO);
                                                    if (c0cwhLIZ != null) {
                                                        c322640Ce32.LIZJ.put(componentDTO.getComponentId(), c0cwhLIZ);
                                                        arrayList.add(c0cwhLIZ);
                                                    }
                                                } else if (Intrinsics.areEqual(componentId, ComponentIDs.DELETED_PRODUCT_TIP.getId())) {
                                                    C0CWK.d.getClass();
                                                    C0CWK c0cwkLIZ = C320520Cad.LIZ(componentDTO);
                                                    if (c0cwkLIZ != null) {
                                                        c322640Ce32.LIZJ.put(componentDTO.getComponentId(), c0cwkLIZ);
                                                        arrayList.add(c0cwkLIZ);
                                                    }
                                                }
                                            } else {
                                                arrayList.add(iSlice);
                                            }
                                        }
                                    }
                                    c322640Ce32.LJII = arrayList;
                                    EmptyList = c322640Ce3Zl12.LJII;
                                }
                                PackParsedDTO parsedDTO24 = packDTO.getParsedDTO();
                                if (parsedDTO24 != null && (pageConfig4 = parsedDTO24.getPageConfig()) != null) {
                                    collapseIgnoreList2 = pageConfig4.getCollapseIgnoreList();
                                } else {
                                    collapseIgnoreList2 = null;
                                }
                                C326790Ckk c326790Ckk2 = new C326790Ckk(zLJIIIIZZ2, collapseIgnoreList2);
                                List listEmptyList2 = EmptyList;
                                if (EmptyList == 0) {
                                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                                }
                                C325400CiV c325400CiV2 = BottomButtonVO.Companion;
                                PackParsedDTO parsedDTO25 = packDTO.getParsedDTO();
                                if (parsedDTO25 != null) {
                                    bottomButton2 = parsedDTO25.getBottomButton();
                                } else {
                                    bottomButton2 = null;
                                }
                                V4NativeParams v4NativeParams = c322640Ce3Zl12.LJI;
                                c325400CiV2.getClass();
                                BottomButtonVO bottomButtonVOLIZ = C325400CiV.LIZ(bottomButton2, v4NativeParams, null);
                                C320580Caj c320580Caj2 = TopRightControlsVO.Companion;
                                PackParsedDTO parsedDTO26 = packDTO.getParsedDTO();
                                if (parsedDTO26 != null) {
                                    topRightControls2 = parsedDTO26.getTopRightControls();
                                } else {
                                    topRightControls2 = null;
                                }
                                c320580Caj2.getClass();
                                TopRightControlsVO topRightControlsVOLIZ = C320580Caj.LIZ(topRightControls2);
                                PackParsedDTO parsedDTO27 = packDTO.getParsedDTO();
                                if (parsedDTO27 != null) {
                                    topNavVO = parsedDTO27.getTopNavVO();
                                } else {
                                    topNavVO = null;
                                }
                                PackParsedDTO parsedDTO28 = packDTO.getParsedDTO();
                                if (parsedDTO28 != null) {
                                    bottomNavVO = parsedDTO28.getBottomNavVO();
                                } else {
                                    bottomNavVO = null;
                                }
                                PackParsedDTO parsedDTO29 = packDTO.getParsedDTO();
                                if (parsedDTO29 != null) {
                                    topBannerVO = parsedDTO29.getTopBannerVO();
                                }
                                it.onNext(new C327620Cm5(c326790Ckk2, listEmptyList2, bottomButtonVOLIZ, topRightControlsVOLIZ, topNavVO, bottomNavVO, topBannerVO));
                                it.onComplete();
                            }
                        }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<C327620Cm5, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.timeline.Timeline$dispatchSimplifiedFirstScreen$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(C327620Cm5 c327620Cm5) {
                                C327620Cm5 c327620Cm52 = c327620Cm5;
                                C0CT3 c0ct3 = c322640Ce3Zl12.LJ;
                                if (c0ct3 != null) {
                                    Intrinsics.checkNotNull(c327620Cm52);
                                    c0ct3.LIZJ(c327620Cm52, packDTO);
                                }
                                c322640Ce3Zl12.LJIIJ = 1;
                                return Unit.INSTANCE;
                            }
                        }, 35));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        iDisposableScope.add(disposableSubscribe);
                    } else {
                        final C322640Ce3 c322640Ce3Zl13 = anchorV4VM.zl1();
                        c322640Ce3Zl13.getClass();
                        AnchorV4VM anchorV4VM2 = c322640Ce3Zl13.LIZ;
                        final Function4<List<? extends ISlcAdapterItem>, Boolean, BottomButtonVO, GalleryVO, Unit> function4 = new Function4<List<? extends ISlcAdapterItem>, Boolean, BottomButtonVO, GalleryVO, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.timeline.Timeline$hookToRefreshPackFetch$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(List<? extends ISlcAdapterItem> list, Boolean bool, BottomButtonVO bottomButtonVO, GalleryVO galleryVO) {
                                final List<? extends ISlcAdapterItem> list2 = list;
                                final boolean zBooleanValue2 = bool.booleanValue();
                                final BottomButtonVO bottomButtonVO2 = bottomButtonVO;
                                final GalleryVO galleryVO2 = galleryVO;
                                final C322640Ce3 c322640Ce3 = c322640Ce3Zl13;
                                IDisposableScope iDisposableScope2 = c322640Ce3.LIZIZ;
                                final PackResponseDTO packResponseDTO = packDTO;
                                Disposable disposableSubscribe2 = Observable.create(new ObservableOnSubscribe() { // from class: X.0Cjx
                                    @Override // io.reactivex.ObservableOnSubscribe
                                    public final void subscribe(ObservableEmitter<C326390Ck6> it) {
                                        boolean z13;
                                        ComponentDTO bottomButton2;
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        if (c322640Ce3.LIZ.pl1().LIZLLL > 0) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        List listLIZJ = C326270Cju.LIZJ(c322640Ce3.LIZ.dl1(packResponseDTO, zBooleanValue2), list2, z13);
                                        C325400CiV c325400CiV2 = BottomButtonVO.Companion;
                                        PackParsedDTO parsedDTO21 = packResponseDTO.getParsedDTO();
                                        GalleryVO galleryVO3 = null;
                                        if (parsedDTO21 != null) {
                                            bottomButton2 = parsedDTO21.getBottomButton();
                                        } else {
                                            bottomButton2 = null;
                                        }
                                        V4NativeParams v4NativeParams = c322640Ce3.LJI;
                                        BottomButtonVO bottomButtonVO3 = bottomButtonVO2;
                                        c325400CiV2.getClass();
                                        BottomButtonVO bottomButtonVOLIZ = C325400CiV.LIZ(bottomButton2, v4NativeParams, bottomButtonVO3);
                                        GalleryVO galleryVO4 = galleryVO2;
                                        PackParsedDTO parsedDTO22 = packResponseDTO.getParsedDTO();
                                        if (parsedDTO22 != null) {
                                            galleryVO3 = parsedDTO22.getGalleryVO();
                                        }
                                        C326270Cju.LIZLLL(galleryVO4, galleryVO3);
                                        it.onNext(new C326390Ck6(listLIZJ, bottomButtonVOLIZ, galleryVO3));
                                        it.onComplete();
                                    }
                                }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS480S0200000_7(c322640Ce3Zl13, packDTO, 67), 35));
                                Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
                                iDisposableScope2.add(disposableSubscribe2);
                                return Unit.INSTANCE;
                            }
                        };
                        anchorV4VM2.getClass();
                        anchorV4VM2.withState(new Function1<AnchorV4State, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$queryOldState$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(AnchorV4State anchorV4State) {
                                AnchorV4State it = anchorV4State;
                                Intrinsics.checkNotNullParameter(it, "it");
                                Function4<List<? extends ISlcAdapterItem>, Boolean, BottomButtonVO, GalleryVO, Unit> function42 = function4;
                                List<ISlcAdapterItem> componentVOS = it.getComponentVOS();
                                C326790Ckk collapseInfo = it.getCollapseInfo();
                                boolean z13 = false;
                                if (collapseInfo != null && collapseInfo.LIZ) {
                                    z13 = true;
                                }
                                function42.invoke(componentVOS, Boolean.valueOf(z13), it.getBottomButtonVO(), it.getGalleryVO());
                                return Unit.INSTANCE;
                            }
                        });
                    }
                } else {
                    PackParsedDTO parsedDTO21 = packDTO.getParsedDTO();
                    if (parsedDTO21 != null && (pageConfig = parsedDTO21.getPageConfig()) != null) {
                        boolValueOf = Boolean.valueOf(pageConfig.getCollapseDetail());
                    } else {
                        boolValueOf = null;
                    }
                    final boolean zLJIIIIZZ2 = C337620D5h.LJIIIIZZ(boolValueOf);
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = new ArrayList();
                    if (anchorV4VM.pl1().LIZLLL == 0) {
                        z5 = true;
                        objectRef.element = anchorV4VM.dl1(packDTO, zLJIIIIZZ2);
                        C328220Cn3 c328220Cn3Pl15 = anchorV4VM.pl1();
                        List<? extends ISlcAdapterItem> list = (List) objectRef.element;
                        c328220Cn3Pl15.getClass();
                        Intrinsics.checkNotNullParameter(list, "<set-?>");
                        c328220Cn3Pl15.LJIILIIL = list;
                    } else {
                        z5 = false;
                    }
                    C320600Cal c320600Cal = PlayBackEntryVO.Companion;
                    PackParsedDTO parsedDTO22 = packDTO.getParsedDTO();
                    if (parsedDTO22 != null) {
                        playBackFloatEntry = parsedDTO22.getPlayBackFloatEntry();
                    } else {
                        playBackFloatEntry = null;
                    }
                    AnchorV4HeadVO anchorV4HeadVO = (AnchorV4HeadVO) anchorV4VM.Al1(ComponentIDs.HEAD_SLIDES.getId());
                    PackParsedDTO parsedDTO23 = packDTO.getParsedDTO();
                    if (parsedDTO23 != null) {
                        headerV2 = parsedDTO23.getHeaderV2();
                    } else {
                        headerV2 = null;
                    }
                    boolean z13 = anchorV4VM.sl1().LIZ;
                    boolean fromCache3 = packDTO.getFromCache();
                    c320600Cal.getClass();
                    final PlayBackEntryVO playBackEntryVOLIZ = C320600Cal.LIZ(playBackFloatEntry, anchorV4HeadVO, headerV2, z13, fromCache3);
                    anchorV4VM.setState(new Function1<AnchorV4State, AnchorV4State>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$handleGetPackOld$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ AnchorV4State invoke(AnchorV4State anchorV4State) {
                            boolean z14;
                            Map<String, SlcElement> templates;
                            ComponentDTO bottomButton2;
                            V4NativeParams nativeParams3;
                            JSONObject jSONObjectLIZLLL;
                            List<String> listLIZIZ;
                            Map<String, Object> mapLIZJ;
                            String strLIZ;
                            BottomNavVO bottomNavVO;
                            TopBannerVO topBannerVO;
                            PendantContainer pendantContainer;
                            GalleryVO galleryVO;
                            HeadMoreVideo moreVideo;
                            C328690Cno global;
                            C328690Cno global2;
                            C328690Cno global3;
                            PageMeta pageMeta7;
                            CommonMeta commonMeta4;
                            List<String> collapseIgnoreList2;
                            Map<String, SlcElement> templates2;
                            ComponentDTO bottomButton3;
                            V4NativeParams nativeParams4;
                            List<ScrollNode> scrollNodes;
                            ComponentDTO halfStrandVO;
                            ComponentDTO smallVideoVO;
                            ComponentDTO topRightControls2;
                            ISlcAdapterItem iSlcAdapterItem;
                            C0CWW c0cww;
                            Long lValueOf;
                            ComponentDTO shopFloatEntry;
                            ComponentDTO pendantInfo;
                            ComponentDTO leftPanGuide;
                            JSONObject jSONObjectLIZLLL2;
                            List<String> listLIZIZ2;
                            Map<String, Object> mapLIZJ2;
                            String strLIZ2;
                            TopNavVO topNavVO;
                            BottomNavVO bottomNavVO2;
                            TopBannerVO topBannerVO2;
                            QuestionnaireEntrance questionnaireEntrance;
                            PendantContainer pendantContainer2;
                            GalleryVO galleryVO2;
                            HeadMoreVideo moreVideo2;
                            C328690Cno global4;
                            C328690Cno global5;
                            C328690Cno global6;
                            PageMeta pageMeta8;
                            CommonMeta commonMeta5;
                            Object next;
                            PageConfig pageConfig4;
                            AnchorV4State setState = anchorV4State;
                            Intrinsics.checkNotNullParameter(setState, "$this$setState");
                            AnchorV4HeadV2VO headerV24 = null;
                            if (z5) {
                                boolean z15 = zLJIIIIZZ2;
                                PackParsedDTO parsedDTO24 = packDTO.getParsedDTO();
                                if (parsedDTO24 != null && (pageConfig4 = parsedDTO24.getPageConfig()) != null) {
                                    collapseIgnoreList2 = pageConfig4.getCollapseIgnoreList();
                                } else {
                                    collapseIgnoreList2 = null;
                                }
                                C326790Ckk c326790Ckk2 = new C326790Ckk(z15, collapseIgnoreList2);
                                List<ISlcAdapterItem> list2 = objectRef.element;
                                anchorV4VM.v2.LIZJ(list2);
                                PackParsedDTO parsedDTO25 = packDTO.getParsedDTO();
                                if (parsedDTO25 != null) {
                                    templates2 = parsedDTO25.getTemplates();
                                } else {
                                    templates2 = null;
                                }
                                C325400CiV c325400CiV2 = BottomButtonVO.Companion;
                                PackParsedDTO parsedDTO26 = packDTO.getParsedDTO();
                                if (parsedDTO26 != null) {
                                    bottomButton3 = parsedDTO26.getBottomButton();
                                } else {
                                    bottomButton3 = null;
                                }
                                AnchorV4Param anchorV4Param3 = anchorV4VM.e;
                                if (anchorV4Param3 != null) {
                                    nativeParams4 = anchorV4Param3.getNativeParams();
                                } else {
                                    nativeParams4 = null;
                                }
                                BottomButtonVO bottomButtonVO = setState.getBottomButtonVO();
                                c325400CiV2.getClass();
                                BottomButtonVO bottomButtonVOLIZ = C325400CiV.LIZ(bottomButton3, nativeParams4, bottomButtonVO);
                                PackParsedDTO parsedDTO27 = packDTO.getParsedDTO();
                                if (parsedDTO27 != null) {
                                    scrollNodes = parsedDTO27.getScrollNodes();
                                } else {
                                    scrollNodes = null;
                                }
                                C326360Ck3 c326360Ck3 = HalfStrandVO.Companion;
                                PackParsedDTO parsedDTO28 = packDTO.getParsedDTO();
                                if (parsedDTO28 != null) {
                                    halfStrandVO = parsedDTO28.getHalfStrandVO();
                                } else {
                                    halfStrandVO = null;
                                }
                                c326360Ck3.getClass();
                                HalfStrandVO halfStrandVOLIZ = C326360Ck3.LIZ(halfStrandVO);
                                C322570Cdw c322570Cdw = SmallVideoWindowVO.Companion;
                                PackParsedDTO parsedDTO29 = packDTO.getParsedDTO();
                                if (parsedDTO29 != null) {
                                    smallVideoVO = parsedDTO29.getSmallVideoVO();
                                } else {
                                    smallVideoVO = null;
                                }
                                c322570Cdw.getClass();
                                SmallVideoWindowVO smallVideoWindowVOLIZ = C322570Cdw.LIZ(smallVideoVO);
                                C320580Caj c320580Caj2 = TopRightControlsVO.Companion;
                                PackParsedDTO parsedDTO30 = packDTO.getParsedDTO();
                                if (parsedDTO30 != null) {
                                    topRightControls2 = parsedDTO30.getTopRightControls();
                                } else {
                                    topRightControls2 = null;
                                }
                                c320580Caj2.getClass();
                                TopRightControlsVO topRightControlsVOLIZ = C320580Caj.LIZ(topRightControls2);
                                AnchorV4VM anchorV4VM3 = anchorV4VM;
                                List<ISlcAdapterItem> componentVOS = setState.getComponentVOS();
                                if (componentVOS != null) {
                                    Iterator<T> it = componentVOS.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            if (next instanceof C0CWW) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    iSlcAdapterItem = (ISlcAdapterItem) next;
                                } else {
                                    iSlcAdapterItem = null;
                                }
                                if (iSlcAdapterItem instanceof C0CWW) {
                                    c0cww = (C0CWW) iSlcAdapterItem;
                                } else {
                                    c0cww = null;
                                }
                                ActivityVO activityVOTl1 = anchorV4VM3.Tl1(c0cww);
                                if (activityVOTl1 != null) {
                                    lValueOf = Long.valueOf(activityVOTl1.getAuctionStatus());
                                } else {
                                    lValueOf = null;
                                }
                                C328710Cnq c328710Cnq = new C328710Cnq(lValueOf);
                                C320590Cak c320590Cak = ShopFloatEntryVO.Companion;
                                PackParsedDTO parsedDTO31 = packDTO.getParsedDTO();
                                if (parsedDTO31 != null) {
                                    shopFloatEntry = parsedDTO31.getShopFloatEntry();
                                } else {
                                    shopFloatEntry = null;
                                }
                                c320590Cak.getClass();
                                ShopFloatEntryVO shopFloatEntryVOLIZ = C320590Cak.LIZ(shopFloatEntry);
                                C326370Ck4 c326370Ck4 = PendantsComponentVO.Companion;
                                PackParsedDTO parsedDTO32 = packDTO.getParsedDTO();
                                if (parsedDTO32 != null) {
                                    pendantInfo = parsedDTO32.getPendantInfo();
                                } else {
                                    pendantInfo = null;
                                }
                                c326370Ck4.getClass();
                                Map<String, PendantsComponentVO> mapLIZ = C326370Ck4.LIZ(pendantInfo);
                                C320530Cae c320530Cae = LeftPanGuideVO.Companion;
                                PackParsedDTO parsedDTO33 = packDTO.getParsedDTO();
                                if (parsedDTO33 != null) {
                                    leftPanGuide = parsedDTO33.getLeftPanGuide();
                                } else {
                                    leftPanGuide = null;
                                }
                                c320530Cae.getClass();
                                LeftPanGuideVO leftPanGuideVOLIZ = C320530Cae.LIZ(leftPanGuide);
                                C328650Cnk c328650CnkLIZ = C328720Cnr.LIZ(packDTO);
                                PackParsedDTO parsedDTO34 = packDTO.getParsedDTO();
                                if (parsedDTO34 != null && (pageMeta8 = parsedDTO34.getPageMeta()) != null && (commonMeta5 = pageMeta8.getCommonMeta()) != null) {
                                    jSONObjectLIZLLL2 = C328180Cmz.LIZLLL(commonMeta5);
                                } else {
                                    jSONObjectLIZLLL2 = null;
                                }
                                PackParsedDTO parsedDTO35 = packDTO.getParsedDTO();
                                if (parsedDTO35 != null && (global6 = parsedDTO35.getGlobal()) != null) {
                                    listLIZIZ2 = global6.LIZIZ();
                                } else {
                                    listLIZIZ2 = null;
                                }
                                PackParsedDTO parsedDTO36 = packDTO.getParsedDTO();
                                if (parsedDTO36 != null && (global5 = parsedDTO36.getGlobal()) != null) {
                                    mapLIZJ2 = global5.LIZJ();
                                } else {
                                    mapLIZJ2 = null;
                                }
                                PackParsedDTO parsedDTO37 = packDTO.getParsedDTO();
                                if (parsedDTO37 != null && (global4 = parsedDTO37.getGlobal()) != null) {
                                    strLIZ2 = global4.LIZ();
                                } else {
                                    strLIZ2 = null;
                                }
                                PackParsedDTO parsedDTO38 = packDTO.getParsedDTO();
                                if (parsedDTO38 != null) {
                                    topNavVO = parsedDTO38.getTopNavVO();
                                } else {
                                    topNavVO = null;
                                }
                                PackParsedDTO parsedDTO39 = packDTO.getParsedDTO();
                                if (parsedDTO39 != null) {
                                    bottomNavVO2 = parsedDTO39.getBottomNavVO();
                                } else {
                                    bottomNavVO2 = null;
                                }
                                PackParsedDTO parsedDTO40 = packDTO.getParsedDTO();
                                if (parsedDTO40 != null) {
                                    topBannerVO2 = parsedDTO40.getTopBannerVO();
                                } else {
                                    topBannerVO2 = null;
                                }
                                PackParsedDTO parsedDTO41 = packDTO.getParsedDTO();
                                if (parsedDTO41 != null) {
                                    questionnaireEntrance = parsedDTO41.getQuestionnaireEntrance();
                                } else {
                                    questionnaireEntrance = null;
                                }
                                C326980Cl3 c326980Cl3LIZ = C328730Cns.LIZ(questionnaireEntrance);
                                C329240Coh c329240Coh = PendantContainerVO.Companion;
                                PackParsedDTO parsedDTO42 = packDTO.getParsedDTO();
                                if (parsedDTO42 != null) {
                                    pendantContainer2 = parsedDTO42.getPendantContainer();
                                } else {
                                    pendantContainer2 = null;
                                }
                                c329240Coh.getClass();
                                PendantContainerVO pendantContainerVOLIZJ = C329240Coh.LIZJ(pendantContainer2);
                                PackParsedDTO parsedDTO43 = packDTO.getParsedDTO();
                                if (parsedDTO43 != null) {
                                    galleryVO2 = parsedDTO43.getGalleryVO();
                                } else {
                                    galleryVO2 = null;
                                }
                                PackParsedDTO parsedDTO44 = packDTO.getParsedDTO();
                                if (parsedDTO44 != null) {
                                    moreVideo2 = parsedDTO44.getMoreVideo();
                                } else {
                                    moreVideo2 = null;
                                }
                                PackParsedDTO parsedDTO45 = packDTO.getParsedDTO();
                                if (parsedDTO45 != null) {
                                    headerV24 = parsedDTO45.getHeaderV2();
                                }
                                return setState.copy(list2, templates2, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, setState.guessUVOS, setState.showGuessULike, bottomButtonVOLIZ, topRightControlsVOLIZ, halfStrandVOLIZ, c326980Cl3LIZ, pendantContainerVOLIZJ, setState.showMoreEntrance, smallVideoWindowVOLIZ, shopFloatEntryVOLIZ, playBackEntryVOLIZ, headerV24, setState.shopRecommends, setState.IFindSameGoods, setState.searchSuggest, scrollNodes, c326790Ckk2, setState.loadingMore, setState.hasMore, c328710Cnq, mapLIZ, leftPanGuideVOLIZ, setState.interactTime, setState.addCartGuide, setState.bottomTipsVisible, c328650CnkLIZ, jSONObjectLIZLLL2, listLIZIZ2, mapLIZJ2, topNavVO, bottomNavVO2, topBannerVO2, setState.titleSingleLineData, galleryVO2, strLIZ2, setState.instantRevisionRecommendData, moreVideo2, setState.containerLayout);
                            }
                            boolean z16 = true;
                            if (anchorV4VM.pl1().LIZLLL > 0) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            AnchorV4VM anchorV4VM4 = anchorV4VM;
                            PackResponseDTO packResponseDTO = packDTO;
                            C326790Ckk collapseInfo = setState.getCollapseInfo();
                            if (collapseInfo == null || !collapseInfo.LIZ) {
                                z16 = false;
                            }
                            List<? extends ISlcAdapterItem> listLIZJ = C326270Cju.LIZJ(anchorV4VM4.dl1(packResponseDTO, z16), setState.getComponentVOS(), z14);
                            anchorV4VM.v2.LIZJ(listLIZJ);
                            Map<String, SlcElement> templates3 = setState.getTemplates();
                            PackParsedDTO parsedDTO46 = packDTO.getParsedDTO();
                            if (parsedDTO46 != null) {
                                templates = parsedDTO46.getTemplates();
                            } else {
                                templates = null;
                            }
                            Map<String, SlcElement> mapLJI = C326270Cju.LJI(templates3, templates);
                            C325400CiV c325400CiV3 = BottomButtonVO.Companion;
                            PackParsedDTO parsedDTO47 = packDTO.getParsedDTO();
                            if (parsedDTO47 != null) {
                                bottomButton2 = parsedDTO47.getBottomButton();
                            } else {
                                bottomButton2 = null;
                            }
                            AnchorV4Param anchorV4Param4 = anchorV4VM.e;
                            if (anchorV4Param4 != null) {
                                nativeParams3 = anchorV4Param4.getNativeParams();
                            } else {
                                nativeParams3 = null;
                            }
                            BottomButtonVO bottomButtonVO2 = setState.getBottomButtonVO();
                            c325400CiV3.getClass();
                            BottomButtonVO bottomButtonVOLIZ2 = C325400CiV.LIZ(bottomButton2, nativeParams3, bottomButtonVO2);
                            PackParsedDTO parsedDTO48 = packDTO.getParsedDTO();
                            if (parsedDTO48 != null && (pageMeta7 = parsedDTO48.getPageMeta()) != null && (commonMeta4 = pageMeta7.getCommonMeta()) != null) {
                                jSONObjectLIZLLL = C328180Cmz.LIZLLL(commonMeta4);
                            } else {
                                jSONObjectLIZLLL = null;
                            }
                            PackParsedDTO parsedDTO49 = packDTO.getParsedDTO();
                            if (parsedDTO49 != null && (global3 = parsedDTO49.getGlobal()) != null) {
                                listLIZIZ = global3.LIZIZ();
                            } else {
                                listLIZIZ = null;
                            }
                            PackParsedDTO parsedDTO50 = packDTO.getParsedDTO();
                            if (parsedDTO50 != null && (global2 = parsedDTO50.getGlobal()) != null) {
                                mapLIZJ = global2.LIZJ();
                            } else {
                                mapLIZJ = null;
                            }
                            PackParsedDTO parsedDTO51 = packDTO.getParsedDTO();
                            if (parsedDTO51 != null && (global = parsedDTO51.getGlobal()) != null) {
                                strLIZ = global.LIZ();
                            } else {
                                strLIZ = null;
                            }
                            PackParsedDTO parsedDTO52 = packDTO.getParsedDTO();
                            if (parsedDTO52 != null) {
                                bottomNavVO = parsedDTO52.getBottomNavVO();
                            } else {
                                bottomNavVO = null;
                            }
                            PackParsedDTO parsedDTO53 = packDTO.getParsedDTO();
                            if (parsedDTO53 != null) {
                                topBannerVO = parsedDTO53.getTopBannerVO();
                            } else {
                                topBannerVO = null;
                            }
                            C329240Coh c329240Coh2 = PendantContainerVO.Companion;
                            PackParsedDTO parsedDTO54 = packDTO.getParsedDTO();
                            if (parsedDTO54 != null) {
                                pendantContainer = parsedDTO54.getPendantContainer();
                            } else {
                                pendantContainer = null;
                            }
                            c329240Coh2.getClass();
                            PendantContainerVO pendantContainerVOLIZJ2 = C329240Coh.LIZJ(pendantContainer);
                            GalleryVO galleryVO3 = setState.getGalleryVO();
                            PackParsedDTO parsedDTO55 = packDTO.getParsedDTO();
                            if (parsedDTO55 != null) {
                                galleryVO = parsedDTO55.getGalleryVO();
                            } else {
                                galleryVO = null;
                            }
                            C326270Cju.LIZLLL(galleryVO3, galleryVO);
                            PackParsedDTO parsedDTO56 = packDTO.getParsedDTO();
                            if (parsedDTO56 != null) {
                                moreVideo = parsedDTO56.getMoreVideo();
                            } else {
                                moreVideo = null;
                            }
                            PackParsedDTO parsedDTO57 = packDTO.getParsedDTO();
                            if (parsedDTO57 != null) {
                                headerV24 = parsedDTO57.getHeaderV2();
                            }
                            return setState.copy(listLIZJ, mapLJI, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, setState.guessUVOS, setState.showGuessULike, bottomButtonVOLIZ2, setState.topRightControlsVO, setState.halfStrandVO, setState.questionnaireEntrance, pendantContainerVOLIZJ2, setState.showMoreEntrance, setState.smallVideoWindowVO, setState.shopFloatEntry, setState.playBackEntryVO, headerV24, setState.shopRecommends, setState.IFindSameGoods, setState.searchSuggest, setState.scrollNodes, setState.collapseInfo, setState.loadingMore, setState.hasMore, setState.lastPageState, setState.pendantsVOS, setState.leftPanGuideVO, setState.interactTime, setState.addCartGuide, setState.bottomTipsVisible, setState.globalAction, jSONObjectLIZLLL, listLIZIZ, mapLIZJ, setState.topNavVO, bottomNavVO, topBannerVO, setState.titleSingleLineData, galleryVO, strLIZ, setState.instantRevisionRecommendData, moreVideo, setState.containerLayout);
                        }
                    });
                }
                anchorV4VM.withState(new Function1<AnchorV4State, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$updateHasSpecImage$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AnchorV4State anchorV4State) {
                        boolean z132;
                        List<String> skuTabs;
                        AnchorV4State it = anchorV4State;
                        Intrinsics.checkNotNullParameter(it, "it");
                        List<ISlcAdapterItem> componentVOS = it.getComponentVOS();
                        if (componentVOS != null) {
                            AnchorV4VM anchorV4VM22 = this.this$0;
                            for (ISlcAdapterItem iSlcAdapterItem : componentVOS) {
                                boolean z14 = false;
                                if (iSlcAdapterItem instanceof AnchorV4HeadVO) {
                                    List<SlidesGroup> skuTabItems = ((AnchorV4HeadVO) iSlcAdapterItem).getSkuTabItems();
                                    if (skuTabItems == null || skuTabItems.isEmpty()) {
                                        z14 = true;
                                    }
                                    anchorV4VM22.p1 = !z14;
                                } else if (iSlcAdapterItem instanceof AnchorV4HeadV2VO) {
                                    AnchorV4HeadV2VO anchorV4HeadV2VO = (AnchorV4HeadV2VO) iSlcAdapterItem;
                                    HeaderPreviewMeta previewMeta = anchorV4HeadV2VO.getPreviewMeta();
                                    if (previewMeta != null && (skuTabs = previewMeta.getSkuTabs()) != null && !skuTabs.isEmpty()) {
                                        z132 = false;
                                    } else {
                                        z132 = true;
                                    }
                                    anchorV4VM22.p1 = !z132;
                                    C328220Cn3 c328220Cn3Pl132 = anchorV4VM22.pl1();
                                    if (anchorV4HeadV2VO.getSizeType() == 1) {
                                        z14 = true;
                                    }
                                    c328220Cn3Pl132.LJIILLIIL = z14;
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
                PackParsedDTO parsedDTO24 = packDTO.getParsedDTO();
                if (parsedDTO24 != null) {
                    pageMeta6 = parsedDTO24.getPageMeta();
                }
                anchorV4VM.om1(pageMeta6);
                anchorV4VM.withState(new Function1<AnchorV4State, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$checkAuctionPolling$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AnchorV4State anchorV4State) {
                        ISlcAdapterItem iSlcAdapterItem;
                        C0CWW c0cww;
                        Long lValueOf;
                        Disposable disposable;
                        CommonMeta commonMeta4;
                        Object next;
                        AnchorV4State state = anchorV4State;
                        Intrinsics.checkNotNullParameter(state, "state");
                        AnchorV4VM anchorV4VM22 = this.this$0;
                        List<ISlcAdapterItem> componentVOS = state.getComponentVOS();
                        final ActivityVO activityInfo2 = null;
                        if (componentVOS != null) {
                            Iterator<T> it = componentVOS.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (next instanceof C0CWW) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            iSlcAdapterItem = (ISlcAdapterItem) next;
                        } else {
                            iSlcAdapterItem = null;
                        }
                        if (iSlcAdapterItem instanceof C0CWW) {
                            c0cww = (C0CWW) iSlcAdapterItem;
                        } else {
                            c0cww = null;
                        }
                        ActivityVO activityVOTl1 = anchorV4VM22.Tl1(c0cww);
                        if (activityVOTl1 != null) {
                            lValueOf = Long.valueOf(activityVOTl1.getAuctionStatus());
                        } else {
                            lValueOf = null;
                        }
                        if ((lValueOf == null || (lValueOf.longValue() != 2 && lValueOf.longValue() != 1)) && (disposable = this.this$0.u) != null && (!disposable.isDisposed())) {
                            disposable.dispose();
                        }
                        PageMeta pageMeta7 = this.this$0.j;
                        if (pageMeta7 != null && (commonMeta4 = pageMeta7.getCommonMeta()) != null) {
                            activityInfo2 = commonMeta4.getActivityInfo();
                        }
                        this.this$0.Rl1(activityInfo2);
                        final AnchorV4VM anchorV4VM3 = this.this$0;
                        anchorV4VM3.getClass();
                        if (activityInfo2 != null && activityInfo2.isGroupBuying()) {
                            final long j = 15;
                            anchorV4VM3.withState(new AnchorV4VM$clientStorage$1(new Function1<C321040CbT, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$pollingDynamicIfAuction$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(C321040CbT c321040CbT) {
                                    C321040CbT clientStorage = c321040CbT;
                                    Intrinsics.checkNotNullParameter(clientStorage, "clientStorage");
                                    anchorV4VM3.Sl1(j);
                                    return Unit.INSTANCE;
                                }
                            }, anchorV4VM3));
                        }
                        return Unit.INSTANCE;
                    }
                });
                anchorV4VM.fm1();
                anchorV4VM.withState(new Function1<AnchorV4State, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$startPossibleTicker$1
                    {
                        super(1);
                    }

                    /* JADX WARN: Type inference failed for: r12v0, types: [X.0CiB] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AnchorV4State anchorV4State) {
                        Object obj;
                        long countdownInterval;
                        Object next;
                        AnchorV4State it = anchorV4State;
                        Intrinsics.checkNotNullParameter(it, "it");
                        AnchorV4VM anchorV4VM22 = this.this$0;
                        List<ISlcAdapterItem> componentVOS = it.getComponentVOS();
                        C0CWW c0cww = null;
                        if (componentVOS != null) {
                            Iterator<T> it2 = componentVOS.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    if (next instanceof C0CWW) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            obj = (ISlcAdapterItem) next;
                        } else {
                            obj = null;
                        }
                        if (obj instanceof C0CWW) {
                            c0cww = (C0CWW) obj;
                        }
                        ActivityVO activityVOTl1 = anchorV4VM22.Tl1(c0cww);
                        if (activityVOTl1 != null) {
                            final AnchorV4VM anchorV4VM3 = this.this$0;
                            C323990CgE c323990CgE = C323990CgE.LIZ;
                            ?? r12 = new SecKillCountDownTimer.CountDownTimerListener() { // from class: X.0CiB
                                @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
                                public final void onFinish() {
                                    for (SecKillCountDownTimer.CountDownTimerListener countDownTimerListener : anchorV4VM3.f7052J) {
                                        if (countDownTimerListener != null) {
                                            countDownTimerListener.onFinish();
                                        }
                                    }
                                }

                                @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
                                public final void onStart() {
                                    for (SecKillCountDownTimer.CountDownTimerListener countDownTimerListener : anchorV4VM3.f7052J) {
                                        if (countDownTimerListener != null) {
                                            countDownTimerListener.onStart();
                                        }
                                    }
                                }

                                @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
                                public final void onTick(long j) {
                                    AnchorV4VM anchorV4VM4 = anchorV4VM3;
                                    anchorV4VM4.w = true;
                                    for (SecKillCountDownTimer.CountDownTimerListener countDownTimerListener : anchorV4VM4.f7052J) {
                                        if (countDownTimerListener != null) {
                                            countDownTimerListener.onTick(j);
                                        }
                                    }
                                    anchorV4VM3.w = false;
                                }
                            };
                            ActivityTime activityTime2 = activityVOTl1.getActivityTime();
                            if (activityTime2 != null) {
                                countdownInterval = activityTime2.getCountdownInterval();
                            } else {
                                countdownInterval = 1000;
                            }
                            c323990CgE.getClass();
                            Intrinsics.checkNotNullParameter(anchorV4VM3, "anchorV4VM");
                            ActivityTime activityTime3 = activityVOTl1.getActivityTime();
                            if (activityTime3 != null) {
                                C323990CgE.LIZIZ = activityTime3.getServerTime() - (SystemClock.elapsedRealtime() / 1000);
                                if (activityTime3.getServerTime() > 0 && activityTime3.getPreStartTime() > 0 && activityTime3.getStartTime() > 0 && activityTime3.getEndTime() > 0) {
                                    if (activityTime3.getServerTime() >= activityTime3.getPreStartTime() && activityTime3.getServerTime() <= activityTime3.getEndTime()) {
                                        if (activityTime3.getServerTime() >= activityTime3.getPreStartTime() && activityTime3.getServerTime() < activityTime3.getStartTime()) {
                                            long startTime = activityTime3.getStartTime();
                                            c323990CgE.getClass();
                                            C323990CgE.LIZ(anchorV4VM3, startTime, r12, countdownInterval);
                                        } else if (activityTime3.getServerTime() >= activityTime3.getStartTime() && activityTime3.getServerTime() < activityTime3.getEndTime()) {
                                            long endTime = activityTime3.getEndTime();
                                            c323990CgE.getClass();
                                            C323990CgE.LIZ(anchorV4VM3, endTime, r12, countdownInterval);
                                        }
                                    }
                                } else if (activityTime3.getPreStartTime() <= 0 && activityTime3.getEndTime() > 0 && activityTime3.getStartTime() <= 0) {
                                    if (activityTime3.getServerTime() < activityTime3.getEndTime()) {
                                        long endTime2 = activityTime3.getEndTime();
                                        c323990CgE.getClass();
                                        C323990CgE.LIZ(anchorV4VM3, endTime2, r12, countdownInterval);
                                    }
                                } else if (activityTime3.getPreStartTime() <= 0 && activityTime3.getEndTime() <= 0) {
                                    if (activityTime3.getStartTime() >= activityTime3.getServerTime()) {
                                        long startTime2 = activityTime3.getStartTime();
                                        c323990CgE.getClass();
                                        C323990CgE.LIZ(anchorV4VM3, startTime2, r12, countdownInterval);
                                    }
                                } else if (activityTime3.getServerTime() > 0 && activityTime3.getStartTime() > 0 && activityTime3.getEndTime() > 0 && activityTime3.getPreStartTime() <= 0) {
                                    if (activityTime3.getStartTime() < activityTime3.getServerTime() && activityTime3.getServerTime() < activityTime3.getEndTime()) {
                                        long endTime3 = activityTime3.getEndTime();
                                        c323990CgE.getClass();
                                        C323990CgE.LIZ(anchorV4VM3, endTime3, r12, countdownInterval);
                                    }
                                } else if (activityTime3.getPreStartTime() > 0 && activityTime3.getServerTime() > 0 && activityTime3.getStartTime() <= 0 && activityTime3.getEndTime() <= 0 && activityTime3.getPreStartTime() >= activityTime3.getServerTime()) {
                                    long preStartTime = activityTime3.getPreStartTime();
                                    c323990CgE.getClass();
                                    C323990CgE.LIZ(anchorV4VM3, preStartTime, r12, countdownInterval);
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
                anchorV4VM.Yk1(packDTO, z);
                anchorV4VM.Vl1();
            }
            PdContext pdContext2 = anchorV4VM.L;
            if (pdContext2 != null && (c328640Cnj = pdContext2.LJIIIZ) != null && (interfaceC333710Cvu = c328640Cnj.LIZIZ) != null) {
                interfaceC333710Cvu.LIZLLL(packDTO);
            }
            if (anchorV4VM.pl1().LIZLLL == 0) {
                C0D0X.LIZJ("render", "start", null, false, null);
            }
        }
    }

    public final void Ll1(boolean z, boolean z2, Integer num, Integer num2) {
        Iterator<InterfaceC328350CnG> it = this.H1.iterator();
        while (it.hasNext()) {
            it.next().m3(z, z2, num, num2);
        }
    }

    public final void cl1(AnchorV4Param anchorV4Param, InterfaceC327280ClX ability, InterfaceC322940CeX dependency, boolean z, boolean z2) {
        AnchorV4Param anchorV4Param2;
        V4NativeParams nativeParams;
        IPageStateListenerHelper iPageStateListenerHelperCreatePageStateListenerHelper;
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        if (anchorV4Param != null) {
            this.c = anchorV4Param.getSessionId();
            this.e = anchorV4Param;
            this.P2.LIZIZ(anchorV4Param.getSessionId());
            this.G3.LIZIZ = anchorV4Param.getSessionId();
        }
        sl1().LIZ = z;
        this.l = ability;
        this.f7056m = dependency;
        if (BusinessSample.getIESEC_NEW_GOODS_DETAIL_VIEW_CACHE()) {
            C283950Axq c283950Axq = C283950Axq.LIZIZ;
            LifecycleOwner lifecycleOwner = dependency.obtainLifecycleOwner();
            c283950Axq.getClass();
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            c283950Axq.LIZ.put(lifecycleOwner, new C283880Axj(lifecycleOwner));
        }
        if (!z2 && (anchorV4Param2 = this.e) != null && (nativeParams = anchorV4Param2.getNativeParams()) != null) {
            IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
            if (iECCommonService != null) {
                iPageStateListenerHelperCreatePageStateListenerHelper = iECCommonService.createPageStateListenerHelper(nativeParams.getPageStateListenerId(), nativeParams.getPageStateListenerExtra());
            } else {
                iPageStateListenerHelperCreatePageStateListenerHelper = null;
            }
            this.G2 = iPageStateListenerHelperCreatePageStateListenerHelper;
        }
        C329320Cop c329320CopTl1 = tl1();
        Map<String, Boolean> map = C329320Cop.LJIILJJIL;
        boolean zLIZ = c329320CopTl1.LIZ.LIZ();
        if (C329330Coq.LIZ()) {
            zLIZ = true;
        }
        c329320CopTl1.LJ = Boolean.valueOf(zLIZ);
    }
}
