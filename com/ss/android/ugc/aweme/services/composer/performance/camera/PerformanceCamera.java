package com.ss.android.ugc.aweme.services.composer.performance.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.performance.ScheduleType;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class PerformanceCamera implements Parcelable, Serializable {
    public static final Parcelable.Creator<PerformanceCamera> CREATOR = new Creator();

    @SerializedName("enable")
    public ScheduleType createLazyAttachTiming;

    public static final class Creator implements Parcelable.Creator<PerformanceCamera> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PerformanceCamera createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PerformanceCamera(parcel.readInt() == 0 ? null : ScheduleType.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PerformanceCamera[] newArray(int i) {
            return new PerformanceCamera[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        ScheduleType scheduleType = this.createLazyAttachTiming;
        if (scheduleType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(scheduleType.name());
        }
    }

    public final ScheduleType getCreateLazyAttachTiming() {
        return this.createLazyAttachTiming;
    }

    public PerformanceCamera() {
        this(null);
    }

    public final void setCreateLazyAttachTiming(ScheduleType scheduleType) {
        this.createLazyAttachTiming = scheduleType;
    }

    public PerformanceCamera(ScheduleType scheduleType) {
        this.createLazyAttachTiming = scheduleType;
    }
}
