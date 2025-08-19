package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public class RelatedInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<RelatedInfoStruct> CREATOR = new C445510HSg(RelatedInfoStruct.class);

    @SerializedName("single_column_cell_cover_bg_color")
    public String singleColumnCellCoverBgColor;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.singleColumnCellCoverBgColor);
    }

    public RelatedInfoStruct() {
    }

    public RelatedInfoStruct(Parcel parcel) {
        this.singleColumnCellCoverBgColor = parcel.readString();
    }
}
