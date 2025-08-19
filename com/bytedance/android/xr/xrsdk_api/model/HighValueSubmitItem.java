package com.bytedance.android.xr.xrsdk_api.model;

import X.C281740AuH;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.xr.xrsdk_api.model.HighValueSubmitItem;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class HighValueSubmitItem implements Parcelable {

    @SerializedName("duration")
    public long duration;

    @SerializedName("id")
    public String id;

    @SerializedName("timestamp")
    public long timestamp;

    @SerializedName("type")
    public String type;

    @SerializedName("typeblank")
    public int typeBlank;
    public static final C281740AuH Companion = new Object() { // from class: X.0AuH
    };
    public static final Parcelable.Creator<HighValueSubmitItem> CREATOR = new Parcelable.Creator<HighValueSubmitItem>() { // from class: X.0AuG
        @Override // android.os.Parcelable.Creator
        public final HighValueSubmitItem[] newArray(int i) {
            return new HighValueSubmitItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final HighValueSubmitItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HighValueSubmitItem(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readLong(), parcel.readLong());
        }
    };

    private Object[] getObjects() {
        return new Object[]{this.id, this.type, Integer.valueOf(this.typeBlank), Long.valueOf(this.duration), Long.valueOf(this.timestamp)};
    }

    public final HighValueSubmitItem copy(String id, String type, int i, long j, long j2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        return new HighValueSubmitItem(id, type, i, j, j2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HighValueSubmitItem) {
            return CheckNpe.checkEqual(((HighValueSubmitItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HighValueSubmitItem:%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.type);
        dest.writeInt(this.typeBlank);
        dest.writeLong(this.duration);
        dest.writeLong(this.timestamp);
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getId() {
        return this.id;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getType() {
        return this.type;
    }

    public final int getTypeBlank() {
        return this.typeBlank;
    }

    public HighValueSubmitItem() {
        this("", "special", 0, 0L, 0L);
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void setTypeBlank(int i) {
        this.typeBlank = i;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public HighValueSubmitItem(String id, String type, int i, long j, long j2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = id;
        this.type = type;
        this.typeBlank = i;
        this.duration = j;
        this.timestamp = j2;
    }
}
