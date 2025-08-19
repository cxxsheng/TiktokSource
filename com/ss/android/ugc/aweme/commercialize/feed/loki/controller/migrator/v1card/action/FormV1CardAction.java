package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.action;

import X.AnonymousClass1938;
import X.AnonymousClass1939;
import X.C12YX;
import X.C1321650kO8;
import X.C146D;
import X.C1566580qlB;
import X.C1567880qnH;
import X.C1673830tYA;
import X.C191Z;
import X.C193B;
import X.C195J;
import X.C215289197c;
import X.InterfaceC1673490tXc;
import X.InterfaceC21510018zv;
import X.InterfaceC215241195g;
import X.ViewOnLayoutChangeListenerC215227194s;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.event.AdCardClose;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.LokiV1CardController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.action.FormV1CardAction;
import com.ss.android.ugc.aweme.commercialize.utils.AdHalfWebPageKeyBoardController;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class FormV1CardAction extends AbsV1CardAction {
    public final InterfaceC1673490tXc LJIIIZ;
    public final C146D LJIIJ;
    public final C193B LJIIJJI;
    public AdHalfWebPageKeyBoardController LJIIL;
    public final ViewOnLayoutChangeListenerC215227194s LJIILIIL;
    public boolean LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.action.AbsV1CardAction
    public final void LJ() {
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.action.AbsV1CardAction
    public final void LJI() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.action.AbsV1CardAction
    public final void LJII() {
        LJIIIIZZ(false);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.action.AbsV1CardAction
    public final void LJFF() {
        if (this.LJIILJJIL) {
            LJIIIIZZ(true);
        } else {
            LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.action.AbsV1CardAction
    public final List<String> LIZIZ() {
        List<String> listLIZIZ = super.LIZIZ();
        Gson gson = GsonUtil.getGson();
        if (gson == null) {
            return listLIZIZ;
        }
        LokiComponentData lokiComponentData = new LokiComponentData();
        lokiComponentData.setComponentId("card_mask");
        lokiComponentData.setLayout(new LokiLayoutParams("default", null, null, Boolean.FALSE, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, 3, "", null, null));
        lokiComponentData.setTemplateUrl("aweme://lynxview");
        HashMap map = new HashMap();
        map.put("font_scale_type", 1);
        lokiComponentData.setHostData(map);
        String json = GsonProtectorUtils.toJson(gson, lokiComponentData);
        Intrinsics.checkNotNull(json);
        ((ArrayList) listLIZIZ).add(0, json);
        return listLIZIZ;
    }

    @Subscribe
    public final void onCardClose(AdCardClose adCardClose) {
        Intrinsics.checkNotNullParameter(adCardClose, "adCardClose");
        C193B c193b = this.LJIIJJI;
        if (c193b != null) {
            c193b.LIZLLL = true;
        }
        LJIIIIZZ(true);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.action.AbsV1CardAction
    public final void LIZ(C193B c193b) {
        ViewGroup viewGroup;
        ALambdaS569S0200000_44 aLambdaS569S0200000_44 = new ALambdaS569S0200000_44(c193b, this, 20);
        InterfaceC21510018zv interfaceC21510018zv = this.LJ;
        Object objLJIIJ = null;
        if (interfaceC21510018zv != null) {
            objLJIIJ = interfaceC21510018zv.LJIIJ();
        }
        if ((objLJIIJ instanceof FrameLayout) && (viewGroup = (ViewGroup) objLJIIJ) != null) {
            View view = new View(viewGroup.getContext());
            view.setId(R.id.y__res_0x7f0a0444);
            SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.action.FormV1CardAction.addNativeExpand()");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(aLambdaS569S0200000_44, 1674));
            viewGroup.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(final boolean z) {
        Object objLJIIJ;
        LokiComponentData lokiComponentDataLJIIIZ;
        C1673830tYA<Object> c1673830tYA;
        InterfaceC21510018zv interfaceC21510018zvLIZLLL;
        final IComponentView iComponentViewLJIIJ;
        final View view;
        C1673830tYA<Object> c1673830tYA2;
        View view2;
        int screenHeight;
        Activity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity activity2;
        Window window2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        AdALogHelper.LJIIIIZZ("V1CardMig", "collapse");
        this.LJIIJ.getContext();
        Context context = this.LJIIJ.getContext();
        View viewFindFocus = null;
        if ((context instanceof Activity) && (activity2 = (Activity) context) != null && (window2 = activity2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
            viewFindFocus = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.findFocus();
        }
        C1321650kO8.LIZ(context, viewFindFocus);
        InterfaceC21510018zv interfaceC21510018zv = this.LJ;
        if (interfaceC21510018zv != null) {
            objLJIIJ = interfaceC21510018zv.LJIIJ();
        } else {
            objLJIIJ = null;
        }
        if ((objLJIIJ instanceof View) && (view2 = (View) objLJIIJ) != null) {
            Context context2 = view2.getContext();
            if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                screenHeight = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight();
            } else {
                screenHeight = ScreenUtils.getScreenHeight(view2.getContext());
            }
            view2.animate().translationY(screenHeight - view2.getTop()).withEndAction(new Runnable() { // from class: X.194m
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C195J c195j;
                    C1673830tYA<C192F> c1673830tYA3;
                    Aweme aweme = this.a.LJIIJ.getAweme();
                    if (aweme != null && (c195j = this.a.LJII) != null && (c1673830tYA3 = c195j.a) != null) {
                        c1673830tYA3.setValue(new C192F(false, AnonymousClass1938.LJIIZILJ(aweme)));
                    }
                    View view3 = this.a.LJI;
                    if (view3 != null) {
                        C2128408Fj.LIZ(view3.getAlpha(), 1.0f, view3);
                        C1362180lRV.LIZIZ(view3, view3.getTranslationX(), 0.0f);
                    }
                }
            }).setDuration(400L).start();
        }
        C195J c195j = this.LJII;
        if (c195j != null && (c1673830tYA2 = c195j.e) != null) {
            c1673830tYA2.setValue(null);
        }
        C193B c193b = this.LJIIJJI;
        if (c193b != null) {
            c193b.LIZLLL();
        }
        C193B c193b2 = this.LJIIJJI;
        if (c193b2 != null && !c193b2.LIZLLL) {
            C12YX.LIZ(c193b2.LIZJ, c193b2.LIZIZ);
        }
        AdHalfWebPageKeyBoardController adHalfWebPageKeyBoardController = this.LJIIL;
        if (adHalfWebPageKeyBoardController != null) {
            adHalfWebPageKeyBoardController.LIZIZ();
        }
        this.LJIIL = null;
        AdALogHelper.LJIIIIZZ("V1CardMig", "hideMaskLayer");
        AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
        final AnonymousClass1939 anonymousClass1939LIZ = adCardDependManager.LIZ();
        if (anonymousClass1939LIZ == null) {
            return;
        }
        C191Z c191zLIZIZ = this.LJIIIZ.LIZIZ();
        if (c191zLIZIZ != null && (interfaceC21510018zvLIZLLL = c191zLIZIZ.LIZLLL("card_mask")) != null && (iComponentViewLJIIJ = interfaceC21510018zvLIZLLL.LJIIJ()) != 0 && (iComponentViewLJIIJ instanceof View) && (view = (View) iComponentViewLJIIJ) != null) {
            if (view.getVisibility() != 0) {
                return;
            } else {
                view.animate().alpha(0.0f).setDuration(100L).withEndAction(new Runnable() { // from class: X.193A
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        view.setVisibility(4);
                        iComponentViewLJIIJ.setVisible(false);
                        if (z) {
                            anonymousClass1939LIZ.resumePlay();
                        }
                        anonymousClass1939LIZ.LJIJJLI(true);
                    }
                }).start();
            }
        }
        C195J c195j2 = this.LJII;
        if (c195j2 != null && (c1673830tYA = c195j2.e) != null) {
            c1673830tYA.setValue(null);
        }
        AnonymousClass1939 anonymousClass1939LIZ2 = adCardDependManager.LIZ();
        if (anonymousClass1939LIZ2 != null) {
            anonymousClass1939LIZ2.LJJIJIIJI();
        }
        InterfaceC21510018zv interfaceC21510018zv2 = this.LJ;
        if (interfaceC21510018zv2 != null && (lokiComponentDataLJIIIZ = interfaceC21510018zv2.LJIIIZ()) != null) {
            lokiComponentDataLJIIIZ.setLayout(LokiV1CardController.L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onFeedAdClickFormEvent(C1566580qlB feedAdClickFormEvent) {
        Integer numValueOf;
        Object objLJIIJ;
        View view;
        Object objLJIIJ2;
        View view2;
        int screenHeight;
        LokiComponentData lokiComponentDataLJIIIZ;
        String componentId;
        C191Z c191zLIZIZ;
        ILokiBus iLokiBusLIZ;
        C191Z c191zLIZIZ2;
        InterfaceC21510018zv interfaceC21510018zvLIZLLL;
        IComponentView iComponentViewLJIIJ;
        Object objLJIIJ3;
        View view3;
        View view4;
        LokiComponentData lokiComponentDataLJIIIZ2;
        IComponentView iComponentViewLJIIJ2;
        Activity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity activity2;
        Intrinsics.checkNotNullParameter(feedAdClickFormEvent, "feedAdClickFormEvent");
        Aweme aweme = feedAdClickFormEvent.LIZ;
        int i = feedAdClickFormEvent.LIZIZ;
        CardStruct cardStructLJIJJ = CommonAdDataBaseUtils.LJIJJ(aweme);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFeedAdClickFormEvent(");
        if (cardStructLJIJJ != null) {
            numValueOf = Integer.valueOf(cardStructLJIJJ.getCardType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(',');
        sb.append(i);
        sb.append(')');
        AdALogHelper.LJIIIIZZ("V1CardMig", StringBuilderCache.release(sb));
        if (cardStructLJIJJ != null && cardStructLJIJJ.getCardType() == 1) {
            if (i != 2 && i != 45) {
                switch (i) {
                }
                return;
            }
            AdALogHelper.LJIIIIZZ("V1CardMig", "expand");
            C1567880qnH c1567880qnH = this.LJFF;
            if (c1567880qnH != null && c1567880qnH.LIZ == 1) {
                InterfaceC21510018zv interfaceC21510018zv = this.LJ;
                if (interfaceC21510018zv != null) {
                    objLJIIJ = interfaceC21510018zv.LJIIJ();
                } else {
                    objLJIIJ = null;
                }
                if (!(objLJIIJ instanceof View) || (view = (View) objLJIIJ) == null) {
                    return;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y__res_0x7f0a0444);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClickable(false);
                    Context context = this.LJIIJ.getContext();
                    if ((context instanceof Activity) && (activity2 = (Activity) context) != null) {
                        this.LJIIL = new AdHalfWebPageKeyBoardController(activity2, view);
                    }
                }
                AdHalfWebPageKeyBoardController adHalfWebPageKeyBoardController = this.LJIIL;
                if (adHalfWebPageKeyBoardController != null) {
                    adHalfWebPageKeyBoardController.LIZ();
                }
                AdHalfWebPageKeyBoardController adHalfWebPageKeyBoardController2 = this.LJIIL;
                if (adHalfWebPageKeyBoardController2 != null) {
                    adHalfWebPageKeyBoardController2.LJI = new InterfaceC215241195g() { // from class: X.1951
                        @Override // X.InterfaceC215241195g
                        public final void LIZ(boolean z) {
                        }
                    };
                }
                this.LJIIJ.getContext();
                Context context2 = this.LJIIJ.getContext();
                InterfaceC21510018zv interfaceC21510018zv2 = this.LJ;
                if (interfaceC21510018zv2 != null) {
                    objLJIIJ2 = interfaceC21510018zv2.LJIIJ();
                } else {
                    objLJIIJ2 = null;
                }
                if (objLJIIJ2 instanceof View) {
                    view2 = (View) objLJIIJ2;
                } else {
                    view2 = null;
                }
                C1321650kO8.LIZJ(context2, view2);
                View view5 = this.LJI;
                if (view5 != null) {
                    view5.removeOnLayoutChangeListener(this.LJIILIIL);
                }
                int iLJ = AnonymousClass1938.LJ(AnonymousClass1938.LIZIZ(this.LJIIJ.getAweme()), view);
                Context context3 = view.getContext();
                if ((context3 instanceof Activity) && (activity = (Activity) context3) != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    screenHeight = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight();
                } else {
                    screenHeight = ScreenUtils.getScreenHeight(view.getContext());
                }
                float fLIZ = ((C215289197c.LIZ(this.LJIIJ.getContext()) - view.getWidth()) / 2.0f) - view.getLeft();
                float top = ((((screenHeight - iLJ) / 2.0f) - view.getTop()) + iLJ) - view.getHeight();
                InterfaceC21510018zv interfaceC21510018zv3 = this.LJ;
                if (interfaceC21510018zv3 != null && (iComponentViewLJIIJ2 = interfaceC21510018zv3.LJIIJ()) != null) {
                    iComponentViewLJIIJ2.setVisible(true);
                }
                InterfaceC21510018zv interfaceC21510018zv4 = this.LJ;
                if (interfaceC21510018zv4 != null && (lokiComponentDataLJIIIZ2 = interfaceC21510018zv4.LJIIIZ()) != null) {
                    lokiComponentDataLJIIIZ2.setLayout(new LokiLayoutParams("default", 270, Integer.valueOf(UnitUtils.px2dp(iLJ)), Boolean.TRUE, null, null, null, "left_container", null, null, null, null, 11, null, null, 0, 0, 0, "", null, null));
                }
                InterfaceC21510018zv interfaceC21510018zv5 = this.LJ;
                if (interfaceC21510018zv5 != null) {
                    interfaceC21510018zv5.LJIIJJI();
                }
                view.animate().translationX(fLIZ).translationY(top).setDuration(100L).start();
                AdALogHelper.LJIIIIZZ("V1CardMig", "showMaskLayer");
                AnonymousClass1939 anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ();
                if (anonymousClass1939LIZ != null && (c191zLIZIZ2 = this.LJIIIZ.LIZIZ()) != null && (interfaceC21510018zvLIZLLL = c191zLIZIZ2.LIZLLL("card_mask")) != null && (iComponentViewLJIIJ = interfaceC21510018zvLIZLLL.LJIIJ()) != 0) {
                    InterfaceC21510018zv interfaceC21510018zv6 = this.LJ;
                    if (interfaceC21510018zv6 != null) {
                        objLJIIJ3 = interfaceC21510018zv6.LJIIJ();
                    } else {
                        objLJIIJ3 = null;
                    }
                    if ((objLJIIJ3 instanceof View) && (view4 = (View) objLJIIJ3) != null) {
                        view4.bringToFront();
                    }
                    iComponentViewLJIIJ.setVisible(true);
                    if ((iComponentViewLJIIJ instanceof View) && (view3 = (View) iComponentViewLJIIJ) != null) {
                        view3.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                        view3.setAlpha(0.0f);
                        view3.animate().alpha(0.8f).setDuration(100L).start();
                    }
                    anonymousClass1939LIZ.LJIIIZ();
                    anonymousClass1939LIZ.LJIJJLI(false);
                }
                this.LJIILJJIL = true;
                InterfaceC21510018zv interfaceC21510018zv7 = this.LJ;
                if (interfaceC21510018zv7 == null || (lokiComponentDataLJIIIZ = interfaceC21510018zv7.LJIIIZ()) == null || (componentId = lokiComponentDataLJIIIZ.getComponentId()) == null || (c191zLIZIZ = this.LJIIIZ.LIZIZ()) == null || (iLokiBusLIZ = c191zLIZIZ.LIZ()) == null) {
                    return;
                }
                iLokiBusLIZ.LIZ("dialogPopUp", componentId, new JSONObject());
                return;
            }
            AdALogHelper.LJIIIIZZ("V1CardMig", "expand fail");
            C193B c193b = this.LJIIJJI;
            if (c193b == null) {
                return;
            }
            C12YX.LIZIZ(c193b.LIZJ, c193b.LIZIZ);
            return;
        }
        IAdOpenUtilsService iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ();
        Context context4 = this.LJIIJ.getContext();
        Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type android.app.Activity");
        Activity activity3 = (Activity) context4;
        Fragment fragment = this.LJIIJ.getFragment();
        if (fragment != null) {
            fragment.getParentFragmentManager();
        }
        iAdOpenUtilsServiceLIZ.LJJIIZ(activity3, aweme, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.194s] */
    public FormV1CardAction(InterfaceC1673490tXc lokiProvider, C146D provider, C193B c193b) {
        super(lokiProvider, provider);
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJIIIZ = lokiProvider;
        this.LJIIJ = provider;
        this.LJIIJJI = c193b;
        this.LJIILIIL = new View.OnLayoutChangeListener() { // from class: X.194s
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                final FormV1CardAction formV1CardAction = this.a;
                View view2 = formV1CardAction.LJI;
                if (view2 != null) {
                    TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.194r
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IComponentView iComponentViewLJIIJ;
                            InterfaceC21510018zv interfaceC21510018zv = formV1CardAction.LJ;
                            View view3 = null;
                            if (interfaceC21510018zv != null) {
                                iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ();
                            } else {
                                iComponentViewLJIIJ = null;
                            }
                            if (iComponentViewLJIIJ instanceof View) {
                                view3 = (View) iComponentViewLJIIJ;
                            }
                            AnonymousClass1938.LIZ(view3, formV1CardAction.LJI);
                        }
                    });
                }
            }
        };
    }
}
