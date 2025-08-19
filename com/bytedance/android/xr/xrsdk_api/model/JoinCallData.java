package com.bytedance.android.xr.xrsdk_api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.xr.xrsdk_api.model.JoinCallData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class JoinCallData implements Parcelable {
    public static final Parcelable.Creator<JoinCallData> CREATOR = new Parcelable.Creator<JoinCallData>() { // from class: X.03W4
        @Override // android.os.Parcelable.Creator
        public final JoinCallData[] newArray(int i) {
            return new JoinCallData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final JoinCallData createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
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
            return new JoinCallData(j, boolValueOf);
        }
    };
    public final long callId;
    public final Boolean isShareEye;

    public final JoinCallData copy(long j, Boolean bool) {
        return new JoinCallData(j, bool);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JoinCallData)) {
            return false;
        }
        JoinCallData joinCallData = (JoinCallData) obj;
        return this.callId == joinCallData.callId && Intrinsics.areEqual(this.isShareEye, joinCallData.isShareEye);
    }

    public int hashCode() {
        long j = this.callId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        Boolean bool = this.isShareEye;
        return i + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JoinCallData(callId=");
        sb.append(this.callId);
        sb.append(", isShareEye=");
        sb.append(this.isShareEye);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.callId);
        Boolean bool = this.isShareEye;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final long getCallId() {
        return this.callId;
    }

    public final Boolean isShareEye() {
        return this.isShareEye;
    }

    public JoinCallData(long j, Boolean bool) {
        this.callId = j;
        this.isShareEye = bool;
    }
}
