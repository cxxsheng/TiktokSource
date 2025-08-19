package com.ss.android.vesdk;

import X.AbstractC1757240vih;
import X.AbstractC1762040vqR;
import X.C1759760vml;
import X.C1761810vq4;
import X.C1761820vq5;
import X.C1761830vq6;
import X.C1761840vq7;
import X.InterfaceC1756310vhC;
import X.InterfaceC1756340vhF;
import X.InterfaceC1761460vpV;
import X.InterfaceC1761590vpi;
import X.InterfaceC1761600vpj;
import X.InterfaceC699400ROt;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.Surface;
import com.ss.android.medialib.model.EnigmaResult;
import com.ss.android.medialib.presenter.IStickerRequestCallback;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.algorithm.VEFaceBeautifyDetectExtParam;
import java.util.Map;

/* loaded from: classes30.dex */
public class TECameraVideoRecorder extends AbstractC1762040vqR {
    @Override // X.AbstractC1762040vqR
    public void addSticker(Bitmap bitmap, int i, int i2) {
    }

    @Override // X.AbstractC1762040vqR
    public int animateImageToPreview(String str, String str2, boolean z) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int appendComposerNodes(String[] strArr, int i) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public void capture(int i, int i2, int i3, boolean z, boolean z2, InterfaceC1761600vpj interfaceC1761600vpj, InterfaceC1761590vpi interfaceC1761590vpi) {
    }

    @Override // X.AbstractC1762040vqR
    public void capture(int i, boolean z, boolean z2, InterfaceC1761600vpj interfaceC1761600vpj, InterfaceC1761590vpi interfaceC1761590vpi) {
    }

    @Override // X.AbstractC1762040vqR
    public void changeDuetVideo(String str, String str2) {
    }

    @Override // X.AbstractC1762040vqR
    public void changeRecordMode(VERecordMode vERecordMode) {
    }

    @Override // X.AbstractC1762040vqR
    public int changeSurface(Surface surface) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int[] checkComposerNodeExclusion(String str, String str2) {
        return new int[0];
    }

    @Override // X.AbstractC1762040vqR
    public int[] checkComposerNodeExclusion(String str, String str2, String str3) {
        return new int[0];
    }

    @Override // X.AbstractC1762040vqR
    public void clearSticker() {
    }

    @Override // X.AbstractC1762040vqR
    public int concat(String str, String str2, int i, String str3, String str4) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int concat(String str, String str2, int i, String str3, String str4, int i2) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public void deleteLastFrag() {
    }

