package com.ss.android.ugc.aweme.framework.storage.entity;

import X.C115O;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class LocalBasicUser implements Serializable {
    public static final C115O Companion = new C115O();

    @SerializedName("account_cert_info")
    public String accountCertInfo;

    @SerializedName("avatar_thumb")
    public UrlModel avatarThumb;
    public String avatarThumbStr;

    @SerializedName("custom_verify")
    public String customVerify;

    @SerializedName("enterprise_verify_reason")
    public String enterpriseVerifyReason;

    @SerializedName("nickname")
    public String nickName;
    public String nickNamePinYin;
    public String nickNamePinYinInitial;

    @SerializedName("remark_name")
    public String remarkName;
    public String remarkNamePinYin;
    public String remarkNamePinYinInitial;
    public int searchType;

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

    @SerializedName("sec_uid")
    public String secUid = "";

    @SerializedName("follow_status")
    public int followStatus = -1;

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "account_cert_info", imports = {}))
    public static /* synthetic */ void getCustomVerify$annotations() {
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "account_cert_info", imports = {}))
    public static /* synthetic */ void getEnterpriseVerifyReason$annotations() {
    }

    @JvmStatic
    public static final IMUser toIMUser(LocalBasicUser localBasicUser) {
        Companion.getClass();
        return C115O.LIZ(localBasicUser);
    }

    @JvmStatic
    public static final User toUser(LocalBasicUser localBasicUser) {
        Companion.getClass();
        return C115O.LIZIZ(localBasicUser);
    }

    public final String getAccountCertInfo() {
        return this.accountCertInfo;
    }

    public final UrlModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public final String getAvatarThumbStr() {
        return this.avatarThumbStr;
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

    public final String getNickName() {
        return this.nickName;
    }

    public final String getNickNamePinYin() {
        return this.nickNamePinYin;
    }

    public final String getNickNamePinYinInitial() {
        return this.nickNamePinYinInitial;
    }

    public final String getRemarkName() {
        return this.remarkName;
    }

    public final String getRemarkNamePinYin() {
        return this.remarkNamePinYin;
    }

    public final String getRemarkNamePinYinInitial() {
        return this.remarkNamePinYinInitial;
    }

    public final int getSearchType() {
        return this.searchType;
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

    public final boolean isSecret() {
        if (this.secret == 1) {
            return true;
        }
        return false;
    }

    public final void setAccountCertInfo(String str) {
        this.accountCertInfo = str;
    }

    public final void setAvatarThumb(UrlModel urlModel) {
        this.avatarThumb = urlModel;
    }

    public final void setAvatarThumbStr(String str) {
        this.avatarThumbStr = str;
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

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final void setNickNamePinYin(String str) {
        this.nickNamePinYin = str;
    }

    public final void setNickNamePinYinInitial(String str) {
        this.nickNamePinYinInitial = str;
    }

    public final void setRemarkName(String str) {
        this.remarkName = str;
    }

    public final void setRemarkNamePinYin(String str) {
        this.remarkNamePinYin = str;
    }

    public final void setRemarkNamePinYinInitial(String str) {
        this.remarkNamePinYinInitial = str;
    }

    public final void setSearchType(int i) {
        this.searchType = i;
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

    public final void setSecUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secUid = str;
    }

    @JvmStatic
    public static final LocalBasicUser toLocalBasicUser(User user) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(user, "user");
        LocalBasicUser localBasicUser = new LocalBasicUser();
        localBasicUser.setUid(user.getUid());
        String secUid = user.getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        localBasicUser.setSecUid(secUid);
        localBasicUser.setNickName(user.getNickname());
        localBasicUser.setAvatarThumb(user.getAvatarThumb());
        localBasicUser.setFollowStatus(user.getFollowStatus());
        localBasicUser.setUniqueId(user.getUniqueId());
        localBasicUser.setShortId(user.getShortId());
        localBasicUser.setRemarkName(user.getRemarkName());
        localBasicUser.setSignature(user.getSignature());
        localBasicUser.setVerificationType(user.getVerificationType());
        localBasicUser.setCustomVerify(user.getCustomVerify());
        localBasicUser.setEnterpriseVerifyReason(user.getEnterpriseVerifyReason());
        localBasicUser.setAccountCertInfo(user.accountCertInfo);
        localBasicUser.setSecret(user.isSecret() ? 1 : 0);
        return localBasicUser;
    }
}
