package com.ss.android.ugc.aweme.teen.profile.api.model;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.BooleanAsIntAdapter;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenUserSelf implements Serializable {

    @SerializedName("accept_private_policy")
    public boolean acceptPrivatePolicy;

    @SerializedName("age")
    public int age;

    @SerializedName("age_scope_info")
    public TeenAgeScopeInfo ageScopeInfo;

    @SerializedName("avatar_168x168")
    public UrlModel avatar168x168;

    @SerializedName("avatar_300x300")
    public UrlModel avatar300x300;

    @SerializedName("avatar_larger")
    public UrlModel avatarLarger;

    @SerializedName("avatar_medium")
    public UrlModel avatarMedium;

    @SerializedName("avatar_thumb")
    public UrlModel avatarThumb;

    @SerializedName("avatar_uri")
    public String avatarUri;

    @SerializedName("bind_phone")
    public String bindPhone;

    @SerializedName("birthday")
    public final String birthday;

    @SerializedName("birthday_hide_level")
    public int birthdayHideLevel;

    @SerializedName("cover_url")
    public List<? extends UrlModel> coverUrls;

    @SerializedName("favoriting_count")
    public int favoritingCount;

    @SerializedName("gender")
    public int gender;
    public boolean hasLogin;

    @SerializedName("language")
    public String language;

    @SerializedName("minor_has_private_list")
    public Boolean minorHasPrivateList;

    @SerializedName("minor_subscribe_status")
    public int minorSubscribeStatus;

    @SerializedName("minor_subscribed_count")
    public int minorSubscribedCount;

    @SerializedName("minor_subscribing_count")
    public int minorSubscribingCount;

    @SerializedName("nickname")
    public String nickname;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("secret")
    @JsonAdapter(BooleanAsIntAdapter.class)
    public Integer secret;

    @SerializedName("short_id")
    public final String shortId;

    @SerializedName("show_gender_strategy")
    public int showGenderStrategy;

    @SerializedName("show_user_ban_dialog")
    public boolean showUserBanDialog;

    @SerializedName("signature")
    public String signature;

    @SerializedName("signature_language")
    public String signatureLanguage;

    @SerializedName("status")
    public Integer status;

    @SerializedName("profile_tab_type")
    public int tabType;

    @SerializedName("minor_collection_count")
    public int teenCollectionCount;

    @SerializedName("minor_predict_tags")
    public List<Integer> teenPredictTag;

    @SerializedName("uid")
    public String uid;

    @SerializedName("unique_id")
    public String uniqueId;

    @SerializedName("user_canceled")
    public boolean userCancelled;

    @SerializedName("white_cover_url")
    public List<? extends UrlModel> whiteCoverUrl;

    public final TeenUserSelf copy(String str, String str2, List<? extends UrlModel> list, UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, String str3, int i, Integer num, boolean z, String str4, String str5, int i2, int i3, String str6, String str7, int i4, int i5, int i6, boolean z2, UrlModel urlModel4, String str8, Integer num2, boolean z3, UrlModel urlModel5, int i7, String str9, String str10, List<? extends UrlModel> list2, String str11, int i8, int i9, int i10, boolean z4, List<Integer> list3, TeenAgeScopeInfo teenAgeScopeInfo, Boolean bool) {
        return new TeenUserSelf(str, str2, list, urlModel, urlModel2, urlModel3, str3, i, num, z, str4, str5, i2, i3, str6, str7, i4, i5, i6, z2, urlModel4, str8, num2, z3, urlModel5, i7, str9, str10, list2, str11, i8, i9, i10, z4, list3, teenAgeScopeInfo, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenUserSelf)) {
            return false;
        }
        TeenUserSelf teenUserSelf = (TeenUserSelf) obj;
        return Intrinsics.areEqual(this.shortId, teenUserSelf.shortId) && Intrinsics.areEqual(this.birthday, teenUserSelf.birthday) && Intrinsics.areEqual(this.coverUrls, teenUserSelf.coverUrls) && Intrinsics.areEqual(this.avatarLarger, teenUserSelf.avatarLarger) && Intrinsics.areEqual(this.avatarThumb, teenUserSelf.avatarThumb) && Intrinsics.areEqual(this.avatarMedium, teenUserSelf.avatarMedium) && Intrinsics.areEqual(this.secUid, teenUserSelf.secUid) && this.minorSubscribingCount == teenUserSelf.minorSubscribingCount && Intrinsics.areEqual(this.secret, teenUserSelf.secret) && this.userCancelled == teenUserSelf.userCancelled && Intrinsics.areEqual(this.signatureLanguage, teenUserSelf.signatureLanguage) && Intrinsics.areEqual(this.avatarUri, teenUserSelf.avatarUri) && this.favoritingCount == teenUserSelf.favoritingCount && this.tabType == teenUserSelf.tabType && Intrinsics.areEqual(this.uid, teenUserSelf.uid) && Intrinsics.areEqual(this.uniqueId, teenUserSelf.uniqueId) && this.age == teenUserSelf.age && this.teenCollectionCount == teenUserSelf.teenCollectionCount && this.gender == teenUserSelf.gender && this.showUserBanDialog == teenUserSelf.showUserBanDialog && Intrinsics.areEqual(this.avatar300x300, teenUserSelf.avatar300x300) && Intrinsics.areEqual(this.nickname, teenUserSelf.nickname) && Intrinsics.areEqual(this.status, teenUserSelf.status) && this.acceptPrivatePolicy == teenUserSelf.acceptPrivatePolicy && Intrinsics.areEqual(this.avatar168x168, teenUserSelf.avatar168x168) && this.minorSubscribedCount == teenUserSelf.minorSubscribedCount && Intrinsics.areEqual(this.signature, teenUserSelf.signature) && Intrinsics.areEqual(this.language, teenUserSelf.language) && Intrinsics.areEqual(this.whiteCoverUrl, teenUserSelf.whiteCoverUrl) && Intrinsics.areEqual(this.bindPhone, teenUserSelf.bindPhone) && this.minorSubscribeStatus == teenUserSelf.minorSubscribeStatus && this.birthdayHideLevel == teenUserSelf.birthdayHideLevel && this.showGenderStrategy == teenUserSelf.showGenderStrategy && this.hasLogin == teenUserSelf.hasLogin && Intrinsics.areEqual(this.teenPredictTag, teenUserSelf.teenPredictTag) && Intrinsics.areEqual(this.ageScopeInfo, teenUserSelf.ageScopeInfo) && Intrinsics.areEqual(this.minorHasPrivateList, teenUserSelf.minorHasPrivateList);
    }

    public int hashCode() {
        String str = this.shortId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.birthday;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<? extends UrlModel> list = this.coverUrls;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        UrlModel urlModel = this.avatarLarger;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.avatarThumb;
        int iHashCode5 = (iHashCode4 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        UrlModel urlModel3 = this.avatarMedium;
        int iHashCode6 = (iHashCode5 + (urlModel3 == null ? 0 : urlModel3.hashCode())) * 31;
        String str3 = this.secUid;
        int iHashCode7 = (((iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.minorSubscribingCount) * 31;
        Integer num = this.secret;
        int iHashCode8 = (((iHashCode7 + (num == null ? 0 : num.hashCode())) * 31) + (this.userCancelled ? 1231 : 1237)) * 31;
        String str4 = this.signatureLanguage;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.avatarUri;
        int iHashCode10 = (((((iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.favoritingCount) * 31) + this.tabType) * 31;
        String str6 = this.uid;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.uniqueId;
        int iHashCode12 = (((((((((iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.age) * 31) + this.teenCollectionCount) * 31) + this.gender) * 31) + (this.showUserBanDialog ? 1231 : 1237)) * 31;
        UrlModel urlModel4 = this.avatar300x300;
        int iHashCode13 = (iHashCode12 + (urlModel4 == null ? 0 : urlModel4.hashCode())) * 31;
        String str8 = this.nickname;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num2 = this.status;
        int iHashCode15 = (((iHashCode14 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.acceptPrivatePolicy ? 1231 : 1237)) * 31;
        UrlModel urlModel5 = this.avatar168x168;
        int iHashCode16 = (((iHashCode15 + (urlModel5 == null ? 0 : urlModel5.hashCode())) * 31) + this.minorSubscribedCount) * 31;
        String str9 = this.signature;
        int iHashCode17 = (iHashCode16 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.language;
        int iHashCode18 = (iHashCode17 + (str10 == null ? 0 : str10.hashCode())) * 31;
        List<? extends UrlModel> list2 = this.whiteCoverUrl;
        int iHashCode19 = (iHashCode18 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str11 = this.bindPhone;
        int iHashCode20 = (((((((((iHashCode19 + (str11 == null ? 0 : str11.hashCode())) * 31) + this.minorSubscribeStatus) * 31) + this.birthdayHideLevel) * 31) + this.showGenderStrategy) * 31) + (this.hasLogin ? 1231 : 1237)) * 31;
        List<Integer> list3 = this.teenPredictTag;
        int iHashCode21 = (iHashCode20 + (list3 == null ? 0 : list3.hashCode())) * 31;
        TeenAgeScopeInfo teenAgeScopeInfo = this.ageScopeInfo;
        int iHashCode22 = (iHashCode21 + (teenAgeScopeInfo == null ? 0 : teenAgeScopeInfo.hashCode())) * 31;
        Boolean bool = this.minorHasPrivateList;
        return iHashCode22 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "TeenUserSelf(shortId=" + this.shortId + ", birthday=" + this.birthday + ", coverUrls=" + this.coverUrls + ", avatarLarger=" + this.avatarLarger + ", avatarThumb=" + this.avatarThumb + ", avatarMedium=" + this.avatarMedium + ", secUid=" + this.secUid + ", minorSubscribingCount=" + this.minorSubscribingCount + ", secret=" + this.secret + ", userCancelled=" + this.userCancelled + ", signatureLanguage=" + this.signatureLanguage + ", avatarUri=" + this.avatarUri + ", favoritingCount=" + this.favoritingCount + ", tabType=" + this.tabType + ", uid=" + this.uid + ", uniqueId=" + this.uniqueId + ", age=" + this.age + ", teenCollectionCount=" + this.teenCollectionCount + ", gender=" + this.gender + ", showUserBanDialog=" + this.showUserBanDialog + ", avatar300x300=" + this.avatar300x300 + ", nickname=" + this.nickname + ", status=" + this.status + ", acceptPrivatePolicy=" + this.acceptPrivatePolicy + ", avatar168x168=" + this.avatar168x168 + ", minorSubscribedCount=" + this.minorSubscribedCount + ", signature=" + this.signature + ", language=" + this.language + ", whiteCoverUrl=" + this.whiteCoverUrl + ", bindPhone=" + this.bindPhone + ", minorSubscribeStatus=" + this.minorSubscribeStatus + ", birthdayHideLevel=" + this.birthdayHideLevel + ", showGenderStrategy=" + this.showGenderStrategy + ", hasLogin=" + this.hasLogin + ", teenPredictTag=" + this.teenPredictTag + ", ageScopeInfo=" + this.ageScopeInfo + ", minorHasPrivateList=" + this.minorHasPrivateList + ')';
    }

    public final boolean getAcceptPrivatePolicy() {
        return this.acceptPrivatePolicy;
    }

    public final int getAge() {
        return this.age;
    }

    public final TeenAgeScopeInfo getAgeScopeInfo() {
        return this.ageScopeInfo;
    }

    public final UrlModel getAvatar168x168() {
        return this.avatar168x168;
    }

    public final UrlModel getAvatar300x300() {
        return this.avatar300x300;
    }

    public final UrlModel getAvatarLarger() {
        return this.avatarLarger;
    }

    public final UrlModel getAvatarMedium() {
        return this.avatarMedium;
    }

    public final UrlModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public final String getAvatarUri() {
        return this.avatarUri;
    }

    public final String getBindPhone() {
        return this.bindPhone;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final int getBirthdayHideLevel() {
        return this.birthdayHideLevel;
    }

    public final List<UrlModel> getCoverUrls() {
        return this.coverUrls;
    }

    public final int getFavoritingCount() {
        return this.favoritingCount;
    }

    public final int getGender() {
        return this.gender;
    }

    public final boolean getHasLogin() {
        return this.hasLogin;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final Boolean getMinorHasPrivateList() {
        return this.minorHasPrivateList;
    }

    public final int getMinorSubscribeStatus() {
        return this.minorSubscribeStatus;
    }

    public final int getMinorSubscribedCount() {
        return this.minorSubscribedCount;
    }

    public final int getMinorSubscribingCount() {
        return this.minorSubscribingCount;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final Integer getSecret() {
        return this.secret;
    }

    public final String getShortId() {
        return this.shortId;
    }

    public final int getShowGenderStrategy() {
        return this.showGenderStrategy;
    }

    public final boolean getShowUserBanDialog() {
        return this.showUserBanDialog;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final String getSignatureLanguage() {
        return this.signatureLanguage;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final int getTabType() {
        return this.tabType;
    }

    public final int getTeenCollectionCount() {
        return this.teenCollectionCount;
    }

    public final List<Integer> getTeenPredictTag() {
        return this.teenPredictTag;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final boolean getUserCancelled() {
        return this.userCancelled;
    }

    public final List<UrlModel> getWhiteCoverUrl() {
        return this.whiteCoverUrl;
    }

    public TeenUserSelf() {
        this(null, null, null, null, null, null, null, 0, 0, false, null, null, 0, 0, null, null, -1, 0, 0, false, null, null, null, false, null, 0, null, null, null, null, 0, 0, 0, true, null, null, null);
    }

    public final void setAcceptPrivatePolicy(boolean z) {
        this.acceptPrivatePolicy = z;
    }

    public final void setAge(int i) {
        this.age = i;
    }

    public final void setAgeScopeInfo(TeenAgeScopeInfo teenAgeScopeInfo) {
        this.ageScopeInfo = teenAgeScopeInfo;
    }

    public final void setAvatar168x168(UrlModel urlModel) {
        this.avatar168x168 = urlModel;
    }

    public final void setAvatar300x300(UrlModel urlModel) {
        this.avatar300x300 = urlModel;
    }

    public final void setAvatarLarger(UrlModel urlModel) {
        this.avatarLarger = urlModel;
    }

    public final void setAvatarMedium(UrlModel urlModel) {
        this.avatarMedium = urlModel;
    }

    public final void setAvatarThumb(UrlModel urlModel) {
        this.avatarThumb = urlModel;
    }

    public final void setAvatarUri(String str) {
        this.avatarUri = str;
    }

    public final void setBindPhone(String str) {
        this.bindPhone = str;
    }

    public final void setBirthdayHideLevel(int i) {
        this.birthdayHideLevel = i;
    }

    public final void setCoverUrls(List<? extends UrlModel> list) {
        this.coverUrls = list;
    }

    public final void setFavoritingCount(int i) {
        this.favoritingCount = i;
    }

    public final void setGender(int i) {
        this.gender = i;
    }

    public final void setHasLogin(boolean z) {
        this.hasLogin = z;
    }

    public final void setLanguage(String str) {
        this.language = str;
    }

    public final void setMinorHasPrivateList(Boolean bool) {
        this.minorHasPrivateList = bool;
    }

    public final void setMinorSubscribeStatus(int i) {
        this.minorSubscribeStatus = i;
    }

    public final void setMinorSubscribedCount(int i) {
        this.minorSubscribedCount = i;
    }

    public final void setMinorSubscribingCount(int i) {
        this.minorSubscribingCount = i;
    }

    public final void setNickname(String str) {
        this.nickname = str;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setSecret(Integer num) {
        this.secret = num;
    }

    public final void setShowGenderStrategy(int i) {
        this.showGenderStrategy = i;
    }

    public final void setShowUserBanDialog(boolean z) {
        this.showUserBanDialog = z;
    }

    public final void setSignature(String str) {
        this.signature = str;
    }

    public final void setSignatureLanguage(String str) {
        this.signatureLanguage = str;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setTabType(int i) {
        this.tabType = i;
    }

    public final void setTeenCollectionCount(int i) {
        this.teenCollectionCount = i;
    }

    public final void setTeenPredictTag(List<Integer> list) {
        this.teenPredictTag = list;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void setUniqueId(String str) {
        this.uniqueId = str;
    }

    public final void setUserCancelled(boolean z) {
        this.userCancelled = z;
    }

    public final void setWhiteCoverUrl(List<? extends UrlModel> list) {
        this.whiteCoverUrl = list;
    }

    public TeenUserSelf(String str, String str2, List<? extends UrlModel> list, UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, String str3, int i, Integer num, boolean z, String str4, String str5, int i2, int i3, String str6, String str7, int i4, int i5, int i6, boolean z2, UrlModel urlModel4, String str8, Integer num2, boolean z3, UrlModel urlModel5, int i7, String str9, String str10, List<? extends UrlModel> list2, String str11, int i8, int i9, int i10, boolean z4, List<Integer> list3, TeenAgeScopeInfo teenAgeScopeInfo, Boolean bool) {
        this.shortId = str;
        this.birthday = str2;
        this.coverUrls = list;
        this.avatarLarger = urlModel;
        this.avatarThumb = urlModel2;
        this.avatarMedium = urlModel3;
        this.secUid = str3;
        this.minorSubscribingCount = i;
        this.secret = num;
        this.userCancelled = z;
        this.signatureLanguage = str4;
        this.avatarUri = str5;
        this.favoritingCount = i2;
        this.tabType = i3;
        this.uid = str6;
        this.uniqueId = str7;
        this.age = i4;
        this.teenCollectionCount = i5;
        this.gender = i6;
        this.showUserBanDialog = z2;
        this.avatar300x300 = urlModel4;
        this.nickname = str8;
        this.status = num2;
        this.acceptPrivatePolicy = z3;
        this.avatar168x168 = urlModel5;
        this.minorSubscribedCount = i7;
        this.signature = str9;
        this.language = str10;
        this.whiteCoverUrl = list2;
        this.bindPhone = str11;
        this.minorSubscribeStatus = i8;
        this.birthdayHideLevel = i9;
        this.showGenderStrategy = i10;
        this.hasLogin = z4;
        this.teenPredictTag = list3;
        this.ageScopeInfo = teenAgeScopeInfo;
        this.minorHasPrivateList = bool;
    }
}
