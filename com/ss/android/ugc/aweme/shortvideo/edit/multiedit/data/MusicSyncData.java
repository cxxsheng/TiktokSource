package com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MusicSyncData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MusicSyncData implements Serializable, Parcelable {
    public static final Parcelable.Creator<MusicSyncData> CREATOR = new Parcelable.Creator<MusicSyncData>() { // from class: X.0S72
        @Override // android.os.Parcelable.Creator
        public final MusicSyncData[] newArray(int i) {
            return new MusicSyncData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MusicSyncData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MusicSyncData(parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readInt());
        }
    };

    @SerializedName("music_sync_video_duration")
    public long videoDuration;

    @SerializedName("music_sync_end")
    public long videoEnd;

    @SerializedName("music_sync_start")
    public long videoStart;

    @SerializedName("music_sync_zoom_effect")
    public int zoomEffect;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.videoStart), Long.valueOf(this.videoEnd), Long.valueOf(this.videoDuration), Integer.valueOf(this.zoomEffect)};
    }

    public final MusicSyncData copy(long j, long j2, long j3, int i) {
        return new MusicSyncData(j, j2, j3, i);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MusicSyncData) {
            return CheckNpe.checkEqual(((MusicSyncData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MusicSyncData:%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.videoStart);
        dest.writeLong(this.videoEnd);
        dest.writeLong(this.videoDuration);
        dest.writeInt(this.zoomEffect);
    }

    public final long getVideoDuration() {
        return this.videoDuration;
    }

    public final long getVideoEnd() {
        return this.videoEnd;
    }

    public final long getVideoStart() {
        return this.videoStart;
    }

    public final int getZoomEffect() {
        return this.zoomEffect;
    }

    public MusicSyncData() {
        this(0L, 0L, 0L, 0);
    }

    public final void setVideoDuration(long j) {
        this.videoDuration = j;
    }

    public final void setVideoEnd(long j) {
        this.videoEnd = j;
    }

    public final void setVideoStart(long j) {
        this.videoStart = j;
    }

    public final void setZoomEffect(int i) {
        this.zoomEffect = i;
    }

    public MusicSyncData(long j, long j2, long j3, int i) {
        this.videoStart = j;
        this.videoEnd = j2;
        this.videoDuration = j3;
        this.zoomEffect = i;
    }
}
