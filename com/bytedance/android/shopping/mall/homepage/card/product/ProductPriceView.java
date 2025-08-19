package com.bytedance.android.shopping.mall.homepage.card.product;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.ProductStyle;
import com.bytedance.android.shopping.mall.homepage.card.product.ProductTextWithImage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import defpackage.v2;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ProductPriceView extends LinearLayout {
    public int a;
    public final ProductTextView b;
    public final ProductTextView c;
    public final ProductTextView d;
    public final ProductTextView e;
    public final ProductTextView f;
    public final ProductTextView g;
    public final ProductTextView h;

    public static final class Companion {

        public static class PriceCommon implements Serializable {

            @SerializedName("price")
            public final PriceContent price;

            @SerializedName("price_above")
            public final ProductTextWithImage.Companion.TextBaseUIParams priceAbove;

            @SerializedName("price_label")
            public final ProductTextWithImage.Companion.TextBaseUIParams priceLabel;

            @SerializedName("sales_count")
            public final ProductTextWithImage.Companion.TextBaseUIParams salesCount;

            @SerializedName("show_tags")
            public final Boolean showTags;

            @SerializedName("style_enum")
            public final Integer styleEnum;

            public final PriceContent getPrice() {
                return this.price;
            }

            public final ProductTextWithImage.Companion.TextBaseUIParams getPriceAbove() {
                return this.priceAbove;
            }

            public final ProductTextWithImage.Companion.TextBaseUIParams getPriceLabel() {
                return this.priceLabel;
            }

            public final ProductTextWithImage.Companion.TextBaseUIParams getSalesCount() {
                return this.salesCount;
            }

            public final Boolean getShowTags() {
                return this.showTags;
            }

            public final Integer getStyleEnum() {
                return this.styleEnum;
            }

            public PriceCommon() {
                this(null, null, null, null, null, null);
            }

            public PriceCommon(PriceContent priceContent, ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams, ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams2, ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams3, Boolean bool, Integer num) {
                this.price = priceContent;
                this.priceAbove = textBaseUIParams;
                this.priceLabel = textBaseUIParams2;
                this.salesCount = textBaseUIParams3;
                this.showTags = bool;
                this.styleEnum = num;
            }
        }

        public static final class PriceContent {

            @SerializedName("decimals")
            public final ProductTextWithImage.Companion.TextBaseUIParams decimal;

            @SerializedName("integers")
            public final ProductTextWithImage.Companion.TextBaseUIParams integers;

            @SerializedName("client_style")
            public final ProductStyle style;

            @SerializedName("symbol")
            public final ProductTextWithImage.Companion.TextBaseUIParams symbol;

            @SerializedName("unit")
            public final ProductTextWithImage.Companion.TextBaseUIParams unit;

            public final PriceContent copy(ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams, ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams2, ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams3, ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams4, ProductStyle productStyle) {
                return new PriceContent(textBaseUIParams, textBaseUIParams2, textBaseUIParams3, textBaseUIParams4, productStyle);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof PriceContent)) {
                    return false;
                }
                PriceContent priceContent = (PriceContent) obj;
                return Intrinsics.areEqual(this.symbol, priceContent.symbol) && Intrinsics.areEqual(this.integers, priceContent.integers) && Intrinsics.areEqual(this.decimal, priceContent.decimal) && Intrinsics.areEqual(this.unit, priceContent.unit) && Intrinsics.areEqual(this.style, priceContent.style);
            }

            public int hashCode() {
                ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams = this.symbol;
                int iHashCode = (textBaseUIParams == null ? 0 : textBaseUIParams.hashCode()) * 31;
                ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams2 = this.integers;
                int iHashCode2 = (iHashCode + (textBaseUIParams2 == null ? 0 : textBaseUIParams2.hashCode())) * 31;
                ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams3 = this.decimal;
                int iHashCode3 = (iHashCode2 + (textBaseUIParams3 == null ? 0 : textBaseUIParams3.hashCode())) * 31;
                ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams4 = this.unit;
                int iHashCode4 = (iHashCode3 + (textBaseUIParams4 == null ? 0 : textBaseUIParams4.hashCode())) * 31;
                ProductStyle productStyle = this.style;
                return iHashCode4 + (productStyle != null ? productStyle.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PriceContent(symbol=");
                sb.append(this.symbol);
                sb.append(", integers=");
                sb.append(this.integers);
                sb.append(", decimal=");
                sb.append(this.decimal);
                sb.append(", unit=");
                sb.append(this.unit);
                sb.append(", style=");
                sb.append(this.style);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final ProductTextWithImage.Companion.TextBaseUIParams getDecimal() {
                return this.decimal;
            }

            public final ProductTextWithImage.Companion.TextBaseUIParams getIntegers() {
                return this.integers;
            }

            public final ProductStyle getStyle() {
                return this.style;
            }

            public final ProductTextWithImage.Companion.TextBaseUIParams getSymbol() {
                return this.symbol;
            }

            public final ProductTextWithImage.Companion.TextBaseUIParams getUnit() {
                return this.unit;
            }

            public PriceContent() {
                this(null, null, null, null, null);
            }

            public PriceContent(ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams, ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams2, ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams3, ProductTextWithImage.Companion.TextBaseUIParams textBaseUIParams4, ProductStyle productStyle) {
                this.symbol = textBaseUIParams;
                this.integers = textBaseUIParams2;
                this.decimal = textBaseUIParams3;
                this.unit = textBaseUIParams4;
                this.style = productStyle;
            }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.pro14.ProductPriceView", "com_bytedance_android_shopping_mall_homepage_card_product_ProductPriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ProductPriceView(Context context) {
        super(context);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ProductTextView productTextView = new ProductTextView(context2);
        productTextView.setText("¥");
        productTextView.setMaxLines(1);
        this.b = productTextView;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        ProductTextView productTextView2 = new ProductTextView(context3);
        productTextView2.setMaxLines(1);
        this.c = productTextView2;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        ProductTextView productTextView3 = new ProductTextView(context4);
        productTextView3.setMaxLines(1);
        this.d = productTextView3;
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        ProductTextView productTextView4 = new ProductTextView(context5);
        productTextView4.setMaxLines(1);
        this.e = productTextView4;
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        ProductTextView productTextView5 = new ProductTextView(context6);
        productTextView5.setMaxLines(1);
        this.f = productTextView5;
        Context context7 = getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        ProductTextView productTextView6 = new ProductTextView(context7);
        productTextView6.setMaxLines(1);
        this.g = productTextView6;
        Context context8 = getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
        ProductTextView productTextView7 = new ProductTextView(context8);
        productTextView7.setMaxLines(1);
        this.h = productTextView7;
        addView(productTextView, new LinearLayout.LayoutParams(-2, -2));
        addView(productTextView2, new LinearLayout.LayoutParams(-2, -2));
        addView(productTextView3, new LinearLayout.LayoutParams(-2, -2));
        addView(productTextView4, new LinearLayout.LayoutParams(-2, -2));
        addView(productTextView5, new LinearLayout.LayoutParams(-2, -2));
        addView(productTextView6, new LinearLayout.LayoutParams(-2, -2));
        addView(productTextView7, new LinearLayout.LayoutParams(-2, -2));
    }

    public final void LIZ(Companion.PriceCommon data) {
        ProductTextWithImage.Companion.TextBaseUIParams symbol;
        ProductTextWithImage.Companion.TextBaseUIParams integers;
        ProductTextWithImage.Companion.TextBaseUIParams decimal;
        float fFloatValue;
        ProductStyle style;
        Float fontSize;
        ProductStyle style2;
        Intrinsics.checkNotNullParameter(data, "data");
        ProductTextView productTextView = this.b;
        Companion.PriceContent price = data.getPrice();
        ProductTextWithImage.Companion.TextBaseUIParams unit = null;
        if (price != null) {
            symbol = price.getSymbol();
        } else {
            symbol = null;
        }
        productTextView.getClass();
        if (symbol != null && (style2 = symbol.getStyle()) != null) {
            productTextView.LJIL(style2);
            productTextView.LJIJJ(style2);
        }
        ProductTextView productTextView2 = this.c;
        Companion.PriceContent price2 = data.getPrice();
        if (price2 != null) {
            integers = price2.getIntegers();
        } else {
            integers = null;
        }
        productTextView2.LJIJJLI(integers);
        ProductTextView productTextView3 = this.d;
        Companion.PriceContent price3 = data.getPrice();
        if (price3 != null) {
            decimal = price3.getDecimal();
        } else {
            decimal = null;
        }
        productTextView3.LJIJJLI(decimal);
        ProductTextView productTextView4 = this.e;
        Companion.PriceContent price4 = data.getPrice();
        if (price4 != null) {
            unit = price4.getUnit();
        }
        productTextView4.LJIJJLI(unit);
        this.f.LJIJJLI(data.getPriceAbove());
        this.g.LJIJJLI(data.getPriceLabel());
        this.h.LJIJJLI(data.getSalesCount());
        ProductTextWithImage.Companion.TextBaseUIParams salesCount = data.getSalesCount();
        if (salesCount != null && (style = salesCount.getStyle()) != null && (fontSize = style.getFontSize()) != null) {
            fFloatValue = fontSize.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        this.a = (int) fFloatValue;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getChildCount() > 0 && Intrinsics.areEqual(getChildAt(getChildCount() - 1), this.h)) {
            while (this.a >= 10 && this.h.getPaint().measureText(this.h.getText().toString()) > this.h.getMeasuredWidth()) {
                int i3 = this.a - 1;
                this.a = i3;
                if (i3 < 10) {
                    this.h.setVisibility(8);
                } else {
                    ProductTextView productTextView = this.h;
                    ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
                    Integer numValueOf = Integer.valueOf(i3);
                    Context context = getContext();
                    eCDensityUtil.getClass();
                    productTextView.setTextSize(1, ECDensityUtil.LIZIZ(numValueOf, context));
                }
            }
        }
    }

    public ProductPriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ProductTextView productTextView = new ProductTextView(context2);
        productTextView.setText("¥");
        productTextView.setMaxLines(1);
        this.b = productTextView;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        ProductTextView productTextView2 = new ProductTextView(context3);
        productTextView2.setMaxLines(1);
        this.c = productTextView2;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        ProductTextView productTextView3 = new ProductTextView(context4);
        productTextView3.setMaxLines(1);
        this.d = productTextView3;
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        ProductTextView productTextView4 = new ProductTextView(context5);
        productTextView4.setMaxLines(1);
        this.e = productTextView4;
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        ProductTextView productTextView5 = new ProductTextView(context6);
        productTextView5.setMaxLines(1);
        this.f = productTextView5;
        Context context7 = getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        ProductTextView productTextView6 = new ProductTextView(context7);
        productTextView6.setMaxLines(1);
        this.g = productTextView6;
        Context context8 = getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
        ProductTextView productTextView7 = new ProductTextView(context8);
        productTextView7.setMaxLines(1);
        this.h = productTextView7;
        addView(productTextView, new LinearLayout.LayoutParams(-2, -2));
        addView(productTextView2, new LinearLayout.LayoutParams(-2, -2));
        addView(productTextView3, new LinearLayout.LayoutParams(-2, -2));
        addView(productTextView4, new LinearLayout.LayoutParams(-2, -2));
        addView(productTextView5, new LinearLayout.LayoutParams(-2, -2));
        addView(productTextView6, new LinearLayout.LayoutParams(-2, -2));
        addView(productTextView7, new LinearLayout.LayoutParams(-2, -2));
    }
}
