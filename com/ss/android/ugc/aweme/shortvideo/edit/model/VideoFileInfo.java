package com.ss.android.ugc.aweme.shortvideo.edit.model;

import X.C720230S6w;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.creative.CreativeSuppressCheck;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

@CreativeSuppressCheck
/* loaded from: classes10.dex */
public final class VideoFileInfo implements Parcelable, Serializable {
    public int bitDepth;
    public final int bitrate;
    public final int codecType;
    public int colorSpace;
    public final long duration;
    public final int fps;
    public final float fpsFloat;
    public final int gop;
    public final int height;
    public boolean isHDR;
    public final int keyFrameCount;
    public final int width;
    public static final C720230S6w Companion = new Object() { // from class: X.0S6w
    };
    public static final Parcelable.Creator<VideoFileInfo> CREATOR = new Parcelable.Creator<VideoFileInfo>() { // from class: X.0Rc0
        @Override // android.os.Parcelable.Creator
        public final VideoFileInfo[] newArray(int i) {
            return new VideoFileInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoFileInfo createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            long j = parcel.readLong();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            int i7 = parcel.readInt();
            float f = parcel.readFloat();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new VideoFileInfo(i, i2, j, i3, i4, i5, i6, i7, f, z, parcel.readInt(), parcel.readInt());
        }
    };

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height), Long.valueOf(this.duration), Integer.valueOf(this.fps), Integer.valueOf(this.bitrate), Integer.valueOf(this.codecType), Integer.valueOf(this.keyFrameCount), Integer.valueOf(this.gop), Float.valueOf(this.fpsFloat), Boolean.valueOf(this.isHDR), Integer.valueOf(this.colorSpace), Integer.valueOf(this.bitDepth)};
    }

    public final VideoFileInfo copy(int i, int i2, long j, int i3, int i4, int i5, int i6, int i7, float f, boolean z, int i8, int i9) {
        return new VideoFileInfo(i, i2, j, i3, i4, i5, i6, i7, f, z, i8, i9);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoFileInfo) {
            return CheckNpe.checkEqual(((VideoFileInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VideoFileInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeLong(this.duration);
        dest.writeInt(this.fps);
        dest.writeInt(this.bitrate);
        dest.writeInt(this.codecType);
        dest.writeInt(this.keyFrameCount);
        dest.writeInt(this.gop);
        dest.writeFloat(this.fpsFloat);
        dest.writeInt(this.isHDR ? 1 : 0);
        dest.writeInt(this.colorSpace);
        dest.writeInt(this.bitDepth);
    }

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

    public final long getDuration() {
        return this.duration;
    }

    public final int getFps() {
        return this.fps;
    }

    public final float getFpsFloat() {
        return this.fpsFloat;
    }

    public final int getGop() {
        return this.gop;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getKeyFrameCount() {
        return this.keyFrameCount;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isHDR() {
        return this.isHDR;
    }

    public VideoFileInfo(int i, int i2, long j, int i3) {
        this(i, i2, j, i3, 0, -1, -1, -1, i3, false, 0, 0);
    }

    public VideoFileInfo(int i, int i2, long j, int i3, int i4, int i5) {
        this(i, i2, j, i3, i4, i5, -1, -1, i3, false, 0, 0);
    }

    public VideoFileInfo(int i, int i2, long j, int i3, int i4, int i5, int i6, int i7, float f, boolean z, int i8, int i9) {
        this.width = i;
        this.height = i2;
        this.duration = j;
        this.fps = i3;
        this.bitrate = i4;
        this.codecType = i5;
        this.keyFrameCount = i6;
        this.gop = i7;
        this.fpsFloat = f;
        this.isHDR = z;
        this.colorSpace = i8;
        this.bitDepth = i9;
    }

    public final String getResolution() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.width);
        sb.append('*');
        sb.append(this.height);
        return StringBuilderCache.release(sb);
    }

    public final void setBitDepth(int i) {
        this.bitDepth = i;
    }

    public final void setColorSpace(int i) {
        this.colorSpace = i;
    }

    public final void setHDR(boolean z) {
        this.isHDR = z;
    }

    public VideoFileInfo(int i, int i2, long j) {
        this(i, i2, j, -100, 0, -1, -1, -1, -100, false, 0, 0);
    }

    public VideoFileInfo(int i, int i2, long j, int i3, int i4) {
        this(i, i2, j, i3, i4, -1, -1, -1, i3, false, 0, 0);
    }

    public VideoFileInfo(int i, int i2, long j, int i3, int i4, int i5, int i6) {
        this(i, i2, j, i3, i4, i5, i6, -1, i3, false, 0, 0);
    }

    public VideoFileInfo(int i, int i2, long j, int i3, int i4, int i5, int i6, int i7) {
        this(i, i2, j, i3, i4, i5, i6, i7, i3, false, 0, 0);
    }

    public VideoFileInfo(int i, int i2, long j, int i3, int i4, int i5, int i6, int i7, float f) {
        this(i, i2, j, i3, i4, i5, i6, i7, f, false, 0, 0);
    }

    public VideoFileInfo(int i, int i2, long j, int i3, int i4, int i5, int i6, int i7, float f, boolean z) {
        this(i, i2, j, i3, i4, i5, i6, i7, f, z, 0, 0);
    }

    public VideoFileInfo(int i, int i2, long j, int i3, int i4, int i5, int i6, int i7, float f, boolean z, int i8) {
        this(i, i2, j, i3, i4, i5, i6, i7, f, z, i8, 0);
    }
}
