package kotlin.jvm.internal;

import X.AbstractC356710Dru;
import X.C0D0O;
import X.C0D4L;
import X.C0DAQ;
import X.C0DAT;
import X.C0DAU;
import X.C0E05;
import X.C0E07;
import X.C0E09;
import X.C0E0O;
import X.C0E16;
import X.C0E17;
import X.C0E1F;
import X.C0E5M;
import X.C0E62;
import X.C0E66;
import X.C0E67;
import X.C0E6D;
import X.C0E6E;
import X.C0E6Q;
import X.C0E6Y;
import X.C0E7C;
import X.C0E7I;
import X.C1829950xby;
import X.C319420CXh;
import X.C322170CdI;
import X.C325630Cis;
import X.C327490Cls;
import X.C332620Cu9;
import X.C334320Cwt;
import X.C335420Cyf;
import X.C335740CzB;
import X.C337620D5h;
import X.C337890D6i;
import X.C341770DLg;
import X.C348050Ddw;
import X.C349910Dgw;
import X.C349920Dgx;
import X.C351480DjT;
import X.C352130DkW;
import X.C353200DmF;
import X.C355940Dqf;
import X.C356100Dqv;
import X.C357840Dtj;
import X.C357980Dtx;
import X.C358020Du1;
import X.C358040Du3;
import X.C358600Dux;
import X.C358940DvV;
import X.C361630Dzq;
import X.C361670Dzu;
import X.C361810E0i;
import X.C361820E0j;
import X.C361850E0m;
import X.C361860E0n;
import X.C361960E0x;
import X.C599702Fk;
import X.HandlerC361110Dz0;
import X.HandlerC361120Dz1;
import X.InterfaceC319430CXi;
import X.InterfaceC321340Cbx;
import X.InterfaceC321930Ccu;
import X.InterfaceC338530D8u;
import X.InterfaceC341800DLj;
import X.InterfaceC354600DoV;
import X.RunnableC337900D6j;
import X.ViewOnLayoutChangeListenerC327030Cl8;
import X.ViewTreeObserverOnGlobalLayoutListenerC326990Cl4;
import Y.AConsumerS95S0100000_7;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.anchorv3.AnchorV3TrackerHelper$postEvent$2;
import com.bytedance.android.ec.core.anchorv3.AnchorV3TrackerHelper$postEvent$3;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.BuyNowMonitorContext;
import com.bytedance.android.ec.model.response.anchorv3.PromotionAdditionModulesInfoDTO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.sku.SkuExtraData;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor;
import com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ec.yata.event.ability.request.RequestEventSubscribe;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ec.yata.store.frontier.YataFrontierMessageDispatcher;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager;
import com.bytedance.android.ecom.arch.slice.render.elements.list.SlcListElementAdapter;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.detail.widget.VideoHolder;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv4.bottom.AddCartMeta;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonComponent;
import com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.elements.MediaBoxElement;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.AnchorV4PlaybackArea;
import com.bytedance.android.shopping.anchorv4.helper.BasePdpAddCartAnimation;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.MediaBoxElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.head.ScrollMoreText;
import com.bytedance.android.shopping.anchorv4.voavhs.head.more.AnchorV4LoadMoreRecyclerView;
import com.bytedance.android.shopping.buynow.yata.abilities.BuyNowYataPageCallbackImpl;
import com.bytedance.android.shopping.collect.monitor.duration.CollectYataFirstScreenDurationMonitor;
import com.bytedance.android.shopping.collect.monitor.duration.CollectYataFirstScreenPoint;
import com.bytedance.android.shopping.collect.util.CollectCommonLog;
import com.bytedance.android.shopping.data.api.ChainPoint;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.new_cart.eventcenter.event.invalidrecommend.AddToCart;
import com.bytedance.android.shopping.new_cart.eventcenter.event.invalidrecommend.FindMore;
import com.bytedance.android.shopping.new_cart.eventcenter.event.invalidrecommend.ProductClick;
import com.bytedance.android.shopping.new_cart.router.NewNativeCartRouter;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonDelayFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonDoOnceFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonToTabFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonUseBridgeFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderSelfRegisterBridgeFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderSelfScrollMainListFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderSelfUnregisterBridgeFunction;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.FirstScreenPoint;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitor;
import com.bytedance.android.shopping.orderlist.common.repo.OrderCommonRepository;
import com.bytedance.android.shopping.orderlist.common.repo.OrderCommonYataRequest;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.widgets.state.ShowBarType;
import com.bytedance.android.shopping.orderlist.common.yata.abilities.OrderCommonYataPageCallbackImpl;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRequestType;
import com.bytedance.android.shopping.orderlist.list.network.OrderListRequestViewModel;
import com.bytedance.android.shopping.orderlist.list.slice.elements.oftenbuy.OrderListOftenBuyListViewManager;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchRequestType;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultActivity;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultRefreshHelper;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultStateController;
import com.bytedance.android.shopping.orderlist.search.starter.OrderSearchResultParams;
import com.bytedance.android.shopping.orderlist.search.viewmodel.OrderSearchResultViewModel;
import com.bytedance.android.shopping.sameproduct.model.SameProductPageParams;
import com.bytedance.android.shopping.sameproduct.viewmodel.SameProductViewModel;
import com.bytedance.android.shopping.sku.common.monitor.duration.SkuYataFirstScreenDurationMonitor;
import com.bytedance.android.shopping.sku.common.monitor.duration.SkuYataFirstScreenPoint;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonThreadUtils;
import com.bytedance.android.shopping.sku.inner.function.base.SkuYataAutoApplyCouponFunction;
import com.bytedance.android.shopping.sku.inner.function.base.SkuYataDelayFunction;
import com.bytedance.android.shopping.sku.inner.repo.SkuYataApi;
import com.bytedance.android.shopping.utils.AnchorV4ToastUtil;
import com.bytedance.android.shopping.yata.frontier.YataFrontierManager;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.lifecycle.WindowPrefMonitorLifecycle;
import com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider;
import com.bytedance.android.window.shop.repository.dto.WindowHeaderResponseDTO;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.jedi.arch.ExtensionsKt;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.widget.Widget;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public class ALambdaS281S0300000_7 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(AbstractC356710Dru abstractC356710Dru, AbstractC356710Dru<?, ?> abstractC356710Dru2, InterfaceC354600DoV interfaceC354600DoV, IPopupConfig iPopupConfig) {
        super(0);
        this.$t = iPopupConfig;
        this.l1 = abstractC356710Dru;
        this.l2 = abstractC356710Dru2;
        this.l0 = interfaceC354600DoV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(AbstractC356710Dru abstractC356710Dru, AbstractC356710Dru<?, ?> abstractC356710Dru2, InterfaceC354600DoV interfaceC354600DoV, Map<String, ? extends View> map) {
        super(0);
        this.$t = map;
        this.l1 = abstractC356710Dru;
        this.l2 = abstractC356710Dru2;
        this.l0 = interfaceC354600DoV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(AbstractC356710Dru abstractC356710Dru, AbstractC356710Dru<?, ?> abstractC356710Dru2, C358600Dux c358600Dux, C356100Dqv c356100Dqv) {
        super(0);
        this.$t = c356100Dqv;
        this.l0 = abstractC356710Dru;
        this.l1 = abstractC356710Dru2;
        this.l2 = c358600Dux;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(C0E05 c0e05, OrderSearchResultViewModel orderSearchResultViewModel, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0e05;
        this.l2 = orderSearchResultViewModel;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(C0E09 c0e09, OrderListRequestViewModel orderListRequestViewModel, C0E07 c0e07, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0e09;
        this.l2 = orderListRequestViewModel;
        this.l0 = c0e07;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(C361850E0m c361850E0m, OrderListRequestType orderListRequestType, SlcRenderContext slcRenderContext, int i) {
        super(0);
        this.$t = i;
        this.l2 = c361850E0m;
        this.l1 = orderListRequestType;
        this.l0 = slcRenderContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(C0E62 c0e62, C0E62 c0e622, AddToCart addToCart, Ref.ObjectRef<C0E66> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l0 = c0e62;
        this.l2 = c0e622;
        this.l1 = addToCart;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(C0E62 c0e62, C0E62 c0e622, FindMore findMore, Ref.ObjectRef<C0E66> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l0 = c0e62;
        this.l2 = c0e622;
        this.l1 = findMore;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(C0E62 c0e62, C0E62 c0e622, ProductClick productClick, Ref.ObjectRef<C0E66> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l0 = c0e62;
        this.l2 = c0e622;
        this.l1 = productClick;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(C0E62 c0e62, C0E62 c0e622, OrderCommonDelayFunction orderCommonDelayFunction, Function1<? super C0E66, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = c0e62;
        this.l2 = c0e622;
        this.l0 = orderCommonDelayFunction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(C0E62 c0e62, C0E62 c0e622, OrderCommonDoOnceFunction orderCommonDoOnceFunction, Function1<? super C0E66, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = c0e62;
        this.l2 = c0e622;
        this.l0 = orderCommonDoOnceFunction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(C0E62 c0e62, C0E62 c0e622, OrderCommonToTabFunction orderCommonToTabFunction, Ref.ObjectRef<Pair<Boolean, String>> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l0 = c0e62;
        this.l2 = c0e622;
        this.l1 = orderCommonToTabFunction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(C0E62 c0e62, C0E62 c0e622, OrderSelfScrollMainListFunction orderSelfScrollMainListFunction, Function1<? super C0E66, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = c0e62;
        this.l2 = c0e622;
        this.l0 = orderSelfScrollMainListFunction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(C0E62 c0e62, C0E62 c0e622, SkuYataDelayFunction skuYataDelayFunction, Function1<? super C0E66, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = c0e62;
        this.l2 = c0e622;
        this.l0 = skuYataDelayFunction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(C0E62 c0e62, C0E62 c0e622, Function1<? super C0E66, Unit> function1, OrderCommonUseBridgeFunction orderCommonUseBridgeFunction) {
        super(0);
        this.$t = orderCommonUseBridgeFunction;
        this.l1 = c0e62;
        this.l0 = c0e622;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(C0E62 c0e62, C0E62 c0e622, Function1<? super C0E66, Unit> function1, OrderSelfRegisterBridgeFunction orderSelfRegisterBridgeFunction) {
        super(0);
        this.$t = orderSelfRegisterBridgeFunction;
        this.l1 = c0e62;
        this.l0 = c0e622;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(C0E62 c0e62, C0E62 c0e622, Function1<? super C0E66, Unit> function1, OrderSelfUnregisterBridgeFunction orderSelfUnregisterBridgeFunction) {
        super(0);
        this.$t = orderSelfUnregisterBridgeFunction;
        this.l1 = c0e62;
        this.l0 = c0e622;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(C1829950xby c1829950xby, C0E7C c0e7c, YataStoreData yataStoreData, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1829950xby;
        this.l0 = c0e7c;
        this.l1 = yataStoreData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(Context context, C341770DLg c341770DLg, InterfaceC341800DLj interfaceC341800DLj, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l2 = c341770DLg;
        this.l1 = interfaceC341800DLj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(View view, BottomButtonComponent bottomButtonComponent, AddCartMeta addCartMeta, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l2 = bottomButtonComponent;
        this.l0 = addCartMeta;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(Fragment fragment, T t2, Function0<String> function0, KClass<VM> kClass) {
        super(0);
        this.$t = kClass;
        this.l1 = fragment;
        this.l0 = t2;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(Fragment fragment, KClass kClass, KClass kClass2, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = kClass;
        this.l2 = kClass2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(PromotionProductStruct promotionProductStruct, View view, ProductFeedViewModel productFeedViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = promotionProductStruct;
        this.l1 = view;
        this.l2 = productFeedViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(PromotionProductStruct promotionProductStruct, FragmentActivity fragmentActivity, SameProductViewModel sameProductViewModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = promotionProductStruct;
        this.l0 = fragmentActivity;
        this.l2 = sameProductViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(AbsPerfMonitor absPerfMonitor, Ref.LongRef longRef, Ref.LongRef longRef2, int i) {
        super(0);
        this.$t = i;
        this.l2 = absPerfMonitor;
        this.l1 = longRef;
        this.l0 = longRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(Strategy strategy, Object obj, C353200DmF c353200DmF, int i) {
        super(0);
        this.$t = i;
        this.l2 = strategy;
        this.l1 = obj;
        this.l0 = c353200DmF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(RequestEventSubscribe requestEventSubscribe, C0E62 c0e62, Function1 function1, int i) {
        super(0);
        this.$t = i;
        this.l2 = requestEventSubscribe;
        this.l1 = c0e62;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(BaseSlcViewGroupManager baseSlcViewGroupManager, ViewGroup viewGroup, List list, int i) {
        super(0);
        this.$t = i;
        this.l2 = baseSlcViewGroupManager;
        this.l1 = viewGroup;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(SlcListElementAdapter slcListElementAdapter, SlcListElementAdapter slcListElementAdapter2, Map<String, ? extends Object> map, OrderListOftenBuyListViewManager orderListOftenBuyListViewManager) {
        super(0);
        this.$t = orderListOftenBuyListViewManager;
        this.l0 = slcListElementAdapter;
        this.l1 = slcListElementAdapter2;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(ConfigPageAdapterComponent configPageAdapterComponent, RecyclerView recyclerView, ViewTreeObserverOnGlobalLayoutListenerC326990Cl4 viewTreeObserverOnGlobalLayoutListenerC326990Cl4, int i) {
        super(0);
        this.$t = i;
        this.l2 = configPageAdapterComponent;
        this.l1 = recyclerView;
        this.l0 = viewTreeObserverOnGlobalLayoutListenerC326990Cl4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(ConfigPageAdapterComponent configPageAdapterComponent, ConfigPageAdapterComponent configPageAdapterComponent2, List<ISlcAdapterItem> list, C327490Cls c327490Cls) {
        super(0);
        this.$t = c327490Cls;
        this.l2 = configPageAdapterComponent;
        this.l1 = configPageAdapterComponent2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(MediaBoxElement mediaBoxElement, MediaBoxElementView mediaBoxElementView, VideoHolder videoHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = mediaBoxElement;
        this.l2 = mediaBoxElementView;
        this.l1 = videoHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(AnchorV4LoadMoreRecyclerView anchorV4LoadMoreRecyclerView, C322170CdI c322170CdI, ScrollMoreText scrollMoreText, int i) {
        super(0);
        this.$t = i;
        this.l1 = anchorV4LoadMoreRecyclerView;
        this.l2 = c322170CdI;
        this.l0 = scrollMoreText;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(BuyNowYataPageCallbackImpl buyNowYataPageCallbackImpl, Strategy strategy, C358600Dux c358600Dux, int i) {
        super(0);
        this.$t = i;
        this.l2 = buyNowYataPageCallbackImpl;
        this.l1 = strategy;
        this.l0 = c358600Dux;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(CollectYataFirstScreenDurationMonitor collectYataFirstScreenDurationMonitor, CollectYataFirstScreenPoint collectYataFirstScreenPoint, Long l, int i) {
        super(0);
        this.$t = i;
        this.l2 = collectYataFirstScreenDurationMonitor;
        this.l0 = collectYataFirstScreenPoint;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(IECBuyNowService iECBuyNowService, IECBuyNowService iECBuyNowService2, Ref.ObjectRef<IChainMonitor> objectRef, ActionUIContext actionUIContext) {
        super(0);
        this.$t = actionUIContext;
        this.l1 = iECBuyNowService;
        this.l2 = iECBuyNowService2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(ProductFeedViewModel productFeedViewModel, PromotionProductStruct promotionProductStruct, View view, int i) {
        super(0);
        this.$t = i;
        this.l2 = productFeedViewModel;
        this.l0 = promotionProductStruct;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(NewNativeCartRouter newNativeCartRouter, Context context, Uri uri, int i) {
        super(0);
        this.$t = i;
        this.l2 = newNativeCartRouter;
        this.l0 = context;
        this.l1 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(OrderCommonYataPageCallbackImpl orderCommonYataPageCallbackImpl, Strategy strategy, C358600Dux c358600Dux, int i) {
        super(0);
        this.$t = i;
        this.l2 = orderCommonYataPageCallbackImpl;
        this.l1 = strategy;
        this.l0 = c358600Dux;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(OrderSearchResultActivity orderSearchResultActivity, Bundle bundle, PersistableBundle persistableBundle, int i) {
        super(0);
        this.$t = i;
        this.l2 = orderSearchResultActivity;
        this.l1 = bundle;
        this.l0 = persistableBundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(OrderSearchResultStateController orderSearchResultStateController, OrderSearchRequestType orderSearchRequestType, SlcRenderContext slcRenderContext, int i) {
        super(0);
        this.$t = i;
        this.l2 = orderSearchResultStateController;
        this.l1 = orderSearchRequestType;
        this.l0 = slcRenderContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(SkuYataFirstScreenDurationMonitor skuYataFirstScreenDurationMonitor, SkuYataFirstScreenPoint skuYataFirstScreenPoint, Long l, int i) {
        super(0);
        this.$t = i;
        this.l2 = skuYataFirstScreenDurationMonitor;
        this.l0 = skuYataFirstScreenPoint;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(SkuYataAutoApplyCouponFunction skuYataAutoApplyCouponFunction, SkuYataAutoApplyCouponFunction skuYataAutoApplyCouponFunction2, C0E62 c0e62, Function1<? super C0E66, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = skuYataAutoApplyCouponFunction;
        this.l1 = skuYataAutoApplyCouponFunction2;
        this.l0 = c0e62;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(YataFrontierManager yataFrontierManager, DownLinkData downLinkData, WsChannelMsg wsChannelMsg, int i) {
        super(0);
        this.$t = i;
        this.l2 = yataFrontierManager;
        this.l0 = downLinkData;
        this.l1 = wsChannelMsg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(WindowTabInfoProvider windowTabInfoProvider, WindowPrefMonitorLifecycle windowPrefMonitorLifecycle, ECWindowParam eCWindowParam, int i) {
        super(0);
        this.$t = i;
        this.l0 = windowTabInfoProvider;
        this.l2 = windowPrefMonitorLifecycle;
        this.l1 = eCWindowParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(WindowHeaderResponseDTO windowHeaderResponseDTO, WindowPrefMonitorLifecycle windowPrefMonitorLifecycle, ECWindowParam eCWindowParam, int i) {
        super(0);
        this.$t = i;
        this.l0 = windowHeaderResponseDTO;
        this.l2 = windowPrefMonitorLifecycle;
        this.l1 = eCWindowParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(ICaptureSessionContext iCaptureSessionContext, ICaptureSessionContext iCaptureSessionContext2, ICaptureSessionContext iCaptureSessionContext3, int i) {
        super(0);
        this.$t = i;
        this.l2 = iCaptureSessionContext;
        this.l0 = iCaptureSessionContext2;
        this.l1 = iCaptureSessionContext3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(JediViewHolder jediViewHolder, JediViewHolder jediViewHolder2, Function0<String> function0, KClass<JediViewModel<Object>> kClass) {
        super(0);
        this.$t = kClass;
        this.l1 = jediViewHolder;
        this.l0 = jediViewHolder2;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(SsResponse ssResponse, SsResponse<String> ssResponse2, Ref.LongRef longRef, OrderListRequestViewModel orderListRequestViewModel) {
        super(0);
        this.$t = orderListRequestViewModel;
        this.l0 = ssResponse;
        this.l1 = ssResponse2;
        this.l2 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(Function0 function0, Function0<Unit> function02, View view, BasePdpAddCartAnimation basePdpAddCartAnimation) {
        super(0);
        this.$t = basePdpAddCartAnimation;
        this.l0 = function0;
        this.l1 = function02;
        this.l2 = view;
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
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        C0E7C c0e7c = (C0E7C) aLambdaS281S0300000_7.l0;
        if (c0e7c != null) {
            c0e7c.LIZIZ(C0E7I.LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        ((AbstractC356710Dru) aLambdaS281S0300000_7.l1).LJIILL((InterfaceC354600DoV) aLambdaS281S0300000_7.l2, (Map) aLambdaS281S0300000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        ((AbstractC356710Dru) aLambdaS281S0300000_7.l1).LJIILLIIL((InterfaceC354600DoV) aLambdaS281S0300000_7.l2, (IPopupConfig) aLambdaS281S0300000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = ((AnchorV4VM) aLambdaS281S0300000_7.l0).C2;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver((C325630Cis) aLambdaS281S0300000_7.l1);
        }
        ((AnchorV4PlaybackArea) aLambdaS281S0300000_7.l2).A = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS281S0300000_7 aLambdaS281S0300000_7) throws Throwable {
        ((BuyNowYataPageCallbackImpl) aLambdaS281S0300000_7.l2).LIZJ.EV(Intrinsics.areEqual((Strategy) aLambdaS281S0300000_7.l1, Strategy.Adjust.INSTANCE), false, (C358600Dux) aLambdaS281S0300000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        NewNativeCartRouter newNativeCartRouter = (NewNativeCartRouter) aLambdaS281S0300000_7.l2;
        Context context = (Context) aLambdaS281S0300000_7.l0;
        Uri uri = (Uri) aLambdaS281S0300000_7.l1;
        newNativeCartRouter.getClass();
        NewNativeCartRouter.LIZ(context, uri);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        ((OrderCommonYataPageCallbackImpl) aLambdaS281S0300000_7.l2).LIZ.lo(Intrinsics.areEqual((Strategy) aLambdaS281S0300000_7.l1, Strategy.Adjust.INSTANCE), (C358600Dux) aLambdaS281S0300000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        ((AbstractC356710Dru) aLambdaS281S0300000_7.l0).LJ((C358600Dux) aLambdaS281S0300000_7.l1, (C356100Dqv) aLambdaS281S0300000_7.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        ((AbstractC356710Dru) aLambdaS281S0300000_7.l0).LJI((C358600Dux) aLambdaS281S0300000_7.l1, (C355940Dqf) aLambdaS281S0300000_7.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        ((AbstractC356710Dru) aLambdaS281S0300000_7.l1).LJIILIIL((InterfaceC354600DoV) aLambdaS281S0300000_7.l2, (Map) aLambdaS281S0300000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        ((AbstractC356710Dru) aLambdaS281S0300000_7.l1).LJIILJJIL((InterfaceC354600DoV) aLambdaS281S0300000_7.l2, (Map) aLambdaS281S0300000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFetchEnd strategy=");
        sb.append(((Strategy) aLambdaS281S0300000_7.l2).getMode());
        sb.append(" isSuccess=");
        sb.append(Result.m1873isSuccessimpl(aLambdaS281S0300000_7.l1));
        sb.append("  isValid=");
        C353200DmF c353200DmF = (C353200DmF) aLambdaS281S0300000_7.l0;
        if (c353200DmF != null) {
            boolValueOf = Boolean.valueOf(c353200DmF.LIZ);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("校验失败  totalStart=");
        sb.append(((Ref.LongRef) aLambdaS281S0300000_7.l1).element);
        sb.append("  totalEnd=");
        sb.append(((Ref.LongRef) aLambdaS281S0300000_7.l0).element);
        sb.append("  triggerStart=");
        sb.append(((AbsPerfMonitor) aLambdaS281S0300000_7.l2).getTriggerStartTime());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        AnchorV4ToastUtil anchorV4ToastUtil = AnchorV4ToastUtil.LIZ;
        Context context = ((View) aLambdaS281S0300000_7.l1).getContext();
        AnchorV4VM anchorV4VM = ((BottomButtonComponent) aLambdaS281S0300000_7.l2).a;
        String addCartPopupSchema = ((AddCartMeta) aLambdaS281S0300000_7.l0).getAddCartPopupSchema();
        anchorV4ToastUtil.getClass();
        AnchorV4ToastUtil.LIZJ(context, anchorV4VM, addCartPopupSchema, 2000L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        AnchorV4ToastUtil anchorV4ToastUtil = AnchorV4ToastUtil.LIZ;
        Context context = ((View) aLambdaS281S0300000_7.l1).getContext();
        AnchorV4VM anchorV4VM = ((BottomButtonComponent) aLambdaS281S0300000_7.l2).a;
        String addCartPopupSchema = ((AddCartMeta) aLambdaS281S0300000_7.l0).getAddCartPopupSchema();
        anchorV4ToastUtil.getClass();
        AnchorV4ToastUtil.LIZJ(context, anchorV4VM, addCartPopupSchema, 2000L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        ((ConfigPageAdapterComponent) aLambdaS281S0300000_7.l2).q = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(((RecyclerView) aLambdaS281S0300000_7.l1).getViewTreeObserver(), (ViewTreeObserverOnGlobalLayoutListenerC326990Cl4) aLambdaS281S0300000_7.l0);
        ((ConfigPageAdapterComponent) aLambdaS281S0300000_7.l2).LJJLIIIIJ().setItemPrefetchEnabled(true);
        ConfigPageAdapterComponent configPageAdapterComponent = (ConfigPageAdapterComponent) aLambdaS281S0300000_7.l2;
        configPageAdapterComponent.LJJLIIIJLJLI();
        View view = configPageAdapterComponent.j;
        if (view != null) {
            view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC327030Cl8(configPageAdapterComponent));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        Function0 function0 = (Function0) aLambdaS281S0300000_7.l0;
        if (function0 != null) {
            function0.invoke();
        }
        ((View) aLambdaS281S0300000_7.l1).setVisibility(4);
        try {
            WindowManager windowManager = ((BasePdpAddCartAnimation) aLambdaS281S0300000_7.l2).LJ;
            if (windowManager != null) {
                View view = (View) aLambdaS281S0300000_7.l1;
                WindowViewHook.onWindowViewRemoved(new Object[]{view});
                windowManager.removeView(view);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.h.BasePdpAddCartAnimation$startAnimation$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        Action action = ((MediaBoxElement) aLambdaS281S0300000_7.l0).getAction();
        if (action != null) {
            MediaBoxElementView mediaBoxElementView = (MediaBoxElementView) aLambdaS281S0300000_7.l2;
            VideoHolder videoHolder = (VideoHolder) aLambdaS281S0300000_7.l1;
            InterfaceC319430CXi interfaceC319430CXi = mediaBoxElementView.a;
            if (interfaceC319430CXi != null) {
                interfaceC319430CXi.h0(mediaBoxElementView, action, new C319420CXh("expand", videoHolder));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        String enterFrom;
        AnchorV3PromotionRequestParam requestParam;
        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aLambdaS281S0300000_7.l0;
        Context context = ((View) aLambdaS281S0300000_7.l1).getContext();
        ProductCardViewModel productCardViewModel = (ProductCardViewModel) aLambdaS281S0300000_7.l2;
        boolean z = productCardViewModel.LJIILIIL;
        AnchorV3Param anchorV3ParamLIZ = productCardViewModel.LIZ();
        if (anchorV3ParamLIZ != null && (requestParam = anchorV3ParamLIZ.getRequestParam()) != null) {
            enterFrom = requestParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        C0DAQ.LIZ(promotionProductStruct, context, z, enterFrom);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        String enterFrom;
        AnchorV3PromotionRequestParam requestParam;
        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aLambdaS281S0300000_7.l0;
        Context context = ((View) aLambdaS281S0300000_7.l1).getContext();
        ProductCardViewModel productCardViewModel = (ProductCardViewModel) aLambdaS281S0300000_7.l2;
        boolean z = productCardViewModel.LJIILIIL;
        AnchorV3Param anchorV3ParamLIZ = productCardViewModel.LIZ();
        if (anchorV3ParamLIZ != null && (requestParam = anchorV3ParamLIZ.getRequestParam()) != null) {
            enterFrom = requestParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        C0DAQ.LIZJ(promotionProductStruct, context, z, enterFrom);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        String enterFrom;
        AnchorV3PromotionRequestParam requestParam;
        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aLambdaS281S0300000_7.l0;
        Context context = ((View) aLambdaS281S0300000_7.l1).getContext();
        boolean zKl1 = ((ProductFeedViewModel) aLambdaS281S0300000_7.l2).kl1();
        AnchorV3Param anchorV3ParamAl1 = ((ProductFeedViewModel) aLambdaS281S0300000_7.l2).al1();
        if (anchorV3ParamAl1 != null && (requestParam = anchorV3ParamAl1.getRequestParam()) != null) {
            enterFrom = requestParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        C0DAQ.LIZ(promotionProductStruct, context, zKl1, enterFrom);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        String enterFrom;
        AnchorV3PromotionRequestParam requestParam;
        ((ProductFeedViewModel) aLambdaS281S0300000_7.l2).pl1(false);
        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aLambdaS281S0300000_7.l0;
        Context context = ((View) aLambdaS281S0300000_7.l1).getContext();
        boolean zKl1 = ((ProductFeedViewModel) aLambdaS281S0300000_7.l2).kl1();
        AnchorV3Param anchorV3ParamAl1 = ((ProductFeedViewModel) aLambdaS281S0300000_7.l2).al1();
        if (anchorV3ParamAl1 != null && (requestParam = anchorV3ParamAl1.getRequestParam()) != null) {
            enterFrom = requestParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        C0DAQ.LIZJ(promotionProductStruct, context, zKl1, enterFrom);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        C0E16 c0e16;
        Object objLJJIFFI = ((C0E62) aLambdaS281S0300000_7.l1).LJJIFFI("bridge_name", Reflection.getOrCreateKotlinClass(String.class));
        if (!(objLJJIFFI instanceof String)) {
            objLJJIFFI = null;
        }
        String str = (String) objLJJIFFI;
        if (str != null && (c0e16 = ((OrderSelfUnregisterBridgeFunction) aLambdaS281S0300000_7.l2).LIZ) != null) {
            c0e16.LJIIL(str);
        }
        ((Function1) aLambdaS281S0300000_7.l0).invoke(C0E67.LIZJ(false, null, null, 7));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        ((SlcListElementAdapter) aLambdaS281S0300000_7.l0).updateRawData((Map) aLambdaS281S0300000_7.l1);
        OrderListOftenBuyListViewManager orderListOftenBuyListViewManager = (OrderListOftenBuyListViewManager) aLambdaS281S0300000_7.l2;
        C337890D6i c337890D6i = orderListOftenBuyListViewManager.I4;
        if (c337890D6i != null) {
            c337890D6i.c = new ALambdaS891S0100000_7(orderListOftenBuyListViewManager, 436);
            c337890D6i.a.removeOnScrollListener(c337890D6i);
            c337890D6i.a.addOnScrollListener(c337890D6i);
            TimonTransmit.android_view_View_post(c337890D6i.a, new RunnableC337900D6j(c337890D6i));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultActivity", AFLambdaS303S0000000_7.get$arr$(622));
        super/*android.app.Activity*/.onSaveInstanceState((Bundle) aLambdaS281S0300000_7.l1, (PersistableBundle) aLambdaS281S0300000_7.l0);
        ((Bundle) aLambdaS281S0300000_7.l1).putBoolean("ORDER_SEARCH_LOAD_AGAIN", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS281S0300000_7 aLambdaS281S0300000_7) throws JSONException {
        Object value = ((YataFrontierManager) aLambdaS281S0300000_7.l2).LIZIZ.getValue();
        C0E6Q c0e6q = new C0E6Q((DownLinkData) aLambdaS281S0300000_7.l0, String.valueOf(((WsChannelMsg) aLambdaS281S0300000_7.l1).getLogId()));
        value.getClass();
        YataFrontierMessageDispatcher.LJFF(c0e6q);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS281S0300000_7 aLambdaS281S0300000_7) throws JSONException {
        C358020Du1 c358020Du1;
        C358040Du3 c358040Du3LIZIZ = C357980Dtx.LIZIZ((WindowHeaderResponseDTO) aLambdaS281S0300000_7.l0);
        WindowPrefMonitorLifecycle windowPrefMonitorLifecycle = (WindowPrefMonitorLifecycle) aLambdaS281S0300000_7.l2;
        C358940DvV c358940DvV = windowPrefMonitorLifecycle.LIZIZ;
        if (c358040Du3LIZIZ != null) {
            c358020Du1 = c358040Du3LIZIZ.LIZIZ;
        } else {
            c358020Du1 = null;
        }
        c358940DvV.LJIJ = c358020Du1;
        if (c358040Du3LIZIZ != null) {
            WindowPrefMonitorLifecycle.LJIL(windowPrefMonitorLifecycle, c358040Du3LIZIZ, (ECWindowParam) aLambdaS281S0300000_7.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS281S0300000_7 aLambdaS281S0300000_7) throws JSONException {
        C358020Du1 c358020Du1;
        C358040Du3 c358040Du3LIZIZ = C357980Dtx.LIZIZ((WindowTabInfoProvider) aLambdaS281S0300000_7.l0);
        WindowPrefMonitorLifecycle windowPrefMonitorLifecycle = (WindowPrefMonitorLifecycle) aLambdaS281S0300000_7.l2;
        C358940DvV c358940DvV = windowPrefMonitorLifecycle.LIZIZ;
        if (c358040Du3LIZIZ != null) {
            c358020Du1 = c358040Du3LIZIZ.LIZIZ;
        } else {
            c358020Du1 = null;
        }
        c358940DvV.LJIIZILJ = c358020Du1;
        if (c358040Du3LIZIZ != null) {
            WindowPrefMonitorLifecycle.LJIL(windowPrefMonitorLifecycle, c358040Du3LIZIZ, (ECWindowParam) aLambdaS281S0300000_7.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        return (JediViewModel) ViewModelProviders.of(((Fragment) aLambdaS281S0300000_7.l1).requireActivity(), ExtensionsKt.getAssertionFactory()).get((String) ((Function0) aLambdaS281S0300000_7.l0).invoke(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS281S0300000_7.l2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        Fragment parentFragment = ((Fragment) aLambdaS281S0300000_7.l1).getParentFragment();
        Intrinsics.checkNotNull(parentFragment);
        return (JediViewModel) ViewModelProviders.of(parentFragment, ExtensionsKt.getAssertionFactory()).get((String) ((Function0) aLambdaS281S0300000_7.l0).invoke(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS281S0300000_7.l2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        return (JediViewModel) ViewModelProviders.of(com.bytedance.jedi.ext.adapter.ExtensionsKt.activityFinder(((JediViewHolder) aLambdaS281S0300000_7.l1).getHost()), ExtensionsKt.getAssertionFactory()).get((String) ((Function0) aLambdaS281S0300000_7.l0).invoke(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS281S0300000_7.l2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(((Fragment) aLambdaS281S0300000_7.l0).requireActivity(), ExtensionsKt.getAssertionFactory());
        String name = JvmClassMappingKt.getJavaClass((KClass) aLambdaS281S0300000_7.l2).getName();
        Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
        return (JediViewModel) viewModelProviderOf.get(name, JvmClassMappingKt.getJavaClass((KClass) aLambdaS281S0300000_7.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(((Fragment) aLambdaS281S0300000_7.l0).requireActivity(), ExtensionsKt.getAssertionFactory());
        String name = JvmClassMappingKt.getJavaClass((KClass) aLambdaS281S0300000_7.l2).getName();
        Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
        return (JediViewModel) viewModelProviderOf.get(name, JvmClassMappingKt.getJavaClass((KClass) aLambdaS281S0300000_7.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(((Fragment) aLambdaS281S0300000_7.l0).requireActivity(), ExtensionsKt.getAssertionFactory());
        String name = JvmClassMappingKt.getJavaClass((KClass) aLambdaS281S0300000_7.l2).getName();
        Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
        return (JediViewModel) viewModelProviderOf.get(name, JvmClassMappingKt.getJavaClass((KClass) aLambdaS281S0300000_7.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        LottieAnimationView lottieAnimationView = new LottieAnimationView((Context) aLambdaS281S0300000_7.l0);
        C341770DLg c341770DLg = (C341770DLg) aLambdaS281S0300000_7.l2;
        final InterfaceC341800DLj interfaceC341800DLj = (InterfaceC341800DLj) aLambdaS281S0300000_7.l1;
        Integer numValueOf = Integer.valueOf(BalanceExecutionNormalLow.ID);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, new ViewGroup.LayoutParams(C357840Dtj.LIZIZ(numValueOf), C357840Dtj.LIZIZ(numValueOf)));
        c341770DLg.setGravity(17);
        lottieAnimationView.setImageAssetsFolder("images");
        lottieAnimationView.setAnimation("ec_commerce_long_press_gesture.json");
        lottieAnimationView.loop(true);
        lottieAnimationView.playAnimation();
        lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0DLi
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC341800DLj interfaceC341800DLj2 = interfaceC341800DLj;
                if (interfaceC341800DLj2 != null) {
                    interfaceC341800DLj2.LIZIZ();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC341800DLj interfaceC341800DLj2 = interfaceC341800DLj;
                if (interfaceC341800DLj2 != null) {
                    interfaceC341800DLj2.onAnimationEnd();
                }
            }
        });
        return lottieAnimationView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        return "slice:bindSlcElements:" + ((BaseSlcViewGroupManager) aLambdaS281S0300000_7.l2).getTemplateContext().getRenderContext().getBiz() + ':' + ((BaseSlcViewGroupManager) aLambdaS281S0300000_7.l2).getTemplateContext().getTemplateName() + ",viewCount:" + ((ViewGroup) aLambdaS281S0300000_7.l1).getChildCount() + ",childrenSize:" + ((BaseSlcViewGroupManager) aLambdaS281S0300000_7.l2).getChildCount() + ",elementsSize:" + ((List) aLambdaS281S0300000_7.l0).size();
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        String strLJIJJ;
        StringBuilder sb = StringBuilderCache.get();
        C0E6Y c0e6yLJIJI = ((C0E62) aLambdaS281S0300000_7.l1).LJIJI();
        if (c0e6yLJIJI != null) {
            strLJIJJ = c0e6yLJIJI.LJIJJ();
        } else {
            strLJIJJ = null;
        }
        sb.append(strLJIJJ);
        Object objLJJIFFI = ((C0E62) aLambdaS281S0300000_7.l1).LJJIFFI("key", Reflection.getOrCreateKotlinClass(Object.class));
        if (!(objLJJIFFI instanceof Object)) {
            objLJJIFFI = null;
        }
        sb.append(objLJJIFFI);
        String strRelease = StringBuilderCache.release(sb);
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("OrderCommonDoOnceFunction", new ALambdaS105S1000000_7(strRelease, 65));
        if (((ArrayList) ((OrderCommonDoOnceFunction) aLambdaS281S0300000_7.l2).LIZIZ).contains(strRelease)) {
            ((Function1) aLambdaS281S0300000_7.l0).invoke(C0E67.LIZ(false, true, "之前已经执行过，正常拦截", null, null, 57));
        } else {
            ((ArrayList) ((OrderCommonDoOnceFunction) aLambdaS281S0300000_7.l2).LIZIZ).add(strRelease);
            ((Function1) aLambdaS281S0300000_7.l0).invoke(C0E67.LIZJ(false, null, null, 7));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        return "slice:afterAddChildren:" + ((BaseSlcViewGroupManager) aLambdaS281S0300000_7.l2).getTemplateContext().getRenderContext().getBiz() + ':' + ((BaseSlcViewGroupManager) aLambdaS281S0300000_7.l2).getTemplateContext().getTemplateName() + ",children:" + ((ArrayList) ((BaseSlcViewGroupManager) aLambdaS281S0300000_7.l2).I4).size() + ",view:" + ((ViewGroup) aLambdaS281S0300000_7.l1).getChildCount() + ",element:" + ((List) aLambdaS281S0300000_7.l0).size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.0E0k, com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber] */
    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        Object objLJJIFFI = ((C0E62) aLambdaS281S0300000_7.l1).LJJIFFI("session_id_name", Reflection.getOrCreateKotlinClass(String.class));
        if (!(objLJJIFFI instanceof String)) {
            objLJJIFFI = null;
        }
        final String str = (String) objLJJIFFI;
        Object objLJJIFFI2 = ((C0E62) aLambdaS281S0300000_7.l1).LJJIFFI("bridge_name", Reflection.getOrCreateKotlinClass(String.class));
        if (!(objLJJIFFI2 instanceof String)) {
            objLJJIFFI2 = null;
        }
        String str2 = (String) objLJJIFFI2;
        Object objLJJIFFI3 = ((C0E62) aLambdaS281S0300000_7.l1).LJJIFFI("event_chain_name", Reflection.getOrCreateKotlinClass(String.class));
        if (!(objLJJIFFI3 instanceof String)) {
            objLJJIFFI3 = null;
        }
        final String str3 = (String) objLJJIFFI3;
        final OrderSelfRegisterBridgeFunction orderSelfRegisterBridgeFunction = (OrderSelfRegisterBridgeFunction) aLambdaS281S0300000_7.l2;
        final C0E62 c0e62 = (C0E62) aLambdaS281S0300000_7.l1;
        ?? r2 = new IECJsEventSubscriber() { // from class: X.0E0k
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (!Intrinsics.areEqual(params.optString(str), orderSelfRegisterBridgeFunction.LIZ.getCurrentSessionId())) {
                    return;
                }
                C0E0F.LIZIZ(orderSelfRegisterBridgeFunction.LIZIZ, new C0E0G(str3, c0e62.LJIJJ(), C0D6O.LIZ(params)), c0e62.LJIJJLI(), "selfRegisterBridgeEvent");
            }
        };
        if (str2 != null) {
            orderSelfRegisterBridgeFunction.LIZ.LIZLLL(str2, r2);
            ECLiveHybridUtil.registerJsEventSubscriber(str2, r2);
        }
        ((Function1) aLambdaS281S0300000_7.l0).invoke(C0E67.LIZJ(false, null, null, 7));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        int iIntValue;
        boolean zBooleanValue;
        Object objLJJIFFI = ((C0E62) aLambdaS281S0300000_7.l1).LJJIFFI("offset", Reflection.getOrCreateKotlinClass(Integer.class));
        if (!(objLJJIFFI instanceof Integer)) {
            objLJJIFFI = null;
        }
        Integer num = (Integer) objLJJIFFI;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Object objLJJIFFI2 = ((C0E62) aLambdaS281S0300000_7.l1).LJJIFFI("hasAnimation", Reflection.getOrCreateKotlinClass(Boolean.class));
        if (!(objLJJIFFI2 instanceof Boolean)) {
            objLJJIFFI2 = null;
        }
        Boolean bool = (Boolean) objLJJIFFI2;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        ((OrderSelfScrollMainListFunction) aLambdaS281S0300000_7.l2).LIZ.LIZIZ(iIntValue, zBooleanValue);
        ((Function1) aLambdaS281S0300000_7.l0).invoke(C0E67.LIZJ(false, null, null, 7));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor2;
        if (((C0E07) aLambdaS281S0300000_7.l0).LIZJ) {
            ((Ref.LongRef) aLambdaS281S0300000_7.l1).element = System.currentTimeMillis();
            C0E05 c0e05 = ((OrderListRequestViewModel) aLambdaS281S0300000_7.l2).i;
            if (c0e05 != null && (orderCommonFirstScreenMonitor2 = c0e05.LIZ) != null) {
                orderCommonFirstScreenMonitor2.LIZ(FirstScreenPoint.QUERY_NET_END);
            }
            C0E05 c0e052 = ((OrderListRequestViewModel) aLambdaS281S0300000_7.l2).i;
            if (c0e052 != null && (orderCommonFirstScreenMonitor = c0e052.LIZ) != null) {
                orderCommonFirstScreenMonitor.LIZ(FirstScreenPoint.PARSE_RESPONSE_START);
            }
        }
        Function0<Unit> function0 = ((C0E07) aLambdaS281S0300000_7.l0).LJFF;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$58(kotlin.jvm.internal.ALambdaS281S0300000_7 r6) {
        /*
            java.lang.Object r1 = r6.l0
            com.bytedance.retrofit2.SsResponse r1 = (com.bytedance.retrofit2.SsResponse) r1
            java.lang.Object r0 = r6.l1
            kotlin.jvm.internal.Ref$LongRef r0 = (kotlin.jvm.internal.Ref.LongRef) r0
            long r4 = r0.element
            java.lang.Object r0 = r6.l2
            com.bytedance.android.shopping.orderlist.list.network.OrderListRequestViewModel r0 = (com.bytedance.android.shopping.orderlist.list.network.OrderListRequestViewModel) r0
            X.0E05 r3 = r0.i
            java.lang.String r2 = "order/yata/orderListQuery"
            java.lang.String r0 = "retrofitResponse"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.0Du3 r0 = X.C357980Dtx.LIZJ(r1, r4)
            java.util.Map r1 = X.C357990Dty.LIZ(r0)
            if (r1 == 0) goto L46
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L46
            if (r3 == 0) goto L43
            com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitor r0 = r3.LIZ
            if (r0 == 0) goto L32
            r0.LJI(r1)
        L32:
            com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitor r1 = r3.LIZ
            if (r1 == 0) goto L43
            java.lang.String r0 = "api_path"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r2)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r1.LJI(r0)
        L43:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L46:
            if (r3 == 0) goto L43
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$58(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        C361860E0n c361860E0n;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("OrderListStateController", new ALambdaS838S0100000_7((OrderSearchRequestType) aLambdaS281S0300000_7.l1, 915));
        OrderSearchResultStateController orderSearchResultStateController = (OrderSearchResultStateController) aLambdaS281S0300000_7.l2;
        OrderSearchRequestType orderSearchRequestType = (OrderSearchRequestType) aLambdaS281S0300000_7.l1;
        orderSearchResultStateController.getClass();
        int i = C361820E0j.LIZ[orderSearchRequestType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        c361860E0n = new C361860E0n(false, false, false, null, false);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    c361860E0n = new C361860E0n(true, true, true, ShowBarType.ONLY_BACK, false);
                }
            } else {
                c361860E0n = new C361860E0n(true, false, true, ShowBarType.ALL, true);
            }
        } else {
            c361860E0n = new C361860E0n(true, true, false, null, false);
        }
        ((OrderSearchResultStateController) aLambdaS281S0300000_7.l2).LIZJ(c361860E0n, (SlcRenderContext) aLambdaS281S0300000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS281S0300000_7 aLambdaS281S0300000_7) throws Throwable {
        long jLongValue;
        String string;
        Long longOrNull;
        Object objLJJIFFI = ((C0E62) aLambdaS281S0300000_7.l1).LJJIFFI("duration", Reflection.getOrCreateKotlinClass(Object.class));
        if ((objLJJIFFI instanceof Object) && objLJJIFFI != null && (string = objLJJIFFI.toString()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 100;
        }
        HandlerC361120Dz1 handlerC361120Dz1 = SkuCommonThreadUtils.LIZ;
        SkuCommonThreadUtils.LIZ(((SkuYataDelayFunction) aLambdaS281S0300000_7.l2).LIZ, jLongValue, new ALambdaS838S0100000_7((Function1) aLambdaS281S0300000_7.l0, 975), new ALambdaS838S0100000_7((Function1) aLambdaS281S0300000_7.l0, 976));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.bytedance.android.shopping.data.api.IChainMonitor] */
    /* JADX WARN: Type inference failed for: r1v7, types: [T, com.bytedance.android.shopping.data.api.IChainMonitor] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        ?? CreateChainMonitor;
        Context context;
        View view;
        ?? currentChainMonitor;
        IECBuyNowService iECBuyNowService = (IECBuyNowService) aLambdaS281S0300000_7.l1;
        if (iECBuyNowService != null && (currentChainMonitor = iECBuyNowService.getCurrentChainMonitor()) != 0) {
            ((Ref.ObjectRef) aLambdaS281S0300000_7.l2).element = currentChainMonitor;
        } else {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS281S0300000_7.l2;
            IECBuyNowService iECBuyNowService2 = (IECBuyNowService) aLambdaS281S0300000_7.l1;
            ActionUIContext actionUIContext = (ActionUIContext) aLambdaS281S0300000_7.l0;
            if (iECBuyNowService2 != null) {
                if (actionUIContext != null && (view = actionUIContext.getView()) != null) {
                    context = view.getContext();
                } else {
                    context = null;
                }
                CreateChainMonitor = iECBuyNowService2.createChainMonitor(new BuyNowMonitorContext(context, "SchemaUltimateBuyActionHandler", System.currentTimeMillis()));
            } else {
                CreateChainMonitor = 0;
            }
            objectRef.element = CreateChainMonitor;
            if (CreateChainMonitor != 0) {
                IChainMonitor.DefaultImpls.addPoint$default(CreateChainMonitor, ChainPoint.PAGE_INIT, null, 2, null);
            }
        }
        IChainMonitor iChainMonitor = (IChainMonitor) ((Ref.ObjectRef) aLambdaS281S0300000_7.l2).element;
        if (iChainMonitor != null) {
            IChainMonitor.DefaultImpls.addPoint$default(iChainMonitor, ChainPoint.PAGE_START, null, 2, null);
        }
        IChainMonitor iChainMonitor2 = (IChainMonitor) ((Ref.ObjectRef) aLambdaS281S0300000_7.l2).element;
        if (iChainMonitor2 != null) {
            IChainMonitor.DefaultImpls.addPoint$default(iChainMonitor2, ChainPoint.CREATE_SCHEMA_START, null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        boolean z;
        String strRelease;
        if (((ICaptureSessionContext) aLambdaS281S0300000_7.l2) != ((ICaptureSessionContext) aLambdaS281S0300000_7.l0)) {
            z = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("from [");
            sb.append((ICaptureSessionContext) aLambdaS281S0300000_7.l2);
            sb.append("]\n to [");
            sb.append((ICaptureSessionContext) aLambdaS281S0300000_7.l0);
            sb.append("], \n source: [");
            sb.append((ICaptureSessionContext) aLambdaS281S0300000_7.l1);
            sb.append(']');
            strRelease = StringBuilderCache.release(sb);
        } else {
            z = false;
            strRelease = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("context changed: ");
        sb2.append(z);
        sb2.append(" after copy; \n ");
        sb2.append(strRelease);
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x005c, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(((androidx.fragment.app.Fragment) r7.l1).requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r5, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r7.l2));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$79(kotlin.jvm.internal.ALambdaS281S0300000_7 r7) {
        /*
            java.lang.Object r0 = r7.l1
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
            androidx.fragment.app.Fragment r6 = r0.getParentFragment()
            java.lang.Object r0 = r7.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r5 = r0.invoke()
            java.lang.String r5 = (java.lang.String) r5
        L12:
            if (r6 == 0) goto L3e
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L2b
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L2b
            java.lang.Object r0 = r7.l2     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L2b
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L2b
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L2b
            androidx.lifecycle.ViewModel r0 = r1.get(r5, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L2b
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L2b
            goto L3c
        L2b:
            r4 = move-exception
            java.lang.String r3 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.jed.arc.ExtensionsKt$hostViewModel$2"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L12
        L3c:
            if (r0 != 0) goto L5c
        L3e:
            java.lang.Object r0 = r7.l1
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
            androidx.fragment.app.FragmentActivity r1 = r0.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r7.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r5, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$79(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$12(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.anc.dualstream.hol1.DualNpsItemVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$12(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$13(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.anc.dualstream.hol1.DualStreamItemVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$13(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS281S0300000_7 aLambdaS281S0300000_7) throws JSONException {
        C327490Cls c327490Cls;
        int iIntValue;
        int iIntValue2;
        if (((ConfigPageAdapterComponent) aLambdaS281S0300000_7.l2).f.jl1().LIZ) {
            ConfigPageAdapterComponent configPageAdapterComponent = (ConfigPageAdapterComponent) aLambdaS281S0300000_7.l2;
            List list = (List) aLambdaS281S0300000_7.l1;
            int[] iArr = new int[2];
            configPageAdapterComponent.LJJLIIIIJ().findFirstVisibleItemPositions(iArr);
            Integer orNull = ArraysKt___ArraysKt.getOrNull(iArr, 0);
            configPageAdapterComponent.LJJLIIIIJ().findLastVisibleItemPositions(iArr);
            Integer orNull2 = ArraysKt___ArraysKt.getOrNull(iArr, 0);
            int itemCount = configPageAdapterComponent.LJIIL().getItemCount();
            if (orNull != null && orNull2 != null && (iIntValue2 = orNull.intValue()) <= (iIntValue = orNull2.intValue())) {
                while (true) {
                    if (CollectionsKt___CollectionsKt.getOrNull(list, iIntValue2) instanceof C332620Cu9) {
                        if (ECSettingKeys.getTRY_FIX_GUL_WRONG_REFRESH()) {
                            JSONArray jSONArray = configPageAdapterComponent.f.v2.LIZLLL;
                            JSONObject jSONObject = new JSONObject();
                            String strValueOf = String.valueOf(SystemClock.elapsedRealtime());
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("index", iIntValue2);
                            jSONObject2.put("end", iIntValue);
                            jSONObject2.put("itemCount", itemCount);
                            jSONObject.put(strValueOf, jSONObject2);
                            jSONArray.put(jSONObject);
                            configPageAdapterComponent.LJIIL().notifyItemRangeChanged(iIntValue2, (iIntValue - iIntValue2) + 1);
                        } else {
                            configPageAdapterComponent.LJIIL().notifyItemRangeChanged(iIntValue2, iIntValue);
                        }
                    } else {
                        if (iIntValue2 == iIntValue) {
                            break;
                        }
                        iIntValue2++;
                    }
                }
            }
            ((ConfigPageAdapterComponent) aLambdaS281S0300000_7.l2).f.jl1().LIZ = false;
        }
        if (((ConfigPageAdapterComponent) aLambdaS281S0300000_7.l2).f.pl1().LJJIIZ || ((c327490Cls = (C327490Cls) aLambdaS281S0300000_7.l0) != null && c327490Cls.c && C334320Cwt.LIZLLL)) {
            Function1<? super String, Unit> function1 = ((ConfigPageAdapterComponent) aLambdaS281S0300000_7.l2).f.C1;
            if (function1 != null) {
                function1.invoke("id_recommend");
            }
            ((ConfigPageAdapterComponent) aLambdaS281S0300000_7.l2).f.pl1().LJJIIZ = false;
            C327490Cls c327490Cls2 = (C327490Cls) aLambdaS281S0300000_7.l0;
            if (c327490Cls2 != null) {
                c327490Cls2.c = false;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$24(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.deepfeed.ui.vh.DeepFeedProductVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$24(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$27(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.f.res8.vie.ProductTopicVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$27(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$28(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.f.res8.vie.ResourceCardVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$28(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$31(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.f.vie.BaseProductFeedCardVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$31(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$32(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.f.vie.ProductFeedDividerVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$32(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$33(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.f.vie.SoldOutMainProductCardVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$33(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$35(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.inf8.ui.vh.InFeedProductVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$35(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$36(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.inf6.com.ui.vh.InFeedCardProductVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$36(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$37(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.inf6.com.ui.vh.ListStyleProductCardVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$37(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$38(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.inf6.pro14.ui.vh.FeedProductCardVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$38(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$39(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.inf6.pro14.ui.vh.MixedProductCardVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$39(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$40(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.inf6.pro131.ui.vh.cou.FeedCouponVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$40(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$41(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.inf6.pro131.ui.vh.l.FeedLiveVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$41(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$42(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.inf6.pro131.ui.vh.sto.FeedStoreVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$42(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$43(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.inf6.the.ui.vh.ThemeProductCardVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$43(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$48(kotlin.jvm.internal.ALambdaS281S0300000_7 r7) {
        /*
            java.lang.Object r2 = r7.l1
            X.0E62 r2 = (X.C0E62) r2
            java.lang.Class<java.lang.Number> r0 = java.lang.Number.class
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.String r0 = "duration"
            java.lang.Object r1 = r2.LJJIFFI(r0, r1)
            boolean r0 = r1 instanceof java.lang.Number
            r4 = 0
            if (r0 != 0) goto L16
            r1 = r4
        L16:
            java.lang.Number r1 = (java.lang.Number) r1
            if (r1 == 0) goto Lc0
            long r0 = r1.longValue()
            java.lang.Long r6 = java.lang.Long.valueOf(r0)
            if (r6 != 0) goto L8a
        L24:
            java.lang.Object r3 = r7.l1
            X.0E62 r3 = (X.C0E62) r3
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "OrderCommonDelayFunction-doExecuteASync: delayDuration is null  "
            r2.<init>(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "renderNodeKey:"
            r1.append(r0)
            X.0E6Y r0 = r3.LJIJI()
            if (r0 == 0) goto Lbe
            java.lang.String r0 = r0.LJIJJ()
        L42:
            r1.append(r0)
            r0 = 32
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.append(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "name:"
            r1.append(r0)
            X.0E6Y r0 = r3.LJIJI()
            if (r0 == 0) goto L64
            java.lang.String r4 = r0.LJIJ()
        L64:
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.append(r0)
            java.lang.String r3 = r2.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.Object r0 = r7.l2
            com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonDelayFunction r0 = (com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonDelayFunction) r0
            X.0E16 r0 = r0.LIZ
            X.0DwP r2 = r0.LJI()
            java.lang.String r1 = "SELF_FUN_ERROR"
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt.LIZ(r2, r1, r3, r0)
        L8a:
            kotlin.Lazy r0 = com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog.LIZ
            kotlin.jvm.internal.ALambdaS832S0100000_1 r1 = new kotlin.jvm.internal.ALambdaS832S0100000_1
            r0 = 32
            r1.<init>(r6, r0)
            java.lang.String r0 = "OrderCommonDelayFunction"
            com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog.LIZJ(r0, r1)
            X.0Dz2 r0 = com.bytedance.android.shopping.orderlist.common.utils.OrderCommonThreadUtils.LIZ
            java.lang.Object r0 = r7.l2
            com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonDelayFunction r0 = (com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonDelayFunction) r0
            X.0E16 r0 = r0.LIZ
            X.0E2q r5 = r0.LJFF()
            if (r6 == 0) goto Lbb
            long r3 = r6.longValue()
        Laa:
            kotlin.jvm.internal.ALambdaS532S0200000_7 r2 = new kotlin.jvm.internal.ALambdaS532S0200000_7
            java.lang.Object r1 = r7.l0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0 = 146(0x92, float:2.05E-43)
            r2.<init>(r1, r6, r0)
            com.bytedance.android.shopping.orderlist.common.utils.OrderCommonThreadUtils.LIZ(r5, r3, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lbb:
            r3 = 100
            goto Laa
        Lbe:
            r0 = r4
            goto L42
        Lc0:
            r6 = r4
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$48(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, kotlin.Pair] */
    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        Integer numValueOf;
        String strLJIJJ;
        Object objLJJIFFI = ((C0E62) aLambdaS281S0300000_7.l0).LJJIFFI("tab_id", Reflection.getOrCreateKotlinClass(Number.class));
        String strLJIJ = null;
        if (!(objLJJIFFI instanceof Number)) {
            objLJJIFFI = null;
        }
        Number number = (Number) objLJJIFFI;
        if (number != null) {
            numValueOf = Integer.valueOf(number.intValue());
        } else {
            numValueOf = null;
        }
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderCommonToTabFunction", new ALambdaS832S0100000_1(numValueOf, 35));
        if (numValueOf != null) {
            ((OrderCommonToTabFunction) aLambdaS281S0300000_7.l2).LIZ.LJIILL(numValueOf.intValue());
        } else {
            ((Ref.ObjectRef) aLambdaS281S0300000_7.l1).element = new Pair(Boolean.FALSE, "tabId is null");
            C0E62 c0e62 = (C0E62) aLambdaS281S0300000_7.l0;
            StringBuilder sb = new StringBuilder();
            Object objLJJIFFI2 = c0e62.LJJIFFI("tab_id", Reflection.getOrCreateKotlinClass(Object.class));
            if (!(objLJJIFFI2 instanceof Object)) {
                objLJJIFFI2 = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("OrderCommonToTabFunction-doExecuteSync: tabId is null origin:");
            sb2.append(objLJJIFFI2);
            sb2.append("  ");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("renderNodeKey:");
            C0E6Y c0e6yLJIJI = c0e62.LJIJI();
            if (c0e6yLJIJI != null) {
                strLJIJJ = c0e6yLJIJI.LJIJJ();
            } else {
                strLJIJJ = null;
            }
            sb3.append(strLJIJJ);
            sb3.append(' ');
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("name:");
            C0E6Y c0e6yLJIJI2 = c0e62.LJIJI();
            if (c0e6yLJIJI2 != null) {
                strLJIJ = c0e6yLJIJI2.LJIJ();
            }
            sb4.append(strLJIJ);
            sb.append(StringBuilderCache.release(sb4));
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            OrderCommonErrorMonitorKt.LIZ(((OrderCommonToTabFunction) aLambdaS281S0300000_7.l2).LIZ.LJI(), "SELF_FUN_ERROR", string, MapsKt__MapsKt.emptyMap());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        C361860E0n c361860E0n;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListStateController", new ALambdaS838S0100000_7((OrderListRequestType) aLambdaS281S0300000_7.l1, 854));
        C361850E0m c361850E0m = (C361850E0m) aLambdaS281S0300000_7.l2;
        OrderListRequestType orderListRequestType = (OrderListRequestType) aLambdaS281S0300000_7.l1;
        c361850E0m.getClass();
        switch (C361960E0x.LIZ[orderListRequestType.ordinal()]) {
            case 1:
            case 2:
                c361860E0n = new C361860E0n(true, true, false, null, false);
                break;
            case 3:
            case 4:
                c361860E0n = new C361860E0n(true, false, true, ShowBarType.ALL, c361850E0m.LJII.zV().b.LJIIIIZZ, c361850E0m.LJII.zV().b.LJIIIZ, true, true);
                break;
            case 5:
                c361860E0n = new C361860E0n(true, false, false, null, true);
                break;
            case 6:
                c361860E0n = new C361860E0n(true, false, false, null, false);
                break;
            case 7:
                c361860E0n = new C361860E0n(true, true, true, ShowBarType.ONLY_BACK, false);
                break;
            case 8:
                c361860E0n = new C361860E0n(true, false, false, null, false);
                break;
            case 9:
                c361860E0n = new C361860E0n(false, false, false, null, false);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        ((C361850E0m) aLambdaS281S0300000_7.l2).LIZJ(c361860E0n, (SlcRenderContext) aLambdaS281S0300000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        String str;
        boolean z;
        C0E05 c0e05;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor;
        Integer statusCode;
        C361670Dzu c361670Dzu;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListRequestViewModel", new ALambdaS838S0100000_7((C0E07) aLambdaS281S0300000_7.l0, 859));
        String str2 = ((C0E09) aLambdaS281S0300000_7.l1).LIZ;
        OrderListViewModel orderListViewModel = ((OrderListRequestViewModel) aLambdaS281S0300000_7.l2).f;
        String statusMsg = null;
        if (orderListViewModel != null && (c361670Dzu = orderListViewModel.b) != null) {
            str = c361670Dzu.LIZIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str2, str)) {
            OrderCommonLog.LIZJ("OrderListRequestViewModel", new ALambdaS532S0200000_7((C0E09) aLambdaS281S0300000_7.l1, (OrderListRequestViewModel) aLambdaS281S0300000_7.l2, 166));
        } else {
            DownLinkDataResponse downLinkDataResponseLIZLLL = ((C0E09) aLambdaS281S0300000_7.l1).LIZIZ.LIZLLL();
            OrderCommonLog.LIZJ("OrderListRequestViewModel", new ALambdaS838S0100000_7(downLinkDataResponseLIZLLL, 860));
            OrderListRequestViewModel orderListRequestViewModel = (OrderListRequestViewModel) aLambdaS281S0300000_7.l2;
            if (downLinkDataResponseLIZLLL != null && downLinkDataResponseLIZLLL.isSuccess()) {
                z = true;
            } else {
                z = false;
            }
            C0E0O c0e0o = ((C0E09) aLambdaS281S0300000_7.l1).LIZIZ;
            Function4<? super Boolean, ? super Boolean, ? super C0E0O, ? super C358600Dux, Unit> function4 = orderListRequestViewModel.f7207t;
            if (function4 != null) {
                function4.invoke(Boolean.FALSE, Boolean.valueOf(z), c0e0o, null);
            }
            if (C337620D5h.LJIIIIZZ(Boolean.valueOf(((C0E07) aLambdaS281S0300000_7.l0).LIZJ)) && (c0e05 = ((OrderListRequestViewModel) aLambdaS281S0300000_7.l2).i) != null && (orderCommonFirstScreenMonitor = c0e05.LIZ) != null) {
                MonitorScenes monitorScenes = MonitorScenes.EC_PERF_PAGE_SHOW_ORDER_LIST;
                if (downLinkDataResponseLIZLLL != null) {
                    statusCode = downLinkDataResponseLIZLLL.getStatusCode();
                } else {
                    statusCode = null;
                }
                Integer numValueOf = Integer.valueOf(C337620D5h.LJI(statusCode));
                if (downLinkDataResponseLIZLLL != null) {
                    statusMsg = downLinkDataResponseLIZLLL.getStatusMsg();
                }
                orderCommonFirstScreenMonitor.LIZLLL(monitorScenes, numValueOf, statusMsg);
            }
            OrderCommonLog.LIZJ("OrderListRequestViewModel", AFLambdaS303S0000000_7.get$arr$(558));
            if (downLinkDataResponseLIZLLL != null && downLinkDataResponseLIZLLL.isSuccess()) {
                OrderCommonLog.LIZ("OrderListFragment", AFLambdaS303S0000000_7.get$arr$(559));
                OrderListRequestViewModel orderListRequestViewModel2 = (OrderListRequestViewModel) aLambdaS281S0300000_7.l2;
                C0E09 c0e09 = (C0E09) aLambdaS281S0300000_7.l1;
                OrderListRequestType orderListRequestType = ((C0E07) aLambdaS281S0300000_7.l0).LIZ;
                Function2<? super C0E09, ? super OrderListRequestType, Unit> function2 = orderListRequestViewModel2.u;
                if (function2 != null) {
                    function2.invoke(c0e09, orderListRequestType);
                }
            } else {
                OrderListRequestViewModel orderListRequestViewModel3 = (OrderListRequestViewModel) aLambdaS281S0300000_7.l2;
                OrderListRequestType orderListRequestType2 = ((C0E07) aLambdaS281S0300000_7.l0).LIZ;
                Function1<? super OrderListRequestType, Unit> function1 = orderListRequestViewModel3.v;
                if (function1 != null) {
                    function1.invoke(orderListRequestType2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        String string;
        if (!((DownLinkDataResponse) aLambdaS281S0300000_7.l0).isSuccess()) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderSearchResultRefreshHelper", AFLambdaS303S0000000_7.get$arr$(630));
        } else {
            Lazy lazy2 = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderSearchResultRefreshHelper-doRefreshYataUI", new ALambdaS838S0100000_7((OrderSearchRequestType) aLambdaS281S0300000_7.l1, 910));
            int i = C361810E0i.LIZ[((OrderSearchRequestType) aLambdaS281S0300000_7.l1).ordinal()];
            if (i != 1 && i != 2 && i != 3) {
                if (i == 4) {
                    OrderSearchResultRefreshHelper orderSearchResultRefreshHelper = (OrderSearchResultRefreshHelper) aLambdaS281S0300000_7.l2;
                    orderSearchResultRefreshHelper.LJ = true;
                    YaTaInstance yaTaInstance = orderSearchResultRefreshHelper.LIZJ;
                    if (yaTaInstance != null) {
                        yaTaInstance.LJIJJLI(((DownLinkDataResponse) aLambdaS281S0300000_7.l0).getYataData(), C0E6E.LIZIZ, new YataRefreshPerfMonitor(System.currentTimeMillis(), "biz_load_more"), ((DownLinkDataResponse) aLambdaS281S0300000_7.l0).getLogId());
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                OrderSearchResultRefreshHelper orderSearchResultRefreshHelper2 = (OrderSearchResultRefreshHelper) aLambdaS281S0300000_7.l2;
                orderSearchResultRefreshHelper2.LJ = true;
                orderSearchResultRefreshHelper2.LIZLLL.LJI("OrderSearchResultRefreshHelper-doRefreshYataUI");
                YaTaInstance yaTaInstance2 = ((OrderSearchResultRefreshHelper) aLambdaS281S0300000_7.l2).LIZJ;
                if (yaTaInstance2 != null) {
                    DownLinkData yataData = ((DownLinkDataResponse) aLambdaS281S0300000_7.l0).getYataData();
                    C0E6D c0e6d = C0E6D.LIZIZ;
                    OrderSearchRequestType orderSearchRequestType = (OrderSearchRequestType) aLambdaS281S0300000_7.l1;
                    if (orderSearchRequestType == OrderSearchRequestType.FIRST_REQUEST) {
                        string = "biz_first_enter";
                    } else {
                        string = orderSearchRequestType.toString();
                    }
                    yaTaInstance2.LJIJJLI(yataData, c0e6d, new YataRefreshPerfMonitor(System.currentTimeMillis(), string), ((DownLinkDataResponse) aLambdaS281S0300000_7.l0).getLogId());
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        final String enterFrom;
        PromotionProductExtraStruct extraInfo;
        C0D4L c0d4l = C0D4L.LIZ;
        final PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aLambdaS281S0300000_7.l1;
        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS281S0300000_7.l0;
        SameProductPageParams sameProductPageParams = ((SameProductViewModel) aLambdaS281S0300000_7.l2).b;
        if (sameProductPageParams != null) {
            enterFrom = sameProductPageParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        final boolean z = false;
        c0d4l.getClass();
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C0DAU c0dau = new C0DAU();
            if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null && extraInfo.getAdditionModulesInfo() != null) {
                c0dau.a = ProfileManager.VERSION;
            } else {
                c0dau.a = "0";
            }
            c0dau.b = "half_screen";
            c0dau.c = enterFrom;
            C335420Cyf.LIZJ(c0dau, fragmentActivity, null);
        } else {
            Single.fromCallable(new Callable() { // from class: X.0DAR
                public final /* synthetic */ int a = 2;

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    PromotionAdditionModulesInfoDTO additionModulesInfo;
                    String str;
                    PromotionProductExtraStruct extraInfo2;
                    C0DAU c0dau2 = new C0DAU();
                    PromotionProductStruct promotionProductStruct2 = promotionProductStruct;
                    if (promotionProductStruct2 != null && (extraInfo2 = promotionProductStruct2.getExtraInfo()) != null) {
                        additionModulesInfo = extraInfo2.getAdditionModulesInfo();
                    } else {
                        additionModulesInfo = null;
                    }
                    if (additionModulesInfo != null) {
                        c0dau2.a = ProfileManager.VERSION;
                    } else {
                        c0dau2.a = "0";
                    }
                    if (z) {
                        str = "full_screen";
                    } else {
                        str = "half_screen";
                    }
                    c0dau2.b = str;
                    c0dau2.c = enterFrom;
                    if (z) {
                        c0dau2.d = "product_fullscreen_card";
                    }
                    int i = this.a;
                    if (i != 0) {
                        if (i == 2) {
                            C335420Cyf.LIZ(c0dau2, fragmentActivity);
                        }
                    } else {
                        C335420Cyf.LIZIZ(c0dau2, fragmentActivity);
                    }
                    c0dau2.buildLogParams();
                    InterfaceC330220CqH.LIZ.getClass();
                    c0dau2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                    return c0dau2;
                }
            }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 4), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 4));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        final String enterFrom;
        PromotionProductExtraStruct extraInfo;
        C0D4L c0d4l = C0D4L.LIZ;
        final PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aLambdaS281S0300000_7.l1;
        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS281S0300000_7.l0;
        SameProductPageParams sameProductPageParams = ((SameProductViewModel) aLambdaS281S0300000_7.l2).b;
        if (sameProductPageParams != null) {
            enterFrom = sameProductPageParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        final boolean z = false;
        c0d4l.getClass();
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C0DAT c0dat = new C0DAT();
            if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null && extraInfo.getAdditionModulesInfo() != null) {
                c0dat.a = ProfileManager.VERSION;
            } else {
                c0dat.a = "0";
            }
            c0dat.b = "half_screen";
            c0dat.c = enterFrom;
            C335420Cyf.LIZJ(c0dat, fragmentActivity, null);
        } else {
            Single.fromCallable(new Callable() { // from class: X.0DAS
                public final /* synthetic */ int a = 2;

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    PromotionAdditionModulesInfoDTO additionModulesInfo;
                    String str;
                    PromotionProductExtraStruct extraInfo2;
                    C0DAT c0dat2 = new C0DAT();
                    PromotionProductStruct promotionProductStruct2 = promotionProductStruct;
                    if (promotionProductStruct2 != null && (extraInfo2 = promotionProductStruct2.getExtraInfo()) != null) {
                        additionModulesInfo = extraInfo2.getAdditionModulesInfo();
                    } else {
                        additionModulesInfo = null;
                    }
                    if (additionModulesInfo != null) {
                        c0dat2.a = ProfileManager.VERSION;
                    } else {
                        c0dat2.a = "0";
                    }
                    if (z) {
                        str = "full_screen";
                    } else {
                        str = "half_screen";
                    }
                    c0dat2.b = str;
                    c0dat2.c = enterFrom;
                    if (z) {
                        c0dat2.d = "product_fullscreen_card";
                    }
                    int i = this.a;
                    if (i != 0) {
                        if (i == 2) {
                            C335420Cyf.LIZ(c0dat2, fragmentActivity);
                        }
                    } else {
                        C335420Cyf.LIZIZ(c0dat2, fragmentActivity);
                    }
                    c0dat2.buildLogParams();
                    InterfaceC330220CqH.LIZ.getClass();
                    c0dat2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                    return c0dat2;
                }
            }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 4), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 4));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$67(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.sameproduct.vie.BaseSimilarProductCardVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$67(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$68(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.sameproduct.vie.SameProductTitleVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$68(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$69(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.sameproduct.vie.SimilarApiErrorVH$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$69(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0063, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l2));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$82(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l1
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r3 = r0.invoke()
            java.lang.String r3 = (java.lang.String) r3
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L64
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L1d:
            if (r6 == 0) goto L49
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L36
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L36
            java.lang.Object r0 = r8.l2     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L36
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L36
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L36
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L36
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L36
            goto L47
        L36:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.jed.ext2.ada.ExtensionsKt$hostViewModel$2"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L1d
        L47:
            if (r0 != 0) goto L80
        L49:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L64:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L81
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L80:
            return r0
        L81:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$82(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$84(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.fav1.vie.MediaMixBaseViewHolder$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$84(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$85(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.fav1.vie.MediaMixViewHolder$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$85(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$86(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.fav1.vie.MediaPlayletViewHolder$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$86(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$87(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.jedi.ext.adapter.JediViewHolder r0 = (com.bytedance.jedi.ext.adapter.JediViewHolder) r0
            androidx.lifecycle.LifecycleOwner r0 = r0.getHost()
            java.lang.Object r7 = com.bytedance.jedi.ext.adapter.ExtensionsKt.findHost(r0)
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6b
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L24:
            if (r6 == 0) goto L50
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L3d
            goto L4e
        L3d:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.p.rate.ada.PoiOrderRateWithVideoViewHolder$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L24
        L4e:
            if (r0 != 0) goto L87
        L50:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L6b:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L87:
            return r0
        L88:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$87(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0066, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r7.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$88(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.bytedance.widget.Widget r0 = (com.bytedance.widget.Widget) r0
            java.lang.Object r7 = r0.getHost()
            java.lang.Object r0 = r8.l2
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            java.lang.String r3 = r0.getName()
            java.lang.String r0 = "viewModelClass.java.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = r7 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L67
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            r6 = r7
        L20:
            if (r6 == 0) goto L4c
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L39
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L39
            java.lang.Object r0 = r8.l1     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L39
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L39
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L39
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L39
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L39
            goto L4a
        L39:
            r5 = move-exception
            java.lang.String r4 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.pr.wid.ProfileWidget$special$$inlined$hostViewModel$default$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            androidx.fragment.app.Fragment r6 = r6.getParentFragment()
            goto L20
        L4a:
            if (r0 != 0) goto L83
        L4c:
            androidx.fragment.app.FragmentActivity r1 = r7.requireActivity()
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
            return r0
        L67:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L84
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r0)
            java.lang.Object r0 = r8.l1
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
            androidx.lifecycle.ViewModel r0 = r1.get(r3, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L83:
            return r0
        L84:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$88(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        Float fValueOf;
        String id;
        InterfaceC321930Ccu interfaceC321930CcuLJIILJJIL;
        String strLIZJ;
        InterfaceC321930Ccu interfaceC321930CcuLJIILJJIL2;
        InterfaceC321930Ccu interfaceC321930CcuLJIILJJIL3;
        String strLIZJ2;
        boolean z = false;
        View view = (View) CollectionsKt___CollectionsKt.getOrNull(ViewKt.getChildren((AnchorV4LoadMoreRecyclerView) aLambdaS281S0300000_7.l1), 0);
        final Integer numValueOf = null;
        if (view != null) {
            fValueOf = Float.valueOf(view.getX());
        } else {
            fValueOf = null;
        }
        if (Intrinsics.areEqual(fValueOf, 0.0f)) {
            ((C322170CdI) aLambdaS281S0300000_7.l2).LIZJ = false;
        }
        if (!((AnchorV4LoadMoreRecyclerView) aLambdaS281S0300000_7.l1).canScrollHorizontally(1)) {
            C322170CdI c322170CdI = (C322170CdI) aLambdaS281S0300000_7.l2;
            if (c322170CdI.LIZJ) {
                Action action = ((ScrollMoreText) aLambdaS281S0300000_7.l0).getAction();
                if (action != null) {
                    id = action.getId();
                } else {
                    id = null;
                }
                if (Intrinsics.areEqual(id, "action_find_same_goods")) {
                    InterfaceC321340Cbx interfaceC321340Cbx = ((C322170CdI) aLambdaS281S0300000_7.l2).LIZIZ;
                    if (interfaceC321340Cbx != null) {
                        String schema = ((ScrollMoreText) aLambdaS281S0300000_7.l0).getSchema();
                        if (schema != null) {
                            strLIZJ2 = C0D0O.LIZJ(schema, (AnchorV4LoadMoreRecyclerView) aLambdaS281S0300000_7.l1, "a1.b8094.c86220.d5841", new Pair[0]);
                        } else {
                            strLIZJ2 = null;
                        }
                        interfaceC321340Cbx.LJ(strLIZJ2, null, ((ScrollMoreText) aLambdaS281S0300000_7.l0).getFindSameType());
                    }
                    InterfaceC321340Cbx interfaceC321340Cbx2 = ((C322170CdI) aLambdaS281S0300000_7.l2).LIZIZ;
                    if (interfaceC321340Cbx2 != null && (interfaceC321930CcuLJIILJJIL3 = interfaceC321340Cbx2.LJIILJJIL()) != null) {
                        interfaceC321930CcuLJIILJJIL3.LJJIIJZLJL(2, null, ((ScrollMoreText) aLambdaS281S0300000_7.l0).getFindSameType());
                    }
                } else if (Intrinsics.areEqual(id, "action_head_view_open_store_page")) {
                    String schema2 = ((ScrollMoreText) aLambdaS281S0300000_7.l0).getSchema();
                    if (schema2 != null) {
                        ECRouterService.INSTANCE.openSchema(((AnchorV4LoadMoreRecyclerView) aLambdaS281S0300000_7.l1).getContext(), schema2);
                    }
                    InterfaceC321340Cbx interfaceC321340Cbx3 = ((C322170CdI) aLambdaS281S0300000_7.l2).LIZIZ;
                    if (interfaceC321340Cbx3 != null && (interfaceC321930CcuLJIILJJIL2 = interfaceC321340Cbx3.LJIILJJIL()) != null) {
                        interfaceC321930CcuLJIILJJIL2.LJIIZILJ();
                    }
                } else {
                    InterfaceC321340Cbx interfaceC321340Cbx4 = ((C322170CdI) aLambdaS281S0300000_7.l2).LIZIZ;
                    if (interfaceC321340Cbx4 != null) {
                        String schema3 = ((ScrollMoreText) aLambdaS281S0300000_7.l0).getSchema();
                        if (schema3 != null) {
                            strLIZJ = C0D0O.LIZJ(schema3, (AnchorV4LoadMoreRecyclerView) aLambdaS281S0300000_7.l1, "a1.b8094.c86220.d5841", new Pair[0]);
                        } else {
                            strLIZJ = null;
                        }
                        interfaceC321340Cbx4.LJ(strLIZJ, null, ((ScrollMoreText) aLambdaS281S0300000_7.l0).getFindSameType());
                    }
                    InterfaceC321340Cbx interfaceC321340Cbx5 = ((C322170CdI) aLambdaS281S0300000_7.l2).LIZIZ;
                    if (interfaceC321340Cbx5 != null && (interfaceC321930CcuLJIILJJIL = interfaceC321340Cbx5.LJIILJJIL()) != null) {
                        interfaceC321930CcuLJIILJJIL.LJJIIJZLJL(2, null, ((ScrollMoreText) aLambdaS281S0300000_7.l0).getFindSameType());
                    }
                }
                View view2 = (View) CollectionsKt___CollectionsKt.getOrNull(ViewKt.getChildren((AnchorV4LoadMoreRecyclerView) aLambdaS281S0300000_7.l1), 1);
                if (view2 != null) {
                    numValueOf = Integer.valueOf(view2.getMeasuredWidth());
                }
                final AnchorV4LoadMoreRecyclerView anchorV4LoadMoreRecyclerView = (AnchorV4LoadMoreRecyclerView) aLambdaS281S0300000_7.l1;
                TimonTransmit.android_view_View_postDelayed(anchorV4LoadMoreRecyclerView, new Runnable() { // from class: X.0CdK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iIntValue;
                        AnchorV4LoadMoreRecyclerView anchorV4LoadMoreRecyclerView2 = anchorV4LoadMoreRecyclerView;
                        Integer num = numValueOf;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        anchorV4LoadMoreRecyclerView2.scrollBy(-iIntValue, 0);
                    }
                }, 100L);
            } else {
                z = true;
            }
            c322170CdI.LIZJ = z;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        long jCurrentTimeMillis;
        CollectYataFirstScreenDurationMonitor collectYataFirstScreenDurationMonitor = (CollectYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2;
        if (collectYataFirstScreenDurationMonitor.LJFF) {
            Lazy lazy = CollectCommonLog.LIZ;
            CollectCommonLog.LIZ("CollectYataFirstScreenDurationMonitor", AFLambdaS303S0000000_7.get$arr$(354));
        } else if (collectYataFirstScreenDurationMonitor.LJI) {
            Lazy lazy2 = CollectCommonLog.LIZ;
            CollectCommonLog.LIZ("CollectYataFirstScreenDurationMonitor", new ALambdaS838S0100000_7((CollectYataFirstScreenPoint) aLambdaS281S0300000_7.l0, 530));
        } else if (collectYataFirstScreenDurationMonitor.LIZLLL.containsKey((CollectYataFirstScreenPoint) aLambdaS281S0300000_7.l0)) {
            Lazy lazy3 = CollectCommonLog.LIZ;
            CollectCommonLog.LIZ("CollectYataFirstScreenDurationMonitor", new ALambdaS838S0100000_7((CollectYataFirstScreenPoint) aLambdaS281S0300000_7.l0, 531));
            ((CollectYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2).LJI = true;
        } else {
            Lazy lazy4 = CollectCommonLog.LIZ;
            CollectCommonLog.LIZ("CollectYataFirstScreenDurationMonitor", new ALambdaS838S0100000_7((CollectYataFirstScreenPoint) aLambdaS281S0300000_7.l0, 532));
            Long l = (Long) aLambdaS281S0300000_7.l1;
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            ((CollectYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2).LIZLLL.put((CollectYataFirstScreenPoint) aLambdaS281S0300000_7.l0, Long.valueOf(jCurrentTimeMillis));
            CollectYataFirstScreenPoint collectYataFirstScreenPoint = (CollectYataFirstScreenPoint) aLambdaS281S0300000_7.l0;
            CollectYataFirstScreenPoint collectYataFirstScreenPoint2 = CollectYataFirstScreenPoint.END;
            if (collectYataFirstScreenPoint == collectYataFirstScreenPoint2) {
                CollectYataFirstScreenDurationMonitor collectYataFirstScreenDurationMonitor2 = (CollectYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2;
                collectYataFirstScreenDurationMonitor2.LJFF = true;
                C0E5M c0e5m = C0E5M.LIZ;
                InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(collectYataFirstScreenDurationMonitor2.LIZJ);
                if (interfaceC338530D8u != null) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) ((CollectYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2).LJ.getValue());
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    interfaceC338530D8u.LIZIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, MiPushMessage.KEY_EXTRA);
                }
                InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(((CollectYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2).LIZJ);
                if (interfaceC338530D8u2 != null) {
                    interfaceC338530D8u2.report();
                }
                final CollectYataFirstScreenDurationMonitor collectYataFirstScreenDurationMonitor3 = (CollectYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2;
                collectYataFirstScreenDurationMonitor3.getClass();
                if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                    final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("api_duration", TuplesKt.to(CollectYataFirstScreenPoint.REQUEST_END, CollectYataFirstScreenPoint.REQUEST_START)), TuplesKt.to("query_net_duration", TuplesKt.to(CollectYataFirstScreenPoint.QUERY_NET_END, CollectYataFirstScreenPoint.QUERY_NET_START)), TuplesKt.to("parse_response_duration", TuplesKt.to(CollectYataFirstScreenPoint.PARSE_RESPONSE_END, CollectYataFirstScreenPoint.PARSE_RESPONSE_START)), TuplesKt.to("render_duration", TuplesKt.to(CollectYataFirstScreenPoint.RENDER_END, CollectYataFirstScreenPoint.RENDER_START)), TuplesKt.to("duration", TuplesKt.to(collectYataFirstScreenPoint2, CollectYataFirstScreenPoint.START))});
                    CollectCommonLog.LIZ("CollectYataFirstScreenDurationMonitor", new Function0<String>() { // from class: com.bytedance.android.shopping.collect.monitor.duration.CollectYataFirstScreenDurationMonitor$printDebugLog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ String invoke() {
                            long jLongValue;
                            List<Pair<String, Pair<CollectYataFirstScreenPoint, CollectYataFirstScreenPoint>>> list = listListOf;
                            CollectYataFirstScreenDurationMonitor collectYataFirstScreenDurationMonitor4 = collectYataFirstScreenDurationMonitor3;
                            StringBuilder sb = new StringBuilder();
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                Pair pair = (Pair) it.next();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append((String) pair.getFirst());
                                sb2.append(':');
                                Long l2 = collectYataFirstScreenDurationMonitor4.LIZLLL.get(((Pair) pair.getSecond()).getFirst());
                                long jLongValue2 = 0;
                                if (l2 != null) {
                                    jLongValue = l2.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                Long l3 = collectYataFirstScreenDurationMonitor4.LIZLLL.get(((Pair) pair.getSecond()).getSecond());
                                if (l3 != null) {
                                    jLongValue2 = l3.longValue();
                                }
                                sb2.append(jLongValue - jLongValue2);
                                sb2.append("  ");
                                sb.append(StringBuilderCache.release(sb2));
                            }
                            String string = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            return string;
                        }
                    });
                }
            } else if (collectYataFirstScreenPoint == CollectYataFirstScreenPoint.RENDER_END) {
                HandlerC361110Dz0 handlerC361110Dz0 = C352130DkW.LIZ;
                C352130DkW.LIZ(new ALambdaS53S0200100_7((CollectYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2, collectYataFirstScreenPoint, jCurrentTimeMillis, 1));
            } else {
                InterfaceC338530D8u interfaceC338530D8u3 = C0E5M.LIZ.get(((CollectYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2).LIZJ);
                if (interfaceC338530D8u3 != null) {
                    interfaceC338530D8u3.LIZJ(jCurrentTimeMillis, ((CollectYataFirstScreenPoint) aLambdaS281S0300000_7.l0).getValue());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00e3  */
    /* JADX WARN: Type inference failed for: r0v30, types: [T, X.0E66] */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, X.0E66] */
    /* JADX WARN: Type inference failed for: r0v41, types: [T, X.0E66] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$44(kotlin.jvm.internal.ALambdaS281S0300000_7 r19) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$44(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0107  */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, X.0E66] */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, X.0E66] */
    /* JADX WARN: Type inference failed for: r0v38, types: [T, X.0E66] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$45(kotlin.jvm.internal.ALambdaS281S0300000_7 r16) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$45(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012e  */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, X.0E66] */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, X.0E66] */
    /* JADX WARN: Type inference failed for: r0v43, types: [T, X.0E66] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$46(kotlin.jvm.internal.ALambdaS281S0300000_7 r16) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$46(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v9, types: [X.0E17] */
    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        String strLJIJJ;
        C0E17 c0e17;
        Object objLJJIFFI = ((C0E62) aLambdaS281S0300000_7.l1).LJJIFFI("bridge_name", Reflection.getOrCreateKotlinClass(String.class));
        String strLJIJ = null;
        if (!(objLJJIFFI instanceof String)) {
            objLJJIFFI = null;
        }
        final String str = (String) objLJJIFFI;
        Object objLJJIFFI2 = ((C0E62) aLambdaS281S0300000_7.l1).LJJIFFI("bridge_params", Reflection.getOrCreateKotlinClass(Map.class));
        if (!(objLJJIFFI2 instanceof Map)) {
            objLJJIFFI2 = null;
        }
        final Map map = (Map) objLJJIFFI2;
        Object objLJJIFFI3 = ((C0E62) aLambdaS281S0300000_7.l1).LJJIFFI("bridgeCallbackEventName", Reflection.getOrCreateKotlinClass(String.class));
        if (!(objLJJIFFI3 instanceof String)) {
            objLJJIFFI3 = null;
        }
        final String str2 = (String) objLJJIFFI3;
        try {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderCommonUseBridgeFunction", new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonUseBridgeFunction$onExecuteAsync$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    String str3 = str;
                    Map<String, Object> map2 = map;
                    String str4 = str2;
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("selfUseBridge  bridgeName:");
                    sb2.append(str3);
                    sb2.append("  ");
                    sb.append(StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("bridgeParams:");
                    sb3.append(C599702Fk.LIZIZ(map2));
                    sb3.append("  ");
                    sb.append(StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("bridgeCallbackEventName:");
                    sb4.append(str4);
                    sb4.append("  ");
                    sb.append(StringBuilderCache.release(sb4));
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                }
            });
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ord1.com.eve.fun1.OrderCommonUseBridgeFunction$onExecuteAsync$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                final OrderCommonUseBridgeFunction orderCommonUseBridgeFunction = (OrderCommonUseBridgeFunction) aLambdaS281S0300000_7.l2;
                final C0E62 c0e62 = (C0E62) aLambdaS281S0300000_7.l1;
                c0e17 = new C0E1F() { // from class: X.0E17
                    @Override // X.C0E1F
                    public final void onResult(JSONObject params) {
                        AbsYataEventCenter absYataEventCenterLJIIJJI;
                        String strLJIJJ2;
                        Intrinsics.checkNotNullParameter(params, "params");
                        YaTaInstance yaTaInstance = orderCommonUseBridgeFunction.LIZIZ;
                        if (yaTaInstance != null && (absYataEventCenterLJIIJJI = yaTaInstance.LJIIJJI()) != null) {
                            C0E63 c0e63 = C0E62.LIZIZ;
                            YaTaInstance yaTaInstance2 = orderCommonUseBridgeFunction.LIZIZ;
                            View viewLJIJJLI = c0e62.LJIJJLI();
                            C0E6Y c0e6yLJIJI = c0e62.LJIJI();
                            if (c0e6yLJIJI != null) {
                                strLJIJJ2 = c0e6yLJIJI.LJIJJ();
                            } else {
                                strLJIJJ2 = null;
                            }
                            absYataEventCenterLJIIJJI.LJII(c0e63.LIZ(yaTaInstance2, viewLJIJJLI, strLJIJJ2, str2, C0D6O.LIZ(params), "OrderCommonUseBridgeFunction"));
                        }
                    }
                };
            } else {
                c0e17 = null;
            }
            if (ECSettingKeys.getEC_ORDER_LIST_DURATION_PERF()) {
                ((OrderCommonUseBridgeFunction) aLambdaS281S0300000_7.l2).LIZJ.preload();
            }
            ((OrderCommonUseBridgeFunction) aLambdaS281S0300000_7.l2).LIZJ.LIZ(str, C599702Fk.LIZIZ(map), c0e17);
            ((Function1) aLambdaS281S0300000_7.l0).invoke(C0E67.LIZJ(false, null, null, 7));
        } else {
            ((Function1) aLambdaS281S0300000_7.l0).invoke(C0E67.LIZ(false, false, "bridgeName isNullOrBlank", null, null, 57));
            C0E62 c0e622 = (C0E62) aLambdaS281S0300000_7.l1;
            StringBuilder sb = new StringBuilder("OrderCommonUseBridgeFunction-doExecuteASync: bridgeName is null ");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("renderNodeKey:");
            C0E6Y c0e6yLJIJI = c0e622.LJIJI();
            if (c0e6yLJIJI != null) {
                strLJIJJ = c0e6yLJIJI.LJIJJ();
            } else {
                strLJIJJ = null;
            }
            sb2.append(strLJIJJ);
            sb2.append(' ');
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("name:");
            C0E6Y c0e6yLJIJI2 = c0e622.LJIJI();
            if (c0e6yLJIJI2 != null) {
                strLJIJ = c0e6yLJIJI2.LJIJ();
            }
            sb3.append(strLJIJ);
            sb.append(StringBuilderCache.release(sb3));
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            OrderCommonErrorMonitorKt.LIZ(((OrderCommonUseBridgeFunction) aLambdaS281S0300000_7.l2).LIZ.LJI(), "SELF_FUN_ERROR", string, MapsKt__MapsKt.emptyMap());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor2;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor3;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchViewModel", AFLambdaS303S0000000_7.get$arr$(640));
        C0E05 c0e05 = (C0E05) aLambdaS281S0300000_7.l1;
        if (c0e05 != null && (orderCommonFirstScreenMonitor3 = c0e05.LIZ) != null) {
            orderCommonFirstScreenMonitor3.LIZ(FirstScreenPoint.REQUEST_START);
        }
        C0E05 c0e052 = (C0E05) aLambdaS281S0300000_7.l1;
        if (c0e052 != null && (orderCommonFirstScreenMonitor2 = c0e052.LIZ) != null) {
            orderCommonFirstScreenMonitor2.LIZ(FirstScreenPoint.QUERY_NET_START);
        }
        OrderSearchResultViewModel orderSearchResultViewModel = (OrderSearchResultViewModel) aLambdaS281S0300000_7.l2;
        OrderSearchResultParams orderSearchResultParams = orderSearchResultViewModel.b.LJ;
        if (orderSearchResultParams == null) {
            OrderCommonErrorMonitorKt.LIZ(orderSearchResultViewModel.d, "SERIOUS_BUSINESS_ERROR", "OrderSearchViewModel-doFirstScreenQuery: params is null", MapsKt__MapsKt.emptyMap());
        } else {
            BtmModel btmModel = new BtmModel();
            Context context = (Context) aLambdaS281S0300000_7.l0;
            btmModel.setBtm("a1.b5418.c36711.d543737");
            if (!(context instanceof OrderSearchResultActivity)) {
                context = null;
            }
            PageFinder pageFinderVia = PageFinder.via(context);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmModel.setPageFinder(pageFinderVia);
            btmModel.setBcm(new BcmParams());
            C0E05 c0e053 = (C0E05) aLambdaS281S0300000_7.l1;
            if (c0e053 != null && (orderCommonFirstScreenMonitor = c0e053.LIZ) != null) {
                orderCommonFirstScreenMonitor.LIZ(FirstScreenPoint.FETCH_START);
            }
            Observable observableSubscribeOn = OrderCommonRepository.LIZ(((OrderSearchResultViewModel) aLambdaS281S0300000_7.l2).d, new OrderCommonYataRequest(C361630Dzq.LIZ(C361630Dzq.LIZIZ(orderSearchResultParams), orderSearchResultParams.isHideGul(), EcomBcmTracker.appendEntranceInfoWhenCartAdd(btmModel, new JSONObject()), ((OrderSearchResultViewModel) aLambdaS281S0300000_7.l2).b.LIZJ, EcomBcmTracker.getBcmChainWhenCartAdd(btmModel), orderSearchResultParams.getSchemaParamsMap()), null, "1.21.0")).subscribeOn(Schedulers.newThread());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            OrderCommonRepository.LIZJ(observableSubscribeOn, ((OrderSearchResultViewModel) aLambdaS281S0300000_7.l2).d, new ALambdaS838S0100000_7((C0E05) aLambdaS281S0300000_7.l1, 919), new ALambdaS891S0100000_7((C0E05) aLambdaS281S0300000_7.l1, 439)).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS480S0200000_7((C0E05) aLambdaS281S0300000_7.l1, (OrderSearchResultViewModel) aLambdaS281S0300000_7.l2, 152), 90), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7((OrderSearchResultViewModel) aLambdaS281S0300000_7.l2, 440), 90));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        long jCurrentTimeMillis;
        SkuYataFirstScreenDurationMonitor skuYataFirstScreenDurationMonitor = (SkuYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2;
        if (skuYataFirstScreenDurationMonitor.LJFF) {
            Lazy lazy = SkuCommonLog.LIZ;
            SkuCommonLog.LIZ("SkuYataFirstScreenDurationMonitor", AFLambdaS303S0000000_7.get$arr$(674));
        } else if (skuYataFirstScreenDurationMonitor.LJI) {
            Lazy lazy2 = SkuCommonLog.LIZ;
            SkuCommonLog.LIZ("SkuYataFirstScreenDurationMonitor", new ALambdaS838S0100000_7((SkuYataFirstScreenPoint) aLambdaS281S0300000_7.l0, 949));
        } else if (skuYataFirstScreenDurationMonitor.LIZLLL.containsKey((SkuYataFirstScreenPoint) aLambdaS281S0300000_7.l0)) {
            Lazy lazy3 = SkuCommonLog.LIZ;
            SkuCommonLog.LIZ("SkuYataFirstScreenDurationMonitor", new ALambdaS838S0100000_7((SkuYataFirstScreenPoint) aLambdaS281S0300000_7.l0, 950));
            ((SkuYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2).LJI = true;
        } else {
            Lazy lazy4 = SkuCommonLog.LIZ;
            SkuCommonLog.LIZ("SkuYataFirstScreenDurationMonitor", new ALambdaS838S0100000_7((SkuYataFirstScreenPoint) aLambdaS281S0300000_7.l0, 951));
            Long l = (Long) aLambdaS281S0300000_7.l1;
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            ((SkuYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2).LIZLLL.put((SkuYataFirstScreenPoint) aLambdaS281S0300000_7.l0, Long.valueOf(jCurrentTimeMillis));
            SkuYataFirstScreenPoint skuYataFirstScreenPoint = (SkuYataFirstScreenPoint) aLambdaS281S0300000_7.l0;
            SkuYataFirstScreenPoint skuYataFirstScreenPoint2 = SkuYataFirstScreenPoint.END;
            if (skuYataFirstScreenPoint == skuYataFirstScreenPoint2) {
                SkuYataFirstScreenDurationMonitor skuYataFirstScreenDurationMonitor2 = (SkuYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2;
                skuYataFirstScreenDurationMonitor2.LJFF = true;
                C0E5M c0e5m = C0E5M.LIZ;
                InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(skuYataFirstScreenDurationMonitor2.LIZJ);
                if (interfaceC338530D8u != null) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) ((SkuYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2).LJ.getValue());
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    interfaceC338530D8u.LIZIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, MiPushMessage.KEY_EXTRA);
                }
                InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(((SkuYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2).LIZJ);
                if (interfaceC338530D8u2 != null) {
                    interfaceC338530D8u2.report();
                }
                final SkuYataFirstScreenDurationMonitor skuYataFirstScreenDurationMonitor3 = (SkuYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2;
                skuYataFirstScreenDurationMonitor3.getClass();
                if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                    final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("api_duration", TuplesKt.to(SkuYataFirstScreenPoint.REQUEST_END, SkuYataFirstScreenPoint.REQUEST_START)), TuplesKt.to("query_net_duration", TuplesKt.to(SkuYataFirstScreenPoint.QUERY_NET_END, SkuYataFirstScreenPoint.QUERY_NET_START)), TuplesKt.to("parse_response_duration", TuplesKt.to(SkuYataFirstScreenPoint.PARSE_RESPONSE_END, SkuYataFirstScreenPoint.PARSE_RESPONSE_START)), TuplesKt.to("render_duration", TuplesKt.to(SkuYataFirstScreenPoint.RENDER_END, SkuYataFirstScreenPoint.RENDER_START)), TuplesKt.to("duration", TuplesKt.to(skuYataFirstScreenPoint2, SkuYataFirstScreenPoint.START))});
                    SkuCommonLog.LIZ("SkuYataFirstScreenDurationMonitor", new Function0<String>() { // from class: com.bytedance.android.shopping.sku.common.monitor.duration.SkuYataFirstScreenDurationMonitor$printDebugLog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ String invoke() {
                            long jLongValue;
                            List<Pair<String, Pair<SkuYataFirstScreenPoint, SkuYataFirstScreenPoint>>> list = listListOf;
                            SkuYataFirstScreenDurationMonitor skuYataFirstScreenDurationMonitor4 = skuYataFirstScreenDurationMonitor3;
                            StringBuilder sb = new StringBuilder();
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                Pair pair = (Pair) it.next();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append((String) pair.getFirst());
                                sb2.append(':');
                                Long l2 = skuYataFirstScreenDurationMonitor4.LIZLLL.get(((Pair) pair.getSecond()).getFirst());
                                long jLongValue2 = 0;
                                if (l2 != null) {
                                    jLongValue = l2.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                Long l3 = skuYataFirstScreenDurationMonitor4.LIZLLL.get(((Pair) pair.getSecond()).getSecond());
                                if (l3 != null) {
                                    jLongValue2 = l3.longValue();
                                }
                                sb2.append(jLongValue - jLongValue2);
                                sb2.append("  ");
                                sb.append(StringBuilderCache.release(sb2));
                            }
                            String string = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            return string;
                        }
                    });
                }
            } else if (skuYataFirstScreenPoint == SkuYataFirstScreenPoint.RENDER_END) {
                HandlerC361120Dz1 handlerC361120Dz1 = SkuCommonThreadUtils.LIZ;
                SkuCommonThreadUtils.LIZJ(new ALambdaS53S0200100_7((SkuYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2, skuYataFirstScreenPoint, jCurrentTimeMillis, 2));
            } else {
                InterfaceC338530D8u interfaceC338530D8u3 = C0E5M.LIZ.get(((SkuYataFirstScreenDurationMonitor) aLambdaS281S0300000_7.l2).LIZJ);
                if (interfaceC338530D8u3 != null) {
                    interfaceC338530D8u3.LIZJ(jCurrentTimeMillis, ((SkuYataFirstScreenPoint) aLambdaS281S0300000_7.l0).getValue());
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS281S0300000_7 aLambdaS281S0300000_7) {
        C349910Dgw c349910Dgw;
        String string;
        String string2;
        long jLongValue;
        String string3;
        String marketChannel;
        String string4;
        String string5;
        String string6;
        Number number;
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuSelfFun-selfAutoApplyCoupon", new ALambdaS838S0100000_7((C0E62) aLambdaS281S0300000_7.l1, 970));
        SkuYataAutoApplyCouponFunction skuYataAutoApplyCouponFunction = (SkuYataAutoApplyCouponFunction) aLambdaS281S0300000_7.l2;
        C0E62 c0e62 = (C0E62) aLambdaS281S0300000_7.l1;
        SkuParams skuParams = skuYataAutoApplyCouponFunction.LIZ.getViewModel().a;
        C349920Dgx c349920DgxYk1 = skuYataAutoApplyCouponFunction.LIZ.getViewModel().Yk1();
        Integer intOrNull = null;
        if (c349920DgxYk1 != null) {
            c349910Dgw = c349920DgxYk1.LIZLLL;
        } else {
            c349910Dgw = null;
        }
        Object objLJJIFFI = c0e62.LJJIFFI("product_id", Reflection.getOrCreateKotlinClass(Object.class));
        if ((objLJJIFFI instanceof Object) && objLJJIFFI != null) {
            string = objLJJIFFI.toString();
        } else {
            string = null;
        }
        String str = (String) C348050Ddw.LIZIZ(c349910Dgw, "自动领券 product_id", string, skuParams.getProductId());
        Object objLJJIFFI2 = c0e62.LJJIFFI("shop_id", Reflection.getOrCreateKotlinClass(Object.class));
        if ((objLJJIFFI2 instanceof Object) && objLJJIFFI2 != null) {
            string2 = objLJJIFFI2.toString();
        } else {
            string2 = null;
        }
        String str2 = (String) C348050Ddw.LIZIZ(c349910Dgw, "自动领券 shop_id", string2, skuParams.getShopId());
        Object objLJJIFFI3 = c0e62.LJJIFFI("price", Reflection.getOrCreateKotlinClass(Object.class));
        if (!(objLJJIFFI3 instanceof Object)) {
            objLJJIFFI3 = null;
        }
        if ((objLJJIFFI3 instanceof Number) && (number = (Number) objLJJIFFI3) != null) {
            jLongValue = number.longValue();
        } else {
            jLongValue = 0;
        }
        Object objLJJIFFI4 = c0e62.LJJIFFI("marketing_channel", Reflection.getOrCreateKotlinClass(Object.class));
        if ((objLJJIFFI4 instanceof Object) && objLJJIFFI4 != null) {
            string3 = objLJJIFFI4.toString();
        } else {
            string3 = null;
        }
        SkuExtraData skuExtraData = skuParams.getSkuExtraData();
        if (skuExtraData != null) {
            marketChannel = skuExtraData.getMarketChannel();
        } else {
            marketChannel = null;
        }
        String str3 = (String) C348050Ddw.LIZIZ(c349910Dgw, "自动领券 marketing_channel", string3, marketChannel);
        Object objLJJIFFI5 = c0e62.LJJIFFI("author_id", Reflection.getOrCreateKotlinClass(Object.class));
        if ((objLJJIFFI5 instanceof Object) && objLJJIFFI5 != null) {
            string4 = objLJJIFFI5.toString();
        } else {
            string4 = null;
        }
        String str4 = (String) C348050Ddw.LIZIZ(c349910Dgw, "自动领券 author_id", string4, skuParams.getAuthorId());
        String secAuthorId = skuParams.getSecAuthorId();
        Object objLJJIFFI6 = c0e62.LJJIFFI("channel_id", Reflection.getOrCreateKotlinClass(Object.class));
        if ((objLJJIFFI6 instanceof Object) && objLJJIFFI6 != null) {
            string5 = objLJJIFFI6.toString();
        } else {
            string5 = null;
        }
        String str5 = (String) C348050Ddw.LIZIZ(c349910Dgw, "自动领券 channel_id", string5, skuParams.getChannelId());
        Object objLJJIFFI7 = c0e62.LJJIFFI("channel_type", Reflection.getOrCreateKotlinClass(Object.class));
        if ((objLJJIFFI7 instanceof Object) && objLJJIFFI7 != null && (string6 = objLJJIFFI7.toString()) != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string6);
        }
        Integer num = (Integer) C348050Ddw.LIZIZ(c349910Dgw, "自动领券 channel_type", intOrNull, skuParams.getChannelType());
        String str6 = "";
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str4 != null) {
            str6 = str4;
        }
        C351480DjT c351480DjT = new C351480DjT(str, str2, jLongValue, str3, str6, secAuthorId, str5, num);
        SkuYataApi.LIZ.getClass();
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(((SkuYataApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com/", SkuYataApi.class)).applyCouponAuto(c351480DjT.LIZ, c351480DjT.LIZIZ, c351480DjT.LIZJ, c351480DjT.LIZLLL, c351480DjT.LJ, c351480DjT.LJFF, c351480DjT.LJI, c351480DjT.LJII)).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS480S0200000_7((SkuYataAutoApplyCouponFunction) aLambdaS281S0300000_7.l2, (SkuYataAutoApplyCouponFunction) aLambdaS281S0300000_7.l0, (Function1<? super C0E66, Unit>) 159), 92), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7((Function1) aLambdaS281S0300000_7.l0, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 467), 92));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, ((SkuYataAutoApplyCouponFunction) aLambdaS281S0300000_7.l2).LIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00f1, code lost:
    
        return (com.bytedance.jedi.arch.JediViewModel) androidx.lifecycle.ViewModelProviders.of(r2.requireActivity(), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r3, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r8.l1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$91(kotlin.jvm.internal.ALambdaS281S0300000_7 r8) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$91(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:71:0x0247
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:103:0x01b3, B:50:0x0199], limit reached: 113 */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0280 A[Catch: Exception -> 0x02c4, TryCatch #12 {Exception -> 0x02c4, blocks: (B:80:0x0250, B:82:0x0280, B:83:0x02ab), top: B:121:0x0250 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS281S0300000_7 r23) {
        /*
            Method dump skipped, instructions count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS281S0300000_7.invoke$2(kotlin.jvm.internal.ALambdaS281S0300000_7):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(C0E07 c0e07, Ref.LongRef longRef, OrderListRequestViewModel orderListRequestViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0e07;
        this.l1 = longRef;
        this.l2 = orderListRequestViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS281S0300000_7(AbstractC356710Dru abstractC356710Dru, AbstractC356710Dru<?, ?> abstractC356710Dru2, C358600Dux c358600Dux, C355940Dqf c355940Dqf) {
        super(0);
        this.$t = c355940Dqf;
        this.l0 = abstractC356710Dru;
        this.l1 = abstractC356710Dru2;
        this.l2 = c358600Dux;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(Widget widget, KClass kClass, KClass kClass2, int i) {
        super(0);
        this.$t = i;
        this.l0 = widget;
        this.l1 = kClass;
        this.l2 = kClass2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(PromotionProductStruct promotionProductStruct, View view, ProductCardViewModel productCardViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = promotionProductStruct;
        this.l1 = view;
        this.l2 = productCardViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(JediViewHolder jediViewHolder, KClass kClass, SearchGifViewHolder searchGifViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = jediViewHolder;
        this.l1 = kClass;
        this.l2 = searchGifViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(JediViewHolder jediViewHolder, KClass kClass, KClass kClass2, int i) {
        super(0);
        this.$t = i;
        this.l0 = jediViewHolder;
        this.l1 = kClass;
        this.l2 = kClass2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(DownLinkDataResponse downLinkDataResponse, OrderSearchRequestType orderSearchRequestType, OrderSearchResultRefreshHelper orderSearchResultRefreshHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = downLinkDataResponse;
        this.l1 = orderSearchRequestType;
        this.l2 = orderSearchResultRefreshHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS281S0300000_7(AnchorV4VM anchorV4VM, C325630Cis c325630Cis, AnchorV4PlaybackArea anchorV4PlaybackArea, int i) {
        super(0);
        this.$t = i;
        this.l0 = anchorV4VM;
        this.l1 = c325630Cis;
        this.l2 = anchorV4PlaybackArea;
    }
}
