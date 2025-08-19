package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C2195011Aoi;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackHighlight;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NetTrackHighlight implements Parcelable {
    public static final C2195011Aoi CREATOR = new Parcelable.Creator<NetTrackHighlight>() { // from class: X.1Aoi
        @Override // android.os.Parcelable.Creator
        public final NetTrackHighlight[] newArray(int i) {
            return new NetTrackHighlight[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NetTrackHighlight createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NetTrackHighlight(parcel);
        }
    };
    public static final NetTrackHighlight EMPTY = new NetTrackHighlight();

    @SerializedName("duration")
    public long duration;

    @SerializedName("start")
    public long start;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final long getStart() {
        return this.start;
    }

    public NetTrackHighlight() {
        this.duration = 30000L;
    }

    public final long getEnd() {
        return this.start + this.duration;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setStart(long j) {
        this.start = j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetTrackHighlight(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.start = parcel.readLong();
        this.duration = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.start);
        dest.writeLong(this.duration);
    }
}
