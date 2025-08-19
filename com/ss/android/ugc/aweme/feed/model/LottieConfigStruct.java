package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LottieConfigStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<LottieConfigStruct> CREATOR = new C445510HSg(LottieConfigStruct.class);

    @SerializedName("divide_frame")
    public final Integer divideFrame;

    @SerializedName("total_frame")
    public final Integer totalFrame;

    public final LottieConfigStruct copy(Integer num, Integer num2) {
        return new LottieConfigStruct(num, num2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LottieConfigStruct)) {
            return false;
        }
        LottieConfigStruct lottieConfigStruct = (LottieConfigStruct) obj;
        return Intrinsics.areEqual(this.divideFrame, lottieConfigStruct.divideFrame) && Intrinsics.areEqual(this.totalFrame, lottieConfigStruct.totalFrame);
    }

    public int hashCode() {
        Integer num = this.divideFrame;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.totalFrame;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LottieConfigStruct(divideFrame=");
        sb.append(this.divideFrame);
        sb.append(", totalFrame=");
        sb.append(this.totalFrame);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.divideFrame == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.divideFrame.intValue());
        }
        if (this.totalFrame == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.totalFrame.intValue());
        }
    }

    public final Integer getDivideFrame() {
        return this.divideFrame;
    }

    public final Integer getTotalFrame() {
        return this.totalFrame;
    }

    public LottieConfigStruct() {
        this(null, null);
    }

    public LottieConfigStruct(Parcel parcel) {
        this(null, null);
        if (parcel.readByte() == 0) {
            this.divideFrame = null;
        } else {
            this.divideFrame = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.totalFrame = null;
        } else {
            this.totalFrame = Integer.valueOf(parcel.readInt());
        }
    }

    public LottieConfigStruct(Integer num, Integer num2) {
        this.divideFrame = num;
        this.totalFrame = num2;
    }
}
