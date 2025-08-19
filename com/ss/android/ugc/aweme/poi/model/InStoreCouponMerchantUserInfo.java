package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class InStoreCouponMerchantUserInfo implements Serializable {

    @SerializedName("avatar")
    public final com.ss.android.ugc.aweme.share.command.UrlStruct avatar;

    @SerializedName("desc")
    public final String desc;

    @SerializedName("is_follow")
    public final Boolean isFollow;

    @SerializedName("merchant_id")
    public final Long merchant_id;

    @SerializedName("nick_name")
    public final String nick_name;

    @SerializedName("sec_uid")
    public final String sec_uid;

    @SerializedName("user_id")
    public final Long user_id;

    public final InStoreCouponMerchantUserInfo copy(String str, com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct, Long l, String str2, Long l2, String str3, Boolean bool) {
        return new InStoreCouponMerchantUserInfo(str, urlStruct, l, str2, l2, str3, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InStoreCouponMerchantUserInfo)) {
            return false;
        }
        InStoreCouponMerchantUserInfo inStoreCouponMerchantUserInfo = (InStoreCouponMerchantUserInfo) obj;
        return Intrinsics.areEqual(this.nick_name, inStoreCouponMerchantUserInfo.nick_name) && Intrinsics.areEqual(this.avatar, inStoreCouponMerchantUserInfo.avatar) && Intrinsics.areEqual(this.user_id, inStoreCouponMerchantUserInfo.user_id) && Intrinsics.areEqual(this.sec_uid, inStoreCouponMerchantUserInfo.sec_uid) && Intrinsics.areEqual(this.merchant_id, inStoreCouponMerchantUserInfo.merchant_id) && Intrinsics.areEqual(this.desc, inStoreCouponMerchantUserInfo.desc) && Intrinsics.areEqual(this.isFollow, inStoreCouponMerchantUserInfo.isFollow);
    }

    public int hashCode() {
        String str = this.nick_name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct = this.avatar;
        int iHashCode2 = (iHashCode + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        Long l = this.user_id;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.sec_uid;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.merchant_id;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.desc;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isFollow;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InStoreCouponMerchantUserInfo(nick_name=");
        sb.append(this.nick_name);
        sb.append(", avatar=");
        sb.append(this.avatar);
        sb.append(", user_id=");
        sb.append(this.user_id);
        sb.append(", sec_uid=");
        sb.append(this.sec_uid);
        sb.append(", merchant_id=");
        sb.append(this.merchant_id);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", isFollow=");
        sb.append(this.isFollow);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final com.ss.android.ugc.aweme.share.command.UrlStruct getAvatar() {
        return this.avatar;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final Long getMerchant_id() {
        return this.merchant_id;
    }

    public final String getNick_name() {
        return this.nick_name;
    }

    public final String getSec_uid() {
        return this.sec_uid;
    }

    public final Long getUser_id() {
        return this.user_id;
    }

    public final Boolean isFollow() {
        return this.isFollow;
    }

    public InStoreCouponMerchantUserInfo() {
        this(null, null, null, null, null, null, null);
    }

    public InStoreCouponMerchantUserInfo(String str, com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct, Long l, String str2, Long l2, String str3, Boolean bool) {
        this.nick_name = str;
        this.avatar = urlStruct;
        this.user_id = l;
        this.sec_uid = str2;
        this.merchant_id = l2;
        this.desc = str3;
        this.isFollow = bool;
    }
}
