package com.ss.avframework.livestreamv2;

import android.graphics.Bitmap;
import android.media.AudioManager;
import android.os.Bundle;
import com.ss.avframework.capture.audio.AudioRecordThread;
import com.ss.avframework.engine.SITICalculator;
import com.ss.avframework.livestreamv2.capture.IExternalCameraControl;
import com.ss.avframework.livestreamv2.control.IVideoCapturerControl;
import com.ss.avframework.livestreamv2.core.audiorecord.IAudioRecordManager;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.ss.avframework.livestreamv2.filter.VideoCatcher;
import com.ss.avframework.livestreamv2.recorder.IRecorderManager;
import com.ss.avframework.utils.TEBundle;
import com.ss.optimizer.live.sdk.dns.IDns;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.microedition.khronos.egl.EGLContext;

/* loaded from: classes8.dex */
public interface ILiveStream {

    /* renamed from: com.ss.avframework.livestreamv2.ILiveStream$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$enableAudioDeviceInputMonitor(ILiveStream iLiveStream, boolean z, int i) {
        }

        public static void $default$setAddSeiListener(ILiveStream iLiveStream, ILiveStreamAddSeiListener iLiveStreamAddSeiListener) {
        }

        public static void $default$setAudioDeviceInfoListener(ILiveStream iLiveStream, ILiveStreamAudioDeviceInfoListener iLiveStreamAudioDeviceInfoListener) {
        }

        public static void $default$setCaptureListener(ILiveStream iLiveStream, ILiveStreamCaptureListener iLiveStreamCaptureListener) {
        }
    }

    public enum AudioInterruptMode {
        AUDIO_INTERRUPT_MODE_SDK_CONTROLLED,
        AUDIO_INTERRUPT_MODE_USER_CONTROLLED
    }

    public interface CameraResolutionListener {
        void onSupportCaptureResolution(int i, int i2, List<CameraResolutionSize> list);
    }

    public interface CaptureAdaptedSizeChangedCallback {
        void onCapAdaptedSizeChanged(int i, int i2);
    }

    public interface CatchMediaDataCallback {

        /* renamed from: com.ss.avframework.livestreamv2.ILiveStream$CatchMediaDataCallback$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$onCompleteOnce(CatchMediaDataCallback catchMediaDataCallback, String str, long j, long j2, int i, int i2, int i3) {
            }
        }

        void onComplete();

        void onCompleteOnce(String str, long j, long j2, int i, int i2, int i3);

        void onError(int i, String str);
    }

    public interface CatchPicCallback extends CatchMediaDataCallback {
        void onCatchedPic(boolean z, VideoCatcher videoCatcher);
    }

    public interface CatchVideoCallback extends CatchMediaDataCallback {
    }

    public interface IAudioDecodedDataListener {
        void onAudioDecodedDataAvailable(ByteBuffer byteBuffer, int i, int i2, int i3, long j);
    }

    public interface IAudioFrameAvailableListener {
        void onAudioFrameAvailable(Buffer buffer, int i, int i2, int i3, long j);
    }

    public interface ILiveStreamAddSeiListener {

        /* renamed from: com.ss.avframework.livestreamv2.ILiveStream$ILiveStreamAddSeiListener$-CC, reason: invalid class name */
        /* loaded from: classes51.dex */
        public final /* synthetic */ class CC {
            public static void $default$onAddSei(ILiveStreamAddSeiListener iLiveStreamAddSeiListener, int i, int i2, long j, String str, Object obj, int i3, boolean z, boolean z2, int i4) {
            }

            public static void $default$onAddSei(ILiveStreamAddSeiListener iLiveStreamAddSeiListener, long j, long j2, boolean z, String str) {
            }

            public static void $default$onAddSei(ILiveStreamAddSeiListener iLiveStreamAddSeiListener, long j, long j2, boolean z, ByteBuffer byteBuffer) {
            }
        }

        void onAddSei(int i, int i2, long j, String str, Object obj, int i3, boolean z, boolean z2, int i4);

        void onAddSei(long j, long j2, boolean z, String str);

