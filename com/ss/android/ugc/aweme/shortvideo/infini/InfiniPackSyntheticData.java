package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.SuppressSaveToDraft;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniPackSyntheticData implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniPackSyntheticData> CREATOR = new Parcelable.Creator<InfiniPackSyntheticData>() { // from class: X.0TQk
        @Override // android.os.Parcelable.Creator
        public final InfiniPackSyntheticData[] newArray(int i) {
            return new InfiniPackSyntheticData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniPackSyntheticData createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            int i7 = parcel.readInt();
            String string = parcel.readString();
            int i8 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            return new InfiniPackSyntheticData(i, i2, i3, i4, z, i5, i6, i7, string, i8, z2, z3, parcel.readInt(), (UploadData.Image) parcel.readSerializable(), (UploadData.Video) parcel.readSerializable(), parcel.readString());
        }
    };

    @CCG(draftName = "canvas_height", owner = "zhaoleihe")
    public int canvasHeightOnSurface;

    @CCG(draftName = "canvas_width", owner = "zhaoleihe")
    public int canvasWidthOnSurface;

    @SuppressSaveToDraft
    public CompileProbeResult compileProbeResult;

    @SuppressSaveToDraft
    public String compileType;

    @CCG(draftName = "export_size_type", owner = "zhaoleihe")
    public int exportSizeType;

    @SuppressSaveToDraft
    public boolean hasEdit;

    @SuppressSaveToDraft
    public UploadData.Image imageUploadData;

    @CCG(draftName = "is_1_to_1_mode", owner = "liuhao.65537")
    public boolean is1To1Mode;

    @CCG(draftName = "is_4_to_3_mode", owner = "liuhao.65537")
    public boolean is4To3Mode;

    @SuppressSaveToDraft
    public boolean isSyntheticHardEncode;

    @SuppressSaveToDraft
    public Integer maskLayerBottom;

    @SuppressSaveToDraft
    public Integer maskLayerTop;

    @SuppressSaveToDraft
    public Map<String, Object> metadataMap;

    @CCG(draftName = "original_map_height", owner = "zhaoleihe")
    public int originalHeightOnSurface;

    @CCG(draftName = "original_map_width", owner = "zhaoleihe")
    public int originalWidthOnSurface;

    @SuppressSaveToDraft
    @CCG(draftName = "parallel_upload_outputFile", owner = "wuwenbin.bingo")
    public String parallelUploadOutputFile;

    @SuppressSaveToDraft
    public String preNleString;

    @SuppressSaveToDraft
    public String saveLocalOutputPath;

    @SuppressSaveToDraft
    public Map<String, String> shareMsgOutputPath;

    @SuppressSaveToDraft
    public String smartCompileResult;

    @CCG(draftName = "total_play_duration", owner = "pengzipei")
    public int totalPlayDuration;

    @SuppressSaveToDraft
    public int uploadContinueResult;

    @CCG(draftName = "use_canvas_size", owner = "zhaoleihe")
    public boolean useCanvasSize;

    @SuppressSaveToDraft
    public boolean useSmartCompile;

    @CCG(draftName = "ve_color_space", owner = "cuibohan")
    public int veColorSpace;

    @SuppressSaveToDraft
    public UploadData.Video videoUploadData;

    @CCG(draftName = "water_mark_path", owner = "oujunli")
    public String watermarkPath;

    @CCG(draftName = "water_mark_height", owner = "zhangjianfeng")
    public int watermarkVideoHeight;

    @CCG(draftName = "water_mark_width", owner = "zhangjianfeng")
    public int watermarkVideoWidth;

    @Deprecated(message = "upgrade to exportSizeType")
    public static /* synthetic */ void getUseCanvasSize$annotations() {
    }

    public final InfiniPackSyntheticData copy(int i, int i2, int i3, int i4, boolean z, int i5, int i6, int i7, String str, int i8, boolean z2, boolean z3, int i9, UploadData.Image imageUploadData, UploadData.Video videoUploadData, String str2) {
        Intrinsics.checkNotNullParameter(imageUploadData, "imageUploadData");
        Intrinsics.checkNotNullParameter(videoUploadData, "videoUploadData");
        return new InfiniPackSyntheticData(i, i2, i3, i4, z, i5, i6, i7, str, i8, z2, z3, i9, imageUploadData, videoUploadData, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniPackSyntheticData)) {
            return false;
        }
        InfiniPackSyntheticData infiniPackSyntheticData = (InfiniPackSyntheticData) obj;
        return this.canvasWidthOnSurface == infiniPackSyntheticData.canvasWidthOnSurface && this.canvasHeightOnSurface == infiniPackSyntheticData.canvasHeightOnSurface && this.originalWidthOnSurface == infiniPackSyntheticData.originalWidthOnSurface && this.originalHeightOnSurface == infiniPackSyntheticData.originalHeightOnSurface && this.useCanvasSize == infiniPackSyntheticData.useCanvasSize && this.exportSizeType == infiniPackSyntheticData.exportSizeType && this.watermarkVideoWidth == infiniPackSyntheticData.watermarkVideoWidth && this.watermarkVideoHeight == infiniPackSyntheticData.watermarkVideoHeight && Intrinsics.areEqual(this.watermarkPath, infiniPackSyntheticData.watermarkPath) && this.totalPlayDuration == infiniPackSyntheticData.totalPlayDuration && this.is4To3Mode == infiniPackSyntheticData.is4To3Mode && this.is1To1Mode == infiniPackSyntheticData.is1To1Mode && this.veColorSpace == infiniPackSyntheticData.veColorSpace && Intrinsics.areEqual(this.imageUploadData, infiniPackSyntheticData.imageUploadData) && Intrinsics.areEqual(this.videoUploadData, infiniPackSyntheticData.videoUploadData) && Intrinsics.areEqual(this.preNleString, infiniPackSyntheticData.preNleString);
    }

    public int hashCode() {
        int i = ((((((((((((((this.canvasWidthOnSurface * 31) + this.canvasHeightOnSurface) * 31) + this.originalWidthOnSurface) * 31) + this.originalHeightOnSurface) * 31) + (this.useCanvasSize ? 1231 : 1237)) * 31) + this.exportSizeType) * 31) + this.watermarkVideoWidth) * 31) + this.watermarkVideoHeight) * 31;
        String str = this.watermarkPath;
        int iHashCode = (((((((((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.totalPlayDuration) * 31) + (this.is4To3Mode ? 1231 : 1237)) * 31) + (this.is1To1Mode ? 1231 : 1237)) * 31) + this.veColorSpace) * 31) + this.imageUploadData.hashCode()) * 31) + this.videoUploadData.hashCode()) * 31;
        String str2 = this.preNleString;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "InfiniPackSyntheticData(canvasWidthOnSurface=" + this.canvasWidthOnSurface + ", canvasHeightOnSurface=" + this.canvasHeightOnSurface + ", originalWidthOnSurface=" + this.originalWidthOnSurface + ", originalHeightOnSurface=" + this.originalHeightOnSurface + ", useCanvasSize=" + this.useCanvasSize + ", exportSizeType=" + this.exportSizeType + ", watermarkVideoWidth=" + this.watermarkVideoWidth + ", watermarkVideoHeight=" + this.watermarkVideoHeight + ", watermarkPath=" + this.watermarkPath + ", totalPlayDuration=" + this.totalPlayDuration + ", is4To3Mode=" + this.is4To3Mode + ", is1To1Mode=" + this.is1To1Mode + ", veColorSpace=" + this.veColorSpace + ", imageUploadData=" + this.imageUploadData + ", videoUploadData=" + this.videoUploadData + ", preNleString=" + this.preNleString + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.canvasWidthOnSurface);
        dest.writeInt(this.canvasHeightOnSurface);
        dest.writeInt(this.originalWidthOnSurface);
        dest.writeInt(this.originalHeightOnSurface);
        dest.writeInt(this.useCanvasSize ? 1 : 0);
        dest.writeInt(this.exportSizeType);
        dest.writeInt(this.watermarkVideoWidth);
        dest.writeInt(this.watermarkVideoHeight);
        dest.writeString(this.watermarkPath);
        dest.writeInt(this.totalPlayDuration);
        dest.writeInt(this.is4To3Mode ? 1 : 0);
        dest.writeInt(this.is1To1Mode ? 1 : 0);
        dest.writeInt(this.veColorSpace);
        dest.writeSerializable(this.imageUploadData);
        dest.writeSerializable(this.videoUploadData);
        dest.writeString(this.preNleString);
    }

    public final int getCanvasHeightOnSurface() {
        return this.canvasHeightOnSurface;
    }

    public final int getCanvasWidthOnSurface() {
        return this.canvasWidthOnSurface;
    }

    public final CompileProbeResult getCompileProbeResult() {
        return this.compileProbeResult;
    }

    public final String getCompileType() {
        return this.compileType;
    }

    public final int getExportSizeType() {
        return this.exportSizeType;
    }

    public final boolean getHasEdit() {
        return this.hasEdit;
    }

    public final UploadData.Image getImageUploadData() {
        return this.imageUploadData;
    }

    public final Integer getMaskLayerBottom() {
        return this.maskLayerBottom;
    }

    public final Integer getMaskLayerTop() {
        return this.maskLayerTop;
    }

    public final Map<String, Object> getMetadataMap() {
        return this.metadataMap;
    }

    public final int getOriginalHeightOnSurface() {
        return this.originalHeightOnSurface;
    }

    public final int getOriginalWidthOnSurface() {
        return this.originalWidthOnSurface;
    }

    public final String getParallelUploadOutputFile() {
        return this.parallelUploadOutputFile;
    }

    public final String getPreNleString() {
        return this.preNleString;
    }

    public final String getSaveLocalOutputPath() {
        return this.saveLocalOutputPath;
    }

    public final Map<String, String> getShareMsgOutputPath() {
        return this.shareMsgOutputPath;
    }

    public final String getSmartCompileResult() {
        return this.smartCompileResult;
    }

    public final int getTotalPlayDuration() {
        return this.totalPlayDuration;
    }

    public final int getUploadContinueResult() {
        return this.uploadContinueResult;
    }

    public final boolean getUseCanvasSize() {
        return this.useCanvasSize;
    }

    public final boolean getUseSmartCompile() {
        return this.useSmartCompile;
    }

    public final int getVeColorSpace() {
        return this.veColorSpace;
    }

    public final UploadData.Video getVideoUploadData() {
        return this.videoUploadData;
    }

    public final String getWatermarkPath() {
        return this.watermarkPath;
    }

    public final int getWatermarkVideoHeight() {
        return this.watermarkVideoHeight;
    }

    public final int getWatermarkVideoWidth() {
        return this.watermarkVideoWidth;
    }

    public final boolean is1To1Mode() {
        return this.is1To1Mode;
    }

    public final boolean is4To3Mode() {
        return this.is4To3Mode;
    }

    public final boolean isSyntheticHardEncode() {
        return this.isSyntheticHardEncode;
    }

    public final boolean getHasMaskLayer() {
        if (this.maskLayerTop != null && this.maskLayerBottom != null) {
            return true;
        }
        return false;
    }

    public final int getPreviewDrawHeight() {
        return getValidSize(this.canvasHeightOnSurface, this.originalHeightOnSurface, 1920);
    }

    public final int getPreviewDrawWidth() {
        return getValidSize(this.canvasWidthOnSurface, this.originalWidthOnSurface, 1080);
    }

    public InfiniPackSyntheticData() {
        this(1080, 1920, 1080, 1920, false, 0, 0, 0, null, 0, false, false, -1, new UploadData.Image("", "", 0, 0, -1, null, null), new UploadData.Video("", "", 0, 0, -1, null, new UploadData.Image("", "", 0, 0, -1, null, null), 0, false, 0, 0, 0, 0), null);
    }

    public final void set1To1Mode(boolean z) {
        this.is1To1Mode = z;
    }

    public final void set4To3Mode(boolean z) {
        this.is4To3Mode = z;
    }

    public final void setCanvasHeightOnSurface(int i) {
        this.canvasHeightOnSurface = i;
    }

    public final void setCanvasWidthOnSurface(int i) {
        this.canvasWidthOnSurface = i;
    }

    public final void setCompileProbeResult(CompileProbeResult compileProbeResult) {
        this.compileProbeResult = compileProbeResult;
    }

    public final void setCompileType(String str) {
        this.compileType = str;
    }

    public final void setExportSizeType(int i) {
        this.exportSizeType = i;
    }

    public final void setHasEdit(boolean z) {
        this.hasEdit = z;
    }

    public final void setMaskLayerBottom(Integer num) {
        this.maskLayerBottom = num;
    }

    public final void setMaskLayerTop(Integer num) {
        this.maskLayerTop = num;
    }

    public final void setMetadataMap(Map<String, Object> map) {
        this.metadataMap = map;
    }

    public final void setOriginalHeightOnSurface(int i) {
        this.originalHeightOnSurface = i;
    }

    public final void setOriginalWidthOnSurface(int i) {
        this.originalWidthOnSurface = i;
    }

    public final void setPreNleString(String str) {
        this.preNleString = str;
    }

    public final void setSmartCompileResult(String str) {
        this.smartCompileResult = str;
    }

    public final void setSyntheticHardEncode(boolean z) {
        this.isSyntheticHardEncode = z;
    }

    public final void setTotalPlayDuration(int i) {
        this.totalPlayDuration = i;
    }

    public final void setUploadContinueResult(int i) {
        this.uploadContinueResult = i;
    }

    public final void setUseCanvasSize(boolean z) {
        this.useCanvasSize = z;
    }

    public final void setUseSmartCompile(boolean z) {
        this.useSmartCompile = z;
    }

    public final void setVeColorSpace(int i) {
        this.veColorSpace = i;
    }

    public final void setWatermarkPath(String str) {
        this.watermarkPath = str;
    }

    public final void setWatermarkVideoHeight(int i) {
        this.watermarkVideoHeight = i;
    }

    public final void setWatermarkVideoWidth(int i) {
        this.watermarkVideoWidth = i;
    }

    public final void setImageUploadData(UploadData.Image image) {
        Intrinsics.checkNotNullParameter(image, "<set-?>");
        this.imageUploadData = image;
    }

    public final void setParallelUploadOutputFile(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.parallelUploadOutputFile = str;
    }

    public final void setSaveLocalOutputPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.saveLocalOutputPath = str;
    }

    public final void setShareMsgOutputPath(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.shareMsgOutputPath = map;
    }

    public final void setVideoUploadData(UploadData.Video video) {
        Intrinsics.checkNotNullParameter(video, "<set-?>");
        this.videoUploadData = video;
    }

    public final int getValidSize(int i, int i2, int i3) {
        int i4 = this.exportSizeType;
        if (i4 == 0) {
            if (!this.useCanvasSize) {
                i = i2;
            }
            if (i > 0) {
                return i;
            }
            return i3;
        }
        if (i4 != 1) {
            if (i4 != 2 && i4 != 3) {
                i = i3;
            } else {
                i = i2;
            }
        }
        if (i > 0) {
            return i;
        }
        return i3;
    }

    public InfiniPackSyntheticData(int i, int i2, int i3, int i4, boolean z, int i5, int i6, int i7, String str, int i8, boolean z2, boolean z3, int i9, UploadData.Image imageUploadData, UploadData.Video videoUploadData, String str2) {
        Intrinsics.checkNotNullParameter(imageUploadData, "imageUploadData");
        Intrinsics.checkNotNullParameter(videoUploadData, "videoUploadData");
        this.canvasWidthOnSurface = i;
        this.canvasHeightOnSurface = i2;
        this.originalWidthOnSurface = i3;
        this.originalHeightOnSurface = i4;
        this.useCanvasSize = z;
        this.exportSizeType = i5;
        this.watermarkVideoWidth = i6;
        this.watermarkVideoHeight = i7;
        this.watermarkPath = str;
        this.totalPlayDuration = i8;
        this.is4To3Mode = z2;
        this.is1To1Mode = z3;
        this.veColorSpace = i9;
        this.imageUploadData = imageUploadData;
        this.videoUploadData = videoUploadData;
        this.preNleString = str2;
        this.saveLocalOutputPath = "";
        this.shareMsgOutputPath = new LinkedHashMap();
        this.parallelUploadOutputFile = "";
    }
}
