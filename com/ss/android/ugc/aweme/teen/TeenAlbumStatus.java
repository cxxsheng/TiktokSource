package com.ss.android.ugc.aweme.teen;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAlbumStatus implements Serializable, Parcelable {
    public static final Parcelable.Creator<TeenAlbumStatus> CREATOR = new C445510HSg(TeenAlbumStatus.class);

    @SerializedName("current_episode")
    public Integer currentEpisode;

    @SerializedName("play_times")
    public final Long playTimes;

    @SerializedName("record_episode")
    public Integer recordEpisode;

    @SerializedName("progress")
    public Long recordProgress;

    @SerializedName("total_episodes")
    public Integer totalEpisode;

    public final TeenAlbumStatus copy(Integer num, Integer num2, Integer num3, Long l, Long l2) {
        return new TeenAlbumStatus(num, num2, num3, l, l2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenAlbumStatus)) {
            return false;
        }
        TeenAlbumStatus teenAlbumStatus = (TeenAlbumStatus) obj;
        return Intrinsics.areEqual(this.currentEpisode, teenAlbumStatus.currentEpisode) && Intrinsics.areEqual(this.recordEpisode, teenAlbumStatus.recordEpisode) && Intrinsics.areEqual(this.totalEpisode, teenAlbumStatus.totalEpisode) && Intrinsics.areEqual(this.recordProgress, teenAlbumStatus.recordProgress) && Intrinsics.areEqual(this.playTimes, teenAlbumStatus.playTimes);
    }

    public int hashCode() {
        Integer num = this.currentEpisode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.recordEpisode;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.totalEpisode;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l = this.recordProgress;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.playTimes;
        return iHashCode4 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenAlbumStatus(currentEpisode=");
        sb.append(this.currentEpisode);
        sb.append(", recordEpisode=");
        sb.append(this.recordEpisode);
        sb.append(", totalEpisode=");
        sb.append(this.totalEpisode);
        sb.append(", recordProgress=");
        sb.append(this.recordProgress);
        sb.append(", playTimes=");
        sb.append(this.playTimes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.currentEpisode == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.currentEpisode.intValue());
        }
        if (this.recordEpisode == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.recordEpisode.intValue());
        }
        if (this.totalEpisode == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.totalEpisode.intValue());
        }
        if (this.recordProgress == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.recordProgress.longValue());
        }
        if (this.playTimes == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.playTimes.longValue());
        }
    }

    public final Integer getCurrentEpisode() {
        return this.currentEpisode;
    }

    public final Long getPlayTimes() {
        return this.playTimes;
    }

    public final Integer getRecordEpisode() {
        return this.recordEpisode;
    }

    public final Long getRecordProgress() {
        return this.recordProgress;
    }

    public final Integer getTotalEpisode() {
        return this.totalEpisode;
    }

    public TeenAlbumStatus() {
        this(0, 0, 0, 0L, 0L);
    }

    public final void setCurrentEpisode(Integer num) {
        this.currentEpisode = num;
    }

    public final void setRecordEpisode(Integer num) {
        this.recordEpisode = num;
    }

    public final void setRecordProgress(Long l) {
        this.recordProgress = l;
    }

    public final void setTotalEpisode(Integer num) {
        this.totalEpisode = num;
    }

    public TeenAlbumStatus(Parcel parcel) {
        this(0, 0, 0, 0L, 0L);
        if (parcel.readByte() == 0) {
            this.currentEpisode = null;
        } else {
            this.currentEpisode = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.recordEpisode = null;
        } else {
            this.recordEpisode = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.totalEpisode = null;
        } else {
            this.totalEpisode = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.recordProgress = null;
        } else {
            this.recordProgress = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.playTimes = null;
        } else {
            this.playTimes = Long.valueOf(parcel.readLong());
        }
    }

    public TeenAlbumStatus(Integer num, Integer num2, Integer num3, Long l, Long l2) {
        this.currentEpisode = num;
        this.recordEpisode = num2;
        this.totalEpisode = num3;
        this.recordProgress = l;
        this.playTimes = l2;
    }
}
