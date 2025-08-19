package com.bytedance.android.shopping.mall.homepage.card.common;

import com.bytedance.android.shopping.mall.homepage.card.product.ProductPriceView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CommonData {

    public static final class ElementStyle {

        @SerializedName("arrive_time_icon_layout")
        public final LayoutStyle arriveTimeIconLayout;

        @SerializedName("arrive_time_text_layout")
        public final LayoutStyle arriveTimeTextLayout;

        @SerializedName("arrive_time_text_style")
        public final CusTextStyle arriveTimeTextStyle;

        @SerializedName("avatar_layout")
        public final LayoutStyle avatarLayout;

        @SerializedName("coin_icon_layout")
        public final LayoutStyle coinIconLayout;

        @SerializedName("coin_layout")
        public final LayoutStyle coinLayout;

        @SerializedName("coin_style")
        public final CusTextStyle coinStyle;

        @SerializedName("dark_mode_enable")
        public final boolean darkModeEnable;

        @SerializedName("height")
        public final Double height;

        @SerializedName("hot_icon_style")
        public final CommonColorStyle hotIconStyle;

        @SerializedName("hot_icon_layout")
        public final LayoutStyle hotLayout;

        @SerializedName("hot_text_style")
        public final CusTextStyle hotTextStyle;

        @SerializedName("info_layout")
        public final LayoutStyle infoLayout;

        @SerializedName("live_header_enter_icon_layout")
        public final LayoutStyle liveHeaderEnterIconLayout;

        @SerializedName("live_header_state_style")
        public final CusTextStyle liveHeaderStateStyle;

        @SerializedName("logo_icon_layout")
        public final LayoutStyle logoLayout;

        @SerializedName("logo_text_layout")
        public final LayoutStyle logoTextLayout;

        @SerializedName("logo_text_style")
        public final CusTextStyle logoTextStyle;

        @SerializedName("mask_style")
        public final MaskStyle maskStyle;

        @SerializedName("price")
        public final ProductPriceView.Companion.PriceContent price;

        @SerializedName("red_packet_layout")
        public final LayoutStyle redPacketLayout;

        @SerializedName("user_text_style")
        public final CusTextStyle userTextStyle;

        @SerializedName("video_title_layout")
        public final LayoutStyle videoTitleLayout;

        @SerializedName("video_title_style")
        public final CusTextStyle videoTitleStyle;

        @SerializedName("view_style")
        public final CommonColorStyle viewStyle;

        public final ElementStyle copy(LayoutStyle layoutStyle, LayoutStyle layoutStyle2, CusTextStyle cusTextStyle, LayoutStyle layoutStyle3, LayoutStyle layoutStyle4, CusTextStyle cusTextStyle2, LayoutStyle layoutStyle5, CusTextStyle cusTextStyle3, LayoutStyle layoutStyle6, CusTextStyle cusTextStyle4, LayoutStyle layoutStyle7, LayoutStyle layoutStyle8, CusTextStyle cusTextStyle5, MaskStyle maskStyle, Double d, CommonColorStyle commonColorStyle, CommonColorStyle commonColorStyle2, boolean z, LayoutStyle layoutStyle9, ProductPriceView.Companion.PriceContent priceContent, CusTextStyle cusTextStyle6, LayoutStyle layoutStyle10, LayoutStyle layoutStyle11, CusTextStyle cusTextStyle7, LayoutStyle layoutStyle12) {
            return new ElementStyle(layoutStyle, layoutStyle2, cusTextStyle, layoutStyle3, layoutStyle4, cusTextStyle2, layoutStyle5, cusTextStyle3, layoutStyle6, cusTextStyle4, layoutStyle7, layoutStyle8, cusTextStyle5, maskStyle, d, commonColorStyle, commonColorStyle2, z, layoutStyle9, priceContent, cusTextStyle6, layoutStyle10, layoutStyle11, cusTextStyle7, layoutStyle12);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ElementStyle)) {
                return false;
            }
            ElementStyle elementStyle = (ElementStyle) obj;
            return Intrinsics.areEqual(this.infoLayout, elementStyle.infoLayout) && Intrinsics.areEqual(this.avatarLayout, elementStyle.avatarLayout) && Intrinsics.areEqual(this.userTextStyle, elementStyle.userTextStyle) && Intrinsics.areEqual(this.logoLayout, elementStyle.logoLayout) && Intrinsics.areEqual(this.logoTextLayout, elementStyle.logoTextLayout) && Intrinsics.areEqual(this.logoTextStyle, elementStyle.logoTextStyle) && Intrinsics.areEqual(this.hotLayout, elementStyle.hotLayout) && Intrinsics.areEqual(this.hotTextStyle, elementStyle.hotTextStyle) && Intrinsics.areEqual(this.arriveTimeIconLayout, elementStyle.arriveTimeIconLayout) && Intrinsics.areEqual(this.arriveTimeTextStyle, elementStyle.arriveTimeTextStyle) && Intrinsics.areEqual(this.arriveTimeTextLayout, elementStyle.arriveTimeTextLayout) && Intrinsics.areEqual(this.videoTitleLayout, elementStyle.videoTitleLayout) && Intrinsics.areEqual(this.videoTitleStyle, elementStyle.videoTitleStyle) && Intrinsics.areEqual(this.maskStyle, elementStyle.maskStyle) && Intrinsics.areEqual((Object) this.height, (Object) elementStyle.height) && Intrinsics.areEqual(this.hotIconStyle, elementStyle.hotIconStyle) && Intrinsics.areEqual(this.viewStyle, elementStyle.viewStyle) && this.darkModeEnable == elementStyle.darkModeEnable && Intrinsics.areEqual(this.redPacketLayout, elementStyle.redPacketLayout) && Intrinsics.areEqual(this.price, elementStyle.price) && Intrinsics.areEqual(this.liveHeaderStateStyle, elementStyle.liveHeaderStateStyle) && Intrinsics.areEqual(this.liveHeaderEnterIconLayout, elementStyle.liveHeaderEnterIconLayout) && Intrinsics.areEqual(this.coinLayout, elementStyle.coinLayout) && Intrinsics.areEqual(this.coinStyle, elementStyle.coinStyle) && Intrinsics.areEqual(this.coinIconLayout, elementStyle.coinIconLayout);
        }

        public int hashCode() {
            LayoutStyle layoutStyle = this.infoLayout;
            int iHashCode = (layoutStyle == null ? 0 : layoutStyle.hashCode()) * 31;
            LayoutStyle layoutStyle2 = this.avatarLayout;
            int iHashCode2 = (iHashCode + (layoutStyle2 == null ? 0 : layoutStyle2.hashCode())) * 31;
            CusTextStyle cusTextStyle = this.userTextStyle;
            int iHashCode3 = (iHashCode2 + (cusTextStyle == null ? 0 : cusTextStyle.hashCode())) * 31;
            LayoutStyle layoutStyle3 = this.logoLayout;
            int iHashCode4 = (iHashCode3 + (layoutStyle3 == null ? 0 : layoutStyle3.hashCode())) * 31;
            LayoutStyle layoutStyle4 = this.logoTextLayout;
            int iHashCode5 = (iHashCode4 + (layoutStyle4 == null ? 0 : layoutStyle4.hashCode())) * 31;
            CusTextStyle cusTextStyle2 = this.logoTextStyle;
            int iHashCode6 = (iHashCode5 + (cusTextStyle2 == null ? 0 : cusTextStyle2.hashCode())) * 31;
            LayoutStyle layoutStyle5 = this.hotLayout;
            int iHashCode7 = (iHashCode6 + (layoutStyle5 == null ? 0 : layoutStyle5.hashCode())) * 31;
            CusTextStyle cusTextStyle3 = this.hotTextStyle;
            int iHashCode8 = (iHashCode7 + (cusTextStyle3 == null ? 0 : cusTextStyle3.hashCode())) * 31;
            LayoutStyle layoutStyle6 = this.arriveTimeIconLayout;
            int iHashCode9 = (iHashCode8 + (layoutStyle6 == null ? 0 : layoutStyle6.hashCode())) * 31;
            CusTextStyle cusTextStyle4 = this.arriveTimeTextStyle;
            int iHashCode10 = (iHashCode9 + (cusTextStyle4 == null ? 0 : cusTextStyle4.hashCode())) * 31;
            LayoutStyle layoutStyle7 = this.arriveTimeTextLayout;
            int iHashCode11 = (iHashCode10 + (layoutStyle7 == null ? 0 : layoutStyle7.hashCode())) * 31;
            LayoutStyle layoutStyle8 = this.videoTitleLayout;
            int iHashCode12 = (iHashCode11 + (layoutStyle8 == null ? 0 : layoutStyle8.hashCode())) * 31;
            CusTextStyle cusTextStyle5 = this.videoTitleStyle;
            int iHashCode13 = (iHashCode12 + (cusTextStyle5 == null ? 0 : cusTextStyle5.hashCode())) * 31;
            MaskStyle maskStyle = this.maskStyle;
            int iHashCode14 = (iHashCode13 + (maskStyle == null ? 0 : maskStyle.hashCode())) * 31;
            Double d = this.height;
            int iHashCode15 = (iHashCode14 + (d == null ? 0 : d.hashCode())) * 31;
            CommonColorStyle commonColorStyle = this.hotIconStyle;
            int iHashCode16 = (iHashCode15 + (commonColorStyle == null ? 0 : commonColorStyle.hashCode())) * 31;
            CommonColorStyle commonColorStyle2 = this.viewStyle;
            int iHashCode17 = (((iHashCode16 + (commonColorStyle2 == null ? 0 : commonColorStyle2.hashCode())) * 31) + (this.darkModeEnable ? 1231 : 1237)) * 31;
            LayoutStyle layoutStyle9 = this.redPacketLayout;
            int iHashCode18 = (iHashCode17 + (layoutStyle9 == null ? 0 : layoutStyle9.hashCode())) * 31;
            ProductPriceView.Companion.PriceContent priceContent = this.price;
            int iHashCode19 = (iHashCode18 + (priceContent == null ? 0 : priceContent.hashCode())) * 31;
            CusTextStyle cusTextStyle6 = this.liveHeaderStateStyle;
            int iHashCode20 = (iHashCode19 + (cusTextStyle6 == null ? 0 : cusTextStyle6.hashCode())) * 31;
            LayoutStyle layoutStyle10 = this.liveHeaderEnterIconLayout;
            int iHashCode21 = (iHashCode20 + (layoutStyle10 == null ? 0 : layoutStyle10.hashCode())) * 31;
            LayoutStyle layoutStyle11 = this.coinLayout;
            int iHashCode22 = (iHashCode21 + (layoutStyle11 == null ? 0 : layoutStyle11.hashCode())) * 31;
            CusTextStyle cusTextStyle7 = this.coinStyle;
            int iHashCode23 = (iHashCode22 + (cusTextStyle7 == null ? 0 : cusTextStyle7.hashCode())) * 31;
            LayoutStyle layoutStyle12 = this.coinIconLayout;
            return iHashCode23 + (layoutStyle12 != null ? layoutStyle12.hashCode() : 0);
        }

        public String toString() {
            return "ElementStyle(infoLayout=" + this.infoLayout + ", avatarLayout=" + this.avatarLayout + ", userTextStyle=" + this.userTextStyle + ", logoLayout=" + this.logoLayout + ", logoTextLayout=" + this.logoTextLayout + ", logoTextStyle=" + this.logoTextStyle + ", hotLayout=" + this.hotLayout + ", hotTextStyle=" + this.hotTextStyle + ", arriveTimeIconLayout=" + this.arriveTimeIconLayout + ", arriveTimeTextStyle=" + this.arriveTimeTextStyle + ", arriveTimeTextLayout=" + this.arriveTimeTextLayout + ", videoTitleLayout=" + this.videoTitleLayout + ", videoTitleStyle=" + this.videoTitleStyle + ", maskStyle=" + this.maskStyle + ", height=" + this.height + ", hotIconStyle=" + this.hotIconStyle + ", viewStyle=" + this.viewStyle + ", darkModeEnable=" + this.darkModeEnable + ", redPacketLayout=" + this.redPacketLayout + ", price=" + this.price + ", liveHeaderStateStyle=" + this.liveHeaderStateStyle + ", liveHeaderEnterIconLayout=" + this.liveHeaderEnterIconLayout + ", coinLayout=" + this.coinLayout + ", coinStyle=" + this.coinStyle + ", coinIconLayout=" + this.coinIconLayout + ')';
        }

        public static final class CommonColorStyle {

            @SerializedName("color")
            public final String color;

            @SerializedName("color_dark")
            public final String colorDark;

            @SerializedName("color_light")
            public final String colorLight;

            public final CommonColorStyle copy(String str, String str2, String str3) {
                return new CommonColorStyle(str, str2, str3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof CommonColorStyle)) {
                    return false;
                }
                CommonColorStyle commonColorStyle = (CommonColorStyle) obj;
                return Intrinsics.areEqual(this.color, commonColorStyle.color) && Intrinsics.areEqual(this.colorDark, commonColorStyle.colorDark) && Intrinsics.areEqual(this.colorLight, commonColorStyle.colorLight);
            }

            public int hashCode() {
                String str = this.color;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.colorDark;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.colorLight;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommonColorStyle(color=");
                sb.append(this.color);
                sb.append(", colorDark=");
                sb.append(this.colorDark);
                sb.append(", colorLight=");
                sb.append(this.colorLight);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final String getColor() {
                return this.color;
            }

            public final String getColorDark() {
                return this.colorDark;
            }

            public final String getColorLight() {
                return this.colorLight;
            }

            public CommonColorStyle() {
                this(null, null, null);
            }

            public CommonColorStyle(String str, String str2, String str3) {
                this.color = str;
                this.colorDark = str2;
                this.colorLight = str3;
            }
        }

        public static final class CusTextStyle {

            @SerializedName("background_color")
            public final String backgroundColor;

            @SerializedName("background_color_to")
            public final String backgroundColorTo;

            @SerializedName("color")
            public final String color;

            @SerializedName("color_dark")
            public final String colorDark;

            @SerializedName("font_size")
            public final Integer fontSize;

            @SerializedName("font_weight")
            public final Integer fontWeight;

            public final CusTextStyle copy(String str, Integer num, Integer num2, String str2, String str3, String str4) {
                return new CusTextStyle(str, num, num2, str2, str3, str4);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof CusTextStyle)) {
                    return false;
                }
                CusTextStyle cusTextStyle = (CusTextStyle) obj;
                return Intrinsics.areEqual(this.color, cusTextStyle.color) && Intrinsics.areEqual(this.fontSize, cusTextStyle.fontSize) && Intrinsics.areEqual(this.fontWeight, cusTextStyle.fontWeight) && Intrinsics.areEqual(this.colorDark, cusTextStyle.colorDark) && Intrinsics.areEqual(this.backgroundColor, cusTextStyle.backgroundColor) && Intrinsics.areEqual(this.backgroundColorTo, cusTextStyle.backgroundColorTo);
            }

            public int hashCode() {
                String str = this.color;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                Integer num = this.fontSize;
                int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.fontWeight;
                int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
                String str2 = this.colorDark;
                int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.backgroundColor;
                int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.backgroundColorTo;
                return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CusTextStyle(color=");
                sb.append(this.color);
                sb.append(", fontSize=");
                sb.append(this.fontSize);
                sb.append(", fontWeight=");
                sb.append(this.fontWeight);
                sb.append(", colorDark=");
                sb.append(this.colorDark);
                sb.append(", backgroundColor=");
                sb.append(this.backgroundColor);
                sb.append(", backgroundColorTo=");
                sb.append(this.backgroundColorTo);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final String getBackgroundColor() {
                return this.backgroundColor;
            }

            public final String getBackgroundColorTo() {
                return this.backgroundColorTo;
            }

            public final String getColor() {
                return this.color;
            }

            public final String getColorDark() {
                return this.colorDark;
            }

            public final Integer getFontSize() {
                return this.fontSize;
            }

            public final Integer getFontWeight() {
                return this.fontWeight;
            }

            public CusTextStyle() {
                this(null, null, null, null, null, null);
            }

            public CusTextStyle(String str, Integer num, Integer num2, String str2, String str3, String str4) {
                this.color = str;
                this.fontSize = num;
                this.fontWeight = num2;
                this.colorDark = str2;
                this.backgroundColor = str3;
                this.backgroundColorTo = str4;
            }
        }

        public static final class LayoutStyle {

            @SerializedName("bottom")
            public final Double bottom;

            @SerializedName("height")
            public final Double height;

            @SerializedName("left")
            public final Double left;

            @SerializedName("radius")
            public final Double radius;

            @SerializedName("right")
            public final Double right;

            @SerializedName("top")
            public final Double top;

            @SerializedName("width")
            public final Double width;

            public final LayoutStyle copy(Double d, Double d2, Double d3, Double d4, Double d5, Double d6, Double d7) {
                return new LayoutStyle(d, d2, d3, d4, d5, d6, d7);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof LayoutStyle)) {
                    return false;
                }
                LayoutStyle layoutStyle = (LayoutStyle) obj;
                return Intrinsics.areEqual((Object) this.top, (Object) layoutStyle.top) && Intrinsics.areEqual((Object) this.bottom, (Object) layoutStyle.bottom) && Intrinsics.areEqual((Object) this.left, (Object) layoutStyle.left) && Intrinsics.areEqual((Object) this.right, (Object) layoutStyle.right) && Intrinsics.areEqual((Object) this.width, (Object) layoutStyle.width) && Intrinsics.areEqual((Object) this.height, (Object) layoutStyle.height) && Intrinsics.areEqual((Object) this.radius, (Object) layoutStyle.radius);
            }

            public int hashCode() {
                Double d = this.top;
                int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
                Double d2 = this.bottom;
                int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
                Double d3 = this.left;
                int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
                Double d4 = this.right;
                int iHashCode4 = (iHashCode3 + (d4 == null ? 0 : d4.hashCode())) * 31;
                Double d5 = this.width;
                int iHashCode5 = (iHashCode4 + (d5 == null ? 0 : d5.hashCode())) * 31;
                Double d6 = this.height;
                int iHashCode6 = (iHashCode5 + (d6 == null ? 0 : d6.hashCode())) * 31;
                Double d7 = this.radius;
                return iHashCode6 + (d7 != null ? d7.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LayoutStyle(top=");
                sb.append(this.top);
                sb.append(", bottom=");
                sb.append(this.bottom);
                sb.append(", left=");
                sb.append(this.left);
                sb.append(", right=");
                sb.append(this.right);
                sb.append(", width=");
                sb.append(this.width);
                sb.append(", height=");
                sb.append(this.height);
                sb.append(", radius=");
                sb.append(this.radius);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final Double getBottom() {
                return this.bottom;
            }

            public final Double getHeight() {
                return this.height;
            }

            public final Double getLeft() {
                return this.left;
            }

            public final Double getRadius() {
                return this.radius;
            }

            public final Double getRight() {
                return this.right;
            }

            public final Double getTop() {
                return this.top;
            }

            public final Double getWidth() {
                return this.width;
            }

            public LayoutStyle() {
                this(null, null, null, null, null, null, null);
            }

            public LayoutStyle(Double d, Double d2, Double d3, Double d4, Double d5, Double d6, Double d7) {
                this.top = d;
                this.bottom = d2;
                this.left = d3;
                this.right = d4;
                this.width = d5;
                this.height = d6;
                this.radius = d7;
            }
        }

        public static final class MaskStyle {

            @SerializedName("color_from")
            public final String colorFrom;

            @SerializedName("color_to")
            public final String colorTo;

            @SerializedName("height")
            public final Double height;

            public final MaskStyle copy(Double d, String str, String str2) {
                return new MaskStyle(d, str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MaskStyle)) {
                    return false;
                }
                MaskStyle maskStyle = (MaskStyle) obj;
                return Intrinsics.areEqual((Object) this.height, (Object) maskStyle.height) && Intrinsics.areEqual(this.colorFrom, maskStyle.colorFrom) && Intrinsics.areEqual(this.colorTo, maskStyle.colorTo);
            }

            public int hashCode() {
                Double d = this.height;
                int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
                String str = this.colorFrom;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.colorTo;
                return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MaskStyle(height=");
                sb.append(this.height);
                sb.append(", colorFrom=");
                sb.append(this.colorFrom);
                sb.append(", colorTo=");
                sb.append(this.colorTo);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final String getColorFrom() {
                return this.colorFrom;
            }

            public final String getColorTo() {
                return this.colorTo;
            }

            public final Double getHeight() {
                return this.height;
            }

            public MaskStyle() {
                this(null, null, null);
            }

            public MaskStyle(Double d, String str, String str2) {
                this.height = d;
                this.colorFrom = str;
                this.colorTo = str2;
            }
        }

        public final LayoutStyle getArriveTimeIconLayout() {
            return this.arriveTimeIconLayout;
        }

        public final LayoutStyle getArriveTimeTextLayout() {
            return this.arriveTimeTextLayout;
        }

        public final CusTextStyle getArriveTimeTextStyle() {
            return this.arriveTimeTextStyle;
        }

        public final LayoutStyle getAvatarLayout() {
            return this.avatarLayout;
        }

        public final LayoutStyle getCoinIconLayout() {
            return this.coinIconLayout;
        }

        public final LayoutStyle getCoinLayout() {
            return this.coinLayout;
        }

        public final CusTextStyle getCoinStyle() {
            return this.coinStyle;
        }

        public final boolean getDarkModeEnable() {
            return this.darkModeEnable;
        }

        public final Double getHeight() {
            return this.height;
        }

        public final CommonColorStyle getHotIconStyle() {
            return this.hotIconStyle;
        }

        public final LayoutStyle getHotLayout() {
            return this.hotLayout;
        }

        public final CusTextStyle getHotTextStyle() {
            return this.hotTextStyle;
        }

        public final LayoutStyle getInfoLayout() {
            return this.infoLayout;
        }

        public final LayoutStyle getLiveHeaderEnterIconLayout() {
            return this.liveHeaderEnterIconLayout;
        }

        public final CusTextStyle getLiveHeaderStateStyle() {
            return this.liveHeaderStateStyle;
        }

        public final LayoutStyle getLogoLayout() {
            return this.logoLayout;
        }

        public final LayoutStyle getLogoTextLayout() {
            return this.logoTextLayout;
        }

        public final CusTextStyle getLogoTextStyle() {
            return this.logoTextStyle;
        }

        public final MaskStyle getMaskStyle() {
            return this.maskStyle;
        }

        public final ProductPriceView.Companion.PriceContent getPrice() {
            return this.price;
        }

        public final LayoutStyle getRedPacketLayout() {
            return this.redPacketLayout;
        }

        public final CusTextStyle getUserTextStyle() {
            return this.userTextStyle;
        }

        public final LayoutStyle getVideoTitleLayout() {
            return this.videoTitleLayout;
        }

        public final CusTextStyle getVideoTitleStyle() {
            return this.videoTitleStyle;
        }

        public final CommonColorStyle getViewStyle() {
            return this.viewStyle;
        }

        public ElementStyle() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null);
        }

        public ElementStyle(LayoutStyle layoutStyle, LayoutStyle layoutStyle2, CusTextStyle cusTextStyle, LayoutStyle layoutStyle3, LayoutStyle layoutStyle4, CusTextStyle cusTextStyle2, LayoutStyle layoutStyle5, CusTextStyle cusTextStyle3, LayoutStyle layoutStyle6, CusTextStyle cusTextStyle4, LayoutStyle layoutStyle7, LayoutStyle layoutStyle8, CusTextStyle cusTextStyle5, MaskStyle maskStyle, Double d, CommonColorStyle commonColorStyle, CommonColorStyle commonColorStyle2, boolean z, LayoutStyle layoutStyle9, ProductPriceView.Companion.PriceContent priceContent, CusTextStyle cusTextStyle6, LayoutStyle layoutStyle10, LayoutStyle layoutStyle11, CusTextStyle cusTextStyle7, LayoutStyle layoutStyle12) {
            this.infoLayout = layoutStyle;
            this.avatarLayout = layoutStyle2;
            this.userTextStyle = cusTextStyle;
            this.logoLayout = layoutStyle3;
            this.logoTextLayout = layoutStyle4;
            this.logoTextStyle = cusTextStyle2;
            this.hotLayout = layoutStyle5;
            this.hotTextStyle = cusTextStyle3;
            this.arriveTimeIconLayout = layoutStyle6;
            this.arriveTimeTextStyle = cusTextStyle4;
            this.arriveTimeTextLayout = layoutStyle7;
            this.videoTitleLayout = layoutStyle8;
            this.videoTitleStyle = cusTextStyle5;
            this.maskStyle = maskStyle;
            this.height = d;
            this.hotIconStyle = commonColorStyle;
            this.viewStyle = commonColorStyle2;
            this.darkModeEnable = z;
            this.redPacketLayout = layoutStyle9;
            this.price = priceContent;
            this.liveHeaderStateStyle = cusTextStyle6;
            this.liveHeaderEnterIconLayout = layoutStyle10;
            this.coinLayout = layoutStyle11;
            this.coinStyle = cusTextStyle7;
            this.coinIconLayout = layoutStyle12;
        }
    }

    /* loaded from: classes53.dex */
    public static final class Product {

        @SerializedName("biz_kind")
        public final Integer bizKind;

        @SerializedName("campagin_sales")
        public final Integer campaginSales;

        @SerializedName("campagin_stock")
        public final Integer campaginStock;

        @SerializedName("commodity_type")
        public final Integer commodityType;

        @SerializedName("coupons")
        public final List<Object> coupons;

        @SerializedName("cover")
        public final UrlStruct cover;

        @SerializedName("cover_long")
        public final UrlStruct coverLong;

        @SerializedName("cover_recommend")
        public final UrlStruct coverRecommend;

        @SerializedName("decoration_param")
        public final DecorationParam decorationParam;

        @SerializedName(MiPushMessage.KEY_EXTRA)
        public final Extra extra;

        @SerializedName("icon_name")
        public final String iconName;

        @SerializedName("kol_id")
        public final String kolId;

        @SerializedName("link")
        public final String link;

        @SerializedName("platform_text_activity")
        public final MarketingFloors platformTextActivity;

        @SerializedName("price")
        public final Price price;

        @SerializedName("product_activity")
        public final ProductActivity productActivity;

        @SerializedName("product_icon")
        public final ProductIcon productIcon;

        @SerializedName("product_id")
        public final String productId;

        @SerializedName("promotion_id")
        public final String promotionId;

        @SerializedName("rec_reason")
        public final RecReason recReason;

        @SerializedName("recommend_info")
        public final String recommendInfo;

        @SerializedName("sales")
        public final Integer sales;

        @SerializedName("sec_kol_id")
        public final String secKolId;

        @SerializedName("shop_info")
        public final ShopInfo shopInfo;

        @SerializedName("tags")
        public final List<TagItem> tags;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public final String title;

        public static final class RecReason {

            @SerializedName(MiPushMessage.KEY_CONTENT)
            public final String content;

            @SerializedName("cover")
            public final Cover cover;

            @SerializedName("link")
            public final String link;

            @SerializedName("rank_id")
            public final String rankId;

            @SerializedName("selling_points_info")
            public final String sellingPointsInfo;

            @SerializedName("type")
            public final Integer type;

            @SerializedName("type_name")
            public final String typeName;

            public final RecReason copy(Integer num, String str, Cover cover, String str2, String str3, String str4, String str5) {
                return new RecReason(num, str, cover, str2, str3, str4, str5);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof RecReason)) {
                    return false;
                }
                RecReason recReason = (RecReason) obj;
                return Intrinsics.areEqual(this.type, recReason.type) && Intrinsics.areEqual(this.content, recReason.content) && Intrinsics.areEqual(this.cover, recReason.cover) && Intrinsics.areEqual(this.rankId, recReason.rankId) && Intrinsics.areEqual(this.typeName, recReason.typeName) && Intrinsics.areEqual(this.sellingPointsInfo, recReason.sellingPointsInfo) && Intrinsics.areEqual(this.link, recReason.link);
            }

            public int hashCode() {
                Integer num = this.type;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.content;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                Cover cover = this.cover;
                int iHashCode3 = (iHashCode2 + (cover == null ? 0 : cover.hashCode())) * 31;
                String str2 = this.rankId;
                int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.typeName;
                int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.sellingPointsInfo;
                int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.link;
                return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RecReason(type=");
                sb.append(this.type);
                sb.append(", content=");
                sb.append(this.content);
                sb.append(", cover=");
                sb.append(this.cover);
                sb.append(", rankId=");
                sb.append(this.rankId);
                sb.append(", typeName=");
                sb.append(this.typeName);
                sb.append(", sellingPointsInfo=");
                sb.append(this.sellingPointsInfo);
                sb.append(", link=");
                sb.append(this.link);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            /* loaded from: classes.dex */
            public static final class Cover {

                @SerializedName("height")
                public final Integer height;

                @SerializedName("uri")
                public final String uri;

                @SerializedName("url_list")
                public final List<String> urlList;

                @SerializedName("width")
                public final Integer width;

                public final Cover copy(String str, List<String> list, Integer num, Integer num2) {
                    return new Cover(str, list, num, num2);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Cover)) {
                        return false;
                    }
                    Cover cover = (Cover) obj;
                    return Intrinsics.areEqual(this.uri, cover.uri) && Intrinsics.areEqual(this.urlList, cover.urlList) && Intrinsics.areEqual(this.width, cover.width) && Intrinsics.areEqual(this.height, cover.height);
                }

                public int hashCode() {
                    String str = this.uri;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    List<String> list = this.urlList;
                    int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
                    Integer num = this.width;
                    int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
                    Integer num2 = this.height;
                    return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
                }

                public String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Cover(uri=");
                    sb.append(this.uri);
                    sb.append(", urlList=");
                    sb.append(this.urlList);
                    sb.append(", width=");
                    sb.append(this.width);
                    sb.append(", height=");
                    sb.append(this.height);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }

                public final Integer getHeight() {
                    return this.height;
                }

                public final String getUri() {
                    return this.uri;
                }

                public final List<String> getUrlList() {
                    return this.urlList;
                }

                public final Integer getWidth() {
                    return this.width;
                }

                public Cover() {
                    this(null, null, null, null);
                }

                public Cover(String str, List<String> list, Integer num, Integer num2) {
                    this.uri = str;
                    this.urlList = list;
                    this.width = num;
                    this.height = num2;
                }
            }

            public final String getContent() {
                return this.content;
            }

            public final Cover getCover() {
                return this.cover;
            }

            public final String getLink() {
                return this.link;
            }

            public final String getRankId() {
                return this.rankId;
            }

            public final String getSellingPointsInfo() {
                return this.sellingPointsInfo;
            }

            public final Integer getType() {
                return this.type;
            }

            public final String getTypeName() {
                return this.typeName;
            }

            public RecReason() {
                this(null, null, null, null, null, null, null);
            }

            public final String getReasonTypeString() {
                Integer num = this.type;
                if (num != null) {
                    if (num.intValue() == 3) {
                        return "follow_recommend";
                    }
                    if (num.intValue() == 1) {
                        return "history";
                    }
                    if (num.intValue() == 2) {
                        return "good_comment_rate";
                    }
                    if (num.intValue() == 4) {
                        return "product_ranking";
                    }
                    return "";
                }
                return "";
            }

            public RecReason(Integer num, String str, Cover cover, String str2, String str3, String str4, String str5) {
                this.type = num;
                this.content = str;
                this.cover = cover;
                this.rankId = str2;
                this.typeName = str3;
                this.sellingPointsInfo = str4;
                this.link = str5;
            }
        }

        public final Product copy(String str, UrlStruct urlStruct, String str2, Integer num, List<TagItem> list, Price price, String str3, String str4, String str5, Integer num2, String str6, ProductActivity productActivity, RecReason recReason, Integer num3, ProductIcon productIcon, String str7, Extra extra, Integer num4, Integer num5, UrlStruct urlStruct2, UrlStruct urlStruct3, MarketingFloors marketingFloors, List<? extends Object> list2, ShopInfo shopInfo, String str8, DecorationParam decorationParam) {
            return new Product(str, urlStruct, str2, num, list, price, str3, str4, str5, num2, str6, productActivity, recReason, num3, productIcon, str7, extra, num4, num5, urlStruct2, urlStruct3, marketingFloors, list2, shopInfo, str8, decorationParam);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Product)) {
                return false;
            }
            Product product = (Product) obj;
            return Intrinsics.areEqual(this.productId, product.productId) && Intrinsics.areEqual(this.cover, product.cover) && Intrinsics.areEqual(this.title, product.title) && Intrinsics.areEqual(this.sales, product.sales) && Intrinsics.areEqual(this.tags, product.tags) && Intrinsics.areEqual(this.price, product.price) && Intrinsics.areEqual(this.kolId, product.kolId) && Intrinsics.areEqual(this.secKolId, product.secKolId) && Intrinsics.areEqual(this.promotionId, product.promotionId) && Intrinsics.areEqual(this.commodityType, product.commodityType) && Intrinsics.areEqual(this.recommendInfo, product.recommendInfo) && Intrinsics.areEqual(this.productActivity, product.productActivity) && Intrinsics.areEqual(this.recReason, product.recReason) && Intrinsics.areEqual(this.bizKind, product.bizKind) && Intrinsics.areEqual(this.productIcon, product.productIcon) && Intrinsics.areEqual(this.iconName, product.iconName) && Intrinsics.areEqual(this.extra, product.extra) && Intrinsics.areEqual(this.campaginSales, product.campaginSales) && Intrinsics.areEqual(this.campaginStock, product.campaginStock) && Intrinsics.areEqual(this.coverLong, product.coverLong) && Intrinsics.areEqual(this.coverRecommend, product.coverRecommend) && Intrinsics.areEqual(this.platformTextActivity, product.platformTextActivity) && Intrinsics.areEqual(this.coupons, product.coupons) && Intrinsics.areEqual(this.shopInfo, product.shopInfo) && Intrinsics.areEqual(this.link, product.link) && Intrinsics.areEqual(this.decorationParam, product.decorationParam);
        }

        public int hashCode() {
            String str = this.productId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            UrlStruct urlStruct = this.cover;
            int iHashCode2 = (iHashCode + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
            String str2 = this.title;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.sales;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            List<TagItem> list = this.tags;
            int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
            Price price = this.price;
            int iHashCode6 = (iHashCode5 + (price == null ? 0 : price.hashCode())) * 31;
            String str3 = this.kolId;
            int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.secKolId;
            int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.promotionId;
            int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Integer num2 = this.commodityType;
            int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str6 = this.recommendInfo;
            int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
            ProductActivity productActivity = this.productActivity;
            int iHashCode12 = (iHashCode11 + (productActivity == null ? 0 : productActivity.hashCode())) * 31;
            RecReason recReason = this.recReason;
            int iHashCode13 = (iHashCode12 + (recReason == null ? 0 : recReason.hashCode())) * 31;
            Integer num3 = this.bizKind;
            int iHashCode14 = (iHashCode13 + (num3 == null ? 0 : num3.hashCode())) * 31;
            ProductIcon productIcon = this.productIcon;
            int iHashCode15 = (iHashCode14 + (productIcon == null ? 0 : productIcon.hashCode())) * 31;
            String str7 = this.iconName;
            int iHashCode16 = (iHashCode15 + (str7 == null ? 0 : str7.hashCode())) * 31;
            Extra extra = this.extra;
            int iHashCode17 = (iHashCode16 + (extra == null ? 0 : extra.hashCode())) * 31;
            Integer num4 = this.campaginSales;
            int iHashCode18 = (iHashCode17 + (num4 == null ? 0 : num4.hashCode())) * 31;
            Integer num5 = this.campaginStock;
            int iHashCode19 = (iHashCode18 + (num5 == null ? 0 : num5.hashCode())) * 31;
            UrlStruct urlStruct2 = this.coverLong;
            int iHashCode20 = (iHashCode19 + (urlStruct2 == null ? 0 : urlStruct2.hashCode())) * 31;
            UrlStruct urlStruct3 = this.coverRecommend;
            int iHashCode21 = (iHashCode20 + (urlStruct3 == null ? 0 : urlStruct3.hashCode())) * 31;
            MarketingFloors marketingFloors = this.platformTextActivity;
            int iHashCode22 = (iHashCode21 + (marketingFloors == null ? 0 : marketingFloors.hashCode())) * 31;
            List<Object> list2 = this.coupons;
            int iHashCode23 = (iHashCode22 + (list2 == null ? 0 : list2.hashCode())) * 31;
            ShopInfo shopInfo = this.shopInfo;
            int iHashCode24 = (iHashCode23 + (shopInfo == null ? 0 : shopInfo.hashCode())) * 31;
            String str8 = this.link;
            int iHashCode25 = (iHashCode24 + (str8 == null ? 0 : str8.hashCode())) * 31;
            DecorationParam decorationParam = this.decorationParam;
            return iHashCode25 + (decorationParam != null ? decorationParam.hashCode() : 0);
        }

        public String toString() {
            return "Product(productId=" + this.productId + ", cover=" + this.cover + ", title=" + this.title + ", sales=" + this.sales + ", tags=" + this.tags + ", price=" + this.price + ", kolId=" + this.kolId + ", secKolId=" + this.secKolId + ", promotionId=" + this.promotionId + ", commodityType=" + this.commodityType + ", recommendInfo=" + this.recommendInfo + ", productActivity=" + this.productActivity + ", recReason=" + this.recReason + ", bizKind=" + this.bizKind + ", productIcon=" + this.productIcon + ", iconName=" + this.iconName + ", extra=" + this.extra + ", campaginSales=" + this.campaginSales + ", campaginStock=" + this.campaginStock + ", coverLong=" + this.coverLong + ", coverRecommend=" + this.coverRecommend + ", platformTextActivity=" + this.platformTextActivity + ", coupons=" + this.coupons + ", shopInfo=" + this.shopInfo + ", link=" + this.link + ", decorationParam=" + this.decorationParam + ')';
        }

        public static final class DecorationParam {

            @SerializedName("show_border")
            public Boolean showBorder;

            @SerializedName("tag_text")
            public final String tagText;

            public final DecorationParam copy(Boolean bool, String str) {
                return new DecorationParam(bool, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof DecorationParam)) {
                    return false;
                }
                DecorationParam decorationParam = (DecorationParam) obj;
                return Intrinsics.areEqual(this.showBorder, decorationParam.showBorder) && Intrinsics.areEqual(this.tagText, decorationParam.tagText);
            }

            public int hashCode() {
                Boolean bool = this.showBorder;
                int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
                String str = this.tagText;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DecorationParam(showBorder=");
                sb.append(this.showBorder);
                sb.append(", tagText=");
                sb.append(this.tagText);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final Boolean getShowBorder() {
                return this.showBorder;
            }

            public final String getTagText() {
                return this.tagText;
            }

            public DecorationParam() {
                this(null, null);
            }

            public final void setShowBorder(Boolean bool) {
                this.showBorder = bool;
            }

            public DecorationParam(Boolean bool, String str) {
                this.showBorder = bool;
                this.tagText = str;
            }
        }

        public static final class Extra {

            @SerializedName("cover_is_white_bg")
            public final Integer coverIsWhiteBg;

            @SerializedName("insurance_commodity_flag")
            public final Integer insuranceCommodityFlag;

            @SerializedName("is_live_current_product")
            public final String isLiveCurrentProduct;

            @SerializedName("is_smart_coverlong")
            public final boolean isSmartCoverlong;

            @SerializedName("similar_link")
            public final String similarLink;

            @SerializedName("title_type")
            public final Integer titleType;

            public final Extra copy(Integer num, String str, Integer num2, String str2, boolean z, Integer num3) {
                return new Extra(num, str, num2, str2, z, num3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Extra)) {
                    return false;
                }
                Extra extra = (Extra) obj;
                return Intrinsics.areEqual(this.insuranceCommodityFlag, extra.insuranceCommodityFlag) && Intrinsics.areEqual(this.similarLink, extra.similarLink) && Intrinsics.areEqual(this.coverIsWhiteBg, extra.coverIsWhiteBg) && Intrinsics.areEqual(this.isLiveCurrentProduct, extra.isLiveCurrentProduct) && this.isSmartCoverlong == extra.isSmartCoverlong && Intrinsics.areEqual(this.titleType, extra.titleType);
            }

            public int hashCode() {
                Integer num = this.insuranceCommodityFlag;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.similarLink;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                Integer num2 = this.coverIsWhiteBg;
                int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
                String str2 = this.isLiveCurrentProduct;
                int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.isSmartCoverlong ? 1231 : 1237)) * 31;
                Integer num3 = this.titleType;
                return iHashCode4 + (num3 != null ? num3.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Extra(insuranceCommodityFlag=");
                sb.append(this.insuranceCommodityFlag);
                sb.append(", similarLink=");
                sb.append(this.similarLink);
                sb.append(", coverIsWhiteBg=");
                sb.append(this.coverIsWhiteBg);
                sb.append(", isLiveCurrentProduct=");
                sb.append(this.isLiveCurrentProduct);
                sb.append(", isSmartCoverlong=");
                sb.append(this.isSmartCoverlong);
                sb.append(", titleType=");
                sb.append(this.titleType);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final Integer getCoverIsWhiteBg() {
                return this.coverIsWhiteBg;
            }

            public final Integer getInsuranceCommodityFlag() {
                return this.insuranceCommodityFlag;
            }

            public final String getSimilarLink() {
                return this.similarLink;
            }

            public final Integer getTitleType() {
                return this.titleType;
            }

            public final String isLiveCurrentProduct() {
                return this.isLiveCurrentProduct;
            }

            public final boolean isSmartCoverlong() {
                return this.isSmartCoverlong;
            }

            public Extra() {
                this(null, null, null, null, false, null);
            }

            public Extra(Integer num, String str, Integer num2, String str2, boolean z, Integer num3) {
                this.insuranceCommodityFlag = num;
                this.similarLink = str;
                this.coverIsWhiteBg = num2;
                this.isLiveCurrentProduct = str2;
                this.isSmartCoverlong = z;
                this.titleType = num3;
            }
        }

        /* loaded from: classes.dex */
        public static final class MarketingFloors {

            @SerializedName("icon")
            public final UrlStruct icon;

            @SerializedName(MiPushMessage.KEY_TITLE)
            public final String title;

            public final MarketingFloors copy(String str, UrlStruct urlStruct) {
                return new MarketingFloors(str, urlStruct);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MarketingFloors)) {
                    return false;
                }
                MarketingFloors marketingFloors = (MarketingFloors) obj;
                return Intrinsics.areEqual(this.title, marketingFloors.title) && Intrinsics.areEqual(this.icon, marketingFloors.icon);
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                UrlStruct urlStruct = this.icon;
                return iHashCode + (urlStruct != null ? urlStruct.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MarketingFloors(title=");
                sb.append(this.title);
                sb.append(", icon=");
                sb.append(this.icon);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final UrlStruct getIcon() {
                return this.icon;
            }

            public final String getTitle() {
                return this.title;
            }

            public MarketingFloors() {
                this(null, null);
            }

            public MarketingFloors(String str, UrlStruct urlStruct) {
                this.title = str;
                this.icon = urlStruct;
            }
        }

        public static final class Price {

            @SerializedName("hot_sale_sku_id")
            public final String hotSaleSkuId;

            @SerializedName("market_price")
            public final Integer marketPrice;

            @SerializedName("max_price")
            public final Integer maxPrice;

            @SerializedName("min_price")
            public final Integer minPrice;

            @SerializedName("type")
            public final Integer type;

            @SerializedName("type_text")
            public final String typeText;

            public final Price copy(Integer num, Integer num2, Integer num3, String str, Integer num4, String str2) {
                return new Price(num, num2, num3, str, num4, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Price)) {
                    return false;
                }
                Price price = (Price) obj;
                return Intrinsics.areEqual(this.minPrice, price.minPrice) && Intrinsics.areEqual(this.maxPrice, price.maxPrice) && Intrinsics.areEqual(this.marketPrice, price.marketPrice) && Intrinsics.areEqual(this.typeText, price.typeText) && Intrinsics.areEqual(this.type, price.type) && Intrinsics.areEqual(this.hotSaleSkuId, price.hotSaleSkuId);
            }

            public int hashCode() {
                Integer num = this.minPrice;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                Integer num2 = this.maxPrice;
                int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
                Integer num3 = this.marketPrice;
                int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
                String str = this.typeText;
                int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
                Integer num4 = this.type;
                int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
                String str2 = this.hotSaleSkuId;
                return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Price(minPrice=");
                sb.append(this.minPrice);
                sb.append(", maxPrice=");
                sb.append(this.maxPrice);
                sb.append(", marketPrice=");
                sb.append(this.marketPrice);
                sb.append(", typeText=");
                sb.append(this.typeText);
                sb.append(", type=");
                sb.append(this.type);
                sb.append(", hotSaleSkuId=");
                sb.append(this.hotSaleSkuId);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final String getHotSaleSkuId() {
                return this.hotSaleSkuId;
            }

            public final Integer getMarketPrice() {
                return this.marketPrice;
            }

            public final Integer getMaxPrice() {
                return this.maxPrice;
            }

            public final Integer getMinPrice() {
                return this.minPrice;
            }

            public final Integer getType() {
                return this.type;
            }

            public final String getTypeText() {
                return this.typeText;
            }

            public Price() {
                this(null, null, null, null, null, null);
            }

            public Price(Integer num, Integer num2, Integer num3, String str, Integer num4, String str2) {
                this.minPrice = num;
                this.maxPrice = num2;
                this.marketPrice = num3;
                this.typeText = str;
                this.type = num4;
                this.hotSaleSkuId = str2;
            }
        }

        /* loaded from: classes.dex */
        public static final class ProductActivity {

            @SerializedName("activity_conf_data")
            public final String activityConfData;

            @SerializedName("activity_type")
            public final Integer activityType;

            /* loaded from: classes53.dex */
            public static final class ProductActivityInfoData {

                @SerializedName("block_name")
                public final String blockName;

                @SerializedName("fe_logo")
                public final String feLogo;

                @SerializedName("inner_insert_obj")
                public final String innerInsertObj;

                @SerializedName("inner_insert_type")
                public final String innerInsertType;

                @SerializedName("inner_shop_url")
                public final String innerShopUrl;

                @SerializedName("inner_topic_info")
                public final InnerTopicInfo innerTopicInfo;

                @SerializedName("inner_type")
                public final String innerType;

                @SerializedName("link")
                public final String link;

                @SerializedName("product_activity_type")
                public final String productActivityType;

                @SerializedName("resource_id")
                public final String resourceId;

                @SerializedName("scene_id")
                public final String sceneId;

                @SerializedName("selling_points_info")
                public final String sellingPointsInfo;

                @SerializedName("style_data")
                public final StyleData styleData;

                @SerializedName("style_type")
                public final String styleType;

                @SerializedName("sub_title")
                public final String subTitle;

                @SerializedName(MiPushMessage.KEY_TITLE)
                public final String title;

                @SerializedName("topic_tag")
                public final String topicTag;

                public final ProductActivityInfoData copy(String str, String str2, String str3, String str4, StyleData styleData, String str5, String str6, String str7, String str8, String str9, String str10, String str11, InnerTopicInfo innerTopicInfo, String str12, String str13, String str14, String str15) {
                    return new ProductActivityInfoData(str, str2, str3, str4, styleData, str5, str6, str7, str8, str9, str10, str11, innerTopicInfo, str12, str13, str14, str15);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof ProductActivityInfoData)) {
                        return false;
                    }
                    ProductActivityInfoData productActivityInfoData = (ProductActivityInfoData) obj;
                    return Intrinsics.areEqual(this.productActivityType, productActivityInfoData.productActivityType) && Intrinsics.areEqual(this.title, productActivityInfoData.title) && Intrinsics.areEqual(this.subTitle, productActivityInfoData.subTitle) && Intrinsics.areEqual(this.styleType, productActivityInfoData.styleType) && Intrinsics.areEqual(this.styleData, productActivityInfoData.styleData) && Intrinsics.areEqual(this.feLogo, productActivityInfoData.feLogo) && Intrinsics.areEqual(this.innerShopUrl, productActivityInfoData.innerShopUrl) && Intrinsics.areEqual(this.innerInsertType, productActivityInfoData.innerInsertType) && Intrinsics.areEqual(this.innerInsertObj, productActivityInfoData.innerInsertObj) && Intrinsics.areEqual(this.link, productActivityInfoData.link) && Intrinsics.areEqual(this.resourceId, productActivityInfoData.resourceId) && Intrinsics.areEqual(this.sellingPointsInfo, productActivityInfoData.sellingPointsInfo) && Intrinsics.areEqual(this.innerTopicInfo, productActivityInfoData.innerTopicInfo) && Intrinsics.areEqual(this.topicTag, productActivityInfoData.topicTag) && Intrinsics.areEqual(this.innerType, productActivityInfoData.innerType) && Intrinsics.areEqual(this.blockName, productActivityInfoData.blockName) && Intrinsics.areEqual(this.sceneId, productActivityInfoData.sceneId);
                }

                public int hashCode() {
                    String str = this.productActivityType;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.title;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.subTitle;
                    int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                    String str4 = this.styleType;
                    int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                    StyleData styleData = this.styleData;
                    int iHashCode5 = (iHashCode4 + (styleData == null ? 0 : styleData.hashCode())) * 31;
                    String str5 = this.feLogo;
                    int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
                    String str6 = this.innerShopUrl;
                    int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
                    String str7 = this.innerInsertType;
                    int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
                    String str8 = this.innerInsertObj;
                    int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
                    String str9 = this.link;
                    int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
                    String str10 = this.resourceId;
                    int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
                    String str11 = this.sellingPointsInfo;
                    int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
                    InnerTopicInfo innerTopicInfo = this.innerTopicInfo;
                    int iHashCode13 = (iHashCode12 + (innerTopicInfo == null ? 0 : innerTopicInfo.hashCode())) * 31;
                    String str12 = this.topicTag;
                    int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
                    String str13 = this.innerType;
                    int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
                    String str14 = this.blockName;
                    int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
                    String str15 = this.sceneId;
                    return iHashCode16 + (str15 != null ? str15.hashCode() : 0);
                }

                public String toString() {
                    return "ProductActivityInfoData(productActivityType=" + this.productActivityType + ", title=" + this.title + ", subTitle=" + this.subTitle + ", styleType=" + this.styleType + ", styleData=" + this.styleData + ", feLogo=" + this.feLogo + ", innerShopUrl=" + this.innerShopUrl + ", innerInsertType=" + this.innerInsertType + ", innerInsertObj=" + this.innerInsertObj + ", link=" + this.link + ", resourceId=" + this.resourceId + ", sellingPointsInfo=" + this.sellingPointsInfo + ", innerTopicInfo=" + this.innerTopicInfo + ", topicTag=" + this.topicTag + ", innerType=" + this.innerType + ", blockName=" + this.blockName + ", sceneId=" + this.sceneId + ')';
                }

                public static final class InnerTopicInfo {

                    @SerializedName("label_type")
                    public final String labelType;

                    @SerializedName("schema_type")
                    public final String schemaType;

                    @SerializedName("topic_id")
                    public final String topicId;

                    @SerializedName("topic_text")
                    public final String topicText;

                    public final InnerTopicInfo copy(String str, String str2, String str3, String str4) {
                        return new InnerTopicInfo(str, str2, str3, str4);
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof InnerTopicInfo)) {
                            return false;
                        }
                        InnerTopicInfo innerTopicInfo = (InnerTopicInfo) obj;
                        return Intrinsics.areEqual(this.topicId, innerTopicInfo.topicId) && Intrinsics.areEqual(this.topicText, innerTopicInfo.topicText) && Intrinsics.areEqual(this.schemaType, innerTopicInfo.schemaType) && Intrinsics.areEqual(this.labelType, innerTopicInfo.labelType);
                    }

                    public int hashCode() {
                        String str = this.topicId;
                        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                        String str2 = this.topicText;
                        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                        String str3 = this.schemaType;
                        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                        String str4 = this.labelType;
                        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
                    }

                    public String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("InnerTopicInfo(topicId=");
                        sb.append(this.topicId);
                        sb.append(", topicText=");
                        sb.append(this.topicText);
                        sb.append(", schemaType=");
                        sb.append(this.schemaType);
                        sb.append(", labelType=");
                        sb.append(this.labelType);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    public final String getLabelType() {
                        return this.labelType;
                    }

                    public final String getSchemaType() {
                        return this.schemaType;
                    }

                    public final String getTopicId() {
                        return this.topicId;
                    }

                    public final String getTopicText() {
                        return this.topicText;
                    }

                    public InnerTopicInfo() {
                        this(null, null, null, null);
                    }

                    public InnerTopicInfo(String str, String str2, String str3, String str4) {
                        this.topicId = str;
                        this.topicText = str2;
                        this.schemaType = str3;
                        this.labelType = str4;
                    }
                }

                public static final class StyleData {

                    @SerializedName("fe_bgurl")
                    public final String feBgurl;

                    @SerializedName("fe_font_color")
                    public final String feFontColor;

                    @SerializedName("fe_logo_default")
                    public final String feLogoDefault;

                    @SerializedName("fe_topic_bgurl")
                    public final String feTopicBgurl;

                    @SerializedName("inner_bgurl")
                    public final String innerBgurl;

                    @SerializedName("inner_font_color")
                    public final String innerFontColor;

                    @SerializedName("topic_bgurl")
                    public final String topicBgurl;

                    public final StyleData copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
                        return new StyleData(str, str2, str3, str4, str5, str6, str7);
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof StyleData)) {
                            return false;
                        }
                        StyleData styleData = (StyleData) obj;
                        return Intrinsics.areEqual(this.feBgurl, styleData.feBgurl) && Intrinsics.areEqual(this.feFontColor, styleData.feFontColor) && Intrinsics.areEqual(this.feLogoDefault, styleData.feLogoDefault) && Intrinsics.areEqual(this.innerBgurl, styleData.innerBgurl) && Intrinsics.areEqual(this.innerFontColor, styleData.innerFontColor) && Intrinsics.areEqual(this.topicBgurl, styleData.topicBgurl) && Intrinsics.areEqual(this.feTopicBgurl, styleData.feTopicBgurl);
                    }

                    public int hashCode() {
                        String str = this.feBgurl;
                        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                        String str2 = this.feFontColor;
                        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                        String str3 = this.feLogoDefault;
                        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                        String str4 = this.innerBgurl;
                        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                        String str5 = this.innerFontColor;
                        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                        String str6 = this.topicBgurl;
                        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
                        String str7 = this.feTopicBgurl;
                        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
                    }

                    public String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("StyleData(feBgurl=");
                        sb.append(this.feBgurl);
                        sb.append(", feFontColor=");
                        sb.append(this.feFontColor);
                        sb.append(", feLogoDefault=");
                        sb.append(this.feLogoDefault);
                        sb.append(", innerBgurl=");
                        sb.append(this.innerBgurl);
                        sb.append(", innerFontColor=");
                        sb.append(this.innerFontColor);
                        sb.append(", topicBgurl=");
                        sb.append(this.topicBgurl);
                        sb.append(", feTopicBgurl=");
                        sb.append(this.feTopicBgurl);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    public final String getFeBgurl() {
                        return this.feBgurl;
                    }

                    public final String getFeFontColor() {
                        return this.feFontColor;
                    }

                    public final String getFeLogoDefault() {
                        return this.feLogoDefault;
                    }

                    public final String getFeTopicBgurl() {
                        return this.feTopicBgurl;
                    }

                    public final String getInnerBgurl() {
                        return this.innerBgurl;
                    }

                    public final String getInnerFontColor() {
                        return this.innerFontColor;
                    }

                    public final String getTopicBgurl() {
                        return this.topicBgurl;
                    }

                    public StyleData() {
                        this(null, null, null, null, null, null, null);
                    }

                    public StyleData(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
                        this.feBgurl = str;
                        this.feFontColor = str2;
                        this.feLogoDefault = str3;
                        this.innerBgurl = str4;
                        this.innerFontColor = str5;
                        this.topicBgurl = str6;
                        this.feTopicBgurl = str7;
                    }
                }

                public final String getBlockName() {
                    return this.blockName;
                }

                public final String getFeLogo() {
                    return this.feLogo;
                }

                public final String getInnerInsertObj() {
                    return this.innerInsertObj;
                }

                public final String getInnerInsertType() {
                    return this.innerInsertType;
                }

                public final String getInnerShopUrl() {
                    return this.innerShopUrl;
                }

                public final InnerTopicInfo getInnerTopicInfo() {
                    return this.innerTopicInfo;
                }

                public final String getInnerType() {
                    return this.innerType;
                }

                public final String getLink() {
                    return this.link;
                }

                public final String getProductActivityType() {
                    return this.productActivityType;
                }

                public final String getResourceId() {
                    return this.resourceId;
                }

                public final String getSceneId() {
                    return this.sceneId;
                }

                public final String getSellingPointsInfo() {
                    return this.sellingPointsInfo;
                }

                public final StyleData getStyleData() {
                    return this.styleData;
                }

                public final String getStyleType() {
                    return this.styleType;
                }

                public final String getSubTitle() {
                    return this.subTitle;
                }

                public final String getTitle() {
                    return this.title;
                }

                public final String getTopicTag() {
                    return this.topicTag;
                }

                public ProductActivityInfoData() {
                    this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                }

                public ProductActivityInfoData(String str, String str2, String str3, String str4, StyleData styleData, String str5, String str6, String str7, String str8, String str9, String str10, String str11, InnerTopicInfo innerTopicInfo, String str12, String str13, String str14, String str15) {
                    this.productActivityType = str;
                    this.title = str2;
                    this.subTitle = str3;
                    this.styleType = str4;
                    this.styleData = styleData;
                    this.feLogo = str5;
                    this.innerShopUrl = str6;
                    this.innerInsertType = str7;
                    this.innerInsertObj = str8;
                    this.link = str9;
                    this.resourceId = str10;
                    this.sellingPointsInfo = str11;
                    this.innerTopicInfo = innerTopicInfo;
                    this.topicTag = str12;
                    this.innerType = str13;
                    this.blockName = str14;
                    this.sceneId = str15;
                }
            }

            public final ProductActivity copy(Integer num, String str) {
                return new ProductActivity(num, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ProductActivity)) {
                    return false;
                }
                ProductActivity productActivity = (ProductActivity) obj;
                return Intrinsics.areEqual(this.activityType, productActivity.activityType) && Intrinsics.areEqual(this.activityConfData, productActivity.activityConfData);
            }

            public int hashCode() {
                Integer num = this.activityType;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.activityConfData;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ProductActivity(activityType=");
                sb.append(this.activityType);
                sb.append(", activityConfData=");
                sb.append(this.activityConfData);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final String getActivityConfData() {
                return this.activityConfData;
            }

            public final Integer getActivityType() {
                return this.activityType;
            }

            public ProductActivity() {
                this(null, null);
            }

            public ProductActivity(Integer num, String str) {
                this.activityType = num;
                this.activityConfData = str;
            }
        }

        /* loaded from: classes.dex */
        public static final class ProductIcon {

            @SerializedName("height")
            public final Integer height;

            @SerializedName("uri")
            public final String uri;

            @SerializedName("url_list")
            public final List<String> urlList;

            @SerializedName("width")
            public final Integer width;

            public final ProductIcon copy(String str, List<String> list, Integer num, Integer num2) {
                return new ProductIcon(str, list, num, num2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ProductIcon)) {
                    return false;
                }
                ProductIcon productIcon = (ProductIcon) obj;
                return Intrinsics.areEqual(this.uri, productIcon.uri) && Intrinsics.areEqual(this.urlList, productIcon.urlList) && Intrinsics.areEqual(this.width, productIcon.width) && Intrinsics.areEqual(this.height, productIcon.height);
            }

            public int hashCode() {
                String str = this.uri;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                List<String> list = this.urlList;
                int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
                Integer num = this.width;
                int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.height;
                return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ProductIcon(uri=");
                sb.append(this.uri);
                sb.append(", urlList=");
                sb.append(this.urlList);
                sb.append(", width=");
                sb.append(this.width);
                sb.append(", height=");
                sb.append(this.height);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final Integer getHeight() {
                return this.height;
            }

            public final String getUri() {
                return this.uri;
            }

            public final List<String> getUrlList() {
                return this.urlList;
            }

            public final Integer getWidth() {
                return this.width;
            }

            public ProductIcon() {
                this(null, null, null, null);
            }

            public ProductIcon(String str, List<String> list, Integer num, Integer num2) {
                this.uri = str;
                this.urlList = list;
                this.width = num;
                this.height = num2;
            }
        }

        /* loaded from: classes.dex */
        public static final class ShopInfo {

            @SerializedName("id")
            public final Integer id;

            @SerializedName("link")
            public final String link;

            @SerializedName("name")
            public final String name;

            public final ShopInfo copy(Integer num, String str, String str2) {
                return new ShopInfo(num, str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ShopInfo)) {
                    return false;
                }
                ShopInfo shopInfo = (ShopInfo) obj;
                return Intrinsics.areEqual(this.id, shopInfo.id) && Intrinsics.areEqual(this.name, shopInfo.name) && Intrinsics.areEqual(this.link, shopInfo.link);
            }

            public int hashCode() {
                Integer num = this.id;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.name;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.link;
                return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ShopInfo(id=");
                sb.append(this.id);
                sb.append(", name=");
                sb.append(this.name);
                sb.append(", link=");
                sb.append(this.link);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final Integer getId() {
                return this.id;
            }

            public final String getLink() {
                return this.link;
            }

            public final String getName() {
                return this.name;
            }

            public ShopInfo() {
                this(null, null, null);
            }

            public ShopInfo(Integer num, String str, String str2) {
                this.id = num;
                this.name = str;
                this.link = str2;
            }
        }

        /* loaded from: classes.dex */
        public static final class TagItem {

            @SerializedName(MiPushMessage.KEY_CONTENT)
            public final String content;

            @SerializedName(MiPushMessage.KEY_EXTRA)
            public final String extra;

            @SerializedName("type")
            public final Integer type;

            public final TagItem copy(Integer num, String str, String str2) {
                return new TagItem(num, str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof TagItem)) {
                    return false;
                }
                TagItem tagItem = (TagItem) obj;
                return Intrinsics.areEqual(this.type, tagItem.type) && Intrinsics.areEqual(this.content, tagItem.content) && Intrinsics.areEqual(this.extra, tagItem.extra);
            }

            public int hashCode() {
                Integer num = this.type;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.content;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.extra;
                return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TagItem(type=");
                sb.append(this.type);
                sb.append(", content=");
                sb.append(this.content);
                sb.append(", extra=");
                sb.append(this.extra);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final String getContent() {
                return this.content;
            }

            public final String getExtra() {
                return this.extra;
            }

            public final Integer getType() {
                return this.type;
            }

            public TagItem() {
                this(null, null, null);
            }

            public TagItem(Integer num, String str, String str2) {
                this.type = num;
                this.content = str;
                this.extra = str2;
            }
        }

        public final Integer getBizKind() {
            return this.bizKind;
        }

        public final Integer getCampaginSales() {
            return this.campaginSales;
        }

        public final Integer getCampaginStock() {
            return this.campaginStock;
        }

        public final Integer getCommodityType() {
            return this.commodityType;
        }

        public final List<Object> getCoupons() {
            return this.coupons;
        }

        public final UrlStruct getCover() {
            return this.cover;
        }

        public final UrlStruct getCoverLong() {
            return this.coverLong;
        }

        public final UrlStruct getCoverRecommend() {
            return this.coverRecommend;
        }

        public final DecorationParam getDecorationParam() {
            return this.decorationParam;
        }

        public final Extra getExtra() {
            return this.extra;
        }

        public final String getIconName() {
            return this.iconName;
        }

        public final String getKolId() {
            return this.kolId;
        }

        public final String getLink() {
            return this.link;
        }

        public final MarketingFloors getPlatformTextActivity() {
            return this.platformTextActivity;
        }

        public final Price getPrice() {
            return this.price;
        }

        public final ProductActivity getProductActivity() {
            return this.productActivity;
        }

        public final ProductIcon getProductIcon() {
            return this.productIcon;
        }

        public final String getProductId() {
            return this.productId;
        }

        public final String getPromotionId() {
            return this.promotionId;
        }

        public final RecReason getRecReason() {
            return this.recReason;
        }

        public final String getRecommendInfo() {
            return this.recommendInfo;
        }

        public final Integer getSales() {
            return this.sales;
        }

        public final String getSecKolId() {
            return this.secKolId;
        }

        public final ShopInfo getShopInfo() {
            return this.shopInfo;
        }

        public final List<TagItem> getTags() {
            return this.tags;
        }

        public final String getTitle() {
            return this.title;
        }

        public Product() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public Product(String str, UrlStruct urlStruct, String str2, Integer num, List<TagItem> list, Price price, String str3, String str4, String str5, Integer num2, String str6, ProductActivity productActivity, RecReason recReason, Integer num3, ProductIcon productIcon, String str7, Extra extra, Integer num4, Integer num5, UrlStruct urlStruct2, UrlStruct urlStruct3, MarketingFloors marketingFloors, List<? extends Object> list2, ShopInfo shopInfo, String str8, DecorationParam decorationParam) {
            this.productId = str;
            this.cover = urlStruct;
            this.title = str2;
            this.sales = num;
            this.tags = list;
            this.price = price;
            this.kolId = str3;
            this.secKolId = str4;
            this.promotionId = str5;
            this.commodityType = num2;
            this.recommendInfo = str6;
            this.productActivity = productActivity;
            this.recReason = recReason;
            this.bizKind = num3;
            this.productIcon = productIcon;
            this.iconName = str7;
            this.extra = extra;
            this.campaginSales = num4;
            this.campaginStock = num5;
            this.coverLong = urlStruct2;
            this.coverRecommend = urlStruct3;
            this.platformTextActivity = marketingFloors;
            this.coupons = list2;
            this.shopInfo = shopInfo;
            this.link = str8;
            this.decorationParam = decorationParam;
        }
    }

    public static final class User {

        @SerializedName("avatar")
        public final Avatar avatar;

        @SerializedName("id")
        public final String id;

        @SerializedName("is_followed")
        public final Boolean isFollowed;

        @SerializedName("is_live")
        public final Boolean isLive;

        @SerializedName("nickname")
        public final String nickname;

        @SerializedName("room_id")
        public final String roomId;

        @SerializedName("sec_id")
        public final String secId;

        public final User copy(String str, Avatar avatar, String str2, Boolean bool, Boolean bool2, String str3, String str4) {
            return new User(str, avatar, str2, bool, bool2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof User)) {
                return false;
            }
            User user = (User) obj;
            return Intrinsics.areEqual(this.id, user.id) && Intrinsics.areEqual(this.avatar, user.avatar) && Intrinsics.areEqual(this.nickname, user.nickname) && Intrinsics.areEqual(this.isFollowed, user.isFollowed) && Intrinsics.areEqual(this.isLive, user.isLive) && Intrinsics.areEqual(this.roomId, user.roomId) && Intrinsics.areEqual(this.secId, user.secId);
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Avatar avatar = this.avatar;
            int iHashCode2 = (iHashCode + (avatar == null ? 0 : avatar.hashCode())) * 31;
            String str2 = this.nickname;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Boolean bool = this.isFollowed;
            int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.isLive;
            int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            String str3 = this.roomId;
            int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.secId;
            return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("User(id=");
            sb.append(this.id);
            sb.append(", avatar=");
            sb.append(this.avatar);
            sb.append(", nickname=");
            sb.append(this.nickname);
            sb.append(", isFollowed=");
            sb.append(this.isFollowed);
            sb.append(", isLive=");
            sb.append(this.isLive);
            sb.append(", roomId=");
            sb.append(this.roomId);
            sb.append(", secId=");
            sb.append(this.secId);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        /* loaded from: classes.dex */
        public static final class Avatar {

            @SerializedName("height")
            public final Integer height;

            @SerializedName("uri")
            public final String uri;

            @SerializedName("url_list")
            public final List<String> urlList;

            @SerializedName("width")
            public final Integer width;

            public final Avatar copy(String str, List<String> list, Integer num, Integer num2) {
                return new Avatar(str, list, num, num2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Avatar)) {
                    return false;
                }
                Avatar avatar = (Avatar) obj;
                return Intrinsics.areEqual(this.uri, avatar.uri) && Intrinsics.areEqual(this.urlList, avatar.urlList) && Intrinsics.areEqual(this.width, avatar.width) && Intrinsics.areEqual(this.height, avatar.height);
            }

            public int hashCode() {
                String str = this.uri;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                List<String> list = this.urlList;
                int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
                Integer num = this.width;
                int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.height;
                return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Avatar(uri=");
                sb.append(this.uri);
                sb.append(", urlList=");
                sb.append(this.urlList);
                sb.append(", width=");
                sb.append(this.width);
                sb.append(", height=");
                sb.append(this.height);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final Integer getHeight() {
                return this.height;
            }

            public final String getUri() {
                return this.uri;
            }

            public final List<String> getUrlList() {
                return this.urlList;
            }

            public final Integer getWidth() {
                return this.width;
            }

            public Avatar() {
                this(null, null, null, null);
            }

            public Avatar(String str, List<String> list, Integer num, Integer num2) {
                this.uri = str;
                this.urlList = list;
                this.width = num;
                this.height = num2;
            }
        }

        public final Avatar getAvatar() {
            return this.avatar;
        }

        public final String getId() {
            return this.id;
        }

        public final String getNickname() {
            return this.nickname;
        }

        public final String getRoomId() {
            return this.roomId;
        }

        public final String getSecId() {
            return this.secId;
        }

        public final Boolean isFollowed() {
            return this.isFollowed;
        }

        public final Boolean isLive() {
            return this.isLive;
        }

        public User() {
            this(null, null, null, null, null, null, null);
        }

        public User(String str, Avatar avatar, String str2, Boolean bool, Boolean bool2, String str3, String str4) {
            this.id = str;
            this.avatar = avatar;
            this.nickname = str2;
            this.isFollowed = bool;
            this.isLive = bool2;
            this.roomId = str3;
            this.secId = str4;
        }
    }

    /* loaded from: classes.dex */
    public static final class Ad {

        @SerializedName("raw_data")
        public final String RawData;

        @SerializedName("row_data")
        public final String RowData;

        @SerializedName("id")
        public final Integer id;

        @SerializedName("show_ad_tag")
        public final Boolean showAdTag;

        public final Ad copy(Integer num, Boolean bool, String str, String str2) {
            return new Ad(num, bool, str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Ad)) {
                return false;
            }
            Ad ad = (Ad) obj;
            return Intrinsics.areEqual(this.id, ad.id) && Intrinsics.areEqual(this.showAdTag, ad.showAdTag) && Intrinsics.areEqual(this.RowData, ad.RowData) && Intrinsics.areEqual(this.RawData, ad.RawData);
        }

        public int hashCode() {
            Integer num = this.id;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Boolean bool = this.showAdTag;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            String str = this.RowData;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.RawData;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Ad(id=");
            sb.append(this.id);
            sb.append(", showAdTag=");
            sb.append(this.showAdTag);
            sb.append(", RowData=");
            sb.append(this.RowData);
            sb.append(", RawData=");
            sb.append(this.RawData);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getId() {
            return this.id;
        }

        public final String getRawData() {
            return this.RawData;
        }

        public final String getRowData() {
            return this.RowData;
        }

        public final Boolean getShowAdTag() {
            return this.showAdTag;
        }

        public Ad() {
            this(null, null, null, null);
        }

        public Ad(Integer num, Boolean bool, String str, String str2) {
            this.id = num;
            this.showAdTag = bool;
            this.RowData = str;
            this.RawData = str2;
        }
    }

    public static final class CardCommon {

        @SerializedName("resource_id")
        public final String resourceId;

        public final CardCommon copy(String str) {
            return new CardCommon(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof CardCommon) && Intrinsics.areEqual(this.resourceId, ((CardCommon) obj).resourceId);
        }

        public int hashCode() {
            String str = this.resourceId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CardCommon(resourceId=");
            sb.append(this.resourceId);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getResourceId() {
            return this.resourceId;
        }

        public CardCommon() {
            this(null);
        }

        public CardCommon(String str) {
            this.resourceId = str;
        }
    }

    public static final class CoinData {

        @SerializedName("coin_lynx_height")
        public final Integer coinLynxHeight;

        @SerializedName("coin_lynx_schema")
        public final String coinLynxSchema;

        public final CoinData copy(String str, Integer num) {
            return new CoinData(str, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CoinData)) {
                return false;
            }
            CoinData coinData = (CoinData) obj;
            return Intrinsics.areEqual(this.coinLynxSchema, coinData.coinLynxSchema) && Intrinsics.areEqual(this.coinLynxHeight, coinData.coinLynxHeight);
        }

        public int hashCode() {
            String str = this.coinLynxSchema;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.coinLynxHeight;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CoinData(coinLynxSchema=");
            sb.append(this.coinLynxSchema);
            sb.append(", coinLynxHeight=");
            sb.append(this.coinLynxHeight);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getCoinLynxHeight() {
            return this.coinLynxHeight;
        }

        public final String getCoinLynxSchema() {
            return this.coinLynxSchema;
        }

        public CoinData() {
            this(null, null);
        }

        public CoinData(String str, Integer num) {
            this.coinLynxSchema = str;
            this.coinLynxHeight = num;
        }
    }

    public static final class Extra {

        @SerializedName("bcm")
        public final Map<String, Object> bcm;

        @SerializedName("is_life_card")
        public final Boolean isLifeCard;

        @SerializedName("recommend_info")
        public String recommendInfo;

        public final Extra copy(String str, Boolean bool, Map<String, ? extends Object> map) {
            return new Extra(str, bool, map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Extra)) {
                return false;
            }
            Extra extra = (Extra) obj;
            return Intrinsics.areEqual(this.recommendInfo, extra.recommendInfo) && Intrinsics.areEqual(this.isLifeCard, extra.isLifeCard) && Intrinsics.areEqual(this.bcm, extra.bcm);
        }

        public int hashCode() {
            String str = this.recommendInfo;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Boolean bool = this.isLifeCard;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            Map<String, Object> map = this.bcm;
            return iHashCode2 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Extra(recommendInfo=");
            sb.append(this.recommendInfo);
            sb.append(", isLifeCard=");
            sb.append(this.isLifeCard);
            sb.append(", bcm=");
            sb.append(this.bcm);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Map<String, Object> getBcm() {
            return this.bcm;
        }

        public final String getRecommendInfo() {
            return this.recommendInfo;
        }

        public final Boolean isLifeCard() {
            return this.isLifeCard;
        }

        public Extra() {
            this(null, Boolean.FALSE, null);
        }

        public final void setRecommendInfo(String str) {
            this.recommendInfo = str;
        }

        public Extra(String str, Boolean bool, Map<String, ? extends Object> map) {
            this.recommendInfo = str;
            this.isLifeCard = bool;
            this.bcm = map;
        }
    }

    /* loaded from: classes.dex */
    public static final class Impression {

        @SerializedName("id")
        public final String id;

        @SerializedName("type")
        public final Integer type;

        public final Impression copy(String str, Integer num) {
            return new Impression(str, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Impression)) {
                return false;
            }
            Impression impression = (Impression) obj;
            return Intrinsics.areEqual(this.id, impression.id) && Intrinsics.areEqual(this.type, impression.type);
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.type;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Impression(id=");
            sb.append(this.id);
            sb.append(", type=");
            sb.append(this.type);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getId() {
            return this.id;
        }

        public final Integer getType() {
            return this.type;
        }

        public Impression() {
            this(null, null);
        }

        public Impression(String str, Integer num) {
            this.id = str;
            this.type = num;
        }
    }

    public static final class InstantRecommendData {

        @SerializedName("append_height")
        public final Integer appendHeight;

        @SerializedName("append_margin")
        public final Integer appendMargin;

        @SerializedName("lynx_data")
        public final String lynxData;

        @SerializedName("lynx_schema")
        public final String lynxSchema;

        public final InstantRecommendData copy(String str, String str2, Integer num, Integer num2) {
            return new InstantRecommendData(str, str2, num, num2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InstantRecommendData)) {
                return false;
            }
            InstantRecommendData instantRecommendData = (InstantRecommendData) obj;
            return Intrinsics.areEqual(this.lynxData, instantRecommendData.lynxData) && Intrinsics.areEqual(this.lynxSchema, instantRecommendData.lynxSchema) && Intrinsics.areEqual(this.appendMargin, instantRecommendData.appendMargin) && Intrinsics.areEqual(this.appendHeight, instantRecommendData.appendHeight);
        }

        public int hashCode() {
            String str = this.lynxData;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.lynxSchema;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.appendMargin;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.appendHeight;
            return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InstantRecommendData(lynxData=");
            sb.append(this.lynxData);
            sb.append(", lynxSchema=");
            sb.append(this.lynxSchema);
            sb.append(", appendMargin=");
            sb.append(this.appendMargin);
            sb.append(", appendHeight=");
            sb.append(this.appendHeight);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getAppendHeight() {
            return this.appendHeight;
        }

        public final Integer getAppendMargin() {
            return this.appendMargin;
        }

        public final String getLynxData() {
            return this.lynxData;
        }

        public final String getLynxSchema() {
            return this.lynxSchema;
        }

        public InstantRecommendData() {
            this(null, null, null, null);
        }

        public InstantRecommendData(String str, String str2, Integer num, Integer num2) {
            this.lynxData = str;
            this.lynxSchema = str2;
            this.appendMargin = num;
            this.appendHeight = num2;
        }
    }

    public static final class MarketingData {

        @SerializedName("is_new_user")
        public final String isNewUser;

        @SerializedName("return_reward")
        public final String returnReward;

        @SerializedName("return_reward_icon")
        public final String returnRewardIcon;

        @SerializedName("return_reward_prefix")
        public final String returnRewardPrefix;

        @SerializedName("return_reward_unit")
        public final String returnRewardUnit;

        @SerializedName("trans_meta")
        public final String transMeta;

        public final MarketingData copy(String str, String str2, String str3, String str4, String str5, String str6) {
            return new MarketingData(str, str2, str3, str4, str5, str6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MarketingData)) {
                return false;
            }
            MarketingData marketingData = (MarketingData) obj;
            return Intrinsics.areEqual(this.returnRewardPrefix, marketingData.returnRewardPrefix) && Intrinsics.areEqual(this.returnReward, marketingData.returnReward) && Intrinsics.areEqual(this.returnRewardUnit, marketingData.returnRewardUnit) && Intrinsics.areEqual(this.isNewUser, marketingData.isNewUser) && Intrinsics.areEqual(this.transMeta, marketingData.transMeta) && Intrinsics.areEqual(this.returnRewardIcon, marketingData.returnRewardIcon);
        }

        public int hashCode() {
            String str = this.returnRewardPrefix;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.returnReward;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.returnRewardUnit;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.isNewUser;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.transMeta;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.returnRewardIcon;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MarketingData(returnRewardPrefix=");
            sb.append(this.returnRewardPrefix);
            sb.append(", returnReward=");
            sb.append(this.returnReward);
            sb.append(", returnRewardUnit=");
            sb.append(this.returnRewardUnit);
            sb.append(", isNewUser=");
            sb.append(this.isNewUser);
            sb.append(", transMeta=");
            sb.append(this.transMeta);
            sb.append(", returnRewardIcon=");
            sb.append(this.returnRewardIcon);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getReturnReward() {
            return this.returnReward;
        }

        public final String getReturnRewardIcon() {
            return this.returnRewardIcon;
        }

        public final String getReturnRewardPrefix() {
            return this.returnRewardPrefix;
        }

        public final String getReturnRewardUnit() {
            return this.returnRewardUnit;
        }

        public final String getTransMeta() {
            return this.transMeta;
        }

        public final String isNewUser() {
            return this.isNewUser;
        }

        public MarketingData() {
            this(null, null, null, null, null, null);
        }

        public MarketingData(String str, String str2, String str3, String str4, String str5, String str6) {
            this.returnRewardPrefix = str;
            this.returnReward = str2;
            this.returnRewardUnit = str3;
            this.isNewUser = str4;
            this.transMeta = str5;
            this.returnRewardIcon = str6;
        }
    }

    public static final class Store {

        @SerializedName("distance_point")
        public final String distancePoint;

        public final Store copy(String str) {
            return new Store(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Store) && Intrinsics.areEqual(this.distancePoint, ((Store) obj).distancePoint);
        }

        public int hashCode() {
            String str = this.distancePoint;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Store(distancePoint=");
            sb.append(this.distancePoint);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDistancePoint() {
            return this.distancePoint;
        }

        public Store() {
            this(null);
        }

        public Store(String str) {
            this.distancePoint = str;
        }
    }

    /* loaded from: classes.dex */
    public static final class UrlStruct {

        @SerializedName("height")
        public final Integer height;

        @SerializedName("uri")
        public final String uri;

        @SerializedName("url_list")
        public final List<String> urlList;

        @SerializedName("width")
        public final Integer width;

        public final UrlStruct copy(String str, List<String> list, Integer num, Integer num2) {
            return new UrlStruct(str, list, num, num2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UrlStruct)) {
                return false;
            }
            UrlStruct urlStruct = (UrlStruct) obj;
            return Intrinsics.areEqual(this.uri, urlStruct.uri) && Intrinsics.areEqual(this.urlList, urlStruct.urlList) && Intrinsics.areEqual(this.width, urlStruct.width) && Intrinsics.areEqual(this.height, urlStruct.height);
        }

        public int hashCode() {
            String str = this.uri;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<String> list = this.urlList;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            Integer num = this.width;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.height;
            return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UrlStruct(uri=");
            sb.append(this.uri);
            sb.append(", urlList=");
            sb.append(this.urlList);
            sb.append(", width=");
            sb.append(this.width);
            sb.append(", height=");
            sb.append(this.height);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getHeight() {
            return this.height;
        }

        public final String getUri() {
            return this.uri;
        }

        public final List<String> getUrlList() {
            return this.urlList;
        }

        public final Integer getWidth() {
            return this.width;
        }

        public UrlStruct() {
            this(null, null, null, null);
        }

        public UrlStruct(String str, List<String> list, Integer num, Integer num2) {
            this.uri = str;
            this.urlList = list;
            this.width = num;
            this.height = num2;
        }
    }

    public static final class WindVaneEventData {

        @SerializedName("append_height")
        public final Integer appendHeight;

        @SerializedName("append_margin")
        public final Integer appendMargin;

        @SerializedName("lynx_data")
        public final String windVaneLynxData;

        @SerializedName("lynx_schema")
        public final String windVaneSchema;

        public final WindVaneEventData copy(String str, String str2, Integer num, Integer num2) {
            return new WindVaneEventData(str, str2, num, num2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WindVaneEventData)) {
                return false;
            }
            WindVaneEventData windVaneEventData = (WindVaneEventData) obj;
            return Intrinsics.areEqual(this.windVaneLynxData, windVaneEventData.windVaneLynxData) && Intrinsics.areEqual(this.windVaneSchema, windVaneEventData.windVaneSchema) && Intrinsics.areEqual(this.appendMargin, windVaneEventData.appendMargin) && Intrinsics.areEqual(this.appendHeight, windVaneEventData.appendHeight);
        }

        public int hashCode() {
            String str = this.windVaneLynxData;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.windVaneSchema;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.appendMargin;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.appendHeight;
            return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WindVaneEventData(windVaneLynxData=");
            sb.append(this.windVaneLynxData);
            sb.append(", windVaneSchema=");
            sb.append(this.windVaneSchema);
            sb.append(", appendMargin=");
            sb.append(this.appendMargin);
            sb.append(", appendHeight=");
            sb.append(this.appendHeight);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getAppendHeight() {
            return this.appendHeight;
        }

        public final Integer getAppendMargin() {
            return this.appendMargin;
        }

        public final String getWindVaneLynxData() {
            return this.windVaneLynxData;
        }

        public final String getWindVaneSchema() {
            return this.windVaneSchema;
        }

        public WindVaneEventData() {
            this(null, null, null, null);
        }

        public WindVaneEventData(String str, String str2, Integer num, Integer num2) {
            this.windVaneLynxData = str;
            this.windVaneSchema = str2;
            this.appendMargin = num;
            this.appendHeight = num2;
        }
    }
}
