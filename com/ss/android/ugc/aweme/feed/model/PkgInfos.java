package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PkgInfos implements Serializable, Parcelable {
    public static final Parcelable.Creator<PkgInfos> CREATOR = new C445510HSg(PkgInfos.class);

    @SerializedName("app_name")
    public final String appName;

    @SerializedName("desc_url")
    public final String descUrl;

    @SerializedName("developer_name")
    public final String developerName;

    @SerializedName("jump_web")
    public final boolean jumpWeb;

    @SerializedName("permission_url")
    public final String permissionUrl;

    @SerializedName("policy_url")
    public final String policyUrl;

    @SerializedName("reg_url")
    public final String regUrl;

    @SerializedName("show_type")
    public final int showType;

    @SerializedName("version_name")
    public final String versionName;

    public final PkgInfos copy(String str, String str2, String str3, String str4, String str5, boolean z, int i, String str6, String str7) {
        return new PkgInfos(str, str2, str3, str4, str5, z, i, str6, str7);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PkgInfos)) {
            return false;
        }
        PkgInfos pkgInfos = (PkgInfos) obj;
        return Intrinsics.areEqual(this.appName, pkgInfos.appName) && Intrinsics.areEqual(this.developerName, pkgInfos.developerName) && Intrinsics.areEqual(this.versionName, pkgInfos.versionName) && Intrinsics.areEqual(this.permissionUrl, pkgInfos.permissionUrl) && Intrinsics.areEqual(this.policyUrl, pkgInfos.policyUrl) && this.jumpWeb == pkgInfos.jumpWeb && this.showType == pkgInfos.showType && Intrinsics.areEqual(this.descUrl, pkgInfos.descUrl) && Intrinsics.areEqual(this.regUrl, pkgInfos.regUrl);
    }

    public int hashCode() {
        String str = this.appName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.developerName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.versionName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.permissionUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.policyUrl;
        int iHashCode5 = (((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.jumpWeb ? 1231 : 1237)) * 31) + this.showType) * 31;
        String str6 = this.descUrl;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.regUrl;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PkgInfos(appName=");
        sb.append(this.appName);
        sb.append(", developerName=");
        sb.append(this.developerName);
        sb.append(", versionName=");
        sb.append(this.versionName);
        sb.append(", permissionUrl=");
        sb.append(this.permissionUrl);
        sb.append(", policyUrl=");
        sb.append(this.policyUrl);
        sb.append(", jumpWeb=");
        sb.append(this.jumpWeb);
        sb.append(", showType=");
        sb.append(this.showType);
        sb.append(", descUrl=");
        sb.append(this.descUrl);
        sb.append(", regUrl=");
        sb.append(this.regUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.appName);
        parcel.writeString(this.developerName);
        parcel.writeString(this.versionName);
        parcel.writeString(this.permissionUrl);
        parcel.writeString(this.policyUrl);
        parcel.writeByte(this.jumpWeb ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.showType);
        parcel.writeString(this.descUrl);
        parcel.writeString(this.regUrl);
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getDescUrl() {
        return this.descUrl;
    }

    public final String getDeveloperName() {
        return this.developerName;
    }

    public final boolean getJumpWeb() {
        return this.jumpWeb;
    }

    public final String getPermissionUrl() {
        return this.permissionUrl;
    }

    public final String getPolicyUrl() {
        return this.policyUrl;
    }

    public final String getRegUrl() {
        return this.regUrl;
    }

    public final int getShowType() {
        return this.showType;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public PkgInfos() {
        this(null, null, null, null, null, false, 0, null, null);
    }

    public PkgInfos(Parcel parcel) {
        boolean z;
        this(null, null, null, null, null, false, 0, null, null);
        this.appName = parcel.readString();
        this.developerName = parcel.readString();
        this.versionName = parcel.readString();
        this.permissionUrl = parcel.readString();
        this.policyUrl = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.jumpWeb = z;
        this.showType = parcel.readInt();
        this.descUrl = parcel.readString();
        this.regUrl = parcel.readString();
    }

    public PkgInfos(String str, String str2, String str3, String str4, String str5, boolean z, int i, String str6, String str7) {
        this.appName = str;
        this.developerName = str2;
        this.versionName = str3;
        this.permissionUrl = str4;
        this.policyUrl = str5;
        this.jumpWeb = z;
        this.showType = i;
        this.descUrl = str6;
        this.regUrl = str7;
    }
}
