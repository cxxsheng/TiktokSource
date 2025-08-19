package com.bytedance.android.shopping.orderlist.search.container;

import X.C0DV5;
import X.C0E05;
import X.C0E0F;
import X.C0E0K;
import X.C0E0O;
import X.C0E0Q;
import X.C0E0U;
import X.C0E1A;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C337620D5h;
import X.C358600Dux;
import X.C361640Dzr;
import X.C361680Dzv;
import X.InterfaceC362060E1h;
import X.InterfaceC362410E2q;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.jedi.ReflectViewModelFactory;
import com.bytedance.android.ec.core.utils.ECScreenCaptureHelper;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ec.yata.view.render.delegate.YataSliceRenderInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.orderlist.common.controller.OrderBottomBarHandler;
import com.bytedance.android.shopping.orderlist.common.controller.OrderCommonPageConfig;
import com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.monitor.fps.OrderCommonDropFrameMonitor;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.search.viewmodel.OrderSearchResultViewModel;
import com.bytedance.android.shopping.orderlist.search.widget.linkedlist.OrderSearchResultLinkedScrollView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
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
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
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
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS121S0110000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS14S0120000_7;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS75S0210000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes53.dex */
public final class OrderSearchResultActivity extends AbsActivity implements JediView, ViewModelFactoryOwner<ReflectViewModelFactory>, InterfaceC362060E1h, C0E1A, InterfaceC362410E2q {
    public static final /* synthetic */ int v = 0;
    public final /* synthetic */ C0DV5 a = new C0DV5();
    public Map<Integer, View> b = new LinkedHashMap();
    public final ReflectViewModelFactory c = new ReflectViewModelFactory();
    public final lifecycleAwareLazy d;
    public YataSliceRenderInfo e;
    public YaTaInstance f;
    public SlcRenderContext g;
    public OrderSearchResultEventCenter h;
    public final Lazy i;
    public boolean j;
    public OrderSearchRequestType k;
    public ImmersionBar l;

    /* renamed from: m, reason: collision with root package name */
    public OrderSearchResultLinkedScrollView f7212m;
    public View n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public C0E05 s;

    /* renamed from: t, reason: collision with root package name */
    public OrderCommonDropFrameMonitor f7213t;
    public OrderCommonDropFrameMonitor u;

    @Override // X.C0E1A
    public final OrderBottomBarHandler Bw() {
        return null;
    }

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

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public final ViewModelProvider.Factory getViewModelFactory() {
        return this.c;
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

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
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
    public final OrderCommonBusinessMonitor Rt() {
        C0E05 c0e05 = this.s;
        if (c0e05 != null) {
            return c0e05.LIZJ;
        }
        return null;
    }

    public final C0E0K d4() {
        return (C0E0K) this.r.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final OrderSearchResultStateController h4() {
        return (OrderSearchResultStateController) this.p.getValue();
    }

    public final OrderSearchResultViewModel j4() {
        return (OrderSearchResultViewModel) this.d.getValue();
    }

    @Override // android.app.Activity
    public final void finish() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultActivity", AFLambdaS303S0000000_7.get$arr$(605));
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f01012b);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        OrderCommonErrorMonitorKt.LIZJ(j4().d, "OrderSearchResultActivity-onDestroy", new ALambdaS838S0100000_7(this, 896));
    }

