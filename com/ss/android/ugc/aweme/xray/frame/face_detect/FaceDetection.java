package com.ss.android.ugc.aweme.xray.frame.face_detect;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.xray.frame.face_detect.FaceDetection;
import com.ss.android.ugc.aweme.xray.frame.face_detect.PointF;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FaceDetection implements Parcelable, Serializable {
    public static final Parcelable.Creator<FaceDetection> CREATOR = new Parcelable.Creator<FaceDetection>() { // from class: X.0eYI
        @Override // android.os.Parcelable.Creator
        public final FaceDetection[] newArray(int i) {
            return new FaceDetection[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FaceDetection createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(PointF.CREATOR.createFromParcel(parcel));
            }
            return new FaceDetection(arrayList);
        }
    };

    @SerializedName("landmarks")
    public final List<PointF> landmarks;

    private Object[] getObjects() {
        return new Object[]{this.landmarks};
    }

    public final FaceDetection copy(List<PointF> landmarks) {
        Intrinsics.checkNotNullParameter(landmarks, "landmarks");
        return new FaceDetection(landmarks);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FaceDetection) {
            return CheckNpe.checkEqual(((FaceDetection) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FaceDetection:%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<PointF> list = this.landmarks;
        dest.writeInt(list.size());
        Iterator<PointF> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public final List<PointF> getLandmarks() {
        return this.landmarks;
    }

    public FaceDetection(List<PointF> landmarks) {
        Intrinsics.checkNotNullParameter(landmarks, "landmarks");
        this.landmarks = landmarks;
    }
}
