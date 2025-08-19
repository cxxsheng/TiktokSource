package com.bytedance.android.shopping.fullscreen;

import X.C0DMZ;
import X.C0XNL;
import Y.AObjectS147S0100000_7;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.host.api.user.IECHostUserService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.ICommerceInteractiveListener;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.ProductCardAbilityAddCart;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.ProductCardAbilityBar;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.ProductCardAbilityBuy;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.ProductCardAbilityBuyAndCart;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry.ProductCardAbilityCollect;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry.ProductCardAbilityComment;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry.ProductCardAbilityShare;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry.ProductCardAbilityShop;
import com.bytedance.android.shopping.model.CommerceInteractiveLogData;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CommerceInteractiveHandler implements View.OnClickListener {
    public final Activity a;
    public final Fragment b;
    public ProductCardAbilityBar c;
    public View d;
    public final C0DMZ e;
    public ICommerceInteractiveListener f;
    public FeedCardProduct g;
    public CommerceInteractiveLogData h;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, CommerceInteractiveHandler.class.getName());
            LIZIZ(this, view);
        }
    }

    public final void LIZ(Function0<Unit> function0) {
        String enterFrom;
        String enterMethod;
        ECServiceManager eCServiceManager = ECServiceManager.INSTANCE;
        if (((IECHostService) eCServiceManager.getService(IECHostService.class)).getIECHostUserService().isLogin()) {
            function0.invoke();
            return;
        }
        IECHostUserService iECHostUserService = ((IECHostService) eCServiceManager.getService(IECHostService.class)).getIECHostUserService();
        Activity activity = this.a;
        CommerceInteractiveLogData commerceInteractiveLogData = this.h;
        if (commerceInteractiveLogData == null || (enterFrom = commerceInteractiveLogData.getEnterFrom()) == null) {
            enterFrom = "";
        }
        CommerceInteractiveLogData commerceInteractiveLogData2 = this.h;
        if (commerceInteractiveLogData2 == null || (enterMethod = commerceInteractiveLogData2.getEnterMethod()) == null) {
            enterMethod = "";
        }
        iECHostUserService.showLogin(activity, enterFrom, enterMethod, new ALambdaS838S0100000_7((Function0) function0, 585), AFLambdaS303S0000000_7.get$arr$(398));
    }

    public CommerceInteractiveHandler(Activity activity, Fragment fragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = activity;
        this.b = fragment;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity activity2 = (FragmentActivity) activity;
        Intrinsics.checkNotNullParameter(activity2, "activity");
        C0DMZ c0dmz = (C0DMZ) ViewModelProviders.of(activity2).get(C0DMZ.class);
        this.e = c0dmz;
        c0dmz.c.observe(fragment.getViewLifecycleOwner(), new AObjectS147S0100000_7(this, 110));
        c0dmz.b.observe(fragment.getViewLifecycleOwner(), new AObjectS147S0100000_7(this, 111));
    }

    public static void LIZIZ(CommerceInteractiveHandler commerceInteractiveHandler, View view) {
        ProductCardAbilityShop abilityShop;
        ProductCardAbilityShare abilityShare;
        ProductCardAbilityComment abilityComment;
        ProductCardAbilityCollect abilityCollect;
        ProductCardAbilityBuy abilityBuy;
        ProductCardAbilityAddCart abilityAddCart;
        ProductCardAbilityBuyAndCart abilityBuyAndCart;
        ProductCardAbilityBuyAndCart abilityBuyAndCart2;
        String simpleName = null;
        if (view == null) {
            commerceInteractiveHandler.getClass();
        } else {
            ProductCardAbilityBar productCardAbilityBar = commerceInteractiveHandler.c;
            if (productCardAbilityBar != null) {
                abilityShop = productCardAbilityBar.getAbilityShop();
            } else {
                abilityShop = null;
            }
            if (Intrinsics.areEqual(view, abilityShop)) {
                commerceInteractiveHandler.LIZ(new ALambdaS838S0100000_7(commerceInteractiveHandler, 587));
            } else {
                ProductCardAbilityBar productCardAbilityBar2 = commerceInteractiveHandler.c;
                if (productCardAbilityBar2 != null) {
                    abilityShare = productCardAbilityBar2.getAbilityShare();
                } else {
                    abilityShare = null;
                }
                if (Intrinsics.areEqual(view, abilityShare)) {
                    commerceInteractiveHandler.LIZ(new ALambdaS838S0100000_7(commerceInteractiveHandler, 588));
                } else {
                    ProductCardAbilityBar productCardAbilityBar3 = commerceInteractiveHandler.c;
                    if (productCardAbilityBar3 != null) {
                        abilityComment = productCardAbilityBar3.getAbilityComment();
                    } else {
                        abilityComment = null;
                    }
                    if (Intrinsics.areEqual(view, abilityComment)) {
                        commerceInteractiveHandler.LIZ(new ALambdaS838S0100000_7(commerceInteractiveHandler, 589));
                    } else {
                        ProductCardAbilityBar productCardAbilityBar4 = commerceInteractiveHandler.c;
                        if (productCardAbilityBar4 != null) {
                            abilityCollect = productCardAbilityBar4.getAbilityCollect();
                        } else {
                            abilityCollect = null;
                        }
                        if (Intrinsics.areEqual(view, abilityCollect)) {
                            commerceInteractiveHandler.LIZ(new ALambdaS838S0100000_7(commerceInteractiveHandler, 590));
                        } else {
                            ProductCardAbilityBar productCardAbilityBar5 = commerceInteractiveHandler.c;
                            if (productCardAbilityBar5 != null && (abilityBuyAndCart2 = productCardAbilityBar5.getAbilityBuyAndCart()) != null) {
                                abilityBuy = abilityBuyAndCart2.getAbilityBuy();
                            } else {
                                abilityBuy = null;
                            }
                            if (Intrinsics.areEqual(view, abilityBuy)) {
                                commerceInteractiveHandler.LIZ(new ALambdaS838S0100000_7(commerceInteractiveHandler, 591));
                            } else {
                                ProductCardAbilityBar productCardAbilityBar6 = commerceInteractiveHandler.c;
                                if (productCardAbilityBar6 != null && (abilityBuyAndCart = productCardAbilityBar6.getAbilityBuyAndCart()) != null) {
                                    abilityAddCart = abilityBuyAndCart.getAbilityAddCart();
                                } else {
                                    abilityAddCart = null;
                                }
                                if (Intrinsics.areEqual(view, abilityAddCart)) {
                                    commerceInteractiveHandler.LIZ(new ALambdaS838S0100000_7(commerceInteractiveHandler, 592));
                                } else if (Intrinsics.areEqual(view, commerceInteractiveHandler.d)) {
                                    commerceInteractiveHandler.LIZ(new ALambdaS838S0100000_7(commerceInteractiveHandler, 593));
                                }
                            }
                        }
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(commerceInteractiveHandler.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ful5.CommerceInteractiveHandler", "com_bytedance_android_shopping_fullscreen_CommerceInteractiveHandler_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
