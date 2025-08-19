package com.ss.ugc.aweme;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.TimerInfoStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TimerInfoStruct implements Parcelable, Serializable {
    public static final Parcelable.Creator<TimerInfoStruct> CREATOR = new Parcelable.Creator<TimerInfoStruct>() { // from class: X.0Tbd
        @Override // android.os.Parcelable.Creator
        public final TimerInfoStruct[] newArray(int i) {
            return new TimerInfoStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TimerInfoStruct createFromParcel(Parcel parcel) {
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf = null;
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() != 0) {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new TimerInfoStruct(lValueOf, numValueOf);
        }
    };

    @SerializedName("public_time")
    public Long publishTime;

    @SerializedName("timer_status")
    public Integer timerStatus;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Long l = this.publishTime;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Integer num = this.timerStatus;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public final Long getPublishTime() {
        return this.publishTime;
    }

    public final Integer getTimerStatus() {
        return this.timerStatus;
    }

    public TimerInfoStruct() {
        this(null, null);
    }

    public final void setPublishTime(Long l) {
        this.publishTime = l;
    }

    public final void setTimerStatus(Integer num) {
        this.timerStatus = num;
    }

    public TimerInfoStruct(Parcel parcel) {
        this(null, null);
        if (parcel.readByte() == 0) {
            this.publishTime = null;
        } else {
            this.publishTime = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.timerStatus = null;
        } else {
            this.timerStatus = Integer.valueOf(parcel.readInt());
        }
    }

    public TimerInfoStruct(Long l, Integer num) {
        this.publishTime = l;
        this.timerStatus = num;
    }
}
