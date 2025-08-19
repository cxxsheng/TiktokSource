package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class TransferInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<TransferInfo> CREATOR = new C445510HSg(TransferInfo.class);

    @SerializedName("total_time")
    public final Integer totalTime;

    @SerializedName("transfer_end_frame")
    public final Integer transferEndFrame;

    @SerializedName("transfer_start_frame")
    public final Integer transferStartFrame;

    @SerializedName("open_time")
    public final Integer transferTime;

    public final TransferInfo copy(Integer num, Integer num2, Integer num3, Integer num4) {
        return new TransferInfo(num, num2, num3, num4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransferInfo)) {
            return false;
        }
        TransferInfo transferInfo = (TransferInfo) obj;
        return Intrinsics.areEqual(this.transferTime, transferInfo.transferTime) && Intrinsics.areEqual(this.totalTime, transferInfo.totalTime) && Intrinsics.areEqual(this.transferStartFrame, transferInfo.transferStartFrame) && Intrinsics.areEqual(this.transferEndFrame, transferInfo.transferEndFrame);
    }

    public int hashCode() {
        Integer num = this.transferTime;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.totalTime;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.transferStartFrame;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.transferEndFrame;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransferInfo(transferTime=");
        sb.append(this.transferTime);
        sb.append(", totalTime=");
        sb.append(this.totalTime);
        sb.append(", transferStartFrame=");
        sb.append(this.transferStartFrame);
        sb.append(", transferEndFrame=");
        sb.append(this.transferEndFrame);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.transferTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.transferTime.intValue());
        }
        if (this.totalTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.totalTime.intValue());
        }
        if (this.transferStartFrame == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.transferStartFrame.intValue());
        }
        if (this.transferEndFrame == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.transferEndFrame.intValue());
        }
    }

    public final Integer getTotalTime() {
        return this.totalTime;
    }

    public final Integer getTransferEndFrame() {
        return this.transferEndFrame;
    }

    public final Integer getTransferStartFrame() {
        return this.transferStartFrame;
    }

    public final Integer getTransferTime() {
        return this.transferTime;
    }

    public TransferInfo() {
        this(null, null, null, null);
    }

    public TransferInfo(Parcel parcel) {
        this(null, null, null, null);
        if (parcel.readByte() == 0) {
            this.transferTime = null;
        } else {
            this.transferTime = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.totalTime = null;
        } else {
            this.totalTime = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.transferStartFrame = null;
        } else {
            this.transferStartFrame = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.transferEndFrame = null;
        } else {
            this.transferEndFrame = Integer.valueOf(parcel.readInt());
        }
    }

    public TransferInfo(Integer num, Integer num2, Integer num3, Integer num4) {
        this.transferTime = num;
        this.totalTime = num2;
        this.transferStartFrame = num3;
        this.transferEndFrame = num4;
    }
}
