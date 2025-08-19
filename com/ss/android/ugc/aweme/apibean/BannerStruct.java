package com.ss.android.ugc.aweme.apibean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class BannerStruct implements Serializable {

    @SerializedName("banner_url")
    public final UrlModel bannerUrl;

    @SerializedName("bid")
    public final String bid;

    @SerializedName("height")
    public final Integer height;

    @SerializedName("schema")
    public final String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("width")
    public final Integer width;

    @Deprecated(message = "暂不使用，需要服务端配置后生效")
    public static /* synthetic */ void getHeight$annotations() {
    }

    @Deprecated(message = "暂不使用，需要服务端配置后生效")
    public static /* synthetic */ void getWidth$annotations() {
    }

    public final BannerStruct copy(String str, String str2, UrlModel urlModel, Integer num, Integer num2, String str3) {
        return new BannerStruct(str, str2, urlModel, num, num2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BannerStruct)) {
            return false;
        }
        BannerStruct bannerStruct = (BannerStruct) obj;
        return Intrinsics.areEqual(this.bid, bannerStruct.bid) && Intrinsics.areEqual(this.title, bannerStruct.title) && Intrinsics.areEqual(this.bannerUrl, bannerStruct.bannerUrl) && Intrinsics.areEqual(this.height, bannerStruct.height) && Intrinsics.areEqual(this.width, bannerStruct.width) && Intrinsics.areEqual(this.schema, bannerStruct.schema);
    }

    public int hashCode() {
        String str = this.bid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.bannerUrl;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Integer num = this.height;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.width;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.schema;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BannerStruct(bid=");
        sb.append(this.bid);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", bannerUrl=");
        sb.append(this.bannerUrl);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getBannerUrl() {
        return this.bannerUrl;
    }

    public final String getBid() {
        return this.bid;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public BannerStruct() {
        this(null, null, null, null, null, null);
    }

    public BannerStruct(String str, String str2, UrlModel urlModel, Integer num, Integer num2, String str3) {
        this.bid = str;
        this.title = str2;
        this.bannerUrl = urlModel;
        this.height = num;
        this.width = num2;
        this.schema = str3;
    }
}
