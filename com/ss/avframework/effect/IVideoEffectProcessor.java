package com.ss.avframework.effect;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import com.ss.avframework.buffer.RoiInfo;
import com.ss.avframework.effect.EffectWrapper;
import com.ss.avframework.engine.AudioDeviceModule;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public interface IVideoEffectProcessor {

    public interface EffectMsgListener {
        void onMessageReceived(int i, int i2, int i3, String str);
    }

    public interface ExpressionBundle {
        float getAngryScore();

        float getArousal();

        float getAttractive();

        float getBlurScore();

        float getBoyProb();

        float getEge();

        int getExpressionType();

        float getHappyScore();

        float getIllumination();

        float getLipstickProb();

        float getMaskProb();

        float getMustacheProb();

        float getQuality();

        float getRealFaceProb();

        float getSadScore();

        float getSurpriseScore();

        float getValence();

        float getWearGlassProb();

        float getWearHatProb();

        float getWearSunglassProb();
    }

    public interface ExpressionDetectListener {
        void onExpressionDetectResultCallback(ExpressionBundle[] expressionBundleArr);
    }

    public interface FaceDetectListener {
        void onFaceDetectResultCallback(int i);
    }

    public interface IEffectInfoChangeListener {
        void onEffectInfoChange(String str, String str2, int i, int i2);

        void onLicenseInfoChange(String str, int i);
    }

    public interface MicrophoneDetectListener {
        void onMicrophoneDetectResultCallback(float f);
    }

    int composerAppendNodes(String[] strArr, int i);

    int composerAppendNodesWithTags(String[] strArr, int i, String[] strArr2);

    int composerCheckNodeExclusion(String str, String str2, int[] iArr);

    int composerExclusionCompare(String str, String str2, String str3, int[] iArr);

    int composerReloadNodes(String[] strArr, int i);

    int composerReloadNodesWithTags(String[] strArr, int i, String[] strArr2);

    int composerRemoveNodes(String[] strArr, int i);

    int composerReplaceNodesWithTags(String[] strArr, int i, String[] strArr2, int i2, String[] strArr3);

    int composerSetMode(int i, int i2);

    int composerSetNodes(String[] strArr, int i);

    int composerSetNodesWithTags(String[] strArr, int i, String[] strArr2);

    int composerUpdateMultipleNodes(int i, String[] strArr, String[] strArr2, float[] fArr);

    int composerUpdateNode(String str, String str2, float f);

    void configEffect(int i, int i2, String str, String str2, boolean z, boolean z2, String str3);

    long createEffectTrack();

    int destroyEffectAudioHandler();

    int destroyEffectTrack(long j);

    boolean detectFaceFromBitMap(Bitmap bitmap);

    int effectAudioProcessData(Buffer buffer, int i, int i2, int i3, Buffer buffer2);

    int effectAudioSetPlaybackDeviceType(int i);

    void enableExpressionDetect(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6);

    int enableFindContour(boolean z, String str);

    int enableMockFace(boolean z);

    ByteBuffer getContourInfo(EffectWrapper.AlgorithmResult algorithmResult);

    String getEffectABInfo(String str);

    AudioDeviceModule.AudioRenderSink getEffectAudioRender();

    EffectImageInfo getEffectCapturedImagewithKey(String str);

    long getEffectNativeHandler();

    String getEffectVersion();

    String getEventTrackingData(int i);

    int getFaceCount();

    float getFilterIntensity(String str);

    String getFrameCostStatistics();

    void insertEffectLicense(String str);

    boolean isAudioRecognizeAvailable();

    String name();

    int notifyKeyboardHide(boolean z);

    int pauseEffect();

    int process(int i, int i2, int i3, int i4, int i5, long j, boolean z);

    int process(int i, int i2, int i3, int i4, int i5, RoiInfo roiInfo, long j, boolean z, long j2);

    void processDoubleClickEvent(float f, float f2);

    void processLongPressEvent(float f, float f2);

    void processPanEvent(float f, float f2, float f3, float f4, float f5);

    void processRotationEvent(float f, float f2);

    void processScaleEvent(float f, float f2);

    int processStrangeVoice(Buffer buffer, int i, int i2, int i3, long j);

    void processTouchDownEvent(float f, float f2, int i);

    void processTouchEvent(float f, float f2);

    void processTouchEventWithTouchType(long j, float f, float f2, float f3, float f4, int i, int i2);

    void processTouchUpEvent(float f, float f2, int i);

    int processV2(int i, int i2, int i3, int i4, int i5, RoiInfo roiInfo, long[] jArr, boolean z, long j);

    void release();

    void releaseContetDetector();

    int resetEventTrackingData(int i);

    int resetFrameCostStatistics();

    int resumeEffect();

    int sendEffectMsg(int i, int i2, int i3, String str);

    void setAlgorithmAB(boolean z);

    int setAssetManager(AssetManager assetManager);

    int setAudioEffectConfig(String str);

    int setAudioRecognizeDict(Map<String, String[]> map);

    int setBeautify(String str, float f, float f2);

    int setBeautify(String str, float f, float f2, float f3);

    void setContourInfoIndex(String str);

    int setCustomEffect(String str, String str2);

    int setCustomEffectBitmap(String str, Bitmap bitmap);

    int setCustomEffectOrientation(String str, int i);

    void setDoubleViewRect(double d, double d2, double d3, double d4);

    int setEffect(String str);

    int setEffect(String str, boolean z);

    int setEffectABInfo(JSONObject jSONObject, String str);

    void setEffectInfoChangeListener(IEffectInfoChangeListener iEffectInfoChangeListener);

    int setEffectLicense(String str);

    void setEffectLogLevel(int i);

    void setEffectMsgListener(EffectMsgListener effectMsgListener);

    int setEffectTrackOutputTexture(long j, int i, int i2, int i3);

    int setEffectTrackStickerPaths(long j, String[] strArr, int[] iArr, int i, String str);

    void setEnableAlgorithmSyncer(boolean z);

    void setEnableThreeBuffer(boolean z);

    void setExpressionDetectListener(ExpressionDetectListener expressionDetectListener);

    int setFaceAttribute(boolean z);

    void setFaceDetectListener(FaceDetectListener faceDetectListener);

    int setFilter(String str, float f);

    int setFilter(String str, float f, boolean z);

    int setFilter(String str, String str2, float f, float f2, float f3);

    int setFilter(String str, String str2, float f, float f2, float f3, boolean z);

    int setInputText(String str, int i, int i2, String str2);

    void setMicrophoneDetectListener(MicrophoneDetectListener microphoneDetectListener);

    void setMusicNodeFilePath(String str);

    void setRenderCacheInt(String str, int i);

    void setRenderCacheString(String str, String str2);

    int setReshape(String str, float f, float f2);

    int setResourceFinder(Object obj);

    int setSendContourInfoType(int i);

    int setupEffectAudioHandler();

    int startAudioRecognize(ByteBuffer byteBuffer, int i, int i2, int i3);

    int startEffectAudio();

    int startEffectTrack(long j);

    int stopEffectAudio();

    int stopEffectTrack(long j, boolean z);

    int updateEffectTrackStickerIntensity(long j, String str, String str2, float f);

    boolean valid();
}
