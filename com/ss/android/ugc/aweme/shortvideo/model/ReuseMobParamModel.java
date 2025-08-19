package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ReuseMobParamModel implements Parcelable, Serializable {

    @SerializedName("download_effect_duration")
    public long downloadEffectDuration;

    @SerializedName("download_music_duration")
    public long downloadMusicDuration;

    @SerializedName("effect_status")
    public int effectStatus;

    @SerializedName("fetch_algorithm_duration")
    public long fetchAlgorithmDuration;

    @SerializedName("is_effect_ready")
    public boolean isEffectReady;

    @SerializedName("music_status")
    public int musicStatus;

    @SerializedName("start_preload_time")
    public long startPreloadTime;

    @SerializedName("stay_time")
    public long stayTime;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<ReuseMobParamModel> CREATOR = new Creator();

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.stayTime);
        dest.writeInt(this.isEffectReady ? 1 : 0);
        dest.writeInt(this.effectStatus);
        dest.writeInt(this.musicStatus);
        dest.writeLong(this.startPreloadTime);
        dest.writeLong(this.fetchAlgorithmDuration);
        dest.writeLong(this.downloadEffectDuration);
        dest.writeLong(this.downloadMusicDuration);
    }

    public final long getDownloadEffectDuration() {
        return this.downloadEffectDuration;
    }

    public final long getDownloadMusicDuration() {
        return this.downloadMusicDuration;
    }

    public final int getEffectStatus() {
        return this.effectStatus;
    }

    public final long getFetchAlgorithmDuration() {
        return this.fetchAlgorithmDuration;
    }

    public final int getMusicStatus() {
        return this.musicStatus;
    }

    public final long getStartPreloadTime() {
        return this.startPreloadTime;
    }

    public final long getStayTime() {
        return this.stayTime;
    }

    public final boolean isEffectReady() {
        return this.isEffectReady;
    }

    public final int getEffectReadyStatus() {
        if (this.isEffectReady) {
            return 1;
        }
        return -1;
    }

    public ReuseMobParamModel() {
        this(-1L, false, 0, 0, 0L, 0L, 0L, 0L);
    }

    public final boolean isPresetResourceSuccess() {
        if (this.musicStatus != -1 && this.effectStatus != -1) {
            return true;
        }
        return false;
    }

    public static final class Creator implements Parcelable.Creator<ReuseMobParamModel> {
        @Override // android.os.Parcelable.Creator
        public final ReuseMobParamModel[] newArray(int i) {
            return new ReuseMobParamModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ReuseMobParamModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new ReuseMobParamModel(j, z, parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong());
        }
    }

    public final void setDownloadEffectDuration(long j) {
        this.downloadEffectDuration = j;
    }

    public final void setDownloadMusicDuration(long j) {
        this.downloadMusicDuration = j;
    }

    public final void setEffectReady(boolean z) {
        this.isEffectReady = z;
    }

    public final void setEffectStatus(int i) {
        this.effectStatus = i;
    }

    public final void setFetchAlgorithmDuration(long j) {
        this.fetchAlgorithmDuration = j;
    }

    public final void setMusicStatus(int i) {
        this.musicStatus = i;
    }

    public final void setStartPreloadTime(long j) {
        this.startPreloadTime = j;
    }

    public final void setStayTime(long j) {
        this.stayTime = j;
    }

    public ReuseMobParamModel(long j, boolean z, int i, int i2, long j2, long j3, long j4, long j5) {
        this.stayTime = j;
        this.isEffectReady = z;
        this.effectStatus = i;
        this.musicStatus = i2;
        this.startPreloadTime = j2;
        this.fetchAlgorithmDuration = j3;
        this.downloadEffectDuration = j4;
        this.downloadMusicDuration = j5;
    }
}
