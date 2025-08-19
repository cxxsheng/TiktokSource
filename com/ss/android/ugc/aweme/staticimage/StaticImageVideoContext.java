package com.ss.android.ugc.aweme.staticimage;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use canvas for image")
/* loaded from: classes11.dex */
public final class StaticImageVideoContext implements Serializable {
    public final int duration;
    public final int imageHeight;

    @DraftTransMark(absolute2Relative = true, relative2Absolute = true)
    public String imagePath;
    public final int imageWidth;
    public final boolean isFromAvatarChanging;
    public final boolean isFromBackgroundChanging;
    public final boolean isFromShoot;

    @DraftTransMark
    public String uploadFrameImagePath;

    public final StaticImageVideoContext copy(String imagePath, boolean z, int i, boolean z2, boolean z3, int i2, int i3, String str) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        return new StaticImageVideoContext(imagePath, z, i, z2, z3, i2, i3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StaticImageVideoContext)) {
            return false;
        }
        StaticImageVideoContext staticImageVideoContext = (StaticImageVideoContext) obj;
        return Intrinsics.areEqual(this.imagePath, staticImageVideoContext.imagePath) && this.isFromShoot == staticImageVideoContext.isFromShoot && this.duration == staticImageVideoContext.duration && this.isFromAvatarChanging == staticImageVideoContext.isFromAvatarChanging && this.isFromBackgroundChanging == staticImageVideoContext.isFromBackgroundChanging && this.imageWidth == staticImageVideoContext.imageWidth && this.imageHeight == staticImageVideoContext.imageHeight && Intrinsics.areEqual(this.uploadFrameImagePath, staticImageVideoContext.uploadFrameImagePath);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.imagePath.hashCode() * 31) + (this.isFromShoot ? 1231 : 1237)) * 31) + this.duration) * 31) + (this.isFromAvatarChanging ? 1231 : 1237)) * 31) + (this.isFromBackgroundChanging ? 1231 : 1237)) * 31) + this.imageWidth) * 31) + this.imageHeight) * 31;
        String str = this.uploadFrameImagePath;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StaticImageVideoContext(imagePath=");
        sb.append(this.imagePath);
        sb.append(", isFromShoot=");
        sb.append(this.isFromShoot);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", isFromAvatarChanging=");
        sb.append(this.isFromAvatarChanging);
        sb.append(", isFromBackgroundChanging=");
        sb.append(this.isFromBackgroundChanging);
        sb.append(", imageWidth=");
        sb.append(this.imageWidth);
        sb.append(", imageHeight=");
        sb.append(this.imageHeight);
        sb.append(", uploadFrameImagePath=");
        sb.append(this.uploadFrameImagePath);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getDuration() {
        return this.duration;
    }

    public final int getImageHeight() {
        return this.imageHeight;
    }

    public final String getImagePath() {
        return this.imagePath;
    }

    public final int getImageWidth() {
        return this.imageWidth;
    }

    public final String getUploadFrameImagePath() {
        return this.uploadFrameImagePath;
    }

    public final boolean isFromAvatarChanging() {
        return this.isFromAvatarChanging;
    }

    public final boolean isFromBackgroundChanging() {
        return this.isFromBackgroundChanging;
    }

    public final boolean isFromShoot() {
        return this.isFromShoot;
    }

    public final void setUploadFrameImagePath(String str) {
        this.uploadFrameImagePath = str;
    }

    public final void setImagePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imagePath = str;
    }

    public StaticImageVideoContext(String imagePath, boolean z, int i, boolean z2, boolean z3, int i2, int i3, String str) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        this.imagePath = imagePath;
        this.isFromShoot = z;
        this.duration = i;
        this.isFromAvatarChanging = z2;
        this.isFromBackgroundChanging = z3;
        this.imageWidth = i2;
        this.imageHeight = i3;
        this.uploadFrameImagePath = str;
    }
}
