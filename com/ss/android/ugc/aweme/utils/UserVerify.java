package com.ss.android.ugc.aweme.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class UserVerify {
    public final UrlModel avatarThumb;
    public final String customVerify;
    public final String enterpriseVerifyReason;
    public final UserCertInfo userCertInfo;
    public final Integer verificationType;
    public final String weiboVerify;

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "userCertInfo", imports = {}))
    public static /* synthetic */ void getCustomVerify$annotations() {
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "userCertInfo", imports = {}))
    public static /* synthetic */ void getEnterpriseVerifyReason$annotations() {
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "userCertInfo", imports = {}))
    public static /* synthetic */ void getVerificationType$annotations() {
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "userCertInfo", imports = {}))
    public static /* synthetic */ void getWeiboVerify$annotations() {
    }

    public final UserVerify copy(UrlModel urlModel, String str, String str2, Integer num, String str3, UserCertInfo userCertInfo) {
        return new UserVerify(urlModel, str, str2, num, str3, userCertInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserVerify)) {
            return false;
        }
        UserVerify userVerify = (UserVerify) obj;
        return Intrinsics.areEqual(this.avatarThumb, userVerify.avatarThumb) && Intrinsics.areEqual(this.customVerify, userVerify.customVerify) && Intrinsics.areEqual(this.enterpriseVerifyReason, userVerify.enterpriseVerifyReason) && Intrinsics.areEqual(this.verificationType, userVerify.verificationType) && Intrinsics.areEqual(this.weiboVerify, userVerify.weiboVerify) && Intrinsics.areEqual(this.userCertInfo, userVerify.userCertInfo);
    }

    public int hashCode() {
        UrlModel urlModel = this.avatarThumb;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.customVerify;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.enterpriseVerifyReason;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.verificationType;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.weiboVerify;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UserCertInfo userCertInfo = this.userCertInfo;
        return iHashCode5 + (userCertInfo != null ? userCertInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserVerify(avatarThumb=");
        sb.append(this.avatarThumb);
        sb.append(", customVerify=");
        sb.append(this.customVerify);
        sb.append(", enterpriseVerifyReason=");
        sb.append(this.enterpriseVerifyReason);
        sb.append(", verificationType=");
        sb.append(this.verificationType);
        sb.append(", weiboVerify=");
        sb.append(this.weiboVerify);
        sb.append(", userCertInfo=");
        sb.append(this.userCertInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public final String getCustomVerify() {
        return this.customVerify;
    }

    public final String getEnterpriseVerifyReason() {
        return this.enterpriseVerifyReason;
    }

    public final UserCertInfo getUserCertInfo() {
        return this.userCertInfo;
    }

    public final Integer getVerificationType() {
        return this.verificationType;
    }

    public final String getWeiboVerify() {
        return this.weiboVerify;
    }

    public UserVerify() {
        this(null, null, null, -1, null, null);
    }

    public UserVerify(UrlModel urlModel, String str, String str2, Integer num, String str3, UserCertInfo userCertInfo) {
        this.avatarThumb = urlModel;
        this.customVerify = str;
        this.enterpriseVerifyReason = str2;
        this.verificationType = num;
        this.weiboVerify = str3;
        this.userCertInfo = userCertInfo;
    }
}
