package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.action;

import X.AnonymousClass1939;
import X.C146D;
import X.C1567880qnH;
import X.C193B;
import X.C195J;
import X.C215236195b;
import X.InterfaceC1673490tXc;
import X.InterfaceC21510018zv;
import Y.ACListenerS43S0200000_31;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.commercialize.IAdCardService;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.LokiV1CardController;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes40.dex */
public abstract class AbsV1CardAction {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final InterfaceC1673490tXc LIZ;
    public final C146D LIZIZ;
    public int LIZJ;
    public final Lazy LIZLLL;
    public InterfaceC21510018zv LJ;
    public C1567880qnH LJFF;
    public View LJI;
    public C195J LJII;

    public void LJ() {
    }

    public void LJI() {
    }

    public void LJII() {
    }

    public void LJFF() {
        LIZJ();
    }

    public List<String> LIZIZ() {
        CardStruct cardStruct = (CardStruct) this.LIZLLL.getValue();
        if (cardStruct == null) {
            return new ArrayList();
        }
        Gson gson = GsonUtil.getGson();
        if (gson == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        LokiComponentData lokiComponentData = new LokiComponentData();
        lokiComponentData.setComponentId("card_3");
        lokiComponentData.setLayout(LokiV1CardController.L);
        lokiComponentData.setTemplateUrl(cardStruct.getCardUrl());
        String cardUrl = cardStruct.getCardUrl();
        if (cardUrl == null || !StringsKt__StringsJVMKt.startsWith$default(cardUrl, "aweme://lynxview", false, 2, null)) {
            lokiComponentData.setComponentType(2);
        }
        HashMap map = new HashMap();
        map.put("font_scale_type", 1);
        map.put("card_info_type", "3");
        lokiComponentData.setHostData(map);
        String json = GsonProtectorUtils.toJson(gson, lokiComponentData);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        arrayList.add(json);
        return arrayList;
    }

    public final void LIZJ() {
        Object objLJIIJ;
        View view;
        MutableLiveData mutableLiveData;
        AdALogHelper.LJIIIIZZ("V1CardMig", "hide");
        InterfaceC21510018zv interfaceC21510018zv = this.LJ;
        if (interfaceC21510018zv != null) {
            objLJIIJ = interfaceC21510018zv.LJIIJ();
        } else {
            objLJIIJ = null;
        }
        if (objLJIIJ instanceof View) {
            view = (View) objLJIIJ;
        } else {
            view = null;
        }
        if (view != null) {
            view.animate().setDuration(200L).alpha(0.0f).translationX(-view.getMeasuredWidth()).withEndAction(new Runnable() { // from class: X.194u
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IComponentView iComponentViewLJIIJ;
                    InterfaceC21510018zv interfaceC21510018zv2 = this.a.LJ;
                    if (interfaceC21510018zv2 != null && (iComponentViewLJIIJ = interfaceC21510018zv2.LJIIJ()) != null) {
                        iComponentViewLJIIJ.setVisible(false);
                    }
                }
            }).start();
        }
        C195J c195j = this.LJII;
        if (c195j != null && (mutableLiveData = c195j.l) != null) {
            C215236195b c215236195b = new C215236195b();
            c215236195b.LIZ(new ALambdaS928S0100000_44(this, 69));
            mutableLiveData.setValue(c215236195b.LIZ);
        }
        this.LIZIZ.LJIIIIZZ(0, null).postDelayed(new Runnable() { // from class: X.194n
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C195J c195j2;
                C1673830tYA<C192F> c1673830tYA;
                View view2 = this.a.LJI;
                if (view2 != null) {
                    C2128408Fj.LIZ(view2.getAlpha(), 1.0f, view2);
                    C1362180lRV.LIZIZ(view2, view2.getTranslationX(), 0.0f);
                }
                Aweme aweme = this.a.LIZIZ.getAweme();
                if (aweme != null && (c195j2 = this.a.LJII) != null && (c1673830tYA = c195j2.a) != null) {
                    c1673830tYA.postValue(new C192F(false, AnonymousClass1938.LJIIZILJ(aweme)));
                }
            }
        }, 200L);
        AnonymousClass1939 anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ();
        if (anonymousClass1939LIZ != null) {
            anonymousClass1939LIZ.LJJIJIIJI();
        }
    }

    public void LIZLLL() {
        AwemeRawAd awemeRawAdLIZIZ;
        IAdCardService iAdCardServiceLIZ;
        Aweme aweme = this.LIZIZ.getAweme();
        if (aweme == null) {
            return;
        }
        CardStruct cardStruct = (CardStruct) this.LIZLLL.getValue();
        if (cardStruct != null && (iAdCardServiceLIZ = AdCardServiceImpl.LIZ()) != null && iAdCardServiceLIZ.isUseNoBackgroundCloseBtn(cardStruct)) {
            this.LIZJ = R.drawable.__res_0x7f083231;
        }
        if (aweme.isLive()) {
            this.LIZJ = R.drawable.__res_0x7f083237;
        }
        if (aweme.isAd() && aweme.isLive() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getLiveCardStyle() == 3) {
            this.LIZJ = R.drawable.__res_0x7f08323b;
        }
        CardStruct cardStruct2 = (CardStruct) this.LIZLLL.getValue();
        if (cardStruct2 != null && cardStruct2.getCloseBtnStyle() == 1) {
            this.LIZJ = R.drawable.__res_0x7f083236;
        }
    }

    public void LIZ(C193B c193b) {
        IComponentView iComponentViewLJIIJ;
        View viewRenderView;
        InterfaceC21510018zv interfaceC21510018zv = this.LJ;
        if (interfaceC21510018zv != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null && (viewRenderView = iComponentViewLJIIJ.renderView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRenderView, new ACListenerS43S0200000_31(this, c193b, 2));
        }
    }

    public AbsV1CardAction(InterfaceC1673490tXc lokiProvider, C146D provider) {
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = lokiProvider;
        this.LIZIZ = provider;
        this.LIZJ = R.drawable.__res_0x7f083230;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 329));
    }
}
