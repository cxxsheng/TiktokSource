package com.ss.avframework.livestreamv2.core;

import O.O;
import X.C0OZR;
import android.content.Context;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.buffer.SurfaceTextureHelper;
import com.ss.avframework.buffer.SurfaceWithExtData;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.engine.MediaSource;
import com.ss.avframework.engine.MediaTrack;
import com.ss.avframework.engine.VsyncModule;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.livestreamv2.log.IHostInfoProvider;
import com.ss.avframework.livestreamv2.log.ILogUploader;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.livestreamv2.utils.CollectionUtils;
import com.ss.avframework.livestreamv2.utils.NumberInit;
import com.ss.avframework.mixer.Mixer;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.GLTracer;
import com.ss.avframework.opengl.RenderVideoSink;
import com.ss.avframework.player.IAVPlayer;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.Monitor;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class LiveCore implements ILiveStream, AudioDeviceModule.AudioDeviceStatusObserver {
    public static final AtomicLong sUploadLogIndex = new AtomicLong(0);
    public static final String sUploadLogUUID = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
    public ILiveCoreWarningListener mWarningListener;

    public interface ILiveCoreVideoFrameAvailableListener extends ILiveStream.ITextureFrameAvailableListener {
        void onI420FrameAvailable(ByteBuffer byteBuffer, int i, int i2, long j, Object... objArr);
    }

    public interface ILiveCoreWarningListener {
        void onWarning(int i, int i2, Exception exc);
    }

    public interface ILiveForInteractListener {
        void onInfo(int i, int i2, int i3, Object... objArr);

        void onWarning(int i, int i2, int i3, Object... objArr);
    }

    public static String getVersion() {
        return "19.3.0.6";
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public abstract void addAudioFrameAvailableListener(ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener);

    public abstract void addSurfaceAvailableListener(SurfaceWithExtData surfaceWithExtData);

    public abstract void addTextureFrameAvailableListener(ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener);

    public void audioDeviceStatus(String str) {
    }

    public abstract IAVPlayer createPlayer();

    public abstract IPushFrameAfterCapture createPushFrameAfterCapture(int i, int i2);

    public abstract RenderVideoSink createRenderVideoSink(String str, int i, int i2);

    public abstract RenderVideoSink createRenderVideoSink(String str, View view, Handler handler, boolean z);

    public abstract MediaTrack createTrack(MediaSource mediaSource, String str);

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public /* synthetic */ void enableAudioDeviceInputMonitor(boolean z, int i) {
        ILiveStream.CC.$default$enableAudioDeviceInputMonitor(this, z, i);
    }

    public void enableFpsFallback(boolean z) {
    }

    public abstract void enableVideoMixDirectDisplay(boolean z);

    public abstract AudioDeviceModule getADM();

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int getAudioBitrate() {
        return -1;
    }

    public abstract IAudioDeviceControl getAudioDeviceControl();

    public abstract View getCurrentDisplay();

    public JSONObject getDebugInfo() {
        return null;
    }

    public abstract Builder getInternalBuilder();

    public abstract ILayerControl getLayerControl();

    public abstract String getLocalRenderName();

    public abstract boolean getPreviewFitMode();

    public abstract boolean getPreviewMirror(boolean z);

    public abstract IRenderFilter getRenderFilter();

    public int getScreenAudioLevel() {
        return 0;
    }

    public abstract List<String> getUrls();

    public abstract VsyncModule getVsyncModule();

    public boolean isCameraRunning() {
        return false;
    }

    public boolean isMicRunning() {
        return false;
    }

    public boolean isPushingBlackFrame() {
        return false;
    }

    public boolean isScreenCaptureRunning() {
        return false;
    }

    public void onAudioDeviceStatus(JSONArray jSONArray) {
    }

    public abstract void onInteractEvent(int i, int i2, Object... objArr);

    public void pause(Object obj) {
    }

    public abstract void registerInteractListener(ILiveForInteractListener iLiveForInteractListener);

    public void release(Object obj) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public abstract void removeAudioFrameAvailableListener(ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener);

    public abstract void removeSurfaceAvailableListener(SurfaceWithExtData surfaceWithExtData);

    public abstract void removeTextureFrameAvailableListener(ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener);

    public void resetSdkParams() {
    }

    public void resume(Object obj) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public /* synthetic */ void setAddSeiListener(ILiveStream.ILiveStreamAddSeiListener iLiveStreamAddSeiListener) {
        ILiveStream.CC.$default$setAddSeiListener(this, iLiveStreamAddSeiListener);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int setAudioBitrate(int i) {
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int setAudioBitrateAndProfile(int i, int i2, boolean z, boolean z2) {
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public /* synthetic */ void setAudioDeviceInfoListener(ILiveStream.ILiveStreamAudioDeviceInfoListener iLiveStreamAudioDeviceInfoListener) {
        ILiveStream.CC.$default$setAudioDeviceInfoListener(this, iLiveStreamAudioDeviceInfoListener);
    }

    public void setAudioMute(boolean z, Object obj) {
    }

    public void setAudioMute(boolean z, Object obj, String str) {
    }

    public void setAudioMute(boolean z, String str) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public /* synthetic */ void setCaptureListener(ILiveStream.ILiveStreamCaptureListener iLiveStreamCaptureListener) {
        ILiveStream.CC.$default$setCaptureListener(this, iLiveStreamCaptureListener);
    }

    public abstract void setDisplay(View view);

    public abstract void setDisplay(View view, long j);

    public abstract void setDisplayArea(RectF rectF, RectF rectF2);

    public abstract void setDisplayMixBgColor(int i);

    public abstract void setDisplayPlanarRender(boolean z);

    public abstract void setPreviewFitMode(boolean z);

    public abstract void setPreviewMirror(boolean z, boolean z2);

    public void setPushStreamAfterServerMix(boolean z) {
    }

    public void setScreenInteralAudioVolume(float f) {
    }

    public void setScreenMicAudioVolume(float f) {
    }

    public void startAudioCapture(Object obj) {
    }

    public abstract int startAudioPlayer();

    public void startVideoCapture(Object obj) {
    }

    public void stopAudioCapture(Object obj) {
    }

    public abstract int stopAudioPlayer();

    public void stopVideoCapture(Object obj) {
    }

    public void switchAudioCapture(int i, Object obj) {
    }

    public void switchVideoCapture(int i, Object obj) {
    }

    public static class Builder extends LiveStreamBuilder {
        public boolean enableRtcExtraDataPeriodSend;
        public IHostInfoProvider mHostInfoProvider;
        public ILogMonitor mLogMonitor = new ILogMonitor() { // from class: com.ss.avframework.livestreamv2.core.LiveCore.Builder.1
            @Override // com.ss.avframework.livestreamv2.core.LiveCore.Builder.ILogMonitor
            public void onLogMonitor(String str, JSONObject jSONObject) {
            }
        };
        public boolean mMergeRtcExtraDataToLiveStream = false;
        public IVideoEffectProcessor mVideoEffectProcessor;

        public interface ILogMonitor {
            void onLogMonitor(String str, JSONObject jSONObject);
        }

        private void parseLocalSdkParams() {
        }

        public Builder setUsingExternAudioCaptureOnServerInteractMode(boolean z) {
            return this;
        }

        public IHostInfoProvider getHostInfoProvider() {
            return this.mHostInfoProvider;
        }

        public ILogMonitor getLogMonitor() {
            return this.mLogMonitor;
        }

        public IVideoEffectProcessor getVideoEffectProcessor() {
            return this.mVideoEffectProcessor;
        }

        public boolean isEnableRtcExtraDataPeriodSend() {
            return this.enableRtcExtraDataPeriodSend;
        }

        public boolean needMergeRtcExtraDataToLiveStream() {
            return this.mMergeRtcExtraDataToLiveStream;
        }

        public String getADMABConfig() {
            return getPushBase().admABConfig;
        }

        public JSONObject getAdmServerCfg() {
            return getPushBase().admServerConfig;
        }

        public int getAdmSubType() {
            return getPushBase().admSubType;
        }

        public boolean getEnableMutexCallbackLog() {
            return getPushBase().mutexCallbackLog;
        }

        public boolean isEnableADMRenderReadMode() {
            return getSdkSetting().admRenderMode;
        }

        public boolean isEnableADMStatsReport() {
            return getPushBase().admEnableADMStatsReport;
        }

        public boolean isEnableAecOnHeadsetMode() {
            return getPushBase().enableAecOnHeadsetMode;
        }

        public boolean isEnableAuxReport() {
            return getPushBase().admEnableAuxReport;
        }

        public boolean usingAecV2Algorithm() {
            return getSdkSetting().enableAecV2Algorithm;
        }

        public boolean usingAudioAgcOnAecV2Mode() {
            return getSdkSetting().agcEnableOnAecV2Mode;
        }

        public int usingAudioRNNoise() {
            return getSdkSetting().nsModeOnAecV2;
        }

        @Override // com.ss.avframework.livestreamv2.LiveStreamBuilder
        public LiveCore createDummy() {
            return new DummyLiveCoreImpl();
        }

        public int getAdmType() {
            getPushBase();
            if (getAudioCaptureDevice() != 5) {
                return 0;
            }
            return getPushBase().admType;
        }

        @Override // com.ss.avframework.livestreamv2.LiveStreamBuilder
        public LiveCore create() {
            parseLocalSdkParams();
            C0OZR c0ozr = getSdkSetting().switchParams;
            if (getContext() != null) {
                initLogFile(getContext());
            }
            AVLog.disableLogFile(false);
            AVLog.setLevel(c0ozr.LJII());
            Mixer.setThreadPoolMode(c0ozr.LJIIIZ());
            VideoMixer.setUsingNewMixer(c0ozr.LJIIIIZZ());
            SurfaceTextureHelper.setSyncBooleanOptimized(c0ozr.LJJIII());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sdkParams Params:");
            sb.append(getSdkParams());
            AVLog.logKibana(5, "SDK_PARAMS", StringBuilderCache.release(sb), null);
            return new LiveCoreImpl(this);
        }

        private Builder setEnableRtcExtraDataPeriodSend(boolean z) {
            this.enableRtcExtraDataPeriodSend = z;
            return this;
        }

        public Builder setHostInfoProvider(IHostInfoProvider iHostInfoProvider) {
            this.mHostInfoProvider = iHostInfoProvider;
            return this;
        }

        public void setMergeRtcExtraDataToLiveStream(boolean z) {
            this.mMergeRtcExtraDataToLiveStream = z;
        }

        public Builder setVideoEffectProcessor(IVideoEffectProcessor iVideoEffectProcessor) {
            this.mVideoEffectProcessor = iVideoEffectProcessor;
            return this;
        }

        public void enableAecOnHeadsetMode(boolean z) {
            getPushBase().enableAecOnHeadsetMode = z;
        }

        public void setUsingAecV2Algorithm(boolean z) {
            getSdkSetting().enableAecV2Algorithm = z;
        }

        @Override // com.ss.avframework.livestreamv2.LiveStreamBuilder
        public /* bridge */ /* synthetic */ LiveStreamBuilder setupSdkParams(String str) {
            setupSdkParams(str);
            return this;
        }

        public Builder setLogMonitor(ILogMonitor iLogMonitor) {
            this.mLogMonitor = iLogMonitor;
            this.mLogUploader = new ILogUploader() { // from class: com.ss.avframework.livestreamv2.core.LiveCore.Builder.2
                @Override // com.ss.avframework.livestreamv2.log.ILogUploader
                public void uploadLog(JSONObject jSONObject) throws JSONException {
                    Builder.this.fillLogParams(jSONObject);
                    Builder.this.internalLogUploader.uploadLog(jSONObject);
                    Builder.this.mLogMonitor.onLogMonitor("live_client_monitor_log", jSONObject);
                }
            };
            return this;
        }

        private void initLogFile(Context context) {
            AVLog.initLogFile(context, 10485760);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SDK version: 19.3.0.6/release, native SDK version: ");
            sb.append(MediaEngineFactory.getVersion());
            AVLog.ioi("LiveCore", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Android OS: ");
            sb2.append(Build.VERSION.SDK_INT);
            sb2.append("(");
            sb2.append(Build.VERSION.RELEASE);
            sb2.append(")");
            AVLog.ioi("LiveCore", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("DevicesName: ");
            sb3.append(Build.MODEL);
            AVLog.ioi("LiveCore", StringBuilderCache.release(sb3));
        }

        public void fillLogParams(JSONObject jSONObject) throws JSONException {
            Map<String, Object> map;
            try {
                if (!jSONObject.has("event_index")) {
                    jSONObject.put("event_index", LiveCore.sUploadLogIndex.incrementAndGet());
                    jSONObject.put("app_session_uuid", LiveCore.sUploadLogUUID);
                }
                IHostInfoProvider iHostInfoProvider = this.mHostInfoProvider;
                String strOptString = jSONObject.optString("event_key", "");
                if (iHostInfoProvider != null && !strOptString.isEmpty()) {
                    if (strOptString.equals("push_stream") && (map = iHostInfoProvider.get(IHostInfoProvider.InfoType.PERFORMANCE_PARAMS)) != null && !map.isEmpty()) {
                        CollectionUtils.merge(jSONObject, (Map<String, ?>) map);
                        if (Monitor.getCpuName() == null && map.containsKey("cpu_soc")) {
                            Monitor.cpuName = (String) map.get("cpu_soc");
                        }
                    }
                    Map<String, Object> map2 = iHostInfoProvider.get(IHostInfoProvider.InfoType.COMMON_PARAMS);
                    if (map2 != null && !map2.isEmpty()) {
                        CollectionUtils.merge(jSONObject, (Map<String, ?>) map2);
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.LiveCore$Builder", "fil1lp", "org/json/JSONException", ProfileManager.VERSION);
                AVLog.ioe("LiveCore", O.C("fill log params failed:\n", Log.getStackTraceString(e)));
            }
        }

        @Override // com.ss.avframework.livestreamv2.LiveStreamBuilder
        public Builder setupSdkParams(String str) {
            super.setupSdkParams(str);
            if (str != null && !str.isEmpty()) {
                if (getInteract().mixOnClient == null) {
                    try {
                        getInteract().mixOnClient = JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(this.mSdkParams, "PushBase"), "mixOnClient");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.LiveCore$Builder", "set3sdp", "java/lang/Exception", ProfileManager.VERSION);
                        AVLog.ioe("LiveCore", "Don't have a mixOnClient params");
                    }
                }
                GLThreadManager.enableFixTextureDrawerCrash(getSdkSetting().switchParams.LJFF());
                GLThreadManager.enableGlobalGlContextMutex(getSdkSetting().enableGlobalGlSharedContextMutex);
                GLTracer.setGlTracerMaxCount(getSdkSetting().gLTracerCount);
                if (NumberInit.isDefined(Integer.valueOf(getPushBase().liveGlVersion))) {
                    GLThreadManager.setGLVersion(getPushBase().liveGlVersion);
                }
                if (NumberInit.isDefined(Integer.valueOf(getSdkSetting().logLevel))) {
                    AVLog.setLevel(getSdkSetting().logLevel);
                }
                LiveCorePusherSetIntProp(0L, "core_json_type", getSdkSetting().switchParams.LJIIJ());
                if (getSdkSetting().switchParams.LJIIJJI() >= 0) {
                    LiveCorePusherSetIntProp(0L, "core_tls_type", getSdkSetting().switchParams.LJIIJJI());
                    return this;
                }
                LiveCorePusherSetIntProp(0L, "core_tls_type", getSdkSetting().switchParams.LJIIL() ? 1 : 0);
            }
            return this;
        }

        public void setUsingAecV2Algorithm(boolean z, int i) {
            getSdkSetting().enableAecV2Algorithm = z;
            getSdkSetting().nsModeOnAecV2 = i;
        }

        public void setAdmType(int i, JSONObject jSONObject) {
            if (i == 0 || i == 1) {
                getPushBase().admType = i;
                if (jSONObject != null && jSONObject.length() > 0) {
                    getPushBase().admServerConfig = jSONObject;
                }
            }
        }

        public void setUsingAecV2Algorithm(boolean z, int i, boolean z2) {
            getSdkSetting().enableAecV2Algorithm = z;
            getSdkSetting().nsModeOnAecV2 = i;
            getSdkSetting().agcEnableOnAecV2Mode = z2;
        }

        private void LiveCorePusherSetIntProp(long j, String str, int i) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.velivepusher.app.LiveCoreApp");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("nativeSetIntProp", Long.TYPE, String.class, Integer.TYPE), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{Long.valueOf(j), str, Integer.valueOf(i)});
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.co.LiveCore$Builder", "LiveCorePusherSetIntProp", "java/lang/Throwable", ProfileManager.VERSION);
                AVLog.ioe("LiveCore", "LiveCoreApp.nativeSetIntProp exception. ", th);
            }
        }

        public ILiveStream createLiveStream(Handler handler, Handler handler2, AudioDeviceModule audioDeviceModule, IVideoEffectProcessor iVideoEffectProcessor) {
            return super.create(handler, handler2, audioDeviceModule, iVideoEffectProcessor);
        }
    }

    public final Builder getBuilder() {
        return getInternalBuilder();
    }

    public void setWarningListener(ILiveCoreWarningListener iLiveCoreWarningListener) {
        this.mWarningListener = iLiveCoreWarningListener;
    }
}
