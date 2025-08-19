package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LifeMallFeedInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<LifeMallFeedInfo> CREATOR = new C445510HSg(LifeMallFeedInfo.class);

    @SerializedName("absolute_index")
    public boolean absoluteIndex;

    @SerializedName("insert_index")
    public Integer insertPosition;

    public final LifeMallFeedInfo copy(Integer num, boolean z) {
        return new LifeMallFeedInfo(num, z);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeMallFeedInfo)) {
            return false;
        }
        LifeMallFeedInfo lifeMallFeedInfo = (LifeMallFeedInfo) obj;
        return Intrinsics.areEqual(this.insertPosition, lifeMallFeedInfo.insertPosition) && this.absoluteIndex == lifeMallFeedInfo.absoluteIndex;
    }

    public int hashCode() {
        Integer num = this.insertPosition;
        return ((num == null ? 0 : num.hashCode()) * 31) + (this.absoluteIndex ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeMallFeedInfo(insertPosition=");
        sb.append(this.insertPosition);
        sb.append(", absoluteIndex=");
        sb.append(this.absoluteIndex);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.insertPosition == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.insertPosition.intValue());
        }
        parcel.writeByte(this.absoluteIndex ? (byte) 1 : (byte) 0);
    }

    public final boolean getAbsoluteIndex() {
        return this.absoluteIndex;
    }

    public final Integer getInsertPosition() {
        return this.insertPosition;
    }

    public LifeMallFeedInfo() {
        this(null, false);
    }

    public final void setAbsoluteIndex(boolean z) {
        this.absoluteIndex = z;
    }

    public final void setInsertPosition(Integer num) {
        this.insertPosition = num;
    }

    public LifeMallFeedInfo(Parcel parcel) {
        this(null, false);
        if (parcel.readByte() == 0) {
            this.insertPosition = null;
        } else {
            this.insertPosition = Integer.valueOf(parcel.readInt());
        }
        this.absoluteIndex = parcel.readByte() != 0;
    }

    public LifeMallFeedInfo(Integer num, boolean z) {
        this.insertPosition = num;
        this.absoluteIndex = z;
    }
}
