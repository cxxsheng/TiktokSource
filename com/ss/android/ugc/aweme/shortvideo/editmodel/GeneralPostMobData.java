package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostMobData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class GeneralPostMobData implements Parcelable, Serializable {
    public static final Parcelable.Creator<GeneralPostMobData> CREATOR = new Parcelable.Creator<GeneralPostMobData>() { // from class: X.0LCL
        @Override // android.os.Parcelable.Creator
        public final GeneralPostMobData[] newArray(int i) {
            return new GeneralPostMobData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GeneralPostMobData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new GeneralPostMobData(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("story_category")
    public String storyCategory;

    @SerializedName("theme_title")
    public String themeTitle;

    public final GeneralPostMobData copy(String str, String str2) {
        return new GeneralPostMobData(str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneralPostMobData)) {
            return false;
        }
        GeneralPostMobData generalPostMobData = (GeneralPostMobData) obj;
        return Intrinsics.areEqual(this.storyCategory, generalPostMobData.storyCategory) && Intrinsics.areEqual(this.themeTitle, generalPostMobData.themeTitle);
    }

    public int hashCode() {
        String str = this.storyCategory;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.themeTitle;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralPostMobData(storyCategory=");
        sb.append(this.storyCategory);
        sb.append(", themeTitle=");
        sb.append(this.themeTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.storyCategory);
        dest.writeString(this.themeTitle);
    }

    public final String getStoryCategory() {
        return this.storyCategory;
    }

    public final String getThemeTitle() {
        return this.themeTitle;
    }

    public GeneralPostMobData() {
        this(null, null);
    }

    public final void setStoryCategory(String str) {
        this.storyCategory = str;
    }

    public final void setThemeTitle(String str) {
        this.themeTitle = str;
    }

    public GeneralPostMobData(String str, String str2) {
        this.storyCategory = str;
        this.themeTitle = str2;
    }
}
