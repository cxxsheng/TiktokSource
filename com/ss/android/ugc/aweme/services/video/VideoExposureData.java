package com.ss.android.ugc.aweme.services.video;

import com.ss.ugc.aweme.creative.UploadSaveModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideoExposureData {
    public final String creationId;
    public final String draftPrimaryKey;
    public final String inputVideoFile;
    public final boolean isSaveLocal;
    public final String localFinalPath;
    public final String mainBusinessData;
    public final int origin;
    public final String outPutFile;
    public final String path;
    public final String shootWay;
    public final UploadSaveModel uploadSaveModel;
    public final float videoCoverStartTm;

    public final VideoExposureData copy(String path, float f, String str, String outPutFile, String inputVideoFile, String creationId, boolean z, String str2, UploadSaveModel uploadSaveModel, int i, String str3, String str4) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(outPutFile, "outPutFile");
        Intrinsics.checkNotNullParameter(inputVideoFile, "inputVideoFile");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return new VideoExposureData(path, f, str, outPutFile, inputVideoFile, creationId, z, str2, uploadSaveModel, i, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoExposureData)) {
            return false;
        }
        VideoExposureData videoExposureData = (VideoExposureData) obj;
        return Intrinsics.areEqual(this.path, videoExposureData.path) && Float.compare(this.videoCoverStartTm, videoExposureData.videoCoverStartTm) == 0 && Intrinsics.areEqual(this.mainBusinessData, videoExposureData.mainBusinessData) && Intrinsics.areEqual(this.outPutFile, videoExposureData.outPutFile) && Intrinsics.areEqual(this.inputVideoFile, videoExposureData.inputVideoFile) && Intrinsics.areEqual(this.creationId, videoExposureData.creationId) && this.isSaveLocal == videoExposureData.isSaveLocal && Intrinsics.areEqual(this.localFinalPath, videoExposureData.localFinalPath) && Intrinsics.areEqual(this.uploadSaveModel, videoExposureData.uploadSaveModel) && this.origin == videoExposureData.origin && Intrinsics.areEqual(this.draftPrimaryKey, videoExposureData.draftPrimaryKey) && Intrinsics.areEqual(this.shootWay, videoExposureData.shootWay);
    }

    public int hashCode() {
        int iHashCode = ((this.path.hashCode() * 31) + Float.floatToIntBits(this.videoCoverStartTm)) * 31;
        String str = this.mainBusinessData;
        int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.outPutFile.hashCode()) * 31) + this.inputVideoFile.hashCode()) * 31) + this.creationId.hashCode()) * 31) + (this.isSaveLocal ? 1231 : 1237)) * 31;
        String str2 = this.localFinalPath;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        UploadSaveModel uploadSaveModel = this.uploadSaveModel;
        int iHashCode4 = (((iHashCode3 + (uploadSaveModel == null ? 0 : uploadSaveModel.hashCode())) * 31) + this.origin) * 31;
        String str3 = this.draftPrimaryKey;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.shootWay;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "VideoExposureData(path=" + this.path + ", videoCoverStartTm=" + this.videoCoverStartTm + ", mainBusinessData=" + this.mainBusinessData + ", outPutFile=" + this.outPutFile + ", inputVideoFile=" + this.inputVideoFile + ", creationId=" + this.creationId + ", isSaveLocal=" + this.isSaveLocal + ", localFinalPath=" + this.localFinalPath + ", uploadSaveModel=" + this.uploadSaveModel + ", origin=" + this.origin + ", draftPrimaryKey=" + this.draftPrimaryKey + ", shootWay=" + this.shootWay + ')';
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getDraftPrimaryKey() {
        return this.draftPrimaryKey;
    }

    public final String getInputVideoFile() {
        return this.inputVideoFile;
    }

    public final String getLocalFinalPath() {
        return this.localFinalPath;
    }

    public final String getMainBusinessData() {
        return this.mainBusinessData;
    }

    public final int getOrigin() {
        return this.origin;
    }

    public final String getOutPutFile() {
        return this.outPutFile;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final UploadSaveModel getUploadSaveModel() {
        return this.uploadSaveModel;
    }

    public final float getVideoCoverStartTm() {
        return this.videoCoverStartTm;
    }

    public final boolean isSaveLocal() {
        return this.isSaveLocal;
    }

    public VideoExposureData(String path, float f, String str, String outPutFile, String inputVideoFile, String creationId, boolean z, String str2, UploadSaveModel uploadSaveModel, int i, String str3, String str4) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(outPutFile, "outPutFile");
        Intrinsics.checkNotNullParameter(inputVideoFile, "inputVideoFile");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.path = path;
        this.videoCoverStartTm = f;
        this.mainBusinessData = str;
        this.outPutFile = outPutFile;
        this.inputVideoFile = inputVideoFile;
        this.creationId = creationId;
        this.isSaveLocal = z;
        this.localFinalPath = str2;
        this.uploadSaveModel = uploadSaveModel;
        this.origin = i;
        this.draftPrimaryKey = str3;
        this.shootWay = str4;
    }
}
