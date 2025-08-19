package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.ScanObjectModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ScanObjectModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<ScanObjectModel> CREATOR = new Parcelable.Creator<ScanObjectModel>() { // from class: X.0TPD
        @Override // android.os.Parcelable.Creator
        public final ScanObjectModel[] newArray(int i) {
            return new ScanObjectModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ScanObjectModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ScanObjectModel(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("scan_enter_from")
    public String scanEnterFrom;

    @SerializedName("scan_type")
    public String scanType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.scanEnterFrom);
        dest.writeString(this.scanType);
    }

    public final String getScanEnterFrom() {
        return this.scanEnterFrom;
    }

    public final String getScanType() {
        return this.scanType;
    }

    public ScanObjectModel() {
        this(null, null);
    }

    public final void setScanEnterFrom(String str) {
        this.scanEnterFrom = str;
    }

    public final void setScanType(String str) {
        this.scanType = str;
    }

    public ScanObjectModel(String str, String str2) {
        this.scanEnterFrom = str;
        this.scanType = str2;
    }
}