    @Override // android.app.Activity
    public final void onRestart() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultActivity", AFLambdaS303S0000000_7.get$arr$(619));
        super.onRestart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        OrderCommonErrorMonitorKt.LIZJ(j4().d, "OrderSearchResultActivity-onStart", new ALambdaS838S0100000_7(this, 898));
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        OrderCommonErrorMonitorKt.LIZJ(j4().d, "OrderSearchResultActivity-setStatusBarColor", new ALambdaS838S0100000_7(this, 902));
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultActivity", AFLambdaS303S0000000_7.get$arr$(618));
        super.onPause();
        C0E0Q c0e0q = (C0E0Q) this.q.getValue();
        c0e0q.getClass();
        ECScreenCaptureHelper eCScreenCaptureHelper = ECScreenCaptureHelper.INSTANCE;
        ECScreenCaptureHelper.observers.remove(c0e0q.LIZIZ);
        eCScreenCaptureHelper.unRegisterScreenCaptureObserver(c0e0q.LIZIZ);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultActivity", AFLambdaS303S0000000_7.get$arr$(620));
        super.onResume();
        C0E0Q c0e0q = (C0E0Q) this.q.getValue();
        c0e0q.getClass();
        ECScreenCaptureHelper eCScreenCaptureHelper = ECScreenCaptureHelper.INSTANCE;
        ECScreenCaptureHelper.observers.put(c0e0q.LIZIZ, c0e0q.LIZJ);
        eCScreenCaptureHelper.registerScreenCaptureObserver(c0e0q.LIZIZ);
    }

    public OrderSearchResultActivity() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(OrderSearchResultViewModel.class);
        this.d = new lifecycleAwareLazy(this, new ALambdaS128S0400000_7(this, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(26), orCreateKotlinClass, 27));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 904));
        this.j = true;
        this.k = OrderSearchRequestType.FIRST_REQUEST;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 893));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 903));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 901));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 900));
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        OrderCommonErrorMonitorKt.LIZJ(j4().d, "OrderSearchResultActivity-onStop", new ALambdaS838S0100000_7(this, 899));
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ord1.sea.con.OrderSearchResultActivity", "com_bytedance_android_shopping_orderlist_search_container_OrderSearchResultActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.ord1.sea.con.OrderSearchResultActivity", "com_bytedance_android_shopping_orderlist_search_container_OrderSearchResultActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC362060E1h
    public final void Kg(boolean z) {
        OrderCommonErrorMonitorKt.LIZJ(j4().d, "OrderSearchResultActivity-onUpScreenFinish", new ALambdaS121S0110000_7(z, this, 8));
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onOrderSearchResultQuerySuccess(C361640Dzr event) {
        Intrinsics.checkNotNullParameter(event, "event");
        OrderCommonErrorMonitorKt.LIZJ(j4().d, "OrderSearchResultActivity-onOrderSearchResultQuerySuccess", new ALambdaS532S0200000_7(event, this, 176));
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        OrderCommonErrorMonitorKt.LIZJ(j4().d, "OrderSearchResultActivity-onSaveInstanceState1", new ALambdaS532S0200000_7(this, outState, 177));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewFindViewById = this.b.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.b.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void k4(SlcRenderContext slcRenderContext) {
        if (slcRenderContext != null) {
            slcRenderContext.setDisplayMetrics(OrderCommonPageConfig.LIZ());
            slcRenderContext.setClickDebounceDefaultValue(ECSettingKeys.getEC_ORDER_CONFIG().getClickDebounceSwitch());
            slcRenderContext.setClickInterval(ECSettingKeys.getEC_ORDER_CONFIG().getClickDebounceDuration());
            if (slcRenderContext != null) {
                slcRenderContext.setEnableLynxTypeface(true);
                slcRenderContext.setEnableHitSlop(true);
                slcRenderContext.setCustomGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("system_font_scale", Float.valueOf(C337620D5h.LIZLLL(1.0f, ECAppInfoService.INSTANCE.getCurrentFontScale())))));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x025d  */
    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 992
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultActivity.onCreate(android.os.Bundle):void");
    }

    @Override // X.InterfaceC362060E1h
    public final void lo(boolean z, C358600Dux c358600Dux) {
        OrderCommonErrorMonitorKt.LIZJ(j4().d, "OrderSearchResultActivity-onRequestStart", new ALambdaS75S0210000_7(z, this, c358600Dux, 5));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), OrderSearchResultActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        OrderCommonErrorMonitorKt.LIZJ(j4().d, "OrderSearchResultActivity-onSaveInstanceState2", new ALambdaS281S0300000_7(this, outState, outPersistentState, 61));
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
    public final void Zm(final boolean z, final boolean z2, final C0E0O response, final C358600Dux c358600Dux) {
        Intrinsics.checkNotNullParameter(response, "response");
        OrderCommonErrorMonitorKt.LIZJ(j4().d, "OrderSearchResultActivity-onRequestEnd", new Function0<Unit>() { // from class: com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultActivity$onRequestEnd$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Object objLJIIIIZZ;
                List listEmptyList;
                OrderCommonBusinessMonitor orderCommonBusinessMonitor;
                OrderCommonBusinessMonitor orderCommonBusinessMonitor2;
                DownLinkData yataData;
                Long lLIZ;
                String logId;
                String logId2;
                Lazy lazy = OrderCommonLog.LIZ;
                OrderCommonLog.LIZJ("OrderSearchResultActivity", new ALambdaS14S0120000_7(z, z2, response, 1));
                String str = null;
                if (z2) {
                    DownLinkDataResponse downLinkDataResponseLIZLLL = response.LIZLLL();
                    if (downLinkDataResponseLIZLLL != null && (logId = downLinkDataResponseLIZLLL.getLogId()) != null && !StringsKt__StringsKt.isBlank(logId)) {
                        C361680Dzv c361680Dzv = this.j4().b;
                        DownLinkDataResponse downLinkDataResponseLIZLLL2 = response.LIZLLL();
                        if (downLinkDataResponseLIZLLL2 != null) {
                            logId2 = downLinkDataResponseLIZLLL2.getLogId();
                        } else {
                            logId2 = null;
                        }
                        c361680Dzv.LIZLLL = logId2;
                    }
                    DownLinkDataResponse downLinkDataResponseLIZLLL3 = response.LIZLLL();
                    if (downLinkDataResponseLIZLLL3 != null && (yataData = downLinkDataResponseLIZLLL3.getYataData()) != null && (lLIZ = C0E0F.LIZ(yataData)) != null) {
                        OrderSearchResultActivity orderSearchResultActivity = this;
                        long jLongValue = lLIZ.longValue();
                        SlcRenderContext slcRenderContext = orderSearchResultActivity.g;
                        if (slcRenderContext != null) {
                            slcRenderContext.setServerTime(jLongValue);
                        }
                        lLIZ.longValue();
                    } else {
                        OrderCommonErrorMonitorKt.LIZ(this.j4().d, "GLOBAL_DATA_ERROR", "OrderSearchResultActivity-onRequestEnd: server time is null", MapsKt__MapsKt.emptyMap());
                    }
                }
                if (!z) {
                    OrderSearchResultActivity orderSearchResultActivity2 = this;
                    C0E05 c0e05 = orderSearchResultActivity2.s;
                    if (c0e05 != null && (orderCommonBusinessMonitor2 = c0e05.LIZJ) != null) {
                        orderCommonBusinessMonitor2.LJIIIIZZ(orderSearchResultActivity2.k.name(), z2);
                    }
                    YaTaInstance yaTaInstance = this.f;
                    if (yaTaInstance != null) {
                        objLJIIIIZZ = yaTaInstance.LJIIIIZZ("hide_loading_operate_type_list");
                    } else {
                        objLJIIIIZZ = null;
                    }
                    if (!(objLJIIIIZZ instanceof List) || (listEmptyList = (List) objLJIIIIZZ) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    C358600Dux c358600Dux2 = c358600Dux;
                    if (c358600Dux2 != null) {
                        str = c358600Dux2.LIZJ;
                    }
                    if (CollectionsKt___CollectionsKt.contains(listEmptyList, str)) {
                        C0E0U c0e0uZk1 = this.j4().Zk1();
                        c0e0uZk1.LIZ--;
                    }
                    if (this.j4().Zk1().LIZ <= 0) {
                        OrderSearchResultActivity orderSearchResultActivity3 = this;
                        C0E05 c0e052 = orderSearchResultActivity3.s;
                        if (c0e052 != null && (orderCommonBusinessMonitor = c0e052.LIZJ) != null) {
                            orderCommonBusinessMonitor.LJIIJ(orderSearchResultActivity3.j4().Zk1());
                        }
                        this.d4().LJ();
                        this.j4().Zk1().LIZIZ = 0;
                    }
                    if (!z2) {
                        OrderCommonErrorMonitorKt.LIZ(this.j4().d, "ERROR_VIEW_SHOW", "OrderSearchResultActivity-onRequestEnd: curRequestType.name", MapsKt__MapsKt.emptyMap());
                        OrderSearchResultStateController orderSearchResultStateControllerH4 = this.h4();
                        OrderSearchRequestType type = this.k;
                        orderSearchResultStateControllerH4.getClass();
                        Intrinsics.checkNotNullParameter(type, "type");
                        OrderCommonErrorMonitorKt.LIZJ(orderSearchResultStateControllerH4.LJII.j4().d, "OrderListStateController-showRequestError", new ALambdaS532S0200000_7(orderSearchResultStateControllerH4, type, 180));
                        this.d4().LIZLLL(this.k);
                    }
                    OrderSearchResultActivity orderSearchResultActivity4 = this;
                    OrderSearchRequestType orderSearchRequestType = OrderSearchRequestType.NORMAL;
                    orderSearchResultActivity4.getClass();
                    Intrinsics.checkNotNullParameter(orderSearchRequestType, "<set-?>");
                    orderSearchResultActivity4.k = orderSearchRequestType;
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
