package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class BoxData implements Serializable, Parcelable {
    public static final Parcelable.Creator<BoxData> CREATOR = new C445510HSg(BoxData.class);

    @SerializedName("box")
    public final Coordinate box;

    @SerializedName("timestamp_MS")
    public final int timestampMS;

    public final BoxData copy(Coordinate coordinate, int i) {
        return new BoxData(coordinate, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BoxData)) {
            return false;
        }
        BoxData boxData = (BoxData) obj;
        return Intrinsics.areEqual(this.box, boxData.box) && this.timestampMS == boxData.timestampMS;
    }

    public int hashCode() {
        Coordinate coordinate = this.box;
        return ((coordinate == null ? 0 : coordinate.hashCode()) * 31) + this.timestampMS;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BoxData(box=");
        sb.append(this.box);
        sb.append(", timestampMS=");
        sb.append(this.timestampMS);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.box, i);
        parcel.writeInt(this.timestampMS);
    }

    public final Coordinate getBox() {
        return this.box;
    }

    public final int getTimestampMS() {
        return this.timestampMS;
    }

    public BoxData() {
        this(null, 0);
    }

    public BoxData(Parcel parcel) {
        this(null, 0);
        this.box = (Coordinate) parcel.readParcelable(Coordinate.class.getClassLoader());
        this.timestampMS = parcel.readInt();
    }

    public BoxData(Coordinate coordinate, int i) {
        this.box = coordinate;
        this.timestampMS = i;
    }
}
