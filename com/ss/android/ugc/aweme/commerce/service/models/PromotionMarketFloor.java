package com.ss.android.ugc.aweme.commerce.service.models;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PromotionMarketFloor implements Serializable {

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("image")
    public UrlModel image;

    @SerializedName("name")
    public String name;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("tma_url")
    public String tma_url;

    @SerializedName("url")
    public String url;

    public final PromotionMarketFloor copy(String str, String str2, String str3, String str4, UrlModel urlModel, UrlModel urlModel2) {
        return new PromotionMarketFloor(str, str2, str3, str4, urlModel, urlModel2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionMarketFloor)) {
            return false;
        }
        PromotionMarketFloor promotionMarketFloor = (PromotionMarketFloor) obj;
        return Intrinsics.areEqual(this.title, promotionMarketFloor.title) && Intrinsics.areEqual(this.name, promotionMarketFloor.name) && Intrinsics.areEqual(this.url, promotionMarketFloor.url) && Intrinsics.areEqual(this.tma_url, promotionMarketFloor.tma_url) && Intrinsics.areEqual(this.icon, promotionMarketFloor.icon) && Intrinsics.areEqual(this.image, promotionMarketFloor.image);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tma_url;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        UrlModel urlModel = this.icon;
        int iHashCode5 = (iHashCode4 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.image;
        return iHashCode5 + (urlModel2 != null ? urlModel2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionMarketFloor(title=");
        sb.append(this.title);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", tma_url=");
        sb.append(this.tma_url);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", image=");
        sb.append(this.image);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final UrlModel getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTma_url() {
        return this.tma_url;
    }

    public final String getUrl() {
        return this.url;
    }

    public PromotionMarketFloor() {
        this("", "", "", "", null, null);
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public final void setImage(UrlModel urlModel) {
        this.image = urlModel;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTma_url(String str) {
        this.tma_url = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public PromotionMarketFloor(String str, String str2, String str3, String str4, UrlModel urlModel, UrlModel urlModel2) {
        this.title = str;
        this.name = str2;
        this.url = str3;
        this.tma_url = str4;
        this.icon = urlModel;
        this.image = urlModel2;
    }
}
