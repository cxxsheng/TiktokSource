package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ImageProductData implements Parcelable {
    public static final Parcelable.Creator<ImageProductData> CREATOR = new C445510HSg(ImageProductData.class);

    @SerializedName("image_url")
    public String imageUrl;

    @SerializedName("mp_url")
    public String mpUrl;

    @SerializedName("native_site_config")
    public NativeSiteConfig nativeSiteConfig;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("web_url")
    public String webUrl;

    @SerializedName("wechat_mp_info")
    public WeChatMiniAppInfo wechatMpInfo;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageProductData)) {
            return false;
        }
        ImageProductData imageProductData = (ImageProductData) obj;
        return Intrinsics.areEqual(this.imageUrl, imageProductData.imageUrl) && Intrinsics.areEqual(this.openUrl, imageProductData.openUrl) && Intrinsics.areEqual(this.webUrl, imageProductData.webUrl) && Intrinsics.areEqual(this.nativeSiteConfig, imageProductData.nativeSiteConfig) && Intrinsics.areEqual(this.mpUrl, imageProductData.mpUrl) && Intrinsics.areEqual(this.wechatMpInfo, imageProductData.wechatMpInfo);
    }

    public final int hashCode() {
        String str = this.imageUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.openUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.webUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        NativeSiteConfig nativeSiteConfig = this.nativeSiteConfig;
        int iHashCode4 = (iHashCode3 + (nativeSiteConfig == null ? 0 : nativeSiteConfig.hashCode())) * 31;
        String str4 = this.mpUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        WeChatMiniAppInfo weChatMiniAppInfo = this.wechatMpInfo;
        return iHashCode5 + (weChatMiniAppInfo != null ? weChatMiniAppInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageProductData(imageUrl=");
        sb.append(this.imageUrl);
        sb.append(", openUrl=");
        sb.append(this.openUrl);
        sb.append(", webUrl=");
        sb.append(this.webUrl);
        sb.append(", nativeSiteConfig=");
        sb.append(this.nativeSiteConfig);
        sb.append(", mpUrl=");
        sb.append(this.mpUrl);
        sb.append(", wechatMpInfo=");
        sb.append(this.wechatMpInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.imageUrl);
        parcel.writeString(this.openUrl);
        parcel.writeString(this.webUrl);
        parcel.writeParcelable(this.nativeSiteConfig, i);
        parcel.writeString(this.mpUrl);
        parcel.writeParcelable(this.wechatMpInfo, i);
    }

    public final String LIZ() {
        return this.mpUrl;
    }

    public final NativeSiteConfig LIZIZ() {
        return this.nativeSiteConfig;
    }

    public final String LIZJ() {
        return this.openUrl;
    }

    public final String LIZLLL() {
        return this.webUrl;
    }

    public final WeChatMiniAppInfo LJ() {
        return this.wechatMpInfo;
    }

    public ImageProductData() {
        this(null, null, null, null, null, null);
    }

    public ImageProductData(Parcel parcel) {
        this(null, null, null, null, null, null);
        this.imageUrl = parcel.readString();
        this.openUrl = parcel.readString();
        this.webUrl = parcel.readString();
        this.nativeSiteConfig = (NativeSiteConfig) parcel.readParcelable(NativeSiteConfig.class.getClassLoader());
        this.mpUrl = parcel.readString();
        this.wechatMpInfo = (WeChatMiniAppInfo) parcel.readParcelable(WeChatMiniAppInfo.class.getClassLoader());
    }

    public ImageProductData(String str, String str2, String str3, NativeSiteConfig nativeSiteConfig, String str4, WeChatMiniAppInfo weChatMiniAppInfo) {
        this.imageUrl = str;
        this.openUrl = str2;
        this.webUrl = str3;
        this.nativeSiteConfig = nativeSiteConfig;
        this.mpUrl = str4;
        this.wechatMpInfo = weChatMiniAppInfo;
    }
}
