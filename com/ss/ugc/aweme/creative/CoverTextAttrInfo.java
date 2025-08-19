package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.CoverTextAttrInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class CoverTextAttrInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<CoverTextAttrInfo> CREATOR = new Parcelable.Creator<CoverTextAttrInfo>() { // from class: X.0TQr
        @Override // android.os.Parcelable.Creator
        public final CoverTextAttrInfo[] newArray(int i) {
            return new CoverTextAttrInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoverTextAttrInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CoverTextAttrInfo(parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("cover_text_color")
    public String coverTextColor;

    @SerializedName("cover_text_font")
    public String coverTextFont;

    @SerializedName("cover_text_id")
    public String coverTextId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.coverTextId);
        dest.writeString(this.coverTextFont);
        dest.writeString(this.coverTextColor);
    }

    public final String getCoverTextColor() {
        return this.coverTextColor;
    }

    public final String getCoverTextFont() {
        return this.coverTextFont;
    }

    public final String getCoverTextId() {
        return this.coverTextId;
    }

    public CoverTextAttrInfo() {
        this("", "", "");
    }

    public final void setCoverTextColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverTextColor = str;
    }

    public final void setCoverTextFont(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverTextFont = str;
    }

    public final void setCoverTextId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverTextId = str;
    }

    public CoverTextAttrInfo(String coverTextId, String coverTextFont, String coverTextColor) {
        Intrinsics.checkNotNullParameter(coverTextId, "coverTextId");
        Intrinsics.checkNotNullParameter(coverTextFont, "coverTextFont");
        Intrinsics.checkNotNullParameter(coverTextColor, "coverTextColor");
        this.coverTextId = coverTextId;
        this.coverTextFont = coverTextFont;
        this.coverTextColor = coverTextColor;
    }
}
