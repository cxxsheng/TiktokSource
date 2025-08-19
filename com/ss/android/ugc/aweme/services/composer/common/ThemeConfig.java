package com.ss.android.ugc.aweme.services.composer.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostMobData;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ThemeConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<ThemeConfig> CREATOR = new Creator();

    @SerializedName("apply_template_id")
    public final String applyTemplateId;

    @SerializedName("category_id")
    public final String categoryId;

    @SerializedName("material_ids")
    public List<String> materialIds;

    @SerializedName("mob_data")
    public GeneralPostMobData mobData;

    @SerializedName("template_ids")
    public final List<String> templateIds;

    @SerializedName("template_model_list")
    public String templateModeList;

    @SerializedName("theme_id")
    public final String themeId;

    public static final class Creator implements Parcelable.Creator<ThemeConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ThemeConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ThemeConfig(parcel.readString(), parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), (GeneralPostMobData) parcel.readParcelable(ThemeConfig.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ThemeConfig[] newArray(int i) {
            return new ThemeConfig[i];
        }
    }

    public final ThemeConfig copy(String str, List<String> list, String str2, String str3, String str4, List<String> list2, GeneralPostMobData generalPostMobData) {
        return new ThemeConfig(str, list, str2, str3, str4, list2, generalPostMobData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThemeConfig)) {
            return false;
        }
        ThemeConfig themeConfig = (ThemeConfig) obj;
        return Intrinsics.areEqual(this.themeId, themeConfig.themeId) && Intrinsics.areEqual(this.templateIds, themeConfig.templateIds) && Intrinsics.areEqual(this.applyTemplateId, themeConfig.applyTemplateId) && Intrinsics.areEqual(this.categoryId, themeConfig.categoryId) && Intrinsics.areEqual(this.templateModeList, themeConfig.templateModeList) && Intrinsics.areEqual(this.materialIds, themeConfig.materialIds) && Intrinsics.areEqual(this.mobData, themeConfig.mobData);
    }

    public int hashCode() {
        String str = this.themeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.templateIds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.applyTemplateId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.categoryId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.templateModeList;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list2 = this.materialIds;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        GeneralPostMobData generalPostMobData = this.mobData;
        return iHashCode6 + (generalPostMobData != null ? generalPostMobData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThemeConfig(themeId=");
        sb.append(this.themeId);
        sb.append(", templateIds=");
        sb.append(this.templateIds);
        sb.append(", applyTemplateId=");
        sb.append(this.applyTemplateId);
        sb.append(", categoryId=");
        sb.append(this.categoryId);
        sb.append(", templateModeList=");
        sb.append(this.templateModeList);
        sb.append(", materialIds=");
        sb.append(this.materialIds);
        sb.append(", mobData=");
        sb.append(this.mobData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.themeId);
        dest.writeStringList(this.templateIds);
        dest.writeString(this.applyTemplateId);
        dest.writeString(this.categoryId);
        dest.writeString(this.templateModeList);
        dest.writeStringList(this.materialIds);
        dest.writeParcelable(this.mobData, i);
    }

    public final String getApplyTemplateId() {
        return this.applyTemplateId;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final List<String> getMaterialIds() {
        return this.materialIds;
    }

    public final GeneralPostMobData getMobData() {
        return this.mobData;
    }

    public final List<String> getTemplateIds() {
        return this.templateIds;
    }

    public final String getTemplateModeList() {
        return this.templateModeList;
    }

    public final String getThemeId() {
        return this.themeId;
    }

    public ThemeConfig() {
        this(null, null, null, null, null, null, null);
    }

    public final void setMaterialIds(List<String> list) {
        this.materialIds = list;
    }

    public final void setMobData(GeneralPostMobData generalPostMobData) {
        this.mobData = generalPostMobData;
    }

    public final void setTemplateModeList(String str) {
        this.templateModeList = str;
    }

    public ThemeConfig(String str, List<String> list, String str2, String str3, String str4, List<String> list2, GeneralPostMobData generalPostMobData) {
        this.themeId = str;
        this.templateIds = list;
        this.applyTemplateId = str2;
        this.categoryId = str3;
        this.templateModeList = str4;
        this.materialIds = list2;
        this.mobData = generalPostMobData;
    }
}
