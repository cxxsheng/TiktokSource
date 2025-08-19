package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home;

import X.C1366520lYV;
import X.C1B7M;
import X.C2324231Fre;
import X.C2324421Frx;
import X.C2325101Ft3;
import X.C2325111Ft4;
import X.C2325121Ft5;
import X.C2325231FtG;
import X.C2325331FtQ;
import X.C2325861FuH;
import X.C374220Ef3;
import X.InterfaceC2324001FrH;
import X.InterfaceC2325171FtA;
import X.InterfaceC2325201FtD;
import X.InterfaceC2325401FtX;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS61S0200000_50;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleClickEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget.ECSmartImageView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes47.dex */
public final class HomeController {
    public final Context LIZ;
    public final Fragment LIZIZ;
    public final Keva LIZJ;
    public final ShoppingGuideViewModel LIZLLL;
    public final InterfaceC2325401FtX LJ;
    public final InterfaceC2325171FtA LJFF;
    public final C2325121Ft5 LJI;
    public final InterfaceC2325201FtD LJII;
    public final HistoryMsgAIMiddleware LJIIIIZZ;
    public final SlcRenderContext LJIIIZ;
    public final InterfaceC2324001FrH LJIIJ;
    public final Function0<Unit> LJIIJJI;
    public final AppCompatImageView LJIIL;
    public final ECSmartImageView LJIILIIL;
    public final AppCompatImageView LJIILJJIL;
    public final View LJIILL;
    public final LinearLayout LJIILLIIL;
    public final ViewGroup LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;

    public final void LIZ() {
        boolean z = this.LJ.LJIIIZ() instanceof C2325331FtQ;
        if (this.LJFF.isWorking()) {
            C2325861FuH.LIZJ(this.LIZLLL, this.LIZ, R.string.__res_0x7f111816, this.LJI.LIZ());
            return;
        }
        if (z) {
            C2325861FuH.LIZJ(this.LIZLLL, this.LIZ, R.string.__res_0x7f111818, this.LJI.LIZ());
            return;
        }
        EcomModuleClickEvent ecomModuleClickEvent = new EcomModuleClickEvent();
        ecomModuleClickEvent.LJI = "new_session";
        ecomModuleClickEvent.LIZLLL = this.LJI.LIZ();
        ecomModuleClickEvent.LIZJ(this.LIZLLL, null, null);
        C2325121Ft5 c2325121Ft5 = this.LJI;
        c2325121Ft5.LIZJ = "";
        C2325121Ft5.LJ.remove(c2325121Ft5.LIZ);
        Keva keva = c2325121Ft5.LIZIZ;
        String sessionId = c2325121Ft5.LIZJ;
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        keva.storeString("commerce_key_session_id", sessionId);
        Keva keva2 = c2325121Ft5.LIZIZ;
        Intrinsics.checkNotNullParameter(keva2, "keva");
        keva2.storeString("commerce_key_pass_through_params", null);
        this.LJFF.LIZLLL();
        Keva keva3 = this.LIZJ;
        Intrinsics.checkNotNullParameter(keva3, "keva");
        keva3.storeBoolean("commerce_key_is_data_not_empty", true);
    }

