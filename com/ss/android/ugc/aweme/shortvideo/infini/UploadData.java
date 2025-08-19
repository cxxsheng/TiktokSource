package com.ss.android.ugc.aweme.shortvideo.infini;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class UploadData implements Serializable {
    public volatile int height;
    public volatile String outputPath;
    public volatile int rotation;
    public volatile long size;
    public volatile int width;

    public static final class Image extends UploadData {
        public volatile String colorSpace;
        public volatile String mimeType;
        public volatile String uploadTosKey;

        public final String getColorSpace() {
            return this.colorSpace;
        }

        public final String getMimeType() {
            return this.mimeType;
        }

        public final String getUploadTosKey() {
            return this.uploadTosKey;
        }

        public Image() {
            this("", "", 0, 0, -1, null, null);
        }

        public final void setColorSpace(String str) {
            this.colorSpace = str;
        }

        public final void setMimeType(String str) {
            this.mimeType = str;
        }

        public final void setUploadTosKey(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.uploadTosKey = str;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Image(String outputPath, String uploadTosKey, int i, int i2, int i3, String str, String str2) {
            super(outputPath, i, i2, i3, 0L, null);
            Intrinsics.checkNotNullParameter(outputPath, "outputPath");
            Intrinsics.checkNotNullParameter(uploadTosKey, "uploadTosKey");
            this.uploadTosKey = uploadTosKey;
            this.mimeType = str;
            this.colorSpace = str2;
        }
    }

    public static final class Video extends UploadData {
        public int bitDepth;
        public int bitrate;
        public int codecType;
        public int colorSpace;
        public volatile Integer duration;
        public int fps;
        public boolean isHDR;
        public volatile Image lowVersionData;
        public volatile String videoId;

        public final int getBitDepth() {
            return this.bitDepth;
        }

        public final int getBitrate() {
            return this.bitrate;
        }

        public final int getCodecType() {
            return this.codecType;
        }

        public final int getColorSpace() {
            return this.colorSpace;
        }

        public final Integer getDuration() {
            return this.duration;
        }

        public final int getFps() {
            return this.fps;
        }

        public final Image getLowVersionData() {
            return this.lowVersionData;
        }

        public final String getVideoId() {
            return this.videoId;
        }

        public final boolean isHDR() {
            return this.isHDR;
        }

        public Video() {
            this("", "", 0, 0, -1, null, new Image("", "", 0, 0, -1, null, null), 0, false, 0, 0, 0, 0);
        }

        public final void setBitDepth(int i) {
            this.bitDepth = i;
        }

        public final void setBitrate(int i) {
            this.bitrate = i;
        }

        public final void setCodecType(int i) {
            this.codecType = i;
        }

        public final void setColorSpace(int i) {
            this.colorSpace = i;
        }

        public final void setDuration(Integer num) {
            this.duration = num;
        }

        public final void setFps(int i) {
            this.fps = i;
        }

        public final void setHDR(boolean z) {
            this.isHDR = z;
        }

        public final void setLowVersionData(Image image) {
            Intrinsics.checkNotNullParameter(image, "<set-?>");
            this.lowVersionData = image;
        }

        public final void setVideoId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.videoId = str;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Video(String outputPath, String videoId, int i, int i2, int i3, Integer num, Image lowVersionData, int i4, boolean z, int i5, int i6, int i7, int i8) {
            super(outputPath, i, i2, i3, 0L, null);
            Intrinsics.checkNotNullParameter(outputPath, "outputPath");
            Intrinsics.checkNotNullParameter(videoId, "videoId");
            Intrinsics.checkNotNullParameter(lowVersionData, "lowVersionData");
            this.videoId = videoId;
            this.duration = num;
            this.lowVersionData = lowVersionData;
            this.bitrate = i4;
            this.isHDR = z;
            this.bitDepth = i5;
            this.colorSpace = i6;
            this.fps = i7;
            this.codecType = i8;
        }
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getOutputPath() {
        return this.outputPath;
    }

    public final int getRotation() {
        return this.rotation;
    }

    public final long getSize() {
        return this.size;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setRotation(int i) {
        this.rotation = i;
    }

    public final void setSize(long j) {
        this.size = j;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setOutputPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.outputPath = str;
    }

    public UploadData(String str, int i, int i2, int i3, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this.outputPath = str;
        this.width = i;
        this.height = i2;
        this.rotation = i3;
        this.size = j;
    }
}
