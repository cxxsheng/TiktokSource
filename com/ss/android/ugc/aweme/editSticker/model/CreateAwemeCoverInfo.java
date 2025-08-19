package com.ss.android.ugc.aweme.editSticker.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.model.CreateAwemeCoverInfo;
import com.ss.android.ugc.aweme.editSticker.model.CreateAwemeCoverTextAttr;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CreateAwemeCoverInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<CreateAwemeCoverInfo> CREATOR = new Parcelable.Creator<CreateAwemeCoverInfo>() { // from class: X.0TG3
        @Override // android.os.Parcelable.Creator
        public final CreateAwemeCoverInfo[] newArray(int i) {
            return new CreateAwemeCoverInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CreateAwemeCoverInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CreateAwemeCoverInfo(parcel.readInt(), parcel.readInt(), CreateAwemeCoverTextAttr.CREATOR.createFromParcel(parcel));
        }
    };

    @SerializedName("cover_text_attr")
    public final CreateAwemeCoverTextAttr coverTextAttr;

    @SerializedName("is_cover_positioned")
    public final int isCoverPositioned;

    @SerializedName("is_cover_text")
    public final int isCoverText;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.isCoverText), Integer.valueOf(this.isCoverPositioned), this.coverTextAttr};
    }

    public final CreateAwemeCoverInfo copy(int i, int i2, CreateAwemeCoverTextAttr coverTextAttr) {
        Intrinsics.checkNotNullParameter(coverTextAttr, "coverTextAttr");
        return new CreateAwemeCoverInfo(i, i2, coverTextAttr);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CreateAwemeCoverInfo) {
            return CheckNpe.checkEqual(((CreateAwemeCoverInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CreateAwemeCoverInfo:%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isCoverText);
        dest.writeInt(this.isCoverPositioned);
        this.coverTextAttr.writeToParcel(dest, i);
    }

    public final CreateAwemeCoverTextAttr getCoverTextAttr() {
        return this.coverTextAttr;
    }

    public final int isCoverPositioned() {
        return this.isCoverPositioned;
    }

    public final int isCoverText() {
        return this.isCoverText;
    }

    public CreateAwemeCoverInfo(int i, int i2, CreateAwemeCoverTextAttr coverTextAttr) {
        Intrinsics.checkNotNullParameter(coverTextAttr, "coverTextAttr");
        this.isCoverText = i;
        this.isCoverPositioned = i2;
        this.coverTextAttr = coverTextAttr;
    }
}
