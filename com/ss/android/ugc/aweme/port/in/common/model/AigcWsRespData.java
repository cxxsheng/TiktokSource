package com.ss.android.ugc.aweme.port.in.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.port.in.common.model.AigcWsRespData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcWsRespData implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcWsRespData> CREATOR = new Parcelable.Creator<AigcWsRespData>() { // from class: X.0GOP
        @Override // android.os.Parcelable.Creator
        public final AigcWsRespData[] newArray(int i) {
            return new AigcWsRespData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcWsRespData createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new AigcWsRespData(string, string2, string3, numValueOf, numValueOf2);
        }
    };

    @SerializedName("effect_extra")
    public final String effectExtra;

    @SerializedName("effect_id")
    public final String effectId;

    @SerializedName("req_id")
    public final String reqId;

    @SerializedName("task_status")
    public final Integer taskStatus;

    @SerializedName("waiting_minutes")
    public final Integer waitingMinutes;

    public final AigcWsRespData copy(String str, String str2, String str3, Integer num, Integer num2) {
        return new AigcWsRespData(str, str2, str3, num, num2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcWsRespData)) {
            return false;
        }
        AigcWsRespData aigcWsRespData = (AigcWsRespData) obj;
        return Intrinsics.areEqual(this.effectExtra, aigcWsRespData.effectExtra) && Intrinsics.areEqual(this.effectId, aigcWsRespData.effectId) && Intrinsics.areEqual(this.reqId, aigcWsRespData.reqId) && Intrinsics.areEqual(this.taskStatus, aigcWsRespData.taskStatus) && Intrinsics.areEqual(this.waitingMinutes, aigcWsRespData.waitingMinutes);
    }

    public int hashCode() {
        String str = this.effectExtra;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.effectId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.reqId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.taskStatus;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.waitingMinutes;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcWsRespData(effectExtra=");
        sb.append(this.effectExtra);
        sb.append(", effectId=");
        sb.append(this.effectId);
        sb.append(", reqId=");
        sb.append(this.reqId);
        sb.append(", taskStatus=");
        sb.append(this.taskStatus);
        sb.append(", waitingMinutes=");
        sb.append(this.waitingMinutes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.effectExtra);
        dest.writeString(this.effectId);
        dest.writeString(this.reqId);
        Integer num = this.taskStatus;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.waitingMinutes;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
    }

    public final String getEffectExtra() {
        return this.effectExtra;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getReqId() {
        return this.reqId;
    }

    public final Integer getTaskStatus() {
        return this.taskStatus;
    }

    public final Integer getWaitingMinutes() {
        return this.waitingMinutes;
    }

    public AigcWsRespData() {
        this(null, null, null, null, null);
    }

    public AigcWsRespData(String str, String str2, String str3, Integer num, Integer num2) {
        this.effectExtra = str;
        this.effectId = str2;
        this.reqId = str3;
        this.taskStatus = num;
        this.waitingMinutes = num2;
    }
}
