package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ComplianceSetting extends BaseResponse implements Serializable {

    @SerializedName("anti_addiction")
    public final AntiAddiction antiAddiction;

    @SerializedName("anti_addiction_v2")
    public final AntiAddictionV2 antiAddictionV2;

    @SerializedName("settings_black_menu_list")
    public final List<String> blackSetting;

    @SerializedName("business_error_code")
    public final Integer businessErrorCode;

    @SerializedName("certification")
    public final Certification certification;

    @SerializedName("did_teen")
    public final DidTeen didTeen;

    @SerializedName("parental_guardian_name")
    public final String familyPairing;

    @SerializedName("teen_mode")
    public final Integer isParentOpenTeenMode;

    @SerializedName("is_teen_protector")
    public final boolean isTeenProtector;

    @SerializedName("log_pb")
    public final LogPbBean logPb;

    @SerializedName("minor_status")
    public MinorStatus minorStatus;

    @SerializedName("parental_guardian_mode")
    public final Integer parentalGuardianMode;

    @SerializedName("parental_guardian_offline")
    public final Integer parentalGuardianOffline;

    @SerializedName("about_privacy_policy_url")
    public final String privacyPolicyUrl;

    @SerializedName("teen_ab_param")
    public final TeenABTestParams teenABTestParams;

    @SerializedName("teens_mode_alert_redirect_url")
    public final String teenModeAlertRedirectUrl;

    @SerializedName("teen_recommend")
    public final TeenRecommend teenRecommend;

    @SerializedName("teens_mode_alert_count")
    public Integer teensModeAlertCount;

    public final ComplianceSetting copy(List<String> list, String str, Integer num, String str2, MinorStatus minorStatus, boolean z, LogPbBean logPbBean, String str3, DidTeen didTeen, Integer num2, Integer num3, TeenABTestParams teenABTestParams, AntiAddictionV2 antiAddictionV2, Certification certification, AntiAddiction antiAddiction, TeenRecommend teenRecommend, Integer num4, Integer num5) {
        return new ComplianceSetting(list, str, num, str2, minorStatus, z, logPbBean, str3, didTeen, num2, num3, teenABTestParams, antiAddictionV2, certification, antiAddiction, teenRecommend, num4, num5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComplianceSetting)) {
            return false;
        }
        ComplianceSetting complianceSetting = (ComplianceSetting) obj;
        return Intrinsics.areEqual(this.blackSetting, complianceSetting.blackSetting) && Intrinsics.areEqual(this.privacyPolicyUrl, complianceSetting.privacyPolicyUrl) && Intrinsics.areEqual(this.teensModeAlertCount, complianceSetting.teensModeAlertCount) && Intrinsics.areEqual(this.familyPairing, complianceSetting.familyPairing) && Intrinsics.areEqual(this.minorStatus, complianceSetting.minorStatus) && this.isTeenProtector == complianceSetting.isTeenProtector && Intrinsics.areEqual(this.logPb, complianceSetting.logPb) && Intrinsics.areEqual(this.teenModeAlertRedirectUrl, complianceSetting.teenModeAlertRedirectUrl) && Intrinsics.areEqual(this.didTeen, complianceSetting.didTeen) && Intrinsics.areEqual(this.parentalGuardianMode, complianceSetting.parentalGuardianMode) && Intrinsics.areEqual(this.isParentOpenTeenMode, complianceSetting.isParentOpenTeenMode) && Intrinsics.areEqual(this.teenABTestParams, complianceSetting.teenABTestParams) && Intrinsics.areEqual(this.antiAddictionV2, complianceSetting.antiAddictionV2) && Intrinsics.areEqual(this.certification, complianceSetting.certification) && Intrinsics.areEqual(this.antiAddiction, complianceSetting.antiAddiction) && Intrinsics.areEqual(this.teenRecommend, complianceSetting.teenRecommend) && Intrinsics.areEqual(this.businessErrorCode, complianceSetting.businessErrorCode) && Intrinsics.areEqual(this.parentalGuardianOffline, complianceSetting.parentalGuardianOffline);
    }

    public int hashCode() {
        List<String> list = this.blackSetting;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.privacyPolicyUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.teensModeAlertCount;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.familyPairing;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        MinorStatus minorStatus = this.minorStatus;
        int iHashCode5 = (((iHashCode4 + (minorStatus == null ? 0 : minorStatus.hashCode())) * 31) + (this.isTeenProtector ? 1231 : 1237)) * 31;
        LogPbBean logPbBean = this.logPb;
        int iHashCode6 = (iHashCode5 + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31;
        String str3 = this.teenModeAlertRedirectUrl;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        DidTeen didTeen = this.didTeen;
        int iHashCode8 = (iHashCode7 + (didTeen == null ? 0 : didTeen.hashCode())) * 31;
        Integer num2 = this.parentalGuardianMode;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.isParentOpenTeenMode;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        TeenABTestParams teenABTestParams = this.teenABTestParams;
        int iHashCode11 = (iHashCode10 + (teenABTestParams == null ? 0 : teenABTestParams.hashCode())) * 31;
        AntiAddictionV2 antiAddictionV2 = this.antiAddictionV2;
        int iHashCode12 = (iHashCode11 + (antiAddictionV2 == null ? 0 : antiAddictionV2.hashCode())) * 31;
        Certification certification = this.certification;
        int iHashCode13 = (iHashCode12 + (certification == null ? 0 : certification.hashCode())) * 31;
        AntiAddiction antiAddiction = this.antiAddiction;
        int iHashCode14 = (iHashCode13 + (antiAddiction == null ? 0 : antiAddiction.hashCode())) * 31;
        TeenRecommend teenRecommend = this.teenRecommend;
        int iHashCode15 = (iHashCode14 + (teenRecommend == null ? 0 : teenRecommend.hashCode())) * 31;
        Integer num4 = this.businessErrorCode;
        int iHashCode16 = (iHashCode15 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.parentalGuardianOffline;
        return iHashCode16 + (num5 != null ? num5.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        return "ComplianceSetting(blackSetting=" + this.blackSetting + ", privacyPolicyUrl=" + this.privacyPolicyUrl + ", teensModeAlertCount=" + this.teensModeAlertCount + ", familyPairing=" + this.familyPairing + ", minorStatus=" + this.minorStatus + ", isTeenProtector=" + this.isTeenProtector + ", logPb=" + this.logPb + ", teenModeAlertRedirectUrl=" + this.teenModeAlertRedirectUrl + ", didTeen=" + this.didTeen + ", parentalGuardianMode=" + this.parentalGuardianMode + ", isParentOpenTeenMode=" + this.isParentOpenTeenMode + ", teenABTestParams=" + this.teenABTestParams + ", antiAddictionV2=" + this.antiAddictionV2 + ", certification=" + this.certification + ", antiAddiction=" + this.antiAddiction + ", teenRecommend=" + this.teenRecommend + ", businessErrorCode=" + this.businessErrorCode + ", parentalGuardianOffline=" + this.parentalGuardianOffline + ')';
    }

    public final AntiAddiction getAntiAddiction() {
        return this.antiAddiction;
    }

    public final AntiAddictionV2 getAntiAddictionV2() {
        return this.antiAddictionV2;
    }

    public final List<String> getBlackSetting() {
        return this.blackSetting;
    }

    public final Integer getBusinessErrorCode() {
        return this.businessErrorCode;
    }

    public final Certification getCertification() {
        return this.certification;
    }

    public final DidTeen getDidTeen() {
        return this.didTeen;
    }

    public final String getFamilyPairing() {
        return this.familyPairing;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final MinorStatus getMinorStatus() {
        return this.minorStatus;
    }

    public final Integer getParentalGuardianMode() {
        return this.parentalGuardianMode;
    }

    public final Integer getParentalGuardianOffline() {
        return this.parentalGuardianOffline;
    }

    public final String getPrivacyPolicyUrl() {
        return this.privacyPolicyUrl;
    }

    public final TeenABTestParams getTeenABTestParams() {
        return this.teenABTestParams;
    }

    public final String getTeenModeAlertRedirectUrl() {
        return this.teenModeAlertRedirectUrl;
    }

    public final TeenRecommend getTeenRecommend() {
        return this.teenRecommend;
    }

    public final Integer getTeensModeAlertCount() {
        return this.teensModeAlertCount;
    }

    public final Integer isParentOpenTeenMode() {
        return this.isParentOpenTeenMode;
    }

    public final boolean isTeenProtector() {
        return this.isTeenProtector;
    }

    public ComplianceSetting() {
        this(null, null, 0, null, null, false, null, null, null, 0, 0, null, null, null, null, null, 0, 0);
    }

    public final void setMinorStatus(MinorStatus minorStatus) {
        this.minorStatus = minorStatus;
    }

    public final void setTeensModeAlertCount(Integer num) {
        this.teensModeAlertCount = num;
    }

    public ComplianceSetting(List<String> list, String str, Integer num, String str2, MinorStatus minorStatus, boolean z, LogPbBean logPbBean, String str3, DidTeen didTeen, Integer num2, Integer num3, TeenABTestParams teenABTestParams, AntiAddictionV2 antiAddictionV2, Certification certification, AntiAddiction antiAddiction, TeenRecommend teenRecommend, Integer num4, Integer num5) {
        this.blackSetting = list;
        this.privacyPolicyUrl = str;
        this.teensModeAlertCount = num;
        this.familyPairing = str2;
        this.minorStatus = minorStatus;
        this.isTeenProtector = z;
        this.logPb = logPbBean;
        this.teenModeAlertRedirectUrl = str3;
        this.didTeen = didTeen;
        this.parentalGuardianMode = num2;
        this.isParentOpenTeenMode = num3;
        this.teenABTestParams = teenABTestParams;
        this.antiAddictionV2 = antiAddictionV2;
        this.certification = certification;
        this.antiAddiction = antiAddiction;
        this.teenRecommend = teenRecommend;
        this.businessErrorCode = num4;
        this.parentalGuardianOffline = num5;
    }
}
