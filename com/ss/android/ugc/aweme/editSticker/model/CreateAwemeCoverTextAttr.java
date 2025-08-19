package com.ss.android.ugc.aweme.editSticker.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.model.CreateAwemeCoverTextAttr;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CreateAwemeCoverTextAttr implements Parcelable, Serializable {
    public static final Parcelable.Creator<CreateAwemeCoverTextAttr> CREATOR = new Parcelable.Creator<CreateAwemeCoverTextAttr>() { // from class: X.0TG4
        @Override // android.os.Parcelable.Creator
        public final CreateAwemeCoverTextAttr[] newArray(int i) {
            return new CreateAwemeCoverTextAttr[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CreateAwemeCoverTextAttr createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CreateAwemeCoverTextAttr(parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("cover_text_font")
    public final String coverTextFont;

    @SerializedName("cover_text_id")
    public final String coverTextId;

    @SerializedName("cover_text_color")
    public final String covertTextColor;

    private Object[] getObjects() {
        return new Object[]{this.coverTextId, this.coverTextFont, this.covertTextColor};
    }

    public final CreateAwemeCoverTextAttr copy(String coverTextId, String coverTextFont, String covertTextColor) {
        Intrinsics.checkNotNullParameter(coverTextId, "coverTextId");
        Intrinsics.checkNotNullParameter(coverTextFont, "coverTextFont");
        Intrinsics.checkNotNullParameter(covertTextColor, "covertTextColor");
        return new CreateAwemeCoverTextAttr(coverTextId, coverTextFont, covertTextColor);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CreateAwemeCoverTextAttr) {
            return CheckNpe.checkEqual(((CreateAwemeCoverTextAttr) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CreateAwemeCoverTextAttr:%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.coverTextId);
        dest.writeString(this.coverTextFont);
        dest.writeString(this.covertTextColor);
    }

    public final String getCoverTextFont() {
        return this.coverTextFont;
    }

    public final String getCoverTextId() {
        return this.coverTextId;
    }

    public final String getCovertTextColor() {
        return this.covertTextColor;
    }

    public CreateAwemeCoverTextAttr(String coverTextId, String coverTextFont, String covertTextColor) {
        Intrinsics.checkNotNullParameter(coverTextId, "coverTextId");
        Intrinsics.checkNotNullParameter(coverTextFont, "coverTextFont");
        Intrinsics.checkNotNullParameter(covertTextColor, "covertTextColor");
        this.coverTextId = coverTextId;
        this.coverTextFont = coverTextFont;
        this.covertTextColor = covertTextColor;
    }
}
