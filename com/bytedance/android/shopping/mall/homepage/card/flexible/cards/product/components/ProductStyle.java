package com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ProductStyle implements Serializable {

    @SerializedName("aspect_ratio")
    public final Float aspectRatio;

    @SerializedName("background_color")
    public String backGround;
    public final String color;

    @SerializedName("ellipsize")
    public final String ellipsize;

    @SerializedName("font_family")
    public final String fontFamily;

    @SerializedName("font_size")
    public final Float fontSize;

    @SerializedName("font_weight")
    public final Integer fontWeight;
    public final Float height;

    @SerializedName("line_height")
    public final Float lineHeight;

    @SerializedName("margin_bottom")
    public final Float marginBottom;

    @SerializedName("margin_left")
    public final Float marginLeft;

    @SerializedName("margin_right")
    public final Float marginRight;

    @SerializedName("margin_top")
    public final Float marginTop;

    @SerializedName("max_line")
    public Integer maxLine;

    @SerializedName("padding_bottom")
    public final Float paddingBottom;

    @SerializedName("padding_left")
    public final Float paddingLeft;

    @SerializedName("padding_right")
    public final Float paddingRight;

    @SerializedName("padding_top")
    public final Float paddingTop;

    @SerializedName("radius")
    public final List<Float> radius;

    @SerializedName("shape")
    public final Shape shape;
    public final Float width;

    public final ProductStyle copy(Float f, Float f2, String str, Float f3, Integer num, Float f4, String str2, Float f5, Float f6, Float f7, Float f8, Float f9, Float f10, Float f11, Float f12, String str3, Integer num2, Shape shape, String str4, Float f13, List<Float> list) {
        return new ProductStyle(f, f2, str, f3, num, f4, str2, f5, f6, f7, f8, f9, f10, f11, f12, str3, num2, shape, str4, f13, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductStyle)) {
            return false;
        }
        ProductStyle productStyle = (ProductStyle) obj;
        return Intrinsics.areEqual((Object) this.width, (Object) productStyle.width) && Intrinsics.areEqual((Object) this.height, (Object) productStyle.height) && Intrinsics.areEqual(this.color, productStyle.color) && Intrinsics.areEqual((Object) this.fontSize, (Object) productStyle.fontSize) && Intrinsics.areEqual(this.fontWeight, productStyle.fontWeight) && Intrinsics.areEqual((Object) this.lineHeight, (Object) productStyle.lineHeight) && Intrinsics.areEqual(this.fontFamily, productStyle.fontFamily) && Intrinsics.areEqual((Object) this.paddingLeft, (Object) productStyle.paddingLeft) && Intrinsics.areEqual((Object) this.paddingRight, (Object) productStyle.paddingRight) && Intrinsics.areEqual((Object) this.paddingTop, (Object) productStyle.paddingTop) && Intrinsics.areEqual((Object) this.paddingBottom, (Object) productStyle.paddingBottom) && Intrinsics.areEqual((Object) this.marginLeft, (Object) productStyle.marginLeft) && Intrinsics.areEqual((Object) this.marginTop, (Object) productStyle.marginTop) && Intrinsics.areEqual((Object) this.marginRight, (Object) productStyle.marginRight) && Intrinsics.areEqual((Object) this.marginBottom, (Object) productStyle.marginBottom) && Intrinsics.areEqual(this.ellipsize, productStyle.ellipsize) && Intrinsics.areEqual(this.maxLine, productStyle.maxLine) && Intrinsics.areEqual(this.shape, productStyle.shape) && Intrinsics.areEqual(this.backGround, productStyle.backGround) && Intrinsics.areEqual((Object) this.aspectRatio, (Object) productStyle.aspectRatio) && Intrinsics.areEqual(this.radius, productStyle.radius);
    }

    public int hashCode() {
        Float f = this.width;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.height;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str = this.color;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Float f3 = this.fontSize;
        int iHashCode4 = (iHashCode3 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Integer num = this.fontWeight;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Float f4 = this.lineHeight;
        int iHashCode6 = (iHashCode5 + (f4 == null ? 0 : f4.hashCode())) * 31;
        String str2 = this.fontFamily;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f5 = this.paddingLeft;
        int iHashCode8 = (iHashCode7 + (f5 == null ? 0 : f5.hashCode())) * 31;
        Float f6 = this.paddingRight;
        int iHashCode9 = (iHashCode8 + (f6 == null ? 0 : f6.hashCode())) * 31;
        Float f7 = this.paddingTop;
        int iHashCode10 = (iHashCode9 + (f7 == null ? 0 : f7.hashCode())) * 31;
        Float f8 = this.paddingBottom;
        int iHashCode11 = (iHashCode10 + (f8 == null ? 0 : f8.hashCode())) * 31;
        Float f9 = this.marginLeft;
        int iHashCode12 = (iHashCode11 + (f9 == null ? 0 : f9.hashCode())) * 31;
        Float f10 = this.marginTop;
        int iHashCode13 = (iHashCode12 + (f10 == null ? 0 : f10.hashCode())) * 31;
        Float f11 = this.marginRight;
        int iHashCode14 = (iHashCode13 + (f11 == null ? 0 : f11.hashCode())) * 31;
        Float f12 = this.marginBottom;
        int iHashCode15 = (iHashCode14 + (f12 == null ? 0 : f12.hashCode())) * 31;
        String str3 = this.ellipsize;
        int iHashCode16 = (iHashCode15 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.maxLine;
        int iHashCode17 = (iHashCode16 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Shape shape = this.shape;
        int iHashCode18 = (iHashCode17 + (shape == null ? 0 : shape.hashCode())) * 31;
        String str4 = this.backGround;
        int iHashCode19 = (iHashCode18 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Float f13 = this.aspectRatio;
        int iHashCode20 = (iHashCode19 + (f13 == null ? 0 : f13.hashCode())) * 31;
        List<Float> list = this.radius;
        return iHashCode20 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ProductStyle(width=" + this.width + ", height=" + this.height + ", color=" + this.color + ", fontSize=" + this.fontSize + ", fontWeight=" + this.fontWeight + ", lineHeight=" + this.lineHeight + ", fontFamily=" + this.fontFamily + ", paddingLeft=" + this.paddingLeft + ", paddingRight=" + this.paddingRight + ", paddingTop=" + this.paddingTop + ", paddingBottom=" + this.paddingBottom + ", marginLeft=" + this.marginLeft + ", marginTop=" + this.marginTop + ", marginRight=" + this.marginRight + ", marginBottom=" + this.marginBottom + ", ellipsize=" + this.ellipsize + ", maxLine=" + this.maxLine + ", shape=" + this.shape + ", backGround=" + this.backGround + ", aspectRatio=" + this.aspectRatio + ", radius=" + this.radius + ')';
    }

    public final Float getAspectRatio() {
        return this.aspectRatio;
    }

    public final String getBackGround() {
        return this.backGround;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getEllipsize() {
        return this.ellipsize;
    }

    public final String getFontFamily() {
        return this.fontFamily;
    }

    public final Float getFontSize() {
        return this.fontSize;
    }

    public final Integer getFontWeight() {
        return this.fontWeight;
    }

    public final Float getHeight() {
        return this.height;
    }

    public final Float getLineHeight() {
        return this.lineHeight;
    }

    public final Float getMarginBottom() {
        return this.marginBottom;
    }

    public final Float getMarginLeft() {
        return this.marginLeft;
    }

    public final Float getMarginRight() {
        return this.marginRight;
    }

    public final Float getMarginTop() {
        return this.marginTop;
    }

    public final Integer getMaxLine() {
        return this.maxLine;
    }

    public final Float getPaddingBottom() {
        return this.paddingBottom;
    }

    public final Float getPaddingLeft() {
        return this.paddingLeft;
    }

    public final Float getPaddingRight() {
        return this.paddingRight;
    }

    public final Float getPaddingTop() {
        return this.paddingTop;
    }

    public final List<Float> getRadius() {
        return this.radius;
    }

    public final Shape getShape() {
        return this.shape;
    }

    public final Float getWidth() {
        return this.width;
    }

    public ProductStyle() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setBackGround(String str) {
        this.backGround = str;
    }

    public final void setMaxLine(Integer num) {
        this.maxLine = num;
    }

    public ProductStyle(Float f, Float f2, String str, Float f3, Integer num, Float f4, String str2, Float f5, Float f6, Float f7, Float f8, Float f9, Float f10, Float f11, Float f12, String str3, Integer num2, Shape shape, String str4, Float f13, List<Float> list) {
        this.width = f;
        this.height = f2;
        this.color = str;
        this.fontSize = f3;
        this.fontWeight = num;
        this.lineHeight = f4;
        this.fontFamily = str2;
        this.paddingLeft = f5;
        this.paddingRight = f6;
        this.paddingTop = f7;
        this.paddingBottom = f8;
        this.marginLeft = f9;
        this.marginTop = f10;
        this.marginRight = f11;
        this.marginBottom = f12;
        this.ellipsize = str3;
        this.maxLine = num2;
        this.shape = shape;
        this.backGround = str4;
        this.aspectRatio = f13;
        this.radius = list;
    }
}
