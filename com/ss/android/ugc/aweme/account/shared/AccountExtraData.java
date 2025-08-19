package com.ss.android.ugc.aweme.account.shared;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.account.shared.writer.PhoneInfo;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AccountExtraData {

    @SerializedName("avatar_base64")
    public final String avatarBase64;

    @SerializedName("d_ticket")
    public final String dTicket;

    @SerializedName("from_session_sign")
    public final String fromSessionSign;

    @SerializedName("has_session_sign")
    public final boolean hasSessionSign;

    @SerializedName("is_danger_country_phone")
    public final Boolean isDangerCountryPhone;

    @SerializedName("is_removing_account")
    public final Boolean isRemovingAccount;

    @SerializedName("is_teen")
    public final Boolean isTeen;

    @SerializedName("is_vcd")
    public final Boolean isVcd;

    @SerializedName("last_active_time")
    public final long lastActiveTime;

    @SerializedName("last_login_method_name")
    public final String lastLoginMethodName;

    @SerializedName("last_login_platform")
    public final String lastLoginPlatform;

    @SerializedName("last_login_time")
    public final long lastLoginTime;

    @SerializedName("linked_platforms")
    public final List<String> linkedPlatforms;

    @SerializedName("phone_info")
    public final PhoneInfo phoneInfo;

    public final AccountExtraData copy(String str, List<String> list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String str2, boolean z, String str3, String str4, long j, PhoneInfo phoneInfo, String str5, long j2) {
        return new AccountExtraData(str, list, bool, bool2, bool3, bool4, str2, z, str3, str4, j, phoneInfo, str5, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccountExtraData)) {
            return false;
        }
        AccountExtraData accountExtraData = (AccountExtraData) obj;
        return Intrinsics.areEqual(this.lastLoginMethodName, accountExtraData.lastLoginMethodName) && Intrinsics.areEqual(this.linkedPlatforms, accountExtraData.linkedPlatforms) && Intrinsics.areEqual(this.isVcd, accountExtraData.isVcd) && Intrinsics.areEqual(this.isTeen, accountExtraData.isTeen) && Intrinsics.areEqual(this.isDangerCountryPhone, accountExtraData.isDangerCountryPhone) && Intrinsics.areEqual(this.isRemovingAccount, accountExtraData.isRemovingAccount) && Intrinsics.areEqual(this.fromSessionSign, accountExtraData.fromSessionSign) && this.hasSessionSign == accountExtraData.hasSessionSign && Intrinsics.areEqual(this.dTicket, accountExtraData.dTicket) && Intrinsics.areEqual(this.avatarBase64, accountExtraData.avatarBase64) && this.lastActiveTime == accountExtraData.lastActiveTime && Intrinsics.areEqual(this.phoneInfo, accountExtraData.phoneInfo) && Intrinsics.areEqual(this.lastLoginPlatform, accountExtraData.lastLoginPlatform) && this.lastLoginTime == accountExtraData.lastLoginTime;
    }

    public int hashCode() {
        String str = this.lastLoginMethodName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.linkedPlatforms;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.isVcd;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isTeen;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isDangerCountryPhone;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isRemovingAccount;
        int iHashCode6 = (iHashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str2 = this.fromSessionSign;
        int iHashCode7 = (((iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.hasSessionSign ? 1231 : 1237)) * 31;
        String str3 = this.dTicket;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.avatarBase64;
        int iHashCode9 = str4 == null ? 0 : str4.hashCode();
        long j = this.lastActiveTime;
        int i = (((iHashCode8 + iHashCode9) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        PhoneInfo phoneInfo = this.phoneInfo;
        int iHashCode10 = (i + (phoneInfo == null ? 0 : phoneInfo.hashCode())) * 31;
        String str5 = this.lastLoginPlatform;
        int iHashCode11 = str5 != null ? str5.hashCode() : 0;
        long j2 = this.lastLoginTime;
        return ((iHashCode10 + iHashCode11) * 31) + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return "AccountExtraData(lastLoginMethodName=" + this.lastLoginMethodName + ", linkedPlatforms=" + this.linkedPlatforms + ", isVcd=" + this.isVcd + ", isTeen=" + this.isTeen + ", isDangerCountryPhone=" + this.isDangerCountryPhone + ", isRemovingAccount=" + this.isRemovingAccount + ", fromSessionSign=" + this.fromSessionSign + ", hasSessionSign=" + this.hasSessionSign + ", dTicket=" + this.dTicket + ", avatarBase64=" + this.avatarBase64 + ", lastActiveTime=" + this.lastActiveTime + ", phoneInfo=" + this.phoneInfo + ", lastLoginPlatform=" + this.lastLoginPlatform + ", lastLoginTime=" + this.lastLoginTime + ')';
    }

    public final String getAvatarBase64() {
        return this.avatarBase64;
    }

    public final String getDTicket() {
        return this.dTicket;
    }

    public final String getFromSessionSign() {
        return this.fromSessionSign;
    }

    public final boolean getHasSessionSign() {
        return this.hasSessionSign;
    }

    public final long getLastActiveTime() {
        return this.lastActiveTime;
    }

    public final String getLastLoginMethodName() {
        return this.lastLoginMethodName;
    }

    public final String getLastLoginPlatform() {
        return this.lastLoginPlatform;
    }

    public final long getLastLoginTime() {
        return this.lastLoginTime;
    }

    public final List<String> getLinkedPlatforms() {
        return this.linkedPlatforms;
    }

    public final PhoneInfo getPhoneInfo() {
        return this.phoneInfo;
    }

    public final Boolean isDangerCountryPhone() {
        return this.isDangerCountryPhone;
    }

    public final Boolean isRemovingAccount() {
        return this.isRemovingAccount;
    }

    public final Boolean isTeen() {
        return this.isTeen;
    }

    public final Boolean isVcd() {
        return this.isVcd;
    }

    public AccountExtraData() {
        this("", CollectionsKt__CollectionsKt.emptyList(), Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, "", false, "", "", 0L, null, "", 0L);
    }

    public AccountExtraData(String str, List<String> list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String str2, boolean z, String str3, String str4, long j, PhoneInfo phoneInfo, String str5, long j2) {
        this.lastLoginMethodName = str;
        this.linkedPlatforms = list;
        this.isVcd = bool;
        this.isTeen = bool2;
        this.isDangerCountryPhone = bool3;
        this.isRemovingAccount = bool4;
        this.fromSessionSign = str2;
        this.hasSessionSign = z;
        this.dTicket = str3;
        this.avatarBase64 = str4;
        this.lastActiveTime = j;
        this.phoneInfo = phoneInfo;
        this.lastLoginPlatform = str5;
        this.lastLoginTime = j2;
    }
}
