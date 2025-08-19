package com.bytedance.android.shopping.anchorv4.voavhs.baseinfo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorV4BannerMeta implements Serializable {

    @SerializedName("banner_type")
    public final Integer bannerType;

    @SerializedName("banner_url")
    public final String bannerUrl;

    public final AnchorV4BannerMeta copy(Integer num, String str) {
        return new AnchorV4BannerMeta(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4BannerMeta)) {
            return false;
        }
        AnchorV4BannerMeta anchorV4BannerMeta = (AnchorV4BannerMeta) obj;
        return Intrinsics.areEqual(this.bannerType, anchorV4BannerMeta.bannerType) && Intrinsics.areEqual(this.bannerUrl, anchorV4BannerMeta.bannerUrl);
    }

    public int hashCode() {
        Integer num = this.bannerType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.bannerUrl;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4BannerMeta(bannerType=");
        sb.append(this.bannerType);
        sb.append(", bannerUrl=");
        sb.append(this.bannerUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBannerType() {
        return this.bannerType;
    }

    public final String getBannerUrl() {
        return this.bannerUrl;
    }

    public AnchorV4BannerMeta() {
        this(null, null);
    }

    public AnchorV4BannerMeta(Integer num, String str) {
        this.bannerType = num;
        this.bannerUrl = str;
    }
}
