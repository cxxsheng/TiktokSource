package com.ss.avframework.livestreamv2.recorder;

import X.C625770OZo;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.os.Handler;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.SurfaceTextureHelper;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.capture.video.ScreenVideoCapturer;
import com.ss.avframework.capture.video.VideoCapturer;
import com.ss.avframework.codec.DefaultAudioEncoderFactory;
import com.ss.avframework.codec.DefaultVideoEncoderFactory;
import com.ss.avframework.engine.AudioEncoderFactory;
import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.engine.MediaEncodeStream;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.engine.Transport;
import com.ss.avframework.engine.VideoEncoderFactory;
import com.ss.avframework.engine.VideoProcessor;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.engine.VideoTrack;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.livestreamv2.recorder.IRecorderManager;
import com.ss.avframework.mixer.AudioMixer;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.recorder.MediaRecorder;
import com.ss.avframework.recorder.NativeMp4Recorder;
import com.ss.avframework.recorder.SystemMediaRecorder;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThread;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.ThreadUtils;
import com.ss.avframework.utils.TimeUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public class RecorderManager implements IRecorderManager, VideoCapturer.VideoCapturerObserver, MediaEncodeStream.Observer, Transport.EventObserver {
    public final int STAT_ERROR;
    public final int STAT_RELEASE;
    public final int STAT_START;
    public final int STAT_STOP;
    public AsyncContext _async_context;
    public AudioEncoderFactory mAudioEncoderFactory;
    public int mAudioRecordIdx;
    public AudioTrack mAudioTrack;
    public List<AudioTrack> mAudioTrackList;
    public IRecorderManager.Config mConfig;
    public boolean mEnableAccelera;
    public TEBundle mEncodeOpt;
    public Transport mEncodeStreamCallback;
    public IRecorderManager mExternRecordMgr;
    public String mFile;
    public Handler mGLHandler;
    public GLThread mGLThread;
    public IRecorderManager.IRecorderListener mListener;
    public MediaEncodeStream mMediaEncodeStream;
    public MediaEngineFactory mMediaEngineFactory;
    public ArrayList<Transport.MediaPacket> mMediaPacketsCache;
    public int mMode;
    public long mReceiveAudioFrameCounts;
    public long mReceiveVideoFrameCounts;
    public SafeHandlerThread mRecordThread;
    public MediaRecorder mRecorder;
    public long mReleaseTimeoutMs;
    public Context mScreenContext;
    public Intent mScreenIntent;
    public AudioCapturer mSharedAudioCapture;
    public RecordVideoSink mSharedCaptureSink;
    public VideoCapturer mSharedVideoCapture;
    public AtomicInteger mState;
    public SurfaceTextureSharedHandler mSurfaceTextureSharedHandler;
    public VideoCapturer mVideoCapturer;
    public VideoEncoderFactory mVideoEncoderFactory;
    public int mVideoRecordIdx;
    public VideoTrack mVideoTrack;
    public WaterMarkProcess mWaterMarkProcess;
    public long mWriteAudioFrameCounts;
    public long mWriteVideoFrameCounts;

    public static void com_ss_avframework_recorder_NativeMp4Recorder_fork_by_transmit_setEventObserver(NativeMp4Recorder nativeMp4Recorder, Transport.EventObserver eventObserver) {
        if (eventObserver != null) {
            CallbackContextCarrier.captureAndSet(eventObserver);
        }
        nativeMp4Recorder.setEventObserver(eventObserver);
    }

    @Override // com.ss.avframework.engine.Transport.EventObserver
    public void onTransportEvent(int i, int i2, long j, String str) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_ss_avframework_livestreamv2_recorder_RecorderManager_fork_by_transmit_onTransportEvent(i, i2, j, str);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // com.ss.avframework.engine.Transport.EventObserver
    public void onTransportSeiEventBaseTimeChanged(long j) {
    }

    @Override // com.ss.avframework.engine.Transport.EventObserver
    public void onTransportSeiEventCompose(long j, String str, Object obj, int i, boolean z, boolean z2) {
    }

    @Override // com.ss.avframework.engine.Transport.EventObserver
    public void onTransportSeiEventComposeV2(long j, long j2, boolean z, Object obj) {
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer.VideoCapturerObserver
    public void onVideoCaptureInfo(int i, int i2, int i3, String str) {
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer.VideoCapturerObserver
    public void onVideoCaptureStarted() {
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer.VideoCapturerObserver
    public void onVideoCaptureStopped() {
    }

    public int pushVideoFrame(int i, boolean z, int i2, int i3, float[] fArr, long j) {
        return -1;
    }

    public IRecorderManager getExternRecordMgr() {
        return this.mExternRecordMgr;
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public IRecorderManager.Config getConfig() {
        return this.mConfig.dump();
    }

    public VideoSink getSharedSink() {
        RecordVideoSink recordVideoSink = this.mSharedCaptureSink;
        if (recordVideoSink != null) {
            return recordVideoSink.getVideoSink();
        }
        return null;
    }

    public class WaterMarkProcess extends VideoProcessor implements SurfaceTexture.OnFrameAvailableListener {
        public DelegateOnFrameAvailableListener _d_p;
        public Handler mHandler;
        public Surface mSurface;
        public SurfaceTexture mSurfaceTexture;
        public int mTex = GlUtil.generateTexture(36197);
        public boolean mUpdateFrame;

        @Override // com.bytedance.velivepusher.engine.NativeObject
        public synchronized void release() {
            this.mSurface.release();
            this.mSurfaceTexture.release();
            GLES20.glDeleteTextures(1, new int[]{this.mTex}, 0);
            super.release();
        }

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            this.mUpdateFrame = true;
        }

        public Canvas lock(Rect rect) {
            return this.mSurface.lockCanvas(rect);
        }

        @Override // com.ss.avframework.engine.VideoProcessor
        public VideoFrame process(VideoFrame videoFrame) {
            if (this.mUpdateFrame) {
                this.mUpdateFrame = false;
            }
            return videoFrame;
        }

        public void unlockAndPost(Canvas canvas) {
            this.mSurface.unlockCanvasAndPost(canvas);
        }

        public WaterMarkProcess(Handler handler) {
            this.mHandler = handler;
            SurfaceTexture surfaceTexture = new SurfaceTexture(this.mTex);
            this.mSurfaceTexture = surfaceTexture;
            IRecorderManager.Config config = RecorderManager.this.mConfig;
            surfaceTexture.setDefaultBufferSize(config.videoWidth, config.videoHeight);
            TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(this.mSurfaceTexture, this, this.mHandler);
            this.mSurface = new Surface(this.mSurfaceTexture);
        }
    }

    public void onClearCache() {
        while (!this.mMediaPacketsCache.isEmpty()) {
            onWriteFile(this.mMediaPacketsCache.remove(0));
        }
    }

    private void onStartCamera() {
        boolean z;
        if (this.mConfig.havaVideo) {
            if (this.mSharedVideoCapture == null) {
                this.mSharedVideoCapture = this.mSharedCaptureSink;
                z = true;
            } else {
                z = false;
            }
            onCreateVideoTrack();
            if (z) {
                RecordVideoSink recordVideoSink = this.mSharedCaptureSink;
                IRecorderManager.Config config = this.mConfig;
                recordVideoSink.start(config.videoWidth, config.videoHeight, config.videoFps);
            }
        }
        onStartAudio();
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public synchronized void release() {
        stop();
        SafeHandlerThread safeHandlerThread = this.mRecordThread;
        if (safeHandlerThread != null) {
            SafeHandlerThreadPoolExecutor.unlockThread(safeHandlerThread);
            this.mRecordThread = null;
        }
        this.mMediaEngineFactory = null;
        GLThread gLThread = this.mGLThread;
        if (gLThread != null) {
            SafeHandlerThreadPoolExecutor.unlockThread(gLThread);
            this.mGLThread = null;
        }
        RecordVideoSink recordVideoSink = this.mSharedCaptureSink;
        if (recordVideoSink != null) {
            recordVideoSink.release();
            this.mSharedCaptureSink = null;
        }
        this.mScreenContext = null;
        this.mState.set(4);
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public void stop() {
        SafeHandlerThread safeHandlerThread = this.mRecordThread;
        if (this.mState.get() != 4 && safeHandlerThread != null) {
            if (this.mReleaseTimeoutMs > 0) {
                ThreadUtils.invokeAtFrontUninterruptibly(safeHandlerThread.getHandler(), new Runnable() { // from class: com.ss.avframework.livestreamv2.recorder.RecorderManager.7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        RecorderManager recorderManager = RecorderManager.this;
                        IRecorderManager iRecorderManager = recorderManager.mExternRecordMgr;
                        if (iRecorderManager != null && recorderManager.mMode == 2) {
                            iRecorderManager.stop();
                        } else {
                            recorderManager.onStop();
                        }
                    }
                }, this.mReleaseTimeoutMs);
            } else {
                safeHandlerThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.recorder.RecorderManager.8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        RecorderManager recorderManager = RecorderManager.this;
                        IRecorderManager iRecorderManager = recorderManager.mExternRecordMgr;
                        if (iRecorderManager != null && recorderManager.mMode == 2) {
                            iRecorderManager.stop();
                        } else {
                            recorderManager.onStop();
                        }
                    }
                });
            }
        }
    }

    private void onCreateEncodeStream() {
        if (this.mMediaEncodeStream == null) {
            this.mVideoEncoderFactory = new DefaultVideoEncoderFactory();
            this.mAudioEncoderFactory = new DefaultAudioEncoderFactory();
            Object obj = this.mRecorder;
            if (obj instanceof Transport) {
                this.mEncodeStreamCallback = (Transport) obj;
            } else {
                this.mEncodeStreamCallback = new EncodeStreamCallback();
            }
            MediaEncodeStream mediaEncodeStreamCreateMediaEncodeStream = this.mMediaEngineFactory.createMediaEncodeStream(this.mVideoEncoderFactory, this.mAudioEncoderFactory);
            this.mMediaEncodeStream = mediaEncodeStreamCreateMediaEncodeStream;
            mediaEncodeStreamCreateMediaEncodeStream.setupTransport(this.mEncodeStreamCallback);
            this.mMediaEncodeStream.registerObserver(this);
            this.mMediaEncodeStream.stop();
        }
    }

    private void onStartAudio() {
        if (this.mConfig.haveAudio) {
            if (this.mSharedAudioCapture == null) {
                this.mState.set(3);
                this.mListener.onRecorderError(-4, new Exception("Not found shared audio capture."));
                return;
            }
            onCreateAudioTrack();
        }
        AudioCapturer audioCapturer = this.mSharedAudioCapture;
        if (audioCapturer != null) {
            audioCapturer.resume();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("encoderStream cfg:");
        sb.append(this.mEncodeOpt.toString());
        AVLog.iod("RecorderManager", StringBuilderCache.release(sb));
    }

    private void onStartRecorder() {
        int iStart;
        IRecorderManager.Config config = this.mConfig;
        if (!config.havaVideo) {
            if (!config.haveAudio) {
                return;
            }
        } else if (this.mVideoRecordIdx < 0) {
            return;
        }
        if ((config.haveAudio && this.mAudioRecordIdx < 0) || (iStart = this.mRecorder.start()) >= 0) {
            return;
        }
        this.mState.set(3);
        IRecorderManager.IRecorderListener iRecorderListener = this.mListener;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start recorder error (");
        sb.append(iStart);
        sb.append(")");
        iRecorderListener.onRecorderError(-7, new Exception(StringBuilderCache.release(sb)));
    }

    private void onStartScreen() {
        if (this.mConfig.havaVideo) {
            ScreenSourceWrapper screenSourceWrapper = new ScreenSourceWrapper(this.mScreenIntent, this);
            if (this.mGLHandler == null) {
                GLThread gLThreadLockGLThread = SafeHandlerThreadPoolExecutor.lockGLThread("LSRecorderProcessThread");
                this.mGLThread = gLThreadLockGLThread;
                ThreadMethodProxy.start(gLThreadLockGLThread);
                this.mGLHandler = this.mGLThread.getHandler();
            }
            ThreadUtils.invokeAtFrontUninterruptibly(this.mGLHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.recorder.RecorderManager.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RecorderManager recorderManager = RecorderManager.this;
                    RecorderManager recorderManager2 = RecorderManager.this;
                    recorderManager.mSurfaceTextureSharedHandler = recorderManager2.new SurfaceTextureSharedHandler(recorderManager2.mGLHandler);
                }
            });
            screenSourceWrapper.initialize(this.mSurfaceTextureSharedHandler, this.mScreenContext);
            IRecorderManager.Config config = this.mConfig;
            screenSourceWrapper.setOutputFormat(config.videoWidth, config.videoHeight, config.videoFps);
            this.mVideoCapturer = screenSourceWrapper;
            onCreateVideoTrack();
        }
        onStartAudio();
        if (this.mVideoCapturer != null && this.mState.get() != 3) {
            VideoCapturer videoCapturer = this.mVideoCapturer;
            IRecorderManager.Config config2 = this.mConfig;
            videoCapturer.start(config2.videoWidth, config2.videoHeight, config2.videoFps);
        }
    }

    public void onStop() {
        int iStop;
        String str;
        onDestroyTrack();
        int i = this.mState.get();
        this.mState.set(2);
        MediaRecorder mediaRecorder = this.mRecorder;
        if (mediaRecorder != null) {
            iStop = mediaRecorder.stop();
            this.mRecorder.release();
            this.mRecorder = null;
        } else {
            iStop = -1;
        }
        this.mVideoRecordIdx = -1;
        this.mAudioRecordIdx = -1;
        this.mWriteAudioFrameCounts = 0L;
        this.mWriteVideoFrameCounts = 0L;
        this.mReceiveAudioFrameCounts = 0L;
        this.mReceiveVideoFrameCounts = 0L;
        this.mMediaPacketsCache.clear();
        IRecorderManager.IRecorderListener iRecorderListener = this.mListener;
        if (iRecorderListener != null) {
            if (iStop >= 0 && i != 3) {
                str = this.mFile;
            } else {
                str = "";
            }
            iRecorderListener.onRecorderStoped(str);
        }
    }

    private void onCreateAudioTrack() {
        onCreateEncodeStream();
        this.mAudioTrack = this.mMediaEngineFactory.createAudioTrack(this.mSharedAudioCapture);
        if (this.mEncodeOpt == null) {
            this.mEncodeOpt = this.mMediaEncodeStream.getParameter();
        }
        this.mEncodeOpt.setString("audio_type", "audio/faac");
        this.mEncodeOpt.setInt("audio_sample", this.mConfig.audioSample);
        this.mEncodeOpt.setInt("audio_channels", this.mConfig.audioChannel);
        this.mEncodeOpt.setLong("audio_bit_rate", this.mConfig.audioBitrate);
        this.mMediaEncodeStream.setParameter(this.mEncodeOpt);
        this.mMediaEncodeStream.addTrack(this.mAudioTrack);
        this.mMediaEncodeStream.getAudioMixer().setEnable(true);
        this.mMediaEncodeStream.setOriginAudioTrack(this.mAudioTrack.id());
        this.mMediaEncodeStream.setAudioMixerDescription(this.mAudioTrack.id(), new AudioMixer.AudioMixerDescription());
        for (AudioTrack audioTrack : this.mAudioTrackList) {
            this.mMediaEncodeStream.addTrack(audioTrack);
            this.mMediaEncodeStream.setAudioMixerDescription(audioTrack.id(), new AudioMixer.AudioMixerDescription());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" add audio track to encode stream ");
            sb.append(audioTrack.id());
            AVLog.iod("RecorderManager", StringBuilderCache.release(sb));
        }
    }

    private void onCreateVideoTrack() {
        String str;
        onCreateEncodeStream();
        MediaEngineFactory mediaEngineFactory = this.mMediaEngineFactory;
        VideoCapturer videoCapturer = this.mVideoCapturer;
        if (videoCapturer == null) {
            videoCapturer = this.mSharedVideoCapture;
        }
        VideoTrack videoTrackCreateVideoTrack = mediaEngineFactory.createVideoTrack(videoCapturer);
        this.mVideoTrack = videoTrackCreateVideoTrack;
        WaterMarkProcess waterMarkProcess = this.mWaterMarkProcess;
        if (waterMarkProcess != null) {
            videoTrackCreateVideoTrack.setVideoProcessor(waterMarkProcess);
        }
        if (this.mEncodeOpt == null) {
            this.mEncodeOpt = this.mMediaEncodeStream.getParameter();
        }
        if (this.mEnableAccelera) {
            str = "video/avc";
        } else {
            str = "video/bytevc0";
        }
        this.mEncodeOpt.setString("video_type", str);
        this.mEncodeOpt.setBool("video_enable_accelera", this.mEnableAccelera);
        this.mEncodeOpt.setInt("video_width", this.mConfig.videoWidth);
        this.mEncodeOpt.setInt("video_height", this.mConfig.videoHeight);
        this.mEncodeOpt.setLong("video_bitrate", this.mConfig.videoBitrate);
        this.mEncodeOpt.setInt("video_fps", this.mConfig.videoFps);
        this.mEncodeOpt.setBool("enableBFrame", false);
        this.mEncodeOpt.setInt("configuration_type", 1);
        if (this.mConfig.videoProfileHigh) {
            this.mEncodeOpt.setInt("video_profileLevel", 3);
        } else {
            this.mEncodeOpt.setInt("video_profileLevel", 1);
        }
        if (this.mEnableAccelera) {
            this.mEncodeOpt.setInt("video_profileLevel", 1);
        }
        this.mMediaEncodeStream.setParameter(this.mEncodeOpt);
        this.mMediaEncodeStream.addTrack(this.mVideoTrack);
    }

    private void onDestroyTrack() {
        AudioTrack audioTrack;
        VideoTrack videoTrack;
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null) {
            mediaEncodeStream.stop();
        }
        RecordVideoSink recordVideoSink = this.mSharedCaptureSink;
        if (recordVideoSink != null) {
            recordVideoSink.stop();
        }
        VideoCapturer videoCapturer = this.mVideoCapturer;
        if (videoCapturer != null) {
            videoCapturer.stop();
        }
        MediaEncodeStream mediaEncodeStream2 = this.mMediaEncodeStream;
        if (mediaEncodeStream2 != null && (videoTrack = this.mVideoTrack) != null) {
            mediaEncodeStream2.removeTrack(videoTrack);
        }
        MediaEncodeStream mediaEncodeStream3 = this.mMediaEncodeStream;
        if (mediaEncodeStream3 != null && (audioTrack = this.mAudioTrack) != null) {
            mediaEncodeStream3.removeTrack(audioTrack);
            Iterator<AudioTrack> it = this.mAudioTrackList.iterator();
            while (it.hasNext()) {
                this.mMediaEncodeStream.removeTrack(it.next());
            }
        }
        MediaEncodeStream mediaEncodeStream4 = this.mMediaEncodeStream;
        if (mediaEncodeStream4 != null) {
            mediaEncodeStream4.release();
            this.mMediaEncodeStream = null;
        }
        VideoTrack videoTrack2 = this.mVideoTrack;
        if (videoTrack2 != null) {
            videoTrack2.release();
            this.mVideoTrack = null;
        }
        AudioTrack audioTrack2 = this.mAudioTrack;
        if (audioTrack2 != null) {
            audioTrack2.release();
            this.mAudioTrack = null;
        }
        VideoCapturer videoCapturer2 = this.mVideoCapturer;
        if (videoCapturer2 != null) {
            videoCapturer2.release();
            this.mVideoCapturer = null;
        }
        SurfaceTextureSharedHandler surfaceTextureSharedHandler = this.mSurfaceTextureSharedHandler;
        if (surfaceTextureSharedHandler != null) {
            surfaceTextureSharedHandler.dispose();
            this.mSurfaceTextureSharedHandler = null;
        }
        VideoEncoderFactory videoEncoderFactory = this.mVideoEncoderFactory;
        if (videoEncoderFactory != null) {
            videoEncoderFactory.release();
            this.mVideoEncoderFactory = null;
        }
        AudioEncoderFactory audioEncoderFactory = this.mAudioEncoderFactory;
        if (audioEncoderFactory != null) {
            audioEncoderFactory.release();
            this.mAudioEncoderFactory = null;
        }
        Transport transport = this.mEncodeStreamCallback;
        if (transport != null) {
            if (!(transport instanceof MediaRecorder)) {
                transport.release();
            }
            this.mEncodeStreamCallback = null;
        }
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public void setupAudioSource(AudioCapturer audioCapturer) {
        this.mSharedAudioCapture = audioCapturer;
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public void setupVideoSource(VideoCapturer videoCapturer) {
        this.mSharedVideoCapture = videoCapturer;
    }

    public class EncodeStreamCallback extends Transport {
        @Override // com.ss.avframework.engine.Transport
        public void registerFeedbackObserber(Transport.FeedbackObserver feedbackObserver) {
        }

        @Override // com.ss.avframework.engine.Transport
        public void unRegisterFeedbackObserber(Transport.FeedbackObserver feedbackObserver) {
        }

        public EncodeStreamCallback() {
        }

        @Override // com.ss.avframework.engine.Transport
        public void sendPacket(Transport.MediaPacket mediaPacket) {
            if (mediaPacket.isVideo) {
                RecorderManager.this.mReceiveVideoFrameCounts++;
            } else {
                RecorderManager.this.mReceiveAudioFrameCounts++;
            }
            RecorderManager.this.receiverPacket(mediaPacket);
        }
    }

    public void onWriteCache(Transport.MediaPacket mediaPacket) {
        this.mMediaPacketsCache.add(mediaPacket);
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public void unlockAndPost(Canvas canvas) {
        WaterMarkProcess waterMarkProcess = this.mWaterMarkProcess;
        if (waterMarkProcess != null) {
            waterMarkProcess.unlockAndPost(canvas);
        }
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public Canvas lock(Rect rect) {
        WaterMarkProcess waterMarkProcess = this.mWaterMarkProcess;
        if (waterMarkProcess != null) {
            return waterMarkProcess.lock(rect);
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public void addAudioTrack(final AudioTrack audioTrack) {
        SafeHandlerThread safeHandlerThread = this.mRecordThread;
        if (safeHandlerThread != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(safeHandlerThread.getHandler(), new Runnable() { // from class: com.ss.avframework.livestreamv2.recorder.RecorderManager.9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (audioTrack != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("add tract ");
                        sb.append(audioTrack.id());
                        AVLog.iod("RecorderManager", StringBuilderCache.release(sb));
                        MediaEncodeStream mediaEncodeStream = RecorderManager.this.mMediaEncodeStream;
                        if (mediaEncodeStream != null) {
                            mediaEncodeStream.addTrack(audioTrack);
                        }
                        RecorderManager.this.mAudioTrackList.remove(audioTrack);
                        RecorderManager.this.mAudioTrackList.add(audioTrack);
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public void removeAudioTrack(final AudioTrack audioTrack) {
        SafeHandlerThread safeHandlerThread = this.mRecordThread;
        if (safeHandlerThread != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(safeHandlerThread.getHandler(), new Runnable() { // from class: com.ss.avframework.livestreamv2.recorder.RecorderManager.10
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (audioTrack != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("remove tract ");
                        sb.append(audioTrack.id());
                        AVLog.iod("RecorderManager", StringBuilderCache.release(sb));
                        MediaEncodeStream mediaEncodeStream = RecorderManager.this.mMediaEncodeStream;
                        if (mediaEncodeStream != null) {
                            mediaEncodeStream.removeTrack(audioTrack);
                        }
                        RecorderManager.this.mAudioTrackList.remove(audioTrack);
                    }
                }
            });
        }
    }

    private Transport.MediaPacket copyPacket(Transport.MediaPacket mediaPacket) {
        Transport.MediaPacket mediaPacket2 = new Transport.MediaPacket();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(mediaPacket.size);
        mediaPacket.buffer.position(mediaPacket.offset);
        mediaPacket.buffer.limit(mediaPacket.size);
        byteBufferAllocateDirect.put(mediaPacket.buffer);
        mediaPacket2.set(byteBufferAllocateDirect, mediaPacket.isVideo, 0, mediaPacket.size, mediaPacket.presentationTimeUs, mediaPacket.flags);
        return mediaPacket2;
    }

    private int findNextNal(ByteBuffer byteBuffer) {
        int i;
        int iPosition = byteBuffer.position();
        int iPosition2 = byteBuffer.position();
        if (byteBuffer.get(iPosition2) == 0 && byteBuffer.get(iPosition2 + 1) == 0 && byteBuffer.get(iPosition2 + 2) == 0 && byteBuffer.get(iPosition2 + 3) == 1) {
            iPosition2 += 4;
            i = 4;
        } else if (byteBuffer.get(iPosition2) == 0 && byteBuffer.get(iPosition2 + 1) == 0 && byteBuffer.get(iPosition2 + 2) == 1) {
            iPosition2 += 3;
            i = 3;
        } else {
            i = 0;
        }
        int i2 = -1;
        while (i + iPosition < byteBuffer.capacity() - 3) {
            byte b = byteBuffer.get(iPosition2);
            iPosition2++;
            i2 = (i2 << 8) | b;
            i++;
            if (i2 == 1) {
                return i - 4;
            }
            if ((16777215 & i2) == 1) {
                return i - 3;
            }
        }
        return 0;
    }

    private boolean onUpdateConfig(IRecorderManager.Config config) {
        if (config.havaVideo && (config.videoFps < 1 || config.videoWidth < 1 || config.videoHeight < 1 || config.videoBitrate < 1)) {
            this.mListener.onRecorderError(-2, new IllegalArgumentException("video parameter invalid."));
            return false;
        }
        if (config.haveAudio && (config.audioBitrate < 1 || config.audioSample < 1 || config.audioChannel < 0)) {
            this.mListener.onRecorderError(-3, new IllegalArgumentException("Audio parameter invalid"));
            return false;
        }
        this.mConfig = config;
        if (config.isAlign16) {
            config.videoHeight = align(config.videoHeight, 16);
            IRecorderManager.Config config2 = this.mConfig;
            config2.videoWidth = align(config2.videoWidth, 16);
        }
        return true;
    }

    private void setupParameter(LiveStreamBuilder liveStreamBuilder) {
        boolean z;
        IRecorderManager.Config config = new IRecorderManager.Config();
        this.mConfig = config;
        config.videoBitrate = liveStreamBuilder.getVideoBitrate();
        this.mConfig.videoFps = liveStreamBuilder.getVideoFps();
        this.mConfig.videoHeight = liveStreamBuilder.getVideoHeight();
        this.mConfig.videoWidth = liveStreamBuilder.getVideoWidth();
        IRecorderManager.Config config2 = this.mConfig;
        if (liveStreamBuilder.getVideoProfile() == 3) {
            z = true;
        } else {
            z = false;
        }
        config2.videoProfileHigh = z;
        this.mConfig.audioBitrate = liveStreamBuilder.getAudioBitrate();
        this.mConfig.audioChannel = liveStreamBuilder.getAudioChannel();
        this.mConfig.audioSample = liveStreamBuilder.getAudioSampleHZ();
        this.mScreenIntent = liveStreamBuilder.getScreenCaptureIntent();
        this.mScreenContext = liveStreamBuilder.getContext();
        this.mEnableAccelera = liveStreamBuilder.isEnableVideoEncodeAccelera();
        if (liveStreamBuilder.getPushBase() != null) {
            this.mReleaseTimeoutMs = liveStreamBuilder.getPushBase().recorderManagerReleaseCrashFix;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onWriteFile(com.ss.avframework.engine.Transport.MediaPacket r8) {
        /*
            r7 = this;
            android.media.MediaCodec$BufferInfo r6 = new android.media.MediaCodec$BufferInfo
            r6.<init>()
            int r3 = r8.flags
            r0 = r3 & 1
            r2 = 0
            if (r0 == 0) goto Lbb
            r1 = 2
        Ld:
            r6.flags = r1
            r0 = r3 & 2
            if (r0 == 0) goto L14
            r2 = 1
        L14:
            r1 = r1 | r2
            r6.flags = r1
            long r0 = r8.presentationTimeUs
            r6.presentationTimeUs = r0
            int r0 = r8.offset
            r6.offset = r0
            int r0 = r8.size
            r6.size = r0
            boolean r0 = r8.isVideo
            r4 = 1
            if (r0 == 0) goto L3f
            int r3 = r7.mVideoRecordIdx
            if (r3 < 0) goto L52
            com.ss.avframework.recorder.MediaRecorder r2 = r7.mRecorder
            if (r2 == 0) goto L52
            long r0 = r7.mWriteVideoFrameCounts
            long r0 = r0 + r4
            r7.mWriteVideoFrameCounts = r0
            java.nio.ByteBuffer r0 = r8.buffer
            r2.writeSampleData(r3, r0, r6)
        L3b:
            r0 = 0
            r8.buffer = r0
            return
        L3f:
            int r3 = r7.mAudioRecordIdx
            if (r3 < 0) goto L52
            com.ss.avframework.recorder.MediaRecorder r2 = r7.mRecorder
            if (r2 == 0) goto L52
            long r0 = r7.mWriteAudioFrameCounts
            long r0 = r0 + r4
            r7.mWriteAudioFrameCounts = r0
            java.nio.ByteBuffer r0 = r8.buffer
            r2.writeSampleData(r3, r0, r6)
            goto L3b
        L52:
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Maybe we are receiver a "
            r4.append(r0)
            boolean r0 = r8.isVideo
            if (r0 == 0) goto Lb8
            java.lang.String r0 = "video"
        L61:
            r4.append(r0)
            java.lang.String r0 = "frame and size "
            r4.append(r0)
            int r0 = r8.size
            r4.append(r0)
            java.lang.String r0 = ", but the recorder no config it or have a internal error (statue:"
            r4.append(r0)
            java.util.concurrent.atomic.AtomicInteger r0 = r7.mState
            r4.append(r0)
            java.lang.String r0 = ",v/a:"
            r4.append(r0)
            com.ss.avframework.livestreamv2.recorder.IRecorderManager$Config r0 = r7.mConfig
            boolean r0 = r0.havaVideo
            java.lang.String r3 = "y"
            java.lang.String r2 = "n"
            if (r0 == 0) goto Lb6
            r0 = r3
        L88:
            r4.append(r0)
            java.lang.String r1 = "/"
            r4.append(r1)
            com.ss.avframework.livestreamv2.recorder.IRecorderManager$Config r0 = r7.mConfig
            boolean r0 = r0.haveAudio
            if (r0 != 0) goto L97
            r3 = r2
        L97:
            r4.append(r3)
            java.lang.String r0 = ",idx v/a:"
            r4.append(r0)
            int r0 = r7.mVideoRecordIdx
            r4.append(r0)
            r4.append(r1)
            int r0 = r7.mAudioRecordIdx
            r4.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            java.lang.String r0 = "RecorderManager"
            com.ss.avframework.utils.AVLog.w(r0, r1)
            goto L3b
        Lb6:
            r0 = r2
            goto L88
        Lb8:
            java.lang.String r0 = "audio"
            goto L61
        Lbb:
            r1 = 0
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.recorder.RecorderManager.onWriteFile(com.ss.avframework.engine.Transport$MediaPacket):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void receiverPacket(com.ss.avframework.engine.Transport.MediaPacket r7) {
        /*
            r6 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r6.mState
            int r0 = r0.get()
            r3 = 1
            if (r0 == r3) goto La
            return
        La:
            int r1 = r7.flags
            r0 = r1 & 1
            r5 = 0
            if (r0 == 0) goto L35
            r4 = 1
        L12:
            boolean r2 = r7.isVideo
            if (r2 == 0) goto L33
            r0 = r1 & 2
            if (r0 == 0) goto L33
            r1 = 1
        L1b:
            com.ss.avframework.recorder.MediaRecorder r0 = r6.mRecorder
            if (r0 != 0) goto L37
            java.util.concurrent.atomic.AtomicInteger r1 = r6.mState
            r0 = 3
            r1.set(r0)
            com.ss.avframework.livestreamv2.recorder.IRecorderManager$IRecorderListener r2 = r6.mListener
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r0 = "Recorder is null"
            r1.<init>(r0)
            r0 = -1
            r2.onRecorderError(r0, r1)
            return
        L33:
            r1 = 0
            goto L1b
        L35:
            r4 = 0
            goto L12
        L37:
            if (r4 == 0) goto L57
            if (r2 == 0) goto L49
            com.ss.avframework.livestreamv2.recorder.IRecorderManager$Config r0 = r6.mConfig
            boolean r0 = r0.havaVideo
            if (r0 == 0) goto L57
            int r0 = r6.mVideoRecordIdx
            if (r0 >= 0) goto L57
            r6.createRecordVideoTrack(r7, r4)
            return
        L49:
            com.ss.avframework.livestreamv2.recorder.IRecorderManager$Config r0 = r6.mConfig
            boolean r0 = r0.haveAudio
            if (r0 == 0) goto L57
            int r0 = r6.mAudioRecordIdx
            if (r0 >= 0) goto L57
            r6.createRecordAudioTrack(r7, r4)
            return
        L57:
            if (r1 == 0) goto L60
            int r0 = r6.mVideoRecordIdx
            if (r0 >= 0) goto L60
            r6.createRecordVideoTrack(r7, r5)
        L60:
            com.ss.avframework.livestreamv2.recorder.IRecorderManager$Config r1 = r6.mConfig
            boolean r0 = r1.havaVideo
            if (r0 != 0) goto L84
            boolean r0 = r1.haveAudio
            if (r0 == 0) goto L72
        L6a:
            boolean r0 = r1.haveAudio
            if (r0 == 0) goto L73
            int r0 = r6.mAudioRecordIdx
            if (r0 >= 0) goto L73
        L72:
            r3 = 0
        L73:
            com.ss.avframework.engine.Transport$MediaPacket r2 = r6.copyPacket(r7)
            com.ss.avframework.utils.SafeHandlerThread r1 = r6.mRecordThread
            if (r1 == 0) goto L83
            com.ss.avframework.livestreamv2.recorder.RecorderManager$4 r0 = new com.ss.avframework.livestreamv2.recorder.RecorderManager$4
            r0.<init>()
            r1.post(r0)
        L83:
            return
        L84:
            int r0 = r6.mVideoRecordIdx
            if (r0 >= 0) goto L6a
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.recorder.RecorderManager.receiverPacket(com.ss.avframework.engine.Transport$MediaPacket):void");
    }

    public class SurfaceTextureSharedHandler extends SurfaceTextureHelper {
        @Override // com.ss.avframework.buffer.SurfaceTextureHelper
        public void handlerExit() {
        }

        public SurfaceTextureSharedHandler(Handler handler) {
            super(handler);
        }
    }

    public RecorderManager(LiveStreamBuilder liveStreamBuilder, MediaEngineFactory mediaEngineFactory) {
        this(liveStreamBuilder, mediaEngineFactory, null);
    }

    private int align(int i, int i2) {
        if (i2 > 0) {
            return (((i + i2) - 1) / i2) * i2;
        }
        return i;
    }

    public static IRecorderManager create(LiveStreamBuilder liveStreamBuilder, MediaEngineFactory mediaEngineFactory) {
        return new RecorderManager(liveStreamBuilder, mediaEngineFactory, null);
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer.VideoCapturerObserver
    public void onVideoCaptureError(final int i, final Exception exc) {
        SafeHandlerThread safeHandlerThread = this.mRecordThread;
        if (safeHandlerThread != null) {
            safeHandlerThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.recorder.RecorderManager.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RecorderManager.this.mState.set(3);
                    RecorderManager.this.mListener.onRecorderError(i, exc);
                }
            });
        }
    }

    private void createRecordAudioTrack(Transport.MediaPacket mediaPacket, boolean z) {
        IRecorderManager.Config config = this.mConfig;
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", config.audioSample, config.audioChannel);
        mediaPacket.buffer.position(mediaPacket.offset);
        mediaPacket.buffer.limit(mediaPacket.size);
        mediaFormatCreateAudioFormat.setByteBuffer("csd-0", mediaPacket.buffer);
        this.mAudioRecordIdx = this.mRecorder.addTrack(mediaFormatCreateAudioFormat);
        onStartRecorder();
    }

    private void createRecordVideoTrack(Transport.MediaPacket mediaPacket, boolean z) {
        int iLimit;
        mediaPacket.buffer.position(mediaPacket.offset);
        mediaPacket.buffer.limit(mediaPacket.size);
        ByteBuffer byteBufferSlice = mediaPacket.buffer.slice();
        IRecorderManager.Config config = this.mConfig;
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", config.videoWidth, config.videoHeight);
        byteBufferSlice.position(0);
        byteBufferSlice.position(0);
        int iFindNextNal = findNextNal(byteBufferSlice);
        if (iFindNextNal > 0 && iFindNextNal < byteBufferSlice.capacity()) {
            byteBufferSlice.position(iFindNextNal);
            int iFindNextNal2 = findNextNal(byteBufferSlice);
            if (iFindNextNal2 <= 0) {
                if (byteBufferSlice.capacity() < 50) {
                    iLimit = byteBufferSlice.limit();
                } else {
                    AVLog.w("RecorderManager", "Not found spspps");
                    return;
                }
            } else {
                iLimit = iFindNextNal2 + iFindNextNal;
            }
            if (iFindNextNal >= 1 && iLimit >= 1) {
                byteBufferSlice.position(0);
                byteBufferSlice.limit(iFindNextNal);
                ByteBuffer byteBufferSlice2 = byteBufferSlice.slice();
                byteBufferSlice.limit(iLimit);
                byteBufferSlice.position(iFindNextNal);
                ByteBuffer byteBufferSlice3 = byteBufferSlice.slice();
                mediaFormatCreateVideoFormat.setByteBuffer("csd-0", byteBufferSlice2);
                mediaFormatCreateVideoFormat.setByteBuffer("csd-1", byteBufferSlice3);
                mediaFormatCreateVideoFormat.setInteger("color-format", 19);
                this.mVideoRecordIdx = this.mRecorder.addTrack(mediaFormatCreateVideoFormat);
                onStartRecorder();
                return;
            }
        }
        AVLog.w("RecorderManager", "Not found spspps on recorder.");
    }

    public class ScreenSourceWrapper extends ScreenVideoCapturer {
        public long mBaseTime;
        public long mLastTime;

        public void setOutputFormat(int i, int i2, int i3) {
            nativeAdaptedOutputFormat(i, i2, i3);
        }

        public ScreenSourceWrapper(Intent intent, VideoCapturer.VideoCapturerObserver videoCapturerObserver) {
            super(intent, videoCapturerObserver);
        }

        @Override // com.ss.avframework.capture.video.VideoCapturer
        public int onFrame(VideoFrame.Buffer buffer, int i, int i2, int i3, long j) {
            if (this.mLastTime == 0) {
                this.mLastTime = j;
            }
            if (this.mBaseTime == 0) {
                this.mBaseTime = TimeUtils.nanoTime() / 1000;
                long jLIZLLL = C625770OZo.LIZLLL(j);
                if (jLIZLLL > 0) {
                    this.mBaseTime -= jLIZLLL;
                }
            }
            long j2 = this.mBaseTime + (j - this.mLastTime);
            this.mBaseTime = j2;
            this.mLastTime = j;
            return super.onFrame(buffer, i, i2, i3, j2);
        }
    }

    public RecorderManager(LiveStreamBuilder liveStreamBuilder, MediaEngineFactory mediaEngineFactory, IRecorderManager iRecorderManager) {
        this.STAT_START = 1;
        this.STAT_STOP = 2;
        this.STAT_ERROR = 3;
        this.STAT_RELEASE = 4;
        this.mAudioRecordIdx = -1;
        this.mVideoRecordIdx = -1;
        this.mAudioTrackList = new ArrayList();
        this.mMediaEngineFactory = mediaEngineFactory;
        SafeHandlerThread safeHandlerThreadLockThread = SafeHandlerThreadPoolExecutor.lockThread("LSRecorderThread");
        this.mRecordThread = safeHandlerThreadLockThread;
        ThreadMethodProxy.start(safeHandlerThreadLockThread);
        this.mState = new AtomicInteger(2);
        this.mMediaPacketsCache = new ArrayList<>();
        this.mSharedCaptureSink = new RecordVideoSink();
        if (liveStreamBuilder != null) {
            setupParameter(liveStreamBuilder);
        } else {
            this.mConfig = new IRecorderManager.Config();
        }
        this.mExternRecordMgr = iRecorderManager;
    }

    public void com_ss_avframework_livestreamv2_recorder_RecorderManager_fork_by_transmit_onTransportEvent(final int i, final int i2, final long j, String str) {
        SafeHandlerThread safeHandlerThread = this.mRecordThread;
        if (safeHandlerThread != null) {
            safeHandlerThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.recorder.RecorderManager.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    int i3 = i;
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 == 3) {
                                RecorderManager.this.mState.set(3);
                                IRecorderManager.IRecorderListener iRecorderListener = RecorderManager.this.mListener;
                                int i4 = i;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Recorder have an internal error (");
                                sb.append(i2);
                                sb.append(", ");
                                sb.append(j);
                                sb.append(")");
                                iRecorderListener.onRecorderError(i4, new Exception(StringBuilderCache.release(sb)));
                                MediaEncodeStream mediaEncodeStream = RecorderManager.this.mMediaEncodeStream;
                                if (mediaEncodeStream != null) {
                                    mediaEncodeStream.stop();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        AVLog.d("RecorderManager", "Recorded on native.");
                        return;
                    }
                    AVLog.d("RecorderManager", "Recording on native.");
                }
            });
        }
    }

    @Override // com.ss.avframework.engine.MediaEncodeStream.Observer
    public void onMediaEncodeStreamEvent(final int i, int i2, long j, String str) {
        SafeHandlerThread safeHandlerThread = this.mRecordThread;
        if (safeHandlerThread != null) {
            safeHandlerThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.recorder.RecorderManager.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (2 == i) {
                        boolean bool = RecorderManager.this.mEncodeOpt.getBool("video_enable_accelera");
                        String string = RecorderManager.this.mEncodeOpt.getString("video_type");
                        if (!bool && string.equalsIgnoreCase("video/bytevc0")) {
                            RecorderManager.this.mState.set(3);
                            IRecorderManager.IRecorderListener iRecorderListener = RecorderManager.this.mListener;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Not found video encoder (");
                            sb.append(string);
                            sb.append("/");
                            sb.append("w");
                            sb.append(")");
                            iRecorderListener.onRecorderError(-1, new Exception(StringBuilderCache.release(sb)));
                            return;
                        }
                        RecorderManager.this.mEncodeOpt.setString("video_type", "video/bytevc0");
                        RecorderManager.this.mEncodeOpt.setBool("video_enable_accelera", false);
                        RecorderManager recorderManager = RecorderManager.this;
                        MediaEncodeStream mediaEncodeStream = recorderManager.mMediaEncodeStream;
                        if (mediaEncodeStream != null) {
                            mediaEncodeStream.setParameter(recorderManager.mEncodeOpt);
                        }
                        AVLog.d("RecorderManager", "Update recorder encoder to soft.");
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
    public void start(final String str, final IRecorderManager.IRecorderListener iRecorderListener, final IRecorderManager.Config config, final int i) {
        if (this.mState.get() != 4) {
            this.mRecordThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.recorder.RecorderManager.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    int i2;
                    RecorderManager recorderManager = RecorderManager.this;
                    IRecorderManager iRecorderManager = recorderManager.mExternRecordMgr;
                    if (iRecorderManager != null && (i2 = i) == 2) {
                        recorderManager.mMode = i2;
                        iRecorderManager.start(str, iRecorderListener, config, i2);
                    } else {
                        recorderManager.onStart(str, iRecorderListener, config, i);
                    }
                }
            });
        }
    }

    public void onStart(String str, IRecorderManager.IRecorderListener iRecorderListener, IRecorderManager.Config config, int i) {
        if (this.mState.get() == 1) {
            iRecorderListener.onRecorderError(-1, new IllegalStateException("Already start"));
        }
        if (this.mState.get() == 3) {
            iRecorderListener.onRecorderError(-1, new IllegalStateException("Error status call and no stop."));
            return;
        }
        this.mListener = iRecorderListener;
        if (onUpdateConfig(config)) {
            this.mFile = str;
            this.mMode = i;
            IRecorderManager.Config config2 = this.mConfig;
            if (config2.useMediaMuxer) {
                this.mRecorder = new SystemMediaRecorder(str, 0);
            } else {
                NativeMp4Recorder nativeMp4Recorder = new NativeMp4Recorder(config2.havaVideo, config2.haveAudio);
                com_ss_avframework_recorder_NativeMp4Recorder_fork_by_transmit_setEventObserver(nativeMp4Recorder, this);
                TEBundle parameter = nativeMp4Recorder.getParameter();
                parameter.dump();
                parameter.setInt("mp4_video_height", this.mConfig.videoHeight);
                parameter.setInt("mp4_video_width", this.mConfig.videoWidth);
                parameter.setInt("mp4_fps", this.mConfig.videoFps);
                parameter.setBool("mp4_enable_BFrame", false);
                parameter.setString("mp4_file_name", this.mFile);
                parameter.dump();
                nativeMp4Recorder.setParameter(parameter);
                this.mRecorder = nativeMp4Recorder;
                nativeMp4Recorder.start();
            }
            if (this.mRecorder == null) {
                this.mState.set(3);
                iRecorderListener.onRecorderError(-6, new UnsupportedOperationException("Not found MediaRecorder"));
                return;
            }
            if (this.mMode == 1) {
                onStartScreen();
            } else {
                onStartCamera();
            }
            if (this.mState.get() != 3) {
                this.mState.set(1);
                this.mMediaEncodeStream.start();
                this.mListener.onRecorderStarted();
            }
        }
    }
}
