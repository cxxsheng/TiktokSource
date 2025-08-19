package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component;

import X.C0OLH;
import X.C0XNL;
import X.C622630ONm;
import X.C622680ONr;
import X.C622690ONs;
import X.InterfaceC622650ONo;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.model.response.BannerInfo;
import com.bytedance.android.ec.model.response.PromotionExtendType;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2$containerAbility$1$eventAction$1;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardBottomComponent;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.widget.ECProductBottomGeneralView;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.widget.ECProductBottomView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS590S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PromotionCardBottomComponent extends LinearLayout {
    public C622680ONr a;
    public LivePromotionCardArgsV2 b;
    public InterfaceC622650ONo c;
    public final ECProductBottomView d;
    public final ECProductBottomGeneralView e;

    public final void setAbility(InterfaceC622650ONo containerAbility) {
        Intrinsics.checkNotNullParameter(containerAbility, "containerAbility");
        this.c = containerAbility;
    }

    public final void setArgument(LivePromotionCardArgsV2 argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.b = argument;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.com3.PromotionCardBottomComponent", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_component_PromotionCardBottomComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0ONq] */
    public final void LIZ(C622680ONr model) {
        LivePromotionCardV2$containerAbility$1$eventAction$1 livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ;
        BannerInfo bannerInfoLIZJ;
        LivePromotionCardV2$containerAbility$1$eventAction$1 livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ2;
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
        final C622630ONm c622630ONm = model.LIZ;
        if (c622630ONm == null) {
            setVisibility(8);
            return;
        }
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        setVisibility(0);
        PromotionExtendType promotionExtendTypeLJ = c622630ONm.LJ();
        if (promotionExtendTypeLJ == null) {
            return;
        }
        int i = C622690ONs.LIZ[promotionExtendTypeLJ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 || (bannerInfoLIZJ = c622630ONm.LIZJ()) == null) {
                    return;
                }
                this.e.setVisibility(0);
                this.e.LIZ(bannerInfoLIZJ, new C0OLH(this) { // from class: X.0ONq
                    public final /* synthetic */ PromotionCardBottomComponent LIZIZ;

                    @Override // X.C0OLH
                    public final void onClick() {
                        C0OXX c0oxxLIZIZ;
                        C0OXX c0oxxLIZIZ2;
                        LivePromotionCardV2$containerAbility$1$eventAction$1 livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ3;
                        ILivePromotionCardContainerHandler containerHandler;
                        InterfaceC623520OQx interfaceC623520OQxLJ;
                        BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via((View) this.LIZIZ), c622630ONm.LIZLLL());
                        LivePromotionCardArgsV2 livePromotionCardArgsV2 = this.LIZIZ.b;
                        if (livePromotionCardArgsV2 != null && (containerHandler = livePromotionCardArgsV2.getContainerHandler()) != null && (interfaceC623520OQxLJ = containerHandler.LJ(btmModelLIZLLL)) != null) {
                            c0oxxLIZIZ = interfaceC623520OQxLJ.LIZIZ("click_product_bottom", null, true, MapsKt__MapsKt.mapOf(TuplesKt.to("click_area", "product_bottom"), TuplesKt.to("extend_type", String.valueOf(c622630ONm.LJ()))), null, null);
                        } else {
                            c0oxxLIZIZ = null;
                        }
                        C0A42 c0a42LIZ = c622630ONm.LIZ();
                        if (c0a42LIZ != null) {
                            PromotionCardBottomComponent promotionCardBottomComponent = this.LIZIZ;
                            if (c0oxxLIZIZ != null) {
                                c0oxxLIZIZ.LIZIZ("check_product_bottom", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action", c0a42LIZ)), null, null);
                            }
                            InterfaceC622650ONo interfaceC622650ONo = promotionCardBottomComponent.c;
                            if (interfaceC622650ONo != null) {
                                interfaceC622650ONo.LIZ("matching_button", null, c0a42LIZ, 0, 0, null, btmModelLIZLLL, c0oxxLIZIZ);
                            }
                        } else if (c0oxxLIZIZ != null && (c0oxxLIZIZ2 = c0oxxLIZIZ.LIZIZ("check_product_bottom", "action_is_null", false, null, null, null)) != null) {
                            c0oxxLIZIZ2.LIZLLL(false);
                        }
                        InterfaceC622650ONo interfaceC622650ONo2 = this.LIZIZ.c;
                        if (interfaceC622650ONo2 != null) {
                            interfaceC622650ONo2.LIZLLL("matching_button", true, c622630ONm.LIZLLL(), null, this.LIZIZ);
                        }
                        InterfaceC622650ONo interfaceC622650ONo3 = this.LIZIZ.c;
                        if (interfaceC622650ONo3 != null && (livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ3 = interfaceC622650ONo3.LIZIZ()) != null) {
                            livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ3.LIZJ();
                        }
                    }

                    {
                        this.LIZIZ = this;
                    }
                });
                InterfaceC622650ONo interfaceC622650ONo = this.c;
                if (interfaceC622650ONo == null || (livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ2 = interfaceC622650ONo.LIZIZ()) == null) {
                    return;
                }
                livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ2.LJIIJJI();
                return;
            }
            this.d.setVisibility(0);
            this.d.setClickListener(new ALambdaS590S0200000_14(this, c622630ONm, 6));
            this.d.D1(c622630ONm);
            InterfaceC622650ONo interfaceC622650ONo2 = this.c;
            if (interfaceC622650ONo2 == null || (livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ = interfaceC622650ONo2.LIZIZ()) == null) {
                return;
            }
            livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ.LJIIIZ();
            return;
        }
        this.d.setVisibility(0);
        this.d.setClickListener(new ALambdaS590S0200000_14(this, c622630ONm, 5));
        this.d.D1(c622630ONm);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionCardBottomComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d3489, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s9m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (ECProductBottomView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s9n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (ECProductBottomGeneralView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
