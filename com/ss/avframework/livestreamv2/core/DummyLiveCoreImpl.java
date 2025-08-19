package com.ss.avframework.livestreamv2.core;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import com.ss.avframework.buffer.SurfaceWithExtData;
import com.ss.avframework.capture.audio.AudioRecordThread;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.MediaSource;
import com.ss.avframework.engine.MediaTrack;
import com.ss.avframework.engine.SITICalculator;
import com.ss.avframework.engine.VsyncModule;
import com.ss.avframework.livestreamv2.IInputAudioStream;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.IPreMixControl;
import com.ss.avframework.livestreamv2.LiveStreamOption;
import com.ss.avframework.livestreamv2.LiveStreamReport;
import com.ss.avframework.livestreamv2.audioeffect.DummyAudioFilterManager;
import com.ss.avframework.livestreamv2.capture.IExternalCameraControl;
import com.ss.avframework.livestreamv2.control.IVideoCapturerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.core.audiorecord.IAudioRecordManager;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.ss.avframework.livestreamv2.recorder.IRecorderManager;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.opengl.RenderVideoSink;
import com.ss.avframework.player.IAVPlayer;
import com.ss.avframework.utils.TEBundle;
import com.ss.optimizer.live.sdk.dns.IDns;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.microedition.khronos.egl.EGLContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class DummyLiveCoreImpl extends LiveCore implements AudioDeviceModule.Observer, ILiveStream.ITextureFrameAvailableListener, ILiveStream.IAudioFrameAvailableListener {
    public final Lazy mDummyAudioFilterManager$delegate = LazyKt__LazyKt.lazyOf(new DummyAudioFilterManager());

    private final IAudioFilterManager getMDummyAudioFilterManager() {
        return (IAudioFilterManager) this.mDummyAudioFilterManager$delegate.getValue();
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void adaptedVideoResolution(int i, int i2) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void adaptedVideoResolution(int i, int i2, int i3) {
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public void addAudioFrameAvailableListener(ILiveStream.IAudioFrameAvailableListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void addCaptureAdaptedSizeChangedCallback(ILiveStream.CaptureAdaptedSizeChangedCallback captureAdaptedSizeChangedCallback) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int addSeiField(String key, Object value, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int addSeiField(String key, Object value, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int addSeiField(String key, Object value, int i, boolean z, boolean z2, int i2) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void addSurfaceAvailableListener(SurfaceWithExtData surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void addTextureFrameAvailableListener(ILiveStream.ITextureFrameAvailableListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void addUserMetaData(String key, String value, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean audioMute() {
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void catchMediaData(Bundle param, ILiveStream.CatchMediaDataCallback callback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void catchMediaData(Bundle param, ILiveStream.CatchPicCallback callback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void catchVideo(Bundle param, ILiveStream.CatchVideoCallback callback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputAudioStream createInputAudioStream() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputAudioStream createInputAudioStream(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputVideoStream createInputVideoStream() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputVideoStream createInputVideoStream(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public IAVPlayer createPlayer() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public IPushFrameAfterCapture createPushFrameAfterCapture(int i, int i2) {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public RenderVideoSink createRenderVideoSink(String name, int i, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public RenderVideoSink createRenderVideoSink(String name, View view, Handler handler, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(handler, "handler");
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public MediaTrack createTrack(MediaSource source, String name) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(name, "name");
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void enableMirror(boolean z, boolean z2) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void enableMixer(boolean z, boolean z2) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void enableScreenAudioCaptureEchoCancellation(boolean z) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void enableScreenAudioCaptureStereo(boolean z) {
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void enableVideoMixDirectDisplay(boolean z) {
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public AudioDeviceModule getADM() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean getAdaptedVideoResolution(int[] size) {
        Intrinsics.checkNotNullParameter(size, "size");
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public IAudioDeviceControl getAudioDeviceControl() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public long getAudioEncodeTimeStamp(long j) {
        return 0L;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IAudioRecordManager getAudioRecorderMgr() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public View getCurrentDisplay() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IExternalCameraControl getExternalCameraController() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public LiveCore.Builder getInternalBuilder() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public ILayerControl getLayerControl() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean getLiveStreamInfo(LiveStreamReport report) {
        Intrinsics.checkNotNullParameter(report, "report");
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public String getLocalRenderName() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public LiveStreamOption getOption() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputAudioStream getOriginInputAudioStream() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputVideoStream getOriginInputVideoStream() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IPreMixControl getPreMixControl() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public boolean getPreviewFitMode() {
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public boolean getPreviewMirror(boolean z) {
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IRecorderManager getRecorderMgr() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public IRenderFilter getRenderFilter() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public SITICalculator getSITICalculator() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public double getStaticsInfoWithKey(String str) {
        return -1.0d;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public long getTimestampForKey(int i) {
        return 0L;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int getVideoCaptureDevice() {
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IVideoCapturerControl getVideoCapturerControl() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IFilterManager getVideoFilterMgr() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public VsyncModule getVsyncModule() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean isEnableMixer(boolean z) {
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean isMirror(boolean z) {
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean isStreaming() {
        return false;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule.Observer
    public void onADMInfo(int i, int i2, long j) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.IAudioFrameAvailableListener
    public void onAudioFrameAvailable(Buffer buffer, int i, int i2, int i3, long j) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void onInteractEvent(int i, int i2, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.ITextureFrameAvailableListener
    public void onTextureFrameAvailable(EGLContext eglContext11, int i, boolean z, int i2, int i3, long j, float[] texMatrix, Object... extraDatas) {
        Intrinsics.checkNotNullParameter(eglContext11, "eglContext11");
        Intrinsics.checkNotNullParameter(texMatrix, "texMatrix");
        Intrinsics.checkNotNullParameter(extraDatas, "extraDatas");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void pause() {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushAudioFrame(ByteBuffer buffer, int i, int i2, int i3, int i4, long j) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] texMatrix, long j) {
        Intrinsics.checkNotNullParameter(texMatrix, "texMatrix");
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] texMatrix, long j, Bundle extraInfo) {
        Intrinsics.checkNotNullParameter(texMatrix, "texMatrix");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] texMatrix, long j, Bundle extraInfo, Map<String, ? extends Object> extraInfo2) {
        Intrinsics.checkNotNullParameter(texMatrix, "texMatrix");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        Intrinsics.checkNotNullParameter(extraInfo2, "extraInfo2");
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(ByteBuffer buffer, int i, int i2, int i3, long j) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(ByteBuffer bufferY, ByteBuffer bufferU, ByteBuffer bufferV, int i, int i2, int i3, long j) {
        Intrinsics.checkNotNullParameter(bufferY, "bufferY");
        Intrinsics.checkNotNullParameter(bufferU, "bufferU");
        Intrinsics.checkNotNullParameter(bufferV, "bufferV");
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void registerAudioRecordingCallback(Executor executor, AudioManager.AudioRecordingCallback cb) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(cb, "cb");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void registerCameraResolutionListener(ILiveStream.CameraResolutionListener cameraResolutionListener) {
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void registerInteractListener(LiveCore.ILiveForInteractListener iLiveForInteractListener) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void registerScreenAudioPlayBack(AudioRecordThread.IAudioRecordThreadObserver iAudioRecordThreadObserver, int i) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void release() {
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public void removeAudioFrameAvailableListener(ILiveStream.IAudioFrameAvailableListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void removeCaptureAdaptedSizeChangedCallback(ILiveStream.CaptureAdaptedSizeChangedCallback captureAdaptedSizeChangedCallback) {
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void removeSurfaceAvailableListener(SurfaceWithExtData surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void removeTextureFrameAvailableListener(ILiveStream.ITextureFrameAvailableListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void requestKeyFrame() {
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void resetSdkParams() {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void resume() {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void sendSdkControlMsg(String issueJson) {
        Intrinsics.checkNotNullParameter(issueJson, "issueJson");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioDecodedDataListener(ILiveStream.IAudioDecodedDataListener iAudioDecodedDataListener) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioFrameAvailableListener(ILiveStream.IAudioFrameAvailableListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioInterruptMode(ILiveStream.AudioInterruptMode audioInterruptMode) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioMute(boolean z) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioScenario(int i) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setBackGroundPhotoPath(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setBackGroundPhotoPath(String photoPath) {
        Intrinsics.checkNotNullParameter(photoPath, "photoPath");
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public void setCaptureListener(ILiveStream.ILiveStreamCaptureListener iLiveStreamCaptureListener) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setDataListener(ILiveStream.ILiveStreamDataListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setDisplay(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setDisplay(View view, long j) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setDisplayArea(RectF rectF, RectF rectF2) {
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setDisplayMixBgColor(int i) {
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setDisplayPlanarRender(boolean z) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setDns(IDns dns) {
        Intrinsics.checkNotNullParameter(dns, "dns");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setEnableServerMix(boolean z) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setErrorListener(ILiveStream.ILiveStreamErrorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setInfoListener(ILiveStream.ILiveStreamInfoListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setLowPowerLevel(int i) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setOption(LiveStreamOption bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setOriginAudioTrack(String track) {
        Intrinsics.checkNotNullParameter(track, "track");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setOriginVideoTrack(String track) {
        Intrinsics.checkNotNullParameter(track, "track");
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setPreviewFitMode(boolean z) {
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setPreviewMirror(boolean z, boolean z2) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setPublishMixBgColor(int i) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setPublishPlanarRender(boolean z) {
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setPushStreamAfterServerMix(boolean z) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setRadioModeBgBitmap(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setSeiCurrentShiftDiffTime(long j) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setShouldAutoReconnect(boolean z) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setTextureFrameAvailableListener(ILiveStream.ITextureFrameAvailableListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void start(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void start(List<String> urls) {
        Intrinsics.checkNotNullParameter(urls, "urls");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void startAudioCapture() {
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public int startAudioPlayer() {
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void startVideoCapture() {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void stop() {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void stopAudioCapture() {
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public int stopAudioPlayer() {
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void stopVideoCapture() {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void switchAudioCapture(int i) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void switchAudioMode(int i) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void switchVideoCapture(int i) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void unRegisterAudioRecordingCallback(AudioManager.AudioRecordingCallback cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void unregisterScreenAudioPlayBack() {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateLiveResolutionStats(int i, int i2, int i3, int i4, int i5, int i6) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateRtcResolutionStats(int i, int i2, int i3, int i4, int i5) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateSdkParams(TEBundle optBundle) {
        Intrinsics.checkNotNullParameter(optBundle, "optBundle");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateSdkParams(String sdkParamsNew) {
        Intrinsics.checkNotNullParameter(sdkParamsNew, "sdkParamsNew");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateSdkParams(String str, ILiveStream.ISdkParamsUpdateCallback iSdkParamsUpdateCallback) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IAudioFilterManager getAudioFilterMgr() {
        return getMDummyAudioFilterManager();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public List<String> getUrls() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
