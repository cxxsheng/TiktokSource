package com.ss.android.ugc.aweme.social.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.social.model.DualCamera;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DualCamera implements Parcelable, Serializable {
    public static final Parcelable.Creator<DualCamera> CREATOR = new Parcelable.Creator<DualCamera>() { // from class: X.0L7g
        @Override // android.os.Parcelable.Creator
        public final DualCamera[] newArray(int i) {
            return new DualCamera[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DualCamera createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new DualCamera();
        }
    };

    @SerializedName("is_dual_camera")
    public boolean isDualCamera;

    @SerializedName("now_post_type")
    public Integer nowPostType;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final Integer getNowPostType() {
        return this.nowPostType;
    }

    public final boolean isDualCamera() {
        return this.isDualCamera;
    }

    public final void setDualCamera(boolean z) {
        this.isDualCamera = z;
    }

    public final void setNowPostType(Integer num) {
        this.nowPostType = num;
    }
}
