package com.bytedance.android.shopping.product.flow.view.info;

import X.C048J;
import X.C0XNL;
import X.C337190D3q;
import X.C338820D9x;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.response.anchorv3.SpecDetail;
import com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardDiscountOrMarketPriceView;
import com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardPrefixActivityIconPriceView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductFlowCardPriceAndSalesView extends FrameLayout {
    public final ViewGroup a;
    public final TextView b;
    public ProductFlowCardPrefixActivityIconPriceView c;
    public ProductFlowCardDiscountOrMarketPriceView d;
    public Integer e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductFlowCardPriceAndSalesView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setSalesMarginLeft(int i) {
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(i, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.pro14.flo.v.inf7.ProductFlowCardPriceAndSalesView", "com_bytedance_android_shopping_product_flow_view_info_ProductFlowCardPriceAndSalesView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setStyle(int i) {
        ProductFlowCardDiscountOrMarketPriceView productFlowCardDiscountOrMarketPriceView;
        ProductFlowCardPrefixActivityIconPriceView productFlowCardPrefixActivityIconPriceView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
        this.e = Integer.valueOf(i);
        if (i != 0) {
            if (i == 1) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (C337190D3q.LIZ()) {
                    View view = ShoppingAsyncCacheInflater.Companion.get(context).getView("ec_product_flow_card_price_and_activity_view", new ICachedAsyncInflater.ViewCreator() { // from class: X.0DFx
                        @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
                        public final View createView(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            return new ProductFlowCardPrefixActivityIconPriceView(activity);
                        }
                    });
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardPrefixActivityIconPriceView");
                    productFlowCardPrefixActivityIconPriceView = (ProductFlowCardPrefixActivityIconPriceView) view;
                } else {
                    productFlowCardPrefixActivityIconPriceView = new ProductFlowCardPrefixActivityIconPriceView(context);
                }
                this.c = productFlowCardPrefixActivityIconPriceView;
                if (productFlowCardPrefixActivityIconPriceView != null) {
                    C048J.LIZIZ(this.a, productFlowCardPrefixActivityIconPriceView);
                    return;
                }
                return;
            }
            return;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        if (C337190D3q.LIZ()) {
            View view2 = ShoppingAsyncCacheInflater.Companion.get(context2).getView("ec_product_flow_card_price_view", new ICachedAsyncInflater.ViewCreator() { // from class: X.0DFw
                @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
                public final View createView(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    return new ProductFlowCardDiscountOrMarketPriceView(activity);
                }
            });
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardDiscountOrMarketPriceView");
            productFlowCardDiscountOrMarketPriceView = (ProductFlowCardDiscountOrMarketPriceView) view2;
        } else {
            productFlowCardDiscountOrMarketPriceView = new ProductFlowCardDiscountOrMarketPriceView(context2);
        }
        this.d = productFlowCardDiscountOrMarketPriceView;
        if (productFlowCardDiscountOrMarketPriceView == null) {
            return;
        }
        C048J.LIZIZ(this.a, productFlowCardDiscountOrMarketPriceView);
    }

    public final void LIZ(SpecDetail specDetail) {
        ProductFlowCardPrefixActivityIconPriceView productFlowCardPrefixActivityIconPriceView;
        Long effectivePrice;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        Long effectivePrice2;
        PromotionDiscountPrice promotionDiscountPrice;
        Long minPrice;
        Long l;
        Long l2;
        Long l3;
        Integer num = this.e;
        long jLongValue7 = 0;
        if (num != null) {
            if (num.intValue() == 0) {
                ProductFlowCardDiscountOrMarketPriceView productFlowCardDiscountOrMarketPriceView = this.d;
                if (productFlowCardDiscountOrMarketPriceView != null) {
                    C338820D9x c338820D9x = productFlowCardDiscountOrMarketPriceView.g;
                    if (c338820D9x != null && (l3 = c338820D9x.c) != null) {
                        jLongValue3 = l3.longValue();
                    } else {
                        jLongValue3 = 0;
                    }
                    C338820D9x c338820D9x2 = productFlowCardDiscountOrMarketPriceView.g;
                    if (c338820D9x2 != null && (l2 = c338820D9x2.d) != null) {
                        jLongValue4 = l2.longValue();
                    } else {
                        jLongValue4 = 0;
                    }
                    C338820D9x c338820D9x3 = productFlowCardDiscountOrMarketPriceView.g;
                    if (c338820D9x3 != null && (l = c338820D9x3.e) != null) {
                        jLongValue5 = l.longValue();
                    } else {
                        jLongValue5 = 0;
                    }
                    C338820D9x c338820D9x4 = productFlowCardDiscountOrMarketPriceView.g;
                    if (c338820D9x4 != null && (promotionDiscountPrice = c338820D9x4.q) != null && (minPrice = promotionDiscountPrice.getMinPrice()) != null) {
                        jLongValue6 = minPrice.longValue();
                    } else {
                        jLongValue6 = 0;
                    }
                    if (specDetail != null && (effectivePrice2 = specDetail.getEffectivePrice()) != null && effectivePrice2.longValue() > 0) {
                        Long effectivePrice3 = specDetail.getEffectivePrice();
                        if (effectivePrice3 != null) {
                            jLongValue3 = effectivePrice3.longValue();
                        } else {
                            jLongValue3 = 0;
                        }
                        Long marketPrice = specDetail.getMarketPrice();
                        if (marketPrice != null) {
                            jLongValue5 = marketPrice.longValue();
                        } else {
                            jLongValue5 = 0;
                        }
                        Long discountPrice = specDetail.getDiscountPrice();
                        if (discountPrice != null) {
                            jLongValue6 = discountPrice.longValue();
                        } else {
                            jLongValue6 = 0;
                        }
                        jLongValue4 = 0;
                    }
                    productFlowCardDiscountOrMarketPriceView.LIZ(jLongValue3, jLongValue4, jLongValue6, jLongValue5);
                    if (specDetail != null) {
                        productFlowCardDiscountOrMarketPriceView.a.updatePrice(AFLambdaS359S0000000_7.get$arr$(257));
                        productFlowCardDiscountOrMarketPriceView.d.updatePrice(AFLambdaS359S0000000_7.get$arr$(258));
                        return;
                    }
                    return;
                }
                return;
            }
            if (num.intValue() != 1 || (productFlowCardPrefixActivityIconPriceView = this.c) == null) {
                return;
            }
            if (specDetail != null && (effectivePrice = specDetail.getEffectivePrice()) != null && effectivePrice.longValue() > 0) {
                Long marketPrice2 = specDetail.getMarketPrice();
                if (marketPrice2 != null) {
                    jLongValue = marketPrice2.longValue();
                } else {
                    jLongValue = 0;
                }
                Long effectivePrice4 = specDetail.getEffectivePrice();
                if (effectivePrice4 != null) {
                    jLongValue2 = effectivePrice4.longValue();
                } else {
                    jLongValue2 = 0;
                }
                Long discountPrice2 = specDetail.getDiscountPrice();
                if (discountPrice2 != null) {
                    jLongValue7 = discountPrice2.longValue();
                }
                productFlowCardPrefixActivityIconPriceView.LIZIZ(jLongValue7, jLongValue2, 0L, jLongValue);
                productFlowCardPrefixActivityIconPriceView.c.updatePrice(AFLambdaS359S0000000_7.get$arr$(259));
                return;
            }
            productFlowCardPrefixActivityIconPriceView.LIZ();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ProductFlowCardPriceAndSalesView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        if (C337190D3q.LIZ()) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0e24, this, true);
        } else {
            ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0e24, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.um3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ut1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
