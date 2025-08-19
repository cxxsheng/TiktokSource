package com.ss.android.ugc.aweme.aigc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AigcAsyncProcessResponseJson;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcAsyncProcessResponseJson implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcAsyncProcessResponseJson> CREATOR = new Parcelable.Creator<AigcAsyncProcessResponseJson>() { // from class: X.0GGn
        @Override // android.os.Parcelable.Creator
        public final AigcAsyncProcessResponseJson[] newArray(int i) {
            return new AigcAsyncProcessResponseJson[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcAsyncProcessResponseJson createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new AigcAsyncProcessResponseJson(string, numValueOf, parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("effect_id")
    public final String effectId;

    @SerializedName("req_id")
    public final String reqId;

    @SerializedName("same_task_mock_task_id")
    public final String sameTaskMockTaskId;

    @SerializedName("same_task_original_task_id")
    public final String sameTaskOriginalTaskId;

    @SerializedName("task_status")
    public final Integer taskStatus;

    @SerializedName("wait_time_tip")
    public final String waitTimeTip;

    @SerializedName("waiting_minutes")
    public final int waitingMinutes;

    public final AigcAsyncProcessResponseJson copy(String str, Integer num, int i, String str2, String str3, String str4, String str5) {
        return new AigcAsyncProcessResponseJson(str, num, i, str2, str3, str4, str5);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcAsyncProcessResponseJson)) {
            return false;
        }
        AigcAsyncProcessResponseJson aigcAsyncProcessResponseJson = (AigcAsyncProcessResponseJson) obj;
        return Intrinsics.areEqual(this.reqId, aigcAsyncProcessResponseJson.reqId) && Intrinsics.areEqual(this.taskStatus, aigcAsyncProcessResponseJson.taskStatus) && this.waitingMinutes == aigcAsyncProcessResponseJson.waitingMinutes && Intrinsics.areEqual(this.waitTimeTip, aigcAsyncProcessResponseJson.waitTimeTip) && Intrinsics.areEqual(this.effectId, aigcAsyncProcessResponseJson.effectId) && Intrinsics.areEqual(this.sameTaskMockTaskId, aigcAsyncProcessResponseJson.sameTaskMockTaskId) && Intrinsics.areEqual(this.sameTaskOriginalTaskId, aigcAsyncProcessResponseJson.sameTaskOriginalTaskId);
    }

    public int hashCode() {
        String str = this.reqId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.taskStatus;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.waitingMinutes) * 31;
        String str2 = this.waitTimeTip;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.effectId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.sameTaskMockTaskId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sameTaskOriginalTaskId;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcAsyncProcessResponseJson(reqId=");
        sb.append(this.reqId);
        sb.append(", taskStatus=");
        sb.append(this.taskStatus);
        sb.append(", waitingMinutes=");
        sb.append(this.waitingMinutes);
        sb.append(", waitTimeTip=");
        sb.append(this.waitTimeTip);
        sb.append(", effectId=");
        sb.append(this.effectId);
        sb.append(", sameTaskMockTaskId=");
        sb.append(this.sameTaskMockTaskId);
        sb.append(", sameTaskOriginalTaskId=");
        sb.append(this.sameTaskOriginalTaskId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.reqId);
        Integer num = this.taskStatus;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeInt(this.waitingMinutes);
        dest.writeString(this.waitTimeTip);
        dest.writeString(this.effectId);
        dest.writeString(this.sameTaskMockTaskId);
        dest.writeString(this.sameTaskOriginalTaskId);
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getReqId() {
        return this.reqId;
    }

    public final String getSameTaskMockTaskId() {
        return this.sameTaskMockTaskId;
    }

    public final String getSameTaskOriginalTaskId() {
        return this.sameTaskOriginalTaskId;
    }

    public final Integer getTaskStatus() {
        return this.taskStatus;
    }

    public final String getWaitTimeTip() {
        return this.waitTimeTip;
    }

    public final int getWaitingMinutes() {
        return this.waitingMinutes;
    }

    public AigcAsyncProcessResponseJson() {
        this(null, null, -1, null, null, null, null);
    }

    public AigcAsyncProcessResponseJson(String str, Integer num, int i, String str2, String str3, String str4, String str5) {
        this.reqId = str;
        this.taskStatus = num;
        this.waitingMinutes = i;
        this.waitTimeTip = str2;
        this.effectId = str3;
        this.sameTaskMockTaskId = str4;
        this.sameTaskOriginalTaskId = str5;
    }
}
