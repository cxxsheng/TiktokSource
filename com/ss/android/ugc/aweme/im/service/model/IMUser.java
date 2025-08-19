package com.ss.android.ugc.aweme.im.service.model;

import O.O;
import X.InterfaceC1844670xzi;
import X.InterfaceC375520Eh9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.im.WebcastSpInfo;
import com.ss.android.ugc.aweme.im.service.experiment.AbAvatarUpdateSetting;
import com.ss.android.ugc.aweme.im.service.experiment.IMUserCopyRoleIdFixSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.CommercePermissionStruct;
import com.ss.android.ugc.aweme.profile.model.FormatData;
import com.ss.android.ugc.aweme.profile.model.PersonalTagStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.profile.model.UserPermissionStruct;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.MateRelationStructData;
import com.ss.ugc.aweme.RecommendReasonData;
import com.ss.ugc.aweme.RecommendTemplateStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class IMUser extends IMContact implements InterfaceC1844670xzi, InterfaceC375520Eh9 {
    public static final Companion Companion = new Companion();

    @SerializedName("avatar_small")
    public UrlModel _avatarSmall;
    public transient String _avatarSmallStr;
    public transient String _avatarStr;

    @SerializedName("avatar_thumb")
    public UrlModel _avatarThumb;

    @SerializedName("account_cert_info")
    public String accountCertInfo;

    @SerializedName("alias_nickname")
    public String aiAliasNickName;

    @SerializedName("ai_double_ascription_sec_uid")
    public String aiDoubleAscriptionSecUid;

    @SerializedName("ai_double_sec_uid")
    public String aiDoubleSecUid;

    @SerializedName("avatar_format")
    public FormatData aiFormatData;

    @SerializedName("avatar_signature")
    public String aiSignature;

    @SerializedName("ai_single_chat")
    public int aiSingleChat;

    @SerializedName("avatar_larger")
    public UrlModel avatarLarger;

    @SerializedName("bless_end_time")
    public long blessEndTime;

    @SerializedName("bot_extra_info")
    public BotExtraInfo botExtraInfo;
    public transient String botExtraInfoStr;

    @SerializedName("can_show_group_card")
    public final int canShowGroupCard;
    public transient UserCertInfo certInfo;

    @SerializedName("commerce_permissions")
    public final CommercePermissionStruct commercePermissionStruct;

    @SerializedName("commerce_user_level")
    public int commerceUserLevel;

    @SerializedName("contact_name")
    public String contactName;
    public transient String contactNameInitial;
    public transient String contactNamePinyin;

    @SerializedName("custom_verify")
    public String customVerify;

    @SerializedName("ecom_im_custom_bar_switch")
    public boolean ecomCustomBarSwitch;

    @SerializedName("enterprise_user_info")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public EnterpriseUserInfo enterpriseUserInfo;

    @SerializedName("enterprise_verify_reason")
    public String enterpriseVerifyReason;

    @SerializedName("mplatform_followers_count")
    public int fansCount;

    @SerializedName("follow_status")
    public int followStatus;

    @SerializedName("follow_status_err_code")
    public int followStatusErrCode;

    @SerializedName("follower_status")
    public int followerStatus;
    public transient long friendRecTime;

    @SerializedName("rec_type")
    public int friendRecType;
    public transient String fromUid;

    @SerializedName("gender")
    public int gender;

    @SerializedName("has_virtual_avatar")
    public boolean hasVirtualAvatar;
    public transient String initialLetter;

    @SerializedName("main_ai_double")
    public boolean isAiDoubleMain;

    @SerializedName("is_block")
    public boolean isBlock;

    @SerializedName("is_blocked")
    public boolean isBlocked;

    @SerializedName("enable_wish")
    public boolean isEnableWish;

    @SerializedName("has_e_account_role")
    public boolean isEnterprise;
    public transient boolean isEnterpriseEIMCommandPermission;
    public transient boolean isEnterpriseEmployee;
    public transient boolean isEnterpriseIMMenuPermission;
    public transient boolean isEnterpriseIMMonitorEmployeePermission;
    public transient boolean isEnterpriseIMMonitorPermission;
    public transient boolean isFake;
    public transient boolean isFamiliar;

    @SerializedName("is_group_owner")
    public boolean isGroupOwner;

    @SerializedName("image_send_exempt")
    public boolean isImageExempt;
    public transient boolean isIncentiveChat;

    @SerializedName("is_im_oversea_user")
    public int isOverSeaUser;
    public transient int isRecentContact;

    @SerializedName("is_red_phone_number")
    public boolean isRedPhoneNumber;
    public transient boolean isSecret;

    @SerializedName("with_commerce_entry")
    public boolean isWithCommerceEntry;

    @SerializedName("mate_add_permission")
    public int mateAddPermission;

    @SerializedName("mate_relation")
    public MateRelationStructData mateRelation;

    @SerializedName("mate_status_error")
    public int mateStatusError;

    @SerializedName("max_follower_count")
    public int maxFollowerCount;

    @SerializedName("new_friend_type")
    public int newFriendType;

    @SerializedName("nickname")
    public String nickName;
    public transient String nickNameInitial;
    public transient String nickNamePinyin;

    @SerializedName("offline_info_list")
    public List<? extends OfflineInfo> offlineInfoList;

    @SerializedName("owner_sec_uid")
    public String ownerSecUid;

    @SerializedName("personal_tag_list")
    public List<? extends PersonalTagStruct> personalTagList;

    @SerializedName("phone_number")
    public String phoneNumber;

    @SerializedName("pigeon_daren_status")
    public String pigeonDarenStatus;

    @SerializedName("pigeon_daren_warn_tag")
    public String pigeonDarenWarnTag;

    @SerializedName("im_realname_rebind")
    public int realNameRebind;

    @SerializedName("recommend_reason_relation")
    public String recReasonRelation;

    @SerializedName("recommend_reason")
    public String recommendReason;

    @SerializedName("recommend_reason_data")
    public RecommendReasonData recommendReasonData;

    @SerializedName("recommend_template")
    public RecommendTemplateStruct recommendTemplate;
    public transient String remarkInitial;

    @SerializedName("remark_name")
    public String remarkName;
    public transient String remarkPinyin;

    @SerializedName("im_role_ids")
    public List<Long> roleIds;

    @SerializedName("role_tag")
    public String roleTag;

    @SerializedName("school_name")
    public String schoolName;
    public transient int searchType;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("secret")
    public final int secret;

    @SerializedName("short_id")
    public String shortId;

    @SerializedName("signature")
    public String signature;

    @SerializedName("social_relation_sub_type")
    public int socialRelationSubType;

    @SerializedName("social_relation_type")
    public int socialRelationType;
    public transient String sortWeight;

    @SerializedName("uid")
    public String uid;

    @SerializedName("user_label_str")
    public String userLabelInfo;

    @SerializedName("user_not_see")
    public int userNotSee;

    @SerializedName("user_not_show")
    public int userNotShow;
    public transient Map<String, UserPermissionStruct> userPermission;

    @SerializedName("user_permissions")
    public List<? extends UserPermissionStruct> userPermissionStructList;

    @SerializedName("verification_type")
    public int verificationType;

    @SerializedName("webcast_sp_info")
    public WebcastSpInfo webcastSpInfo;

    @SerializedName("weibo_verify")
    public String weiboVerify;

    @SerializedName("unique_id")
    public String uniqueId = "";

    @SerializedName("can_share_message")
    public int shareStatus = 1;

    @SerializedName("im_activeness")
    public int imActiveLevel = -1;
    public transient long localCreateDataTime = System.currentTimeMillis();
    public transient long lastUpdateUserLabelInfoTime = -1;
    public transient String recType = "";
    public transient int needBuildFtsIndex = 1;

    @JvmStatic
    public static final void adjustFollowStatusIfNot(IMUser iMUser) {
        Companion.getClass();
        Companion.LIZ(iMUser);
    }

    @JvmStatic
    public static final IMUser fromUser(User user) {
        return Companion.fromUser(user);
    }

    @Deprecated(message = "身份信息已废弃", replaceWith = @ReplaceWith(expression = "account_cert_info", imports = {}))
    public static /* synthetic */ void getCustomVerify$annotations() {
    }

    @Deprecated(message = "身份信息已废弃", replaceWith = @ReplaceWith(expression = "account_cert_info", imports = {}))
    public static /* synthetic */ void getEnterpriseVerifyReason$annotations() {
    }

    public static /* synthetic */ void getFollowStatus$annotations() {
    }

    public static /* synthetic */ void getFriendRecType$annotations() {
    }

    public static /* synthetic */ void getMateAddPermission$annotations() {
    }

    @Deprecated(message = "请使用 User?.recommendReasonRelationCompat，在 relation_api 组件 FamiliarUtils 文件")
    public static /* synthetic */ void getRecReasonRelation$annotations() {
    }

    @JvmStatic
    public static final boolean isInvalidUser(String str) {
        Companion.getClass();
        return Companion.LIZIZ(str);
    }

    @JvmStatic
    public static final boolean isSelf(String str) {
        Companion.getClass();
        return Companion.LIZJ(str);
    }

    @JvmStatic
    public static final User toUser(IMUser iMUser) {
        Companion.getClass();
        return Companion.LIZLLL(iMUser);
    }

    @JvmStatic
    public static final User toUser(IMUser iMUser, User user) {
        Companion.getClass();
        Companion.LJ(iMUser, user);
        return user;
    }

    @JvmStatic
    public static final void updateRemarkNameIfNot(IMUser iMUser) {
        Companion.getClass();
        Companion.LJFF(iMUser);
    }

    /* loaded from: classes45.dex */
    public static final class BotExtraInfo implements Serializable {

        @SerializedName("skill_info")
        public final SkillInfo skillInfo;

        public final BotExtraInfo copy(SkillInfo skillInfo) {
            return new BotExtraInfo(skillInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof BotExtraInfo) && Intrinsics.areEqual(this.skillInfo, ((BotExtraInfo) obj).skillInfo);
        }

        public int hashCode() {
            SkillInfo skillInfo = this.skillInfo;
            if (skillInfo == null) {
                return 0;
            }
            return skillInfo.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BotExtraInfo(skillInfo=");
            sb.append(this.skillInfo);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final SkillInfo getSkillInfo() {
            return this.skillInfo;
        }

        public BotExtraInfo() {
            this(null);
        }

        public BotExtraInfo(SkillInfo skillInfo) {
            this.skillInfo = skillInfo;
        }
    }

    /* loaded from: classes45.dex */
    public static final class Skill implements Serializable {

        @SerializedName(MiPushMessage.KEY_DESC)
        public final String desc;

        @SerializedName("filtered_group_types")
        public final List<Integer> filteredGroupTypes;

        @SerializedName("switch_info")
        public final SkillSwitch skillSwitch;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public final String title;

        public final Skill copy(String str, String str2, SkillSwitch skillSwitch, List<Integer> list) {
            return new Skill(str, str2, skillSwitch, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Skill)) {
                return false;
            }
            Skill skill = (Skill) obj;
            return Intrinsics.areEqual(this.title, skill.title) && Intrinsics.areEqual(this.desc, skill.desc) && Intrinsics.areEqual(this.skillSwitch, skill.skillSwitch) && Intrinsics.areEqual(this.filteredGroupTypes, skill.filteredGroupTypes);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.desc;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            SkillSwitch skillSwitch = this.skillSwitch;
            int iHashCode3 = (iHashCode2 + (skillSwitch == null ? 0 : skillSwitch.hashCode())) * 31;
            List<Integer> list = this.filteredGroupTypes;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Skill(title=");
            sb.append(this.title);
            sb.append(", desc=");
            sb.append(this.desc);
            sb.append(", skillSwitch=");
            sb.append(this.skillSwitch);
            sb.append(", filteredGroupTypes=");
            sb.append(this.filteredGroupTypes);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDesc() {
            return this.desc;
        }

        public final List<Integer> getFilteredGroupTypes() {
            return this.filteredGroupTypes;
        }

        public final SkillSwitch getSkillSwitch() {
            return this.skillSwitch;
        }

        public final String getTitle() {
            return this.title;
        }

        public Skill() {
            this(null, null, null, null);
        }

        public Skill(String str, String str2, SkillSwitch skillSwitch, List<Integer> list) {
            this.title = str;
            this.desc = str2;
            this.skillSwitch = skillSwitch;
            this.filteredGroupTypes = list;
        }
    }

    /* loaded from: classes45.dex */
    public static final class SkillInfo implements Serializable {

        @SerializedName("skills")
        public final List<Skill> skills;

        public final SkillInfo copy(List<Skill> list) {
            return new SkillInfo(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SkillInfo) && Intrinsics.areEqual(this.skills, ((SkillInfo) obj).skills);
        }

        public int hashCode() {
            List<Skill> list = this.skills;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SkillInfo(skills=");
            sb.append(this.skills);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<Skill> getSkills() {
            return this.skills;
        }

        public SkillInfo() {
            this(null);
        }

        public SkillInfo(List<Skill> list) {
            this.skills = list;
        }
    }

    /* loaded from: classes45.dex */
    public static final class SkillSwitch implements Serializable {

        @SerializedName("type")
        public final int type;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.type)};
        }

        public final SkillSwitch copy(int i) {
            return new SkillSwitch(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SkillSwitch) {
                return CheckNpe.checkEqual(((SkillSwitch) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("IMUser$SkillSwitch:%s", getObjects());
        }

        public final int getType() {
            return this.type;
        }

        public SkillSwitch() {
            this(-1);
        }

        public SkillSwitch(int i) {
            this.type = i;
        }
    }

    public final String getAccountCertInfo() {
        return this.accountCertInfo;
    }

    public final String getAiAliasNickName() {
        return this.aiAliasNickName;
    }

    public final String getAiDoubleAscriptionSecUid() {
        return this.aiDoubleAscriptionSecUid;
    }

    public final String getAiDoubleSecUid() {
        return this.aiDoubleSecUid;
    }

    public final FormatData getAiFormatData() {
        return this.aiFormatData;
    }

    public final String getAiSignature() {
        return this.aiSignature;
    }

    public final int getAiSingleChat() {
        return this.aiSingleChat;
    }

    public final UrlModel getAvatarLarger() {
        return this.avatarLarger;
    }

    public final String getAvatarStr() {
        return this._avatarStr;
    }

    public final long getBlessEndTime() {
        return this.blessEndTime;
    }

    public final BotExtraInfo getBotExtraInfo() {
        return this.botExtraInfo;
    }

    public final int getCommerceUserLevel() {
        return this.commerceUserLevel;
    }

    public final String getContactName() {
        return this.contactName;
    }

    public final String getContactNameInitial() {
        return this.contactNameInitial;
    }

    public final String getContactNamePinyin() {
        return this.contactNamePinyin;
    }

    public final String getCustomVerify() {
        return this.customVerify;
    }

    public final boolean getEcomCustomBarSwitch() {
        return this.ecomCustomBarSwitch;
    }

    public final EnterpriseUserInfo getEnterpriseUserInfo() {
        return this.enterpriseUserInfo;
    }

    public final String getEnterpriseVerifyReason() {
        return this.enterpriseVerifyReason;
    }

    public final int getFansCount() {
        return this.fansCount;
    }

    public final int getFollowStatusErrCode() {
        return this.followStatusErrCode;
    }

    public final int getFollowerStatus() {
        return this.followerStatus;
    }

    public final long getFriendRecTime() {
        return this.friendRecTime;
    }

    public final int getFriendRecType() {
        return this.friendRecType;
    }

    public final String getFromUid() {
        return this.fromUid;
    }

    public final int getGender() {
        return this.gender;
    }

    public final boolean getHasVirtualAvatar() {
        return this.hasVirtualAvatar;
    }

    public final int getImActiveLevel() {
        return this.imActiveLevel;
    }

    public final String getInitialLetter() {
        return this.initialLetter;
    }

    public final long getLastUpdateUserLabelInfoTime() {
        return this.lastUpdateUserLabelInfoTime;
    }

    public final long getLocalCreateDataTime() {
        return this.localCreateDataTime;
    }

    public final int getMateAddPermission() {
        return this.mateAddPermission;
    }

    public final MateRelationStructData getMateRelation() {
        return this.mateRelation;
    }

    public final int getMateStatusError() {
        return this.mateStatusError;
    }

    public final int getMaxFollowerCount() {
        return this.maxFollowerCount;
    }

    public final int getNeedBuildFtsIndex() {
        return this.needBuildFtsIndex;
    }

    public final int getNewFriendType() {
        return this.newFriendType;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getNickName() {
        return this.nickName;
    }

    public final String getNickNameInitial() {
        return this.nickNameInitial;
    }

    public final String getNickNamePinyin() {
        return this.nickNamePinyin;
    }

    @Override // X.InterfaceC1844670xzi
    public String getNickname() {
        return this.nickName;
    }

    public final List<OfflineInfo> getOfflineInfoList() {
        return this.offlineInfoList;
    }

    public final String getOwnerSecUid() {
        return this.ownerSecUid;
    }

    public final List<PersonalTagStruct> getPersonalTagList() {
        return this.personalTagList;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getPigeonDarenStatus() {
        return this.pigeonDarenStatus;
    }

    public final String getPigeonDarenWarnTag() {
        return this.pigeonDarenWarnTag;
    }

    public final int getRealNameRebind() {
        return this.realNameRebind;
    }

    public final String getRecReasonRelation() {
        return this.recReasonRelation;
    }

    public final String getRecType() {
        return this.recType;
    }

    public final String getRecommendReason() {
        return this.recommendReason;
    }

    public final RecommendReasonData getRecommendReasonData() {
        return this.recommendReasonData;
    }

    public final RecommendTemplateStruct getRecommendTemplate() {
        return this.recommendTemplate;
    }

    public final String getRemarkInitial() {
        return this.remarkInitial;
    }

    @Override // X.InterfaceC1844670xzi
    @Deprecated(message = "使用扩展函数 IMUser?.getRemarkNameSafely() 替代", replaceWith = @ReplaceWith(expression = "getRemarkNameSafely()", imports = {"com.common.utils.getRemarkNameSafely"}))
    public String getRemarkName() {
        return this.remarkName;
    }

    public final String getRemarkPinyin() {
        return this.remarkPinyin;
    }

    public final List<Long> getRoleIds() {
        return this.roleIds;
    }

    public final String getRoleTag() {
        return this.roleTag;
    }

    public final String getSchoolName() {
        return this.schoolName;
    }

    public final int getSearchType() {
        return this.searchType;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getSecUid() {
        return this.secUid;
    }

    public final int getShareStatus() {
        return this.shareStatus;
    }

    public final String getShortId() {
        return this.shortId;
    }

    public final String getSignature() {
        return this.signature;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getSingleId() {
        return this.uid;
    }

    public final int getSocialRelationSubType() {
        return this.socialRelationSubType;
    }

    public final int getSocialRelationType() {
        return this.socialRelationType;
    }

    public final String getSortWeight() {
        return this.sortWeight;
    }

    @Override // X.InterfaceC1844670xzi
    public String getUid() {
        return this.uid;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getUidS() {
        return this.uid;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final String getUserLabelInfo() {
        return this.userLabelInfo;
    }

    public final int getUserNotSee() {
        return this.userNotSee;
    }

    public final int getUserNotShow() {
        return this.userNotShow;
    }

    public final List<UserPermissionStruct> getUserPermissionStructList() {
        return this.userPermissionStructList;
    }

    public final int getVerificationType() {
        return this.verificationType;
    }

    public final WebcastSpInfo getWebcastSpInfo() {
        return this.webcastSpInfo;
    }

    public final String getWeiboVerify() {
        return this.weiboVerify;
    }

    public final boolean isAiDoubleMain() {
        return this.isAiDoubleMain;
    }

    public final boolean isBlock() {
        return this.isBlock;
    }

    public final boolean isBlocked() {
        return this.isBlocked;
    }

    public final boolean isEnableWish() {
        return this.isEnableWish;
    }

    public final boolean isFake() {
        return this.isFake;
    }

    public final boolean isFamiliar() {
        return this.isFamiliar;
    }

    public final boolean isGroupOwner() {
        return this.isGroupOwner;
    }

    public final boolean isImageExempt() {
        return this.isImageExempt;
    }

    public final boolean isIncentiveChat() {
        return this.isIncentiveChat;
    }

    public final int isOverSeaUser() {
        return this.isOverSeaUser;
    }

    public final int isRecentContact() {
        return this.isRecentContact;
    }

    public final boolean isRedPhoneNumber() {
        return this.isRedPhoneNumber;
    }

    public final boolean isWithCommerceEntry() {
        return this.isWithCommerceEntry;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public UrlModel getDisplayAvatar() {
        return getAvatarThumb();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getUserName() {
        return getDisplayName();
    }

    public final UrlModel getConsultAvatar() {
        WebcastSpInfo webcastSpInfo = this.webcastSpInfo;
        if (webcastSpInfo != null) {
            return webcastSpInfo.getSpAvatar();
        }
        return null;
    }

    public final String getConsultName() {
        WebcastSpInfo webcastSpInfo = this.webcastSpInfo;
        if (webcastSpInfo != null) {
            Intrinsics.checkNotNull(webcastSpInfo);
            return webcastSpInfo.getSpName();
        }
        return "";
    }

    public final String getDisplayId() {
        String str = this.uniqueId;
        if (str != null && str.length() != 0) {
            return this.uniqueId;
        }
        return this.shortId;
    }

    public final boolean isSecret() {
        if (this.isSecret || this.secret == 1) {
            return true;
        }
        return false;
    }

    public final String getBotExtraInfoStr() {
        String json;
        String str = this.botExtraInfoStr;
        if (str == null || str.length() == 0) {
            BotExtraInfo botExtraInfo = this.botExtraInfo;
            if (botExtraInfo == null || (json = toJson(botExtraInfo)) == null) {
                json = "";
            }
            this.botExtraInfoStr = json;
        }
        return this.botExtraInfoStr;
    }

    public final UserCertInfo getCertInfo() {
        if (this.certInfo == null) {
            IMExtKt.LJIJJLI(new ALambdaS869S0100000_38(this, 396), (IMExtKt$tryCatch$1) 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000b: INVOKE 
                  (wrap:kotlin.jvm.internal.ALambdaS869S0100000_38:0x0008: CONSTRUCTOR (r2v0 'this' com.ss.android.ugc.aweme.im.service.model.IMUser A[IMMUTABLE_TYPE, THIS]), (396 int) A[MD:(com.ss.android.ugc.aweme.im.service.model.IMUser, int):void (m), WRAPPED] (LINE:196616) call: kotlin.jvm.internal.ALambdaS869S0100000_38.<init>(com.ss.android.ugc.aweme.im.service.model.IMUser, int):void type: CONSTRUCTOR)
                  (wrap:com.im.infra.utils.IMExtKt$tryCatch$1:0x0005: CHECK_CAST (com.im.infra.utils.IMExtKt$tryCatch$1) (wrap:kotlin.jvm.functions.Function1<java.lang.Exception, kotlin.Unit>:0x0002: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:16908290) call: com.im.infra.utils.IMExtKt$tryCatch$1.<init>():void type: CONSTRUCTOR))
                 STATIC call: com.im.infra.utils.IMExtKt.LJIJJLI(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1):java.lang.Object A[MD:(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1):java.lang.Object (m)] (LINE:16908295) in method: com.ss.android.ugc.aweme.im.service.model.IMUser.getCertInfo():com.ss.android.ugc.aweme.profile.model.UserCertInfo, file: classes33.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.im.infra.utils.IMExtKt$tryCatch$1, state: NOT_LOADED
                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:345)
                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                	... 21 more
                */
            /*
                this = this;
                com.ss.android.ugc.aweme.profile.model.UserCertInfo r0 = r2.certInfo
                if (r0 != 0) goto Le
                kotlin.jvm.internal.ALambdaS869S0100000_38 r1 = new kotlin.jvm.internal.ALambdaS869S0100000_38
                r0 = 396(0x18c, float:5.55E-43)
                r1.<init>(r2, r0)
                com.im.infra.utils.IMExtKt.LJIL(r1)
            Le:
                com.ss.android.ugc.aweme.profile.model.UserCertInfo r0 = r2.certInfo
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.service.model.IMUser.getCertInfo():com.ss.android.ugc.aweme.profile.model.UserCertInfo");
        }

        @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
        public String getDisplayName() {
            String str = this.remarkName;
            if (str != null && str.length() != 0) {
                String str2 = this.remarkName;
                Intrinsics.checkNotNull(str2);
                return str2;
            }
            return this.nickName;
        }

        public int getFollowStatus() {
            Companion companion = Companion;
            String str = this.uid;
            companion.getClass();
            if (Companion.LIZJ(str)) {
                return 2;
            }
            return this.followStatus;
        }

        public final String getReportUniqueId() {
            String str = this.shortId;
            String str2 = this.uniqueId;
            if ((str2 == null || str2.length() == 0) && str != null && str.length() != 0) {
                return str;
            }
            return "";
        }

        public int hashCode() {
            String uid;
            if (getUid() == null || (uid = getUid()) == null) {
                return 0;
            }
            return uid.hashCode();
        }

        public final boolean isBusinessAccount() {
            Integer numIsBizAccount;
            UserCertInfo certInfo = getCertInfo();
            if (certInfo == null || (numIsBizAccount = certInfo.isBizAccount()) == null || numIsBizAccount.intValue() != 1) {
                return false;
            }
            return true;
        }

        public final boolean isEnterpriseEIMCommandPermission() {
            EnterpriseUserInfo enterpriseUserInfo;
            if (this.isEnterpriseEIMCommandPermission || ((enterpriseUserInfo = this.enterpriseUserInfo) != null && enterpriseUserInfo.hasPermission("EIMCommand"))) {
                return true;
            }
            return false;
        }

        public final boolean isEnterpriseEmployee() {
            EnterpriseUserInfo enterpriseUserInfo;
            if (this.isEnterpriseEmployee || ((enterpriseUserInfo = this.enterpriseUserInfo) != null && enterpriseUserInfo.hasPermission("Employee"))) {
                return true;
            }
            return false;
        }

        public final boolean isEnterpriseIMMenuPermission() {
            EnterpriseUserInfo enterpriseUserInfo;
            if (this.isEnterpriseIMMenuPermission || ((enterpriseUserInfo = this.enterpriseUserInfo) != null && enterpriseUserInfo.hasPermission("EIMCustomizeMenus"))) {
                return true;
            }
            return false;
        }

        public final boolean isEnterpriseIMMonitorEmployeePermission() {
            EnterpriseUserInfo enterpriseUserInfo;
            if (this.isEnterpriseIMMonitorEmployeePermission || ((enterpriseUserInfo = this.enterpriseUserInfo) != null && enterpriseUserInfo.hasPermission("IMMonitorEmployee"))) {
                return true;
            }
            return false;
        }

        public final boolean isEnterpriseIMMonitorPermission() {
            EnterpriseUserInfo enterpriseUserInfo;
            if (this.isEnterpriseIMMonitorPermission || ((enterpriseUserInfo = this.enterpriseUserInfo) != null && enterpriseUserInfo.hasPermission("IMMonitor"))) {
                return true;
            }
            return false;
        }

        public final boolean isLabelInfoValid() {
            String str = this.userLabelInfo;
            if (str == null || str.length() == 0 || this.lastUpdateUserLabelInfoTime <= 0) {
                return false;
            }
            return true;
        }

        public final boolean isNewBusinessAccount() {
            List<Long> list = this.roleIds;
            if (list != null) {
                PlatformAbility.LIZIZ.getAccount().LJFF();
                if (list.contains(54L)) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public final boolean isUserUnFollowFamiliar() {
            if (this.recommendTemplate != null) {
                return true;
            }
            String str = this.recommendReason;
            if (str != null && str.length() != 0) {
                return true;
            }
            String str2 = this.recReasonRelation;
            if (str2 != null && str2.length() != 0) {
                return true;
            }
            return false;
        }

        public final UrlModel getAvatarSmall() {
            String str;
            if (this._avatarSmall == null && (str = this._avatarSmallStr) != null && str.length() != 0) {
                try {
                    this._avatarSmall = (UrlModel) fromJson(this._avatarSmallStr, UrlModel.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.mo.imu1", "gavsma1", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog.e(e);
                }
            }
            return this._avatarSmall;
        }

        public final String getAvatarSmallStr() {
            boolean z;
            String str = this._avatarSmallStr;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                try {
                    this._avatarSmallStr = toJson(this._avatarSmall);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.mo.imu1", "gavsma1str2", "java/lang/Exception", ProfileManager.VERSION);
                    this._avatarSmallStr = "";
                    IMLog.e(e);
                }
            }
            return this._avatarSmallStr;
        }

        public final UrlModel getAvatarThumb() {
            String str;
            if (this._avatarThumb == null && (str = this._avatarStr) != null && str.length() != 0) {
                try {
                    this._avatarThumb = (UrlModel) fromJson(this._avatarStr, UrlModel.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.mo.imu1", "gavthu", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog.e(e);
                }
            }
            return this._avatarThumb;
        }

        public final String getConsultAvatarStr() {
            boolean z;
            WebcastSpInfo webcastSpInfo = this.webcastSpInfo;
            String json = "";
            if (webcastSpInfo != null) {
                String spAvatarStr = webcastSpInfo.getSpAvatarStr();
                if (spAvatarStr != null && spAvatarStr.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    if (webcastSpInfo.getSpAvatar() != null) {
                        try {
                            json = toJson(webcastSpInfo.getSpAvatar());
                            webcastSpInfo.setSpAvatarStr(json);
                            return json;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.mo.imu1", "gcon24avstr2", "java/lang/Exception", ProfileManager.VERSION);
                            IMLog.e(e);
                        }
                    }
                } else {
                    return webcastSpInfo.getSpAvatarStr();
                }
            }
            return json;
        }

        public final Map<String, UserPermissionStruct> getUserPermission() {
            if (this.userPermission == null && this.userPermissionStructList != null) {
                this.userPermission = new HashMap();
                List<? extends UserPermissionStruct> list = this.userPermissionStructList;
                if (list != null) {
                    for (UserPermissionStruct userPermissionStruct : list) {
                        Map<String, UserPermissionStruct> map = this.userPermission;
                        if (map != null) {
                            map.put(userPermissionStruct.getKey(), userPermissionStruct);
                        }
                    }
                }
            }
            return this.userPermission;
        }

        public final boolean isEnterprise() {
            CommercePermissionStruct commercePermissionStruct;
            List<Long> list;
            String str;
            if (this.isEnterprise || (((commercePermissionStruct = this.commercePermissionStruct) != null && commercePermissionStruct.enterprise == 1) || ((this.commerceUserLevel > 0 && (str = this.enterpriseVerifyReason) != null && str.length() != 0) || ((list = this.roleIds) != null && list.contains(1001L))))) {
                return true;
            }
            return false;
        }

        @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
        public String toUidString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMUser{uid='");
            sb.append(this.uid);
            sb.append("', nickName='");
            sb.append(this.nickName);
            sb.append("', shareStatus=");
            sb.append(this.shareStatus);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public final String toLogString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMUser{uid='");
            sb.append(this.uid);
            sb.append("', followStatus=");
            sb.append(this.followStatus);
            sb.append(", followStatusErrCode=");
            sb.append(this.followStatusErrCode);
            sb.append(", uniqueId='");
            sb.append(this.uniqueId);
            sb.append("', shortId='");
            sb.append(this.shortId);
            sb.append("', followerStatus=");
            sb.append(this.followerStatus);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public final String toSimpleString() {
            return O.C("IMUser{uid='", this.uid, "', secUid='", this.secUid, "', nickName='", this.nickName, "', followStatus=", Integer.valueOf(this.followStatus), ", followStatusErrCode=", Integer.valueOf(this.followStatusErrCode), ", uniqueId='", this.uniqueId, "', shortId='", this.shortId, "', remarkName='", this.remarkName, "', blessEndTime='", Long.valueOf(this.blessEndTime), "', followerStatus=", Integer.valueOf(this.followerStatus), ", isBlock=", Boolean.valueOf(this.isBlock), '}');
        }

        public final IMUser clone() {
            IMUser iMUser = new IMUser();
            iMUser.uid = this.uid;
            iMUser.secUid = this.secUid;
            iMUser.nickName = this.nickName;
            iMUser.gender = this.gender;
            iMUser.signature = this.signature;
            iMUser.setAvatarThumb(getAvatarThumb());
            iMUser.followStatus = this.followStatus;
            iMUser.followStatusErrCode = this.followStatusErrCode;
            iMUser.relationListItemType = this.relationListItemType;
            iMUser.uniqueId = this.uniqueId;
            iMUser.shortId = this.shortId;
            iMUser.weiboVerify = this.weiboVerify;
            iMUser.customVerify = this.customVerify;
            iMUser.schoolName = this.schoolName;
            iMUser.personalTagList = this.personalTagList;
            iMUser.enterpriseVerifyReason = this.enterpriseVerifyReason;
            iMUser.accountCertInfo = this.accountCertInfo;
            iMUser.socialRelationType = this.socialRelationType;
            iMUser.socialRelationSubType = this.socialRelationSubType;
            iMUser.aiSingleChat = this.aiSingleChat;
            iMUser.verificationType = this.verificationType;
            iMUser.remarkName = this.remarkName;
            iMUser.setAvatarStr(getAvatarStr());
            iMUser.initialLetter = this.initialLetter;
            iMUser.sortWeight = this.sortWeight;
            iMUser.remarkPinyin = this.remarkPinyin;
            iMUser.remarkInitial = this.remarkInitial;
            iMUser.nickNamePinyin = this.nickNamePinyin;
            iMUser.nickNameInitial = this.nickNameInitial;
            iMUser.isBlock = this.isBlock;
            iMUser.userNotShow = this.userNotShow;
            iMUser.userNotSee = this.userNotSee;
            iMUser.commerceUserLevel = this.commerceUserLevel;
            iMUser.isWithCommerceEntry = this.isWithCommerceEntry;
            iMUser.isBlocked = this.isBlocked;
            iMUser.maxFollowerCount = this.maxFollowerCount;
            iMUser.recommendReasonData = this.recommendReasonData;
            iMUser.contactName = this.contactName;
            iMUser.contactNamePinyin = this.contactNamePinyin;
            iMUser.contactNameInitial = this.contactNameInitial;
            iMUser.shareStatus = this.shareStatus;
            iMUser.isEnterprise = isEnterprise();
            iMUser.isEnterpriseIMMonitorPermission = isEnterpriseIMMonitorPermission();
            iMUser.isEnterpriseIMMenuPermission = isEnterpriseIMMenuPermission();
            iMUser.isEnterpriseIMMonitorEmployeePermission = isEnterpriseIMMonitorEmployeePermission();
            iMUser.isGroupOwner = this.isGroupOwner;
            iMUser.recommendReason = this.recommendReason;
            iMUser.followerStatus = this.followerStatus;
            iMUser.recType = this.recType;
            iMUser.isSecret = isSecret();
            iMUser.isEnableWish = this.isEnableWish;
            iMUser.avatarLarger = this.avatarLarger;
            iMUser.setAvatarSmall(getAvatarSmall());
            iMUser.setAvatarSmallStr(getAvatarSmallStr());
            iMUser.hasVirtualAvatar = this.hasVirtualAvatar;
            iMUser.pigeonDarenStatus = this.pigeonDarenStatus;
            iMUser.isFamiliar = this.isFamiliar;
            iMUser.fansCount = this.fansCount;
            iMUser.recReasonRelation = this.recReasonRelation;
            iMUser.recommendTemplate = this.recommendTemplate;
            iMUser.webcastSpInfo = this.webcastSpInfo;
            iMUser.realNameRebind = this.realNameRebind;
            List<? extends OfflineInfo> list = this.offlineInfoList;
            if (list != null && !list.isEmpty()) {
                iMUser.offlineInfoList = this.offlineInfoList;
            }
            List<Long> list2 = this.roleIds;
            if (list2 != null && !list2.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                iMUser.roleIds = arrayList;
                List<Long> list3 = this.roleIds;
                Intrinsics.checkNotNull(list3);
                arrayList.addAll(list3);
            }
            iMUser.enterpriseUserInfo = this.enterpriseUserInfo;
            if (this.enterpriseUserInfo != null) {
                iMUser.isEnterpriseIMMonitorPermission = isEnterpriseIMMonitorPermission();
                iMUser.isEnterpriseIMMenuPermission = isEnterpriseIMMenuPermission();
                iMUser.isEnterpriseIMMonitorEmployeePermission = isEnterpriseIMMonitorEmployeePermission();
                iMUser.isEnterpriseEIMCommandPermission = isEnterpriseEIMCommandPermission();
                iMUser.isEnterpriseEmployee = isEnterpriseEmployee();
                iMUser.enterpriseUserInfo = this.enterpriseUserInfo;
            }
            List<? extends UserPermissionStruct> list4 = this.userPermissionStructList;
            if (list4 != null && !list4.isEmpty()) {
                iMUser.userPermissionStructList = this.userPermissionStructList;
            }
            iMUser.newFriendType = this.newFriendType;
            iMUser.fromUid = this.fromUid;
            iMUser.aiDoubleSecUid = this.aiDoubleSecUid;
            iMUser.aiDoubleAscriptionSecUid = this.aiDoubleAscriptionSecUid;
            iMUser.aiSignature = this.aiSignature;
            iMUser.aiFormatData = this.aiFormatData;
            iMUser.imActiveLevel = this.imActiveLevel;
            iMUser.botExtraInfo = this.botExtraInfo;
            iMUser.isOverSeaUser = this.isOverSeaUser;
            iMUser.mateAddPermission = this.mateAddPermission;
            iMUser.mateRelation = this.mateRelation;
            iMUser.aiAliasNickName = this.aiAliasNickName;
            iMUser.isAiDoubleMain = this.isAiDoubleMain;
            iMUser.blessEndTime = this.blessEndTime;
            return iMUser;
        }

        public String toString() {
            return "IMUser{uid='" + this.uid + "', secUid='" + this.secUid + "', nickName='" + this.nickName + "', gender='" + this.gender + "', signature='" + this.signature + "', avatarThumb=" + getAvatarThumb() + ", followStatus=" + this.followStatus + ", followStatusErrCode=" + this.followStatusErrCode + ", uniqueId='" + this.uniqueId + "', shortId='" + this.shortId + "', weiboVerify='" + this.weiboVerify + "', customVerify='" + this.customVerify + "', enterpriseVerifyReason='" + this.enterpriseVerifyReason + "', accountCertInfo='" + this.accountCertInfo + "', socialRelationType='" + this.socialRelationType + "', blessEndTime='" + this.blessEndTime + "', socialRelationSubType='" + this.socialRelationSubType + "', aiSingleChat='" + this.aiSingleChat + "', verificationType=" + this.verificationType + ", remarkName='" + this.remarkName + "', commerceUserLevel=" + this.commerceUserLevel + ", contactName='" + this.contactName + "', withCommerceEntry=" + this.isWithCommerceEntry + ", avatarStr='" + getAvatarStr() + "', sortWeight='" + this.sortWeight + "', initialLetter='" + this.initialLetter + "', remarkPinyin='" + this.remarkPinyin + "', remarkInitial='" + this.remarkInitial + "', nickNamePinyin='" + this.nickNamePinyin + "', nickNameInitial='" + this.nickNameInitial + "', contactNamePinyin='" + this.contactNamePinyin + "', contactNameInitial='" + this.contactNameInitial + "', shareStatus=" + this.shareStatus + ", searchType=" + this.searchType + ", isBlock=" + this.isBlock + ", maxFollowerCount=" + this.maxFollowerCount + ", recommendReasonData=" + this.recommendReasonData + ", userNotShow=" + this.userNotShow + ", userNotSee=" + this.userNotSee + ", isBlocked" + this.isBlocked + ", isFake=" + this.isFake + ", friendRecType=" + this.friendRecType + ", friendRecTime=" + this.friendRecTime + ", enterprise=" + isEnterprise() + ", enterpriseIMMonitorPermission=" + isEnterpriseIMMonitorPermission() + ", enterpriseIMMenuPermission=" + isEnterpriseIMMenuPermission() + ", enterpriseIMMonitorEmployeePermission=" + isEnterpriseIMMonitorEmployeePermission() + ", followerStatus=" + this.followerStatus + ",isSecret" + isSecret() + ",labelInfo" + this.userLabelInfo + ",lastUpdateLabelInfoTime" + this.lastUpdateUserLabelInfoTime + ", webcastSpInfo=" + this.webcastSpInfo + ", avatarSmall=" + getAvatarSmall() + ", hasVirtualAvatar=" + this.hasVirtualAvatar + ", roleIds=" + this.roleIds + ", isOverSeaUser=" + this.isOverSeaUser + '}';
        }

        public final void setAccountCertInfo(String str) {
            this.accountCertInfo = str;
        }

        public final void setAiAliasNickName(String str) {
            this.aiAliasNickName = str;
        }

        public final void setAiDoubleAscriptionSecUid(String str) {
            this.aiDoubleAscriptionSecUid = str;
        }

        public final void setAiDoubleMain(boolean z) {
            this.isAiDoubleMain = z;
        }

        public final void setAiDoubleSecUid(String str) {
            this.aiDoubleSecUid = str;
        }

        public final void setAiFormatData(FormatData formatData) {
            this.aiFormatData = formatData;
        }

        public final void setAiSignature(String str) {
            this.aiSignature = str;
        }

        public final void setAiSingleChat(int i) {
            this.aiSingleChat = i;
        }

        public final void setAvatarLarger(UrlModel urlModel) {
            this.avatarLarger = urlModel;
        }

        public final void setAvatarSmallStr(String str) {
            this._avatarSmallStr = str;
        }

        public final void setAvatarStr(String str) {
            this._avatarStr = str;
        }

        public final void setBlessEndTime(long j) {
            this.blessEndTime = j;
        }

        public final void setBlock(boolean z) {
            this.isBlock = z;
        }

        public final void setBlocked(boolean z) {
            this.isBlocked = z;
        }

        public final void setBotExtraInfo(BotExtraInfo botExtraInfo) {
            this.botExtraInfo = botExtraInfo;
        }

        public final void setCertInfo(UserCertInfo userCertInfo) {
            this.certInfo = userCertInfo;
        }

        public final void setCommerceUserLevel(int i) {
            this.commerceUserLevel = i;
        }

        public final void setContactName(String str) {
            this.contactName = str;
        }

        public final void setContactNameInitial(String str) {
            this.contactNameInitial = str;
        }

        public final void setContactNamePinyin(String str) {
            this.contactNamePinyin = str;
        }

        public final void setCustomVerify(String str) {
            this.customVerify = str;
        }

        public final void setEcomCustomBarSwitch(boolean z) {
            this.ecomCustomBarSwitch = z;
        }

        public final void setEnableWish(boolean z) {
            this.isEnableWish = z;
        }

        public final void setEnterprise(boolean z) {
            this.isEnterprise = z;
        }

        public final void setEnterpriseEIMCommandPermission(boolean z) {
            this.isEnterpriseEIMCommandPermission = z;
        }

        public final void setEnterpriseEmployee(boolean z) {
            this.isEnterpriseEmployee = z;
        }

        public final void setEnterpriseIMMenuPermission(boolean z) {
            this.isEnterpriseIMMenuPermission = z;
        }

        public final void setEnterpriseIMMonitorEmployeePermission(boolean z) {
            this.isEnterpriseIMMonitorEmployeePermission = z;
        }

        public final void setEnterpriseIMMonitorPermission(boolean z) {
            this.isEnterpriseIMMonitorPermission = z;
        }

        public final void setEnterpriseUserInfo(EnterpriseUserInfo enterpriseUserInfo) {
            this.enterpriseUserInfo = enterpriseUserInfo;
        }

        public final void setEnterpriseVerifyReason(String str) {
            this.enterpriseVerifyReason = str;
        }

        public final void setFake(boolean z) {
            this.isFake = z;
        }

        public final void setFamiliar(boolean z) {
            this.isFamiliar = z;
        }

        public final void setFansCount(int i) {
            this.fansCount = i;
        }

        public final void setFollowStatus(int i) {
            this.followStatus = i;
        }

        public final void setFollowStatusErrCode(int i) {
            this.followStatusErrCode = i;
        }

        public final void setFollowerStatus(int i) {
            this.followerStatus = i;
        }

        public final void setFriendRecTime(long j) {
            this.friendRecTime = j;
        }

        public final void setFriendRecType(int i) {
            this.friendRecType = i;
        }

        public final void setFromUid(String str) {
            this.fromUid = str;
        }

        public final void setGender(int i) {
            this.gender = i;
        }

        public final void setGroupOwner(boolean z) {
            this.isGroupOwner = z;
        }

        public final void setHasVirtualAvatar(boolean z) {
            this.hasVirtualAvatar = z;
        }

        public final void setImActiveLevel(int i) {
            this.imActiveLevel = i;
        }

        public final void setImageExempt(boolean z) {
            this.isImageExempt = z;
        }

        public final void setIncentiveChat(boolean z) {
            this.isIncentiveChat = z;
        }

        public final void setInitialLetter(String str) {
            this.initialLetter = str;
        }

        public final void setLastUpdateUserLabelInfoTime(long j) {
            this.lastUpdateUserLabelInfoTime = j;
        }

        public final void setLocalCreateDataTime(long j) {
            this.localCreateDataTime = j;
        }

        public final void setMateAddPermission(int i) {
            this.mateAddPermission = i;
        }

        public final void setMateRelation(MateRelationStructData mateRelationStructData) {
            this.mateRelation = mateRelationStructData;
        }

        public final void setMateStatusError(int i) {
            this.mateStatusError = i;
        }

        public final void setMaxFollowerCount(int i) {
            this.maxFollowerCount = i;
        }

        public final void setNeedBuildFtsIndex(int i) {
            this.needBuildFtsIndex = i;
        }

        public final void setNewFriendType(int i) {
            this.newFriendType = i;
        }

        public final void setNickName(String str) {
            this.nickName = str;
        }

        public final void setNickNameInitial(String str) {
            this.nickNameInitial = str;
        }

        public final void setNickNamePinyin(String str) {
            this.nickNamePinyin = str;
        }

        public final void setOfflineInfoList(List<? extends OfflineInfo> list) {
            this.offlineInfoList = list;
        }

        public final void setOverSeaUser(int i) {
            this.isOverSeaUser = i;
        }

        public final void setOwnerSecUid(String str) {
            this.ownerSecUid = str;
        }

        public final void setPersonalTagList(List<? extends PersonalTagStruct> list) {
            this.personalTagList = list;
        }

        public final void setPhoneNumber(String str) {
            this.phoneNumber = str;
        }

        public final void setPigeonDarenStatus(String str) {
            this.pigeonDarenStatus = str;
        }

        public final void setPigeonDarenWarnTag(String str) {
            this.pigeonDarenWarnTag = str;
        }

        public final void setRecReasonRelation(String str) {
            this.recReasonRelation = str;
        }

        public final void setRecentContact(int i) {
            this.isRecentContact = i;
        }

        public final void setRecommendReason(String str) {
            this.recommendReason = str;
        }

        public final void setRecommendReasonData(RecommendReasonData recommendReasonData) {
            this.recommendReasonData = recommendReasonData;
        }

        public final void setRecommendTemplate(RecommendTemplateStruct recommendTemplateStruct) {
            this.recommendTemplate = recommendTemplateStruct;
        }

        public final void setRedPhoneNumber(boolean z) {
            this.isRedPhoneNumber = z;
        }

        public final void setRemarkInitial(String str) {
            this.remarkInitial = str;
        }

        public final void setRemarkName(String str) {
            this.remarkName = str;
        }

        public final void setRemarkPinyin(String str) {
            this.remarkPinyin = str;
        }

        public final void setRoleIds(List<Long> list) {
            this.roleIds = list;
        }

        public final void setRoleTag(String str) {
            this.roleTag = str;
        }

        public final void setSchoolName(String str) {
            this.schoolName = str;
        }

        public final void setSearchType(int i) {
            this.searchType = i;
        }

        public final void setSecUid(String str) {
            this.secUid = str;
        }

        public final void setSecret(boolean z) {
            this.isSecret = z;
        }

        public final void setShareStatus(int i) {
            this.shareStatus = i;
        }

        public final void setShortId(String str) {
            this.shortId = str;
        }

        public final void setSignature(String str) {
            this.signature = str;
        }

        public final void setSocialRelationSubType(int i) {
            this.socialRelationSubType = i;
        }

        public final void setSocialRelationType(int i) {
            this.socialRelationType = i;
        }

        public final void setSortWeight(String str) {
            this.sortWeight = str;
        }

        public final void setUid(String str) {
            this.uid = str;
        }

        public final void setUniqueId(String str) {
            this.uniqueId = str;
        }

        public final void setUserLabelInfo(String str) {
            this.userLabelInfo = str;
        }

        public final void setUserNotSee(int i) {
            this.userNotSee = i;
        }

        public final void setUserNotShow(int i) {
            this.userNotShow = i;
        }

        public final void setUserPermission(Map<String, UserPermissionStruct> map) {
            this.userPermission = map;
        }

        public final void setUserPermissionStructList(List<? extends UserPermissionStruct> list) {
            this.userPermissionStructList = list;
        }

        public final void setVerificationType(int i) {
            this.verificationType = i;
        }

        public final void setWebcastSpInfo(WebcastSpInfo webcastSpInfo) {
            this.webcastSpInfo = webcastSpInfo;
        }

        public final void setWeiboVerify(String str) {
            this.weiboVerify = str;
        }

        public final void setWithCommerceEntry(boolean z) {
            this.isWithCommerceEntry = z;
        }

        public final void setRecType(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.recType = str;
        }

        public static final class Companion {
            @JvmStatic
            public static boolean LIZJ(String str) {
                return Intrinsics.areEqual(PlatformAbility.LIZIZ.getAccount().LIZ(), str);
            }

            @JvmStatic
            public static User LIZLLL(IMUser iMUser) {
                User user = new User();
                LJ(iMUser, user);
                return user;
            }

            @JvmStatic
            public static void LJFF(IMUser iMUser) {
                if (iMUser != null && iMUser.isBlock()) {
                    iMUser.remarkName = "";
                }
            }

            @JvmStatic
            public static void LIZ(IMUser imUser) {
                Intrinsics.checkNotNullParameter(imUser, "imUser");
                if (imUser.getFollowStatus() == 1 && imUser.getFollowerStatus() == 1) {
                    imUser.setFollowStatus(2);
                }
                if (imUser.getFollowStatus() != 0) {
                    imUser.setBlock(false);
                }
            }

            @JvmStatic
            public static boolean LIZIZ(String str) {
                if (str == null || str.length() == 0) {
                    return true;
                }
                try {
                    if (Long.parseLong(str) > 0) {
                        return false;
                    }
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.mo.imu5", "isinv4us", "java/lang/Exception", ProfileManager.VERSION);
                    return true;
                }
            }

            @JvmStatic
            public final IMUser fromUser(User user) {
                boolean z;
                String enterpriseVerifyReason;
                boolean z2;
                boolean z3;
                boolean z4;
                boolean z5;
                boolean z6;
                Intrinsics.checkNotNullParameter(user, "user");
                IMUser iMUser = new IMUser();
                iMUser.setUid(user.getUid());
                iMUser.setSecret(user.isSecret());
                iMUser.setSecUid(user.getSecUid());
                iMUser.setNickName(user.getNickname());
                iMUser.setSignature(user.getSignature());
                iMUser.setAvatarThumb(user.getAvatarThumb());
                if (user.getFollowStatus() == 1 && user.getFollowerStatus() == 1) {
                    iMUser.setFollowStatus(2);
                } else {
                    iMUser.setFollowStatus(user.getFollowStatus());
                }
                iMUser.setFollowStatusErrCode(user.getFollowStatusErrCode());
                iMUser.setFollowerStatus(user.getFollowerStatus());
                iMUser.setUniqueId(user.getUniqueId());
                iMUser.setShortId(user.getShortId());
                iMUser.setWeiboVerify(user.getWeiboVerify());
                iMUser.setCustomVerify(user.getCustomVerify());
                iMUser.setEnterpriseVerifyReason(user.getEnterpriseVerifyReason());
                iMUser.setAccountCertInfo(user.accountCertInfo);
                iMUser.setVerificationType(user.getVerificationType());
                iMUser.setRemarkName(user.getRemarkName());
                iMUser.setBlock(user.isBlock());
                iMUser.setContactName(user.getContactName());
                iMUser.setBlocked(user.isBlocked());
                iMUser.setMaxFollowerCount(user.getMaxFansCount());
                iMUser.setRecommendReasonData(user.recommendReasonData);
                iMUser.setCommerceUserLevel(user.getCommerceUserLevel());
                iMUser.setWithCommerceEntry(user.isWithCommerceEntry());
                CommercePermissionStruct commercePermission = user.getCommercePermission();
                if ((commercePermission != null && commercePermission.enterprise == 1) || (user.getCommerceUserLevel() > 0 && (enterpriseVerifyReason = user.getEnterpriseVerifyReason()) != null && enterpriseVerifyReason.length() != 0)) {
                    z = true;
                } else {
                    z = false;
                }
                iMUser.setEnterprise(z);
                EnterpriseUserInfo enterpriseUserInfo = user.getEnterpriseUserInfo();
                if (enterpriseUserInfo != null && enterpriseUserInfo.hasPermission("IMMonitor")) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                iMUser.setEnterpriseIMMonitorPermission(z2);
                EnterpriseUserInfo enterpriseUserInfo2 = user.getEnterpriseUserInfo();
                if (enterpriseUserInfo2 != null && enterpriseUserInfo2.hasPermission("EIMCustomizeMenus")) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                iMUser.setEnterpriseIMMenuPermission(z3);
                EnterpriseUserInfo enterpriseUserInfo3 = user.getEnterpriseUserInfo();
                if (enterpriseUserInfo3 != null && enterpriseUserInfo3.hasPermission("IMMonitorEmployee")) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                iMUser.setEnterpriseIMMonitorEmployeePermission(z4);
                EnterpriseUserInfo enterpriseUserInfo4 = user.getEnterpriseUserInfo();
                if (enterpriseUserInfo4 != null && enterpriseUserInfo4.hasPermission("EIMCommand")) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                iMUser.setEnterpriseEIMCommandPermission(z5);
                EnterpriseUserInfo enterpriseUserInfo5 = user.getEnterpriseUserInfo();
                if (enterpriseUserInfo5 != null && enterpriseUserInfo5.hasPermission("Employee")) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                iMUser.setEnterpriseEmployee(z6);
                iMUser.setRecommendReason(user.getRecommendReason());
                iMUser.setGender(user.getGender());
                iMUser.setUserNotShow(user.getUserNotShow());
                iMUser.setUserNotSee(user.getUserNotSee());
                iMUser.setEnableWish(user.isEnableWish());
                iMUser.setSchoolName(user.schoolName);
                iMUser.setPersonalTagList(user.personalTagList);
                iMUser.setAvatarLarger(user.getAvatarLarger());
                iMUser.setHasVirtualAvatar(user.hasVirtualAvatar);
                iMUser.setPigeonDarenStatus(user.getPigeonDarenStatus());
                iMUser.setPigeonDarenWarnTag(user.getPigeonDarenWarnTag());
                iMUser.setFamiliar(user.isFamiliar());
                iMUser.setFansCount(user.getFansCount());
                iMUser.setRecReasonRelation(user.getRecommendReasonRelation());
                iMUser.setRecommendTemplate(user.recommendTemplate);
                iMUser.setWebcastSpInfo(user.getWebcastSpInfo());
                iMUser.setImageExempt(user.isImageExempt());
                iMUser.setRoleTag(user.getRoleTag());
                iMUser.setAvatarSmall(user.avatar168x168);
                List<OfflineInfo> offlineInfoList = user.getOfflineInfoList();
                if (offlineInfoList != null && !offlineInfoList.isEmpty()) {
                    iMUser.setOfflineInfoList(user.getOfflineInfoList());
                }
                if (user.getRoleIds() != null) {
                    iMUser.setRoleIds(user.getRoleIds());
                }
                if (user.getUserPermissionStructList() != null) {
                    iMUser.setUserPermissionStructList(user.getUserPermissionStructList());
                }
                iMUser.setNewFriendType(user.newFriendType);
                iMUser.setOverSeaUser(user.isOverSeaUser);
                if (user.getMateRelation() != null) {
                    iMUser.setMateRelation(user.getMateRelation());
                }
                iMUser.setMateAddPermission(user.mateAddPermission);
                iMUser.setSocialRelationSubType(-1);
                return iMUser;
            }

            @JvmStatic
            public static User LJ(IMUser iMUser, User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                if (iMUser == null) {
                    return user;
                }
                user.setUid(iMUser.getUid());
                user.setSecUid(iMUser.getSecUid());
                user.setNickname(iMUser.getNickName());
                user.setGender(iMUser.getGender());
                user.setSignature(iMUser.getSignature());
                user.setAvatarThumb(iMUser.getAvatarThumb());
                user.setAvatarLarger(iMUser.getAvatarLarger());
                user.setFollowStatus(iMUser.getFollowStatus());
                user.setFollowStatusErrCode(iMUser.getFollowStatusErrCode());
                user.setUniqueId(iMUser.getUniqueId());
                user.setShortId(iMUser.getShortId());
                user.setWeiboVerify(iMUser.getWeiboVerify());
                user.setCustomVerify(iMUser.getCustomVerify());
                user.setEnterpriseVerifyReason(iMUser.getEnterpriseVerifyReason());
                user.accountCertInfo = iMUser.getAccountCertInfo();
                user.setVerificationType(iMUser.getVerificationType());
                user.setRemarkName(iMUser.getRemarkName());
                user.setBlock(iMUser.isBlock());
                user.setCommerceUserLevel(iMUser.getCommerceUserLevel());
                user.setWithCommerceEntry(iMUser.isWithCommerceEntry());
                user.setRecommendReason(iMUser.getRecommendReason());
                user.personalTagList = iMUser.getPersonalTagList();
                user.schoolName = iMUser.getSchoolName();
                user.setFollowerStatus(iMUser.getFollowerStatus());
                user.setBlocked(iMUser.isBlocked());
                user.setMaxFansCount(iMUser.getMaxFollowerCount());
                user.setRecommendReasonData(iMUser.getRecommendReasonData());
                user.setUserNotShow(iMUser.getUserNotShow());
                user.setUserNotSee(iMUser.getUserNotSee());
                user.setFamiliar(iMUser.isFamiliar());
                user.setFansCount(iMUser.getFansCount());
                user.hasVirtualAvatar = iMUser.getHasVirtualAvatar();
                user.setSecret(iMUser.isSecret());
                user.setRecommendReasonRelation(iMUser.getRecReasonRelation());
                user.recommendTemplate = iMUser.getRecommendTemplate();
                user.setWebcastSpInfo(iMUser.getWebcastSpInfo());
                List<OfflineInfo> offlineInfoList = iMUser.getOfflineInfoList();
                if (offlineInfoList != null && !offlineInfoList.isEmpty()) {
                    user.setOfflineInfoList(iMUser.getOfflineInfoList());
                }
                List<Long> roleIds = iMUser.getRoleIds();
                if (roleIds != null && !roleIds.isEmpty()) {
                    user.setRoleIds(iMUser.getRoleIds());
                }
                List<UserPermissionStruct> userPermissionStructList = iMUser.getUserPermissionStructList();
                if (userPermissionStructList != null && !userPermissionStructList.isEmpty()) {
                    user.setUserPermissionStructList(iMUser.getUserPermissionStructList());
                }
                user.isOverSeaUser = iMUser.isOverSeaUser();
                if (iMUser.getMateRelation() != null) {
                    user.setMateRelation(iMUser.getMateRelation());
                }
                user.mateAddPermission = iMUser.getMateAddPermission();
                return user;
            }
        }

        private final <T> String toJson(T t2) {
            String json = GsonProtectorUtils.toJson(new Gson(), t2);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        }

        public final void setBotExtraInfoStr(String str) {
            this.botExtraInfoStr = str;
            this.botExtraInfo = (BotExtraInfo) fromJsonSafe(str, BotExtraInfo.class);
        }

        public final void setAvatarSmall(UrlModel urlModel) {
            this._avatarSmall = urlModel;
            try {
                this._avatarSmallStr = toJson(urlModel);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.mo.imu1", "seavsma1", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e(e);
            }
        }

        public final void setAvatarThumb(UrlModel urlModel) {
            this._avatarThumb = urlModel;
            try {
                this._avatarStr = toJson(urlModel);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.mo.imu1", "seavthu", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e(e);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IMUser)) {
                return false;
            }
            if (getUid() != null) {
                return Intrinsics.areEqual(getUid(), ((IMUser) obj).getUid());
            }
            if (((IMUser) obj).getUid() == null) {
                return true;
            }
            return false;
        }

        public final boolean isTheSameAs(IMUser iMUser) {
            if (iMUser != null && Intrinsics.areEqual(this.uid, iMUser.uid) && Intrinsics.areEqual(this.secUid, iMUser.secUid) && Intrinsics.areEqual(this.nickName, iMUser.nickName) && Intrinsics.areEqual(this.signature, iMUser.signature) && Intrinsics.areEqual(getAvatarStr(), iMUser.getAvatarStr()) && this.followStatus == iMUser.followStatus && this.followerStatus == iMUser.followerStatus && Intrinsics.areEqual(this.uniqueId, iMUser.uniqueId) && Intrinsics.areEqual(this.weiboVerify, iMUser.weiboVerify) && Intrinsics.areEqual(this.customVerify, iMUser.customVerify) && Intrinsics.areEqual(this.enterpriseVerifyReason, iMUser.enterpriseVerifyReason) && Intrinsics.areEqual(this.accountCertInfo, iMUser.accountCertInfo) && this.socialRelationType == iMUser.socialRelationType && this.socialRelationSubType == iMUser.socialRelationSubType && this.aiSingleChat == iMUser.aiSingleChat && this.verificationType == iMUser.verificationType && Intrinsics.areEqual(this.remarkName, iMUser.remarkName) && Intrinsics.areEqual(this.shortId, iMUser.shortId) && this.commerceUserLevel == iMUser.commerceUserLevel && Intrinsics.areEqual(this.contactName, iMUser.contactName) && this.shareStatus == iMUser.shareStatus && isEnterprise() == iMUser.isEnterprise() && this.isBlock == iMUser.isBlock && this.blessEndTime == iMUser.blessEndTime) {
                return true;
            }
            return false;
        }

        public final IMUser copy(IMUser user) {
            Intrinsics.checkNotNullParameter(user, "user");
            setUid(user.getUid());
            setSecUid(user.getSecUid());
            setNickName(user.getNickName());
            this.gender = user.gender;
            this.signature = user.signature;
            Lazy lazy = AbAvatarUpdateSetting.LIZ;
            if ((((Boolean) lazy.getValue()).booleanValue() || user.getAvatarThumb() != null) && !Intrinsics.areEqual(user.getAvatarThumb(), getAvatarThumb())) {
                setAvatarThumb(user.getAvatarThumb());
            }
            setFollowStatus(user.getFollowStatus());
            this.followStatusErrCode = user.followStatusErrCode;
            this.uniqueId = user.uniqueId;
            this.shortId = user.shortId;
            this.weiboVerify = user.weiboVerify;
            this.customVerify = user.customVerify;
            this.enterpriseVerifyReason = user.enterpriseVerifyReason;
            this.accountCertInfo = user.accountCertInfo;
            this.socialRelationType = user.socialRelationType;
            this.socialRelationSubType = user.socialRelationSubType;
            this.aiSingleChat = user.aiSingleChat;
            this.verificationType = user.verificationType;
            this.personalTagList = user.personalTagList;
            this.schoolName = user.schoolName;
            setRemarkName(user.getRemarkName());
            this.isBlock = user.isBlock;
            this.userNotShow = user.userNotShow;
            this.userNotSee = user.userNotSee;
            this.commerceUserLevel = user.commerceUserLevel;
            this.isWithCommerceEntry = user.isWithCommerceEntry;
            this.shareStatus = user.shareStatus;
            this.isEnterprise = user.isEnterprise();
            if (user.enterpriseUserInfo != null) {
                this.isEnterpriseIMMonitorPermission = user.isEnterpriseIMMonitorPermission();
                this.isEnterpriseIMMenuPermission = user.isEnterpriseIMMenuPermission();
                this.isEnterpriseIMMonitorEmployeePermission = user.isEnterpriseIMMonitorEmployeePermission();
                this.isEnterpriseEIMCommandPermission = user.isEnterpriseEIMCommandPermission();
                this.isEnterpriseEmployee = user.isEnterpriseEmployee();
                this.enterpriseUserInfo = user.enterpriseUserInfo;
            }
            this.recommendReason = user.recommendReason;
            this.followerStatus = user.followerStatus;
            this.isBlocked = user.isBlocked;
            int i = user.maxFollowerCount;
            if (i > this.maxFollowerCount) {
                this.maxFollowerCount = i;
            }
            if (user.recommendReason != null) {
                this.recommendReasonData = user.recommendReasonData;
            }
            this.recType = user.recType;
            this.isSecret = user.isSecret();
            this.isEnableWish = user.isEnableWish;
            this.avatarLarger = user.avatarLarger;
            if ((((Boolean) lazy.getValue()).booleanValue() || user.getAvatarSmall() != null) && !Intrinsics.areEqual(user.getAvatarSmall(), getAvatarSmall())) {
                setAvatarSmall(user.getAvatarSmall());
            }
            this.hasVirtualAvatar = user.hasVirtualAvatar;
            this.pigeonDarenStatus = user.pigeonDarenStatus;
            this.pigeonDarenWarnTag = user.pigeonDarenWarnTag;
            this.isFamiliar = user.isFamiliar;
            this.isImageExempt = user.isImageExempt;
            this.ecomCustomBarSwitch = user.ecomCustomBarSwitch;
            this.roleTag = user.roleTag;
            this.fansCount = user.fansCount;
            this.realNameRebind = user.realNameRebind;
            this.recReasonRelation = user.recReasonRelation;
            this.recommendTemplate = user.recommendTemplate;
            this.webcastSpInfo = user.webcastSpInfo;
            if (user.isLabelInfoValid()) {
                long j = user.lastUpdateUserLabelInfoTime;
                if (j > this.lastUpdateUserLabelInfoTime) {
                    this.userLabelInfo = user.userLabelInfo;
                    this.lastUpdateUserLabelInfoTime = j;
                }
            }
            List<? extends OfflineInfo> list = user.offlineInfoList;
            if (list != null && !list.isEmpty()) {
                this.offlineInfoList = user.offlineInfoList;
            }
            List<Long> list2 = user.roleIds;
            if ((list2 != null && !list2.isEmpty()) || ((Boolean) IMUserCopyRoleIdFixSettings.LIZ.getValue()).booleanValue()) {
                this.roleIds = user.roleIds;
            }
            List<? extends UserPermissionStruct> list3 = user.userPermissionStructList;
            if (list3 != null && !list3.isEmpty()) {
                this.userPermissionStructList = user.userPermissionStructList;
            }
            this.newFriendType = user.newFriendType;
            this.aiDoubleSecUid = user.aiDoubleSecUid;
            this.aiDoubleAscriptionSecUid = user.aiDoubleAscriptionSecUid;
            this.aiSignature = user.aiSignature;
            this.aiFormatData = user.aiFormatData;
            this.imActiveLevel = user.imActiveLevel;
            this.isOverSeaUser = user.isOverSeaUser;
            this.mateAddPermission = user.mateAddPermission;
            this.mateRelation = user.mateRelation;
            this.aiAliasNickName = user.aiAliasNickName;
            this.isAiDoubleMain = user.isAiDoubleMain;
            this.botExtraInfo = user.botExtraInfo;
            this.blessEndTime = user.blessEndTime;
            return this;
        }

        public final <T> T fromJson(String str, Class<T> cls) {
            return (T) GsonProtectorUtils.fromJson(new Gson(), str, (Class) cls);
        }

        private final <T> T fromJsonSafe(String str, Class<T> cls) {
            T t2;
            try {
                t2 = (T) new Gson().fromJson(str, (Class) cls);
                Result.m1866constructorimpl(t2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.se.mo.imu1", "fjsaf", "java/lang/Throwable", ProfileManager.VERSION);
                t2 = (T) ResultKt.createFailure(th);
                Result.m1866constructorimpl(t2);
            }
            if (Result.m1872isFailureimpl(t2)) {
                return null;
            }
            return t2;
        }
    }
