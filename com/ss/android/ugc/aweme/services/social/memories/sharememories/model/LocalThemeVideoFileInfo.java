package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class LocalThemeVideoFileInfo implements Serializable {

    @SerializedName("color_primary")
    public final int Color_Primary;

    @SerializedName("color_range")
    public final int Color_Range;

    @SerializedName("color_space")
    public final int Color_Space;

    @SerializedName("hdr_type")
    public final int HDRType;

    @SerializedName("bhdr")
    public final boolean bHDR;

    @SerializedName("bit_depth")
    public final int bitDepth;

    @SerializedName("bitrate")
    public final int bitrate;

    @SerializedName("codec")
    public final int codec;

    @SerializedName("duration")
    public final int duration;

    @SerializedName("file_path")
    public final String filePath;

    @SerializedName("float_fps")
    public final float floatFPS;

    @SerializedName("format_name")
    public final String formatName;

    @SerializedName("fps")
    public final int fps;

    @SerializedName("height")
    public final int height;

    @SerializedName("is_support_import")
    public final int isSupportImport;

    @SerializedName("key_frame_count")
    public final int keyFrameCount;

    @SerializedName("max_duration")
    public final int maxDuration;

    @SerializedName("rotation")
    public final int rotation;

    @SerializedName("used_materials")
    public final List<String> usedMaterials;

    @SerializedName("width")
    public final int width;

    public final LocalThemeVideoFileInfo copy(String filePath, List<String> list, int i, int i2, int i3, int i4, int i5, int i6, float f, int i7, int i8, int i9, String str, int i10, boolean z, int i11, int i12, int i13, int i14, int i15) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return new LocalThemeVideoFileInfo(filePath, list, i, i2, i3, i4, i5, i6, f, i7, i8, i9, str, i10, z, i11, i12, i13, i14, i15);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalThemeVideoFileInfo)) {
            return false;
        }
        LocalThemeVideoFileInfo localThemeVideoFileInfo = (LocalThemeVideoFileInfo) obj;
        return Intrinsics.areEqual(this.filePath, localThemeVideoFileInfo.filePath) && Intrinsics.areEqual(this.usedMaterials, localThemeVideoFileInfo.usedMaterials) && this.width == localThemeVideoFileInfo.width && this.height == localThemeVideoFileInfo.height && this.rotation == localThemeVideoFileInfo.rotation && this.duration == localThemeVideoFileInfo.duration && this.bitrate == localThemeVideoFileInfo.bitrate && this.fps == localThemeVideoFileInfo.fps && Float.compare(this.floatFPS, localThemeVideoFileInfo.floatFPS) == 0 && this.codec == localThemeVideoFileInfo.codec && this.keyFrameCount == localThemeVideoFileInfo.keyFrameCount && this.maxDuration == localThemeVideoFileInfo.maxDuration && Intrinsics.areEqual(this.formatName, localThemeVideoFileInfo.formatName) && this.bitDepth == localThemeVideoFileInfo.bitDepth && this.bHDR == localThemeVideoFileInfo.bHDR && this.HDRType == localThemeVideoFileInfo.HDRType && this.Color_Space == localThemeVideoFileInfo.Color_Space && this.Color_Primary == localThemeVideoFileInfo.Color_Primary && this.Color_Range == localThemeVideoFileInfo.Color_Range && this.isSupportImport == localThemeVideoFileInfo.isSupportImport;
    }

    public int hashCode() {
        int iHashCode = this.filePath.hashCode() * 31;
        List<String> list = this.usedMaterials;
        int iHashCode2 = (((((((((((((((((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.width) * 31) + this.height) * 31) + this.rotation) * 31) + this.duration) * 31) + this.bitrate) * 31) + this.fps) * 31) + Float.floatToIntBits(this.floatFPS)) * 31) + this.codec) * 31) + this.keyFrameCount) * 31) + this.maxDuration) * 31;
        String str = this.formatName;
        return ((((((((((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.bitDepth) * 31) + (this.bHDR ? 1231 : 1237)) * 31) + this.HDRType) * 31) + this.Color_Space) * 31) + this.Color_Primary) * 31) + this.Color_Range) * 31) + this.isSupportImport;
    }

    public String toString() {
        return "LocalThemeVideoFileInfo(filePath=" + this.filePath + ", usedMaterials=" + this.usedMaterials + ", width=" + this.width + ", height=" + this.height + ", rotation=" + this.rotation + ", duration=" + this.duration + ", bitrate=" + this.bitrate + ", fps=" + this.fps + ", floatFPS=" + this.floatFPS + ", codec=" + this.codec + ", keyFrameCount=" + this.keyFrameCount + ", maxDuration=" + this.maxDuration + ", formatName=" + this.formatName + ", bitDepth=" + this.bitDepth + ", bHDR=" + this.bHDR + ", HDRType=" + this.HDRType + ", Color_Space=" + this.Color_Space + ", Color_Primary=" + this.Color_Primary + ", Color_Range=" + this.Color_Range + ", isSupportImport=" + this.isSupportImport + ')';
    }

    public final boolean getBHDR() {
        return this.bHDR;
    }

    public final int getBitDepth() {
        return this.bitDepth;
    }

    public final int getBitrate() {
        return this.bitrate;
    }

    public final int getCodec() {
        return this.codec;
    }

    public final int getColor_Primary() {
        return this.Color_Primary;
    }

    public final int getColor_Range() {
        return this.Color_Range;
    }

    public final int getColor_Space() {
        return this.Color_Space;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final float getFloatFPS() {
        return this.floatFPS;
    }

    public final String getFormatName() {
        return this.formatName;
    }

    public final int getFps() {
        return this.fps;
    }

    public final int getHDRType() {
        return this.HDRType;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getKeyFrameCount() {
        return this.keyFrameCount;
    }

    public final int getMaxDuration() {
        return this.maxDuration;
    }

    public final int getRotation() {
        return this.rotation;
    }

    public final List<String> getUsedMaterials() {
        return this.usedMaterials;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int isSupportImport() {
        return this.isSupportImport;
    }

    public LocalThemeVideoFileInfo(String filePath, List<String> list, int i, int i2, int i3, int i4, int i5, int i6, float f, int i7, int i8, int i9, String str, int i10, boolean z, int i11, int i12, int i13, int i14, int i15) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.filePath = filePath;
        this.usedMaterials = list;
        this.width = i;
        this.height = i2;
        this.rotation = i3;
        this.duration = i4;
        this.bitrate = i5;
        this.fps = i6;
        this.floatFPS = f;
        this.codec = i7;
        this.keyFrameCount = i8;
        this.maxDuration = i9;
        this.formatName = str;
        this.bitDepth = i10;
        this.bHDR = z;
        this.HDRType = i11;
        this.Color_Space = i12;
        this.Color_Primary = i13;
        this.Color_Range = i14;
        this.isSupportImport = i15;
    }
}
