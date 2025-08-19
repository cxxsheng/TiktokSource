package com.ss.android.ugc.aweme.localize.biz.user;

import X.C378230ElW;
import X.C381600Eqx;
import X.InterfaceC1844670xzi;
import X.InterfaceC381580Eqv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.IMContactUCAndroidSettings;
import com.ss.android.ugc.aweme.localize.tabledefine.LocalizeRelationBaseEntity;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes54.dex */
public final class LocalizeUserEntity extends LocalizeRelationBaseEntity implements InterfaceC381580Eqv, InterfaceC1844670xzi {
    public static final C378230ElW Companion = new C378230ElW();

    @SerializedName("account_cert_info")
    public String accountCertInfo;

    @SerializedName("avatar_small")
    public UrlModel avatarSmall;
    public transient String avatarSmallString;

    @SerializedName("avatar_thumb")
    public UrlModel avatarThumb;
    public transient String avatarThumbString;

    @SerializedName("commerce_user_level")
    public int commerceUserLevel;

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
    public transient String initialLetter;

    @SerializedName("mate_add_permission")
    public int mateAddPermission;
    public transient int needBuildFtsIndex = 1;
    public transient String nickNameInitial;
    public transient String nickNamePinyin;

    @SerializedName("nickname")
    public String nickname;
    public transient String remarkInitial;

    @SerializedName("remark_name")
    public String remarkName;
    public transient String remarkPinyin;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("secret")
    public int secret;

    @SerializedName("short_id")
    public String shortId;

    @SerializedName("signature")
    public String signature;
    public transient String sortWeight;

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

    @Override // com.ss.android.ugc.aweme.localize.tabledefine.LocalizeRelationBaseEntity, X.InterfaceC377530EkO
    public void deserialize() {
    }

    @Deprecated(message = "no follow field")
    public int getFollowStatus() {
        return 0;
    }

    public final String getAccountCertInfo() {
        return this.accountCertInfo;
    }

    public final String getAvatarSmallString() {
        return this.avatarSmallString;
    }

    public final String getAvatarThumbString() {
        return this.avatarThumbString;
    }

    public final int getCommerceUserLevel() {
        return this.commerceUserLevel;
    }

    public final String getCustomVerify() {
        return this.customVerify;
    }

    public final String getEnterpriseVerifyReason() {
        return this.enterpriseVerifyReason;
    }

    public final int getFollowStatusValue() {
        return this.followStatus;
    }

    public final int getFollowerStatus() {
        return this.followerStatus;
    }

    public final int getGender() {
        return this.gender;
    }

    public final String getInitialLetter() {
        return this.initialLetter;
    }

    public final int getMateAddPermission() {
        return this.mateAddPermission;
    }

    public final int getNeedBuildFtsIndex() {
        return this.needBuildFtsIndex;
    }

    public final String getNickNameInitial() {
        return this.nickNameInitial;
    }

    public final String getNickNamePinyin() {
        return this.nickNamePinyin;
    }

    public final String getNicknameValue() {
        return this.nickname;
    }

    public final String getRemarkInitial() {
        return this.remarkInitial;
    }

    public final String getRemarkNameValue() {
        return this.remarkName;
    }

    public final String getRemarkPinyin() {
        return this.remarkPinyin;
    }

