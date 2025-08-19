package com.bytedance.android.shopping.feed.widget;

import X.C0D9W;
import X.C0XNL;
import X.C338810D9w;
import X.C338820D9x;
import X.C339470DCk;
import X.C345000DXr;
import X.C347140DcT;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.widget.PriceView;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.response.anchorv3.PromotionGroupBuyPrice;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionSubsidizedActivity;
import com.bytedance.android.ec.model.response.anchorv3.SalesInfoStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TinyCardPriceView extends LinearLayout {
    public final PriceView a;
    public final TextView b;
    public final TextView c;
    public boolean d;
    public boolean e;
    public boolean f;
    public PromotionProductStruct g;
    public final String h;

    public final PriceView getMinPriceView() {
        return this.a;
    }

    public final boolean getNeedShowSalesAndSuffixText() {
        return this.e;
    }

    public final boolean getNeedShowSalesTextWhenSuffixGone() {
        return this.d;
    }

    public final boolean getNeedShowSuffixButNoSales() {
        return this.f;
    }

    public final TextView getSalesTextView() {
        return this.c;
    }

    public final TextView getSuffixTextView() {
        return this.b;
    }

    public final void LIZIZ() {
        PromotionProductBaseStruct baseInfo;
        Long sales;
        String text;
        PromotionProductBaseStruct baseInfo2;
        PromotionProductStruct promotionProductStruct = this.g;
        SalesInfoStruct salesInfo = null;
        if (promotionProductStruct != null && (baseInfo2 = promotionProductStruct.getBaseInfo()) != null) {
            salesInfo = baseInfo2.getSalesInfo();
        }
        if (salesInfo != null && (text = salesInfo.getText()) != null && StringUtilKt.isNotNullOrEmpty(text)) {
            this.c.setVisibility(0);
            this.c.setText(text);
            return;
        }
        PromotionProductStruct promotionProductStruct2 = this.g;
        if (promotionProductStruct2 != null && (baseInfo = promotionProductStruct2.getBaseInfo()) != null && (sales = baseInfo.getSales()) != null && sales.longValue() > 0) {
            long jLongValue = sales.longValue();
            this.c.setVisibility(0);
            this.c.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060192));
            TextView textView = this.c;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setText(PluginResourcesKt.string(context, R.string.__res_0x7f1182ea, C345000DXr.LIZ(jLongValue)));
            return;
        }
        this.c.setVisibility(8);
    }

    public final void LIZJ() {
        PromotionProductPriceStruct productPrice;
        String header;
        String header2;
        String header3;
        PromotionDiscountPrice discountPrice;
        PromotionDiscountPrice discountPrice2;
        PromotionGroupBuyPrice groupBuyPrice;
        PromotionGroupBuyPrice groupBuyPrice2;
        PromotionProductStruct promotionProductStruct = this.g;
        String header4 = null;
        if (promotionProductStruct != null) {
            productPrice = promotionProductStruct.getProductPrice();
        } else {
            productPrice = null;
        }
        this.c.setVisibility(8);
        if (productPrice != null && (groupBuyPrice2 = productPrice.getGroupBuyPrice()) != null) {
            header = groupBuyPrice2.getHeader();
        } else {
            header = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(header)) {
            this.b.setVisibility(0);
            TextView textView = this.b;
            if (productPrice != null && (groupBuyPrice = productPrice.getGroupBuyPrice()) != null) {
                header4 = groupBuyPrice.getHeader();
            }
            textView.setText(header4);
            return;
        }
        if (productPrice != null && (discountPrice2 = productPrice.getDiscountPrice()) != null) {
            header2 = discountPrice2.getHeader();
        } else {
            header2 = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(header2)) {
            this.b.setVisibility(0);
            TextView textView2 = this.b;
            if (productPrice != null && (discountPrice = productPrice.getDiscountPrice()) != null) {
                header4 = discountPrice.getHeader();
            }
            textView2.setText(header4);
            return;
        }
        if (productPrice != null) {
            header3 = productPrice.getHeader();
        } else {
            header3 = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(header3)) {
            this.b.setVisibility(0);
            TextView textView3 = this.b;
            if (productPrice != null) {
                header4 = productPrice.getHeader();
            }
            textView3.setText(header4);
            return;
        }
        this.b.setVisibility(8);
    }

    public final void setNeedShowSalesAndSuffixText(boolean z) {
        this.e = z;
    }

    public final void setNeedShowSalesTextWhenSuffixGone(boolean z) {
        this.d = z;
    }

    public final void setNeedShowSuffixButNoSales(boolean z) {
        this.f = z;
    }

    public final void setSalesMarginLeft(int i) {
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.TinyCardPriceView", "com_bytedance_android_shopping_feed_widget_TinyCardPriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(PromotionProductStruct promotionProductStruct) {
        PromotionProductPrivilegesStruct privilegeInfo;
        PromotionProductActivitiesStruct activities;
        PromotionSubsidizedActivity subsidizedActivity;
        Long sellPrice;
        long jLongValue;
        Intrinsics.checkNotNullParameter(promotionProductStruct, "promotionProductStruct");
        this.g = promotionProductStruct;
        C338820D9x c338820D9xLIZ = C338810D9w.LIZ(promotionProductStruct);
        ActivityVO activityVOLIZJ = C339470DCk.LIZJ(promotionProductStruct);
        String strLJ = null;
        if (C0D9W.LJIJJLI(c338820D9xLIZ.c, c338820D9xLIZ.q, null)) {
            Long minPrice = c338820D9xLIZ.q.getMinPrice();
            if (minPrice != null) {
                jLongValue = minPrice.longValue();
            } else {
                jLongValue = 0;
            }
            this.a.setPriceText(C347140DcT.LJ(jLongValue));
            Long l = c338820D9xLIZ.d;
            if ((l == null || Intrinsics.areEqual(l, c338820D9xLIZ.c)) && !C0D9W.LJIL(c338820D9xLIZ.q)) {
                this.a.setExtraText(null);
            } else {
                this.a.setExtraText(this.h);
            }
        } else if (activityVOLIZJ.isSubsidizedActivity()) {
            PriceView priceView = this.a;
            PromotionProductStruct promotionProductStruct2 = this.g;
            if (promotionProductStruct2 != null && (privilegeInfo = promotionProductStruct2.getPrivilegeInfo()) != null && (activities = privilegeInfo.getActivities()) != null && (subsidizedActivity = activities.getSubsidizedActivity()) != null && (sellPrice = subsidizedActivity.getSellPrice()) != null) {
                strLJ = C347140DcT.LJ(sellPrice.longValue());
            }
            priceView.setPriceText(strLJ);
        } else {
            Long l2 = c338820D9xLIZ.c;
            if (l2 != null) {
                this.a.setPriceText(C347140DcT.LJ(l2.longValue()));
                Long l3 = c338820D9xLIZ.d;
                if (l3 != null && !Intrinsics.areEqual(l3, c338820D9xLIZ.c)) {
                    this.a.setExtraText(this.h);
                } else {
                    this.a.setExtraText(null);
                }
            }
        }
        if (this.f) {
            LIZJ();
            this.c.setVisibility(8);
        } else if (this.e) {
            LIZJ();
            LIZIZ();
        } else {
            this.b.setVisibility(8);
            this.c.setVisibility(8);
        }
        if (this.d && this.b.getVisibility() == 8 && !this.f) {
            LIZIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TinyCardPriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = ResourceHelper.Companion.getString(context, R.string.__res_0x7f11193c, new Object[0]);
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d8f, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0kc_res_0x7f0aad08);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0ke_res_0x7f0aad0a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0kd_res_0x7f0aad09);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
