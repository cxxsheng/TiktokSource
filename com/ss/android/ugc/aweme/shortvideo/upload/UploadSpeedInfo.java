package com.ss.android.ugc.aweme.shortvideo.upload;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class UploadSpeedInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<UploadSpeedInfo> CREATOR = new Parcelable.Creator<UploadSpeedInfo>() { // from class: X.0T5K
        @Override // android.os.Parcelable.Creator
        public final UploadSpeedInfo[] newArray(int i) {
            return new UploadSpeedInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final UploadSpeedInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UploadSpeedInfo(parcel.readLong(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readInt());
        }
    };
    public final long endTime;
    public volatile String probeContext;
    public final long speed;
    public final long startTime;
    public int usedCompilerSettingGroup;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.speed), this.probeContext, Long.valueOf(this.startTime), Long.valueOf(this.endTime), Integer.valueOf(this.usedCompilerSettingGroup)};
    }

    public final UploadSpeedInfo copy(long j, String probeContext, long j2, long j3, int i) {
        Intrinsics.checkNotNullParameter(probeContext, "probeContext");
        return new UploadSpeedInfo(j, probeContext, j2, j3, i);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UploadSpeedInfo) {
            return CheckNpe.checkEqual(((UploadSpeedInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UploadSpeedInfo:%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.speed);
        dest.writeString(this.probeContext);
        dest.writeLong(this.startTime);
        dest.writeLong(this.endTime);
        dest.writeInt(this.usedCompilerSettingGroup);
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getProbeContext() {
        return this.probeContext;
    }

    public final long getSpeed() {
        return this.speed;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getUsedCompilerSettingGroup() {
        return this.usedCompilerSettingGroup;
    }

    public UploadSpeedInfo() {
        this(-6L, "", -6L, -6L, -1);
    }

    public final void setUsedCompilerSettingGroup(int i) {
        this.usedCompilerSettingGroup = i;
    }

    public final void setProbeContext(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.probeContext = str;
    }

    public UploadSpeedInfo(long j) {
        this(j, "", -6L, -6L, -1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UploadSpeedInfo(long j, String probeContext) {
        this(j, probeContext, -6L, -6L, -1);
        Intrinsics.checkNotNullParameter(probeContext, "probeContext");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UploadSpeedInfo(long j, String probeContext, long j2) {
        this(j, probeContext, j2, -6L, -1);
        Intrinsics.checkNotNullParameter(probeContext, "probeContext");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UploadSpeedInfo(long j, String probeContext, long j2, long j3) {
        this(j, probeContext, j2, j3, -1);
        Intrinsics.checkNotNullParameter(probeContext, "probeContext");
    }

    public UploadSpeedInfo(long j, String probeContext, long j2, long j3, int i) {
        Intrinsics.checkNotNullParameter(probeContext, "probeContext");
        this.speed = j;
        this.probeContext = probeContext;
        this.startTime = j2;
        this.endTime = j3;
        this.usedCompilerSettingGroup = i;
    }
}
