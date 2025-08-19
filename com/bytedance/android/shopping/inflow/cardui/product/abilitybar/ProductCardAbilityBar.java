package com.bytedance.android.shopping.inflow.cardui.product.abilitybar;

import X.C0BPL;
import X.C0XNL;
import X.C2399551Ipq;
import X.C333640Cvn;
import X.C338740D9p;
import X.C338750D9q;
import X.C339470DCk;
import X.C357840Dtj;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Space;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.response.anchorv3.PromotionCustomButtonStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPageConfigStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry.ProductCardAbilityCollect;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry.ProductCardAbilityComment;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry.ProductCardAbilityShare;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry.ProductCardAbilityShop;
import com.bytedance.android.shopping.inflow.common.utils.Contants$InflowType;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductCardAbilityBar extends LinearLayout {
    public static final /* synthetic */ int g = 0;
    public final ProductCardAbilityShop a;
    public final ProductCardAbilityComment b;
    public final ProductCardAbilityShare c;
    public final ProductCardAbilityCollect d;
    public final ProductCardAbilityBuyAndCart e;
    public final Space f;

    public final ProductCardAbilityBuyAndCart getAbilityBuyAndCart() {
        return this.e;
    }

    public final ProductCardAbilityCollect getAbilityCollect() {
        return this.d;
    }

    public final ProductCardAbilityComment getAbilityComment() {
        return this.b;
    }

    public final ProductCardAbilityShare getAbilityShare() {
        return this.c;
    }

    public final ProductCardAbilityShop getAbilityShop() {
        return this.a;
    }

    public final Space getSpaceEntries() {
        return this.f;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.pro14.abilitybar.ProductCardAbilityBar", "com_bytedance_android_shopping_inflow_cardui_product_abilitybar_ProductCardAbilityBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardAbilityBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        setGravity(16);
        LinearLayout.inflate(context, R.layout.__res_0x7f0d2a00, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ProductCardAbilityShop productCardAbilityShop = (ProductCardAbilityShop) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = productCardAbilityShop;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ProductCardAbilityComment productCardAbilityComment = (ProductCardAbilityComment) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = productCardAbilityComment;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ps);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ProductCardAbilityShare productCardAbilityShare = (ProductCardAbilityShare) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = productCardAbilityShare;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ProductCardAbilityCollect productCardAbilityCollect = (ProductCardAbilityCollect) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.d = productCardAbilityCollect;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ProductCardAbilityBuyAndCart productCardAbilityBuyAndCart = (ProductCardAbilityBuyAndCart) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.e = productCardAbilityBuyAndCart;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hty);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        Space space = (Space) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.f = space;
        C2399551Ipq c2399551Ipq = C2399551Ipq.LIZIZ;
        c2399551Ipq.setViewGroupNoZoom(productCardAbilityShop, 0);
        c2399551Ipq.setViewGroupNoZoom(productCardAbilityComment, 0);
        c2399551Ipq.setViewGroupNoZoom(productCardAbilityShare, 0);
        c2399551Ipq.setViewGroupNoZoom(productCardAbilityCollect, 0);
        c2399551Ipq.setViewNoZoom(space);
        c2399551Ipq.setViewGroupNoZoom(productCardAbilityBuyAndCart, 1);
    }

    public final void LIZ(PromotionProductStruct product, boolean z, Contants$InflowType inflowType) {
        boolean zAreEqual;
        int i;
        boolean z2;
        boolean z3;
        int activityType;
        Drawable drawableMutate;
        int iLIZIZ;
        GradientDrawable gradientDrawable;
        String string;
        boolean z4;
        Integer type;
        PromotionProductCommentsStruct commentInfo;
        Long totalCount;
        PromotionCustomButtonStruct customButton;
        Integer style;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(inflowType, "inflowType");
        PromotionProductPageConfigStruct pageComsConfig = product.getPageComsConfig();
        if (pageComsConfig != null) {
            zAreEqual = Intrinsics.areEqual(pageComsConfig.getDisplayStoreIcon(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            this.a.setVisibility(0);
            ProductCardAbilityShop productCardAbilityShop = this.a;
            productCardAbilityShop.getClass();
            if (inflowType == Contants$InflowType.MIXED_INFLOW_PRODUCT) {
                productCardAbilityShop.LIZIZ(Integer.valueOf(R.drawable.__res_0x7f085b4b), C333640Cvn.LIZJ(R.string.__res_0x7f1118d8));
                productCardAbilityShop.LIZJ(inflowType);
                ViewGroup.LayoutParams layoutParams = productCardAbilityShop.getLayoutParams();
                Context context = productCardAbilityShop.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                layoutParams.width = (int) C0BPL.LIZ(41, context);
                Context context2 = productCardAbilityShop.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                layoutParams.height = (int) C0BPL.LIZ(36, context2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(productCardAbilityShop, layoutParams);
            }
            i = 1;
        } else {
            this.a.setVisibility(8);
            i = 0;
        }
        PromotionCustomButtonStruct customButton2 = product.getCustomButton();
        if (customButton2 != null && (type = customButton2.getType()) != null && type.intValue() == 101) {
            i++;
            this.b.setVisibility(0);
            ProductCardAbilityComment productCardAbilityComment = this.b;
            productCardAbilityComment.getClass();
            productCardAbilityComment.LIZIZ(inflowType);
            if (z && (commentInfo = product.getCommentInfo()) != null && (totalCount = commentInfo.getTotalCount()) != null) {
                long jLongValue = totalCount.longValue();
                if (jLongValue > 10 && (customButton = product.getCustomButton()) != null && (style = customButton.getStyle()) != null && style.intValue() == 1 && (strLIZJ = ProductCardAbilityComment.LIZJ(jLongValue)) != null) {
                    productCardAbilityComment.b.setCurrentText(strLIZJ);
                }
            }
        } else {
            this.b.setVisibility(8);
        }
        PromotionProductPageConfigStruct pageComsConfig2 = product.getPageComsConfig();
        if (pageComsConfig2 != null && pageComsConfig2.getShowShareIcon()) {
            i++;
            this.c.setVisibility(0);
            ProductCardAbilityShare productCardAbilityShare = this.c;
            productCardAbilityShare.getClass();
            if (inflowType == Contants$InflowType.MIXED_INFLOW_PRODUCT) {
                productCardAbilityShare.LIZIZ(Integer.valueOf(R.drawable.__res_0x7f085b4a), C333640Cvn.LIZJ(R.string.__res_0x7f1182f3));
                productCardAbilityShare.LIZJ(inflowType);
                ViewGroup.LayoutParams layoutParams2 = productCardAbilityShare.getLayoutParams();
                Context context3 = productCardAbilityShare.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                layoutParams2.width = (int) C0BPL.LIZ(41, context3);
                Context context4 = productCardAbilityShare.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                layoutParams2.height = (int) C0BPL.LIZ(36, context4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(productCardAbilityShare, layoutParams2);
            }
        } else {
            this.c.setVisibility(8);
        }
        PromotionProductPageConfigStruct pageComsConfig3 = product.getPageComsConfig();
        if (pageComsConfig3 != null && Intrinsics.areEqual(pageComsConfig3.getDisPlayCollectIcon(), Boolean.TRUE)) {
            i++;
            this.d.setVisibility(0);
            this.d.LIZLLL(product, inflowType);
        } else {
            this.d.setVisibility(8);
        }
        ProductCardAbilityBuyAndCart productCardAbilityBuyAndCart = this.e;
        productCardAbilityBuyAndCart.getClass();
        Contants$InflowType contants$InflowType = Contants$InflowType.MIXED_INFLOW_PRODUCT;
        if (inflowType == contants$InflowType) {
            productCardAbilityBuyAndCart.setRadius(C357840Dtj.LIZIZ(8));
            ViewGroup.LayoutParams layoutParams3 = productCardAbilityBuyAndCart.getLayoutParams();
            Context context5 = productCardAbilityBuyAndCart.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            layoutParams3.height = (int) C0BPL.LIZ(36, context5);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(productCardAbilityBuyAndCart, layoutParams3);
            ViewGroup.LayoutParams layoutParams4 = productCardAbilityBuyAndCart.b.getLayoutParams();
            Context context6 = productCardAbilityBuyAndCart.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            layoutParams4.height = (int) C0BPL.LIZ(36, context6);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(productCardAbilityBuyAndCart.b, layoutParams4);
            ViewGroup.LayoutParams layoutParams5 = productCardAbilityBuyAndCart.a.getLayoutParams();
            Context context7 = productCardAbilityBuyAndCart.getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
            layoutParams5.height = (int) C0BPL.LIZ(36, context7);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(productCardAbilityBuyAndCart.a, layoutParams5);
        }
        ProductCardAbilityAddCart productCardAbilityAddCart = productCardAbilityBuyAndCart.b;
        productCardAbilityAddCart.getClass();
        productCardAbilityAddCart.setBackgroundResource(R.color.__res_0x7f06080e);
        PromotionProductPageConfigStruct pageComsConfig4 = product.getPageComsConfig();
        if (pageComsConfig4 != null && pageComsConfig4.getShoppingCart()) {
            z2 = true;
        } else {
            z2 = false;
        }
        PromotionProductBaseStruct baseInfo = product.getBaseInfo();
        if (baseInfo != null && baseInfo.getStatus() == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && z3) {
            productCardAbilityAddCart.setVisibility(0);
            PromotionProductPageConfigStruct pageComsConfig5 = product.getPageComsConfig();
            if (pageComsConfig5 != null && pageComsConfig5.getSetCartGray()) {
                z4 = true;
            } else {
                z4 = false;
            }
            productCardAbilityAddCart.LIZ(!z4, inflowType);
        } else {
            productCardAbilityAddCart.setVisibility(8);
        }
        ProductCardAbilityBuy productCardAbilityBuy = productCardAbilityBuyAndCart.a;
        productCardAbilityBuy.getClass();
        C338750D9q navBtnVO = C338740D9p.LIZ(product);
        ActivityVO activityVO = C339470DCk.LIZJ(product);
        Intrinsics.checkNotNullParameter(navBtnVO, "navBtnVO");
        Intrinsics.checkNotNullParameter(activityVO, "activityVO");
        productCardAbilityBuy.a = inflowType;
        productCardAbilityBuy.LIZIZ();
        String string2 = navBtnVO.LJIILL;
        if (string2 == null) {
            string2 = ResUtilKt.getString(R.string.__res_0x7f111738);
        }
        productCardAbilityBuy.setText(string2);
        if (activityVO.isOnActivity() || (activityVO.getActivityType() == 1 && activityVO.getCurTime() < activityVO.getStartTime())) {
            activityType = activityVO.getActivityType();
        } else {
            activityType = 0;
        }
        if (activityType != 2) {
            if (activityType != 3) {
                if (activityType != 8) {
                    if (activityType != 9) {
                        if (activityType == 13) {
                            if (inflowType == contants$InflowType) {
                                productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f085a83);
                            } else if (inflowType == Contants$InflowType.INFEED_PRODUCT) {
                                productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f085b50);
                            } else {
                                productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f080417);
                            }
                            productCardAbilityBuy.setDepositPresaleAppointmentButtonText(activityVO);
                        }
                    } else {
                        if (inflowType == contants$InflowType) {
                            productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f085a82);
                        } else if (inflowType == Contants$InflowType.INFEED_PRODUCT) {
                            productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f085b50);
                        } else {
                            productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f085a85);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCardAbilityBuy, null);
                    }
                } else {
                    if (inflowType == contants$InflowType) {
                        productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f085a83);
                    } else if (inflowType == Contants$InflowType.INFEED_PRODUCT) {
                        productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f085b50);
                    } else {
                        productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f080417);
                    }
                    ResourceHelper.Companion companion = ResourceHelper.Companion;
                    Context context8 = productCardAbilityBuy.getContext();
                    Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                    productCardAbilityBuy.setText(companion.getString(context8, R.string.__res_0x7f1182ef, new Object[0]));
                }
            } else {
                if (activityVO.isAppoint()) {
                    ResourceHelper.Companion companion2 = ResourceHelper.Companion;
                    Context context9 = productCardAbilityBuy.getContext();
                    Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                    string = companion2.getString(context9, R.string.__res_0x7f11172e, new Object[0]);
                } else {
                    ResourceHelper.Companion companion3 = ResourceHelper.Companion;
                    Context context10 = productCardAbilityBuy.getContext();
                    Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                    string = companion3.getString(context10, R.string.__res_0x7f1118f2, new Object[0]);
                }
                productCardAbilityBuy.setText(string);
                if (inflowType == contants$InflowType) {
                    productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f085a81);
                } else if (inflowType == Contants$InflowType.INFEED_PRODUCT) {
                    productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f085b50);
                } else {
                    productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f0818fa);
                }
            }
        } else if (inflowType == contants$InflowType) {
            productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f085a81);
        } else if (inflowType == Contants$InflowType.INFEED_PRODUCT) {
            productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f085b50);
        } else {
            productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f0818fc);
        }
        if (!navBtnVO.LIZJ && activityVO.getActivityType() != 4) {
            if ((navBtnVO.LIZ || activityVO.getActivityType() == 5) && activityVO.getActivityType() != 13) {
                if (inflowType == contants$InflowType) {
                    productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f085a82);
                    productCardAbilityBuy.setAlpha(0.34f);
                } else if (inflowType == Contants$InflowType.INFEED_PRODUCT) {
                    productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f085b50);
                    productCardAbilityBuy.setAlpha(0.34f);
                } else {
                    productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f085a85);
                    productCardAbilityBuy.setAlpha(0.5f);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCardAbilityBuy, null);
            } else if (activityVO.getActivityType() == 13 && activityVO.isAppoint()) {
                if (inflowType != contants$InflowType && inflowType != Contants$InflowType.INFEED_PRODUCT) {
                    productCardAbilityBuy.setAlpha(0.5f);
                } else {
                    productCardAbilityBuy.setAlpha(0.34f);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCardAbilityBuy, null);
            } else {
                productCardAbilityBuy.setAlpha(1.0f);
            }
            drawableMutate = null;
        } else {
            if (inflowType == contants$InflowType) {
                productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f085a82);
                productCardAbilityBuy.setAlpha(0.34f);
            } else if (inflowType == Contants$InflowType.INFEED_PRODUCT) {
                productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f085b50);
                productCardAbilityBuy.setAlpha(0.34f);
            } else {
                productCardAbilityBuy.setBackgroundResource(R.drawable.__res_0x7f085a85);
                productCardAbilityBuy.setAlpha(0.5f);
            }
            drawableMutate = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(productCardAbilityBuy, null);
        }
        if (inflowType != Contants$InflowType.INFEED_PRODUCT) {
            Drawable background = productCardAbilityBuy.getBackground();
            if (background != null) {
                drawableMutate = background.mutate();
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                gradientDrawable.setCornerRadius(0.0f);
            }
        }
        if (i == 0) {
            this.f.setVisibility(8);
            iLIZIZ = C357840Dtj.LIZIZ(12);
        } else {
            this.f.setVisibility(0);
            iLIZIZ = 0;
        }
        ViewGroup.LayoutParams layoutParams6 = this.e.getLayoutParams();
        if (layoutParams6 != null && (layoutParams6 instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) layoutParams6).leftMargin = iLIZIZ;
        }
    }
}
