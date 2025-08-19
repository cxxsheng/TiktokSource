package com.ss.android.ugc.aweme.feed.model.longvideo;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LVideoMetaAppointmentInfo implements Parcelable {
    public static final Parcelable.Creator<LVideoMetaAppointmentInfo> CREATOR = new Creator();

    @SerializedName("appointment_count")
    public Long appointmentCount;

    @SerializedName("appointment_id")
    public final String appointmentId;

    @SerializedName("appointment_type")
    public final Long appointmentType;

    @SerializedName("begin_time")
    public final Long beginTime;

    @SerializedName("is_appointment")
    public Boolean isAppointment;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LVideoMetaAppointmentInfo)) {
            return false;
        }
        LVideoMetaAppointmentInfo lVideoMetaAppointmentInfo = (LVideoMetaAppointmentInfo) obj;
        return Intrinsics.areEqual(this.appointmentId, lVideoMetaAppointmentInfo.appointmentId) && Intrinsics.areEqual(this.isAppointment, lVideoMetaAppointmentInfo.isAppointment) && Intrinsics.areEqual(this.appointmentType, lVideoMetaAppointmentInfo.appointmentType) && Intrinsics.areEqual(this.beginTime, lVideoMetaAppointmentInfo.beginTime) && Intrinsics.areEqual(this.appointmentCount, lVideoMetaAppointmentInfo.appointmentCount);
    }

    public final int hashCode() {
        String str = this.appointmentId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isAppointment;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.appointmentType;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.beginTime;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.appointmentCount;
        return iHashCode4 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LVideoMetaAppointmentInfo(appointmentId=");
        sb.append(this.appointmentId);
        sb.append(", isAppointment=");
        sb.append(this.isAppointment);
        sb.append(", appointmentType=");
        sb.append(this.appointmentType);
        sb.append(", beginTime=");
        sb.append(this.beginTime);
        sb.append(", appointmentCount=");
        sb.append(this.appointmentCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.appointmentId);
        Boolean bool = this.isAppointment;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Long l = this.appointmentType;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Long l2 = this.beginTime;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        Long l3 = this.appointmentCount;
        if (l3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l3.longValue());
        }
    }

    public final Long LIZIZ() {
        return this.appointmentCount;
    }

    public final String LIZJ() {
        return this.appointmentId;
    }

    public final Long LIZLLL() {
        return this.appointmentType;
    }

    public final Long LJ() {
        return this.beginTime;
    }

    public final Boolean LJFF() {
        return this.isAppointment;
    }

    public LVideoMetaAppointmentInfo() {
        this(null, null, null, null, null);
    }

    public static final class Creator implements Parcelable.Creator<LVideoMetaAppointmentInfo> {
        @Override // android.os.Parcelable.Creator
        public final LVideoMetaAppointmentInfo[] newArray(int i) {
            return new LVideoMetaAppointmentInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LVideoMetaAppointmentInfo createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Long lValueOf;
            Long lValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Long lValueOf3 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf2 = null;
            } else {
                lValueOf2 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() != 0) {
                lValueOf3 = Long.valueOf(parcel.readLong());
            }
            return new LVideoMetaAppointmentInfo(string, boolValueOf, lValueOf, lValueOf2, lValueOf3);
        }
    }

    public final void LJI(Boolean bool) {
        this.isAppointment = bool;
    }

    public final void LJII(Long l) {
        this.appointmentCount = l;
    }

    public static LVideoMetaAppointmentInfo LIZ(LVideoMetaAppointmentInfo lVideoMetaAppointmentInfo, Boolean bool, Long l) {
        String str = lVideoMetaAppointmentInfo.appointmentId;
        Long l2 = lVideoMetaAppointmentInfo.appointmentType;
        Long l3 = lVideoMetaAppointmentInfo.beginTime;
        lVideoMetaAppointmentInfo.getClass();
        return new LVideoMetaAppointmentInfo(str, bool, l2, l3, l);
    }

    public LVideoMetaAppointmentInfo(String str, Boolean bool, Long l, Long l2, Long l3) {
        this.appointmentId = str;
        this.isAppointment = bool;
        this.appointmentType = l;
        this.beginTime = l2;
        this.appointmentCount = l3;
    }
}
