package com.bytedance.bdp.app.interactgame.biz.render;

import X.C485010ItM;
import X.C485060ItR;
import android.app.Activity;
import android.view.Surface;
import android.view.ViewGroup;
import android.view.Window;
import com.bytedance.bdp.app.interactgame.biz.debug.InteractVConsoleService;
import com.bytedance.bdp.app.interactgame.biz.ime.KeyboardDialog;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.app.interactgame.biz.ui.button.NativeViewManager;
import com.bytedance.bdp.app.interactgame.biz.ui.container.InnerInteractAppView;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractViewServiceImpl extends InteractViewService {
    public static final C485010ItM Companion = new Object() { // from class: X.0ItM
    };
    public BdpAppContainer a;
    public boolean b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public void preload() {
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public BdpAppContainer getAppContainer() {
        return this.a;
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public boolean hasBoundContainer() {
        return this.b;
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public InteractGameView getGameView() {
        return LIZ();
    }

    public final InteractGameView LIZ() {
        return (InteractGameView) this.c.getValue();
    }

    public final void dispatchFirstPaint() {
        ((InteractLaunchSchedulerService) getAppContext().getService(InteractLaunchSchedulerService.class)).onGameFirstPaint();
    }

    public final void dispatchFlowViewFirstPaint() {
        ((InteractLaunchSchedulerService) getAppContext().getService(InteractLaunchSchedulerService.class)).onGameFloatViewFirstPaint();
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public ViewGroup getContainerView() {
        BdpAppContainer bdpAppContainer = this.a;
        if (bdpAppContainer != null) {
            return bdpAppContainer.getAppRootView();
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public ViewGroup getFloatContainerView() {
        BdpAppContainer bdpAppContainer = this.a;
        if (bdpAppContainer != null) {
            return bdpAppContainer.getAppFloatView();
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public InnerInteractAppView getInnerInteractAppView() {
        return (InnerInteractAppView) this.e.getValue();
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public KeyboardDialog getKeyboardDialog() {
        return LIZ().getKeyboardDialog();
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public int getKeyboardStyle() {
        BdpAppContainer bdpAppContainer = this.a;
        if (bdpAppContainer != null) {
            return bdpAppContainer.getKeyboardStyle();
        }
        return 0;
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public String getSonicViewIdOrNull() {
        return LIZ().getSonicViewIdOrNull();
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public Window getWindow() {
        BdpAppContainer bdpAppContainer = this.a;
        if (bdpAppContainer != null) {
            return bdpAppContainer.getWindow();
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public boolean hasSubView() {
        BdpAppContainer bdpAppContainer = this.a;
        if (bdpAppContainer != null && bdpAppContainer.getAppFloatView() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public boolean useFixSizeFloatView() {
        BdpAppContainer bdpAppContainer = this.a;
        if (bdpAppContainer != null) {
            return bdpAppContainer.isUseFixSizeFloatView();
        }
        return false;
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public boolean useFixSizeRootView() {
        BdpAppContainer bdpAppContainer = this.a;
        if (bdpAppContainer != null) {
            return bdpAppContainer.isUseFixSizeRootView();
        }
        return false;
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public Activity getCurrentActivity() {
        ViewGroup appRootView;
        Activity activity;
        BdpAppContainer bdpAppContainer = this.a;
        if (bdpAppContainer != null && (appRootView = bdpAppContainer.getAppRootView()) != null && (activity = UIUtils.getActivity(appRootView)) != null) {
            return activity;
        }
        BdpAppContainer bdpAppContainer2 = this.a;
        if (bdpAppContainer2 != null) {
            return bdpAppContainer2.getActivity();
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public String getFloatSonicViewIdOrNull() {
        InteractGameView interactGameView;
        if (hasSubView() && (interactGameView = (InteractGameView) this.d.getValue()) != null) {
            return interactGameView.getSonicViewIdOrNull();
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public Chain<String> getSonicViewIdSafety() {
        BdpLogger.i("InteractViewServiceImpl", "getSonicViewIdSafety");
        return LIZ().getSonicViewId();
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public void initNativeViewLayout() {
        InteractGameView interactGameViewLIZ = LIZ();
        UIUtils.removeParentView(interactGameViewLIZ.d);
        interactGameViewLIZ.addView(interactGameViewLIZ.d);
        ((NativeViewManager) interactGameViewLIZ.a.getService(NativeViewManager.class)).setParentLayout(interactGameViewLIZ.d);
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public void startViewLaunch() {
        BdpAppContainer bdpAppContainer = this.a;
        if (bdpAppContainer != null) {
            InteractGameView interactGameViewLIZ = LIZ();
            UIUtils.removeParentView(interactGameViewLIZ);
            bdpAppContainer.setBdpAppView(interactGameViewLIZ, true);
            InteractGameView interactGameView = (InteractGameView) this.d.getValue();
            UIUtils.removeParentView(interactGameView);
            bdpAppContainer.setFloatBdpAppView(interactGameView, true);
        }
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public int getFloatViewHeight() {
        ViewGroup appFloatView;
        if (!hasSubView()) {
            return 0;
        }
        BdpAppContainer bdpAppContainer = this.a;
        if (bdpAppContainer != null && bdpAppContainer.isUseFixSizeFloatView()) {
            BdpAppContainer bdpAppContainer2 = this.a;
            if (bdpAppContainer2 == null) {
                return 0;
            }
            return bdpAppContainer2.getFloatViewHeight();
        }
        BdpAppContainer bdpAppContainer3 = this.a;
        if (bdpAppContainer3 == null || (appFloatView = bdpAppContainer3.getAppFloatView()) == null) {
            return 0;
        }
        return appFloatView.getMeasuredHeight();
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public int getFloatViewWidth() {
        ViewGroup appFloatView;
        if (!hasSubView()) {
            return 0;
        }
        BdpAppContainer bdpAppContainer = this.a;
        if (bdpAppContainer != null && bdpAppContainer.isUseFixSizeFloatView()) {
            BdpAppContainer bdpAppContainer2 = this.a;
            if (bdpAppContainer2 == null) {
                return 0;
            }
            return bdpAppContainer2.getFloatViewWidth();
        }
        BdpAppContainer bdpAppContainer3 = this.a;
        if (bdpAppContainer3 == null || (appFloatView = bdpAppContainer3.getAppFloatView()) == null) {
            return 0;
        }
        return appFloatView.getMeasuredWidth();
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public int getViewHeight() {
        ViewGroup appRootView;
        BdpAppContainer bdpAppContainer = this.a;
        if (bdpAppContainer != null && bdpAppContainer.isUseFixSizeRootView()) {
            BdpAppContainer bdpAppContainer2 = this.a;
            if (bdpAppContainer2 == null) {
                return 0;
            }
            return bdpAppContainer2.getRootViewHeight();
        }
        BdpAppContainer bdpAppContainer3 = this.a;
        if (bdpAppContainer3 == null || (appRootView = bdpAppContainer3.getAppRootView()) == null) {
            return 0;
        }
        return appRootView.getMeasuredHeight();
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public int getViewWidth() {
        ViewGroup appRootView;
        BdpAppContainer bdpAppContainer = this.a;
        if (bdpAppContainer != null && bdpAppContainer.isUseFixSizeRootView()) {
            BdpAppContainer bdpAppContainer2 = this.a;
            if (bdpAppContainer2 == null) {
                return 0;
            }
            return bdpAppContainer2.getRootViewWidth();
        }
        BdpAppContainer bdpAppContainer3 = this.a;
        if (bdpAppContainer3 == null || (appRootView = bdpAppContainer3.getAppRootView()) == null) {
            return 0;
        }
        return appRootView.getMeasuredWidth();
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public void initVConsoleView() {
        InteractGameView interactGameViewLIZ = LIZ();
        if (((SwitchManager) interactGameViewLIZ.a.getService(SwitchManager.class)).isVConsoleSwitchOn()) {
            ((InteractVConsoleService) interactGameViewLIZ.a.getService(InteractVConsoleService.class)).initVConsole(interactGameViewLIZ);
        }
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public Chain<String> getFloatSonicViewIdSafety() {
        Chain<String> sonicViewId;
        if (hasSubView()) {
            BdpLogger.i("InteractViewServiceImpl", "getFloatSonicViewIdSafety");
            InteractGameView interactGameView = (InteractGameView) this.d.getValue();
            if (interactGameView == null || (sonicViewId = interactGameView.getSonicViewId()) == null) {
                return Chain.Companion.create().map((AnonymousClass1) new Function2<Flow, Object, String>() { // from class: com.bytedance.bdp.app.interactgame.biz.render.InteractViewServiceImpl.getFloatSonicViewIdSafety.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ String invoke(Flow flow, Object obj) {
                        Flow map = flow;
                        Intrinsics.checkNotNullParameter(map, "$this$map");
                        return "0";
                    }
                });
            }
            return sonicViewId;
        }
        return Chain.Companion.create().map((AnonymousClass2) new Function2<Flow, Object, String>() { // from class: com.bytedance.bdp.app.interactgame.biz.render.InteractViewServiceImpl.getFloatSonicViewIdSafety.2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ String invoke(Flow flow, Object obj) {
                Flow map = flow;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                return "0";
            }
        });
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public void setCastPreferredFPS(int i) {
        LIZ().setCastPreferredFPS(i);
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public void bindAppContainer(BdpAppContainer bdpAppContainer) {
        Intrinsics.checkNotNullParameter(bdpAppContainer, "bdpAppContainer");
        this.b = true;
        this.a = bdpAppContainer;
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public void bindSurface(Surface surface) {
        LIZ().c.setOnFrameSurface(surface);
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.render.InteractViewService
    public void unbindAppContainer(int i) {
        BdpAppContainer bdpAppContainer = this.a;
        if (bdpAppContainer instanceof C485060ItR) {
            Intrinsics.checkNotNull(bdpAppContainer, "null cannot be cast to non-null type com.bytedance.bdp.app.interactgame.biz.ui.container.InnerInteractAppContainer");
            ((C485060ItR) bdpAppContainer).LIZ(i);
        } else if (bdpAppContainer != null) {
            bdpAppContainer.destroy();
        }
        this.a = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractViewServiceImpl(InteractGameContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(appContext, this, 6));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(this, appContext, 5));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 15));
    }
}
