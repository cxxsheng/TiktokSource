package com.ss.ugc.aweme.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.common.VideoCutInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class VideoCutInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoCutInfo> CREATOR = new Parcelable.Creator<VideoCutInfo>() { // from class: X.0TSj
        @Override // android.os.Parcelable.Creator
        public final VideoCutInfo[] newArray(int i) {
            return new VideoCutInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoCutInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VideoCutInfo(parcel.readLong(), parcel.readLong(), parcel.readFloat(), parcel.readInt());
        }
    };

    @SerializedName("end")
    public long end;

    @SerializedName("rotate")
    public int rotate;

    @SerializedName("speed")
    public float speed;

    @SerializedName("start")
    public long start;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.start);
        dest.writeLong(this.end);
        dest.writeFloat(this.speed);
        dest.writeInt(this.rotate);
    }

    public final long getEnd() {
        return this.end;
    }

    public final int getRotate() {
        return this.rotate;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final long getStart() {
        return this.start;
    }

    public VideoCutInfo() {
        this(0L, 0L, 0.0f, 0);
    }

    public final void setEnd(long j) {
        this.end = j;
    }

    public final void setRotate(int i) {
        this.rotate = i;
    }

    public final void setSpeed(float f) {
        this.speed = f;
    }

    public final void setStart(long j) {
        this.start = j;
    }

    public VideoCutInfo(long j, long j2, float f, int i) {
        this.start = j;
        this.end = j2;
        this.speed = f;
        this.rotate = i;
    }
}
