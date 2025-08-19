package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.DualCameraModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class DualCameraModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<DualCameraModel> CREATOR = new Parcelable.Creator<DualCameraModel>() { // from class: X.0TRu
        @Override // android.os.Parcelable.Creator
        public final DualCameraModel[] newArray(int i) {
            return new DualCameraModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DualCameraModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            return new DualCameraModel(z, string, z2, parcel.readInt());
        }
    };

    @SerializedName("first_camera_position")
    public int firstCameraPosition;

    @SerializedName("is_dual")
    public boolean isDual;

    @SerializedName("is_real")
    public boolean isReal;

    @SerializedName("sub_track_path")
    public String subTrackPath;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isDual ? 1 : 0);
        dest.writeString(this.subTrackPath);
        dest.writeInt(this.isReal ? 1 : 0);
        dest.writeInt(this.firstCameraPosition);
    }

    public final int getFirstCameraPosition() {
        return this.firstCameraPosition;
    }

    public final String getSubTrackPath() {
        return this.subTrackPath;
    }

    public final boolean isDual() {
        return this.isDual;
    }

    public final boolean isReal() {
        return this.isReal;
    }

    public DualCameraModel() {
        this(false, null, false, 0);
    }

    public final void setDual(boolean z) {
        this.isDual = z;
    }

    public final void setFirstCameraPosition(int i) {
        this.firstCameraPosition = i;
    }

    public final void setReal(boolean z) {
        this.isReal = z;
    }

    public final void setSubTrackPath(String str) {
        this.subTrackPath = str;
    }

    public DualCameraModel(boolean z, String str, boolean z2, int i) {
        this.isDual = z;
        this.subTrackPath = str;
        this.isReal = z2;
        this.firstCameraPosition = i;
    }
}
