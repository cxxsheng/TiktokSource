package com.bytedance.android.shopping.new_cart.components;

import X.AbstractC360950Dyk;
import X.C0DU9;
import X.C0E6Y;
import X.C358600Dux;
import X.C360400Dxr;
import X.C360930Dyi;
import Y.ACListenerS20S0200000_7;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.new_cart.components.CartLoadingComponent;
import com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent;
import com.bytedance.android.shopping.new_cart.container.NewCartActivity;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.shopping.new_cart.widgets.ECCartLoadingView;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.base.utils.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CartLoadingComponent extends AbstractC360950Dyk {
    public final C360930Dyi LIZIZ;
    public final ECCartLoadingView LIZJ;
    public View LIZLLL;
    public View LJ;
    public View LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final CartViewModel LJIIIIZZ;
    public boolean LJIIIZ;
    public final AtomicLong LJIIJ;
    public List<String> LJIIJJI;
    public String LJIIL;
    public final Lazy LJIILIIL;

    @Override // X.AbstractC360950Dyk
    public final void LJI() {
        Fragment fragment;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        Fragment fragment2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2;
        Fragment fragment3;
        View view3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ECCartLoadingView eCCartLoadingView = this.LIZJ;
        if (eCCartLoadingView != null) {
            eCCartLoadingView.setCartObjectContainer(this.LIZIZ);
        }
        ECCartLoadingView eCCartLoadingView2 = this.LIZJ;
        if (eCCartLoadingView2 != null) {
            StatusBarUtils statusBarUtils = StatusBarUtils.INSTANCE;
            Context context = eCCartLoadingView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            eCCartLoadingView2.getRlBar().setPadding(0, statusBarUtils.getStatusBarHeight(context), 0, 0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(eCCartLoadingView2.getRlBar(), R.id.iv_back);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                C0DU9.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, eCCartLoadingView2.getCartObjectContainer().LIZIZ.LJFF);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS20S0200000_7(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, eCCartLoadingView2, 34));
            }
            eCCartLoadingView2.requestLayout();
        }
        ECCartLoadingView eCCartLoadingView3 = this.LIZJ;
        if (eCCartLoadingView3 != null) {
            eCCartLoadingView3.setNeedHint(true);
        }
        ECCartLoadingView eCCartLoadingView4 = this.LIZJ;
        if (eCCartLoadingView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCCartLoadingView4, new ACListenerS41S0100000_3(this, 249));
        }
        NewCartActivity newCartActivity = this.LIZ.LJFF;
        View view4 = null;
        if ((newCartActivity != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = newCartActivity.findViewById(R.id.hac)) != null) || ((fragment = this.LIZ.LIZJ) != null && (view = fragment.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hac)) != null)) {
            final String str = "left";
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener(this, str) { // from class: X.06Un
                public final String a;
                public final /* synthetic */ CartLoadingComponent b;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    ViewEventTracker.onViewClick(view5);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view5);
                    } else {
                        OperateMonitor.onClick(view5, ViewOnClickListenerC1658206Un.class.getName());
                        LIZ(this, view5);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(str, "type");
                    this.b = this;
                    this.a = str;
                }

                public static void LIZ(ViewOnClickListenerC1658206Un viewOnClickListenerC1658206Un, View view5) {
                    String str2;
                    AtomicLong atomicLong;
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("type", viewOnClickListenerC1658206Un.a);
                    CartPageCallBackComponent cartPageCallBackComponent = (CartPageCallBackComponent) viewOnClickListenerC1658206Un.b.LJIILIIL.getValue();
                    String simpleName = null;
                    if (cartPageCallBackComponent != null) {
                        str2 = cartPageCallBackComponent.LJIIL;
                    } else {
                        str2 = null;
                    }
                    pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, str2);
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    CartPageCallBackComponent cartPageCallBackComponent2 = (CartPageCallBackComponent) viewOnClickListenerC1658206Un.b.LJIILIIL.getValue();
                    if (cartPageCallBackComponent2 == null || (atomicLong = cartPageCallBackComponent2.LJIIIZ) == null) {
                        atomicLong = new AtomicLong(-1L);
                    }
                    if (atomicLong.get() != -1) {
                        mapMutableMapOf.put("duration", String.valueOf(System.currentTimeMillis() - atomicLong.get()));
                    }
                    viewOnClickListenerC1658206Un.b.LJIIIIZZ.Zk1("yata_cart_click_placeholder", null, mapMutableMapOf);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1658206Un.toString());
                            sb.append(',');
                            if (view5 != null) {
                                simpleName = view5.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.com7.CartLoadingComponent$PlaceHolderClickListener", "com_bytedance_android_shopping_new_cart_components_CartLoadingComponent$PlaceHolderClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        NewCartActivity newCartActivity2 = this.LIZ.LJFF;
        if ((newCartActivity2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = newCartActivity2.findViewById(R.id.haa)) != null) || ((fragment2 = this.LIZ.LIZJ) != null && (view2 = fragment2.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.haa)) != null)) {
            final String str2 = "bottom";
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener(this, str2) { // from class: X.06Un
                public final String a;
                public final /* synthetic */ CartLoadingComponent b;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    ViewEventTracker.onViewClick(view5);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view5);
                    } else {
                        OperateMonitor.onClick(view5, ViewOnClickListenerC1658206Un.class.getName());
                        LIZ(this, view5);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(str2, "type");
                    this.b = this;
                    this.a = str2;
                }

                public static void LIZ(ViewOnClickListenerC1658206Un viewOnClickListenerC1658206Un, View view5) {
                    String str22;
                    AtomicLong atomicLong;
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("type", viewOnClickListenerC1658206Un.a);
                    CartPageCallBackComponent cartPageCallBackComponent = (CartPageCallBackComponent) viewOnClickListenerC1658206Un.b.LJIILIIL.getValue();
                    String simpleName = null;
                    if (cartPageCallBackComponent != null) {
                        str22 = cartPageCallBackComponent.LJIIL;
                    } else {
                        str22 = null;
                    }
                    pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, str22);
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    CartPageCallBackComponent cartPageCallBackComponent2 = (CartPageCallBackComponent) viewOnClickListenerC1658206Un.b.LJIILIIL.getValue();
                    if (cartPageCallBackComponent2 == null || (atomicLong = cartPageCallBackComponent2.LJIIIZ) == null) {
                        atomicLong = new AtomicLong(-1L);
                    }
                    if (atomicLong.get() != -1) {
                        mapMutableMapOf.put("duration", String.valueOf(System.currentTimeMillis() - atomicLong.get()));
                    }
                    viewOnClickListenerC1658206Un.b.LJIIIIZZ.Zk1("yata_cart_click_placeholder", null, mapMutableMapOf);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1658206Un.toString());
                            sb.append(',');
                            if (view5 != null) {
                                simpleName = view5.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.com7.CartLoadingComponent$PlaceHolderClickListener", "com_bytedance_android_shopping_new_cart_components_CartLoadingComponent$PlaceHolderClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        NewCartActivity newCartActivity3 = this.LIZ.LJFF;
        if ((newCartActivity3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = newCartActivity3.findViewById(R.id.hab)) != null) || ((fragment3 = this.LIZ.LIZJ) != null && (view3 = fragment3.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.hab)) != null)) {
            final String str3 = "top";
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener(this, str3) { // from class: X.06Un
                public final String a;
                public final /* synthetic */ CartLoadingComponent b;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    ViewEventTracker.onViewClick(view5);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view5);
                    } else {
                        OperateMonitor.onClick(view5, ViewOnClickListenerC1658206Un.class.getName());
                        LIZ(this, view5);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(str3, "type");
                    this.b = this;
                    this.a = str3;
                }

                public static void LIZ(ViewOnClickListenerC1658206Un viewOnClickListenerC1658206Un, View view5) {
                    String str22;
                    AtomicLong atomicLong;
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("type", viewOnClickListenerC1658206Un.a);
                    CartPageCallBackComponent cartPageCallBackComponent = (CartPageCallBackComponent) viewOnClickListenerC1658206Un.b.LJIILIIL.getValue();
                    String simpleName = null;
                    if (cartPageCallBackComponent != null) {
                        str22 = cartPageCallBackComponent.LJIIL;
                    } else {
                        str22 = null;
                    }
                    pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, str22);
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    CartPageCallBackComponent cartPageCallBackComponent2 = (CartPageCallBackComponent) viewOnClickListenerC1658206Un.b.LJIILIIL.getValue();
                    if (cartPageCallBackComponent2 == null || (atomicLong = cartPageCallBackComponent2.LJIIIZ) == null) {
                        atomicLong = new AtomicLong(-1L);
                    }
                    if (atomicLong.get() != -1) {
                        mapMutableMapOf.put("duration", String.valueOf(System.currentTimeMillis() - atomicLong.get()));
                    }
                    viewOnClickListenerC1658206Un.b.LJIIIIZZ.Zk1("yata_cart_click_placeholder", null, mapMutableMapOf);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1658206Un.toString());
                            sb.append(',');
                            if (view5 != null) {
                                simpleName = view5.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.com7.CartLoadingComponent$PlaceHolderClickListener", "com_bytedance_android_shopping_new_cart_components_CartLoadingComponent$PlaceHolderClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            view4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        }
        this.LJFF = view4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartLoadingComponent(C360930Dyi objectContainer, ECCartLoadingView eCCartLoadingView) {
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZIZ = objectContainer;
        this.LIZJ = eCCartLoadingView;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 622));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 620));
        this.LJIIIIZZ = this.LIZ.LIZ;
        this.LJIIJ = new AtomicLong(-1L);
        this.LJIIJJI = new ArrayList();
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 621));
    }

    public static void LJIIL(CartLoadingComponent cartLoadingComponent, String scene, boolean z, C358600Dux c358600Dux, boolean z2, boolean z3, boolean z4, int i) {
        String str;
        String strLJIJ;
        String str2;
        String strLJIJ2;
        String str3;
        C0E6Y c0e6y;
        C0E6Y c0e6y2;
        if ((i & 8) != 0) {
            z2 = false;
        }
        if ((i & 16) != 0) {
            z3 = false;
        }
        if ((i & 32) != 0) {
            z4 = false;
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (z2) {
            cartLoadingComponent.LJIIIZ = true;
            ECCartLoadingView eCCartLoadingView = cartLoadingComponent.LIZJ;
            if (eCCartLoadingView != null) {
                eCCartLoadingView.setNeedHint(z);
            }
            final ECCartLoadingView eCCartLoadingView2 = cartLoadingComponent.LIZJ;
            if (eCCartLoadingView2 != null) {
                C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                C360400Dxr.LJFF(new Runnable() { // from class: X.0Duu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        eCCartLoadingView2.setVisibility(0);
                        if (eCCartLoadingView2.d.get()) {
                            eCCartLoadingView2.getSloganAnimationView().startAnimate();
                            ExtensionsKt.visible(eCCartLoadingView2.getSloganAnimationView());
                            eCCartLoadingView2.getBallAnimationView().stopAnimate();
                            ExtensionsKt.gone(eCCartLoadingView2.getBallAnimationView());
                            eCCartLoadingView2.getRlBar().setVisibility(0);
                            return;
                        }
                        eCCartLoadingView2.getSloganAnimationView().stopAnimate();
                        ExtensionsKt.gone(eCCartLoadingView2.getSloganAnimationView());
                        eCCartLoadingView2.getBallAnimationView().startAnimate();
                        ExtensionsKt.visible(eCCartLoadingView2.getBallAnimationView());
                        eCCartLoadingView2.getRlBar().setVisibility(8);
                    }
                });
            }
        }
        if (z3) {
            for (View view : (List) cartLoadingComponent.LJI.getValue()) {
                if (view != null) {
                    view.setVisibility(0);
                }
            }
        }
        if (z4) {
            for (View view2 : (List) cartLoadingComponent.LJII.getValue()) {
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
        }
        cartLoadingComponent.LJIIL = scene;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("state", "start");
        pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, scene);
        String str4 = null;
        if (c358600Dux != null) {
            str = c358600Dux.LIZIZ;
        } else {
            str = null;
        }
        pairArr[2] = TuplesKt.to("trigger", str);
        if (c358600Dux != null && (c0e6y2 = c358600Dux.LIZ) != null) {
            strLJIJ = c0e6y2.LJIJ();
        } else {
            strLJIJ = null;
        }
        pairArr[3] = TuplesKt.to("node_name", strLJIJ);
        if (c358600Dux != null) {
            str2 = c358600Dux.LIZJ;
        } else {
            str2 = null;
        }
        pairArr[4] = TuplesKt.to("operator_type", str2);
        cartLoadingComponent.LJIIIIZZ.Zk1("yata_cart_loading_state", null, MapsKt__MapsKt.mutableMapOf(pairArr));
        cartLoadingComponent.LJIIJ.compareAndSet(-1L, System.currentTimeMillis());
        List<String> list = cartLoadingComponent.LJIIJJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene);
        sb.append('_');
        if (c358600Dux != null && (c0e6y = c358600Dux.LIZ) != null) {
            strLJIJ2 = c0e6y.LJIJ();
        } else {
            strLJIJ2 = null;
        }
        sb.append(strLJIJ2);
        sb.append('_');
        if (c358600Dux != null) {
            str3 = c358600Dux.LIZIZ;
        } else {
            str3 = null;
        }
        sb.append(str3);
        sb.append('_');
        if (c358600Dux != null) {
            str4 = c358600Dux.LIZJ;
        }
        sb.append(str4);
        ((ArrayList) list).add(StringBuilderCache.release(sb));
    }
}
