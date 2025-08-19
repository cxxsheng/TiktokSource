package com.ss.avframework.livestreamv2.filter;

import android.graphics.Bitmap;
import android.os.Handler;
import com.ss.avframework.effect.EffectImageInfo;
import com.ss.avframework.effect.IAudioStrangeVoice;
import com.ss.avframework.effect.IExternalEffectProcessor;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.AudioFrameAvailableSink;
import java.nio.ByteBuffer;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public interface IFilterManager {

    /* renamed from: com.ss.avframework.livestreamv2.filter.IFilterManager$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$setVideoAnalysisObserver(IFilterManager iFilterManager, VideoAnalysisCallback videoAnalysisCallback) {
        }

        public static void $default$setVideoAnalysisSitiCycle(IFilterManager iFilterManager, int i) {
        }

        public static void $default$setVideoAnalysisSitiMaxFrameArea(IFilterManager iFilterManager, int i) {
        }
    }

    public interface ContourDataCallBack {
        void onReceivedLocalData(FindContourInfo findContourInfo);

        void onReceivedRemoteData(FindContourInfo findContourInfo);
    }

    public interface EffectMsgListener extends IVideoEffectProcessor.EffectMsgListener {
    }

    public interface ErrorListener {
        void onError(int i, String str);
    }

    public interface ExpressionDetectListener extends IVideoEffectProcessor.ExpressionDetectListener {
    }

    public interface FaceDetectListener extends IVideoEffectProcessor.FaceDetectListener {
    }

    public interface FindContourListener {
        void onSendFindContourSei(ByteBuffer byteBuffer, long j, int i);
    }

    public interface ISharedNativeObject {
        long getNativeObject();
    }

    public interface MicrophoneDetectListener extends IVideoEffectProcessor.MicrophoneDetectListener {
    }

    public interface SEIPayloadListener {
        void onSEIPayload(ByteBuffer byteBuffer);
    }

    void SetAudioFrameAvailableSink(Handler handler, AudioFrameAvailableSink audioFrameAvailableSink, boolean z);

    int composerAppendNodes(String[] strArr, int i);

    int composerAppendNodesWithTags(String[] strArr, int i, String[] strArr2);

    int composerAppendNodesWithTags(String[] strArr, int i, String[] strArr2, boolean z, boolean z2, boolean z3, boolean z4);

    int composerAppendNodesWithTags(String[] strArr, int i, String[] strArr2, boolean z, boolean z2, boolean z3, boolean z4, float f, float f2);

    int composerCheckNodeExclusion(String str, String str2, int[] iArr);

    int composerExclusionCompare(String str, String str2, String str3, int[] iArr);

    int composerReloadNodes(String[] strArr, int i);

    int composerReloadNodesWithTags(String[] strArr, int i, String[] strArr2);

    int composerRemoveNodes(String[] strArr, int i);

    int composerReplaceNodesWithTags(String[] strArr, int i, String[] strArr2, int i2, String[] strArr3);

    int composerSetMode(int i, int i2);

    int composerSetNodes(String[] strArr, int i);

    int composerSetNodesWithTags(String[] strArr, int i, String[] strArr2);

    int composerSetNodesWithTags(String[] strArr, int i, String[] strArr2, boolean z, boolean z2, boolean z3, boolean z4);

    int composerUpdateMultipleNodes(int i, String[] strArr, String[] strArr2, float[] fArr);

    int composerUpdateNode(String str, String str2, float f);

    IAudioStrangeVoice createAudioStrangeVoice(AudioDeviceModule.AudioRenderSink audioRenderSink, int i, int i2);

    IEffectTrack createEffectTrack();

    ISharedNativeObject createSharedNativeObject(int i);

    void destroyAudioGraphStickerContext();

    boolean detectFaceFromBitMap(Bitmap bitmap);

    void enable(boolean z);

    void enableExpressionDetect(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6);

    int enableFindContour(boolean z, String str);

    int enableMockFace(boolean z);

    void forceOutput2DTex(boolean z);

    String getABDefaultInfoFromEffect(String str);

    BmfFilterManager getBmfFilterManager();

    ContourDataCallBack getContourDataCallBack();

    long getEffectAudioQuirk();

    float getEffectAudioVolume();

    EffectImageInfo getEffectCapturedImagewithKey(String str);

    long getEffectNativeHandler();

    String getEffectVersion();

    String getEventTrackingData(int i);

    int getFaceCount();

    float getFilterIntensity(String str);

    String getFrameCostStatistics();

    String getVersion();

    IVideoEffectProcessor getVideoEffectProcessor();

    boolean isEnable();

    boolean isEnableFindContour();

    boolean isValid();

    String name();

    int notifyKeyboardHide(boolean z);

    int pauseEffect();

    void processDoubleClickEvent(float f, float f2);

    void processLongPressEvent(float f, float f2);

    void processPanEvent(float f, float f2, float f3, float f4, float f5);

    void processRotationEvent(float f, float f2);

    void processScaleEvent(float f, float f2);

    void processTouchDownEvent(float f, float f2, int i);

    void processTouchEvent(float f, float f2);

    void processTouchEventWithTouchType(long j, float f, float f2, float f3, float f4, int i, int i2);

    void processTouchUpEvent(float f, float f2, int i);

    void releaseContetDetector();

    void releaseSharedNativeObject(int i);

    void removeEffectTrack(IEffectTrack iEffectTrack);

    int resetEventTrackingData(int i);

    int resetFrameCostStatistics();

    int resumeEffect();

    int sendEffectMsg(int i, int i2, int i3, String str);

    void setABInfoToEffect(JSONObject jSONObject, String str);

    int setAudioRecognizeDict(Map<String, String[]> map);

    int setBeautify(String str, float f, float f2);

    int setBeautify(String str, float f, float f2, float f3);

    void setContourDataCallBack(ContourDataCallBack contourDataCallBack);

    void setContourDataSendInterval(int i);

    void setContourInfoIndex(String str);

    int setCustomEffect(String str, String str2);

    int setCustomEffectOrientation(String str, int i);

    int setCustomEffectWithUri(String str, String str2, int i, int i2);

    void setDoubleViewRect(double d, double d2, double d3, double d4);

    int setEffect(String str);

    int setEffect(String str, boolean z);

    void setEffectAudioQuirk(long j);

    void setEffectAudioVolume(float f);

    void setEffectInfoChangeListener(IVideoEffectProcessor.IEffectInfoChangeListener iEffectInfoChangeListener);

    void setEffectMsgListener(EffectMsgListener effectMsgListener);

    void setErrorListener(ErrorListener errorListener);

    void setExpressionDetectListener(ExpressionDetectListener expressionDetectListener);

    int setFaceAttribute(boolean z);

    void setFaceDetectListener(FaceDetectListener faceDetectListener);

    int setFilter(String str, float f);

    int setFilter(String str, float f, boolean z);

    int setFilter(String str, String str2, float f, float f2, float f3);

    int setFilter(String str, String str2, float f, float f2, float f3, boolean z);

    void setFindContourListener(FindContourListener findContourListener);

    void setIProcessorForFilterManager(IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager);

    int setInputText(String str, int i, int i2, String str2);

    void setLicenseToEffect(String str);

    void setLicenseToEffect(String str, boolean z);

    void setMicrophoneDetectListener(MicrophoneDetectListener microphoneDetectListener);

    void setMusicNodeFilePath(String str);

    void setRenderCacheInt(String str, int i);

    void setRenderCacheString(String str, String str2);

    void setRenderSinkOnlyMixWithRTC(boolean z);

    int setReshape(String str, float f, float f2);

    void setSEIPayloadListener(SEIPayloadListener sEIPayloadListener);

    void setSendContourInfoType(int i);

    void setVideoAnalysisObserver(VideoAnalysisCallback videoAnalysisCallback);

    void setVideoAnalysisSitiCycle(int i);

    void setVideoAnalysisSitiMaxFrameArea(int i);

    void setupAudioGraphStickerContext(boolean z, boolean z2, boolean z3);

    void setupAudioGraphStickerContext(boolean z, boolean z2, boolean z3, boolean z4);

    void setupAudioGraphStickerContext(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2);

    int startAudioRecognize();

    int startEffectAudio();

    int stopAudioRecognize();

    int stopEffectAudio();

    void updateAudioGraphStickerContext(boolean z, boolean z2, boolean z3, boolean z4);

    void updateAudioGraphStickerContext(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2);

    void updateEffAudioTimestampMs(long j);
}
