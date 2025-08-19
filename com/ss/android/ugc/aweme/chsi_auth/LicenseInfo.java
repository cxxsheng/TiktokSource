package com.ss.android.ugc.aweme.chsi_auth;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LicenseInfo implements Serializable {

    @SerializedName("license_no")
    public final String licenseNo;

    @SerializedName("license_type")
    public final Integer licenseType;

    @SerializedName("valid_end_date")
    public final String validEndDate;

    public final LicenseInfo copy(String str, String str2, Integer num) {
        return new LicenseInfo(str, str2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LicenseInfo)) {
            return false;
        }
        LicenseInfo licenseInfo = (LicenseInfo) obj;
        return Intrinsics.areEqual(this.licenseNo, licenseInfo.licenseNo) && Intrinsics.areEqual(this.validEndDate, licenseInfo.validEndDate) && Intrinsics.areEqual(this.licenseType, licenseInfo.licenseType);
    }

    public int hashCode() {
        String str = this.licenseNo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.validEndDate;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.licenseType;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LicenseInfo(licenseNo=");
        sb.append(this.licenseNo);
        sb.append(", validEndDate=");
        sb.append(this.validEndDate);
        sb.append(", licenseType=");
        sb.append(this.licenseType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLicenseNo() {
        return this.licenseNo;
    }

    public final Integer getLicenseType() {
        return this.licenseType;
    }

    public final String getValidEndDate() {
        return this.validEndDate;
    }

    public LicenseInfo() {
        this(null, null, null);
    }

    public LicenseInfo(String str, String str2, Integer num) {
        this.licenseNo = str;
        this.validEndDate = str2;
        this.licenseType = num;
    }
}
