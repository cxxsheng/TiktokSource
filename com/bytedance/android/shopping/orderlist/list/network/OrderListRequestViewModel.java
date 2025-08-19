package com.bytedance.android.shopping.orderlist.list.network;

import X.C0DV5;
import X.C0E05;
import X.C0E06;
import X.C0E07;
import X.C0E08;
import X.C0E09;
import X.C0E0O;
import X.C0E26;
import X.C337620D5h;
import X.C358600Dux;
import X.C359760Dwp;
import X.C361660Dzt;
import X.C361670Dzu;
import X.C361700Dzx;
import X.C362400E2p;
import X.C363040E5b;
import X.C420601dZ;
import X.InterfaceC359500DwP;
import X.InterfaceC362410E2q;
import Y.AActionS573S0100000_7;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.shopping.orderlist.common.controller.OrderListPreloadController;
import com.bytedance.android.shopping.orderlist.common.model.OrderListRenderWithPreloadCode;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.FirstScreenPoint;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitor;
import com.bytedance.android.shopping.orderlist.common.repo.OrderCommonRepository;
import com.bytedance.android.shopping.orderlist.common.repo.OrderCommonYataRequest;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.list.cache.OrderCacheManager;
import com.bytedance.android.shopping.orderlist.list.cache.OrderListCacheKey;
import com.bytedance.android.shopping.orderlist.list.cache.SingleOrderListCache;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRequestType;
import com.bytedance.android.shopping.orderlist.list.starter.OrderListParams;
import com.bytedance.android.shopping.orderlist.list.tracker.OrderListTracker;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS24S0200100_7;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class OrderListRequestViewModel implements InterfaceC362410E2q {
    public static final Map<String, OrderListRequestViewModel> x = new LinkedHashMap();
    public final /* synthetic */ C0DV5 a;
    public final String b;
    public YaTaInstance c;
    public boolean d;
    public boolean e;
    public OrderListViewModel f;
    public OrderCacheManager g;
    public BtmModel h;
    public C0E05 i;
    public OrderListParams j;
    public C0E09 k;
    public C0E07 l;

    /* renamed from: m, reason: collision with root package name */
    public Function2<? super C0E09, ? super C0E07, Unit> f7206m;
    public C359760Dwp n;
    public final C0E08<C0E09> o;
    public Function1<? super C359760Dwp, Unit> p;
    public boolean q;
    public Function1<? super C359760Dwp, Unit> r;
    public Function2<? super Boolean, ? super C358600Dux, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public Function4<? super Boolean, ? super Boolean, ? super C0E0O, ? super C358600Dux, Unit> f7207t;
    public Function2<? super C0E09, ? super OrderListRequestType, Unit> u;
    public Function1<? super OrderListRequestType, Unit> v;
    public Function1<? super SingleOrderListCache, Unit> w;

    @Override // X.InterfaceC362410E2q
    public final void LJLLILLLL() {
        this.a.LJLLILLLL();
    }

    @Override // X.InterfaceC362410E2q
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    public final void LJ() {
        DownLinkData downLinkDataLIZ;
        YataProtocol yataProtocolLJII;
        OrderCacheManager orderCacheManager = this.g;
        if (orderCacheManager != null) {
            YaTaInstance yaTaInstance = this.c;
            if (yaTaInstance != null && (yataProtocolLJII = yaTaInstance.LJII(1)) != null) {
                downLinkDataLIZ = C363040E5b.LIZ(yataProtocolLJII);
            } else {
                downLinkDataLIZ = null;
            }
            orderCacheManager.LIZIZ(new C0E0O(new DownLinkDataResponse(downLinkDataLIZ), 1, false));
        }
    }

    public final void onChunkEvent(C359760Dwp c359760Dwp) {
        Function1<? super C359760Dwp, Unit> function1 = this.r;
        if (function1 != null) {
            function1.invoke(c359760Dwp);
        }
    }

    public OrderListRequestViewModel(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.a = new C0DV5();
        this.b = sessionId;
        this.d = true;
        this.l = new C0E07(OrderListRequestType.FIRST_REQUEST, 0, false, false, false, null, 254);
        this.o = new C0E08<>(new ArrayDeque(), new ALambdaS891S0100000_7(this, 435));
    }

    public final void LIZLLL(C0E09 c0e09, C0E07 c0e07) {
        OrderListTracker orderListTracker;
        OrderListViewModel orderListViewModel = this.f;
        if (orderListViewModel != null) {
            orderListTracker = orderListViewModel.c;
        } else {
            orderListTracker = null;
        }
        OrderCommonErrorMonitorKt.LIZJ(orderListTracker, "OrderListFragment-onOrderListQuerySuccess", new ALambdaS281S0300000_7(c0e09, this, c0e07, 59));
    }

    public final OrderCommonYataRequest LIZIZ(boolean z, boolean z2) {
        Map mapLIZ;
        YaTaInstance yaTaInstance;
        JSONObject jSONObjectAppendEntranceInfoWhenCartAdd;
        String bcmChainWhenCartAdd;
        Integer numValueOf;
        int iLJI;
        C361670Dzu c361670Dzu;
        C0E26 c0e26;
        String strLJIILL = null;
        if (z) {
            OrderListParams orderListParams = this.j;
            BtmModel btmModel = this.h;
            if (btmModel != null) {
                jSONObjectAppendEntranceInfoWhenCartAdd = EcomBcmTracker.appendEntranceInfoWhenCartAdd(btmModel, new JSONObject());
            } else {
                jSONObjectAppendEntranceInfoWhenCartAdd = null;
            }
            String str = this.b;
            BtmModel btmModel2 = this.h;
            if (btmModel2 != null) {
                bcmChainWhenCartAdd = EcomBcmTracker.getBcmChainWhenCartAdd(btmModel2);
            } else {
                bcmChainWhenCartAdd = null;
            }
            Boolean boolValueOf = Boolean.valueOf(this.d);
            OrderListViewModel orderListViewModel = this.f;
            if (orderListViewModel != null && (c361670Dzu = orderListViewModel.b) != null && (c0e26 = c361670Dzu.LJFF) != null) {
                iLJI = c0e26.LIZLLL;
            } else {
                OrderListParams orderListParams2 = this.j;
                if (orderListParams2 != null) {
                    numValueOf = Integer.valueOf(orderListParams2.getTabId());
                } else {
                    numValueOf = null;
                }
                iLJI = C337620D5h.LJI(numValueOf);
            }
            mapLIZ = C361660Dzt.LIZ(orderListParams, jSONObjectAppendEntranceInfoWhenCartAdd, str, bcmChainWhenCartAdd, boolValueOf, iLJI);
        } else {
            mapLIZ = null;
        }
        if (z2 && (yaTaInstance = this.c) != null) {
            strLJIILL = yaTaInstance.LJIILL();
        }
        return new OrderCommonYataRequest(mapLIZ, strLJIILL, "1.21.0");
    }

    public final void LIZ(C0E07 config, boolean z) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(config, "config");
        if (z) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderListRequestViewModel", AFLambdaS303S0000000_7.get$arr$(550));
            long jCurrentTimeMillis = System.currentTimeMillis();
            OrderCommonYataRequest orderCommonYataRequestLIZIZ = LIZIZ(config.LIZLLL, config.LJ);
            this.l = config;
            Observable observableSubscribeOn = OrderCommonRepository.LIZIZ(config.LJII, orderCommonYataRequestLIZIZ).subscribeOn(Schedulers.io());
            if (observableSubscribeOn != null && (disposableSubscribe = observableSubscribeOn.subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS24S0200100_7(this, jCurrentTimeMillis, config, 11), 88), new AConsumerS95S0100000_7((Function1) new ALambdaS480S0200000_7(this, config, 143), 88))) != null) {
                C362400E2p.LIZ(disposableSubscribe, this);
                return;
            }
            return;
        }
        Lazy lazy2 = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("OrderListRequestViewModel", AFLambdaS303S0000000_7.get$arr$(553));
        this.l = config;
        OrderCommonYataRequest orderCommonYataRequestLIZIZ2 = LIZIZ(config.LIZLLL, config.LJ);
        Ref.LongRef longRef = new Ref.LongRef();
        Observable observableSubscribeOn2 = OrderCommonRepository.LIZ(config.LJII, orderCommonYataRequestLIZIZ2).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn2, "subscribeOn(...)");
        Disposable disposableSubscribe2 = OrderCommonRepository.LIZJ(observableSubscribeOn2, config.LJII, new ALambdaS281S0300000_7(config, longRef, this, 57), new ALambdaS230S0300000_7(config, this, longRef, 25)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS480S0200000_7(config, this, 144), 88), new AConsumerS95S0100000_7((Function1) new ALambdaS480S0200000_7(this, config, 145), 88));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        C362400E2p.LIZ(disposableSubscribe2, this);
    }

    public final void LIZJ(final OrderListFragment fragment, C0E07 config) {
        Object value;
        boolean z;
        DownLinkDataResponse downLinkDataResponse;
        OrderListTracker orderListTracker;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor;
        C0E06 c0e06;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor2;
        Context applicationContext;
        Object value2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(config, "config");
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("order_list_cache_context_opt", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("order_list_cache_context_opt", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("order_list_cache_context_opt", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Number) hostSettings).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderListRequestViewModel", AFLambdaS303S0000000_7.get$arr$(556));
            Context context = fragment.getContext();
            if (context != null) {
                applicationContext = context.getApplicationContext();
            } else {
                applicationContext = null;
            }
            this.g = new OrderCacheManager(applicationContext, this.j);
        } else {
            this.g = new OrderCacheManager(fragment.getContext(), this.j);
        }
        this.c = fragment.l;
        this.f = fragment.zV();
        BtmModel btmModel = new BtmModel();
        btmModel.setBtm("a1.b6871.c36711.d543737");
        PageFinder pageFinderVia = PageFinder.via((Fragment) fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        btmModel.setPageFinder(pageFinderVia);
        btmModel.setBcm(new BcmParams());
        this.h = btmModel;
        this.e = true;
        this.l = config;
        this.s = new ALambdaS944S0100000_7(fragment, 120);
        this.f7207t = new Function4<Boolean, Boolean, C0E0O, C358600Dux, Unit>() { // from class: com.bytedance.android.shopping.orderlist.list.network.OrderListRequestViewModel$initWhenFragmentCreated$4
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2, C0E0O c0e0o, C358600Dux c358600Dux) {
                C0E0O response = c0e0o;
                Intrinsics.checkNotNullParameter(response, "response");
                fragment.Zm(bool.booleanValue(), bool2.booleanValue(), response, c358600Dux);
                return Unit.INSTANCE;
            }
        };
        this.r = new ALambdaS891S0100000_7(fragment, 432);
        this.u = new ALambdaS944S0100000_7(fragment, BuildConfig.VERSION_CODE);
        this.v = new ALambdaS891S0100000_7(fragment, 433);
        this.w = new ALambdaS891S0100000_7(fragment, 434);
        Function2<? super Boolean, ? super C358600Dux, Unit> function2 = this.s;
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, null);
        }
        if (OrderListPreloadController.LIZ) {
            C0E05 c0e05 = this.i;
            if (c0e05 != null && (orderCommonFirstScreenMonitor2 = c0e05.LIZ) != null) {
                orderCommonFirstScreenMonitor2.LJI(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("preload_protocol_check", OrderListPreloadController.LJII)));
            }
            C0E05 c0e052 = this.i;
            if (c0e052 != null && (c0e06 = c0e052.LIZLLL) != null) {
                Map<String, String> map = c0e06.LIZIZ;
                map.put("result_code", String.valueOf(OrderListPreloadController.LJII));
                map.put("preload_scheme_net_duration", String.valueOf(OrderListPreloadController.LJIIIIZZ));
                map.put("preload_query_net_duration", String.valueOf(OrderListPreloadController.LJIIIZ));
                map.put("preload_duration", String.valueOf(OrderListPreloadController.LJIIJ));
                InterfaceC359500DwP interfaceC359500DwP = c0e06.LIZ.get();
                if (interfaceC359500DwP != null) {
                    interfaceC359500DwP.LIZ("ies_ecommerce_fe_custom_log", c0e06.LIZIZ);
                }
            }
        }
        OrderListPreloadController.LIZJ++;
        Lazy lazy2 = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListRequestViewModel", AFLambdaS303S0000000_7.get$arr$(557));
        if (OrderListPreloadController.LIZ()) {
            C361700Dzx c361700Dzx = OrderListPreloadController.LIZLLL;
            if (c361700Dzx != null && (downLinkDataResponse = c361700Dzx.LIZLLL) != null) {
                C0E09 c0e09 = new C0E09(this.b, new C0E0O(downLinkDataResponse, 1, false), false);
                OrderListRequestType orderListRequestType = OrderListRequestType.PRELOAD_REQUEST;
                OrderListViewModel orderListViewModel = this.f;
                if (orderListViewModel != null) {
                    orderListTracker = orderListViewModel.c;
                } else {
                    orderListTracker = null;
                }
                C0E07 c0e07 = new C0E07(orderListRequestType, 0, true, false, false, orderListTracker, 122);
                C0E05 c0e053 = this.i;
                if (c0e053 != null && (orderCommonFirstScreenMonitor = c0e053.LIZ) != null) {
                    orderCommonFirstScreenMonitor.LIZ(FirstScreenPoint.RENDER_START);
                }
                LIZLLL(c0e09, c0e07);
                EventBusWrapper.post(new C420601dZ(OrderListPreloadController.LJI, OrderListRenderWithPreloadCode.RESULT_SUCCESS.getCode()));
                OrderListPreloadController.LIZLLL = null;
                OrderListPreloadController.LJ = "";
                OrderListPreloadController.LJI = null;
                OrderListPreloadController.LJFF = null;
                OrderListPreloadController.LJII = null;
                OrderListPreloadController.LJIIIIZZ = 0L;
                OrderListPreloadController.LJIIIZ = 0L;
                OrderListPreloadController.LJIIJ = 0L;
                OrderListPreloadController.LIZ = false;
            }
        } else if (BusinessSample.LJIILL()) {
            Disposable disposableSubscribe = Completable.fromAction(new AActionS573S0100000_7(this, 7)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Action() { // from class: com.bytedance.android.shopping.orderlist.list.network.OrderListRequestViewModel$initWhenFragmentCreated$12
                @Override // io.reactivex.functions.Action
                public final void run() {
                    Boolean boolValueOf;
                    OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor3;
                    OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor4;
                    OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor5;
                    OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor6;
                    OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor7;
                    OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor8;
                    String bizIdentity;
                    OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor9;
                    Object obj;
                    OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor10;
                    Lazy lazy3 = OrderCommonLog.LIZ;
                    OrderCommonLog.LIZJ("OrderListRequestViewModel", AFLambdaS303S0000000_7.get$arr$(554));
                    OrderListRequestViewModel orderListRequestViewModel = this.a;
                    if (orderListRequestViewModel.g != null && BusinessSample.LJIILL()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C0E05 c0e054 = orderListRequestViewModel.i;
                        if (c0e054 != null && (orderCommonFirstScreenMonitor10 = c0e054.LIZ) != null) {
                            orderCommonFirstScreenMonitor10.LJI(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cache_render_start", String.valueOf(jCurrentTimeMillis))));
                        }
                        C0E05 c0e055 = orderListRequestViewModel.i;
                        if (c0e055 != null && (orderCommonFirstScreenMonitor9 = c0e055.LIZ) != null) {
                            if (orderListRequestViewModel.g != null && BusinessSample.LJIILL()) {
                                obj = "YES";
                            } else {
                                obj = "NO";
                            }
                            orderCommonFirstScreenMonitor9.LJI(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cache_switch", obj)));
                        }
                        OrderCommonLog.LIZJ("OrderListRequestViewModel", AFLambdaS303S0000000_7.get$arr$(560));
                        OrderCommonLog.LIZJ("OrderListRequestViewModel", new ALambdaS838S0100000_7(orderListRequestViewModel, 861));
                        OrderCacheManager orderCacheManager = orderListRequestViewModel.g;
                        SingleOrderListCache singleOrderListCacheLIZ = null;
                        Integer numValueOf = null;
                        if (orderCacheManager != null) {
                            boolValueOf = Boolean.valueOf(orderCacheManager.LJII.get());
                        } else {
                            boolValueOf = null;
                        }
                        if (C337620D5h.LJIIIIZZ(boolValueOf)) {
                            OrderCacheManager orderCacheManager2 = orderListRequestViewModel.g;
                            if (orderCacheManager2 != null) {
                                String currentUserId = ECUserService.INSTANCE.getCurrentUserId();
                                OrderListParams orderListParams = orderListRequestViewModel.j;
                                if (orderListParams == null || (bizIdentity = orderListParams.getBizIdentity()) == null) {
                                    bizIdentity = "";
                                }
                                OrderListParams orderListParams2 = orderListRequestViewModel.j;
                                if (orderListParams2 != null) {
                                    numValueOf = Integer.valueOf(orderListParams2.getTabId());
                                }
                                singleOrderListCacheLIZ = orderCacheManager2.LIZ(new OrderListCacheKey(currentUserId, bizIdentity, String.valueOf(numValueOf)));
                            }
                            OrderCommonLog.LIZJ("OrderListRequestViewModel", new ALambdaS838S0100000_7(singleOrderListCacheLIZ, 862));
                            if (singleOrderListCacheLIZ == null) {
                                C0E05 c0e056 = orderListRequestViewModel.i;
                                if (c0e056 != null && (orderCommonFirstScreenMonitor8 = c0e056.LIZ) != null) {
                                    orderCommonFirstScreenMonitor8.LJI(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cache_empty", "YES")));
                                    return;
                                }
                                return;
                            }
                            C0E05 c0e057 = orderListRequestViewModel.i;
                            if (c0e057 != null && (orderCommonFirstScreenMonitor7 = c0e057.LIZ) != null) {
                                orderCommonFirstScreenMonitor7.LJI(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cache_empty", "NO")));
                            }
                            OrderCommonLog.LIZJ("OrderListRequestViewModel", new ALambdaS838S0100000_7(singleOrderListCacheLIZ, 863));
                            if (!singleOrderListCacheLIZ.isValid()) {
                                C0E05 c0e058 = orderListRequestViewModel.i;
                                if (c0e058 == null || (orderCommonFirstScreenMonitor6 = c0e058.LIZ) == null) {
                                    return;
                                }
                                orderCommonFirstScreenMonitor6.LJI(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cache_invalid", "YES")));
                                return;
                            }
                            C0E05 c0e059 = orderListRequestViewModel.i;
                            if (c0e059 != null && (orderCommonFirstScreenMonitor5 = c0e059.LIZ) != null) {
                                orderCommonFirstScreenMonitor5.LJI(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cache_invalid", "NO")));
                            }
                            OrderCommonLog.LIZJ("OrderListRequestViewModel", new ALambdaS838S0100000_7(singleOrderListCacheLIZ, 864));
                            if (singleOrderListCacheLIZ.isExpired()) {
                                C0E05 c0e0510 = orderListRequestViewModel.i;
                                if (c0e0510 == null || (orderCommonFirstScreenMonitor4 = c0e0510.LIZ) == null) {
                                    return;
                                }
                                orderCommonFirstScreenMonitor4.LJI(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cache_out_of_date", "YES")));
                                return;
                            }
                            C0E05 c0e0511 = orderListRequestViewModel.i;
                            if (c0e0511 != null && (orderCommonFirstScreenMonitor3 = c0e0511.LIZ) != null) {
                                orderCommonFirstScreenMonitor3.LJI(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cache_out_of_date", "NO")));
                            }
                            Function1<? super SingleOrderListCache, Unit> function1 = orderListRequestViewModel.w;
                            if (function1 == null) {
                                return;
                            }
                            function1.invoke(singleOrderListCacheLIZ);
                        }
                    }
                }
            }, new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(253), 88));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C362400E2p.LIZ(disposableSubscribe, this);
        }
        this.f7206m = new ALambdaS944S0100000_7(this, 119);
        this.p = new ALambdaS891S0100000_7(this, 431);
        C0E09 c0e092 = this.k;
        if (c0e092 != null) {
            LIZLLL(c0e092, config);
        }
        if (this.o.LIZ.size() > 0) {
            C0E08<C0E09> c0e08 = this.o;
            while (c0e08.LIZ.size() > 0) {
                c0e08.LIZIZ.invoke(c0e08.LIZ.removeFirst());
            }
        }
        C359760Dwp c359760Dwp = this.n;
        if (c359760Dwp != null) {
            onChunkEvent(c359760Dwp);
        }
    }
}
