package com.bytedance.android.shopping.new_cart.container;

import X.AbstractC334300Cwr;
import X.AbstractC360950Dyk;
import X.C0DU9;
import X.C0E6D;
import X.C1830000xc3;
import X.C337620D5h;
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
import X.InterfaceC337420D4n;
import X.InterfaceC361020Dyr;
import X.RunnableC358690Dv6;
import X.RunnableC360740DyP;
import android.content.Context;
import android.os.Bundle;
import android.view.Choreographer;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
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
import com.bytedance.android.shopping.api.cart.ICartFragment;
import com.bytedance.android.shopping.cart_common.PostFrameTask;
import com.bytedance.android.shopping.model.cart.CartEventReportInfo;
import com.bytedance.android.shopping.new_cart.components.CartBackToTopBtnManageComponent;
import com.bytedance.android.shopping.new_cart.components.CartBodyComponent;
import com.bytedance.android.shopping.new_cart.components.CartEventCenterComponent;
import com.bytedance.android.shopping.new_cart.components.CartLoadMoreComponent;
import com.bytedance.android.shopping.new_cart.components.CartLoadingComponent;
import com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent;
import com.bytedance.android.shopping.new_cart.params.CartParams;
import com.bytedance.android.shopping.new_cart.router.NewCartStarter;
import com.bytedance.android.shopping.new_cart.utils.CartCommonLog;
import com.bytedance.android.shopping.new_cart.utils.CartSettingUtils;
import com.bytedance.android.shopping.new_cart.viewmodel.CartState;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.shopping.new_cart.widgets.CartRootFrameLayoutContainer;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartLinkedScrollViewV2;
import com.bytedance.android.shopping.new_cart.yata.CartYataAbilityProvider;
import com.bytedance.android.shopping.new_cart.yata.interceptor.TriggerInterceptorImpl;
import com.bytedance.android.shopping.yata.init.YataBuilderManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS583S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes53.dex */
public final class CartFragment extends AbstractC334300Cwr implements InterfaceC337420D4n, ICartFragment {
    public static final YataPerfNode A = new YataPerfNode("cart_open_schema_timing", "打开Schema");
    public C360930Dyi f;
    public YaTaInstance n;
    public SlcRenderContext o;
    public final lifecycleAwareLazy r;
    public C360980Dyn s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7195t;
    public final AtomicBoolean u;
    public final CreateSliceRenderInfo v;
    public final Lazy w;
    public View x;
    public int y;
    public C360670DyI z;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 667));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 674));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 665));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 663));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 668));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 671));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 669));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7194m = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 666));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 673));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 684));

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/new_cart/container/CartFragment";
    }

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CartFragment";
    }

    public final CartPageCallBackComponent getCartPageCallBackComponent() {
        return (CartPageCallBackComponent) this.f7194m.getValue();
    }

    public final CartParams getCartParam() {
        return (CartParams) this.d.getValue();
    }

    public final CartViewModel getCartVM() {
        return (CartViewModel) this.r.getValue();
    }

    public final String getPrefetchSessionId() {
        return (String) this.e.getValue();
    }

    public final YaTaInstance getYataInstance() {
        YaTaInstance yaTaInstance = this.n;
        if (yaTaInstance != null) {
            return yaTaInstance;
        }
        Intrinsics.throwUninitializedPropertyAccessException("yataInstance");
        return null;
    }

    @Override // com.bytedance.android.shopping.api.cart.ICartFragment
    public final void homePageFragmentResume() {
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        C360400Dxr.LIZJ(getCartVM(), "onResume", new RunnableC360740DyP(this), null);
        this.u.compareAndSet(false, true);
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        C360400Dxr.LIZJ(getCartVM(), "onResume", new RunnableC360740DyP(this), null);
        this.u.compareAndSet(false, true);
    }

    public CartFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(CartViewModel.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(orCreateKotlinClass, 682);
        this.r = new lifecycleAwareLazy(this, aLambdaS838S0100000_7, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_7, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(23), 22));
        this.u = new AtomicBoolean(false);
        this.v = new CreateSliceRenderInfo();
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 670));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c2  */
    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            r7 = this;
            super.onDestroy()
            java.lang.String r1 = r7.getPrefetchSessionId()
            java.lang.String r0 = "sessionId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Long>> r0 = X.C360220DxZ.LIZ
            r0.remove(r1)
            java.util.Map<java.lang.String, java.lang.Long> r0 = X.C360220DxZ.LIZJ
            r0.remove(r1)
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.String>> r0 = X.C360220DxZ.LIZIZ
            r0.remove(r1)
            com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent r0 = r7.getCartPageCallBackComponent()
            if (r0 == 0) goto Lc2
            boolean r1 = r0.LJIIJJI
            r0 = 1
            if (r1 != r0) goto Lc2
        L26:
            r3 = 0
            if (r0 != 0) goto L9b
            X.0Dxr r0 = X.C360400Dxr.LIZ
            com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel r6 = r7.getCartVM()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "firstScreen: "
            r1.append(r0)
            com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent r0 = r7.getCartPageCallBackComponent()
            if (r0 == 0) goto Lc0
            boolean r0 = r0.LJIIJ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L44:
            r1.append(r0)
            java.lang.String r0 = "; errorView: "
            r1.append(r0)
            kotlin.Lazy r0 = r7.j
            java.lang.Object r0 = r0.getValue()
            X.0Dxe r0 = (X.C360270Dxe) r0
            if (r0 == 0) goto Lbe
            boolean r0 = r0.LIZLLL
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L5c:
            r1.append(r0)
            java.lang.String r0 = " loading: "
            r1.append(r0)
            kotlin.Lazy r0 = r7.k
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.shopping.new_cart.components.CartLoadingComponent r0 = (com.bytedance.android.shopping.new_cart.components.CartLoadingComponent) r0
            if (r0 == 0) goto Lbc
            boolean r0 = r0.LJIIIZ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L74:
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            long r4 = java.lang.System.currentTimeMillis()
            com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent r0 = r7.getCartPageCallBackComponent()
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
            X.0Dyn r0 = r7.s
            if (r0 == 0) goto La8
            com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext r1 = r0.LIZIZ
            if (r1 == 0) goto La8
            X.0Dyo r0 = r0.LIZJ
            r1.removeActionListener(r0)
        La8:
            X.0Dxr r0 = X.C360400Dxr.LIZ
            com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel r2 = r7.getCartVM()
            X.0DyW r1 = new X.0DyW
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.new_cart.container.CartFragment.onDestroy():void");
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("CART_LOAD_AGAIN", true);
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        CartTemplateMgr.preload(contextRequireContext);
        CartTemplateMgr.INSTANCE.injectCustomWidget();
        super.onCreate(bundle);
    }

    @Override // com.bytedance.android.shopping.api.cart.ICartFragment
    public final void reportEventAsCart(CartEventReportInfo o) {
        Intrinsics.checkNotNullParameter(o, "o");
        getCartVM().Zk1(o.getEventName(), null, o.getEventParam());
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onCartQuerySuccess(final C361010Dyq cartPrefetchResponse) {
        Intrinsics.checkNotNullParameter(cartPrefetchResponse, "cartPrefetchResponse");
        C360930Dyi c360930Dyi = this.f;
        if (c360930Dyi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi = null;
        }
        if (c360930Dyi.LIZIZ.LJI.LIZ) {
            C360400Dxr c360400Dxr = C360400Dxr.LIZ;
            C360400Dxr.LJFF(new Runnable() { // from class: com.bytedance.android.shopping.new_cart.container.CartFragment.onCartQuerySuccess.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Choreographer.getInstance().postFrameCallback(new PostFrameTask(new ALambdaS532S0200000_7(CartFragment.this, cartPrefetchResponse, 124)));
                }
            });
        } else {
            doCartQuerySuccess(cartPrefetchResponse);
        }
        EventBusWrapper.removeSticky(cartPrefetchResponse.getClass());
    }

    @Override // X.InterfaceC337420D4n
    public void onDispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 1 || ev.getAction() == 3) {
            C360930Dyi c360930Dyi = this.f;
            if (c360930Dyi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                c360930Dyi = null;
            }
            List<InterfaceC361020Dyr> list = CollectionsKt___CollectionsKt.toList(c360930Dyi.LIZIZ.LIZIZ);
            if (true ^ list.isEmpty()) {
                for (InterfaceC361020Dyr interfaceC361020Dyr : list) {
                    if (interfaceC361020Dyr != null) {
                        interfaceC361020Dyr.onDispatchTouchEvent(ev);
                    }
                }
            }
        }
    }

    public final void doCartQuerySuccess(C361010Dyq c361010Dyq) {
        CartPageCallBackComponent cartPageCallBackComponent;
        C360220DxZ.LIZ(getPrefetchSessionId(), "OnCartQuerySuccess");
        long j = 0;
        C360930Dyi c360930Dyi = null;
        if (!Intrinsics.areEqual(c361010Dyq.LIZ, getPrefetchSessionId())) {
            CartPageCallBackComponent cartPageCallBackComponent2 = getCartPageCallBackComponent();
            if (cartPageCallBackComponent2 != null && cartPageCallBackComponent2.LJIIJ) {
                C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCartQuerySuccess ");
                sb.append(c361010Dyq.LIZ);
                sb.append(" not match ");
                sb.append(getPrefetchSessionId());
                String strRelease = StringBuilderCache.release(sb);
                C360930Dyi c360930Dyi2 = this.f;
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
        CartCommonLog.LIZ("NewCartStarter", AFLambdaS303S0000000_7.get$arr$(423));
        final DownLinkDataResponse downLinkDataResponse = c361010Dyq.LIZIZ;
        C360930Dyi c360930Dyi3 = this.f;
        if (c360930Dyi3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi3 = null;
        }
        c360930Dyi3.LIZIZ.LJI.LIZ = false;
        C360930Dyi c360930Dyi4 = this.f;
        if (c360930Dyi4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
        } else {
            c360930Dyi = c360930Dyi4;
        }
        c360930Dyi.LIZIZ.LJI.LIZJ = true;
        C360400Dxr c360400Dxr2 = C360400Dxr.LIZ;
        C360400Dxr.LIZJ(getCartVM(), "onCartQuerySuccess", new Runnable() { // from class: com.bytedance.android.shopping.new_cart.container.CartFragment$queryFirstPaint$2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (downLinkDataResponse.isSuccess()) {
                    C360220DxZ.LIZ(this.getPrefetchSessionId(), "RefreshProtocolStart");
                    this.getYataInstance().LJIL(downLinkDataResponse.getYataData(), C0E6D.LIZIZ, (YataRefreshPerfMonitor) this.p.getValue(), downLinkDataResponse.getLogId(), new ALambdaS838S0100000_7(this, 675));
                    C360220DxZ.LIZ(this.getPrefetchSessionId(), "RefreshProtocolEnd");
                    return;
                }
                C360930Dyi c360930Dyi5 = this.f;
                if (c360930Dyi5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                    c360930Dyi5 = null;
                }
                c360930Dyi5.LIZIZ.LJI.LIZJ = false;
                CartPageCallBackComponent cartPageCallBackComponent3 = this.getCartPageCallBackComponent();
                if (cartPageCallBackComponent3 == null) {
                    return;
                }
                cartPageCallBackComponent3.LJIJI(false);
            }
        }, new Runnable() { // from class: X.0Dya
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C360930Dyi c360930Dyi5 = this.a.f;
                if (c360930Dyi5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                    c360930Dyi5 = null;
                }
                c360930Dyi5.LIZIZ.LJI.LIZJ = false;
                CartPageCallBackComponent cartPageCallBackComponent3 = this.a.getCartPageCallBackComponent();
                if (cartPageCallBackComponent3 != null) {
                    cartPageCallBackComponent3.LJIJI(false);
                }
            }
        });
        C359990DxC c359990DxCCl1 = getCartVM().cl1();
        if (c359990DxCCl1 != null) {
            c359990DxCCl1.LJIILLIIL(0L, downLinkDataResponse);
        }
        C360220DxZ.LIZ(getPrefetchSessionId(), "OnQueryEnd");
        DownLinkDataResponse downLinkDataResponse2 = c361010Dyq.LIZIZ;
        if (this.f7195t && (cartPageCallBackComponent = getCartPageCallBackComponent()) != null && cartPageCallBackComponent.LJIIJ) {
            C360400Dxr c360400Dxr3 = C360400Dxr.LIZ;
            CartViewModel cartVM = getCartVM();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("success: ");
            sb2.append(downLinkDataResponse2.isSuccess());
            String strRelease2 = StringBuilderCache.release(sb2);
            long jCurrentTimeMillis = System.currentTimeMillis();
            CartPageCallBackComponent cartPageCallBackComponent3 = getCartPageCallBackComponent();
            if (cartPageCallBackComponent3 != null) {
                j = cartPageCallBackComponent3.LJIILL;
            }
            C360400Dxr.LJI(cartVM, "long first query", strRelease2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page_time", Long.valueOf(jCurrentTimeMillis - j))));
        }
        CartPageCallBackComponent cartPageCallBackComponent4 = getCartPageCallBackComponent();
        if (cartPageCallBackComponent4 != null) {
            cartPageCallBackComponent4.LJIJ("first_enter", downLinkDataResponse2.isSuccess(), downLinkDataResponse2);
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        RecyclerView recyclerViewLJIILL;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        RecyclerView recyclerViewLJIILL2;
        CartLinkedScrollViewV2 cartLinkedScrollViewV2LJIILJJIL;
        String str2;
        HashMap<String, String> schemaParams;
        HashMap<String, String> schemaParams2;
        CartRootFrameLayoutContainer cartRootFrameLayoutContainer;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C360220DxZ.LIZ(getPrefetchSessionId(), "OnCreate");
        CartViewModel cartVM = getCartVM();
        C359780Dwr c359780Dwr = new C359780Dwr(new ALambdaS838S0100000_7(this, 676), getPrefetchSessionId(), false, 3934);
        c359780Dwr.LIZIZ(getCartParam());
        C360930Dyi c360930Dyi = new C360930Dyi(cartVM, null, c359780Dwr, this);
        KClass<? extends AbstractC360950Dyk> orCreateKotlinClass = Reflection.getOrCreateKotlinClass(CartBodyComponent.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(c360930Dyi, 678);
        Boolean bool = Boolean.FALSE;
        c360930Dyi.LIZLLL(orCreateKotlinClass, bool, aLambdaS838S0100000_7);
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(CartLoadMoreComponent.class), bool, new ALambdaS838S0100000_7(c360930Dyi, 679));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(C360270Dxe.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 126));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(C360150DxS.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, NitaOptAB.OPEN_ALL));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(C361060Dyv.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 128));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(CartLoadingComponent.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 129));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(C360110DxO.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 130));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(CartPageCallBackComponent.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 131));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(C359990DxC.class), bool, new ALambdaS838S0100000_7(c360930Dyi, 680));
        KClass<? extends AbstractC360950Dyk> orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(CartSliceCustomWidgetAdapterComponent.class);
        Boolean bool2 = Boolean.TRUE;
        c360930Dyi.LIZLLL(orCreateKotlinClass2, bool2, new ALambdaS838S0100000_7(c360930Dyi, 677));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(CartBackToTopBtnManageComponent.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 125));
        this.f = c360930Dyi;
        CartViewModel cartVM2 = getCartVM();
        C360930Dyi objectContainer = this.f;
        if (objectContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            objectContainer = null;
        }
        cartVM2.getClass();
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        cartVM2.g = objectContainer;
        if ((view instanceof CartRootFrameLayoutContainer) && (cartRootFrameLayoutContainer = (CartRootFrameLayoutContainer) view) != null && !((ArrayList) cartRootFrameLayoutContainer.e).contains(this)) {
            ((ArrayList) cartRootFrameLayoutContainer.e).add(this);
        }
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("a1.");
        sb.append("b98956");
        String strRelease = StringBuilderCache.release(sb);
        CartParams cartParam = getCartParam();
        if (cartParam != null && (schemaParams2 = cartParam.getSchemaParams()) != null) {
            str = schemaParams2.get("source_btm_token");
        } else {
            str = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, strRelease, str);
        this.v.LIZ(requireContext());
        C360220DxZ.LIZ(getPrefetchSessionId(), "SliceInitEnd");
        BcmSDK.setPageParams(PageFinder.via((Fragment) this), "page_show", new BcmParams());
        AbsPerfMonitor.recodeEnd$default((AbsPerfMonitor) this.p.getValue(), A, 0L, 2, null);
        C360220DxZ.LIZ(getPrefetchSessionId(), "OnQueryStart");
        CartPageCallBackComponent cartPageCallBackComponent = getCartPageCallBackComponent();
        if (cartPageCallBackComponent != null) {
            C360400Dxr.LJFF(new RunnableC358690Dv6(cartPageCallBackComponent, "first_enter", true, null));
        }
        C360220DxZ.LIZ(getPrefetchSessionId(), "InitView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fp9);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C0DU9.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, ECAppInfoService.INSTANCE.isDebugOrLocalTest());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.0D5T
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, C0D5T.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(C0D5T c0d5t, View view2) {
                    String simpleName;
                    IDebugShoppingService iDebugShoppingServiceDebugShopping;
                    c0d5t.getClass();
                    IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
                    if (eCLocalService != null && (iDebugShoppingServiceDebugShopping = eCLocalService.debugShopping()) != null) {
                        iDebugShoppingServiceDebugShopping.openDebugPanel(OpenDebugPanelSource.CART);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(c0d5t.toString());
                            sb2.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.con.CartFragment$initView$1$1", "com_bytedance_android_shopping_new_cart_container_CartFragment$initView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            ISubscriber.DefaultImpls.selectSubscribe$default(this, getCartVM(), new MutablePropertyReference1Impl() { // from class: com.bytedance.android.shopping.new_cart.container.CartFragment$initView$2
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Integer.valueOf(((CartState) obj).getFpsValue());
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((CartState) obj).setFpsValue(((Number) obj2).intValue());
                }
            }, null, new ALambdaS583S0200000_7(this, view, 16), 2, null);
        }
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c6x);
        C360930Dyi c360930Dyi2 = this.f;
        if (c360930Dyi2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi2 = null;
        }
        c360930Dyi2.LIZIZ.LJ = PageFinder.via(BtmSDK.INSTANCE.getPageId(PageFinder.via((Fragment) this)));
        CartViewModel cartVM3 = getCartVM();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        cartVM3.a = new C358740DvB(contextRequireContext);
        CartBodyComponent cartBodyComponent = (CartBodyComponent) this.h.getValue();
        if (cartBodyComponent != null) {
            recyclerViewLJIILL = cartBodyComponent.LJIILL();
        } else {
            recyclerViewLJIILL = null;
        }
        C360110DxO c360110DxO = (C360110DxO) this.l.getValue();
        if (c360110DxO != null) {
            linearLayout = c360110DxO.LIZIZ;
        } else {
            linearLayout = null;
        }
        if (recyclerViewLJIILL != null && linearLayout != null) {
            C360930Dyi c360930Dyi3 = this.f;
            if (c360930Dyi3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                c360930Dyi3 = null;
            }
            CartBodyComponent cartBodyComponent2 = (CartBodyComponent) this.h.getValue();
            if (cartBodyComponent2 != null) {
                cartLinkedScrollViewV2LJIILJJIL = cartBodyComponent2.LJIILJJIL();
            } else {
                cartLinkedScrollViewV2LJIILJJIL = null;
            }
            CartParams cartParam2 = getCartParam();
            if (cartParam2 != null && (schemaParams = cartParam2.getSchemaParams()) != null) {
                str2 = schemaParams.get("bottom_offset");
            } else {
                str2 = null;
            }
            C360670DyI c360670DyI = new C360670DyI(c360930Dyi3, recyclerViewLJIILL, linearLayout, cartLinkedScrollViewV2LJIILJJIL, C337620D5h.LJIILJJIL(str2, 0), 32);
            View view2 = this.x;
            if (view2 != null) {
                c360670DyI.LIZ(view2);
            }
            c360670DyI.LIZIZ();
            this.z = c360670DyI;
        }
        C360220DxZ.LIZ(getPrefetchSessionId(), "YataInit");
        ((YataRefreshPerfMonitor) this.p.getValue()).initSdkStart();
        C360930Dyi c360930Dyi4 = this.f;
        if (c360930Dyi4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi4 = null;
        }
        C363330E6e c363330E6eLIZ = YataBuilderManager.LIZ("yata_cart", new CartYataAbilityProvider(c360930Dyi4), this.v.LIZ, null, AFLambdaS359S0000000_7.get$arr$(234));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c6u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        C363330E6e.LIZLLL(c363330E6eLIZ, (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        CartBodyComponent cartBodyComponent3 = (CartBodyComponent) this.h.getValue();
        if (cartBodyComponent3 != null && (recyclerViewLJIILL2 = cartBodyComponent3.LJIILL()) != null) {
            C363330E6e.LIZIZ(c363330E6eLIZ, recyclerViewLJIILL2);
        }
        C360110DxO c360110DxO2 = (C360110DxO) this.l.getValue();
        if (c360110DxO2 == null || (linearLayout2 = c360110DxO2.LIZIZ) == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c6r);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            linearLayout2 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        }
        C363330E6e.LIZJ(c363330E6eLIZ, linearLayout2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.izo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        c363330E6eLIZ.LJI((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s91);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        c363330E6eLIZ.LJ("pendant_container", (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, null, new C1830000xc3(0));
        YaTaInstance yaTaInstanceLIZ = c363330E6eLIZ.LIZ();
        Intrinsics.checkNotNullParameter(yaTaInstanceLIZ, "<set-?>");
        this.n = yaTaInstanceLIZ;
        C360930Dyi c360930Dyi5 = this.f;
        if (c360930Dyi5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi5 = null;
        }
        c360930Dyi5.LIZLLL(Reflection.getOrCreateKotlinClass(CartEventCenterComponent.class), bool2, new ALambdaS838S0100000_7(c360930Dyi5, 681));
        C359990DxC c359990DxCCl1 = getCartVM().cl1();
        if (c359990DxCCl1 != null) {
            getYataInstance().LJJII(c359990DxCCl1);
        }
        getYataInstance().LJJIFFI((TriggerInterceptorImpl) this.q.getValue());
        Lazy lazy = CartSettingUtils.LIZ;
        CartSettingUtils.LIZ(new ALambdaS838S0100000_7(this, 672));
        ((YataRefreshPerfMonitor) this.p.getValue()).initSdkEnd();
        YaTaInstance yataInstance = getYataInstance();
        CartViewModel cartVM4 = getCartVM();
        C360930Dyi c360930Dyi6 = this.f;
        if (c360930Dyi6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi6 = null;
        }
        yataInstance.LIZIZ(new C358730DvA(c360930Dyi6, cartVM4));
        C360220DxZ.LIZ(getPrefetchSessionId(), "InitSlcRenderContext");
        this.o = (SlcRenderContext) getYataInstance().LJJIIZI(Reflection.getOrCreateKotlinClass(SlcRenderContext.class));
        C360980Dyn c360980Dyn = new C360980Dyn(getCartVM(), this.o);
        this.s = c360980Dyn;
        SlcRenderContext slcRenderContext = c360980Dyn.LIZIZ;
        if (slcRenderContext != null) {
            slcRenderContext.addActionListener(c360980Dyn.LIZJ);
        }
        if ((bundle == null || !bundle.getBoolean("CART_LOAD_AGAIN")) && ((Boolean) this.w.getValue()).booleanValue()) {
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: com.bytedance.android.shopping.new_cart.container.CartFragment$startCacheRender$1
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    CartFragment cartFragment = this.a;
                    int i = cartFragment.y;
                    if (i < 1) {
                        cartFragment.y = i + 1;
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    Lazy lazy2 = CartCommonLog.LIZ;
                    CartCommonLog.LIZ("NewCartStarter", new ALambdaS838S0100000_7(cartFragment, 683));
                    C360930Dyi c360930Dyi7 = this.a.f;
                    C360930Dyi c360930Dyi8 = null;
                    if (c360930Dyi7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                        c360930Dyi7 = null;
                    }
                    if (c360930Dyi7.LIZIZ.LJI.LIZJ) {
                        return;
                    }
                    final DownLinkDataResponse downLinkDataResponse = NewCartStarter.LJIJI;
                    CartCommonLog.LIZ("NewCartStarter", new ALambdaS532S0200000_7(downLinkDataResponse, this.a, 132));
                    if (downLinkDataResponse != null) {
                        final CartFragment cartFragment2 = this.a;
                        C360930Dyi c360930Dyi9 = cartFragment2.f;
                        if (c360930Dyi9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                        } else {
                            c360930Dyi8 = c360930Dyi9;
                        }
                        c360930Dyi8.LIZIZ.LJI.LIZ = true;
                        C360220DxZ.LIZ(cartFragment2.getPrefetchSessionId(), "CacheStartRender");
                        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                        C360400Dxr.LIZJ(cartFragment2.getCartVM(), "onCartCacheSuccess", new Runnable() { // from class: com.bytedance.android.shopping.new_cart.container.CartFragment$cacheFirstPaint$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C360220DxZ.LIZ(cartFragment2.getPrefetchSessionId(), "CacheRefreshProtocolStart");
                                CartPageCallBackComponent cartPageCallBackComponent2 = cartFragment2.getCartPageCallBackComponent();
                                if (cartPageCallBackComponent2 != null) {
                                    cartPageCallBackComponent2.LJIJJ("cache", null);
                                }
                                cartFragment2.getYataInstance().LJIL(downLinkDataResponse.getYataData(), C0E6D.LIZIZ, (YataRefreshPerfMonitor) cartFragment2.p.getValue(), downLinkDataResponse.getLogId(), new ALambdaS838S0100000_7(cartFragment2, 664));
                                C360220DxZ.LIZ(cartFragment2.getPrefetchSessionId(), "CacheRefreshProtocolEnd");
                            }
                        }, new Runnable() { // from class: X.0Dyg
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C360930Dyi c360930Dyi10 = cartFragment2.f;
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
        C360220DxZ.LIZ(getPrefetchSessionId(), "ViewModelSubscribe");
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getCartVM(), new MutablePropertyReference1Impl() { // from class: com.bytedance.android.shopping.new_cart.container.CartFragment.onViewCreated.5
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((CartState) obj).getHasMore());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((CartState) obj).setHasMore(((Boolean) obj2).booleanValue());
            }
        }, null, new ALambdaS944S0100000_7(this, 112), 2, null);
        C360220DxZ.LIZ(getPrefetchSessionId(), "EventBusRegister");
        EventBusWrapper.register(this);
        if (bundle != null && bundle.getBoolean("CART_LOAD_AGAIN")) {
            C360400Dxr c360400Dxr = C360400Dxr.LIZ;
            C360930Dyi c360930Dyi7 = this.f;
            if (c360930Dyi7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                c360930Dyi7 = null;
            }
            C360400Dxr.LJIIIIZZ("CART_LOAD_AGAIN", "CartFragment savedInstanceState LoadAgain", c360930Dyi7.LIZIZ.LJ, MapsKt__MapsKt.emptyMap());
            C360930Dyi c360930Dyi8 = this.f;
            if (c360930Dyi8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                c360930Dyi8 = null;
            }
            c360930Dyi8.LIZIZ.LJIIIIZZ = true;
            getCartVM().bl1("first_enter", null, true);
        }
        C360400Dxr c360400Dxr2 = C360400Dxr.LIZ;
        C360400Dxr.LJ(7000L, new Runnable() { // from class: X.0DyS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Boolean boolValueOf;
                CartPageCallBackComponent cartPageCallBackComponent2 = this.a.getCartPageCallBackComponent();
                C360930Dyi c360930Dyi9 = null;
                if (cartPageCallBackComponent2 != null) {
                    boolValueOf = Boolean.valueOf(cartPageCallBackComponent2.LJIIJ);
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    C360400Dxr c360400Dxr3 = C360400Dxr.LIZ;
                    C360930Dyi c360930Dyi10 = this.a.f;
                    if (c360930Dyi10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                    } else {
                        c360930Dyi9 = c360930Dyi10;
                    }
                    C360400Dxr.LJIIIIZZ("WHITE_SCREEN_7S", "CartFragment WHITE_SCREEN 7S", c360930Dyi9.LIZIZ.LJ, MapsKt__MapsKt.emptyMap());
                    this.a.f7195t = true;
                }
            }
        });
        C360220DxZ.LIZ(getPrefetchSessionId(), "OnCreateEnd");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        try {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            return PluginResourcesKt.inflate(contextRequireContext, R.layout.__res_0x7f0d26f8, viewGroup, false);
        } catch (InflateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.con.car40", "ocv", "android/view/InflateException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }
}
