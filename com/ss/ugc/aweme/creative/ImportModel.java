package com.ss.ugc.aweme.creative;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoImageMixFastImportData;
import com.ss.android.ugc.aweme.staticimage.StaticImageVideoContext;
import com.ss.ugc.aweme.common.VideoCutInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ImportModel implements Serializable {

    @SerializedName("ai_cut_data")
    public ImportAICutData aiCutData;

    @SerializedName("clip_source_type")
    public int clipSourceType;

    @SerializedName("clip_support_cut")
    public boolean clipSupportCut;

    @SerializedName("enable_draft_re_sync")
    public boolean enableDraftReSync;

    @SerializedName("fast_import_resolution")
    public String fastImportResolution;

    @SerializedName("from")
    public int from;

    @SerializedName("image_beat_model")
    public ImageBeatModel imageBeatModel;

    @SerializedName("image_data")
    public ImageAlbumData imageData;

    @SerializedName("is_fast_import")
    public boolean isFastImport;

    @SerializedName("is_fast_import_for_log")
    public boolean isFastImportForLog;

    @SerializedName("is_multi_video_upload")
    public boolean isMultiVideoUpload;

    @SerializedName("is_music_clip_mode")
    public boolean isMusicClipMode;

    @SerializedName("is_stick_point_mode")
    public boolean isStickPointMode;

    @SerializedName("music_sync_mode")
    public boolean musicSyncMode;

    @SerializedName("photo_count")
    public int photoCount;

    @SerializedName("static_image_video_context")
    public StaticImageVideoContext staticImageVideoContext;

    @SerializedName("upload_image_path")
    public String uploadImagePath;

    @SerializedName("video_count")
    public int videoCount;

    @SerializedName("video_cut_info")
    public List<VideoCutInfo> videoCutInfo;

    @SerializedName("video_image_mix_fast_import_data")
    public VideoImageMixFastImportData videoImageMixFastImportData;

    public final ImportAICutData getAiCutData() {
        return this.aiCutData;
    }

    public final int getClipSourceType() {
        return this.clipSourceType;
    }

    public final boolean getClipSupportCut() {
        return this.clipSupportCut;
    }

    public final boolean getEnableDraftReSync() {
        return this.enableDraftReSync;
    }

    public final String getFastImportResolution() {
        return this.fastImportResolution;
    }

    public final int getFrom() {
        return this.from;
    }

    public final ImageBeatModel getImageBeatModel() {
        return this.imageBeatModel;
    }

    public final ImageAlbumData getImageData() {
        return this.imageData;
    }

    public final boolean getMusicSyncMode() {
        return this.musicSyncMode;
    }

    public final int getPhotoCount() {
        return this.photoCount;
    }

    public final StaticImageVideoContext getStaticImageVideoContext() {
        return this.staticImageVideoContext;
    }

    public final String getUploadImagePath() {
        return this.uploadImagePath;
    }

    public final int getVideoCount() {
        return this.videoCount;
    }

    public final List<VideoCutInfo> getVideoCutInfo() {
        return this.videoCutInfo;
    }

    public final VideoImageMixFastImportData getVideoImageMixFastImportData() {
        return this.videoImageMixFastImportData;
    }

    public final boolean isFastImport() {
        return this.isFastImport;
    }

    public final boolean isFastImportForLog() {
        return this.isFastImportForLog;
    }

    public final boolean isMultiVideoUpload() {
        return this.isMultiVideoUpload;
    }

    public final boolean isMusicClipMode() {
        return this.isMusicClipMode;
    }

    public final boolean isStickPointMode() {
        return this.isStickPointMode;
    }

    public ImportModel() {
        this(null, 0, 0, false, 0, false, null, new ArrayList(), false, false, null, null, false, null, null, -1, false, false, false, null);
    }

    public final void setAiCutData(ImportAICutData importAICutData) {
        this.aiCutData = importAICutData;
    }

    public final void setClipSourceType(int i) {
        this.clipSourceType = i;
    }

    public final void setClipSupportCut(boolean z) {
        this.clipSupportCut = z;
    }

    public final void setEnableDraftReSync(boolean z) {
        this.enableDraftReSync = z;
    }

    public final void setFastImport(boolean z) {
        this.isFastImport = z;
    }

    public final void setFastImportForLog(boolean z) {
        this.isFastImportForLog = z;
    }

    public final void setFastImportResolution(String str) {
        this.fastImportResolution = str;
    }

    public final void setFrom(int i) {
        this.from = i;
    }

    public final void setImageBeatModel(ImageBeatModel imageBeatModel) {
        this.imageBeatModel = imageBeatModel;
    }

    public final void setImageData(ImageAlbumData imageAlbumData) {
        this.imageData = imageAlbumData;
    }

    public final void setMultiVideoUpload(boolean z) {
        this.isMultiVideoUpload = z;
    }

    public final void setMusicClipMode(boolean z) {
        this.isMusicClipMode = z;
    }

    public final void setMusicSyncMode(boolean z) {
        this.musicSyncMode = z;
    }

    public final void setPhotoCount(int i) {
        this.photoCount = i;
    }

    public final void setStaticImageVideoContext(StaticImageVideoContext staticImageVideoContext) {
        this.staticImageVideoContext = staticImageVideoContext;
    }

    public final void setStickPointMode(boolean z) {
        this.isStickPointMode = z;
    }

    public final void setUploadImagePath(String str) {
        this.uploadImagePath = str;
    }

    public final void setVideoCount(int i) {
        this.videoCount = i;
    }

    public final void setVideoImageMixFastImportData(VideoImageMixFastImportData videoImageMixFastImportData) {
        this.videoImageMixFastImportData = videoImageMixFastImportData;
    }

    public final void setVideoCutInfo(List<VideoCutInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.videoCutInfo = list;
    }

    public ImportModel(ImportAICutData importAICutData, int i, int i2, boolean z, int i3, boolean z2, String str, List<VideoCutInfo> videoCutInfo, boolean z3, boolean z4, String str2, VideoImageMixFastImportData videoImageMixFastImportData, boolean z5, StaticImageVideoContext staticImageVideoContext, ImageAlbumData imageAlbumData, int i4, boolean z6, boolean z7, boolean z8, ImageBeatModel imageBeatModel) {
        Intrinsics.checkNotNullParameter(videoCutInfo, "videoCutInfo");
        this.aiCutData = importAICutData;
        this.videoCount = i;
        this.photoCount = i2;
        this.isMusicClipMode = z;
        this.clipSourceType = i3;
        this.isMultiVideoUpload = z2;
        this.uploadImagePath = str;
        this.videoCutInfo = videoCutInfo;
        this.isFastImport = z3;
        this.isFastImportForLog = z4;
        this.fastImportResolution = str2;
        this.videoImageMixFastImportData = videoImageMixFastImportData;
        this.clipSupportCut = z5;
        this.staticImageVideoContext = staticImageVideoContext;
        this.imageData = imageAlbumData;
        this.from = i4;
        this.isStickPointMode = z6;
        this.musicSyncMode = z7;
        this.enableDraftReSync = z8;
        this.imageBeatModel = imageBeatModel;
    }
}
