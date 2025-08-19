package com.ss.android.ugc.aweme.feed.danmaku.presenter;

import X.AbstractC2339708zQ;
import X.C095Q;
import X.C0XAI;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C16EO;
import X.C1972707hK;
import X.C1CZ5;
import X.C848010X8i;
import X.C848300X9l;
import X.C849160XCt;
import X.InterfaceC1685090tqK;
import Y.ACListenerS6S0300000_4;
import Y.AObjectS76S0200000_20;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.EntStyle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DanEntStyle3Presenter extends AbstractC2339708zQ {
    public final String b;
    public C095Q c;
    public boolean d;
    public String e;
    public Aweme f;
    public final C849160XCt g;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        this.c = null;
        reset();
        super.onUnBind();
    }

    public final void reset() {
        String aid;
        this.d = false;
        IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
        if (iPaymentServiceLJIILJJIL != null) {
            Aweme aweme = this.f;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            String str = this.e;
            if (str == null) {
                str = "";
            }
            InterfaceC1685090tqK interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid, str);
            if (interfaceC1685090tqKLJI != null) {
                interfaceC1685090tqKLJI.LJJII(this.g);
            }
        }
    }

    @Override // X.AbstractC2339708zQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
        DanmakuConfig danmakuConfigLIZIZ = C848010X8i.LIZIZ(this.b);
        danmakuConfigLIZIZ.LJIIIZ(fragment, new AObjectS76S0200000_20(danmakuConfigLIZIZ, this, 4), false);
    }

    @Override // X.AbstractC2339708zQ
    public final void T(C0XAI model) {
        String aid;
        int i;
        String aid2;
        Intrinsics.checkNotNullParameter(model, "model");
        reset();
        Aweme aweme = model.getAweme();
        if (aweme == null) {
            return;
        }
        this.f = aweme;
        View view = getView();
        Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
        DanmakuConfig danmakuConfigLIZIZ = C848010X8i.LIZIZ(this.b);
        Aweme aweme2 = this.f;
        String authorUid = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (danmakuConfigLIZIZ.LJFF(aid)) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        this.e = model.cy0();
        Aweme aweme3 = this.f;
        if (aweme3 != null && C1693080u3D.LJIIJ(aweme3) && !C1693090u3E.LIZLLL(aweme3)) {
            IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
            if (iPaymentServiceLJIILJJIL != null) {
                String aid3 = aweme3.getAid();
                String str = this.e;
                if (str == null) {
                    str = "";
                }
                InterfaceC1685090tqK interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid3, str);
                if (interfaceC1685090tqKLJI != null) {
                    interfaceC1685090tqKLJI.LIZLLL(this.g);
                }
            }
            getView().setVisibility(8);
            this.d = true;
        }
        ViewCompat.setAccessibilityDelegate(getView(), new AccessibilityDelegateCompat() { // from class: X.0Wdp
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                host.setContentDescription("弹幕开关");
            }
        });
        View view2 = getView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS6S0300000_4(view2, this, model, 29));
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIIZ(model.getPageType(), this.f));
        String eventType = model.getEventType();
        Aweme aweme4 = this.f;
        if (aweme4 != null) {
            aid2 = aweme4.getAid();
        } else {
            aid2 = null;
        }
        Aweme aweme5 = this.f;
        if (aweme5 != null) {
            authorUid = aweme5.getAuthorUid();
        }
        String strHa1 = model.ha1();
        String adType = String.valueOf(C848300X9l.LIZ(this.f));
        Intrinsics.checkNotNullParameter(adType, "adType");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_pub_show", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", eventType), TuplesKt.to("group_id", aid2), TuplesKt.to("account_type", strHa1), TuplesKt.to("author_id", authorUid), TuplesKt.to("log_pb", strLIZIZ), TuplesKt.to("is_landscape_status", "0"), TuplesKt.to("danmaku_pub_style", "2"), TuplesKt.to("danmaku_pub_show_style", ProfileManager.VERSION), TuplesKt.to("ad_type", adType)), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.TrackUtils", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.TrackUtils", "reportPortraitDanmakuInputPanelShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "0");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0XCt] */
    public DanEntStyle3Presenter(EntStyle entStyle, String configKey) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        Intrinsics.checkNotNullParameter(entStyle, "entStyle");
        this.b = configKey;
        this.e = "";
        this.g = new C1CZ5() { // from class: X.0XCt
            @Override // X.C1CZ5
            public final void LJI(Long l) {
            }

            @Override // X.C1CZ5
            public final void LJIJI() {
            }

            @Override // X.C1CZ5
            public final void LJLJJI(C1670160tSF params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJII(C960790b06 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIIJ(C960800b07 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIILIIL(C1684710tpi params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIILJJIL(C1695330u6q paymentData) {
                Intrinsics.checkNotNullParameter(paymentData, "paymentData");
            }

            @Override // X.C1CZ5
            public final void LJJ(C1694230u54 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJJI(C1694220u53 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJJJLZIJ(C964790b6Y params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJFF(C1694220u53 params) {
                String aid;
                int i;
                Intrinsics.checkNotNullParameter(params, "params");
                View view = this.a.getView();
                Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
                DanmakuConfig danmakuConfigLIZIZ = C848010X8i.LIZIZ(this.a.b);
                Aweme aweme = this.a.f;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (danmakuConfigLIZIZ.LJFF(aid)) {
                    i = 0;
                } else {
                    i = 8;
                }
                view.setVisibility(i);
                this.a.d = false;
            }
        };
    }
}
