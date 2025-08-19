package com.ss.android.ugc.aweme.sticker.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideoTimeInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BackgroundVideoTimeInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<BackgroundVideoTimeInfo> CREATOR = new Parcelable.Creator<BackgroundVideoTimeInfo>() { // from class: X.0RXW
        @Override // android.os.Parcelable.Creator
        public final BackgroundVideoTimeInfo[] newArray(int i) {
            return new BackgroundVideoTimeInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BackgroundVideoTimeInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BackgroundVideoTimeInfo(parcel.readLong(), parcel.readLong());
        }
    };

    @SerializedName("bgv_end_time")
    public final long endTime;

    @SerializedName("bgv_start_time")
    public final long startTime;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.startTime);
        dest.writeLong(this.endTime);
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public BackgroundVideoTimeInfo() {
        this(0L, 0L);
    }

    public BackgroundVideoTimeInfo(long j, long j2) {
        this.startTime = j;
        this.endTime = j2;
    }
}
