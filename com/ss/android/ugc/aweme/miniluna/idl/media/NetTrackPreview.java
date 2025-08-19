package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C2195021Aoj;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackPreview;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NetTrackPreview implements Parcelable {
    public static final C2195021Aoj CREATOR = new Parcelable.Creator<NetTrackPreview>() { // from class: X.1Aoj
        @Override // android.os.Parcelable.Creator
        public final NetTrackPreview[] newArray(int i) {
            return new NetTrackPreview[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NetTrackPreview createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NetTrackPreview(parcel);
        }
    };
    public static final NetTrackPreview EMPTY = new NetTrackPreview();

    @SerializedName("bit_rates")
    public List<BitRateInfo> bitRates;

    @SerializedName("duration")
    public long duration;

    @SerializedName("start")
    public long start;

    @SerializedName("vid")
    public String vid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final List<BitRateInfo> getBitRates() {
        return this.bitRates;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final long getStart() {
        return this.start;
    }

    public final String getVid() {
        return this.vid;
    }

    public NetTrackPreview() {
        this.duration = 30000L;
    }

    public final long getEnd() {
        return this.start + this.duration;
    }

    public final void setBitRates(List<BitRateInfo> list) {
        this.bitRates = list;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setStart(long j) {
        this.start = j;
    }

    public final void setVid(String str) {
        this.vid = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetTrackPreview(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.start = parcel.readLong();
        this.duration = parcel.readLong();
        this.vid = parcel.readString();
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, BitRateInfo.class.getClassLoader());
        this.bitRates = arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeLong(this.start);
        parcel.writeLong(this.duration);
        parcel.writeString(this.vid);
        parcel.writeList(this.bitRates);
    }
}