    @Override // X.AbstractC1762040vqR
    public void disableRender(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public void enableAudio(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public void enableDuetMicRecord(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public void enableEffect(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public int enableEffectSuperResolution(boolean z, boolean z2) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public void enableFaceBeautifyDetect(int i) {
    }

    @Override // X.AbstractC1762040vqR
    public void enableFaceExtInfo(int i) {
    }

    @Override // X.AbstractC1762040vqR
    public void enableScan(boolean z, long j) {
    }

    @Override // X.AbstractC1762040vqR
    public void enableSceneRecognition(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public void enableSkeletonDetect(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public void enableSmartBeauty(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public void enableStickerRecognition(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public float[] getAECSuggestVolume() {
        return new float[0];
    }

    @Override // X.AbstractC1762040vqR
    public float getCameraFps() {
        return 0.0f;
    }

    @Override // X.AbstractC1762040vqR
    public String getComposerNodePaths() {
        return null;
    }

    @Override // X.AbstractC1762040vqR
    public float getComposerNodeValue(String str, String str2) {
        return 0.0f;
    }

    @Override // X.AbstractC1762040vqR
    public String getDuetAudioPath() {
        return null;
    }

    @Override // X.AbstractC1762040vqR
    public long getEndFrameTime() {
        return 0L;
    }

    @Override // X.AbstractC1762040vqR
    public EnigmaResult getEnigmaResult() {
        return null;
    }

    @Override // X.AbstractC1762040vqR
    public float getFilterIntensity(String str) {
        return 0.0f;
    }

    @Override // X.AbstractC1762040vqR
    public String getReactAudioPath() {
        return null;
    }

    @Override // X.AbstractC1762040vqR
    public int[] getReactRegionInRecordVideoPixel() {
        return new int[0];
    }

    @Override // X.AbstractC1762040vqR
    public int[] getReactRegionInViewPixel() {
        return new int[0];
    }

    @Override // X.AbstractC1762040vqR
    public int[] getReactionPosMarginInViewPixel() {
        return new int[0];
    }

    @Override // X.AbstractC1762040vqR
    public float getReactionWindowRotation() {
        return 0.0f;
    }

    @Override // X.AbstractC1762040vqR
    public InterfaceC699400ROt getVideoController() {
        return null;
    }

    @Override // X.AbstractC1762040vqR
    public void handleEffectAudioPlay(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public void initFaceBeautifyDetectExtParam(VEFaceBeautifyDetectExtParam vEFaceBeautifyDetectExtParam) {
    }

    @Override // X.AbstractC1762040vqR
    public void initFaceBeautyDetectExtParam(C1761810vq4 c1761810vq4) {
    }

    @Override // X.AbstractC1762040vqR
    public void initFaceDetectExtParam(C1759760vml c1759760vml) {
    }

    @Override // X.AbstractC1762040vqR
    public void initHDRNetDetectExtParam(C1761820vq5 c1761820vq5) {
    }

    @Override // X.AbstractC1762040vqR
    public void initHandDetectExtParam(C1761830vq6 c1761830vq6) {
    }

    @Override // X.AbstractC1762040vqR
    public boolean isGestureRegistered(VEGestureEvent vEGestureEvent) {
        return false;
    }

    @Override // X.AbstractC1762040vqR
    public void pauseEffectAudio(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public boolean posInReactionRegion(int i, int i2) {
        return false;
    }

    @Override // X.AbstractC1762040vqR
    public void preventTextureRender(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public boolean previewDuetVideo() {
        return false;
    }

    @Override // X.AbstractC1762040vqR
    public int processTouchEvent(float f, float f2) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public boolean processTouchEvent(VETouchPointer vETouchPointer, int i) {
        return false;
    }

    @Override // X.AbstractC1762040vqR
    public void recoverCherEffect(VECherEffectParam vECherEffectParam) {
    }

    @Override // X.AbstractC1762040vqR
    public int reloadComposerNodes(String[] strArr, int i) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int removeComposerNodes(String[] strArr, int i) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int replaceComposerNodes(String[] strArr, int i, String[] strArr2, int i2) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public float rotateReactionWindow(float f) {
        return 0.0f;
    }

    @Override // X.AbstractC1762040vqR
    public int[] scaleReactionWindow(float f) {
        return new int[0];
    }

    @Override // X.AbstractC1762040vqR
    public void sendEffectMsg(int i, long j, long j2, String str) {
    }

    @Override // X.AbstractC1762040vqR
    public int setAlgorithmPreConfig(int i, int i2) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int setBeautyFace(int i, String str) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int setBeautyFaceIntensity(float f, float f2) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int setBeautyIntensity(int i, float f) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public void setCameraFirstFrameOptimize(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public void setCaptureMirror(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public int setComposerMode(int i, int i2) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int setComposerNodes(String[] strArr, int i) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int setComposerResourcePath(String str) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public void setCustomVideoBg(String str, String str2, String str3) {
    }

    @Override // X.AbstractC1762040vqR
    public void setDLEEnable(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public void setDeviceRotation(float[] fArr) {
    }

    @Override // X.AbstractC1762040vqR
    public void setDropFrame(int i) {
    }

    @Override // X.AbstractC1762040vqR
    public void setDuetVideoCompleteCallback(Runnable runnable) {
    }

    @Override // X.AbstractC1762040vqR
    public void setEffectBgmEnable(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public int setEffectMaxMemoryCache(int i) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int setEnableAEC(boolean z, String str) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public void setEnableDuetV2(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public int setEnableLoudness(boolean z, int i) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int setFaceMakeUp(String str) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int setFaceMakeUp(String str, float f, float f2) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int setFaceReshape(String str, float f, float f2) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int setFilter(String str, float f, boolean z) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public void setFilter(String str, String str2, float f) {
    }

    @Override // X.AbstractC1762040vqR
    public int setFilterNew(String str, float f) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public void setFilterNew(String str, String str2, float f, float f2, float f3) {
    }

    @Override // X.AbstractC1762040vqR
    public int setMaleMakeupState(boolean z) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public void setPreviewDuetVideoPaused(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public void setPreviewRatio(int i, float f, VESize vESize, VESize vESize2) {
    }

    @Override // X.AbstractC1762040vqR
    public void setPreviewRotation(int i) {
    }

    @Override // X.AbstractC1762040vqR
    public void setReactPosMarginInVideoRecordPixel(int i, int i2, int i3, int i4) {
    }

    @Override // X.AbstractC1762040vqR
    public void setReactionBorderParam(int i, int i2) {
    }

    @Override // X.AbstractC1762040vqR
    public boolean setReactionMaskImagePath(String str, boolean z) {
        return false;
    }

    @Override // X.AbstractC1762040vqR
    public void setRenderCacheString(String str, String str2) {
    }

    @Override // X.AbstractC1762040vqR
    public void setRenderCacheTexture(String str, String str2) {
    }

    @Override // X.AbstractC1762040vqR
    public int setReshapeIntensity(int i, float f) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int setReshapeIntensityDict(Map<Integer, Float> map) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int setReshapeParam(String str, Map<Integer, Float> map) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int setReshapeResource(String str) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public void setScanArea(float f, float f2, float f3, float f4) {
    }

    @Override // X.AbstractC1762040vqR
    public boolean setSharedTextureStatus(boolean z) {
        return false;
    }

    @Override // X.AbstractC1762040vqR
    public int setSkinTone(String str) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int setSkinToneIntensity(float f) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public void setStickerRequestCallback(IStickerRequestCallback iStickerRequestCallback) {
    }

    @Override // X.AbstractC1762040vqR
    public void setSwapDuetRegion(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public void setSwapReactionRegion(boolean z) {
    }

    @Override // X.AbstractC1762040vqR
    public int setVEEffectParams(VEEffectParams vEEffectParams) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public void setVideoBgSpeed(double d) {
    }

    @Override // X.AbstractC1762040vqR
    public int shotScreen(int i, int i2, boolean z, VERecorder.IBitmapShotScreenCallback iBitmapShotScreenCallback, boolean z2, VERecorder.IVEFrameShotScreenCallback iVEFrameShotScreenCallback, boolean z3, boolean z4) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int shotScreen(int i, int i2, boolean z, boolean z2, VERecorder.IBitmapShotScreenCallback iBitmapShotScreenCallback) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int shotScreen(int i, int i2, boolean z, boolean z2, VERecorder.IVEFrameShotScreenCallback iVEFrameShotScreenCallback, boolean z3) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int shotScreen(VEShotScreenSettings vEShotScreenSettings) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int shotScreen(String str, int i, int i2, boolean z, boolean z2, Bitmap.CompressFormat compressFormat, InterfaceC1756310vhC interfaceC1756310vhC) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int shotScreen(String str, int i, int i2, boolean z, boolean z2, Bitmap.CompressFormat compressFormat, InterfaceC1756310vhC interfaceC1756310vhC, boolean z3) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int slamDeviceConfig(boolean z, boolean z2, boolean z3, boolean z4) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int slamGetTextBitmap(InterfaceC1756340vhF interfaceC1756340vhF) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int slamGetTextLimitCount(InterfaceC1761460vpV interfaceC1761460vpV) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int slamGetTextParagraphContent(InterfaceC1761460vpV interfaceC1761460vpV) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int slamNotifyHideKeyBoard(boolean z) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int slamProcessDoubleClickEvent(float f, float f2) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int slamProcessIngestAcc(double d, double d2, double d3, double d4) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int slamProcessIngestGra(double d, double d2, double d3, double d4) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int slamProcessIngestGyr(double d, double d2, double d3, double d4) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int slamProcessIngestOri(double[] dArr, double d) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int slamProcessPanEvent(float f, float f2, float f3, float f4, float f5) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int slamProcessRotationEvent(float f, float f2) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int slamProcessScaleEvent(float f, float f2) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int slamProcessTouchEventByType(int i, float f, float f2, int i2) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int slamSetInputText(String str, int i, int i2, String str2) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int slamSetLanguage(String str) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public void startAudioRecorder() {
    }

    @Override // X.AbstractC1762040vqR
    public void startPreview(Surface surface) {
    }

    @Override // X.AbstractC1762040vqR
    public void stopAudioRecorder() {
    }

    @Override // X.AbstractC1762040vqR
    public void stopPreview() {
    }

    @Override // X.AbstractC1762040vqR
    public int stopRecord() {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int stopRecord(boolean z) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public boolean suspendGestureRecognizer(VEGestureEvent vEGestureEvent, boolean z) {
        return false;
    }

    @Override // X.AbstractC1762040vqR
    public void updateAlgorithmRuntimeParam(int i, float f) {
    }

    @Override // X.AbstractC1762040vqR
    public int updateComposerNode(String str, String str2, float f) {
        return 0;
    }

    @Override // X.AbstractC1762040vqR
    public int[] updateReactionRegion(int i, int i2, int i3, int i4, float f) {
        return new int[0];
    }

    @Override // X.AbstractC1762040vqR
    public void updateRotation(float f, float f2, float f3) {
    }

    @Override // X.AbstractC1762040vqR
    public void useMusic(boolean z) {
    }

    public TECameraVideoRecorder(Context context, AbstractC1757240vih abstractC1757240vih, C1761840vq7 c1761840vq7) {
        super(context, abstractC1757240vih, c1761840vq7);
    }
}
