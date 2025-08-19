package com.ss.ugc.aweme.global;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.global.GlobalModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class GlobalModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<GlobalModel> CREATOR = new Parcelable.Creator<GlobalModel>() { // from class: X.0TPG
        @Override // android.os.Parcelable.Creator
        public final GlobalModel[] newArray(int i) {
            return new GlobalModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GlobalModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new GlobalModel(parcel.readString());
        }
    };

    @SerializedName("global_data")
    public String globalData;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.globalData);
    }

    public final String getGlobalData() {
        return this.globalData;
    }

    public GlobalModel() {
        this(null);
    }

    public final void setGlobalData(String str) {
        this.globalData = str;
    }

    public GlobalModel(String str) {
        this.globalData = str;
    }
}
