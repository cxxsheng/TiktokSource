package com.ss.ugc.aweme.creation.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.publish.DualCamera;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class DualCamera implements Parcelable, Serializable {
    public static final Parcelable.Creator<DualCamera> CREATOR = new Parcelable.Creator<DualCamera>() { // from class: X.0L69
        @Override // android.os.Parcelable.Creator
        public final DualCamera[] newArray(int i) {
            return new DualCamera[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DualCamera createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new DualCamera(z);
        }
    };

    @SerializedName("is_dual_camera")
    public boolean isDualCamera;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isDualCamera ? 1 : 0);
    }

    public final boolean isDualCamera() {
        return this.isDualCamera;
    }

    public DualCamera() {
        this(false);
    }

    public final void setDualCamera(boolean z) {
        this.isDualCamera = z;
    }

    public DualCamera(boolean z) {
        this.isDualCamera = z;
    }
}
