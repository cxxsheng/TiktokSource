package com.ss.android.ugc.aweme.usercenter.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class BasicUserV2IdlModel extends BaseIdlModel {

    @SerializedName("account_cert_info")
    public String accountCertInfo;

    @SerializedName("avatar_thumb")
    public UrlModel avatarThumb;

    @SerializedName("custom_verify")
    public String customVerify;

    @SerializedName("enterprise_verify_reason")
    public String enterpriseVerifyReason;

    @SerializedName("follow_status")
    public int followStatus;

    @SerializedName("follower_status")
    public int followerStatus;

    @SerializedName("gender")
    public int gender;

    @SerializedName("nickname")
    public String nickname;

    @SerializedName("remark_name")
    public String remarkName;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("secret")
    public int secret;

    @SerializedName("short_id")
    public String shortId;

    @SerializedName("signature")
    public String signature;

    @SerializedName("uid")
    public String uid;

    @SerializedName("unique_id")
    public String uniqueId;

    @SerializedName("verification_type")
    public int verificationType;

    @Deprecated(message = "黄蓝V升级", replaceWith = @ReplaceWith(expression = "account_cert_info", imports = {}))
    public static /* synthetic */ void getCustomVerify$annotations() {
    }

    @Deprecated(message = "黄蓝V升级", replaceWith = @ReplaceWith(expression = "account_cert_info", imports = {}))
    public static /* synthetic */ void getEnterpriseVerifyReason$annotations() {
    }

    public final String getAccountCertInfo() {
        return this.accountCertInfo;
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

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final int getFollowerStatus() {
        return this.followerStatus;
    }

    public final int getGender() {
        return this.gender;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getRemarkName() {
        return this.remarkName;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final int getSecret() {
        return this.secret;
    }

    public final String getShortId() {
        return this.shortId;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final int getVerificationType() {
        return this.verificationType;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel
    public String getPrimaryKey() {
        String str = this.uid;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void setAccountCertInfo(String str) {
        this.accountCertInfo = str;
    }

    public final void setAvatarThumb(UrlModel urlModel) {
        this.avatarThumb = urlModel;
    }

    public final void setCustomVerify(String str) {
        this.customVerify = str;
    }

    public final void setEnterpriseVerifyReason(String str) {
        this.enterpriseVerifyReason = str;
    }

    public final void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public final void setFollowerStatus(int i) {
        this.followerStatus = i;
    }

    public final void setGender(int i) {
        this.gender = i;
    }

    public final void setNickname(String str) {
        this.nickname = str;
    }

    public final void setRemarkName(String str) {
        this.remarkName = str;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setSecret(int i) {
        this.secret = i;
    }

    public final void setShortId(String str) {
        this.shortId = str;
    }

    public final void setSignature(String str) {
        this.signature = str;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void setUniqueId(String str) {
        this.uniqueId = str;
    }

    public final void setVerificationType(int i) {
        this.verificationType = i;
    }

    public final void copyFrom(BasicUserV2IdlModel from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String str = from.uid;
        if (str == null) {
            str = "";
        }
        this.uid = str;
        this.secUid = from.secUid;
        this.shortId = from.shortId;
        this.uniqueId = from.uniqueId;
        this.nickname = from.nickname;
        this.avatarThumb = from.avatarThumb;
        this.remarkName = from.remarkName;
        this.followStatus = from.followStatus;
        this.followerStatus = from.followerStatus;
        this.signature = from.signature;
        this.customVerify = from.customVerify;
        this.enterpriseVerifyReason = from.enterpriseVerifyReason;
        this.accountCertInfo = from.accountCertInfo;
        this.verificationType = from.verificationType;
        this.secret = from.secret;
        this.gender = from.gender;
    }
}
