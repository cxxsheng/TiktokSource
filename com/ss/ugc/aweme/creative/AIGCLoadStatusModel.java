package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.AIGCLoadStatusModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class AIGCLoadStatusModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIGCLoadStatusModel> CREATOR = new Parcelable.Creator<AIGCLoadStatusModel>() { // from class: X.0vnk
        @Override // android.os.Parcelable.Creator
        public final AIGCLoadStatusModel[] newArray(int i) {
            return new AIGCLoadStatusModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIGCLoadStatusModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIGCLoadStatusModel(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("imagePath")
    public String imagepath;

    @SerializedName("loadstatus")
    public String loadstatus;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.loadstatus);
        dest.writeString(this.imagepath);
    }

    public final String getImagepath() {
        return this.imagepath;
    }

    public final String getLoadstatus() {
        return this.loadstatus;
    }

    public AIGCLoadStatusModel() {
        this(null, null);
    }

    public final void setImagepath(String str) {
        this.imagepath = str;
    }

    public final void setLoadstatus(String str) {
        this.loadstatus = str;
    }

    public AIGCLoadStatusModel(String str, String str2) {
        this.loadstatus = str;
        this.imagepath = str2;
    }
}
