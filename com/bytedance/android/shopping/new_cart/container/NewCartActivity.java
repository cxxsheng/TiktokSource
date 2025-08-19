package com.bytedance.android.shopping.new_cart.container;

import X.AbstractC360950Dyk;
import X.C0DU9;
import X.C0E6D;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1830000xc3;
import X.C358730DvA;
import X.C358740DvB;
import X.C359780Dwr;
import X.C359990DxC;
import X.C360110DxO;
import X.C360150DxS;
import X.C360220DxZ;
import X.C360270Dxe;
import X.C360400Dxr;
import X.C360670DyI;
import X.C360930Dyi;
import X.C360980Dyn;
import X.C361010Dyq;
import X.C361060Dyv;
import X.C363330E6e;
import X.InterfaceC361020Dyr;
import X.RunnableC358690Dv6;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.jedi.ReflectViewModelFactory;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.local.api.buynow.OpenDebugPanelSource;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor;
import com.bytedance.android.ec.yata.common.perf.YataPerfNode;
import com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.cart_common.PostFrameTask;
import com.bytedance.android.shopping.new_cart.components.CartBackToTopBtnManageComponent;
import com.bytedance.android.shopping.new_cart.components.CartBodyComponent;
import com.bytedance.android.shopping.new_cart.components.CartEventCenterComponent;
import com.bytedance.android.shopping.new_cart.components.CartLoadMoreComponent;
import com.bytedance.android.shopping.new_cart.components.CartLoadingComponent;
import com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent;
import com.bytedance.android.shopping.new_cart.container.NewCartActivity;
import com.bytedance.android.shopping.new_cart.params.CartParams;
import com.bytedance.android.shopping.new_cart.router.NewCartStarter;
import com.bytedance.android.shopping.new_cart.utils.CartCommonLog;
import com.bytedance.android.shopping.new_cart.utils.CartSettingUtils;
import com.bytedance.android.shopping.new_cart.viewmodel.CartState;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartLinkedScrollViewV2;
import com.bytedance.android.shopping.new_cart.yata.CartYataAbilityProvider;
import com.bytedance.android.shopping.new_cart.yata.interceptor.TriggerInterceptorImpl;
import com.bytedance.android.shopping.yata.init.YataBuilderManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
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
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.gyf.barlibrary.OSUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes53.dex */
public final class NewCartActivity extends AbsActivity implements JediView, ViewModelFactoryOwner<ReflectViewModelFactory> {
    public static final YataPerfNode x = new YataPerfNode("cart_open_schema_timing", "打开Schema");
    public static final YataPerfNode y = new YataPerfNode("cart_query_net_timing", "首屏网络请求");
    public static final YataPerfNode z = new YataPerfNode("cart_query_deserialize_timing", "Query序列化");
    public C360930Dyi a;
    public ImmersionBar h;
    public YaTaInstance j;
    public SlcRenderContext k;
    public final lifecycleAwareLazy o;
    public C360980Dyn p;
    public C360670DyI q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7197t;
    public final CreateSliceRenderInfo u;
    public final Lazy v;
    public int w;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 689));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 687));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 692));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 695));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 693));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 690));
    public final ReflectViewModelFactory i = new ReflectViewModelFactory();
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 697));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7196m = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 691));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 698));

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public final ViewModelProvider.Factory getViewModelFactory() {
        return this.i;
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

    public final CartPageCallBackComponent Y3() {
        return (CartPageCallBackComponent) this.g.getValue();
    }

    public final CartViewModel Z3() {
        return (CartViewModel) this.o.getValue();
    }

    public final String a4() {
        return (String) this.n.getValue();
    }

    public final YaTaInstance c4() {
        YaTaInstance yaTaInstance = this.j;
        if (yaTaInstance != null) {
            return yaTaInstance;
        }
        Intrinsics.throwUninitializedPropertyAccessException("yataInstance");
        return null;
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f01012b);
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        C360400Dxr.LIZJ(Z3(), "setStatusBarColor", new Runnable() { // from class: X.0Dut
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StatusBarUtils.setTransparentSystemUI(this.a);
                if (!OSUtils.isEMUI3_0() && !OSUtils.isEMUI3_1()) {
                    C346430DbK c346430DbK = C346430DbK.LIZ;
                    Window window = this.a.getWindow();
                    c346430DbK.getClass();
                    C346430DbK.LIZ(window);
                    NewCartActivity newCartActivity = this.a;
                    newCartActivity.h = ImmersionBar.with(newCartActivity);
                    ImmersionBar immersionBar = this.a.h;
                    if (immersionBar != null) {
                        immersionBar.statusBarDarkFont(true);
                        immersionBar.init();
                    }
                }
            }
        }, null);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        C360400Dxr.LIZJ(Z3(), "onResume", new Runnable() { // from class: X.0DyV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NewCartActivity newCartActivity = this.a;
                C360930Dyi c360930Dyi = null;
                if (newCartActivity.s) {
                    newCartActivity.Z3().bl1("page_back", null, false);
                }
                C360930Dyi c360930Dyi2 = this.a.a;
                if (c360930Dyi2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                } else {
                    c360930Dyi = c360930Dyi2;
                }
                Iterator<T> it = c360930Dyi.LIZIZ.LIZIZ.iterator();
                while (it.hasNext()) {
                    ((InterfaceC361020Dyr) it.next()).onResume();
                }
            }
        }, null);
        this.s = true;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.new7.con.NewCartActivity", "com_bytedance_android_shopping_new_cart_container_NewCartActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.new7.con.NewCartActivity", "com_bytedance_android_shopping_new_cart_container_NewCartActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public NewCartActivity() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(CartViewModel.class);
        this.o = new lifecycleAwareLazy(this, new ALambdaS128S0400000_7(this, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(24), orCreateKotlinClass, 23));
        this.f7197t = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 707));
        this.u = new CreateSliceRenderInfo();
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 694));
        BtmSDKWrapper.INSTANCE.registerPageClass(NewCartActivity.class, "a1.b4001", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c2  */
    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            r7 = this;
            super.onDestroy()
            java.lang.String r1 = r7.a4()
            java.lang.String r0 = "sessionId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Long>> r0 = X.C360220DxZ.LIZ
            r0.remove(r1)
            java.util.Map<java.lang.String, java.lang.Long> r0 = X.C360220DxZ.LIZJ
            r0.remove(r1)
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.String>> r0 = X.C360220DxZ.LIZIZ
            r0.remove(r1)
            com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent r0 = r7.Y3()
            if (r0 == 0) goto Lc2
            boolean r1 = r0.LJIIJJI
            r0 = 1
            if (r1 != r0) goto Lc2
        L26:
            r3 = 0
            if (r0 != 0) goto L9b
            X.0Dxr r0 = X.C360400Dxr.LIZ
            com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel r6 = r7.Z3()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "firstScreen: "
            r1.append(r0)
            com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent r0 = r7.Y3()
            if (r0 == 0) goto Lc0
            boolean r0 = r0.LJIIJ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L44:
            r1.append(r0)
            java.lang.String r0 = "; errorView: "
            r1.append(r0)
            kotlin.Lazy r0 = r7.d
            java.lang.Object r0 = r0.getValue()
            X.0Dxe r0 = (X.C360270Dxe) r0
            if (r0 == 0) goto Lbe
            boolean r0 = r0.LIZLLL
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L5c:
            r1.append(r0)
            java.lang.String r0 = " loading: "
            r1.append(r0)
            kotlin.Lazy r0 = r7.e
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.shopping.new_cart.components.CartLoadingComponent r0 = (com.bytedance.android.shopping.new_cart.components.CartLoadingComponent) r0
            if (r0 == 0) goto Lbc
            boolean r0 = r0.LJIIIZ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L74:
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            long r4 = java.lang.System.currentTimeMillis()
            com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent r0 = r7.Y3()
            if (r0 == 0) goto Lb9
            long r0 = r0.LJIILL
        L87:
            long r4 = r4 - r0
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            java.lang.String r0 = "page_time"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            java.lang.String r0 = "page_destroy"
            X.C360400Dxr.LJI(r6, r0, r2, r1)
        L9b:
            X.0Dyn r0 = r7.p
            if (r0 == 0) goto La8
            com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext r1 = r0.LIZIZ
            if (r1 == 0) goto La8
            X.0Dyo r0 = r0.LIZJ
            r1.removeActionListener(r0)
        La8:
            X.0Dxr r0 = X.C360400Dxr.LIZ
            com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel r2 = r7.Z3()
            X.0DyQ r1 = new X.0DyQ
            r1.<init>()
            java.lang.String r0 = "onDestroy"
            X.C360400Dxr.LIZJ(r2, r0, r1, r3)
            return
        Lb9:
            r0 = 0
            goto L87
        Lbc:
            r0 = r3
            goto L74
        Lbe:
            r0 = r3
            goto L5c
        Lc0:
            r0 = r3
            goto L44
        Lc2:
            r0 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.new_cart.container.NewCartActivity.onDestroy():void");
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("CART_LOAD_AGAIN", true);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return W3(motionEvent);
        }
        boolean zW3 = W3(motionEvent);
        OperateMonitor.LIZJ(motionEvent);
        return zW3;
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onCartQuerySuccess(final C361010Dyq cartPrefetchResponse) {
        Intrinsics.checkNotNullParameter(cartPrefetchResponse, "cartPrefetchResponse");
        C360930Dyi c360930Dyi = this.a;
        if (c360930Dyi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi = null;
        }
        if (c360930Dyi.LIZIZ.LJI.LIZ) {
            C360400Dxr c360400Dxr = C360400Dxr.LIZ;
            C360400Dxr.LJFF(new Runnable() { // from class: com.bytedance.android.shopping.new_cart.container.NewCartActivity.onCartQuerySuccess.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Choreographer.getInstance().postFrameCallback(new PostFrameTask(new ALambdaS532S0200000_7(NewCartActivity.this, cartPrefetchResponse, 133)));
                }
            });
        } else {
            X3(cartPrefetchResponse);
        }
        EventBusWrapper.removeSticky(cartPrefetchResponse.getClass());
    }

    public final boolean W3(MotionEvent motionEvent) {
        if (motionEvent != null && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            C360930Dyi c360930Dyi = this.a;
            if (c360930Dyi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                c360930Dyi = null;
            }
            List<InterfaceC361020Dyr> list = CollectionsKt___CollectionsKt.toList(c360930Dyi.LIZIZ.LIZIZ);
            if (true ^ list.isEmpty()) {
                for (InterfaceC361020Dyr interfaceC361020Dyr : list) {
                    if (interfaceC361020Dyr != null) {
                        interfaceC361020Dyr.onDispatchTouchEvent(motionEvent);
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void X3(C361010Dyq c361010Dyq) {
        CartPageCallBackComponent cartPageCallBackComponentY3;
        C360220DxZ.LIZ(a4(), "OnCartQuerySuccess");
        long j = 0;
        C360930Dyi c360930Dyi = null;
        if (!Intrinsics.areEqual(c361010Dyq.LIZ, a4())) {
            CartPageCallBackComponent cartPageCallBackComponentY32 = Y3();
            if (cartPageCallBackComponentY32 != null && cartPageCallBackComponentY32.LJIIJ) {
                C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCartQuerySuccess ");
                sb.append(c361010Dyq.LIZ);
                sb.append(" not match ");
                sb.append(a4());
                String strRelease = StringBuilderCache.release(sb);
                C360930Dyi c360930Dyi2 = this.a;
                if (c360930Dyi2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                } else {
                    c360930Dyi = c360930Dyi2;
                }
                C360400Dxr.LJIIIIZZ("cart-prefetch-mismatch", strRelease, c360930Dyi.LIZIZ.LJ, MapsKt__MapsKt.emptyMap());
                return;
            }
            return;
        }
        Lazy lazy = CartCommonLog.LIZ;
        CartCommonLog.LIZ("NewCartStarter", AFLambdaS303S0000000_7.get$arr$(431));
        final DownLinkDataResponse downLinkDataResponse = c361010Dyq.LIZIZ;
        C360930Dyi c360930Dyi3 = this.a;
        if (c360930Dyi3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi3 = null;
        }
        c360930Dyi3.LIZIZ.LJI.LIZ = false;
        C360930Dyi c360930Dyi4 = this.a;
        if (c360930Dyi4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
        } else {
            c360930Dyi = c360930Dyi4;
        }
        c360930Dyi.LIZIZ.LJI.LIZJ = true;
        C360400Dxr c360400Dxr2 = C360400Dxr.LIZ;
        C360400Dxr.LIZJ(Z3(), "onCartQuerySuccess", new Runnable() { // from class: com.bytedance.android.shopping.new_cart.container.NewCartActivity$queryFirstPaint$2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (downLinkDataResponse.isSuccess()) {
                    C360220DxZ.LIZ(this.a4(), "RefreshProtocolStart");
                    this.c4().LJIL(downLinkDataResponse.getYataData(), C0E6D.LIZIZ, (YataRefreshPerfMonitor) this.l.getValue(), downLinkDataResponse.getLogId(), new ALambdaS838S0100000_7(this, 699));
                    C360220DxZ.LIZ(this.a4(), "RefreshProtocolEnd");
                    return;
                }
                C360930Dyi c360930Dyi5 = this.a;
                if (c360930Dyi5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                    c360930Dyi5 = null;
                }
                c360930Dyi5.LIZIZ.LJI.LIZJ = false;
                CartPageCallBackComponent cartPageCallBackComponentY33 = this.Y3();
                if (cartPageCallBackComponentY33 == null) {
                    return;
                }
                cartPageCallBackComponentY33.LJIJI(false);
            }
        }, new Runnable() { // from class: X.0Dyb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C360930Dyi c360930Dyi5 = this.a.a;
                if (c360930Dyi5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                    c360930Dyi5 = null;
                }
                c360930Dyi5.LIZIZ.LJI.LIZJ = false;
                CartPageCallBackComponent cartPageCallBackComponentY33 = this.a.Y3();
                if (cartPageCallBackComponentY33 != null) {
                    cartPageCallBackComponentY33.LJIJI(false);
                }
            }
        });
        C359990DxC c359990DxCCl1 = Z3().cl1();
        if (c359990DxCCl1 != null) {
            c359990DxCCl1.LJIILLIIL(0L, downLinkDataResponse);
        }
        C360220DxZ.LIZ(a4(), "OnQueryEnd");
        DownLinkDataResponse downLinkDataResponse2 = c361010Dyq.LIZIZ;
        if (this.r && (cartPageCallBackComponentY3 = Y3()) != null && cartPageCallBackComponentY3.LJIIJ) {
            C360400Dxr c360400Dxr3 = C360400Dxr.LIZ;
            CartViewModel cartViewModelZ3 = Z3();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("success: ");
            sb2.append(downLinkDataResponse2.isSuccess());
            String strRelease2 = StringBuilderCache.release(sb2);
            long jCurrentTimeMillis = System.currentTimeMillis();
            CartPageCallBackComponent cartPageCallBackComponentY33 = Y3();
            if (cartPageCallBackComponentY33 != null) {
                j = cartPageCallBackComponentY33.LJIILL;
            }
            C360400Dxr.LJI(cartViewModelZ3, "long first query", strRelease2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page_time", Long.valueOf(jCurrentTimeMillis - j))));
        }
        CartPageCallBackComponent cartPageCallBackComponentY34 = Y3();
        if (cartPageCallBackComponentY34 != null) {
            cartPageCallBackComponentY34.LJIJ("first_enter", downLinkDataResponse2.isSuccess(), downLinkDataResponse2);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        LinearLayout linearLayout;
        RecyclerView recyclerViewLJIILL;
        RecyclerView recyclerViewLJIILL2;
        View viewFindViewById;
        CartLinkedScrollViewV2 cartLinkedScrollViewV2LJIILJJIL;
        HashMap<String, String> schemaParams;
        String name = NewCartActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        C360220DxZ.LIZ(a4(), "OnCreate");
        CartViewModel cartViewModelZ3 = Z3();
        C359780Dwr c359780Dwr = new C359780Dwr(new ALambdaS838S0100000_7(this, 700), a4(), false, 3966);
        c359780Dwr.LIZIZ((CartParams) this.f7196m.getValue());
        C360930Dyi c360930Dyi = new C360930Dyi(cartViewModelZ3, this, c359780Dwr, null);
        KClass<? extends AbstractC360950Dyk> orCreateKotlinClass = Reflection.getOrCreateKotlinClass(CartBodyComponent.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(c360930Dyi, 702);
        Boolean bool = Boolean.FALSE;
        c360930Dyi.LIZLLL(orCreateKotlinClass, bool, aLambdaS838S0100000_7);
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(CartLoadMoreComponent.class), bool, new ALambdaS838S0100000_7(c360930Dyi, 703));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(C360270Dxe.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 135));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(C360150DxS.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 136));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(C361060Dyv.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 137));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(CartLoadingComponent.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 138));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(C360110DxO.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 139));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(CartPageCallBackComponent.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 140));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(C359990DxC.class), bool, new ALambdaS838S0100000_7(c360930Dyi, 704));
        KClass<? extends AbstractC360950Dyk> orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(CartSliceCustomWidgetAdapterComponent.class);
        Boolean bool2 = Boolean.TRUE;
        c360930Dyi.LIZLLL(orCreateKotlinClass2, bool2, new ALambdaS838S0100000_7(c360930Dyi, 701));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(CartBackToTopBtnManageComponent.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 134));
        this.a = c360930Dyi;
        CartViewModel cartViewModelZ32 = Z3();
        C360930Dyi objectContainer = this.a;
        if (objectContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            objectContainer = null;
        }
        cartViewModelZ32.getClass();
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        cartViewModelZ32.g = objectContainer;
        CartTemplateMgr.preload(this);
        CartTemplateMgr.INSTANCE.injectCustomWidget();
        this.u.LIZ(this);
        C360220DxZ.LIZ(a4(), "SliceInitEnd");
        overridePendingTransition(R.anim.__res_0x7f01013d, R.anim.__res_0x7f010130);
        super.onCreate(bundle);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        CartParams cartParams = (CartParams) this.f7196m.getValue();
        if (cartParams != null && (schemaParams = cartParams.getSchemaParams()) != null) {
            str = schemaParams.get("source_btm_token");
        } else {
            str = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, "a1.b4001", str);
        BcmSDK.setPageParams(PageFinder.via(this), "page_show", new BcmParams());
        AbsPerfMonitor.recodeEnd$default((AbsPerfMonitor) this.l.getValue(), x, 0L, 2, null);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d26f8);
        C360220DxZ.LIZ(a4(), "OnQueryStart");
        CartPageCallBackComponent cartPageCallBackComponentY3 = Y3();
        if (cartPageCallBackComponentY3 != null) {
            C360400Dxr.LJFF(new RunnableC358690Dv6(cartPageCallBackComponentY3, "first_enter", true, null));
        }
        C360220DxZ.LIZ(a4(), "InitView");
        View viewFindViewById2 = findViewById(R.id.fp9);
        Intrinsics.checkNotNull(viewFindViewById2);
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        C0DU9.LJII(viewFindViewById2, eCAppInfoService.isDebugOrLocalTest());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new View.OnClickListener() { // from class: X.0D5U
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C0D5U.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C0D5U c0d5u, View view) {
                String simpleName;
                IDebugShoppingService iDebugShoppingServiceDebugShopping;
                c0d5u.getClass();
                IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
                if (eCLocalService != null && (iDebugShoppingServiceDebugShopping = eCLocalService.debugShopping()) != null) {
                    iDebugShoppingServiceDebugShopping.openDebugPanel(OpenDebugPanelSource.CART);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c0d5u.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.con.NewCartActivity$initView$1$1", "com_bytedance_android_shopping_new_cart_container_NewCartActivity$initView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (eCAppInfoService.isDebugOrLocalTest()) {
            ISubscriber.DefaultImpls.selectSubscribe$default(this, Z3(), new MutablePropertyReference1Impl() { // from class: com.bytedance.android.shopping.new_cart.container.NewCartActivity$initView$2
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Integer.valueOf(((CartState) obj).getFpsValue());
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((CartState) obj).setFpsValue(((Number) obj2).intValue());
                }
            }, null, new ALambdaS944S0100000_7(this, 113), 2, null);
        }
        C360930Dyi c360930Dyi2 = this.a;
        if (c360930Dyi2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi2 = null;
        }
        c360930Dyi2.LIZIZ.LJ = PageFinder.via(BtmSDK.INSTANCE.getPageId(PageFinder.via(this)));
        Z3().a = new C358740DvB(this);
        CartBodyComponent cartBodyComponent = (CartBodyComponent) this.c.getValue();
        if (cartBodyComponent != null && (recyclerViewLJIILL2 = cartBodyComponent.LJIILL()) != null) {
            C360930Dyi c360930Dyi3 = this.a;
            if (c360930Dyi3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                c360930Dyi3 = null;
            }
            C360110DxO c360110DxO = (C360110DxO) this.f.getValue();
            if (c360110DxO == null || (viewFindViewById = c360110DxO.LIZIZ) == null) {
                viewFindViewById = findViewById(R.id.c6r);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            }
            CartBodyComponent cartBodyComponent2 = (CartBodyComponent) this.c.getValue();
            if (cartBodyComponent2 != null) {
                cartLinkedScrollViewV2LJIILJJIL = cartBodyComponent2.LJIILJJIL();
            } else {
                cartLinkedScrollViewV2LJIILJJIL = null;
            }
            C360670DyI c360670DyI = new C360670DyI(c360930Dyi3, recyclerViewLJIILL2, viewFindViewById, cartLinkedScrollViewV2LJIILJJIL, 0, 48);
            View viewFindViewById3 = findViewById(R.id.c6x);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            c360670DyI.LIZ(viewFindViewById3);
            c360670DyI.LIZIZ();
            this.q = c360670DyI;
        }
        C360220DxZ.LIZ(a4(), "YataInit");
        ((YataRefreshPerfMonitor) this.l.getValue()).initSdkStart();
        C360930Dyi c360930Dyi4 = this.a;
        if (c360930Dyi4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi4 = null;
        }
        C363330E6e c363330E6eLIZ = YataBuilderManager.LIZ("yata_cart", new CartYataAbilityProvider(c360930Dyi4), this.u.LIZ, null, AFLambdaS359S0000000_7.get$arr$(241));
        View viewFindViewById4 = findViewById(R.id.c6u);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        C363330E6e.LIZLLL(c363330E6eLIZ, (LinearLayout) viewFindViewById4);
        CartBodyComponent cartBodyComponent3 = (CartBodyComponent) this.c.getValue();
        if (cartBodyComponent3 != null && (recyclerViewLJIILL = cartBodyComponent3.LJIILL()) != null) {
            C363330E6e.LIZIZ(c363330E6eLIZ, recyclerViewLJIILL);
        }
        C360110DxO c360110DxO2 = (C360110DxO) this.f.getValue();
        if (c360110DxO2 == null || (linearLayout = c360110DxO2.LIZIZ) == null) {
            View viewFindViewById5 = findViewById(R.id.c6r);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            linearLayout = (LinearLayout) viewFindViewById5;
        }
        C363330E6e.LIZJ(c363330E6eLIZ, linearLayout);
        View viewFindViewById6 = findViewById(R.id.izo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        c363330E6eLIZ.LJI((FrameLayout) viewFindViewById6);
        View viewFindViewById7 = findViewById(R.id.s91);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        c363330E6eLIZ.LJ("pendant_container", (LinearLayout) viewFindViewById7, null, new C1830000xc3(0));
        YaTaInstance yaTaInstanceLIZ = c363330E6eLIZ.LIZ();
        Intrinsics.checkNotNullParameter(yaTaInstanceLIZ, "<set-?>");
        this.j = yaTaInstanceLIZ;
        C360930Dyi c360930Dyi5 = this.a;
        if (c360930Dyi5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi5 = null;
        }
        c360930Dyi5.LIZLLL(Reflection.getOrCreateKotlinClass(CartEventCenterComponent.class), bool2, new ALambdaS838S0100000_7(c360930Dyi5, 705));
        C359990DxC c359990DxCCl1 = Z3().cl1();
        if (c359990DxCCl1 != null) {
            c4().LJJII(c359990DxCCl1);
        }
        c4().LJJIFFI((TriggerInterceptorImpl) this.f7197t.getValue());
        Lazy lazy = CartSettingUtils.LIZ;
        CartSettingUtils.LIZ(new ALambdaS838S0100000_7(this, 696));
        ((YataRefreshPerfMonitor) this.l.getValue()).initSdkEnd();
        YaTaInstance yaTaInstanceC4 = c4();
        CartViewModel cartViewModelZ33 = Z3();
        C360930Dyi c360930Dyi6 = this.a;
        if (c360930Dyi6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi6 = null;
        }
        yaTaInstanceC4.LIZIZ(new C358730DvA(c360930Dyi6, cartViewModelZ33));
        C360220DxZ.LIZ(a4(), "InitSlcRenderContext");
        this.k = (SlcRenderContext) c4().LJJIIZI(Reflection.getOrCreateKotlinClass(SlcRenderContext.class));
        C360980Dyn c360980Dyn = new C360980Dyn(Z3(), this.k);
        this.p = c360980Dyn;
        SlcRenderContext slcRenderContext = c360980Dyn.LIZIZ;
        if (slcRenderContext != null) {
            slcRenderContext.addActionListener(c360980Dyn.LIZJ);
        }
        if ((bundle == null || !bundle.getBoolean("CART_LOAD_AGAIN")) && ((Boolean) this.v.getValue()).booleanValue()) {
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: com.bytedance.android.shopping.new_cart.container.NewCartActivity$startCacheRender$1
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    NewCartActivity newCartActivity = this.a;
                    int i = newCartActivity.w;
                    if (i < 1) {
                        newCartActivity.w = i + 1;
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    Lazy lazy2 = CartCommonLog.LIZ;
                    CartCommonLog.LIZ("NewCartStarter", new ALambdaS838S0100000_7(newCartActivity, 706));
                    C360930Dyi c360930Dyi7 = this.a.a;
                    C360930Dyi c360930Dyi8 = null;
                    if (c360930Dyi7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                        c360930Dyi7 = null;
                    }
                    if (c360930Dyi7.LIZIZ.LJI.LIZJ) {
                        return;
                    }
                    final DownLinkDataResponse downLinkDataResponse = NewCartStarter.LJIJI;
                    CartCommonLog.LIZ("NewCartStarter", new ALambdaS532S0200000_7(downLinkDataResponse, this.a, 141));
                    if (downLinkDataResponse != null) {
                        final NewCartActivity newCartActivity2 = this.a;
                        C360930Dyi c360930Dyi9 = newCartActivity2.a;
                        if (c360930Dyi9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                        } else {
                            c360930Dyi8 = c360930Dyi9;
                        }
                        c360930Dyi8.LIZIZ.LJI.LIZ = true;
                        C360220DxZ.LIZ(newCartActivity2.a4(), "CacheStartRender");
                        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                        C360400Dxr.LIZJ(newCartActivity2.Z3(), "onCartCacheSuccess", new Runnable() { // from class: com.bytedance.android.shopping.new_cart.container.NewCartActivity$cacheFirstPaint$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C360220DxZ.LIZ(newCartActivity2.a4(), "CacheRefreshProtocolStart");
                                CartPageCallBackComponent cartPageCallBackComponentY32 = newCartActivity2.Y3();
                                if (cartPageCallBackComponentY32 != null) {
                                    cartPageCallBackComponentY32.LJIJJ("cache", null);
                                }
                                newCartActivity2.c4().LJIL(downLinkDataResponse.getYataData(), C0E6D.LIZIZ, (YataRefreshPerfMonitor) newCartActivity2.l.getValue(), downLinkDataResponse.getLogId(), new ALambdaS838S0100000_7(newCartActivity2, 688));
                                C360220DxZ.LIZ(newCartActivity2.a4(), "CacheRefreshProtocolEnd");
                            }
                        }, new Runnable() { // from class: X.0Dyh
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C360930Dyi c360930Dyi10 = newCartActivity2.a;
                                if (c360930Dyi10 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                                    c360930Dyi10 = null;
                                }
                                c360930Dyi10.LIZIZ.LJI.LIZIZ = false;
                            }
                        });
                        return;
                    }
                    Choreographer.getInstance().postFrameCallback(this);
                }
            });
        }
        C360220DxZ.LIZ(a4(), "ViewModelSubscribe");
        ISubscriber.DefaultImpls.selectSubscribe$default(this, Z3(), new MutablePropertyReference1Impl() { // from class: com.bytedance.android.shopping.new_cart.container.NewCartActivity.onCreate.5
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((CartState) obj).getHasMore());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((CartState) obj).setHasMore(((Boolean) obj2).booleanValue());
            }
        }, null, new ALambdaS944S0100000_7(this, 114), 2, null);
        C360220DxZ.LIZ(a4(), "EventBusRegister");
        EventBusWrapper.register(this);
        if (bundle != null && bundle.getBoolean("CART_LOAD_AGAIN")) {
            C360400Dxr c360400Dxr = C360400Dxr.LIZ;
            C360930Dyi c360930Dyi7 = this.a;
            if (c360930Dyi7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                c360930Dyi7 = null;
            }
            C360400Dxr.LJIIIIZZ("CART_LOAD_AGAIN", "CartActivity savedInstanceState LoadAgain", c360930Dyi7.LIZIZ.LJ, MapsKt__MapsKt.emptyMap());
            C360930Dyi c360930Dyi8 = this.a;
            if (c360930Dyi8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                c360930Dyi8 = null;
            }
            c360930Dyi8.LIZIZ.LJIIIIZZ = true;
            Z3().bl1("first_enter", null, true);
        }
        C360400Dxr c360400Dxr2 = C360400Dxr.LIZ;
        C360400Dxr.LJ(7000L, new Runnable() { // from class: X.0DyT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Boolean boolValueOf;
                CartPageCallBackComponent cartPageCallBackComponentY32 = this.a.Y3();
                C360930Dyi c360930Dyi9 = null;
                if (cartPageCallBackComponentY32 != null) {
                    boolValueOf = Boolean.valueOf(cartPageCallBackComponentY32.LJIIJ);
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    C360400Dxr c360400Dxr3 = C360400Dxr.LIZ;
                    C360930Dyi c360930Dyi10 = this.a.a;
                    if (c360930Dyi10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                    } else {
                        c360930Dyi9 = c360930Dyi10;
                    }
                    C360400Dxr.LJIIIIZZ("WHITE_SCREEN_7S", "CartActivity WHITE_SCREEN 7S", c360930Dyi9.LIZIZ.LJ, MapsKt__MapsKt.emptyMap());
                    this.a.r = true;
                }
            }
        });
        C360220DxZ.LIZ(a4(), "OnCreateEnd");
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        super.onSaveInstanceState(outState, outPersistentState);
        outState.putBoolean("CART_LOAD_AGAIN", true);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), NewCartActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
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
