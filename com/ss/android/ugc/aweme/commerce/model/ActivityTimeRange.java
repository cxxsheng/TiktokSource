package com.ss.android.ugc.aweme.commerce.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class ActivityTimeRange implements Serializable, Parcelable {

    @SerializedName("duration")
    public Double duration;

    @SerializedName("end")
    public double end;

    @SerializedName("start")
    public double start;
    public static final Parcelable.Creator<ActivityTimeRange> CREATOR = new C445510HSg(ActivityTimeRange.class);
    public static final ProtoAdapter<ActivityTimeRange> ADAPTER = new ProtobufActivityTimeRangeV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.start);
        parcel.writeDouble(this.end);
        if (this.duration == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.duration.doubleValue());
        }
    }

    public ActivityTimeRange() {
    }

    public double getEnd() {
        return this.end;
    }

    public double getStart() {
        return this.start;
    }

    public void setEnd(double d) {
        this.end = d;
    }

    public void setStart(double d) {
        this.start = d;
    }

    public ActivityTimeRange(Parcel parcel) {
        Double dValueOf;
        this.start = parcel.readDouble();
        this.end = parcel.readDouble();
        if (parcel.readByte() == 0) {
            dValueOf = null;
        } else {
            dValueOf = Double.valueOf(parcel.readDouble());
        }
        this.duration = dValueOf;
    }
}
