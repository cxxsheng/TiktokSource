package com.ss.ugc.aweme.tech;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.tech.TechModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class TechModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<TechModel> CREATOR = new Parcelable.Creator<TechModel>() { // from class: X.0TPH
        @Override // android.os.Parcelable.Creator
        public final TechModel[] newArray(int i) {
            return new TechModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TechModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TechModel(parcel.readString());
        }
    };

    @SerializedName("tech_data")
    public String techData;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.techData);
    }

    public final String getTechData() {
        return this.techData;
    }

    public TechModel() {
        this(null);
    }

    public final void setTechData(String str) {
        this.techData = str;
    }

    public TechModel(String str) {
        this.techData = str;
    }
}