    public final String getSecUidValue() {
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

    public final String getSortWeight() {
        return this.sortWeight;
    }

    public final String getUidValue() {
        return this.uid;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final int getVerificationType() {
        return this.verificationType;
    }

    @Override // X.InterfaceC1844670xzi
    public String getNickname() {
        String str = this.nickname;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.localize.tabledefine.LocalizeRelationBaseEntity, X.InterfaceC377530EkO
    public String getPrimaryKey() {
        String str = this.uid;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1844670xzi
    public String getRemarkName() {
        String str = this.remarkName;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1844670xzi
    public String getSecUid() {
        String str = this.secUid;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1844670xzi
    public String getUid() {
        String str = this.uid;
        if (str == null) {
            return "";
        }
        return str;
    }

    private final Gson getGson() {
        return GsonProvider.CC.get().getGson();
    }

    public final String getRemarkNameSafely() {
        String str;
        if (!RelationService.INSTANCE.remarkNameService().LJII(this) || (str = this.remarkName) == null) {
            return "";
        }
        return str;
    }

    public final UrlModel getAvatarSmall() {
        Object objCreateFailure;
        UrlModel urlModel = this.avatarSmall;
        if (urlModel != null) {
            return urlModel;
        }
        String str = this.avatarSmallString;
        if (str != null && str.length() > 0) {
            Object obj = null;
            if (1 != 0) {
                try {
                    objCreateFailure = (UrlModel) getGson().fromJson(str, UrlModel.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.biz.us.LocalizeUserEntity", "gavsma1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                this.avatarSmall = (UrlModel) obj;
            }
        }
        return this.avatarSmall;
    }

    public final UrlModel getAvatarThumb() {
        Object objCreateFailure;
        UrlModel urlModel = this.avatarThumb;
        if (urlModel != null) {
            return urlModel;
        }
        String str = this.avatarThumbString;
        if (str != null && str.length() > 0) {
            Object obj = null;
            if (1 != 0) {
                try {
                    objCreateFailure = (UrlModel) getGson().fromJson(str, UrlModel.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.biz.us.LocalizeUserEntity", "gavthu", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                this.avatarThumb = (UrlModel) obj;
            }
        }
        return this.avatarThumb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.localize.tabledefine.LocalizeRelationBaseEntity, X.InterfaceC377530EkO
    public void serialize() {
        Object objCreateFailure;
        String str;
        String str2;
        UrlModel avatarThumb = getAvatarThumb();
        String str3 = null;
        if (avatarThumb != null) {
            try {
                objCreateFailure = getGson().toJson(avatarThumb);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.biz.us.LocalizeUserEntity", "ser6", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            str = (String) objCreateFailure;
        } else {
            str = null;
        }
        this.avatarThumbString = str;
        UrlModel avatarSmall = getAvatarSmall();
        if (avatarSmall != null) {
            try {
                String json = getGson().toJson(avatarSmall);
                Result.m1866constructorimpl(json);
                str2 = json;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.localize.biz.us.LocalizeUserEntity", "ser6", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
                str2 = objCreateFailure2;
            }
            if (!Result.m1872isFailureimpl(str2)) {
                str3 = str2;
            }
            str3 = str3;
        }
        this.avatarSmallString = str3;
        if (((Boolean) LocalizeUserTablePinyinColumnEnable.LIZ.getValue()).booleanValue()) {
            IMProxy.get().getContactService().LJ().LIZIZ();
            C381600Eqx.LIZ.LIZIZ(this);
        }
        if (IMContactUCAndroidSettings.LIZ().LJ()) {
            this.needBuildFtsIndex = 1;
        }
    }

    public final void setAccountCertInfo(String str) {
        this.accountCertInfo = str;
    }

    public final void setAvatarSmall(UrlModel urlModel) {
        this.avatarSmall = urlModel;
    }

    public final void setAvatarSmallString(String str) {
        this.avatarSmallString = str;
    }

    public final void setAvatarThumb(UrlModel urlModel) {
        this.avatarThumb = urlModel;
    }

    public final void setAvatarThumbString(String str) {
        this.avatarThumbString = str;
    }

    public final void setCommerceUserLevel(int i) {
        this.commerceUserLevel = i;
    }

    public final void setCustomVerify(String str) {
        this.customVerify = str;
    }

    public final void setEnterpriseVerifyReason(String str) {
        this.enterpriseVerifyReason = str;
    }

    public final void setFollowStatusValue(int i) {
        this.followStatus = i;
    }

    public final void setFollowerStatus(int i) {
        this.followerStatus = i;
    }

    public final void setGender(int i) {
        this.gender = i;
    }

    public final void setInitialLetter(String str) {
        this.initialLetter = str;
    }

    public final void setMateAddPermission(int i) {
        this.mateAddPermission = i;
    }

    public final void setNeedBuildFtsIndex(int i) {
        this.needBuildFtsIndex = i;
    }

    public final void setNickNameInitial(String str) {
        this.nickNameInitial = str;
    }

    public final void setNickNamePinyin(String str) {
        this.nickNamePinyin = str;
    }

    public final void setNicknameValue(String str) {
        this.nickname = str;
    }

    public final void setRemarkInitial(String str) {
        this.remarkInitial = str;
    }

    public final void setRemarkNameValue(String str) {
        this.remarkName = str;
    }

    public final void setRemarkPinyin(String str) {
        this.remarkPinyin = str;
    }

    public final void setSecUidValue(String str) {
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

    public final void setSortWeight(String str) {
        this.sortWeight = str;
    }

    public final void setUidValue(String str) {
        this.uid = str;
    }

    public final void setUniqueId(String str) {
        this.uniqueId = str;
    }

    public final void setVerificationType(int i) {
        this.verificationType = i;
    }
}
