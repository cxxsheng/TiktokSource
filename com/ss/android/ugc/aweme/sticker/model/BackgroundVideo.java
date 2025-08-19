package com.ss.android.ugc.aweme.sticker.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BackgroundVideo implements Serializable, Parcelable {
    public static final Parcelable.Creator<BackgroundVideo> CREATOR = new Parcelable.Creator<BackgroundVideo>() { // from class: X.0RV3
        @Override // android.os.Parcelable.Creator
        public final BackgroundVideo[] newArray(int i) {
            return new BackgroundVideo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BackgroundVideo createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            long j = parcel.readLong();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new BackgroundVideo(string, string2, j, z, parcel.readLong(), parcel.readString());
        }
    };

    @SerializedName("audioPath")
    public final String audioPath;

    @SerializedName("endTime")
    public long endTime;

    @SerializedName("isMultiBgVideo")
    public final boolean isMultiBgVideo;

    @SerializedName("maxDuration")
    public final long maxDuration;

    @SerializedName("uid")
    public final String uid;

    @SerializedName("videoPath")
    public final String videoPath;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.videoPath);
        dest.writeString(this.audioPath);
        dest.writeLong(this.maxDuration);
        dest.writeInt(this.isMultiBgVideo ? 1 : 0);
        dest.writeLong(this.endTime);
        dest.writeString(this.uid);
    }

    public final String getAudioPath() {
        return this.audioPath;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getMaxDuration() {
        return this.maxDuration;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final boolean isMultiBgVideo() {
        return this.isMultiBgVideo;
    }

    public int hashCode() {
        return this.videoPath.hashCode();
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BackgroundVideo)) {
            return false;
        }
        BackgroundVideo backgroundVideo = (BackgroundVideo) obj;
        if (!Intrinsics.areEqual(this.videoPath, backgroundVideo.videoPath) || !Intrinsics.areEqual(this.audioPath, backgroundVideo.audioPath)) {
            return false;
        }
        return true;
    }

    public BackgroundVideo(String videoPath, String audioPath, long j, boolean z, long j2, String uid) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.videoPath = videoPath;
        this.audioPath = audioPath;
        this.maxDuration = j;
        this.isMultiBgVideo = z;
        this.endTime = j2;
        this.uid = uid;
    }
}
