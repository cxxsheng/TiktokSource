package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ModuleDiffConf implements Serializable, Parcelable {
    public static final Parcelable.Creator<ModuleDiffConf> CREATOR = new C445510HSg(ModuleDiffConf.class);

    @SerializedName("forbid_company_edit")
    public Integer forbidCompanyEdit;

    @SerializedName("forbid_post_work_company_banner")
    public Integer forbidPostWorkCompanyBanner;

    @SerializedName("forbid_post_work_playlet_bar")
    public Integer forbidPostWorkPlayletBar;

    @SerializedName("forbid_settings_permission")
    public Integer forbidSettingsPermission;

    @SerializedName("forbid_settings_two_list")
    public Integer forbidSettingsTwoList;

    @SerializedName("forbid_social_tag")
    public Integer forbidSocialTag;

    @SerializedName("report_link_replace")
    public String reportLinkReplace;

    public final ModuleDiffConf copy(Integer num, Integer num2, String str, Integer num3, Integer num4, Integer num5, Integer num6) {
        return new ModuleDiffConf(num, num2, str, num3, num4, num5, num6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModuleDiffConf)) {
            return false;
        }
        ModuleDiffConf moduleDiffConf = (ModuleDiffConf) obj;
        return Intrinsics.areEqual(this.forbidCompanyEdit, moduleDiffConf.forbidCompanyEdit) && Intrinsics.areEqual(this.forbidSettingsPermission, moduleDiffConf.forbidSettingsPermission) && Intrinsics.areEqual(this.reportLinkReplace, moduleDiffConf.reportLinkReplace) && Intrinsics.areEqual(this.forbidSocialTag, moduleDiffConf.forbidSocialTag) && Intrinsics.areEqual(this.forbidPostWorkCompanyBanner, moduleDiffConf.forbidPostWorkCompanyBanner) && Intrinsics.areEqual(this.forbidPostWorkPlayletBar, moduleDiffConf.forbidPostWorkPlayletBar) && Intrinsics.areEqual(this.forbidSettingsTwoList, moduleDiffConf.forbidSettingsTwoList);
    }

    public int hashCode() {
        Integer num = this.forbidCompanyEdit;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.forbidSettingsPermission;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.reportLinkReplace;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.forbidSocialTag;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.forbidPostWorkCompanyBanner;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.forbidPostWorkPlayletBar;
        int iHashCode6 = (iHashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.forbidSettingsTwoList;
        return iHashCode6 + (num6 != null ? num6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ModuleDiffConf(forbidCompanyEdit=");
        sb.append(this.forbidCompanyEdit);
        sb.append(", forbidSettingsPermission=");
        sb.append(this.forbidSettingsPermission);
        sb.append(", reportLinkReplace=");
        sb.append(this.reportLinkReplace);
        sb.append(", forbidSocialTag=");
        sb.append(this.forbidSocialTag);
        sb.append(", forbidPostWorkCompanyBanner=");
        sb.append(this.forbidPostWorkCompanyBanner);
        sb.append(", forbidPostWorkPlayletBar=");
        sb.append(this.forbidPostWorkPlayletBar);
        sb.append(", forbidSettingsTwoList=");
        sb.append(this.forbidSettingsTwoList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.forbidCompanyEdit == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.forbidCompanyEdit.intValue());
        }
        if (this.forbidSettingsPermission == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.forbidSettingsPermission.intValue());
        }
        parcel.writeString(this.reportLinkReplace);
        if (this.forbidSocialTag == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.forbidSocialTag.intValue());
        }
        if (this.forbidPostWorkCompanyBanner == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.forbidPostWorkCompanyBanner.intValue());
        }
        if (this.forbidPostWorkPlayletBar == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.forbidPostWorkPlayletBar.intValue());
        }
        if (this.forbidSettingsTwoList == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.forbidSettingsTwoList.intValue());
        }
    }

    public final Integer getForbidCompanyEdit() {
        return this.forbidCompanyEdit;
    }

    public final Integer getForbidPostWorkCompanyBanner() {
        return this.forbidPostWorkCompanyBanner;
    }

    public final Integer getForbidPostWorkPlayletBar() {
        return this.forbidPostWorkPlayletBar;
    }

    public final Integer getForbidSettingsPermission() {
        return this.forbidSettingsPermission;
    }

    public final Integer getForbidSettingsTwoList() {
        return this.forbidSettingsTwoList;
    }

    public final Integer getForbidSocialTag() {
        return this.forbidSocialTag;
    }

    public final String getReportLinkReplace() {
        return this.reportLinkReplace;
    }

    public ModuleDiffConf() {
        this(null, null, null, null, null, null, null);
    }

    public final void setForbidCompanyEdit(Integer num) {
        this.forbidCompanyEdit = num;
    }

    public final void setForbidPostWorkCompanyBanner(Integer num) {
        this.forbidPostWorkCompanyBanner = num;
    }

    public final void setForbidPostWorkPlayletBar(Integer num) {
        this.forbidPostWorkPlayletBar = num;
    }

    public final void setForbidSettingsPermission(Integer num) {
        this.forbidSettingsPermission = num;
    }

    public final void setForbidSettingsTwoList(Integer num) {
        this.forbidSettingsTwoList = num;
    }

    public final void setForbidSocialTag(Integer num) {
        this.forbidSocialTag = num;
    }

    public final void setReportLinkReplace(String str) {
        this.reportLinkReplace = str;
    }

    public ModuleDiffConf(Parcel parcel) {
        this(null, null, null, null, null, null, null);
        if (parcel.readByte() == 0) {
            this.forbidCompanyEdit = null;
        } else {
            this.forbidCompanyEdit = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.forbidSettingsPermission = null;
        } else {
            this.forbidSettingsPermission = Integer.valueOf(parcel.readInt());
        }
        this.reportLinkReplace = parcel.readString();
        if (parcel.readByte() == 0) {
            this.forbidSocialTag = null;
        } else {
            this.forbidSocialTag = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.forbidPostWorkCompanyBanner = null;
        } else {
            this.forbidPostWorkCompanyBanner = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.forbidPostWorkPlayletBar = null;
        } else {
            this.forbidPostWorkPlayletBar = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.forbidSettingsTwoList = null;
        } else {
            this.forbidSettingsTwoList = Integer.valueOf(parcel.readInt());
        }
    }

    public ModuleDiffConf(Integer num, Integer num2, String str, Integer num3, Integer num4, Integer num5, Integer num6) {
        this.forbidCompanyEdit = num;
        this.forbidSettingsPermission = num2;
        this.reportLinkReplace = str;
        this.forbidSocialTag = num3;
        this.forbidPostWorkCompanyBanner = num4;
        this.forbidPostWorkPlayletBar = num5;
        this.forbidSettingsTwoList = num6;
    }
}
