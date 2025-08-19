package com.ss.android.ugc.aweme.services.composer.editor;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.Ratio;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.ugc.aweme.canvas.CanvasBackground;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ClipComposer implements Slab, Serializable {
    public String aigcEffectId;
    public Object albumData;
    public long albumId;
    public String assetId;
    public CanvasBackground background;
    public int canvasBorderColor;
    public int canvasBorderWidth;
    public Pair<Integer, Integer> canvasSize;
    public Triple<Float, Float, Long> clipAnimationInfo;
    public Pair<Integer, Integer> clipAnimationStartEndTime;
    public Pair<Float, Float> clipCropLeftTopPoint;
    public Pair<Float, Float> clipCropRightBottomPoint;
    public Boolean enable;
    public Triple<Long, Boolean, String> endTransition;
    public boolean isFastImport;
    public boolean isHDR;
    public boolean isLivePhoto;
    public boolean isRecordMp4;
    public boolean needTranscode;
    public String originColorSpace;
    public long originFileSize;
    public String originMimeType;
    public int originOrientation;
    public Pair<Integer, Integer> pickColor;
    public Ratio ratio;
    public String renderAnimJsonParams;
    public String renderAnimPath;
    public Pair<Boolean, Boolean> renderMirror;
    public Float renderRotate;
    public Float renderScale;
    public Pair<Float, Float> renderTransform;
    public String rgbaBufferPath;
    public int startTimeInTrack;
    public boolean useTakePhotoHD;
    public String voicePath;
    public InfiniResourceMode type = InfiniResourceMode.NONE;
    public InfiniResourceFrom from = InfiniResourceFrom.NONE;
    public float scale = 1.0f;
    public int duration = 5000;
    public int endTime = 5000;
    public int originWidth = -1;
    public int originHeight = -1;
    public int originCodeId = -1;
    public int originFps = -1;
    public int originBitrate = -1;
    public int originRotation = -1;
    public String fileUrl = "";
    public int fastImportErrorCode = -1;
    public String fileUri = "";
    public int rgbaWidth = -1;
    public int rgbaHeight = -1;
    public float initVolume = 1.0f;
    public int startTime;
    public int endTimeInTrack = 5000 - this.startTime;
    public String fileAbsolutePath = "";

    public final String getAigcEffectId() {
        return this.aigcEffectId;
    }

    public final Object getAlbumData() {
        return this.albumData;
    }

    public final long getAlbumId() {
        return this.albumId;
    }

    public final String getAssetId() {
        return this.assetId;
    }

    public final CanvasBackground getBackground() {
        return this.background;
    }

    public final int getCanvasBorderColor() {
        return this.canvasBorderColor;
    }

    public final int getCanvasBorderWidth() {
        return this.canvasBorderWidth;
    }

    public final Pair<Integer, Integer> getCanvasSize() {
        return this.canvasSize;
    }

    public final Triple<Float, Float, Long> getClipAnimationInfo() {
        return this.clipAnimationInfo;
    }

    public final Pair<Integer, Integer> getClipAnimationStartEndTime() {
        return this.clipAnimationStartEndTime;
    }

    public final Pair<Float, Float> getClipCropLeftTopPoint() {
        return this.clipCropLeftTopPoint;
    }

    public final Pair<Float, Float> getClipCropRightBottomPoint() {
        return this.clipCropRightBottomPoint;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final int getEndTimeInTrack() {
        return this.endTimeInTrack;
    }

    public final Triple<Long, Boolean, String> getEndTransition() {
        return this.endTransition;
    }

    public final int getFastImportErrorCode() {
        return this.fastImportErrorCode;
    }

    public final String getFileAbsolutePath() {
        return this.fileAbsolutePath;
    }

    public final String getFileUri() {
        return this.fileUri;
    }

    public final String getFileUrl() {
        return this.fileUrl;
    }

    public final InfiniResourceFrom getFrom() {
        return this.from;
    }

    public final float getInitVolume() {
        return this.initVolume;
    }

    public final boolean getNeedTranscode() {
        return this.needTranscode;
    }

    public final int getOriginBitrate() {
        return this.originBitrate;
    }

    public final int getOriginCodeId() {
        return this.originCodeId;
    }

    public final String getOriginColorSpace() {
        return this.originColorSpace;
    }

    public final long getOriginFileSize() {
        return this.originFileSize;
    }

    public final int getOriginFps() {
        return this.originFps;
    }

    public final int getOriginHeight() {
        return this.originHeight;
    }

    public final String getOriginMimeType() {
        return this.originMimeType;
    }

    public final int getOriginOrientation() {
        return this.originOrientation;
    }

    public final int getOriginRotation() {
        return this.originRotation;
    }

    public final int getOriginWidth() {
        return this.originWidth;
    }

    public final Pair<Integer, Integer> getPickColor() {
        return this.pickColor;
    }

    public final Ratio getRatio() {
        return this.ratio;
    }

    public final String getRenderAnimJsonParams() {
        return this.renderAnimJsonParams;
    }

    public final String getRenderAnimPath() {
        return this.renderAnimPath;
    }

    public final Pair<Boolean, Boolean> getRenderMirror() {
        return this.renderMirror;
    }

    public final Float getRenderRotate() {
        return this.renderRotate;
    }

    public final Float getRenderScale() {
        return this.renderScale;
    }

    public final Pair<Float, Float> getRenderTransform() {
        return this.renderTransform;
    }

    public final String getRgbaBufferPath() {
        return this.rgbaBufferPath;
    }

    public final int getRgbaHeight() {
        return this.rgbaHeight;
    }

    public final int getRgbaWidth() {
        return this.rgbaWidth;
    }

    public final float getScale() {
        return this.scale;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final int getStartTimeInTrack() {
        return this.startTimeInTrack;
    }

    public final InfiniResourceMode getType() {
        return this.type;
    }

    public final boolean getUseTakePhotoHD() {
        return this.useTakePhotoHD;
    }

    public final String getVoicePath() {
        return this.voicePath;
    }

    public final boolean isFastImport() {
        return this.isFastImport;
    }

    public final boolean isHDR() {
        return this.isHDR;
    }

    public final boolean isLivePhoto() {
        return this.isLivePhoto;
    }

    public final boolean isRecordMp4() {
        return this.isRecordMp4;
    }

    public final void setAigcEffectId(String str) {
        this.aigcEffectId = str;
    }

    public final void setAlbumData(Object obj) {
        this.albumData = obj;
    }

    public final void setAlbumId(long j) {
        this.albumId = j;
    }

    public final void setAssetId(String str) {
        this.assetId = str;
    }

    public final void setBackground(CanvasBackground canvasBackground) {
        this.background = canvasBackground;
    }

    public final void setCanvasBorderColor(int i) {
        this.canvasBorderColor = i;
    }

    public final void setCanvasBorderWidth(int i) {
        this.canvasBorderWidth = i;
    }

    public final void setCanvasSize(Pair<Integer, Integer> pair) {
        this.canvasSize = pair;
    }

    public final void setClipAnimationInfo(Triple<Float, Float, Long> triple) {
        this.clipAnimationInfo = triple;
    }

    public final void setClipAnimationStartEndTime(Pair<Integer, Integer> pair) {
        this.clipAnimationStartEndTime = pair;
    }

    public final void setClipCropLeftTopPoint(Pair<Float, Float> pair) {
        this.clipCropLeftTopPoint = pair;
    }

    public final void setClipCropRightBottomPoint(Pair<Float, Float> pair) {
        this.clipCropRightBottomPoint = pair;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public final void setEndTime(int i) {
        this.endTime = i;
    }

    public final void setEndTimeInTrack(int i) {
        this.endTimeInTrack = i;
    }

    public final void setEndTransition(Triple<Long, Boolean, String> triple) {
        this.endTransition = triple;
    }

    public final void setFastImport(boolean z) {
        this.isFastImport = z;
    }

    public final void setFastImportErrorCode(int i) {
        this.fastImportErrorCode = i;
    }

    public final void setHDR(boolean z) {
        this.isHDR = z;
    }

    public final void setInitVolume(float f) {
        this.initVolume = f;
    }

    public final void setLivePhoto(boolean z) {
        this.isLivePhoto = z;
    }

    public final void setNeedTranscode(boolean z) {
        this.needTranscode = z;
    }

    public final void setOriginBitrate(int i) {
        this.originBitrate = i;
    }

    public final void setOriginCodeId(int i) {
        this.originCodeId = i;
    }

    public final void setOriginColorSpace(String str) {
        this.originColorSpace = str;
    }

    public final void setOriginFileSize(long j) {
        this.originFileSize = j;
    }

    public final void setOriginFps(int i) {
        this.originFps = i;
    }

    public final void setOriginHeight(int i) {
        this.originHeight = i;
    }

    public final void setOriginMimeType(String str) {
        this.originMimeType = str;
    }

    public final void setOriginOrientation(int i) {
        this.originOrientation = i;
    }

    public final void setOriginRotation(int i) {
        this.originRotation = i;
    }

    public final void setOriginWidth(int i) {
        this.originWidth = i;
    }

    public final void setPickColor(Pair<Integer, Integer> pair) {
        this.pickColor = pair;
    }

    public final void setRatio(Ratio ratio) {
        this.ratio = ratio;
    }

    public final void setRecordMp4(boolean z) {
        this.isRecordMp4 = z;
    }

    public final void setRenderAnimJsonParams(String str) {
        this.renderAnimJsonParams = str;
    }

    public final void setRenderAnimPath(String str) {
        this.renderAnimPath = str;
    }

    public final void setRenderMirror(Pair<Boolean, Boolean> pair) {
        this.renderMirror = pair;
    }

    public final void setRenderRotate(Float f) {
        this.renderRotate = f;
    }

    public final void setRenderScale(Float f) {
        this.renderScale = f;
    }

    public final void setRenderTransform(Pair<Float, Float> pair) {
        this.renderTransform = pair;
    }

    public final void setRgbaBufferPath(String str) {
        this.rgbaBufferPath = str;
    }

    public final void setRgbaHeight(int i) {
        this.rgbaHeight = i;
    }

    public final void setRgbaWidth(int i) {
        this.rgbaWidth = i;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setStartTime(int i) {
        this.startTime = i;
    }

    public final void setStartTimeInTrack(int i) {
        this.startTimeInTrack = i;
    }

    public final void setUseTakePhotoHD(boolean z) {
        this.useTakePhotoHD = z;
    }

    public final void setVoicePath(String str) {
        this.voicePath = str;
    }

    public final void setFileAbsolutePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fileAbsolutePath = str;
    }

    public final void setFileUri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fileUri = str;
    }

    public final void setFileUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fileUrl = str;
    }

    public final void setFrom(InfiniResourceFrom infiniResourceFrom) {
        Intrinsics.checkNotNullParameter(infiniResourceFrom, "<set-?>");
        this.from = infiniResourceFrom;
    }

    public final void setType(InfiniResourceMode infiniResourceMode) {
        Intrinsics.checkNotNullParameter(infiniResourceMode, "<set-?>");
        this.type = infiniResourceMode;
    }
}