        void onAddSei(long j, long j2, boolean z, ByteBuffer byteBuffer);
    }

    public interface ILiveStreamAudioDeviceInfoListener {

        /* renamed from: com.ss.avframework.livestreamv2.ILiveStream$ILiveStreamAudioDeviceInfoListener$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$onInfo(ILiveStreamAudioDeviceInfoListener iLiveStreamAudioDeviceInfoListener, int i, boolean z, int i2, int i3) {
            }
        }

        void onInfo(int i, boolean z, int i2, int i3);
    }

    public interface ILiveStreamCaptureListener {

        /* renamed from: com.ss.avframework.livestreamv2.ILiveStream$ILiveStreamCaptureListener$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$onAudioCaptureChanged(ILiveStreamCaptureListener iLiveStreamCaptureListener, ArrayList arrayList) {
            }

            public static void $default$onVideoCaptureChanged(ILiveStreamCaptureListener iLiveStreamCaptureListener, ArrayList arrayList) {
            }
        }

        void onAudioCaptureChanged(ArrayList<Bundle> arrayList);

        void onVideoCaptureChanged(ArrayList<Bundle> arrayList);
    }

    public interface ILiveStreamDataListener {
        void onData(int i, int i2, int i3);
    }

    public interface ILiveStreamErrorListener {
        void onError(int i, int i2, Exception exc);
    }

    public interface ILiveStreamInfoListener {

        /* renamed from: com.ss.avframework.livestreamv2.ILiveStream$ILiveStreamInfoListener$-CC, reason: invalid class name */
        /* loaded from: classes52.dex */
        public final /* synthetic */ class CC {
            public static void $default$onInfo(ILiveStreamInfoListener iLiveStreamInfoListener, int i, int i2, String str) {
            }
        }

        void onInfo(int i, int i2, int i3);

        void onInfo(int i, int i2, String str);
    }

    public interface ISdkParamsUpdateCallback {
        void onSdkParamsUpdate(SdkParamsUpdateStatus sdkParamsUpdateStatus);
    }

    public interface ITextureFrameAvailableListener {
        void onTextureFrameAvailable(EGLContext eGLContext, int i, boolean z, int i2, int i3, long j, float[] fArr, Object... objArr);
    }

    public enum SdkParamsUpdateStatus {
        SUCCESS,
        INVALID_PARAMS,
        PARAMETER_OUT_OF_RANGE,
        PARAMETER_MERGE_FAILURE,
        NO_PERMISSION
    }

    void adaptedVideoResolution(int i, int i2);

    void adaptedVideoResolution(int i, int i2, int i3);

    void addAudioFrameAvailableListener(IAudioFrameAvailableListener iAudioFrameAvailableListener);

    void addCaptureAdaptedSizeChangedCallback(CaptureAdaptedSizeChangedCallback captureAdaptedSizeChangedCallback);

    int addSeiField(String str, Object obj, int i);

    int addSeiField(String str, Object obj, int i, boolean z, boolean z2);

    int addSeiField(String str, Object obj, int i, boolean z, boolean z2, int i2);

    void addUserMetaData(String str, String str2, int i);

    boolean audioMute();

    void catchMediaData(Bundle bundle, CatchMediaDataCallback catchMediaDataCallback);

    void catchMediaData(Bundle bundle, CatchPicCallback catchPicCallback);

    void catchVideo(Bundle bundle, CatchVideoCallback catchVideoCallback);

    IInputAudioStream createInputAudioStream();

    IInputAudioStream createInputAudioStream(String str);

    IInputVideoStream createInputVideoStream();

    IInputVideoStream createInputVideoStream(String str);

    void enableAudioDeviceInputMonitor(boolean z, int i);

    void enableMirror(boolean z, boolean z2);

    void enableMixer(boolean z, boolean z2);

    void enableScreenAudioCaptureEchoCancellation(boolean z);

    void enableScreenAudioCaptureStereo(boolean z);

    boolean getAdaptedVideoResolution(int[] iArr);

    int getAudioBitrate();

    long getAudioEncodeTimeStamp(long j);

    IAudioFilterManager getAudioFilterMgr();

    IAudioRecordManager getAudioRecorderMgr();

    IExternalCameraControl getExternalCameraController();

    boolean getLiveStreamInfo(LiveStreamReport liveStreamReport);

    LiveStreamOption getOption();

    IInputAudioStream getOriginInputAudioStream();

    IInputVideoStream getOriginInputVideoStream();

    IPreMixControl getPreMixControl();

    IRecorderManager getRecorderMgr();

    SITICalculator getSITICalculator();

    double getStaticsInfoWithKey(String str);

    long getTimestampForKey(int i);

    int getVideoCaptureDevice();

    IVideoCapturerControl getVideoCapturerControl();

    IFilterManager getVideoFilterMgr();

    boolean isEnableMixer(boolean z);

    boolean isMirror(boolean z);

    boolean isStreaming();

    void pause();

    int pushAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j);

    int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j);

    int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j, Bundle bundle);

    int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j, Bundle bundle, Map<String, Object> map);

    int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j);

    int pushVideoFrame(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2, int i3, long j);

    void registerAudioRecordingCallback(Executor executor, AudioManager.AudioRecordingCallback audioRecordingCallback);

    void registerCameraResolutionListener(CameraResolutionListener cameraResolutionListener);

    void registerScreenAudioPlayBack(AudioRecordThread.IAudioRecordThreadObserver iAudioRecordThreadObserver, int i);

    void release();

    void removeAudioFrameAvailableListener(IAudioFrameAvailableListener iAudioFrameAvailableListener);

    void removeCaptureAdaptedSizeChangedCallback(CaptureAdaptedSizeChangedCallback captureAdaptedSizeChangedCallback);

    void requestKeyFrame();

    void resume();

    void sendSdkControlMsg(String str);

    void setAddSeiListener(ILiveStreamAddSeiListener iLiveStreamAddSeiListener);

    int setAudioBitrate(int i);

    int setAudioBitrateAndProfile(int i, int i2, boolean z, boolean z2);

    void setAudioDecodedDataListener(IAudioDecodedDataListener iAudioDecodedDataListener);

    void setAudioDeviceInfoListener(ILiveStreamAudioDeviceInfoListener iLiveStreamAudioDeviceInfoListener);

    void setAudioFrameAvailableListener(IAudioFrameAvailableListener iAudioFrameAvailableListener);

    void setAudioInterruptMode(AudioInterruptMode audioInterruptMode);

    void setAudioMute(boolean z);

    void setAudioScenario(int i);

    void setBackGroundPhotoPath(Bitmap bitmap);

    void setBackGroundPhotoPath(String str);

    void setCaptureListener(ILiveStreamCaptureListener iLiveStreamCaptureListener);

    void setDataListener(ILiveStreamDataListener iLiveStreamDataListener);

    void setDns(IDns iDns);

    void setEnableServerMix(boolean z);

    void setErrorListener(ILiveStreamErrorListener iLiveStreamErrorListener);

    void setInfoListener(ILiveStreamInfoListener iLiveStreamInfoListener);

    void setLowPowerLevel(int i);

    void setOption(LiveStreamOption liveStreamOption);

    void setOriginAudioTrack(String str);

    void setOriginVideoTrack(String str);

    void setPublishMixBgColor(int i);

    void setPublishPlanarRender(boolean z);

    void setRadioModeBgBitmap(Bitmap bitmap);

    void setSeiCurrentShiftDiffTime(long j);

    void setShouldAutoReconnect(boolean z);

    void setTextureFrameAvailableListener(ITextureFrameAvailableListener iTextureFrameAvailableListener);

    void start(String str);

    void start(List<String> list);

    void startAudioCapture();

    void startVideoCapture();

    void stop();

    void stopAudioCapture();

    void stopVideoCapture();

    void switchAudioCapture(int i);

    void switchAudioMode(int i);

    void switchVideoCapture(int i);

    void unRegisterAudioRecordingCallback(AudioManager.AudioRecordingCallback audioRecordingCallback);

    void unregisterScreenAudioPlayBack();

    void updateLiveResolutionStats(int i, int i2, int i3, int i4, int i5, int i6);

    void updateRtcResolutionStats(int i, int i2, int i3, int i4, int i5);

    void updateSdkParams(TEBundle tEBundle);

    void updateSdkParams(String str);

    void updateSdkParams(String str, ISdkParamsUpdateCallback iSdkParamsUpdateCallback);
}