    public final void LIZIZ() {
        C1B7M.LIZIZ(this.LIZLLL, this.LIZIZ, Reflection.getOrCreateKotlinClass(C1366520lYV.class), new HomeController$initController$1(this));
        ShoppingGuideViewModel shoppingGuideViewModel = this.LIZLLL;
        LifecycleOwner viewLifecycleOwner = this.LIZIZ.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C374220Ef3.LIZJ(shoppingGuideViewModel, viewLifecycleOwner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home.HomeController$initNewSession$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2325231FtG) obj).LJIIJ;
            }
        }, new HomeController$initNewSession$2(this, null));
        AppCompatImageView appCompatImageView = this.LJIIL;
        if (appCompatImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS16S0200000_2(appCompatImageView, this, 381));
        }
        ShoppingGuideViewModel shoppingGuideViewModel2 = this.LIZLLL;
        LifecycleOwner viewLifecycleOwner2 = this.LIZIZ.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1B7M.LIZIZ(shoppingGuideViewModel2, viewLifecycleOwner2, Reflection.getOrCreateKotlinClass(C2325101Ft3.class), new ALambdaS934S0100000_50(this, 120));
        C374220Ef3.LIZJ(this.LIZLLL, this.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home.HomeController$initPause$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2325231FtG) obj).LJIIIIZZ;
            }
        }, new HomeController$initPause$2(this, null));
        ECSmartImageView eCSmartImageView = this.LJIILIIL;
        if (eCSmartImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCSmartImageView, new ACListenerS61S0200000_50(eCSmartImageView, this, 1));
        }
        AppCompatImageView appCompatImageView2 = this.LJIILJJIL;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setVisibility(8);
        }
        C1B7M.LIZIZ(this.LIZLLL, this.LIZIZ, Reflection.getOrCreateKotlinClass(C2325111Ft4.class), new ALambdaS934S0100000_50(this, 119));
        View view = this.LJIILL;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS61S0200000_50(view, this, 0));
        }
        LinearLayout linearLayout = this.LJIILLIIL;
        if (linearLayout != null) {
            C374220Ef3.LIZJ(this.LIZLLL, this.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home.HomeController$initToolbar$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C2325231FtG) obj).LJII;
                }
            }, new HomeController$initToolbar$2(linearLayout, this, null));
        }
        ShoppingGuideViewModel shoppingGuideViewModel3 = this.LIZLLL;
        LifecycleOwner viewLifecycleOwner3 = this.LIZIZ.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C374220Ef3.LIZJ(shoppingGuideViewModel3, viewLifecycleOwner3, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home.HomeController$initBottomQuickEntry$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2325231FtG) obj).LJ;
            }
        }, new HomeController$initBottomQuickEntry$2(this, null));
    }

    public HomeController(Context context, Fragment fragment, Keva keva, ShoppingGuideViewModel viewModel, C2324421Frx uiListOperator, InterfaceC2325171FtA messageMiddleware, C2325121Ft5 sessionIdHolder, InterfaceC2325201FtD systemMsgMiddleware, HistoryMsgAIMiddleware historyMiddleware, SlcRenderContext slcRenderContext, C2324231Fre cardDelegate, Function0 onPageExit, AppCompatImageView appCompatImageView, ECSmartImageView eCSmartImageView, AppCompatImageView appCompatImageView2, View view, LinearLayout linearLayout, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(uiListOperator, "uiListOperator");
        Intrinsics.checkNotNullParameter(messageMiddleware, "messageMiddleware");
        Intrinsics.checkNotNullParameter(sessionIdHolder, "sessionIdHolder");
        Intrinsics.checkNotNullParameter(systemMsgMiddleware, "systemMsgMiddleware");
        Intrinsics.checkNotNullParameter(historyMiddleware, "historyMiddleware");
        Intrinsics.checkNotNullParameter(cardDelegate, "cardDelegate");
        Intrinsics.checkNotNullParameter(onPageExit, "onPageExit");
        this.LIZ = context;
        this.LIZIZ = fragment;
        this.LIZJ = keva;
        this.LIZLLL = viewModel;
        this.LJ = uiListOperator;
        this.LJFF = messageMiddleware;
        this.LJI = sessionIdHolder;
        this.LJII = systemMsgMiddleware;
        this.LJIIIIZZ = historyMiddleware;
        this.LJIIIZ = slcRenderContext;
        this.LJIIJ = cardDelegate;
        this.LJIIJJI = onPageExit;
        this.LJIIL = appCompatImageView;
        this.LJIILIIL = eCSmartImageView;
        this.LJIILJJIL = appCompatImageView2;
        this.LJIILL = view;
        this.LJIILLIIL = linearLayout;
        this.LJIIZILJ = viewGroup;
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 167));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 166));
    }
}
