package com.bytedance.android.shopping.new_cart.container;

import X.AbstractC360950Dyk;
import X.C0DU9;
import X.C0E6D;
import X.C0E6Y;
import X.C1830000xc3;
import X.C2186791AbS;
import X.C337620D5h;
import X.C357840Dtj;
import X.C358730DvA;
import X.C358740DvB;
import X.C359780Dwr;
import X.C359990DxC;
import X.C360110DxO;
import X.C360150DxS;
import X.C360220DxZ;
import X.C360230Dxa;
import X.C360270Dxe;
import X.C360400Dxr;
import X.C360670DyI;
import X.C360930Dyi;
import X.C360980Dyn;
import X.C361010Dyq;
import X.C361030Dys;
import X.C361060Dyv;
import X.C363330E6e;
import X.InterfaceC328530CnY;
import X.InterfaceC337420D4n;
import X.InterfaceC361020Dyr;
import X.InterfaceC363420E6n;
import X.RunnableC358690Dv6;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS617S0100000_7;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Choreographer;
import android.view.GestureDetector;
import android.view.InflateException;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.jedi.ReflectViewModelFactory;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.local.api.buynow.OpenDebugPanelSource;
import com.bytedance.android.ec.model.sku.HalfPageFloatContainerManager;
import com.bytedance.android.ec.model.sku.IHalfPageFloatContainerListener;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor;
import com.bytedance.android.ec.yata.common.perf.YataPerfNode;
import com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.cart_common.PostFrameTask;
import com.bytedance.android.shopping.new_cart.components.CartBackToTopBtnManageComponent;
import com.bytedance.android.shopping.new_cart.components.CartBodyComponent;
import com.bytedance.android.shopping.new_cart.components.CartEventCenterComponent;
import com.bytedance.android.shopping.new_cart.components.CartLoadMoreComponent;
import com.bytedance.android.shopping.new_cart.components.CartLoadingComponent;
import com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent;
import com.bytedance.android.shopping.new_cart.container.CartDialogFragment;
import com.bytedance.android.shopping.new_cart.params.CartParams;
import com.bytedance.android.shopping.new_cart.router.NewCartStarter;
import com.bytedance.android.shopping.new_cart.utils.CartSettingUtils;
import com.bytedance.android.shopping.new_cart.viewmodel.CartState;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.shopping.new_cart.widgets.CartRootFrameLayoutContainer;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartLinkedScrollViewV2;
import com.bytedance.android.shopping.new_cart.yata.CartYataAbilityProvider;
import com.bytedance.android.shopping.new_cart.yata.interceptor.TriggerInterceptorImpl;
import com.bytedance.android.shopping.yata.biz.popup.PopupLayer;
import com.bytedance.android.shopping.yata.init.YataBuilderManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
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
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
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
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS583S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class CartDialogFragment extends DialogFragment implements InterfaceC337420D4n, JediView, ViewModelFactoryOwner<ReflectViewModelFactory>, DialogInterface.OnShowListener, InterfaceC328530CnY, SceneInterface {
    public CartRootFrameLayoutContainer bodyRootContainer;
    public View bodyTitleView;
    public final Lazy bodyTitleViewHeight$delegate;
    public float cartHeaderCurrentY;
    public View cartHeaderView;
    public LinearLayout cartPlaceholderView;
    public float cartRootCurrentY;
    public final lifecycleAwareLazy cartVM$delegate;
    public final GestureDetector gestureDetector;
    public final C361030Dys halfPageFloatContainerListener;
    public final AtomicBoolean hasResumed;
    public final Lazy headerViewHeight$delegate;
    public final Lazy heightPercent$delegate;
    public final Lazy initialTransY$delegate;
    public final Lazy isCacheResponseValid$delegate;
    public final Lazy isHalfPanel$delegate;
    public C360670DyI keyboardManager;
    public C360930Dyi objectContainer;
    public final Function0<Boolean> onBackClickListener;
    public int onDownY;
    public ViewTreeObserver.OnPreDrawListener onPreDrawListener;
    public int postFrameNum;
    public boolean send7SMonitor;
    public SlcRenderContext slcRenderContext;
    public final CreateSliceRenderInfo slcRenderInfo;
    public C360980Dyn sliceClickLogImpl;
    public View touchOutside;
    public final Lazy triggerInterceptorImpl$delegate;
    public YaTaInstance yataInstance;
    public static final C360230Dxa Companion = new Object() { // from class: X.0Dxa
    };
    public static final YataPerfNode CART_ROUTER_TIMING = new YataPerfNode("cart_open_schema_timing", "打开Schema");
    public ReflectViewModelFactory viewModelFactory = new ReflectViewModelFactory();
    public final int moveThreshold = C357840Dtj.LIZIZ(5);
    public final Lazy cartParam$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 640));
    public final Lazy prefetchSessionId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 653));
    public final Lazy cartLoadMoreComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 638));
    public final Lazy bodyComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 635));
    public final Lazy errorComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 642));
    public final Lazy loadingComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 649));
    public final Lazy footerComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 643));
    public final Lazy cartPageCallBackComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 639));
    public final Lazy cartPopLayerComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 641));
    public final Lazy perfManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 652));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/new_cart/container/CartDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CartDialogFragment";
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
    }

    public final C360980Dyn getSliceClickLogImpl() {
        return this.sliceClickLogImpl;
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public ReflectViewModelFactory getViewModelFactory() {
        return this.viewModelFactory;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    private final CartBodyComponent getBodyComponent() {
        return (CartBodyComponent) this.bodyComponent$delegate.getValue();
    }

    private final int getBodyTitleViewHeight() {
        return ((Number) this.bodyTitleViewHeight$delegate.getValue()).intValue();
    }

    private final C360270Dxe getErrorComponent() {
        return (C360270Dxe) this.errorComponent$delegate.getValue();
    }

    private final int getHeaderViewHeight() {
        return ((Number) this.headerViewHeight$delegate.getValue()).intValue();
    }

    private final CartLoadingComponent getLoadingComponent() {
        return (CartLoadingComponent) this.loadingComponent$delegate.getValue();
    }

    private final TriggerInterceptorImpl getTriggerInterceptorImpl() {
        return (TriggerInterceptorImpl) this.triggerInterceptorImpl$delegate.getValue();
    }

    private final boolean isCacheResponseValid() {
        return ((Boolean) this.isCacheResponseValid$delegate.getValue()).booleanValue();
    }

    public final CartLoadMoreComponent getCartLoadMoreComponent() {
        return (CartLoadMoreComponent) this.cartLoadMoreComponent$delegate.getValue();
    }

    public final CartPageCallBackComponent getCartPageCallBackComponent() {
        return (CartPageCallBackComponent) this.cartPageCallBackComponent$delegate.getValue();
    }

    public final CartParams getCartParam() {
        return (CartParams) this.cartParam$delegate.getValue();
    }

    public final C361060Dyv getCartPopLayerComponent() {
        return (C361060Dyv) this.cartPopLayerComponent$delegate.getValue();
    }

    public final CartViewModel getCartVM() {
        return (CartViewModel) this.cartVM$delegate.getValue();
    }

    public final C360110DxO getFooterComponent() {
        return (C360110DxO) this.footerComponent$delegate.getValue();
    }

    public final int getHeightPercent() {
        return ((Number) this.heightPercent$delegate.getValue()).intValue();
    }

    public final float getInitialTransY() {
        return ((Number) this.initialTransY$delegate.getValue()).floatValue();
    }

    public final YataRefreshPerfMonitor getPerfManager() {
        return (YataRefreshPerfMonitor) this.perfManager$delegate.getValue();
    }

    public final String getPrefetchSessionId() {
        return (String) this.prefetchSessionId$delegate.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public /* bridge */ /* synthetic */ IReceiver getReceiver() {
        getReceiver();
        return this;
    }

    public final YaTaInstance getYataInstance() {
        YaTaInstance yaTaInstance = this.yataInstance;
        if (yaTaInstance != null) {
            return yaTaInstance;
        }
        Intrinsics.throwUninitializedPropertyAccessException("yataInstance");
        return null;
    }

    public final boolean isHalfPanel() {
        return ((Boolean) this.isHalfPanel$delegate.getValue()).booleanValue();
    }

    private final void doOnResume() {
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        C360400Dxr.LIZJ(getCartVM(), "onResume", new Runnable() { // from class: X.0DyO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CartPageCallBackComponent cartPageCallBackComponent;
                C360930Dyi c360930Dyi = null;
                if (this.a.hasResumed.get() && ((cartPageCallBackComponent = this.a.getCartPageCallBackComponent()) == null || !cartPageCallBackComponent.LJIIJ)) {
                    this.a.getCartVM().bl1("page_back", null, false);
                }
                C360930Dyi c360930Dyi2 = this.a.objectContainer;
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
        this.hasResumed.compareAndSet(false, true);
    }

    private final void registerComponentsImmediately() {
        C360930Dyi c360930Dyi = this.objectContainer;
        if (c360930Dyi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi = null;
        }
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(CartEventCenterComponent.class), Boolean.TRUE, new ALambdaS838S0100000_7(c360930Dyi, 660));
    }

    private final void startCacheRender() {
        if (isCacheResponseValid()) {
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0DyX
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    CartDialogFragment cartDialogFragment = this.a;
                    int i = cartDialogFragment.postFrameNum;
                    if (i < 1) {
                        cartDialogFragment.postFrameNum = i + 1;
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    C360930Dyi c360930Dyi = cartDialogFragment.objectContainer;
                    if (c360930Dyi == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                        c360930Dyi = null;
                    }
                    if (c360930Dyi.LIZIZ.LJI.LIZJ) {
                        return;
                    }
                    DownLinkDataResponse downLinkDataResponse = NewCartStarter.LJIJI;
                    if (downLinkDataResponse != null) {
                        this.a.cacheFirstPaint(downLinkDataResponse);
                    } else {
                        Choreographer.getInstance().postFrameCallback(this);
                    }
                }
            });
        }
    }

    private final void setStatusBarTransparent() {
        final Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            this.onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: X.05Mv
                /* JADX WARN: Type inference failed for: r0v16, types: [T, android.view.View] */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    Drawable background;
                    View view;
                    Ref.ObjectRef<View> objectRef2 = objectRef;
                    if (objectRef2.element == null) {
                        objectRef2.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), R.id.statusBarBackground);
                    }
                    View view2 = objectRef.element;
                    Drawable background2 = null;
                    if (view2 != null) {
                        background = view2.getBackground();
                    } else {
                        background = null;
                    }
                    if (!(background instanceof ColorDrawable) && (view = objectRef.element) != null) {
                        view.setBackground(new ColorDrawable(0));
                    }
                    View view3 = objectRef.element;
                    if (view3 != null) {
                        background2 = view3.getBackground();
                    }
                    ColorDrawable colorDrawable = (ColorDrawable) background2;
                    if (colorDrawable != null) {
                        colorDrawable.setColor(0);
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver(), this.onPreDrawListener);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        Window window2;
        super.onStart();
        if (isHalfPanel()) {
            Dialog dialog = getDialog();
            if (dialog != null && (window2 = dialog.getWindow()) != null) {
                window2.setWindowAnimations(com.ss.android.ugc.aweme.R.style.__res_0x7f120523);
                return;
            }
            return;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window = dialog2.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(com.ss.android.ugc.aweme.R.style.__res_0x7f1202e8);
    }

    private final void doBindManager() {
        RecyclerView recyclerViewLJIILL;
        LinearLayout linearLayout;
        CartLinkedScrollViewV2 cartLinkedScrollViewV2LJIILJJIL;
        HashMap<String, String> schemaParams;
        CartBodyComponent bodyComponent = getBodyComponent();
        String str = null;
        if (bodyComponent != null) {
            recyclerViewLJIILL = bodyComponent.LJIILL();
        } else {
            recyclerViewLJIILL = null;
        }
        C360110DxO footerComponent = getFooterComponent();
        if (footerComponent != null) {
            linearLayout = footerComponent.LIZIZ;
        } else {
            linearLayout = null;
        }
        if (recyclerViewLJIILL != null && linearLayout != null) {
            C360930Dyi c360930Dyi = this.objectContainer;
            if (c360930Dyi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                c360930Dyi = null;
            }
            CartBodyComponent bodyComponent2 = getBodyComponent();
            if (bodyComponent2 != null) {
                cartLinkedScrollViewV2LJIILJJIL = bodyComponent2.LJIILJJIL();
            } else {
                cartLinkedScrollViewV2LJIILJJIL = null;
            }
            CartParams cartParam = getCartParam();
            if (cartParam != null && (schemaParams = cartParam.getSchemaParams()) != null) {
                str = schemaParams.get("bottom_offset");
            }
            C360670DyI c360670DyI = new C360670DyI(c360930Dyi, recyclerViewLJIILL, linearLayout, cartLinkedScrollViewV2LJIILJJIL, C337620D5h.LJIILJJIL(str, 0), 32);
            CartRootFrameLayoutContainer cartRootFrameLayoutContainer = this.bodyRootContainer;
            if (cartRootFrameLayoutContainer != null) {
                c360670DyI.LIZ(cartRootFrameLayoutContainer);
            }
            c360670DyI.LIZIZ();
            this.keyboardManager = c360670DyI;
        }
    }

    private final void initDragView() {
        LinearLayout linearLayout;
        final ViewTreeObserver viewTreeObserver;
        View view = this.touchOutside;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 902));
        }
        View view2 = this.bodyTitleView;
        if (view2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, new ATListenerS617S0100000_7(this, 10));
        }
        View view3 = this.cartHeaderView;
        if (view3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view3, new ATListenerS617S0100000_7(this, 11));
        }
        C360110DxO footerComponent = getFooterComponent();
        if (footerComponent != null && (linearLayout = footerComponent.LIZIZ) != null && (viewTreeObserver = linearLayout.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0DyY
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    Integer numValueOf;
                    ViewGroup.LayoutParams layoutParams;
                    C360110DxO footerComponent2 = this.a.getFooterComponent();
                    if (footerComponent2 != null && (numValueOf = Integer.valueOf(footerComponent2.LJIIL())) != null && numValueOf.intValue() > 0) {
                        if (viewTreeObserver.isAlive()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
                        }
                        LinearLayout linearLayout2 = this.a.cartPlaceholderView;
                        if (linearLayout2 != null && (layoutParams = linearLayout2.getLayoutParams()) != null) {
                            layoutParams.height = numValueOf.intValue();
                        }
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        String deliverySessionId;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewTreeObserver viewTreeObserver;
        super.onDestroyView();
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
        CartParams cartParam = getCartParam();
        if (cartParam == null || (deliverySessionId = cartParam.getDeliverySessionId()) == null) {
            deliverySessionId = "";
        }
        iEShoppingHostService.deliverDismiss(deliverySessionId);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this.onPreDrawListener);
        }
    }

    private final void registerComponents() {
        CartViewModel cartVM = getCartVM();
        C359780Dwr c359780Dwr = new C359780Dwr(new ALambdaS838S0100000_7(this, 655), getPrefetchSessionId(), isHalfPanel(), 2942);
        c359780Dwr.LIZIZ(getCartParam());
        C360930Dyi c360930Dyi = new C360930Dyi(cartVM, null, c359780Dwr, this);
        KClass<? extends AbstractC360950Dyk> orCreateKotlinClass = Reflection.getOrCreateKotlinClass(CartBodyComponent.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(c360930Dyi, 657);
        Boolean bool = Boolean.FALSE;
        c360930Dyi.LIZLLL(orCreateKotlinClass, bool, aLambdaS838S0100000_7);
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(CartLoadMoreComponent.class), bool, new ALambdaS838S0100000_7(c360930Dyi, 658));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(C360270Dxe.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 118));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(C360150DxS.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 119));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(C361060Dyv.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 120));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(CartLoadingComponent.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, BuildConfig.VERSION_CODE));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(C360110DxO.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 122));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(CartPageCallBackComponent.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 123));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(C359990DxC.class), bool, new ALambdaS838S0100000_7(c360930Dyi, 659));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(CartSliceCustomWidgetAdapterComponent.class), Boolean.TRUE, new ALambdaS838S0100000_7(c360930Dyi, 656));
        c360930Dyi.LIZLLL(Reflection.getOrCreateKotlinClass(CartBackToTopBtnManageComponent.class), bool, new ALambdaS532S0200000_7(c360930Dyi, this, 117));
        this.objectContainer = c360930Dyi;
    }

    public final void bodyTitleViewExpand() {
        C0E6Y c0e6y;
        Object next;
        String strLJIJ;
        C0E6Y c0e6y2;
        CartLoadingComponent loadingComponent = getLoadingComponent();
        if (loadingComponent != null && loadingComponent.LJIIIZ) {
            return;
        }
        List<C0E6Y> listLJIILLIIL = getYataInstance().LJIILLIIL("body");
        InterfaceC363420E6n parent = null;
        if (listLJIILLIIL != null) {
            Iterator<T> it = listLJIILLIIL.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    InterfaceC363420E6n parent2 = ((C0E6Y) next).getParent();
                    if ((parent2 instanceof C0E6Y) && (c0e6y2 = (C0E6Y) parent2) != null) {
                        strLJIJ = c0e6y2.LJIJ();
                    } else {
                        strLJIJ = null;
                    }
                    if (Intrinsics.areEqual(strLJIJ, "cart_top_bar")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0E6Y c0e6y3 = (C0E6Y) next;
            if (c0e6y3 != null) {
                parent = c0e6y3.getParent();
            }
        }
        if ((parent instanceof C0E6Y) && (c0e6y = (C0E6Y) parent) != null) {
            handleAnimationEventChain(c0e6y, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("show", Boolean.TRUE)), "show_cart_to_top");
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.bodyRootContainer, "translationY", getHeaderViewHeight() - getBodyTitleViewHeight());
        objectAnimatorOfFloat.setDuration(340L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.touchOutside, "alpha", 0.0f);
        objectAnimatorOfFloat2.setDuration(100L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.cartHeaderView, "alpha", 1.0f);
        objectAnimatorOfFloat3.setDuration(160L);
        View view = this.cartHeaderView;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.cartHeaderView;
        if (view2 != null) {
            view2.setAlpha(0.0f);
        }
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.bodyTitleView, "alpha", 0.0f);
        objectAnimatorOfFloat4.setDuration(100L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: X.0Dxw
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Object obj;
                Integer num;
                Intrinsics.checkNotNullParameter(animation, "animation");
                CartRootFrameLayoutContainer cartRootFrameLayoutContainer = this.a.bodyRootContainer;
                if (cartRootFrameLayoutContainer != null) {
                    cartRootFrameLayoutContainer.setBorderRadius(0);
                }
                View view3 = this.a.bodyTitleView;
                if (view3 != null) {
                    view3.setVisibility(4);
                }
                this.a.showOrHideLiveWindow(true);
                C360930Dyi c360930Dyi = this.a.objectContainer;
                if (c360930Dyi == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                    c360930Dyi = null;
                }
                c360930Dyi.LIZIZ.LJIIJJI = 100;
                C360930Dyi c360930Dyi2 = this.a.objectContainer;
                if (c360930Dyi2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                    c360930Dyi2 = null;
                }
                Map<String, ?> mapLIZ = c360930Dyi2.LIZIZ.LIZ();
                if (mapLIZ != null) {
                    obj = mapLIZ.get("pull_full_screen_refresh");
                } else {
                    obj = null;
                }
                if ((obj instanceof Integer) && (num = (Integer) obj) != null && num.intValue() == 1) {
                    this.a.getCartVM().bl1("pull_to_full_screen", null, false);
                }
            }
        });
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.start();
    }

    public final void headerViewCollapse() {
        C0E6Y c0e6y;
        Object next;
        String strLJIJ;
        C0E6Y c0e6y2;
        CartLoadingComponent loadingComponent = getLoadingComponent();
        if (loadingComponent != null && loadingComponent.LJIIIZ) {
            return;
        }
        List<C0E6Y> listLJIILLIIL = getYataInstance().LJIILLIIL("body");
        InterfaceC363420E6n parent = null;
        if (listLJIILLIIL != null) {
            Iterator<T> it = listLJIILLIIL.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    InterfaceC363420E6n parent2 = ((C0E6Y) next).getParent();
                    if ((parent2 instanceof C0E6Y) && (c0e6y2 = (C0E6Y) parent2) != null) {
                        strLJIJ = c0e6y2.LJIJ();
                    } else {
                        strLJIJ = null;
                    }
                    if (Intrinsics.areEqual(strLJIJ, "cart_top_bar")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0E6Y c0e6y3 = (C0E6Y) next;
            if (c0e6y3 != null) {
                parent = c0e6y3.getParent();
            }
        }
        if ((parent instanceof C0E6Y) && (c0e6y = (C0E6Y) parent) != null) {
            handleAnimationEventChain(c0e6y, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("show", Boolean.FALSE)), "hide_cart_to_top");
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.bodyRootContainer, "translationY", getInitialTransY());
        objectAnimatorOfFloat.setDuration(340L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.cartHeaderView, "alpha", 0.0f);
        objectAnimatorOfFloat2.setDuration(100L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0Dxv
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                int heightPercent;
                Object obj;
                Integer num;
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view = this.a.cartHeaderView;
                if (view != null) {
                    view.setTranslationY(0.0f);
                }
                View view2 = this.a.cartHeaderView;
                if (view2 != null) {
                    view2.setVisibility(4);
                }
                CartRootFrameLayoutContainer cartRootFrameLayoutContainer = this.a.bodyRootContainer;
                if (cartRootFrameLayoutContainer != null) {
                    cartRootFrameLayoutContainer.setBorderRadius(C357840Dtj.LIZIZ(20));
                }
                this.a.showOrHideLiveWindow(false);
                C360930Dyi c360930Dyi = this.a.objectContainer;
                if (c360930Dyi == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                    c360930Dyi = null;
                }
                C359780Dwr c359780Dwr = c360930Dyi.LIZIZ;
                CartParams cartParam = this.a.getCartParam();
                if (cartParam != null) {
                    heightPercent = cartParam.getHeightPercent();
                } else {
                    heightPercent = 100;
                }
                c359780Dwr.LJIIJJI = heightPercent;
                C360930Dyi c360930Dyi2 = this.a.objectContainer;
                if (c360930Dyi2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                    c360930Dyi2 = null;
                }
                Map<String, ?> mapLIZ = c360930Dyi2.LIZIZ.LIZ();
                if (mapLIZ != null) {
                    obj = mapLIZ.get("pull_full_screen_refresh");
                } else {
                    obj = null;
                }
                if ((obj instanceof Integer) && (num = (Integer) obj) != null && num.intValue() == 1) {
                    this.a.getCartVM().bl1("drop_down_to_split_screen", null, false);
                }
            }
        });
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.touchOutside, "alpha", 0.6f);
        objectAnimatorOfFloat3.setDuration(100L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.bodyTitleView, "alpha", 1.0f);
        objectAnimatorOfFloat4.setDuration(260L);
        objectAnimatorOfFloat4.setStartDelay(100L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: X.0Dym
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view = this.a.bodyTitleView;
                if (view != null) {
                    view.setVisibility(0);
                }
            }
        });
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat2, objectAnimatorOfFloat4);
        animatorSet.start();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        FragmentActivity activity;
        IEShoppingHostService iEShoppingHostService;
        SlcRenderContext slcRenderContext;
        CartPageCallBackComponent cartPageCallBackComponent;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        long j;
        super.onDestroy();
        String sessionId = getPrefetchSessionId();
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C360220DxZ.LIZ.remove(sessionId);
        C360220DxZ.LIZJ.remove(sessionId);
        C360220DxZ.LIZIZ.remove(sessionId);
        String newSourceType = null;
        if (this.objectContainer != null && ((cartPageCallBackComponent = getCartPageCallBackComponent()) == null || !cartPageCallBackComponent.LJIIJJI)) {
            C360400Dxr c360400Dxr = C360400Dxr.LIZ;
            CartViewModel cartVM = getCartVM();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("firstScreen: ");
            CartPageCallBackComponent cartPageCallBackComponent2 = getCartPageCallBackComponent();
            if (cartPageCallBackComponent2 != null) {
                boolValueOf = Boolean.valueOf(cartPageCallBackComponent2.LJIIJ);
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append("; errorView: ");
            C360270Dxe errorComponent = getErrorComponent();
            if (errorComponent != null) {
                boolValueOf2 = Boolean.valueOf(errorComponent.LIZLLL);
            } else {
                boolValueOf2 = null;
            }
            sb.append(boolValueOf2);
            sb.append(" loading: ");
            CartLoadingComponent loadingComponent = getLoadingComponent();
            if (loadingComponent != null) {
                boolValueOf3 = Boolean.valueOf(loadingComponent.LJIIIZ);
            } else {
                boolValueOf3 = null;
            }
            sb.append(boolValueOf3);
            String strRelease = StringBuilderCache.release(sb);
            long jCurrentTimeMillis = System.currentTimeMillis();
            CartPageCallBackComponent cartPageCallBackComponent3 = getCartPageCallBackComponent();
            if (cartPageCallBackComponent3 != null) {
                j = cartPageCallBackComponent3.LJIILL;
            } else {
                j = 0;
            }
            C360400Dxr.LJI(cartVM, "page_destroy", strRelease, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page_time", Long.valueOf(jCurrentTimeMillis - j))));
        }
        C360980Dyn c360980Dyn = this.sliceClickLogImpl;
        if (c360980Dyn != null && (slcRenderContext = c360980Dyn.LIZIZ) != null) {
            slcRenderContext.removeActionListener(c360980Dyn.LIZJ);
        }
        C360400Dxr c360400Dxr2 = C360400Dxr.LIZ;
        C360400Dxr.LIZJ(getCartVM(), "onDestroy", new Runnable() { // from class: X.0DyU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventBusWrapper.unregister(this.a);
                CartDialogFragment cartDialogFragment = this.a;
                if (cartDialogFragment.yataInstance != null) {
                    cartDialogFragment.getYataInstance().destroy();
                }
                C360400Dxr c360400Dxr3 = C360400Dxr.LIZ;
                QmiHandler.removeCallbacksAndMessages2(C360400Dxr.LIZJ, null);
                this.a.getCartVM().getClass();
                C360670DyI c360670DyI = this.a.keyboardManager;
                if (c360670DyI != null) {
                    c360670DyI.LIZJ();
                }
            }
        }, null);
        if (isHalfPanel()) {
            HalfPageFloatContainerManager.INSTANCE.removeContainerListener(this.halfPageFloatContainerListener);
        }
        showOrHideLiveWindow(false);
        C360930Dyi c360930Dyi = this.objectContainer;
        if (c360930Dyi != null) {
            CartParams cartParams = c360930Dyi.LIZIZ.LJIIL;
            if (cartParams != null) {
                newSourceType = cartParams.getNewSourceType();
            }
            if (Intrinsics.areEqual(newSourceType, "xtab_homepage") && (activity = getActivity()) != null && (iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class)) != null) {
                iEShoppingHostService.notifyMallPageVisibilityChanged(activity, true);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        FragmentActivity activity;
        IEShoppingHostService iEShoppingHostService;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        String deliverySessionId;
        Window window;
        super.onResume();
        String newSourceType = null;
        if (!this.hasResumed.get()) {
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            SpringAnimation springAnimation = new SpringAnimation(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, DynamicAnimation.TRANSLATION_Y, 0.0f);
            springAnimation.getSpring().setStiffness(798.55f);
            springAnimation.getSpring().setDampingRatio(0.999f);
            springAnimation.setStartVelocity(0.0f);
            springAnimation.start();
            IEShoppingHostService iEShoppingHostService2 = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
            CartParams cartParam = getCartParam();
            if (cartParam == null || (deliverySessionId = cartParam.getDeliverySessionId()) == null) {
                deliverySessionId = "";
            }
            iEShoppingHostService2.deliverShow(deliverySessionId);
        }
        if (isHalfPanel()) {
            HalfPageFloatContainerManager.INSTANCE.requireToShow(this.halfPageFloatContainerListener);
        }
        if (!isHalfPanel()) {
            showOrHideLiveWindow(true);
        }
        doOnResume();
        C360930Dyi c360930Dyi = this.objectContainer;
        if (c360930Dyi != null) {
            CartParams cartParams = c360930Dyi.LIZIZ.LJIIL;
            if (cartParams != null) {
                newSourceType = cartParams.getNewSourceType();
            }
            if (Intrinsics.areEqual(newSourceType, "xtab_homepage") && (activity = getActivity()) != null && (iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class)) != null) {
                iEShoppingHostService.notifyMallPageVisibilityChanged(activity, false);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v40, types: [X.0Dys] */
    public CartDialogFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(CartViewModel.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(orCreateKotlinClass, 661);
        this.cartVM$delegate = new lifecycleAwareLazy(this, aLambdaS838S0100000_7, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_7, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(22), 21));
        this.hasResumed = new AtomicBoolean(false);
        this.slcRenderInfo = new CreateSliceRenderInfo();
        this.isCacheResponseValid$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 647));
        this.triggerInterceptorImpl$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 662));
        this.heightPercent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 645));
        this.initialTransY$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 646));
        this.isHalfPanel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 648));
        this.halfPageFloatContainerListener = new IHalfPageFloatContainerListener() { // from class: X.0Dys
            @Override // com.bytedance.android.ec.model.sku.IHalfPageFloatContainerListener
            public final void showResult(boolean z) {
            }
        };
        this.onBackClickListener = new ALambdaS838S0100000_7(this, 650);
        this.gestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0Dyc
            public final int a = 100;
            public final int b = 1500;

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                float rawY;
                float rawX;
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent != null) {
                    rawY = motionEvent.getRawY();
                } else {
                    rawY = 0.0f;
                }
                float rawY2 = rawY - e2.getRawY();
                if (motionEvent != null) {
                    rawX = motionEvent.getRawX();
                } else {
                    rawX = 0.0f;
                }
                if (Math.abs(rawY2) <= Math.abs(rawX - e2.getRawX()) || Math.abs(rawY2) <= this.a || Math.abs(f2) <= this.b) {
                    return false;
                }
                if (rawY2 > 0.0f) {
                    View view = this.c.bodyTitleView;
                    if (view != null && view.getVisibility() == 0) {
                        this.c.bodyTitleViewExpand();
                    }
                } else {
                    this.c.headerViewCollapse();
                }
                return true;
            }
        });
        this.headerViewHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 644));
        this.bodyTitleViewHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 636));
    }

    public final void setSliceClickLogImpl(C360980Dyn c360980Dyn) {
        this.sliceClickLogImpl = c360980Dyn;
    }

    public void setViewModelFactory(ReflectViewModelFactory reflectViewModelFactory) {
        Intrinsics.checkNotNullParameter(reflectViewModelFactory, "<set-?>");
        this.viewModelFactory = reflectViewModelFactory;
    }

    public final void setYataInstance(YaTaInstance yaTaInstance) {
        Intrinsics.checkNotNullParameter(yaTaInstance, "<set-?>");
        this.yataInstance = yaTaInstance;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("CART_LOAD_AGAIN", true);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        CartTemplateMgr.preload(contextRequireContext);
        CartTemplateMgr.INSTANCE.injectCustomWidget();
        super.onCreate(bundle);
        setStyle(1, com.ss.android.ugc.aweme.R.style.__res_0x7f1202fa);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onCartQuerySuccess(final C361010Dyq cartPrefetchResponse) {
        Intrinsics.checkNotNullParameter(cartPrefetchResponse, "cartPrefetchResponse");
        C360930Dyi c360930Dyi = this.objectContainer;
        if (c360930Dyi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi = null;
        }
        if (c360930Dyi.LIZIZ.LJI.LIZ) {
            C360400Dxr c360400Dxr = C360400Dxr.LIZ;
            C360400Dxr.LJFF(new Runnable() { // from class: com.bytedance.android.shopping.new_cart.container.CartDialogFragment.onCartQuerySuccess.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Choreographer.getInstance().postFrameCallback(new PostFrameTask(new ALambdaS532S0200000_7(CartDialogFragment.this, cartPrefetchResponse, 116)));
                }
            });
        } else {
            doCartQuerySuccess(cartPrefetchResponse);
        }
        EventBusWrapper.removeSticky(cartPrefetchResponse.getClass());
    }

    public final void cacheFirstPaint(final DownLinkDataResponse downLinkDataResponse) {
        if (getContext() != null) {
            FragmentActivity activity = getActivity();
            if (activity != null && activity.isFinishing()) {
                return;
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && activity2.isDestroyed()) {
                return;
            }
            C360930Dyi c360930Dyi = this.objectContainer;
            if (c360930Dyi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                c360930Dyi = null;
            }
            c360930Dyi.LIZIZ.LJI.LIZ = true;
            C360220DxZ.LIZ(getPrefetchSessionId(), "CacheStartRender");
            C360400Dxr c360400Dxr = C360400Dxr.LIZ;
            C360400Dxr.LIZJ(getCartVM(), "onCartCacheSuccess", new Runnable() { // from class: com.bytedance.android.shopping.new_cart.container.CartDialogFragment.cacheFirstPaint.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C360220DxZ.LIZ(this.getPrefetchSessionId(), "CacheRefreshProtocolStart");
                    CartPageCallBackComponent cartPageCallBackComponent = this.getCartPageCallBackComponent();
                    if (cartPageCallBackComponent != null) {
                        cartPageCallBackComponent.LJIJJ("cache", null);
                    }
                    this.getYataInstance().LJIL(downLinkDataResponse.getYataData(), C0E6D.LIZIZ, this.getPerfManager(), downLinkDataResponse.getLogId(), new ALambdaS838S0100000_7(this, 637));
                    C360220DxZ.LIZ(this.getPrefetchSessionId(), "CacheRefreshProtocolEnd");
                }
            }, new Runnable() { // from class: X.0Dyf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C360930Dyi c360930Dyi2 = this.a.objectContainer;
                    if (c360930Dyi2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                        c360930Dyi2 = null;
                    }
                    c360930Dyi2.LIZIZ.LJI.LIZIZ = false;
                }
            });
        }
    }

    @Override // X.InterfaceC337420D4n
    public void onDispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 1 || ev.getAction() == 3) {
            C360930Dyi c360930Dyi = this.objectContainer;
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

    public final void showOrHideLiveWindow(boolean z) {
        FrameLayout frameLayout;
        IVideoFloatWindowAdapter liveWindowService;
        IVideoFloatWindowAdapter liveWindowService2;
        View view = getView();
        if ((view instanceof FrameLayout) && (frameLayout = (FrameLayout) view) != null) {
            if (z) {
                IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                if (iAdapterService != null && (liveWindowService2 = iAdapterService.getLiveWindowService()) != null) {
                    FloatExtra floatExtra = new FloatExtra();
                    floatExtra.setRequestPage("product_cart_page");
                    liveWindowService2.startShowFloat(this, frameLayout, floatExtra);
                    return;
                }
                return;
            }
            IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService2 == null || (liveWindowService = iAdapterService2.getLiveWindowService()) == null) {
                return;
            }
            liveWindowService.stopShowFloat();
        }
    }

    private final void initView(View view) {
        int heightPercent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.fp9);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C0DU9.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, ECAppInfoService.INSTANCE.isDebugOrLocalTest());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.0D5S
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, C0D5S.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(C0D5S c0d5s, View view2) {
                    String simpleName;
                    IDebugShoppingService iDebugShoppingServiceDebugShopping;
                    c0d5s.getClass();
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
                            sb.append(c0d5s.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.con.CartDialogFragment$initView$1$1", "com_bytedance_android_shopping_new_cart_container_CartDialogFragment$initView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            ISubscriber.DefaultImpls.selectSubscribe$default(this, getCartVM(), new MutablePropertyReference1Impl() { // from class: com.bytedance.android.shopping.new_cart.container.CartDialogFragment.initView.2
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Integer.valueOf(((CartState) obj).getFpsValue());
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((CartState) obj).setFpsValue(((Number) obj2).intValue());
                }
            }, null, new ALambdaS583S0200000_7(this, view, 15), 2, null);
        }
        this.bodyRootContainer = (CartRootFrameLayoutContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.c6x);
        if (isHalfPanel()) {
            this.touchOutside = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.v9__res_0x7f0a9185);
            this.cartPlaceholderView = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.c6v);
            this.bodyTitleView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.c6p);
            this.cartHeaderView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.c6u);
            if (ViewCompat.isLaidOut(view) && !view.isLayoutRequested()) {
                CartRootFrameLayoutContainer cartRootFrameLayoutContainer = this.bodyRootContainer;
                if (cartRootFrameLayoutContainer != null) {
                    cartRootFrameLayoutContainer.setTranslationY(getInitialTransY());
                }
            } else {
                view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Dyl
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        view2.removeOnLayoutChangeListener(this);
                        CartDialogFragment cartDialogFragment = this.a;
                        CartRootFrameLayoutContainer cartRootFrameLayoutContainer2 = cartDialogFragment.bodyRootContainer;
                        if (cartRootFrameLayoutContainer2 != null) {
                            cartRootFrameLayoutContainer2.setTranslationY(cartDialogFragment.getInitialTransY());
                        }
                    }
                });
            }
            CartRootFrameLayoutContainer cartRootFrameLayoutContainer2 = this.bodyRootContainer;
            if (cartRootFrameLayoutContainer2 != null) {
                cartRootFrameLayoutContainer2.setBorderRadius(C357840Dtj.LIZIZ(20));
            }
            View view2 = this.cartHeaderView;
            if (view2 != null) {
                view2.setVisibility(4);
            }
            C360930Dyi c360930Dyi = this.objectContainer;
            if (c360930Dyi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                c360930Dyi = null;
            }
            C359780Dwr c359780Dwr = c360930Dyi.LIZIZ;
            CartParams cartParam = getCartParam();
            if (cartParam != null) {
                heightPercent = cartParam.getHeightPercent();
            } else {
                heightPercent = 100;
            }
            c359780Dwr.LJIIJJI = heightPercent;
            initDragView();
        }
    }

    private final boolean queryFirstPaint(C361010Dyq c361010Dyq) {
        C360220DxZ.LIZ(getPrefetchSessionId(), "OnCartQuerySuccess");
        C360930Dyi c360930Dyi = null;
        if (!Intrinsics.areEqual(c361010Dyq.LIZ, getPrefetchSessionId())) {
            CartPageCallBackComponent cartPageCallBackComponent = getCartPageCallBackComponent();
            if (cartPageCallBackComponent != null && cartPageCallBackComponent.LJIIJ) {
                C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCartQuerySuccess ");
                sb.append(c361010Dyq.LIZ);
                sb.append(" not match ");
                sb.append(getPrefetchSessionId());
                String strRelease = StringBuilderCache.release(sb);
                C360930Dyi c360930Dyi2 = this.objectContainer;
                if (c360930Dyi2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                } else {
                    c360930Dyi = c360930Dyi2;
                }
                C360400Dxr.LJIIIIZZ("cart-prefetch-mismatch", strRelease, c360930Dyi.LIZIZ.LJ, MapsKt__MapsKt.emptyMap());
            }
            return false;
        }
        final DownLinkDataResponse downLinkDataResponse = c361010Dyq.LIZIZ;
        C360930Dyi c360930Dyi3 = this.objectContainer;
        if (c360930Dyi3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi3 = null;
        }
        c360930Dyi3.LIZIZ.LJI.LIZ = false;
        C360930Dyi c360930Dyi4 = this.objectContainer;
        if (c360930Dyi4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
        } else {
            c360930Dyi = c360930Dyi4;
        }
        c360930Dyi.LIZIZ.LJI.LIZJ = true;
        C360400Dxr c360400Dxr2 = C360400Dxr.LIZ;
        C360400Dxr.LIZJ(getCartVM(), "onCartQuerySuccess", new Runnable() { // from class: com.bytedance.android.shopping.new_cart.container.CartDialogFragment.queryFirstPaint.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (downLinkDataResponse.isSuccess()) {
                    C360220DxZ.LIZ(this.getPrefetchSessionId(), "RefreshProtocolStart");
                    this.getYataInstance().LJIL(downLinkDataResponse.getYataData(), C0E6D.LIZIZ, this.getPerfManager(), downLinkDataResponse.getLogId(), new ALambdaS838S0100000_7(this, 654));
                    C360220DxZ.LIZ(this.getPrefetchSessionId(), "RefreshProtocolEnd");
                    return;
                }
                C360930Dyi c360930Dyi5 = this.objectContainer;
                if (c360930Dyi5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                    c360930Dyi5 = null;
                }
                c360930Dyi5.LIZIZ.LJI.LIZJ = false;
                CartPageCallBackComponent cartPageCallBackComponent2 = this.getCartPageCallBackComponent();
                if (cartPageCallBackComponent2 == null) {
                    return;
                }
                cartPageCallBackComponent2.LJIJI(false);
            }
        }, new Runnable() { // from class: X.0DyZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C360930Dyi c360930Dyi5 = this.a.objectContainer;
                if (c360930Dyi5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                    c360930Dyi5 = null;
                }
                c360930Dyi5.LIZIZ.LJI.LIZJ = false;
                CartPageCallBackComponent cartPageCallBackComponent2 = this.a.getCartPageCallBackComponent();
                if (cartPageCallBackComponent2 != null) {
                    cartPageCallBackComponent2.LJIJI(false);
                }
            }
        });
        C359990DxC c359990DxCCl1 = getCartVM().cl1();
        if (c359990DxCCl1 != null) {
            c359990DxCCl1.LJIILLIIL(0L, downLinkDataResponse);
        }
        C360220DxZ.LIZ(getPrefetchSessionId(), "OnQueryEnd");
        return true;
    }

    public final void doCartQuerySuccess(C361010Dyq c361010Dyq) {
        CartPageCallBackComponent cartPageCallBackComponent;
        long j;
        if (getContext() != null) {
            FragmentActivity activity = getActivity();
            if (activity != null && activity.isFinishing()) {
                return;
            }
            FragmentActivity activity2 = getActivity();
            if ((activity2 != null && activity2.isDestroyed()) || !queryFirstPaint(c361010Dyq)) {
                return;
            }
            DownLinkDataResponse downLinkDataResponse = c361010Dyq.LIZIZ;
            if (this.send7SMonitor && (cartPageCallBackComponent = getCartPageCallBackComponent()) != null && cartPageCallBackComponent.LJIIJ) {
                C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                CartViewModel cartVM = getCartVM();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("success: ");
                sb.append(downLinkDataResponse.isSuccess());
                String strRelease = StringBuilderCache.release(sb);
                long jCurrentTimeMillis = System.currentTimeMillis();
                CartPageCallBackComponent cartPageCallBackComponent2 = getCartPageCallBackComponent();
                if (cartPageCallBackComponent2 != null) {
                    j = cartPageCallBackComponent2.LJIILL;
                } else {
                    j = 0;
                }
                C360400Dxr.LJI(cartVM, "long first query", strRelease, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page_time", Long.valueOf(jCurrentTimeMillis - j))));
            }
            CartPageCallBackComponent cartPageCallBackComponent3 = getCartPageCallBackComponent();
            if (cartPageCallBackComponent3 == null) {
                return;
            }
            cartPageCallBackComponent3.LJIJ("first_enter", downLinkDataResponse.isSuccess(), downLinkDataResponse);
        }
    }

    public final boolean setHeaderEventListener(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                int rawY = ((int) motionEvent.getRawY()) - this.onDownY;
                if (rawY > ScreenUtils.getScreenHeight(getContext()) / 2) {
                    dismissAllowingStateLoss();
                } else if (rawY > this.moveThreshold) {
                    headerViewCollapse();
                    return true;
                }
            }
            return true;
        }
        this.onDownY = (int) motionEvent.getRawY();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean setBodyTouchEventListener(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            int r1 = r7.getAction()
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L4b
            if (r1 == r3) goto L29
            r0 = 2
            if (r1 == r0) goto L11
            r0 = 3
            if (r1 == r0) goto L29
        L10:
            return r3
        L11:
            int r1 = r5.onDownY
            float r0 = r7.getRawY()
            int r0 = (int) r0
            int r1 = r1 - r0
            float r2 = r5.cartRootCurrentY
            float r0 = (float) r1
            float r2 = r2 - r0
            com.bytedance.android.shopping.new_cart.widgets.CartRootFrameLayoutContainer r1 = r5.bodyRootContainer
            if (r1 == 0) goto L10
            float r0 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r4)
            r1.setTranslationY(r0)
            return r3
        L29:
            com.bytedance.android.shopping.new_cart.widgets.CartRootFrameLayoutContainer r0 = r5.bodyRootContainer
            if (r0 == 0) goto L31
            float r4 = r0.getTranslationY()
        L31:
            float r2 = r5.getInitialTransY()
            int r1 = r5.moveThreshold
            float r0 = (float) r1
            float r0 = r0 + r2
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto L41
            r5.dismissAllowingStateLoss()
            return r3
        L41:
            float r0 = (float) r1
            float r2 = r2 - r0
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 >= 0) goto L10
            r5.bodyTitleViewExpand()
            return r3
        L4b:
            float r0 = r7.getRawY()
            int r0 = (int) r0
            r5.onDownY = r0
            com.bytedance.android.shopping.new_cart.widgets.CartRootFrameLayoutContainer r0 = r5.bodyRootContainer
            if (r0 == 0) goto L5a
            float r4 = r0.getTranslationY()
        L5a:
            r5.cartRootCurrentY = r4
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.new_cart.container.CartDialogFragment.setBodyTouchEventListener(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withState(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, function1);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        LinearLayout linearLayout;
        Window window;
        RecyclerView recyclerViewLJIILL;
        HashMap<String, String> schemaParams;
        CartRootFrameLayoutContainer cartRootFrameLayoutContainer;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C360220DxZ.LIZ(getPrefetchSessionId(), "OnCreate");
        registerComponents();
        CartViewModel cartVM = getCartVM();
        C360930Dyi objectContainer = this.objectContainer;
        if (objectContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            objectContainer = null;
        }
        cartVM.getClass();
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        cartVM.g = objectContainer;
        if ((view instanceof CartRootFrameLayoutContainer) && (cartRootFrameLayoutContainer = (CartRootFrameLayoutContainer) view) != null && !((ArrayList) cartRootFrameLayoutContainer.e).contains(this)) {
            ((ArrayList) cartRootFrameLayoutContainer.e).add(this);
        }
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        CartParams cartParam = getCartParam();
        if (cartParam != null && (schemaParams = cartParam.getSchemaParams()) != null) {
            str = schemaParams.get("source_btm_token");
        } else {
            str = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, "a1.b4001", str);
        this.slcRenderInfo.LIZ(requireContext());
        C360220DxZ.LIZ(getPrefetchSessionId(), "SliceInitEnd");
        BcmSDK.setPageParams(PageFinder.via((Fragment) this), "page_show", new BcmParams());
        AbsPerfMonitor.recodeEnd$default(getPerfManager(), CART_ROUTER_TIMING, 0L, 2, null);
        C360220DxZ.LIZ(getPrefetchSessionId(), "OnQueryStart");
        CartPageCallBackComponent cartPageCallBackComponent = getCartPageCallBackComponent();
        if (cartPageCallBackComponent != null) {
            C360400Dxr.LJFF(new RunnableC358690Dv6(cartPageCallBackComponent, "first_enter", true, null));
        }
        C360220DxZ.LIZ(getPrefetchSessionId(), "InitView");
        initView(view);
        C360930Dyi c360930Dyi = this.objectContainer;
        if (c360930Dyi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi = null;
        }
        c360930Dyi.LIZIZ.LJ = PageFinder.via(BtmSDK.INSTANCE.getPageId(PageFinder.via((Fragment) this)));
        CartViewModel cartVM2 = getCartVM();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        cartVM2.a = new C358740DvB(contextRequireContext);
        doBindManager();
        C360220DxZ.LIZ(getPrefetchSessionId(), "YataInit");
        getPerfManager().initSdkStart();
        C360930Dyi c360930Dyi2 = this.objectContainer;
        if (c360930Dyi2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi2 = null;
        }
        C363330E6e c363330E6eLIZ = YataBuilderManager.LIZ("yata_cart", new CartYataAbilityProvider(c360930Dyi2), this.slcRenderInfo.LIZ, null, AFLambdaS359S0000000_7.get$arr$(233));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.c6u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        C363330E6e.LIZLLL(c363330E6eLIZ, (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        CartBodyComponent bodyComponent = getBodyComponent();
        if (bodyComponent != null && (recyclerViewLJIILL = bodyComponent.LJIILL()) != null) {
            C363330E6e.LIZIZ(c363330E6eLIZ, recyclerViewLJIILL);
        }
        C360110DxO footerComponent = getFooterComponent();
        if (footerComponent == null || (linearLayout = footerComponent.LIZIZ) == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.c6r);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        }
        C363330E6e.LIZJ(c363330E6eLIZ, linearLayout);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.izo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        c363330E6eLIZ.LJI((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.s91);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        c363330E6eLIZ.LJ("pendant_container", (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, null, new C1830000xc3(0));
        LinearLayout linearLayout2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.c6p);
        if (linearLayout2 == null) {
            linearLayout2 = new LinearLayout(getContext());
        }
        c363330E6eLIZ.LJ("body_title", linearLayout2, null, new C1830000xc3(0));
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        c363330E6eLIZ.LIZJ = window;
        setYataInstance(c363330E6eLIZ.LIZ());
        registerComponentsImmediately();
        C359990DxC c359990DxCCl1 = getCartVM().cl1();
        if (c359990DxCCl1 != null) {
            getYataInstance().LJJII(c359990DxCCl1);
        }
        getYataInstance().LJJIFFI(getTriggerInterceptorImpl());
        Lazy lazy = CartSettingUtils.LIZ;
        CartSettingUtils.LIZ(new ALambdaS838S0100000_7(this, 651));
        getPerfManager().initSdkEnd();
        YaTaInstance yataInstance = getYataInstance();
        CartViewModel cartVM3 = getCartVM();
        C360930Dyi c360930Dyi3 = this.objectContainer;
        if (c360930Dyi3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi3 = null;
        }
        yataInstance.LIZIZ(new C358730DvA(c360930Dyi3, cartVM3));
        C360220DxZ.LIZ(getPrefetchSessionId(), "InitSlcRenderContext");
        this.slcRenderContext = (SlcRenderContext) getYataInstance().LJJIIZI(Reflection.getOrCreateKotlinClass(SlcRenderContext.class));
        C360980Dyn c360980Dyn = new C360980Dyn(getCartVM(), this.slcRenderContext);
        this.sliceClickLogImpl = c360980Dyn;
        SlcRenderContext slcRenderContext = c360980Dyn.LIZIZ;
        if (slcRenderContext != null) {
            slcRenderContext.addActionListener(c360980Dyn.LIZJ);
        }
        if (bundle == null || !bundle.getBoolean("CART_LOAD_AGAIN")) {
            startCacheRender();
        }
        C360220DxZ.LIZ(getPrefetchSessionId(), "ViewModelSubscribe");
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getCartVM(), new MutablePropertyReference1Impl() { // from class: com.bytedance.android.shopping.new_cart.container.CartDialogFragment.onViewCreated.5
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((CartState) obj).getHasMore());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((CartState) obj).setHasMore(((Boolean) obj2).booleanValue());
            }
        }, null, new ALambdaS944S0100000_7(this, 111), 2, null);
        C360220DxZ.LIZ(getPrefetchSessionId(), "EventBusRegister");
        EventBusWrapper.register(this);
        if (bundle != null && bundle.getBoolean("CART_LOAD_AGAIN")) {
            C360400Dxr c360400Dxr = C360400Dxr.LIZ;
            C360930Dyi c360930Dyi4 = this.objectContainer;
            if (c360930Dyi4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                c360930Dyi4 = null;
            }
            C360400Dxr.LJIIIIZZ("CART_LOAD_AGAIN", "CartDialogFragment savedInstanceState LoadAgain", c360930Dyi4.LIZIZ.LJ, MapsKt__MapsKt.emptyMap());
            C360930Dyi c360930Dyi5 = this.objectContainer;
            if (c360930Dyi5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                c360930Dyi5 = null;
            }
            c360930Dyi5.LIZIZ.LJIIIIZZ = true;
            getCartVM().bl1("first_enter", null, true);
        }
        C360400Dxr c360400Dxr2 = C360400Dxr.LIZ;
        C360400Dxr.LJ(7000L, new Runnable() { // from class: X.0DyR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Boolean boolValueOf;
                CartPageCallBackComponent cartPageCallBackComponent2 = this.a.getCartPageCallBackComponent();
                C360930Dyi c360930Dyi6 = null;
                if (cartPageCallBackComponent2 != null) {
                    boolValueOf = Boolean.valueOf(cartPageCallBackComponent2.LJIIJ);
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    C360400Dxr c360400Dxr3 = C360400Dxr.LIZ;
                    C360930Dyi c360930Dyi7 = this.a.objectContainer;
                    if (c360930Dyi7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                    } else {
                        c360930Dyi6 = c360930Dyi7;
                    }
                    C360400Dxr.LJIIIIZZ("WHITE_SCREEN_7S", "CartDialogFragment WHITE_SCREEN 7S", c360930Dyi6.LIZIZ.LJ, MapsKt__MapsKt.emptyMap());
                    this.a.send7SMonitor = true;
                }
            }
        });
        C360220DxZ.LIZ(getPrefetchSessionId(), "OnCreateEnd");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, function2);
    }

    private final void handleAnimationEventChain(final C0E6Y c0e6y, final Map<String, ? extends Object> map, final String str) {
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        C360400Dxr.LIZJ(getCartVM(), str, new Runnable() { // from class: X.0DuX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C360930Dyi c360930Dyi = this.a.objectContainer;
                if (c360930Dyi == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                    c360930Dyi = null;
                }
                YaTaInstance yaTaInstanceInvoke = c360930Dyi.LIZIZ.LIZ.invoke();
                yaTaInstanceInvoke.LJIIJJI().LJII(C0E62.LIZIZ.LIZ(yaTaInstanceInvoke, null, c0e6y.LJIJJ(), "controlChildTopBarVisibility", map, str));
            }
        }, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate;
        Window window;
        Window window2;
        Window window3;
        Window window4;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window5;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        WindowManager.LayoutParams attributes = null;
        try {
            if (isHalfPanel()) {
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                viewInflate = PluginResourcesKt.inflate(contextRequireContext, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0d5a, viewGroup, false);
            } else {
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                viewInflate = PluginResourcesKt.inflate(contextRequireContext2, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d26f8, viewGroup, false);
            }
        } catch (InflateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.con.car29", "ocv", "android/view/InflateException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            viewInflate = null;
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window5 = dialog.getWindow()) != null) {
            window5.setBackgroundDrawableResource(com.ss.android.ugc.aweme.R.color.__res_0x7f060803);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window4 = dialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window4)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window3 = dialog3.getWindow()) != null) {
            attributes = window3.getAttributes();
        }
        if (attributes != null) {
            attributes.width = -1;
        }
        if (attributes != null) {
            attributes.height = -1;
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null && (window2 = dialog4.getWindow()) != null) {
            window2.setAttributes(attributes);
        }
        Dialog dialog5 = getDialog();
        if (dialog5 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog5, this);
        }
        Dialog dialog6 = getDialog();
        if (dialog6 != null) {
            dialog6.setOnShowListener(this);
        }
        Dialog dialog7 = getDialog();
        if (dialog7 != null) {
            dialog7.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0Dyd
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    C361060Dyv cartPopLayerComponent;
                    FrameLayout frameLayout;
                    PopupLayer popupLayerLJIIL;
                    if (i != 4 || keyEvent.getAction() != 1) {
                        return false;
                    }
                    if (this.a.isHalfPanel() && (cartPopLayerComponent = this.a.getCartPopLayerComponent()) != null && (frameLayout = cartPopLayerComponent.LIZIZ) != null && frameLayout.getVisibility() == 0) {
                        C361060Dyv cartPopLayerComponent2 = this.a.getCartPopLayerComponent();
                        if (cartPopLayerComponent2 != null && (popupLayerLJIIL = cartPopLayerComponent2.LJIIL()) != null) {
                            popupLayerLJIIL.dismiss(null);
                        }
                        C361060Dyv cartPopLayerComponent3 = this.a.getCartPopLayerComponent();
                        if (cartPopLayerComponent3 != null) {
                            cartPopLayerComponent3.LJIILIIL();
                        }
                        return true;
                    }
                    return this.a.onBackClickListener.invoke().booleanValue();
                }
            });
        }
        setStatusBarTransparent();
        Dialog dialog8 = getDialog();
        if (dialog8 != null && (window = dialog8.getWindow()) != null) {
            C2186791AbS.LIZ(window, true);
        }
        return viewInflate;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return JediView.DefaultImpls.asyncSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
