package com.ss.android.ugc.aweme.xray.frame.face_detect;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.xray.frame.face_detect.FaceDetection;
import com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FrameFaceResult implements Parcelable, Serializable {
    public static final Parcelable.Creator<FrameFaceResult> CREATOR = new Parcelable.Creator<FrameFaceResult>() { // from class: X.0eYJ
        @Override // android.os.Parcelable.Creator
        public final FrameFaceResult[] newArray(int i) {
            return new FrameFaceResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FrameFaceResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(FaceDetection.CREATOR.createFromParcel(parcel));
            }
            return new FrameFaceResult(j, f, f2, arrayList);
        }
    };

    @SerializedName("faces")
    public final List<FaceDetection> faces;

    @SerializedName("height")
    public final float frameHeight;

    @SerializedName("width")
    public final float frameWidth;

    @SerializedName("time_stamp")
    public final long timeStamp;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.timeStamp), Float.valueOf(this.frameWidth), Float.valueOf(this.frameHeight), this.faces};
    }

    public final FrameFaceResult copy(long j, float f, float f2, List<FaceDetection> faces) {
        Intrinsics.checkNotNullParameter(faces, "faces");
        return new FrameFaceResult(j, f, f2, faces);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FrameFaceResult) {
            return CheckNpe.checkEqual(((FrameFaceResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FrameFaceResult:%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.timeStamp);
        dest.writeFloat(this.frameWidth);
        dest.writeFloat(this.frameHeight);
        List<FaceDetection> list = this.faces;
        dest.writeInt(list.size());
        Iterator<FaceDetection> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public final List<FaceDetection> getFaces() {
        return this.faces;
    }

    public final float getFrameHeight() {
        return this.frameHeight;
    }

    public final float getFrameWidth() {
        return this.frameWidth;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public FrameFaceResult(long j, float f, float f2, List<FaceDetection> faces) {
        Intrinsics.checkNotNullParameter(faces, "faces");
        this.timeStamp = j;
        this.frameWidth = f;
        this.frameHeight = f2;
        this.faces = faces;
    }
}
