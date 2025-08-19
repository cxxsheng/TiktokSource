package com.bytedance.locallife.poi.newdetail.component;

import com.bytedance.locallife.dito.common.data.UrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiMerchantFollowData implements Serializable {

    @SerializedName("avatar_url")
    public UrlModel avatarUrl;

    @SerializedName("certified")
    public boolean certified;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("followed")
    public boolean followed;

    @SerializedName("merchant_account_id")
    public String merchantAccountId;

    @SerializedName("merchant_page")
    public String merchantPage;

    @SerializedName("merchant_user_id")
    public String merchantUserid;

    @SerializedName("name")
    public String name;

    public final PoiMerchantFollowData copy(UrlModel urlModel, boolean z, String str, boolean z2, String str2, String str3, String str4, String str5) {
        return new PoiMerchantFollowData(urlModel, z, str, z2, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiMerchantFollowData)) {
            return false;
        }
        PoiMerchantFollowData poiMerchantFollowData = (PoiMerchantFollowData) obj;
        return Intrinsics.areEqual(this.avatarUrl, poiMerchantFollowData.avatarUrl) && this.certified == poiMerchantFollowData.certified && Intrinsics.areEqual(this.content, poiMerchantFollowData.content) && this.followed == poiMerchantFollowData.followed && Intrinsics.areEqual(this.merchantPage, poiMerchantFollowData.merchantPage) && Intrinsics.areEqual(this.merchantUserid, poiMerchantFollowData.merchantUserid) && Intrinsics.areEqual(this.merchantAccountId, poiMerchantFollowData.merchantAccountId) && Intrinsics.areEqual(this.name, poiMerchantFollowData.name);
    }

    public int hashCode() {
        UrlModel urlModel = this.avatarUrl;
        int iHashCode = (((urlModel == null ? 0 : urlModel.hashCode()) * 31) + (this.certified ? 1231 : 1237)) * 31;
        String str = this.content;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.followed ? 1231 : 1237)) * 31;
        String str2 = this.merchantPage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.merchantUserid;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.merchantAccountId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.name;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiMerchantFollowData(avatarUrl=");
        sb.append(this.avatarUrl);
        sb.append(", certified=");
        sb.append(this.certified);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", followed=");
        sb.append(this.followed);
        sb.append(", merchantPage=");
        sb.append(this.merchantPage);
        sb.append(", merchantUserid=");
        sb.append(this.merchantUserid);
        sb.append(", merchantAccountId=");
        sb.append(this.merchantAccountId);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getAvatarUrl() {
        return this.avatarUrl;
    }

    public final boolean getCertified() {
        return this.certified;
    }

    public final String getContent() {
        return this.content;
    }

    public final boolean getFollowed() {
        return this.followed;
    }

    public final String getMerchantAccountId() {
        return this.merchantAccountId;
    }

    public final String getMerchantPage() {
        return this.merchantPage;
    }

    public final String getMerchantUserid() {
        return this.merchantUserid;
    }

    public final String getName() {
        return this.name;
    }

    public PoiMerchantFollowData() {
        this(null, false, null, false, null, null, null, null);
    }

    public final void setAvatarUrl(UrlModel urlModel) {
        this.avatarUrl = urlModel;
    }

    public final void setCertified(boolean z) {
        this.certified = z;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setFollowed(boolean z) {
        this.followed = z;
    }

    public final void setMerchantAccountId(String str) {
        this.merchantAccountId = str;
    }

    public final void setMerchantPage(String str) {
        this.merchantPage = str;
    }

    public final void setMerchantUserid(String str) {
        this.merchantUserid = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public PoiMerchantFollowData(UrlModel urlModel, boolean z, String str, boolean z2, String str2, String str3, String str4, String str5) {
        this.avatarUrl = urlModel;
        this.certified = z;
        this.content = str;
        this.followed = z2;
        this.merchantPage = str2;
        this.merchantUserid = str3;
        this.merchantAccountId = str4;
        this.name = str5;
    }
}
