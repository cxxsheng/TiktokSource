package com.ss.android.ugc.aweme.shortvideo.edit.model;

import X.C720220S6v;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.creative.CreativeSuppressCheck;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

@CreativeSuppressCheck
/* loaded from: classes10.dex */
public class EditVideoSegment implements Parcelable, Serializable {

    @DraftTransMark
    public String audioPath;
    public transient boolean isImage;
    public transient String muxPath;
    public VideoCutInfo videoCutInfo;
    public final VideoFileInfo videoFileInfo;

    @DraftTransMark
    public String videoPath;
    public static final C720220S6v Companion = new Object() { // from class: X.0S6v
    };
    public static final Parcelable.Creator<EditVideoSegment> CREATOR = new Parcelable.Creator<EditVideoSegment>() { // from class: X.0RYs
        @Override // android.os.Parcelable.Creator
        public final EditVideoSegment[] newArray(int i) {
            return new EditVideoSegment[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditVideoSegment createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new EditVideoSegment(source);
        }
    };

    public final EditVideoSegment copy() {
        return copy$default(this, null, null, null, null, 15, null);
    }

    public final EditVideoSegment copy(String videoPath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        return copy$default(this, videoPath, null, null, null, 14, null);
    }

    public final EditVideoSegment copy(String videoPath, String str) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        return copy$default(this, videoPath, str, null, null, 12, null);
    }

    public final EditVideoSegment copy(String videoPath, String str, VideoFileInfo videoFileInfo) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(videoFileInfo, "videoFileInfo");
        return copy$default(this, videoPath, str, videoFileInfo, null, 8, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getAudioPath() {
        return this.audioPath;
    }

    public final String getMuxPath() {
        return this.muxPath;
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

    public final boolean isImage() {
        return this.isImage;
    }

    public final void setAudioPath(String str) {
        this.audioPath = str;
    }

    public final void setImage(boolean z) {
        this.isImage = z;
    }

    public final void setMuxPath(String str) {
        this.muxPath = str;
    }

    public final void setVideoCutInfo(VideoCutInfo videoCutInfo) {
        this.videoCutInfo = videoCutInfo;
    }

    public final void setVideoPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoPath = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EditVideoSegment(Parcel source) {
        Intrinsics.checkNotNullParameter(source, "source");
        String string = source.readString();
        if (string != null) {
            String string2 = source.readString();
            VideoFileInfo videoFileInfo = (VideoFileInfo) source.readParcelable(VideoFileInfo.class.getClassLoader());
            if (videoFileInfo != null) {
                this(string, string2, videoFileInfo);
                this.videoCutInfo = (VideoCutInfo) source.readParcelable(VideoCutInfo.class.getClassLoader());
                this.isImage = source.readInt() == 1;
                return;
            }
            throw new IllegalArgumentException("create EditVideoSegment instance with invalid VideoFileInfo");
        }
        throw new IllegalArgumentException("create EditVideoSegment instance with invalid videoPath");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.videoPath);
        dest.writeString(this.audioPath);
        dest.writeParcelable(this.videoFileInfo, i);
        dest.writeParcelable(this.videoCutInfo, i);
        dest.writeInt(this.isImage ? 1 : 0);
    }

    public EditVideoSegment(String videoPath, String str, VideoFileInfo videoFileInfo) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(videoFileInfo, "videoFileInfo");
        this.videoPath = videoPath;
        this.audioPath = str;
        this.videoFileInfo = videoFileInfo;
    }

    public final EditVideoSegment copy(String videoPath, String str, VideoFileInfo videoFileInfo, VideoCutInfo videoCutInfo) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(videoFileInfo, "videoFileInfo");
        EditVideoSegment editVideoSegment = new EditVideoSegment(videoPath, str, videoFileInfo);
        editVideoSegment.videoCutInfo = videoCutInfo;
        return editVideoSegment;
    }

    public static /* synthetic */ EditVideoSegment copy$default(EditVideoSegment editVideoSegment, String str, String str2, VideoFileInfo videoFileInfo, VideoCutInfo videoCutInfo, int i, Object obj) {
        String str3 = str;
        VideoCutInfo videoCutInfoCopy = videoCutInfo;
        VideoFileInfo videoFileInfoCopy = videoFileInfo;
        String str4 = str2;
        if (obj == null) {
            if ((i & 1) != 0) {
                str3 = editVideoSegment.videoPath;
            }
            if ((i & 2) != 0) {
                str4 = editVideoSegment.audioPath;
            }
            if ((i & 4) != 0) {
                VideoFileInfo videoFileInfo2 = editVideoSegment.videoFileInfo;
                videoFileInfoCopy = videoFileInfo2.copy(videoFileInfo2.width, videoFileInfo2.height, videoFileInfo2.duration, videoFileInfo2.fps, videoFileInfo2.bitrate, videoFileInfo2.codecType, videoFileInfo2.keyFrameCount, videoFileInfo2.gop, videoFileInfo2.fpsFloat, videoFileInfo2.isHDR, videoFileInfo2.colorSpace, videoFileInfo2.bitDepth);
            }
            if ((i & 8) != 0) {
                VideoCutInfo videoCutInfo2 = editVideoSegment.videoCutInfo;
                if (videoCutInfo2 != null) {
                    videoCutInfoCopy = videoCutInfo2.copy(videoCutInfo2.start, videoCutInfo2.end, videoCutInfo2.speed, videoCutInfo2.rotate);
                } else {
                    videoCutInfoCopy = null;
                }
            }
            return editVideoSegment.copy(str3, str4, videoFileInfoCopy, videoCutInfoCopy);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
    }
}
