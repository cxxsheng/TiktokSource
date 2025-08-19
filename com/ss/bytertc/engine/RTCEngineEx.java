package com.ss.bytertc.engine;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.data.AudioContentTypeConfig;
import com.ss.bytertc.engine.data.AudioEncodeConfig;
import com.ss.bytertc.engine.data.EngineConfig;
import com.ss.bytertc.engine.data.RTCLogConfig;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamPriority;
import com.ss.bytertc.engine.data.VideoFrameData;
import com.ss.bytertc.engine.engineimpl.RTCEngineImpl;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx;
import com.ss.bytertc.engine.loader.RTCNativeLibraryLoader;
import com.ss.bytertc.engine.utils.EngineConfigCheck;
import com.ss.bytertc.engine.utils.LogUtil;
import java.util.List;

/* loaded from: classes49.dex */
public abstract class RTCEngineEx extends RTCEngine {
    public abstract RTCRoomEx createRTCRoomEx(String str);

    public abstract int pushExternalVideoFrame(StreamIndex streamIndex, VideoFrameData videoFrameData);

    public abstract int setAudioContentType(StreamIndex streamIndex, AudioContentTypeConfig audioContentTypeConfig);

    public abstract int setAudioEncodeConfig(StreamIndex streamIndex, AudioEncodeConfig audioEncodeConfig);

    public abstract int setAudioSourceVolume(StreamIndex streamIndex, int i);

    public abstract int setCaptureVolume(int i);

    public abstract int setLocalStreamPriority(StreamIndex streamIndex, StreamPriority streamPriority);

    public abstract int setRtcVideoEventHandlerEx(IRTCEngineEventHandlerEx iRTCEngineEventHandlerEx);

    public abstract int setScreenCaptureVolume(int i);

    public abstract int setVideoCaptureConfig(StreamIndex streamIndex, com.ss.bytertc.engine.video.VideoCaptureConfig videoCaptureConfig);

    public abstract int setVideoEncoderConfig(StreamIndex streamIndex, List<VideoEncoderConfig> list);

    public abstract int setVideoSource(StreamIndex streamIndex, InternalVideoSourceConfig internalVideoSourceConfig);

    public abstract int startVideoCapture(StreamIndex streamIndex, String str);

    public abstract int stopVideoCapture(StreamIndex streamIndex);

    public static String getSDKVersion() {
        if (!RTCEngineImpl.initializeNativeLibs()) {
            return "";
        }
        return RTCEngineImpl.getSdkVersion();
    }

    public static synchronized void destroyRTCEngineEx() {
        RTCEngineImpl rTCEngineImpl = RTCEngine.mInstanceEx;
        if (rTCEngineImpl != null) {
            rTCEngineImpl.doDestroy(false);
            RTCEngine.mInstanceEx = null;
            RTCEngine.mRtcNativeLibraryLoader = null;
            RTCEngine.mRtcEglContextChecker = null;
            System.gc();
        }
    }

    public static int setLogConfig(RTCLogConfig rTCLogConfig) {
        if (!RTCEngineImpl.initializeNativeLibs()) {
            return -1;
        }
        return RTCEngineImpl.setLogConfig(rTCLogConfig);
    }

    public static void setRtcNativeLibraryLoader(RTCNativeLibraryLoader rTCNativeLibraryLoader) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set rtc native library loader");
        sb.append(rTCNativeLibraryLoader);
        LogUtil.i("RtcVideoEx", StringBuilderCache.release(sb));
        RTCEngine.setRtcNativeLibraryLoader(rTCNativeLibraryLoader);
    }

    public static synchronized RTCEngineEx createRTCEngineEx(EngineConfig engineConfig, IRTCEngineEventHandler iRTCEngineEventHandler, IRTCEngineEventHandlerEx iRTCEngineEventHandlerEx) {
        if (EngineConfigCheck.checkValid(engineConfig) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createRTCEngineEx: engine config is invalid, error code is ");
            sb.append(EngineConfigCheck.checkValid(engineConfig));
            LogUtil.e("RtcVideoEx", StringBuilderCache.release(sb));
            return null;
        }
        if (RTCEngine.mInstance != null || !RTCEngineImpl.initializeNativeLibs(engineConfig.nativeLoadPath)) {
            return null;
        }
        if (RTCEngine.mInstanceEx == null) {
            try {
                RTCEngine.mInstanceEx = new RTCEngineImpl(engineConfig, iRTCEngineEventHandler, iRTCEngineEventHandlerEx, true, false);
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.RTCEngineEx", "createRTCEngineEx", "java/lang/IllegalStateException", ProfileManager.VERSION);
                return null;
            }
        }
        return RTCEngine.mInstanceEx;
    }
}
