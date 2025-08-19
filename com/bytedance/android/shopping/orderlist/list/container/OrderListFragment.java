package com.bytedance.android.shopping.orderlist.list.container;

import X.C0DV5;
import X.C0E05;
import X.C0E07;
import X.C0E0F;
import X.C0E0I;
import X.C0E0O;
import X.C0E1A;
import X.C0E1R;
import X.C0E1W;
import X.C0E1Y;
import X.C0E26;
import X.C337620D5h;
import X.C358600Dux;
import X.C359490DwO;
import X.C359730Dwm;
import X.C359760Dwp;
import X.C361670Dzu;
import X.C361790E0g;
import X.C361850E0m;
import X.C362310E2g;
import X.C363040E5b;
import X.InterfaceC362060E1h;
import X.InterfaceC362410E2q;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.jedi.ReflectViewModelFactory;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ec.yata.view.render.delegate.YataSliceRenderInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.orderlist.common.controller.OrderBottomBarHandler;
import com.bytedance.android.shopping.orderlist.common.controller.OrderCommonPageConfig;
import com.bytedance.android.shopping.orderlist.common.controller.OrderCommonTemplateManager;
import com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.FirstScreenPoint;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitorKt;
import com.bytedance.android.shopping.orderlist.common.monitor.fps.OrderCommonDropFrameMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.fps.OrderCommonFpsMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.skeleton.OrderCommonSkeletonMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.skeleton.OrderSkeletonStatus;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.list.cache.SingleOrderListCache;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.network.OrderListRequestViewModel;
import com.bytedance.android.shopping.orderlist.list.starter.OrderListParams;
import com.bytedance.android.shopping.orderlist.list.starter.OrderListStarter;
import com.bytedance.android.shopping.orderlist.list.tracker.OrderListTracker;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import com.bytedance.android.shopping.orderlist.list.widget.linkedlist.OrderListLinkedScrollView;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS121S0110000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS14S0120000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS75S0210000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class OrderListFragment extends Fragment implements JediView, ViewModelFactoryOwner<ReflectViewModelFactory>, InterfaceC362060E1h, C0E1A, InterfaceC362410E2q, SceneInterface {
    public static final /* synthetic */ int M = 0;
    public final Lazy A;
    public final Lazy B;
    public C0E1R C;
    public OrderListStickyController D;
    public final Lazy E;
    public final Lazy F;
    public OrderListRefreshHelper G;
    public boolean H;
    public C0E05 I;

    /* renamed from: J, reason: collision with root package name */
    public OrderCommonDropFrameMonitor f7203J;
    public OrderCommonDropFrameMonitor K;
    public final C0E0I L;
    public final /* synthetic */ C0DV5 c = new C0DV5();
    public Map<Integer, View> d = new LinkedHashMap();
    public final ReflectViewModelFactory e = new ReflectViewModelFactory();
    public final lifecycleAwareLazy f;
    public OrderListRequestViewModel g;
    public C0E07 h;
    public OrderListStarter j;
    public YataSliceRenderInfo k;
    public YaTaInstance l;

    /* renamed from: m, reason: collision with root package name */
    public SlcRenderContext f7204m;
    public C361790E0g n;
    public final Lazy o;
    public boolean p;
    public OrderListRequestType q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7205t;
    public long u;
    public OrderListLinkedScrollView v;
    public View w;
    public boolean x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.InterfaceC362410E2q
    public final void LJLLILLLL() {
        this.c.LJLLILLLL();
    }

    @Override // X.InterfaceC362410E2q
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.c.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/orderlist/list/container/OrderListFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "OrderListFragment";
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public final ViewModelProvider.Factory getViewModelFactory() {
        return this.e;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // X.C0E1A
    public final OrderBottomBarHandler Bw() {
        return (OrderBottomBarHandler) this.A.getValue();
    }

    @Override // X.C0E1A
    public final OrderCommonBusinessMonitor Rt() {
        C0E05 c0e05 = this.I;
        if (c0e05 != null) {
            return c0e05.LIZJ;
        }
        return null;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final C361850E0m xV() {
        return (C361850E0m) this.y.getValue();
    }

    public final OrderListViewModel zV() {
        return (OrderListViewModel) this.f.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        OrderCommonErrorMonitorKt.LIZJ(zV().c, "onDestroyView", new ALambdaS838S0100000_7(this, 833));
        ((LinkedHashMap) this.d).clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        OrderCommonErrorMonitorKt.LIZJ(zV().c, "OrderListFragment-onStop", new ALambdaS838S0100000_7(this, 836));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListFragment", AFLambdaS303S0000000_7.get$arr$(530));
        super.onPause();
        OrderCommonErrorMonitorKt.LIZJ(zV().c, "OrderListFragment-onPause", new ALambdaS838S0100000_7(this, 834));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListFragment", AFLambdaS303S0000000_7.get$arr$(531));
        super.onResume();
        OrderCommonErrorMonitorKt.LIZJ(zV().c, "OrderListFragment-onResume", new ALambdaS838S0100000_7(this, 835));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListFragment", AFLambdaS303S0000000_7.get$arr$(533));
        super.onStart();
        OrderListRefreshHelper orderListRefreshHelper = this.G;
        if (orderListRefreshHelper != null) {
            OrderCommonErrorMonitorKt.LIZJ(orderListRefreshHelper.LIZIZ.c, "OrderListRefreshHelper-checkQueryWhenAppear", new ALambdaS838S0100000_7(orderListRefreshHelper, 844));
        }
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.0E0I] */
    public OrderListFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(OrderListViewModel.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(orCreateKotlinClass, 840);
        this.f = new lifecycleAwareLazy(this, aLambdaS838S0100000_7, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_7, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(25), 25));
        OrderListRequestType orderListRequestType = OrderListRequestType.FIRST_REQUEST;
        this.h = new C0E07(orderListRequestType, 0, false, false, false, null, 254);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 843));
        this.p = true;
        this.q = orderListRequestType;
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 841));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 824));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 822));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 823));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 839));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 842));
        this.L = new ByteXGenericLifecycleObserver() { // from class: X.0E0I
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_STOP) {
                    onAppBackground();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onAppBackground() {
                OrderListRequestViewModel orderListRequestViewModel;
                OrderCommonSkeletonMonitor orderCommonSkeletonMonitor;
                C0E05 c0e05 = this.a.I;
                if (c0e05 != null && (orderCommonSkeletonMonitor = c0e05.LJ) != null) {
                    orderCommonSkeletonMonitor.LIZIZ();
                }
                OrderListFragment orderListFragment = this.a;
                if (orderListFragment.s && (orderListRequestViewModel = orderListFragment.g) != null) {
                    orderListRequestViewModel.LJ();
                }
            }
        };
    }

    @Override // X.InterfaceC362060E1h
    public final void Kg(boolean z) {
        OrderCommonErrorMonitorKt.LIZJ(zV().c, "OrderListFragment-onUpScreenFinish", new ALambdaS121S0110000_7(z, this, 5));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        OrderCommonErrorMonitorKt.LIZJ(zV().c, "OrderListFragment-onSaveInstanceState1", new ALambdaS532S0200000_7(this, outState, 161));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.d).get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void AV(SlcRenderContext slcRenderContext) {
        if (slcRenderContext != null) {
            slcRenderContext.setDisplayMetrics(OrderCommonPageConfig.LIZ());
            slcRenderContext.setClickDebounceDefaultValue(ECSettingKeys.getEC_ORDER_CONFIG().getClickDebounceSwitch());
            slcRenderContext.setClickInterval(ECSettingKeys.getEC_ORDER_CONFIG().getClickDebounceDuration());
            if (slcRenderContext != null) {
                slcRenderContext.setEnableLynxTypeface(true);
                slcRenderContext.setEnableHitSlop(true);
                slcRenderContext.setCustomGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("system_font_scale", Float.valueOf(C337620D5h.LIZLLL(1.0f, ECAppInfoService.INSTANCE.getCurrentFontScale())))));
                slcRenderContext.setDrawableResetPreFetch(ECSettingKeys.getEC_ORDER_CONFIG().getDrawableResetPreFetch());
            }
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onChunkEvent(C359760Dwp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        OrderListLinkedScrollView orderListLinkedScrollView = null;
        if (event.LIZ) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ("OrderListFragment", AFLambdaS303S0000000_7.get$arr$(528));
            DownLinkDataResponse downLinkDataResponse = event.LIZJ;
            if (downLinkDataResponse != null) {
                OrderListLinkedScrollView orderListLinkedScrollView2 = this.v;
                if (orderListLinkedScrollView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linkedScrollView");
                } else {
                    orderListLinkedScrollView = orderListLinkedScrollView2;
                }
                orderListLinkedScrollView.getFootRefreshHelper().LIZIZ(downLinkDataResponse);
                return;
            }
            return;
        }
        if (!event.LIZIZ) {
            return;
        }
        Lazy lazy2 = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("OrderListFragment", AFLambdaS303S0000000_7.get$arr$(529));
        OrderListLinkedScrollView orderListLinkedScrollView3 = this.v;
        if (orderListLinkedScrollView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkedScrollView");
        } else {
            orderListLinkedScrollView = orderListLinkedScrollView3;
        }
        orderListLinkedScrollView.getFootRefreshHelper().LJFF();
    }

    public final void BV(SingleOrderListCache cache) {
        YataProtocol yataProtocolLIZIZ;
        DownLinkDataResponse downLinkDataResponseLIZLLL;
        DownLinkData yataData;
        Intrinsics.checkNotNullParameter(cache, "cache");
        boolean z = true;
        this.f7205t = true;
        this.u = System.currentTimeMillis();
        C0E0O response = cache.getResponse();
        Boolean boolValueOf = null;
        if (response != null && (downLinkDataResponseLIZLLL = response.LIZLLL()) != null && (yataData = downLinkDataResponseLIZLLL.getYataData()) != null) {
            yataProtocolLIZIZ = C363040E5b.LIZIZ(yataData);
        } else {
            yataProtocolLIZIZ = null;
        }
        Intrinsics.checkNotNull(yataProtocolLIZIZ);
        new C362310E2g(yataProtocolLIZIZ).LIZ.LJIL((Map) AFLambdaS356S0000000_4.get$arr$(119).invoke(yataProtocolLIZIZ.getGlobal()));
        OrderListRequestViewModel orderListRequestViewModel = this.g;
        if (orderListRequestViewModel != null) {
            if (orderListRequestViewModel.k == null && orderListRequestViewModel.o.LIZ.size() <= 0) {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        if (C337620D5h.LJIIIIZZ(boolValueOf)) {
            return;
        }
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListRequestViewModel", AFLambdaS303S0000000_7.get$arr$(537));
        YaTaInstance yaTaInstance = this.l;
        if (yaTaInstance != null) {
            yaTaInstance.LJIL(cache.getResponse().LIZLLL().getYataData(), Strategy.Adjust.INSTANCE, new YataRefreshPerfMonitor(System.currentTimeMillis(), "biz_order_list_cache"), cache.getResponse().getLogId(), new ALambdaS838S0100000_7(this, 838));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws JSONException {
        Long lValueOf;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor;
        boolean zIfMustReport;
        OrderCommonFpsMonitor orderCommonFpsMonitor;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor2;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor3;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor4;
        OrderCommonFirstScreenMonitorKt.LIZ("initData", new ALambdaS532S0200000_7(this, bundle, BalanceExecutionNormalLow.ID));
        Bundle arguments = getArguments();
        if (arguments != null) {
            lValueOf = Long.valueOf(arguments.getLong("container_init_start"));
        } else {
            lValueOf = null;
        }
        C337620D5h.LJII(lValueOf);
        C0E05 c0e05 = this.I;
        if (c0e05 != null && (orderCommonFirstScreenMonitor4 = c0e05.LIZ) != null) {
            orderCommonFirstScreenMonitor4.LIZ(FirstScreenPoint.CONTAINER_INIT_END);
        }
        C0E05 c0e052 = this.I;
        if (c0e052 != null && (orderCommonFirstScreenMonitor3 = c0e052.LIZ) != null) {
            orderCommonFirstScreenMonitor3.LIZ(FirstScreenPoint.PAGE_INIT_START);
        }
        C0E05 c0e053 = this.I;
        if (c0e053 != null && (orderCommonFirstScreenMonitor2 = c0e053.LIZ) != null) {
            orderCommonFirstScreenMonitor2.LJFF(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm", C337620D5h.LJIIIZ(zV().b.LJII))), this);
        }
        C0E05 c0e054 = this.I;
        if (c0e054 != null && (orderCommonFpsMonitor = c0e054.LIZIZ) != null) {
            Map params = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm", C337620D5h.LJIIIZ(zV().b.LJII)));
            Intrinsics.checkNotNullParameter(params, "params");
            for (Map.Entry entry : params.entrySet()) {
                ((JSONObject) orderCommonFpsMonitor.LIZLLL.getValue()).put((String) entry.getKey(), entry.getValue());
            }
        }
        C0E05 c0e055 = this.I;
        if (c0e055 != null && (orderCommonFirstScreenMonitor = c0e055.LIZ) != null) {
            OrderListParams orderListParams = zV().b.LJ;
            if (orderListParams != null) {
                zIfMustReport = orderListParams.ifMustReport();
            } else {
                zIfMustReport = false;
            }
            orderCommonFirstScreenMonitor.LIZIZ(zIfMustReport);
        }
        super.onCreate(bundle);
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(this.L);
        AtomicBoolean atomicBoolean = OrderCommonTemplateManager.LIZ;
        OrderCommonTemplateManager.LIZIZ = new WeakReference<>(this);
    }

    @Override // X.InterfaceC362060E1h
    public final void lo(boolean z, C358600Dux c358600Dux) {
        OrderCommonErrorMonitorKt.LIZJ(zV().c, "OrderListFragment-onRequestStart", new ALambdaS75S0210000_7(z, this, c358600Dux, 4));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        OrderCommonErrorMonitorKt.LIZJ(zV().c, "OrderListFragment-onViewCreated", new ALambdaS838S0100000_7(this, 837));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withState(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, function2);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d275b, viewGroup, false);
    }

    public static final class Companion {
        public static OrderListFragment LIZ(OrderListParams orderListParams, String str, Uri uri) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderListFragment", AFLambdaS303S0000000_7.get$arr$(518));
            OrderListFragment orderListFragment = new OrderListFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("ORDER_LIST_PARAM", orderListParams);
            bundle.putParcelable("ORDER_LIST_URI", uri);
            bundle.putSerializable("PrefetchSessionId", str);
            bundle.putSerializable("container_init_start", Long.valueOf(jCurrentTimeMillis));
            orderListFragment.setArguments(bundle);
            return orderListFragment;
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, function3);
    }

    @Override // X.InterfaceC362060E1h
    public final void Zm(final boolean z, final boolean z2, final C0E0O response, C358600Dux c358600Dux) {
        Intrinsics.checkNotNullParameter(response, "response");
        OrderCommonErrorMonitorKt.LIZJ(zV().c, "OrderListFragment-onRequestEnd", new Function0<Unit>() { // from class: com.bytedance.android.shopping.orderlist.list.container.OrderListFragment$onRequestEnd$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                Object obj;
                int i;
                DownLinkData yataData;
                Map<String, Object> global;
                C0E05 c0e05;
                OrderCommonSkeletonMonitor orderCommonSkeletonMonitor;
                Integer numValueOf;
                Integer numValueOf2;
                OrderCommonSkeletonMonitor orderCommonSkeletonMonitor2;
                String logId;
                int iIntValue;
                String statusMsg;
                Integer statusCode;
                OrderCommonSkeletonMonitor orderCommonSkeletonMonitor3;
                OrderCommonBusinessMonitor orderCommonBusinessMonitor;
                DownLinkData yataData2;
                Map<String, Object> global2;
                DownLinkData yataData3;
                Object obj2;
                Map<String, ? extends Object> linkedHashMap;
                Map<String, Object> global3;
                DownLinkDataResponse downLinkDataResponseLIZLLL;
                OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor;
                Object obj3;
                DownLinkData yataData4;
                Map<String, Object> global4;
                OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor2;
                Object obj4;
                boolean zBooleanValue;
                Boolean bool;
                DownLinkData yataData5;
                Map<String, Object> global5;
                DownLinkData yataData6;
                Long lLIZ;
                String logId2;
                String logId3;
                Lazy lazy = OrderCommonLog.LIZ;
                OrderCommonLog.LIZJ("OrderListFragment", new ALambdaS14S0120000_7(z, z2, response, 0));
                Object obj5 = null;
                if (z2) {
                    DownLinkDataResponse downLinkDataResponseLIZLLL2 = response.LIZLLL();
                    if (downLinkDataResponseLIZLLL2 != null && (logId2 = downLinkDataResponseLIZLLL2.getLogId()) != null && !StringsKt__StringsKt.isBlank(logId2)) {
                        C361670Dzu c361670Dzu = this.zV().b;
                        DownLinkDataResponse downLinkDataResponseLIZLLL3 = response.LIZLLL();
                        if (downLinkDataResponseLIZLLL3 != null) {
                            logId3 = downLinkDataResponseLIZLLL3.getLogId();
                        } else {
                            logId3 = null;
                        }
                        c361670Dzu.LIZJ = logId3;
                    }
                    DownLinkDataResponse downLinkDataResponseLIZLLL4 = response.LIZLLL();
                    if (downLinkDataResponseLIZLLL4 != null && (yataData6 = downLinkDataResponseLIZLLL4.getYataData()) != null && (lLIZ = C0E0F.LIZ(yataData6)) != null) {
                        OrderListFragment orderListFragment = this;
                        long jLongValue = lLIZ.longValue();
                        SlcRenderContext slcRenderContext = orderListFragment.f7204m;
                        if (slcRenderContext != null) {
                            slcRenderContext.setServerTime(jLongValue);
                        }
                        lLIZ.longValue();
                    } else {
                        OrderCommonErrorMonitorKt.LIZ(this.zV().c, "GLOBAL_DATA_ERROR", "OrderListFragment-onRequestEnd: server time is null", MapsKt__MapsKt.emptyMap());
                    }
                    C0E05 c0e052 = this.I;
                    if (c0e052 != null && (orderCommonFirstScreenMonitor2 = c0e052.LIZ) != null) {
                        Pair[] pairArr = new Pair[2];
                        String str = C359490DwO.LIZIZ;
                        DownLinkDataResponse downLinkDataResponseLIZLLL5 = response.LIZLLL();
                        if (downLinkDataResponseLIZLLL5 != null && (yataData5 = downLinkDataResponseLIZLLL5.getYataData()) != null && (global5 = yataData5.getGlobal()) != null) {
                            obj4 = global5.get(str);
                        } else {
                            obj4 = null;
                        }
                        if ((obj4 instanceof Boolean) && (bool = (Boolean) obj4) != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        pairArr[0] = TuplesKt.to(str, String.valueOf(zBooleanValue));
                        pairArr[1] = TuplesKt.to("log_id", this.zV().b.LIZJ);
                        orderCommonFirstScreenMonitor2.LJI(MapsKt__MapsKt.mapOf(pairArr));
                    }
                    C0E05 c0e053 = this.I;
                    if (c0e053 != null && (orderCommonFirstScreenMonitor = c0e053.LIZ) != null) {
                        DownLinkDataResponse downLinkDataResponseLIZLLL6 = response.LIZLLL();
                        if (downLinkDataResponseLIZLLL6 != null && (yataData4 = downLinkDataResponseLIZLLL6.getYataData()) != null && (global4 = yataData4.getGlobal()) != null) {
                            obj3 = global4.get("server_rt");
                        } else {
                            obj3 = null;
                        }
                        orderCommonFirstScreenMonitor.LJI(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("server_rt", String.valueOf(obj3))));
                    }
                    OrderListViewModel orderListViewModelZV = this.zV();
                    C0E0O c0e0o = response;
                    if (c0e0o != null && (downLinkDataResponseLIZLLL = c0e0o.LIZLLL()) != null) {
                        yataData3 = downLinkDataResponseLIZLLL.getYataData();
                    } else {
                        yataData3 = null;
                    }
                    orderListViewModelZV.getClass();
                    if (yataData3 != null && (global3 = yataData3.getGlobal()) != null) {
                        obj2 = global3.get("tracker_common_params");
                    } else {
                        obj2 = null;
                    }
                    if (!TypeIntrinsics.isMutableMap(obj2) || (linkedHashMap = (Map) obj2) == null) {
                        linkedHashMap = new LinkedHashMap<>();
                    }
                    linkedHashMap.isEmpty();
                    OrderListTracker orderListTracker = orderListViewModelZV.c;
                    orderListTracker.getClass();
                    orderListTracker.LIZIZ.LIZ(linkedHashMap);
                    this.s = true;
                }
                boolean zLIZ = C359730Dwm.LIZ(response.LIZLLL());
                DownLinkDataResponse downLinkDataResponseLIZLLL7 = response.LIZLLL();
                if (downLinkDataResponseLIZLLL7 != null && (yataData2 = downLinkDataResponseLIZLLL7.getYataData()) != null && (global2 = yataData2.getGlobal()) != null) {
                    obj = global2.get("chunk_index");
                } else {
                    obj = null;
                }
                if (C337620D5h.LJIILJJIL(String.valueOf(obj), -1) >= 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                if (!z) {
                    OrderListFragment orderListFragment2 = this;
                    C0E05 c0e054 = orderListFragment2.I;
                    if (c0e054 != null && (orderCommonBusinessMonitor = c0e054.LIZJ) != null) {
                        orderCommonBusinessMonitor.LJIIIIZZ(orderListFragment2.q.name(), z2);
                    }
                    OrderListRefreshHelper orderListRefreshHelper = this.G;
                    if (orderListRefreshHelper != null) {
                        orderListRefreshHelper.LJ();
                    }
                    OrderListFragment orderListFragment3 = this;
                    OrderListRequestType orderListRequestType = orderListFragment3.q;
                    if ((orderListRequestType == OrderListRequestType.SIDE_SLIP_TAB_REQUEST || orderListRequestType == OrderListRequestType.CLICK_TAB_REQUEST) && (c0e05 = orderListFragment3.I) != null && (orderCommonSkeletonMonitor = c0e05.LJ) != null) {
                        orderCommonSkeletonMonitor.LIZLLL(orderListRequestType);
                    }
                    OrderListFragment orderListFragment4 = this;
                    C0E05 c0e055 = orderListFragment4.I;
                    if (c0e055 != null && (orderCommonSkeletonMonitor3 = c0e055.LJ) != null) {
                        orderCommonSkeletonMonitor3.LJII = OrderSkeletonStatus.Rendering;
                    }
                    if (!z2) {
                        OrderListTracker orderListTracker2 = orderListFragment4.zV().c;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("OrderListFragment-showError: ");
                        sb.append(this.q.name());
                        OrderCommonErrorMonitorKt.LIZ(orderListTracker2, "ERROR_VIEW_SHOW", StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
                        if (zLIZ || i == 0) {
                            C361850E0m c361850E0mXV = this.xV();
                            OrderListRequestType type = this.q;
                            c361850E0mXV.getClass();
                            Intrinsics.checkNotNullParameter(type, "type");
                            OrderCommonErrorMonitorKt.LIZJ(c361850E0mXV.LJII.zV().c, "OrderListStateController-showRequestError", new ALambdaS532S0200000_7(c361850E0mXV, type, 164));
                            OrderListFragment orderListFragment5 = this;
                            OrderListRefreshHelper orderListRefreshHelper2 = orderListFragment5.G;
                            if (orderListRefreshHelper2 != null) {
                                OrderListRequestType type2 = orderListFragment5.q;
                                Intrinsics.checkNotNullParameter(type2, "type");
                                OrderCommonErrorMonitorKt.LIZJ(orderListRefreshHelper2.LIZIZ.c, "OrderListRefreshHelper-showGULForErrorState", new ALambdaS532S0200000_7(orderListRefreshHelper2, type2, 163));
                            }
                        }
                    } else {
                        final OrderListFragment orderListFragment6 = this;
                        C0E1W.LIZ(new C0E1Y(2, new Runnable() { // from class: X.0E0J
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C361850E0m c361850E0mXV2 = orderListFragment6.xV();
                                OrderCommonErrorMonitorKt.LIZJ(c361850E0mXV2.LJII.zV().c, "OrderListStateController-showUpScreenSuccess", new ALambdaS838S0100000_7(c361850E0mXV2, 853));
                            }
                        }), new WeakReference(this));
                    }
                    C0E05 c0e056 = this.I;
                    if (c0e056 != null && (orderCommonSkeletonMonitor2 = c0e056.LJ) != null) {
                        Pair[] pairArr2 = new Pair[5];
                        DownLinkDataResponse downLinkDataResponseLIZLLL8 = response.LIZLLL();
                        if (downLinkDataResponseLIZLLL8 != null) {
                            logId = downLinkDataResponseLIZLLL8.getLogId();
                        } else {
                            logId = null;
                        }
                        String str2 = "";
                        if (logId == null) {
                            logId = "";
                        }
                        pairArr2[0] = TuplesKt.to("log_id", logId);
                        pairArr2[1] = TuplesKt.to("is_requesting", 0);
                        DownLinkDataResponse downLinkDataResponseLIZLLL9 = response.LIZLLL();
                        if (downLinkDataResponseLIZLLL9 != null && (statusCode = downLinkDataResponseLIZLLL9.getStatusCode()) != null) {
                            iIntValue = statusCode.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        pairArr2[2] = TuplesKt.to("status_code", Integer.valueOf(iIntValue));
                        pairArr2[3] = TuplesKt.to("request_type", Integer.valueOf(i));
                        DownLinkDataResponse downLinkDataResponseLIZLLL10 = response.LIZLLL();
                        if (downLinkDataResponseLIZLLL10 != null && (statusMsg = downLinkDataResponseLIZLLL10.getStatusMsg()) != null) {
                            str2 = statusMsg;
                        }
                        pairArr2[4] = TuplesKt.to("status_msg", str2);
                        orderCommonSkeletonMonitor2.LJFF(MapsKt__MapsKt.mutableMapOf(pairArr2));
                    }
                    OrderListFragment orderListFragment7 = this;
                    OrderListRequestType orderListRequestType2 = OrderListRequestType.NORMAL;
                    orderListFragment7.getClass();
                    Intrinsics.checkNotNullParameter(orderListRequestType2, "<set-?>");
                    orderListFragment7.q = orderListRequestType2;
                    OrderListFragment orderListFragment8 = this;
                    OrderCommonDropFrameMonitor orderCommonDropFrameMonitor = orderListFragment8.K;
                    if (orderCommonDropFrameMonitor != null) {
                        C0E26 c0e26 = orderListFragment8.zV().b.LJFF;
                        if (c0e26 != null) {
                            numValueOf2 = Integer.valueOf(c0e26.LIZLLL);
                        } else {
                            numValueOf2 = null;
                        }
                        orderCommonDropFrameMonitor.LIZ.put("tab_id", Integer.valueOf(C337620D5h.LJI(numValueOf2)));
                    }
                    OrderListFragment orderListFragment9 = this;
                    OrderCommonDropFrameMonitor orderCommonDropFrameMonitor2 = orderListFragment9.f7203J;
                    if (orderCommonDropFrameMonitor2 != null) {
                        C0E26 c0e262 = orderListFragment9.zV().b.LJFF;
                        if (c0e262 != null) {
                            numValueOf = Integer.valueOf(c0e262.LIZLLL);
                        } else {
                            numValueOf = null;
                        }
                        orderCommonDropFrameMonitor2.LIZ.put("tab_id", Integer.valueOf(C337620D5h.LJI(numValueOf)));
                    }
                }
                DownLinkDataResponse downLinkDataResponseLIZLLL11 = response.LIZLLL();
                if (downLinkDataResponseLIZLLL11 != null && (yataData = downLinkDataResponseLIZLLL11.getYataData()) != null && (global = yataData.getGlobal()) != null) {
                    obj5 = global.get("chunk_index");
                }
                if (C337620D5h.LJIILJJIL(String.valueOf(obj5), -1) > 0 && !z2 && this.zV().b.LJ != null) {
                    OrderListFragment orderListFragment10 = this;
                    OrderListRequestViewModel orderListRequestViewModel = orderListFragment10.g;
                    if (orderListRequestViewModel != null) {
                        orderListRequestViewModel.LIZ(orderListFragment10.h, false);
                    }
                    orderListFragment10.zV().c.LJFF(1, "is_failover");
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return JediView.DefaultImpls.asyncSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
