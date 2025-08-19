package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.ThemeConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ThemeConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<ThemeConfig> CREATOR = new Parcelable.Creator<ThemeConfig>() { // from class: X.0Gqk
        @Override // android.os.Parcelable.Creator
        public final ThemeConfig[] newArray(int i) {
            return new ThemeConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ThemeConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ThemeConfig(parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("apply_template_id")
    public String applyTemplateId;

    @SerializedName("category_id")
    public String categoryId;

    @SerializedName("template_ids")
    public List<String> templateIds;

    @SerializedName("theme_id")
    public String themeId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.templateIds);
        dest.writeString(this.applyTemplateId);
        dest.writeString(this.themeId);
        dest.writeString(this.categoryId);
    }

    public final String getApplyTemplateId() {
        return this.applyTemplateId;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final List<String> getTemplateIds() {
        return this.templateIds;
    }

    public final String getThemeId() {
        return this.themeId;
    }

    public ThemeConfig() {
        this(new ArrayList(), null, null, null);
    }

    public final void setApplyTemplateId(String str) {
        this.applyTemplateId = str;
    }

    public final void setCategoryId(String str) {
        this.categoryId = str;
    }

    public final void setThemeId(String str) {
        this.themeId = str;
    }

    public final void setTemplateIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.templateIds = list;
    }

    public ThemeConfig(List<String> templateIds, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(templateIds, "templateIds");
        this.templateIds = templateIds;
        this.applyTemplateId = str;
        this.themeId = str2;
        this.categoryId = str3;
    }
}
