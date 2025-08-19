package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.LiteVideoDiaryModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class LiteVideoDiaryModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<LiteVideoDiaryModel> CREATOR = new Parcelable.Creator<LiteVideoDiaryModel>() { // from class: X.0Rj7
        @Override // android.os.Parcelable.Creator
        public final LiteVideoDiaryModel[] newArray(int i) {
            return new LiteVideoDiaryModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LiteVideoDiaryModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LiteVideoDiaryModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("diary_type")
    public String diaryType;

    @SerializedName("major_name")
    public String majorName;

    @SerializedName("minor_name")
    public String minorName;

    @SerializedName("theme_id")
    public String themeId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.themeId);
        dest.writeString(this.majorName);
        dest.writeString(this.minorName);
        dest.writeString(this.diaryType);
    }

    public final String getDiaryType() {
        return this.diaryType;
    }

    public final String getMajorName() {
        return this.majorName;
    }

    public final String getMinorName() {
        return this.minorName;
    }

    public final String getThemeId() {
        return this.themeId;
    }

    public LiteVideoDiaryModel() {
        this(null, null, null, null);
    }

    public final void setDiaryType(String str) {
        this.diaryType = str;
    }

    public final void setMajorName(String str) {
        this.majorName = str;
    }

    public final void setMinorName(String str) {
        this.minorName = str;
    }

    public final void setThemeId(String str) {
        this.themeId = str;
    }

    public LiteVideoDiaryModel(String str, String str2, String str3, String str4) {
        this.themeId = str;
        this.majorName = str2;
        this.minorName = str3;
        this.diaryType = str4;
    }
}
