package com.ss.android.ugc.aweme.album.importpipeline.tasks.image;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class LivePhotoSeparate implements Serializable {

    @SerializedName("image_path")
    public final String imagePath;

    @SerializedName("image_resolution")
    public final String imageResolution;

    @SerializedName("video_path")
    public final String videoPath;

    @SerializedName("video_resolution")
    public final String videoResolution;

    public final Object[] LIZ() {
        return new Object[]{this.imagePath, this.imageResolution, this.videoPath, this.videoResolution};
    }

    public final LivePhotoSeparate copy(String imagePath, String imageResolution, String videoPath, String videoResolution) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(imageResolution, "imageResolution");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(videoResolution, "videoResolution");
        return new LivePhotoSeparate(imagePath, imageResolution, videoPath, videoResolution);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LivePhotoSeparate) {
            return CheckNpe.checkEqual(((LivePhotoSeparate) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LivePhotoSeparate:%s,%s,%s,%s", LIZ());
    }

    public final String getImagePath() {
        return this.imagePath;
    }

    public final String getImageResolution() {
        return this.imageResolution;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final String getVideoResolution() {
        return this.videoResolution;
    }

    public LivePhotoSeparate(String imagePath, String imageResolution, String videoPath, String videoResolution) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(imageResolution, "imageResolution");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(videoResolution, "videoResolution");
        this.imagePath = imagePath;
        this.imageResolution = imageResolution;
        this.videoPath = videoPath;
        this.videoResolution = videoResolution;
    }
}
