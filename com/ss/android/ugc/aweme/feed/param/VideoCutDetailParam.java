package com.ss.android.ugc.aweme.feed.param;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class VideoCutDetailParam implements Serializable {
    public String downloadUrl;
    public String featureDescName;
    public String featureDescURL;
    public final int freePaidTemplate;
    public String lvAgeLevel;
    public String lvDeveloperInfo;
    public String lvDisplayName;
    public final String lvRecordNumber;
    public String lvVersionName;
    public final String outerAnchorInfoLogExtra;
    public final String prefetchJson;
    public String privacyPolicyName;
    public String privacyPolicyURL;
    public String privilegeListName;
    public String privilegeListURL;
    public String templateAuthorId;
    public String templateAvatarURL;
    public String templateId;
    public String templateName;
    public Integer templateResponseItemType;
    public String topicId;

    public final VideoCutDetailParam copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Integer num, String str14, String str15, String str16, String str17, int i, String str18, String str19) {
        return new VideoCutDetailParam(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, num, str14, str15, str16, str17, i, str18, str19);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoCutDetailParam)) {
            return false;
        }
        VideoCutDetailParam videoCutDetailParam = (VideoCutDetailParam) obj;
        return Intrinsics.areEqual(this.lvAgeLevel, videoCutDetailParam.lvAgeLevel) && Intrinsics.areEqual(this.lvDisplayName, videoCutDetailParam.lvDisplayName) && Intrinsics.areEqual(this.lvVersionName, videoCutDetailParam.lvVersionName) && Intrinsics.areEqual(this.privilegeListName, videoCutDetailParam.privilegeListName) && Intrinsics.areEqual(this.privilegeListURL, videoCutDetailParam.privilegeListURL) && Intrinsics.areEqual(this.privacyPolicyName, videoCutDetailParam.privacyPolicyName) && Intrinsics.areEqual(this.privacyPolicyURL, videoCutDetailParam.privacyPolicyURL) && Intrinsics.areEqual(this.featureDescName, videoCutDetailParam.featureDescName) && Intrinsics.areEqual(this.featureDescURL, videoCutDetailParam.featureDescURL) && Intrinsics.areEqual(this.lvDeveloperInfo, videoCutDetailParam.lvDeveloperInfo) && Intrinsics.areEqual(this.lvRecordNumber, videoCutDetailParam.lvRecordNumber) && Intrinsics.areEqual(this.templateName, videoCutDetailParam.templateName) && Intrinsics.areEqual(this.templateAvatarURL, videoCutDetailParam.templateAvatarURL) && Intrinsics.areEqual(this.templateResponseItemType, videoCutDetailParam.templateResponseItemType) && Intrinsics.areEqual(this.topicId, videoCutDetailParam.topicId) && Intrinsics.areEqual(this.templateId, videoCutDetailParam.templateId) && Intrinsics.areEqual(this.templateAuthorId, videoCutDetailParam.templateAuthorId) && Intrinsics.areEqual(this.downloadUrl, videoCutDetailParam.downloadUrl) && this.freePaidTemplate == videoCutDetailParam.freePaidTemplate && Intrinsics.areEqual(this.prefetchJson, videoCutDetailParam.prefetchJson) && Intrinsics.areEqual(this.outerAnchorInfoLogExtra, videoCutDetailParam.outerAnchorInfoLogExtra);
    }

    public int hashCode() {
        String str = this.lvAgeLevel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lvDisplayName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lvVersionName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.privilegeListName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.privilegeListURL;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.privacyPolicyName;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.privacyPolicyURL;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.featureDescName;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.featureDescURL;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.lvDeveloperInfo;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.lvRecordNumber;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.templateName;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.templateAvatarURL;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Integer num = this.templateResponseItemType;
        int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
        String str14 = this.topicId;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.templateId;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.templateAuthorId;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.downloadUrl;
        int iHashCode18 = (((iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31) + this.freePaidTemplate) * 31;
        String str18 = this.prefetchJson;
        int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.outerAnchorInfoLogExtra;
        return iHashCode19 + (str19 != null ? str19.hashCode() : 0);
    }

    public String toString() {
        return "VideoCutDetailParam(lvAgeLevel=" + this.lvAgeLevel + ", lvDisplayName=" + this.lvDisplayName + ", lvVersionName=" + this.lvVersionName + ", privilegeListName=" + this.privilegeListName + ", privilegeListURL=" + this.privilegeListURL + ", privacyPolicyName=" + this.privacyPolicyName + ", privacyPolicyURL=" + this.privacyPolicyURL + ", featureDescName=" + this.featureDescName + ", featureDescURL=" + this.featureDescURL + ", lvDeveloperInfo=" + this.lvDeveloperInfo + ", lvRecordNumber=" + this.lvRecordNumber + ", templateName=" + this.templateName + ", templateAvatarURL=" + this.templateAvatarURL + ", templateResponseItemType=" + this.templateResponseItemType + ", topicId=" + this.topicId + ", templateId=" + this.templateId + ", templateAuthorId=" + this.templateAuthorId + ", downloadUrl=" + this.downloadUrl + ", freePaidTemplate=" + this.freePaidTemplate + ", prefetchJson=" + this.prefetchJson + ", outerAnchorInfoLogExtra=" + this.outerAnchorInfoLogExtra + ')';
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final String getFeatureDescName() {
        return this.featureDescName;
    }

    public final String getFeatureDescURL() {
        return this.featureDescURL;
    }

    public final int getFreePaidTemplate() {
        return this.freePaidTemplate;
    }

    public final String getLvAgeLevel() {
        return this.lvAgeLevel;
    }

    public final String getLvDeveloperInfo() {
        return this.lvDeveloperInfo;
    }

    public final String getLvDisplayName() {
        return this.lvDisplayName;
    }

    public final String getLvRecordNumber() {
        return this.lvRecordNumber;
    }

    public final String getLvVersionName() {
        return this.lvVersionName;
    }

    public final String getOuterAnchorInfoLogExtra() {
        return this.outerAnchorInfoLogExtra;
    }

    public final String getPrefetchJson() {
        return this.prefetchJson;
    }

    public final String getPrivacyPolicyName() {
        return this.privacyPolicyName;
    }

    public final String getPrivacyPolicyURL() {
        return this.privacyPolicyURL;
    }

    public final String getPrivilegeListName() {
        return this.privilegeListName;
    }

    public final String getPrivilegeListURL() {
        return this.privilegeListURL;
    }

    public final String getTemplateAuthorId() {
        return this.templateAuthorId;
    }

    public final String getTemplateAvatarURL() {
        return this.templateAvatarURL;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final String getTemplateName() {
        return this.templateName;
    }

    public final Integer getTemplateResponseItemType() {
        return this.templateResponseItemType;
    }

    public final String getTopicId() {
        return this.topicId;
    }

    public VideoCutDetailParam() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, null, null);
    }

    public final void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public final void setFeatureDescName(String str) {
        this.featureDescName = str;
    }

    public final void setFeatureDescURL(String str) {
        this.featureDescURL = str;
    }

    public final void setLvAgeLevel(String str) {
        this.lvAgeLevel = str;
    }

    public final void setLvDeveloperInfo(String str) {
        this.lvDeveloperInfo = str;
    }

    public final void setLvDisplayName(String str) {
        this.lvDisplayName = str;
    }

    public final void setLvVersionName(String str) {
        this.lvVersionName = str;
    }

    public final void setPrivacyPolicyName(String str) {
        this.privacyPolicyName = str;
    }

    public final void setPrivacyPolicyURL(String str) {
        this.privacyPolicyURL = str;
    }

    public final void setPrivilegeListName(String str) {
        this.privilegeListName = str;
    }

    public final void setPrivilegeListURL(String str) {
        this.privilegeListURL = str;
    }

    public final void setTemplateAuthorId(String str) {
        this.templateAuthorId = str;
    }

    public final void setTemplateAvatarURL(String str) {
        this.templateAvatarURL = str;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public final void setTemplateName(String str) {
        this.templateName = str;
    }

    public final void setTemplateResponseItemType(Integer num) {
        this.templateResponseItemType = num;
    }

    public final void setTopicId(String str) {
        this.topicId = str;
    }

    public VideoCutDetailParam(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Integer num, String str14, String str15, String str16, String str17, int i, String str18, String str19) {
        this.lvAgeLevel = str;
        this.lvDisplayName = str2;
        this.lvVersionName = str3;
        this.privilegeListName = str4;
        this.privilegeListURL = str5;
        this.privacyPolicyName = str6;
        this.privacyPolicyURL = str7;
        this.featureDescName = str8;
        this.featureDescURL = str9;
        this.lvDeveloperInfo = str10;
        this.lvRecordNumber = str11;
        this.templateName = str12;
        this.templateAvatarURL = str13;
        this.templateResponseItemType = num;
        this.topicId = str14;
        this.templateId = str15;
        this.templateAuthorId = str16;
        this.downloadUrl = str17;
        this.freePaidTemplate = i;
        this.prefetchJson = str18;
        this.outerAnchorInfoLogExtra = str19;
    }
}
