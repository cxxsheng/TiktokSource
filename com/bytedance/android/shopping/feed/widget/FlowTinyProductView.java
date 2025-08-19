package com.bytedance.android.shopping.feed.widget;

import X.C0D55;
import X.C0D9W;
import X.C0DE8;
import X.C0DU9;
import X.C0XNL;
import X.C1886380z4z;
import X.C338740D9p;
import X.C345000DXr;
import X.C357840Dtj;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionMarketFloor;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductButtonStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductServiceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.SalesInfoStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.widget.InflowFeedServiceView;
import com.bytedance.android.shopping.product.flow.view.bottom.ProductFlowCardBuyButton;
import com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardTitleView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FlowTinyProductView extends FrameLayout {
    public final ECDraweeView a;
    public final ViewGroup b;
    public final ProductFlowCardTitleView c;
    public final TinyCardPriceView d;
    public final InflowFeedServiceView e;
    public final ProductFlowCardBuyButton f;
    public final SellPointView g;
    public final View h;
    public final TextView i;
    public final TextView j;
    public final ViewGroup k;
    public int l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlowTinyProductView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final ProductFlowCardBuyButton getBuyButton() {
        return this.f;
    }

    public final ECDraweeView getProductImage() {
        return this.a;
    }

    public final int getStyle() {
        return this.l;
    }

    public final void LIZIZ(C0DE8 anchorInflowFeedItem) {
        PromotionProductStruct promotionInfo;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        Promotion promotionLJFF = anchorInflowFeedItem.LJFF();
        if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
            LIZ(promotionInfo);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.FlowTinyProductView", "com_bytedance_android_shopping_feed_widget_FlowTinyProductView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(PromotionProductStruct promotion) {
        ECUrlModel eCUrlModel;
        String title;
        ECUrlModel icon;
        boolean z;
        String text;
        PromotionProductButtonStruct buyButton;
        boolean z2;
        TextView textView;
        SalesInfoStruct salesInfo;
        List<PromotionProductServiceStruct> services;
        int iIntValue;
        int iIntValue2;
        PromotionProductPrivilegesStruct privilegeInfo;
        List<PromotionProductServiceStruct> services2;
        PromotionProductBaseStruct baseInfo;
        Long sales;
        PromotionProductActivitiesStruct activities;
        PromotionMarketFloor platformTextActivity;
        List<ECUrlModel> images;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        ImageExtensionsKt.LJJIIZ(this.a, new C1886380z4z("ec_goods_feed", "ec_goods_feed_tiny"));
        ECDraweeView eCDraweeView = this.a;
        PromotionProductBaseStruct baseInfo2 = promotion.getBaseInfo();
        String text2 = null;
        if (baseInfo2 != null && (images = baseInfo2.getImages()) != null) {
            eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) images);
        } else {
            eCUrlModel = null;
        }
        ECFrescoHelper.bindImage(eCDraweeView, eCUrlModel);
        ProductFlowCardTitleView productFlowCardTitleView = this.c;
        PromotionProductBaseStruct baseInfo3 = promotion.getBaseInfo();
        if (baseInfo3 != null) {
            title = baseInfo3.getTitle();
        } else {
            title = null;
        }
        PromotionProductPrivilegesStruct privilegeInfo2 = promotion.getPrivilegeInfo();
        if (privilegeInfo2 != null && (activities = privilegeInfo2.getActivities()) != null && (platformTextActivity = activities.getPlatformTextActivity()) != null) {
            icon = platformTextActivity.getIcon();
        } else {
            icon = null;
        }
        productFlowCardTitleView.LIZ(title, icon, C0D9W.LIZJ(promotion));
        this.d.LIZ(promotion);
        if (this.e.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (privilegeInfo = promotion.getPrivilegeInfo()) != null && (services2 = privilegeInfo.getServices()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(services2, 10));
            Iterator<T> it = services2.iterator();
            while (it.hasNext()) {
                arrayList.add(((PromotionProductServiceStruct) it.next()).getTitle());
            }
            if (this.l == 2 && (baseInfo = promotion.getBaseInfo()) != null && (sales = baseInfo.getSales()) != null && sales.longValue() > 0) {
                long jLongValue = sales.longValue();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                arrayList.add(0, PluginResourcesKt.string(context, R.string.__res_0x7f1182ea, C345000DXr.LIZ(jLongValue)));
            }
            this.e.LIZ(arrayList);
        }
        int i = this.l;
        if (i == 6 || i == 5) {
            ProductFlowCardBuyButton productFlowCardBuyButton = this.f;
            PromotionProductExtraStruct extraInfo = promotion.getExtraInfo();
            if (extraInfo != null && (buyButton = extraInfo.getBuyButton()) != null) {
                text = buyButton.getText();
            } else {
                text = null;
            }
            productFlowCardBuyButton.setText(text);
        }
        if (this.g.getVisibility() == 0) {
            int i2 = this.l;
            if (i2 != 6 && i2 != 5) {
                this.g.LIZ(promotion);
            } else {
                PromotionProductPrivilegesStruct privilegeInfo3 = promotion.getPrivilegeInfo();
                if (privilegeInfo3 != null && (services = privilegeInfo3.getServices()) != null) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(services, 10));
                    Iterator<T> it2 = services.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((PromotionProductServiceStruct) it2.next()).getTitle());
                    }
                    SellPointView sellPointView = this.g;
                    sellPointView.getClass();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(sellPointView);
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        String str = (String) it3.next();
                        if (StringUtilKt.isNotNullOrEmpty("#FE496A")) {
                            ECColorUtils.INSTANCE.getClass();
                            Integer numLIZIZ = ECColorUtils.LIZIZ("#FE496A");
                            if (numLIZIZ != null) {
                                iIntValue = numLIZIZ.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            Integer numLIZIZ2 = ECColorUtils.LIZIZ("#57FE496A");
                            if (numLIZIZ2 != null) {
                                iIntValue2 = numLIZIZ2.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            sellPointView.addView(sellPointView.LIZIZ(iIntValue, Integer.valueOf(iIntValue2), str, true));
                        } else {
                            ResourceHelper.Companion companion = ResourceHelper.Companion;
                            Context context2 = sellPointView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            sellPointView.addView(sellPointView.LIZIZ(companion.getColor(context2, R.color.__res_0x7f0619b6), null, str, false));
                        }
                    }
                } else {
                    this.g.setVisibility(8);
                }
            }
        }
        this.i.setText(C338740D9p.LIZ(promotion).LJIILL);
        TextView textView2 = this.j;
        if (textView2 != null && textView2.getVisibility() == 0 && (textView = this.j) != null) {
            PromotionProductBaseStruct baseInfo4 = promotion.getBaseInfo();
            if (baseInfo4 != null && (salesInfo = baseInfo4.getSalesInfo()) != null) {
                text2 = salesInfo.getText();
            }
            textView.setText(text2);
        }
        ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (this.g.getChildCount() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            marginLayoutParams.topMargin = C357840Dtj.LIZIZ(6);
        } else {
            marginLayoutParams.topMargin = C357840Dtj.LIZIZ(0);
        }
        ViewGroup.LayoutParams layoutParams2 = this.g.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        if (this.e.getChildCount() > 0) {
            marginLayoutParams2.topMargin = C357840Dtj.LIZIZ(0);
        } else {
            marginLayoutParams2.topMargin = C357840Dtj.LIZIZ(6);
        }
    }

    public final void setStyle(int i) {
        int i2;
        int i3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        this.l = i;
        switch (i) {
            case 1:
                this.d.setNeedShowSalesAndSuffixText(true);
                this.e.setVisibility(8);
                this.f.setVisibility(8);
                this.c.setMaxLine(2);
                TextView textView = this.j;
                if (textView != null) {
                    textView.setVisibility(8);
                    break;
                }
                break;
            case 2:
                this.d.setNeedShowSalesAndSuffixText(false);
                this.e.setVisibility(0);
                this.f.setVisibility(0);
                setBackgroundResource(R.drawable.__res_0x7f081925);
                setPadding(C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(8));
                ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams2.rightMargin = C357840Dtj.LIZIZ(2);
                }
                this.c.setMaxLine(2);
                C0DU9.LJI(12, this.f);
                TextView textView2 = this.j;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    break;
                }
                break;
            case 3:
                this.d.setNeedShowSalesAndSuffixText(false);
                this.e.setVisibility(0);
                this.f.setVisibility(0);
                setBackgroundResource(R.drawable.__res_0x7f081925);
                setPadding(C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(8));
                ViewGroup.LayoutParams layoutParams2 = this.f.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.rightMargin = C357840Dtj.LIZIZ(2);
                }
                ViewGroup.LayoutParams layoutParams3 = this.b.getLayoutParams();
                layoutParams3.width = C357840Dtj.LIZIZ(94);
                layoutParams3.height = C357840Dtj.LIZIZ(94);
                this.c.setMaxLine(1);
                C0DU9.LJI(12, this.f);
                TextView textView3 = this.j;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                    break;
                }
                break;
            case 4:
                this.e.setVisibility(8);
                this.c.setMaxLine(2);
                this.g.setVisibility(8);
                this.d.getNeedShowSalesAndSuffixText();
                this.f.setVisibility(0);
                ViewGroup.LayoutParams layoutParams4 = this.b.getLayoutParams();
                layoutParams4.width = C357840Dtj.LIZIZ(94);
                layoutParams4.height = C357840Dtj.LIZIZ(94);
                ViewGroup.LayoutParams layoutParams5 = this.f.getLayoutParams();
                layoutParams5.width = C357840Dtj.LIZIZ(64);
                layoutParams5.height = C357840Dtj.LIZIZ(24);
                this.h.setVisibility(0);
                TextView textView4 = this.j;
                if (textView4 != null) {
                    textView4.setVisibility(8);
                    break;
                }
                break;
            case 5:
            case 6:
                this.c.setMaxLine(1);
                this.d.setNeedShowSuffixButNoSales(true);
                ViewGroup.LayoutParams layoutParams6 = this.b.getLayoutParams();
                if (this.l == 6) {
                    i2 = 110;
                } else {
                    i2 = 130;
                }
                layoutParams6.width = C357840Dtj.LIZIZ(i2);
                if (this.l == 6) {
                    i3 = 110;
                } else {
                    i3 = 130;
                }
                layoutParams6.height = C357840Dtj.LIZIZ(i3);
                this.f.setVisibility(0);
                this.f.setBackgroundResource(R.drawable.__res_0x7f085a85);
                ProductFlowCardBuyButton productFlowCardBuyButton = this.f;
                float fLIZIZ = C357840Dtj.LIZIZ(6);
                float fLIZIZ2 = C357840Dtj.LIZIZ(6);
                float fLIZIZ3 = C357840Dtj.LIZIZ(6);
                float fLIZIZ4 = C357840Dtj.LIZIZ(6);
                Drawable drawableMutate = productFlowCardBuyButton.getBackground().mutate();
                Intrinsics.checkNotNull(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                ((GradientDrawable) drawableMutate).setCornerRadii(new float[]{fLIZIZ, fLIZIZ, fLIZIZ2, fLIZIZ2, fLIZIZ3, fLIZIZ3, fLIZIZ4, fLIZIZ4});
                this.e.setVisibility(8);
                this.g.setVisibility(0);
                this.g.getLayoutParams().height = C357840Dtj.LIZIZ(14);
                ViewGroup.LayoutParams layoutParams7 = this.f.getLayoutParams();
                layoutParams7.width = C357840Dtj.LIZIZ(54);
                layoutParams7.height = C357840Dtj.LIZIZ(28);
                TextView textView5 = this.j;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                    break;
                }
                break;
            case 7:
                ViewGroup viewGroup = this.k;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                ProductFlowCardTitleView productFlowCardTitleView = this.c;
                if (productFlowCardTitleView != null) {
                    productFlowCardTitleView.setVisibility(8);
                }
                this.d.setVisibility(8);
                InflowFeedServiceView inflowFeedServiceView = this.e;
                if (inflowFeedServiceView != null) {
                    inflowFeedServiceView.setVisibility(8);
                }
                SellPointView sellPointView = this.g;
                if (sellPointView != null) {
                    sellPointView.setVisibility(8);
                }
                ProductFlowCardBuyButton productFlowCardBuyButton2 = this.f;
                if (productFlowCardBuyButton2 != null) {
                    productFlowCardBuyButton2.setVisibility(8);
                }
                ViewGroup.LayoutParams layoutParams8 = this.b.getLayoutParams();
                layoutParams8.width = C357840Dtj.LIZIZ(94);
                layoutParams8.height = C357840Dtj.LIZIZ(94);
                TextView textView6 = this.j;
                if (textView6 != null) {
                    textView6.setVisibility(8);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FlowTinyProductView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.l = 1;
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0dc9, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0kj_res_0x7f0aad0f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0kk_res_0x7f0aad10);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0kr_res_0x7f0aad17);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ProductFlowCardTitleView productFlowCardTitleView = (ProductFlowCardTitleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = productFlowCardTitleView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0kl_res_0x7f0aad11);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TinyCardPriceView tinyCardPriceView = (TinyCardPriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.d = tinyCardPriceView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0kp_res_0x7f0aad15);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0kq_res_0x7f0aad16);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.k = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0ks_res_0x7f0aad18);
        C0DU9.LJI(18, tinyCardPriceView.getMinPriceView());
        C0DU9.LJI(11, tinyCardPriceView.getSalesTextView());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0ko_res_0x7f0aad14);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        InflowFeedServiceView inflowFeedServiceView = (InflowFeedServiceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.e = inflowFeedServiceView;
        inflowFeedServiceView.setDividerDrawableRes(R.drawable.__res_0x7f0811b0);
        inflowFeedServiceView.setDesiredChildHeight(C357840Dtj.LIZIZ(12));
        inflowFeedServiceView.setTextSizeDP(10.0f);
        inflowFeedServiceView.setTextColor(ResourceHelper.Companion.getColor(context, R.color.__res_0x7f06083e));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0kf_res_0x7f0aad0b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        ProductFlowCardBuyButton productFlowCardBuyButton = (ProductFlowCardBuyButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.f = productFlowCardBuyButton;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0kn_res_0x7f0aad13);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.g = (SellPointView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        productFlowCardBuyButton.setRadius(C357840Dtj.LIZIZ(4));
        productFlowCardBuyButton.setText(R.string.__res_0x7f111735);
        C0D55.LIZJ(productFlowCardBuyButton, 2, 14.0f);
        productFlowCardTitleView.setTextStyle(false);
        productFlowCardTitleView.setTextAndIconSizeDP(14.0f);
        productFlowCardTitleView.setArrowStyleVisible(false);
        tinyCardPriceView.setSalesMarginLeft(C357840Dtj.LIZIZ(4));
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0km_res_0x7f0aad12);
        setStyle(1);
    }
}
