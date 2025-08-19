package com.ss.android.ugc.aweme.miniluna.idl.vip;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class OfferPreview {

    @SerializedName("background_img")
    public final UrlInfo backgroundImg;

    @SerializedName("desc")
    public final String desc;

    @SerializedName("name")
    public final String name;

    @SerializedName("price")
    public final String price;

    @SerializedName("selected")
    public final Boolean selected;

    public final OfferPreview copy(UrlInfo urlInfo, String str, String str2, String str3, Boolean bool) {
        return new OfferPreview(urlInfo, str, str2, str3, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfferPreview)) {
            return false;
        }
        OfferPreview offerPreview = (OfferPreview) obj;
        return Intrinsics.areEqual(this.backgroundImg, offerPreview.backgroundImg) && Intrinsics.areEqual(this.name, offerPreview.name) && Intrinsics.areEqual(this.desc, offerPreview.desc) && Intrinsics.areEqual(this.price, offerPreview.price) && Intrinsics.areEqual(this.selected, offerPreview.selected);
    }

    public int hashCode() {
        UrlInfo urlInfo = this.backgroundImg;
        int iHashCode = (urlInfo == null ? 0 : urlInfo.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.desc;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.price;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.selected;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OfferPreview(backgroundImg=");
        sb.append(this.backgroundImg);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(", selected=");
        sb.append(this.selected);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlInfo getBackgroundImg() {
        return this.backgroundImg;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPrice() {
        return this.price;
    }

    public final Boolean getSelected() {
        return this.selected;
    }

    public OfferPreview() {
        this(null, null, null, null, null);
    }

    public OfferPreview(UrlInfo urlInfo, String str, String str2, String str3, Boolean bool) {
        this.backgroundImg = urlInfo;
        this.name = str;
        this.desc = str2;
        this.price = str3;
        this.selected = bool;
    }
}
