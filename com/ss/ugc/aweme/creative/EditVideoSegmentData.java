package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.ugc.aweme.common.VideoCutInfo;
import com.ss.ugc.aweme.creative.EditVideoSegmentData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class EditVideoSegmentData implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditVideoSegmentData> CREATOR = new Parcelable.Creator<EditVideoSegmentData>() { // from class: X.0TSi
        @Override // android.os.Parcelable.Creator
        public final EditVideoSegmentData[] newArray(int i) {
            return new EditVideoSegmentData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditVideoSegmentData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EditVideoSegmentData(parcel.readString(), parcel.readString(), (VideoCutInfo) parcel.readParcelable(EditVideoSegmentData.class.getClassLoader()), (VideoFileInfo) parcel.readParcelable(EditVideoSegmentData.class.getClassLoader()));
        }
    };

    @SerializedName("audio_path")
    public String audioPath;

    @SerializedName("video_cut_info")
    public VideoCutInfo videoCutInfo;

    @SerializedName("video_file_info")
    public VideoFileInfo videoFileInfo;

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
        dest.writeParcelable(this.videoCutInfo, i);
        dest.writeParcelable(this.videoFileInfo, i);
    }

    public final String getAudioPath() {
        return this.audioPath;
    }

    public final VideoCutInfo getVideoCutInfo() {
        return this.videoCutInfo;
    }

    public final VideoFileInfo getVideoFileInfo() {
        return this.videoFileInfo;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public EditVideoSegmentData() {
        this("", "", null, null);
    }

    public final void setVideoCutInfo(VideoCutInfo videoCutInfo) {
        this.videoCutInfo = videoCutInfo;
    }

    public final void setVideoFileInfo(VideoFileInfo videoFileInfo) {
        this.videoFileInfo = videoFileInfo;
    }

    public final void setAudioPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.audioPath = str;
    }

    public final void setVideoPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoPath = str;
    }

    public EditVideoSegmentData(String videoPath, String audioPath, VideoCutInfo videoCutInfo, VideoFileInfo videoFileInfo) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        this.videoPath = videoPath;
        this.audioPath = audioPath;
        this.videoCutInfo = videoCutInfo;
        this.videoFileInfo = videoFileInfo;
    }
}
