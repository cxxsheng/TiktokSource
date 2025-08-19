package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.MusicClipData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class MusicClipData implements Parcelable, Serializable {
    public static final Parcelable.Creator<MusicClipData> CREATOR = new Parcelable.Creator<MusicClipData>() { // from class: X.0SdT
        @Override // android.os.Parcelable.Creator
        public final MusicClipData[] newArray(int i) {
            return new MusicClipData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MusicClipData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MusicClipData(parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble());
        }
    };

    @SerializedName("attach")
    public double attach;

    @SerializedName("duration")
    public double duration;

    @SerializedName("repeat_count")
    public double repeatCount;

    @SerializedName("start")
    public double start;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeDouble(this.duration);
        dest.writeDouble(this.repeatCount);
        dest.writeDouble(this.start);
        dest.writeDouble(this.attach);
    }

    public final double getAttach() {
        return this.attach;
    }

    public final double getDuration() {
        return this.duration;
    }

    public final double getRepeatCount() {
        return this.repeatCount;
    }

    public final double getStart() {
        return this.start;
    }

    public MusicClipData() {
        this(0.0d, 0.0d, 0.0d, 0.0d);
    }

    public final void setAttach(double d) {
        this.attach = d;
    }

    public final void setDuration(double d) {
        this.duration = d;
    }

    public final void setRepeatCount(double d) {
        this.repeatCount = d;
    }

    public final void setStart(double d) {
        this.start = d;
    }

    public MusicClipData(double d, double d2, double d3, double d4) {
        this.duration = d;
        this.repeatCount = d2;
        this.start = d3;
        this.attach = d4;
    }
}
