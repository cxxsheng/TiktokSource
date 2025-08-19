package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.BackgroundVideoData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class BackgroundVideoData implements Parcelable, Serializable {
    public static final Parcelable.Creator<BackgroundVideoData> CREATOR = new Parcelable.Creator<BackgroundVideoData>() { // from class: X.0FnE
        @Override // android.os.Parcelable.Creator
        public final BackgroundVideoData[] newArray(int i) {
            return new BackgroundVideoData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BackgroundVideoData createFromParcel(Parcel parcel) {
            Long lValueOf;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Long lValueOf2 = null;
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                lValueOf2 = Long.valueOf(parcel.readLong());
            }
            return new BackgroundVideoData(string, string2, lValueOf, numValueOf, lValueOf2, parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("audio_path")
    public String audioPath;

    @SerializedName("background_video_dir")
    public String backgroundVideoDir;

    @SerializedName("end_time")
    public Long endTime;

    @SerializedName("is_multi_bg_video")
    public Integer isMultiBgVideo;

    @SerializedName("max_duration")
    public Long maxDuration;

    @SerializedName("uid")
    public String uid;

    @SerializedName("video_path")
    public String videoPath;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.videoPath);
        dest.writeString(this.audioPath);
        Long l = this.maxDuration;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Integer num = this.isMultiBgVideo;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Long l2 = this.endTime;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        dest.writeString(this.uid);
        dest.writeString(this.backgroundVideoDir);
    }

    public final String getAudioPath() {
        return this.audioPath;
    }

    public final String getBackgroundVideoDir() {
        return this.backgroundVideoDir;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Long getMaxDuration() {
        return this.maxDuration;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final Integer isMultiBgVideo() {
        return this.isMultiBgVideo;
    }

    public BackgroundVideoData() {
        this(null, null, null, null, null, null, null);
    }

    public final void setAudioPath(String str) {
        this.audioPath = str;
    }

    public final void setBackgroundVideoDir(String str) {
        this.backgroundVideoDir = str;
    }

    public final void setEndTime(Long l) {
        this.endTime = l;
    }

    public final void setMaxDuration(Long l) {
        this.maxDuration = l;
    }

    public final void setMultiBgVideo(Integer num) {
        this.isMultiBgVideo = num;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void setVideoPath(String str) {
        this.videoPath = str;
    }

    public BackgroundVideoData(String str, String str2, Long l, Integer num, Long l2, String str3, String str4) {
        this.videoPath = str;
        this.audioPath = str2;
        this.maxDuration = l;
        this.isMultiBgVideo = num;
        this.endTime = l2;
        this.uid = str3;
        this.backgroundVideoDir = str4;
    }
}
