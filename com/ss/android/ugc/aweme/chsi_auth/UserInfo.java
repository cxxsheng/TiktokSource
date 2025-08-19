package com.ss.android.ugc.aweme.chsi_auth;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class UserInfo implements Serializable {

    @SerializedName("birthday")
    public final String birthday;

    @SerializedName("educational_check_is_pass")
    public final boolean educationalCheckIsPass;

    @SerializedName("id")
    public final String id;

    @SerializedName("id_card_no")
    public final String idCardNo;

    @SerializedName("license_list")
    public final List<LicenseInfo> licenseList;

    @SerializedName("modify_time")
    public final Long modifyTime;

    @SerializedName("name")
    public final String name;

    @SerializedName("tel")
    public final String tel;

    @SerializedName("use_time")
    public final Long useTime;

    public final UserInfo copy(String str, String str2, Long l, Long l2, List<LicenseInfo> list, boolean z, String str3, String str4, String str5) {
        return new UserInfo(str, str2, l, l2, list, z, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) obj;
        return Intrinsics.areEqual(this.birthday, userInfo.birthday) && Intrinsics.areEqual(this.idCardNo, userInfo.idCardNo) && Intrinsics.areEqual(this.useTime, userInfo.useTime) && Intrinsics.areEqual(this.modifyTime, userInfo.modifyTime) && Intrinsics.areEqual(this.licenseList, userInfo.licenseList) && this.educationalCheckIsPass == userInfo.educationalCheckIsPass && Intrinsics.areEqual(this.name, userInfo.name) && Intrinsics.areEqual(this.tel, userInfo.tel) && Intrinsics.areEqual(this.id, userInfo.id);
    }

    public int hashCode() {
        String str = this.birthday;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.idCardNo;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.useTime;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.modifyTime;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        List<LicenseInfo> list = this.licenseList;
        int iHashCode5 = (((iHashCode4 + (list == null ? 0 : list.hashCode())) * 31) + (this.educationalCheckIsPass ? 1231 : 1237)) * 31;
        String str3 = this.name;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tel;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.id;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserInfo(birthday=");
        sb.append(this.birthday);
        sb.append(", idCardNo=");
        sb.append(this.idCardNo);
        sb.append(", useTime=");
        sb.append(this.useTime);
        sb.append(", modifyTime=");
        sb.append(this.modifyTime);
        sb.append(", licenseList=");
        sb.append(this.licenseList);
        sb.append(", educationalCheckIsPass=");
        sb.append(this.educationalCheckIsPass);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", tel=");
        sb.append(this.tel);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final boolean getEducationalCheckIsPass() {
        return this.educationalCheckIsPass;
    }

    public final String getId() {
        return this.id;
    }

    public final String getIdCardNo() {
        return this.idCardNo;
    }

    public final List<LicenseInfo> getLicenseList() {
        return this.licenseList;
    }

    public final Long getModifyTime() {
        return this.modifyTime;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTel() {
        return this.tel;
    }

    public final Long getUseTime() {
        return this.useTime;
    }

    public UserInfo() {
        this(null, null, null, null, null, false, null, null, null);
    }

    public UserInfo(String str, String str2, Long l, Long l2, List<LicenseInfo> list, boolean z, String str3, String str4, String str5) {
        this.birthday = str;
        this.idCardNo = str2;
        this.useTime = l;
        this.modifyTime = l2;
        this.licenseList = list;
        this.educationalCheckIsPass = z;
        this.name = str3;
        this.tel = str4;
        this.id = str5;
    }
}
