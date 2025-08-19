package com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model;

import X.C1468605iD;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TagDesc {
    public static final C1468605iD Companion = new Object() { // from class: X.05iD
    };

    @SerializedName("color")
    public final String color;

    @SerializedName("corner_radius")
    public final int cornerRadius;

    @SerializedName("font")
    public final String font;

    @SerializedName("font_size")
    public final int fontSize;

    @SerializedName("font_weight")
    public final int fontWeight;

    @SerializedName("height")
    public final int height;

    @SerializedName("img_url")
    public final UrlModel imageUrl;

    @SerializedName("margin_left")
    public final int marginLeft;

    @SerializedName("margin_right")
    public final int marginRight;

    @SerializedName("text")
    public final String text;

    @SerializedName("timestamp")
    public final long timestamp;

    @SerializedName("type")
    public final String type;

    @SerializedName("width")
    public final int width;

    public final TagDesc copy(String str, String str2, String str3, int i, String str4, int i2, UrlModel urlModel, int i3, int i4, long j, int i5, int i6, int i7) {
        return new TagDesc(str, str2, str3, i, str4, i2, urlModel, i3, i4, j, i5, i6, i7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagDesc)) {
            return false;
        }
        TagDesc tagDesc = (TagDesc) obj;
        return Intrinsics.areEqual(this.type, tagDesc.type) && Intrinsics.areEqual(this.text, tagDesc.text) && Intrinsics.areEqual(this.color, tagDesc.color) && this.fontSize == tagDesc.fontSize && Intrinsics.areEqual(this.font, tagDesc.font) && this.fontWeight == tagDesc.fontWeight && Intrinsics.areEqual(this.imageUrl, tagDesc.imageUrl) && this.marginLeft == tagDesc.marginLeft && this.marginRight == tagDesc.marginRight && this.timestamp == tagDesc.timestamp && this.width == tagDesc.width && this.height == tagDesc.height && this.cornerRadius == tagDesc.cornerRadius;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.color;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.fontSize) * 31;
        String str4 = this.font;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.fontWeight) * 31;
        UrlModel urlModel = this.imageUrl;
        int iHashCode5 = (((((iHashCode4 + (urlModel != null ? urlModel.hashCode() : 0)) * 31) + this.marginLeft) * 31) + this.marginRight) * 31;
        long j = this.timestamp;
        return ((((((iHashCode5 + ((int) (j ^ (j >>> 32)))) * 31) + this.width) * 31) + this.height) * 31) + this.cornerRadius;
    }

    public String toString() {
        return "TagDesc(type=" + this.type + ", text=" + this.text + ", color=" + this.color + ", fontSize=" + this.fontSize + ", font=" + this.font + ", fontWeight=" + this.fontWeight + ", imageUrl=" + this.imageUrl + ", marginLeft=" + this.marginLeft + ", marginRight=" + this.marginRight + ", timestamp=" + this.timestamp + ", width=" + this.width + ", height=" + this.height + ", cornerRadius=" + this.cornerRadius + ')';
    }

    public final String getColor() {
        return this.color;
    }

    public final int getCornerRadius() {
        return this.cornerRadius;
    }

    public final String getFont() {
        return this.font;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final int getFontWeight() {
        return this.fontWeight;
    }

    public final int getHeight() {
        return this.height;
    }

    public final UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public final int getMarginLeft() {
        return this.marginLeft;
    }

    public final int getMarginRight() {
        return this.marginRight;
    }

    public final String getText() {
        return this.text;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getType() {
        return this.type;
    }

    public final int getWidth() {
        return this.width;
    }

    public TagDesc() {
        this(null, null, null, 0, null, 0, null, 0, 0, 0L, 0, 0, 0);
    }

    public TagDesc(String str, String str2, String str3, int i, String str4, int i2, UrlModel urlModel, int i3, int i4, long j, int i5, int i6, int i7) {
        this.type = str;
        this.text = str2;
        this.color = str3;
        this.fontSize = i;
        this.font = str4;
        this.fontWeight = i2;
        this.imageUrl = urlModel;
        this.marginLeft = i3;
        this.marginRight = i4;
        this.timestamp = j;
        this.width = i5;
        this.height = i6;
        this.cornerRadius = i7;
    }
}
