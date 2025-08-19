package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.SmartScanModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class SmartScanModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<SmartScanModel> CREATOR = new Parcelable.Creator<SmartScanModel>() { // from class: X.0TPE
        @Override // android.os.Parcelable.Creator
        public final SmartScanModel[] newArray(int i) {
            return new SmartScanModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SmartScanModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new SmartScanModel(z);
        }
    };

    @SerializedName("is_smart_scan")
    public boolean isSmartScan;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isSmartScan ? 1 : 0);
    }

    public final boolean isSmartScan() {
        return this.isSmartScan;
    }

    public SmartScanModel() {
        this(false);
    }

    public final void setSmartScan(boolean z) {
        this.isSmartScan = z;
    }

    public SmartScanModel(boolean z) {
        this.isSmartScan = z;
    }
}
