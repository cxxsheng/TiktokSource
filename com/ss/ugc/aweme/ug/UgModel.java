package com.ss.ugc.aweme.ug;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.ug.UgModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class UgModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<UgModel> CREATOR = new Parcelable.Creator<UgModel>() { // from class: X.0TPI
        @Override // android.os.Parcelable.Creator
        public final UgModel[] newArray(int i) {
            return new UgModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final UgModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UgModel(parcel.readString());
        }
    };

    @SerializedName("ug_data")
    public String ugData;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ugData);
    }

    public final String getUgData() {
        return this.ugData;
    }

    public UgModel() {
        this(null);
    }

    public final void setUgData(String str) {
        this.ugData = str;
    }

    public UgModel(String str) {
        this.ugData = str;
    }
}
