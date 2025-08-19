package com.ss.avframework.livestreamv2.filter;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.capture.video.ExternalVideoCapturer;
import com.ss.avframework.capture.video.VideoCapturer;
import com.ss.avframework.codec.DefaultAudioEncoderFactory;
import com.ss.avframework.codec.DefaultVideoEncoderFactory;
import com.ss.avframework.engine.AudioEncoderFactory;
import com.ss.avframework.engine.MediaEncodeStream;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.engine.Transport;
import com.ss.avframework.engine.VideoEncoderFactory;
import com.ss.avframework.engine.VideoTrack;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThread;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.TimeUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class VideoCatcher implements VideoCapturer.VideoCapturerObserver, MediaEncodeStream.Observer {
    public AudioEncoderFactory mAudioEncoderFactory;
    public String[] mAvailableVideoEncoders;
    public VideoCatcherCallback mCallback;
    public TEBundle mEncodeStreamOpt;
    public int mFps;
    public H264Dumper mH264Dumper;
    public Handler mHandler;
    public int mHeight;
    public boolean mIsEffect;
    public MediaEncodeStream mMediaEncodeStream;
    public int mMode;
    public Object mOriginCallback;
    public PngShotter mPngShotter;
    public ExternalVideoCapturer mVideoCapturer;
    public VideoEncoderFactory mVideoEncoderFactory;
    public VideoTrack mVideoTrack;
    public int mWidth;
    public boolean mUseHardwareEncoder = true;
    public AtomicBoolean mStarted = new AtomicBoolean(false);
    public Bitmap reusableBitmap = null;
    public Bitmap compressedBitmap = null;

    public interface VideoCatcherCallback {
        boolean onCatchedBuffer(VideoCatcher videoCatcher);

        void onError(int i, String str);
    }

    private String getSoftEncoderCodec() {
        return "video/bytevc0";
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer.VideoCapturerObserver
    public void onVideoCaptureInfo(int i, int i2, int i3, String str) {
    }

    public boolean getEffect() {
        return this.mIsEffect;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getMode() {
        return this.mMode;
    }

    public Object getOriginCallback() {
        return this.mOriginCallback;
    }

    public int getWidth() {
        return this.mWidth;
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer.VideoCapturerObserver
    public void onVideoCaptureStarted() {
        AVLog.iod("VideoCatcher", "onVideoCaptureStarted");
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer.VideoCapturerObserver
    public void onVideoCaptureStopped() {
        AVLog.iod("VideoCatcher", "onVideoCaptureStopped");
    }

    public ByteBuffer getPixelBuffer() {
        PngShotter pngShotter = this.mPngShotter;
        if (pngShotter == null) {
            return null;
        }
        return pngShotter.copyBuffer();
    }

    public boolean getWriteFileProcess() {
        H264Dumper h264Dumper = this.mH264Dumper;
        if (h264Dumper != null) {
            if (h264Dumper.mSaveResult.get() == -6) {
                return true;
            }
            return false;
        }
        PngShotter pngShotter = this.mPngShotter;
        if (pngShotter != null && pngShotter.mSaveResult.get() == -6) {
            return true;
        }
        return false;
    }

    public class PngShotter {
        public Bitmap mBitmap;
        public ByteBuffer mBuffer;
        public int mCount;
        public Object mFence;
        public String mPngSaveDir;
        public AtomicInteger mSaveResult;
        public SafeHandlerThread mShotThread;
        public int mShouldCatch;
        public ByteBuffer mTempBuffer;

        public ByteBuffer copyBuffer() {
            this.mBuffer.position(0);
            this.mTempBuffer.rewind();
            this.mTempBuffer.limit(this.mBuffer.capacity());
            this.mTempBuffer.put(this.mBuffer);
            this.mTempBuffer.rewind();
            return this.mTempBuffer;
        }

        public void post(Runnable runnable) {
            SafeHandlerThread safeHandlerThread = this.mShotThread;
            if (safeHandlerThread != null) {
                safeHandlerThread.post(runnable);
            }
        }

        public void setShouldCatch(int i) {
            if (i >= 0) {
                this.mShouldCatch = i;
            }
        }

        public PngShotter() {
            this.mPngSaveDir = "";
            this.mFence = new Object();
            this.mSaveResult = new AtomicInteger(-6);
        }

        public int stop(final int i) {
            Handler handler = VideoCatcher.this.mHandler;
            if (handler == null) {
                return i;
            }
            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.VideoCatcher.PngShotter.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (i == 0 || TextUtils.isEmpty(PngShotter.this.mPngSaveDir)) {
                        return;
                    }
                    File file = new File(PngShotter.this.mPngSaveDir);
                    if (file.exists() && file.isDirectory()) {
                        for (int i2 = 1; i2 <= PngShotter.this.mCount; i2++) {
                            try {
                                File file2 = new File(PngShotter.this.mPngSaveDir + "/" + i2 + ".png");
                                if (file2.exists() && file2.isFile()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.VideoCatcher$PngShotter$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                }
            });
            SafeHandlerThread safeHandlerThread = this.mShotThread;
            if (safeHandlerThread != null) {
                SafeHandlerThreadPoolExecutor.unlockThread(safeHandlerThread);
                this.mShotThread = null;
            }
            Bitmap bitmap = this.mBitmap;
            if (bitmap != null) {
                if (!bitmap.isRecycled()) {
                    this.mBitmap.recycle();
                    System.gc();
                }
                this.mBitmap = null;
            }
            if (this.mBuffer != null) {
                this.mBuffer = null;
            }
            if (i == 0) {
                return this.mSaveResult.get();
            }
            return i;
        }

        public void initBitmapBuffer(int i, int i2) {
            Bitmap bitmap = this.mBitmap;
            if (bitmap == null || bitmap.getWidth() != i || this.mBitmap.getHeight() != i2) {
                this.mBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            }
            ByteBuffer byteBuffer = this.mBuffer;
            if (byteBuffer == null || byteBuffer.capacity() < i * i2 * 4) {
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i * i2 * 4);
                this.mBuffer = byteBufferAllocateDirect;
                this.mTempBuffer = ByteBuffer.allocateDirect(byteBufferAllocateDirect.capacity());
            }
            ByteBuffer byteBuffer2 = this.mBuffer;
            if (byteBuffer2 != null) {
                byteBuffer2.clear();
            }
        }

        public boolean readPixels(int i, int i2) {
            boolean z;
            try {
                synchronized (this.mBuffer) {
                    VideoCatcher.this.mPngShotter.initBitmapBuffer(i, i2);
                    GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, this.mBuffer);
                }
                z = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.VideoCatcher$PngShotter", "readPixels", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                int iGlGetError = GLES20.glGetError();
                if (iGlGetError != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("glReadPixels error ");
                    sb.append(iGlGetError);
                    AVLog.logToIODevice2(6, "VideoCatcher", StringBuilderCache.release(sb), (Throwable) null, 65, 10000);
                }
                z = false;
            }
            try {
                synchronized (this.mFence) {
                    this.mBitmap.copyPixelsFromBuffer(this.mBuffer);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.av.liv2.fi.VideoCatcher$PngShotter", "readPixels", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            if (TextUtils.isEmpty(this.mPngSaveDir)) {
                return z;
            }
            this.mShotThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.VideoCatcher.PngShotter.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws IOException {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(PngShotter.this.mPngSaveDir);
                    sb2.append("/");
                    PngShotter pngShotter = PngShotter.this;
                    int i3 = pngShotter.mCount + 1;
                    pngShotter.mCount = i3;
                    sb2.append(i3);
                    sb2.append(".png");
                    try {
                        File file = new File(sb2.toString());
                        if (file.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        synchronized (PngShotter.this.mFence) {
                            PngShotter.this.mBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        PngShotter pngShotter2 = PngShotter.this;
                        if (pngShotter2.mShouldCatch == pngShotter2.mCount) {
                            pngShotter2.mSaveResult.set(0);
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.av.liv2.fi.VideoCatcher$PngShotter$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                }
            });
            return z;
        }

        public void start(int i, int i2, String str) {
            initBitmapBuffer(i, i2);
            this.mPngSaveDir = str;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LSPngShot@");
            sb.append(hashCode());
            SafeHandlerThread safeHandlerThreadLockThread = SafeHandlerThreadPoolExecutor.lockThread(StringBuilderCache.release(sb));
            this.mShotThread = safeHandlerThreadLockThread;
            ThreadMethodProxy.start(safeHandlerThreadLockThread);
            if (TextUtils.isEmpty(this.mPngSaveDir)) {
                return;
            }
            this.mShotThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.VideoCatcher.PngShotter.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws Exception {
                    try {
                        File file = new File(PngShotter.this.mPngSaveDir);
                        if (file.exists() && file.isFile()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        }
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        if (file.exists()) {
                            if (!file.canWrite()) {
                                throw new Exception(file + " is forbidden to write.");
                            }
                            return;
                        }
                        throw new Exception(file + " doesn't exist.");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.VideoCatcher$PngShotter$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        VideoCatcherCallback videoCatcherCallback = VideoCatcher.this.mCallback;
                        if (videoCatcherCallback != null) {
                            videoCatcherCallback.onError(-5, e.toString());
                        }
                    }
                }
            });
        }
    }

    private String chooseVideoEncode() {
        if (this.mAvailableVideoEncoders == null) {
            String strGetSupportedFormats = this.mVideoEncoderFactory.GetSupportedFormats();
            if (strGetSupportedFormats != null) {
                this.mAvailableVideoEncoders = strGetSupportedFormats.split(Constants.COLON_SEPARATOR);
            } else {
                throw new AndroidRuntimeException("Not found any valid video encoder");
            }
        }
        String str = null;
        if (this.mUseHardwareEncoder) {
            for (String str2 : this.mAvailableVideoEncoders) {
                if (str2.contains("video_enable_accelera=true") && str2.contains("video_type=video/avc")) {
                    str = "video/avc";
                }
            }
            if (str != null) {
                return str;
            }
        }
        String softEncoderCodec = getSoftEncoderCodec();
        AVLog.iow("VideoCatcher", String.format("Hardware video encoder not found, use %s instead.", softEncoderCodec));
        this.mUseHardwareEncoder = false;
        return softEncoderCodec;
    }

    private void setupParameter() {
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null) {
            if (this.mEncodeStreamOpt == null) {
                this.mEncodeStreamOpt = mediaEncodeStream.getParameter();
            }
            this.mEncodeStreamOpt.setString("video_type", chooseVideoEncode());
            this.mEncodeStreamOpt.setBool("video_enable_accelera", this.mUseHardwareEncoder);
            this.mEncodeStreamOpt.setInt("video_width", this.mWidth);
            this.mEncodeStreamOpt.setInt("video_height", this.mHeight);
            this.mEncodeStreamOpt.setInt("video_profileLevel", 3);
            this.mEncodeStreamOpt.setInt("video_fps", this.mFps);
            this.mEncodeStreamOpt.setInt("video_gop", this.mFps * 2);
            this.mEncodeStreamOpt.setInt("video_hard_enc_bitrate_mode", 1);
            this.mEncodeStreamOpt.setInt("configuration_type", 1);
            this.mEncodeStreamOpt.setBool("video_lossless_encode", true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Dump all encodeStream config:");
            sb.append(this.mEncodeStreamOpt.toString());
            AVLog.iod("VideoCatcher", StringBuilderCache.release(sb));
            this.mMediaEncodeStream.setParameter(this.mEncodeStreamOpt);
        }
    }

    public void onCreateEncoderError() {
        String string = this.mEncodeStreamOpt.getString("video_type");
        if (this.mMediaEncodeStream != null) {
            String string2 = this.mEncodeStreamOpt.getString("video_type");
            int i = this.mEncodeStreamOpt.getInt("video_profileLevel");
            if (this.mUseHardwareEncoder) {
                int i2 = 1;
                if (i == 1) {
                    this.mUseHardwareEncoder = false;
                    string2 = getSoftEncoderCodec();
                    i2 = 3;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Video encoder switch to ");
                sb.append(string2);
                sb.append(", hardware ");
                sb.append(this.mUseHardwareEncoder);
                sb.append(", profile ");
                sb.append(i2);
                AVLog.iow("VideoCatcher", StringBuilderCache.release(sb));
                this.mEncodeStreamOpt.setString("video_type", string2);
                this.mEncodeStreamOpt.setBool("video_enable_accelera", this.mUseHardwareEncoder);
                this.mEncodeStreamOpt.setInt("video_profileLevel", i2);
                this.mMediaEncodeStream.setParameter(this.mEncodeStreamOpt);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Video encoder(");
            sb2.append(string);
            sb2.append(") created failed");
            String strRelease = StringBuilderCache.release(sb2);
            AVLog.ioe("VideoCatcher", strRelease);
            VideoCatcherCallback videoCatcherCallback = this.mCallback;
            if (videoCatcherCallback != null) {
                videoCatcherCallback.onError(-4, strRelease);
            }
        }
    }

    public class H264Dumper extends Transport {
        public int codeOnQuit;
        public Object mDumpFence;
        public Thread mDumpThread;
        public ConcurrentLinkedQueue<Transport.MediaPacket> mPacketQueue;
        public boolean mRunning;
        public AtomicInteger mSaveResult;

        @Override // com.ss.avframework.engine.Transport
        public void registerFeedbackObserber(Transport.FeedbackObserver feedbackObserver) {
        }

        @Override // com.ss.avframework.engine.Transport
        public void unRegisterFeedbackObserber(Transport.FeedbackObserver feedbackObserver) {
        }

        public H264Dumper() {
            this.mPacketQueue = new ConcurrentLinkedQueue<>();
            this.mDumpFence = new Object();
            this.mSaveResult = new AtomicInteger(-6);
            this.codeOnQuit = 0;
        }

        @Override // com.ss.avframework.engine.Transport
        public void sendPacket(Transport.MediaPacket mediaPacket) {
            this.mPacketQueue.offer(mediaPacket);
            synchronized (this.mDumpFence) {
                this.mDumpFence.notify();
            }
        }

        @Override // com.ss.avframework.engine.Transport
        public boolean setupUrl(final String str) {
            TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.VideoCatcher.H264Dumper.1
                public CallbackRunnable _d_p;
                public String mH264OutputPath;
                public FileOutputStream mH264OutputStream;

                private void onQuit() throws IOException {
                    if (this.mH264OutputStream != null) {
                        while (!H264Dumper.this.mPacketQueue.isEmpty()) {
                            Transport.MediaPacket mediaPacketPoll = H264Dumper.this.mPacketQueue.poll();
                            if (mediaPacketPoll != null) {
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(this.mH264OutputStream).write(mediaPacketPoll.buffer);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.VideoCatcher$H264Dumper$1", "onQuit", "java/lang/Exception", ProfileManager.VERSION);
                                    VideoCatcherCallback videoCatcherCallback = VideoCatcher.this.mCallback;
                                    if (videoCatcherCallback != null) {
                                        videoCatcherCallback.onError(-5, e.toString());
                                    }
                                }
                            }
                        }
                        try {
                            this.mH264OutputStream.close();
                            H264Dumper.this.mSaveResult.set(0);
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.av.liv2.fi.VideoCatcher$H264Dumper$1", "onQuit", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                        this.mH264OutputStream = null;
                    }
                    if (H264Dumper.this.codeOnQuit != 0) {
                        try {
                            File file = new File(this.mH264OutputPath);
                            if (file.exists() && file.isFile()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                            }
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.av.liv2.fi.VideoCatcher$H264Dumper$1", "onQuit", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        }
                    }
                }

                private boolean onStart() throws Exception {
                    try {
                        File file = new File(this.mH264OutputPath);
                        String parent = file.getParent();
                        File file2 = new File(parent);
                        if (!file2.exists()) {
                            file2.mkdirs();
                        }
                        if (file2.exists()) {
                            if (file2.canWrite()) {
                                if (file.exists() && file.isFile()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                }
                                this.mH264OutputStream = new FileOutputStream(file, false);
                                return true;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(parent);
                            sb.append(" is forbidden to write.");
                            throw new Exception(StringBuilderCache.release(sb));
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(parent);
                        sb2.append(" doesn't exist.");
                        throw new Exception(StringBuilderCache.release(sb2));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.VideoCatcher$H264Dumper$1", "ost", "java/lang/Exception", ProfileManager.VERSION);
                        FileOutputStream fileOutputStream = this.mH264OutputStream;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.av.liv2.fi.VideoCatcher$H264Dumper$1", "ost", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                            this.mH264OutputStream = null;
                        }
                        VideoCatcherCallback videoCatcherCallback = VideoCatcher.this.mCallback;
                        if (videoCatcherCallback != null) {
                            videoCatcherCallback.onError(-5, e.toString());
                        }
                        return false;
                    }
                }

                @Override // java.lang.Runnable
                public void run() throws IOException {
                    FileOutputStream fileOutputStream;
                    this.mH264OutputPath = str;
                    H264Dumper.this.mRunning = onStart();
                    while (true) {
                        H264Dumper h264Dumper = H264Dumper.this;
                        if (h264Dumper.mRunning) {
                            if (h264Dumper.mPacketQueue.isEmpty()) {
                                try {
                                    synchronized (H264Dumper.this.mDumpFence) {
                                        H264Dumper.this.mDumpFence.wait();
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.VideoCatcher$H264Dumper$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    VideoCatcherCallback videoCatcherCallback = VideoCatcher.this.mCallback;
                                    if (videoCatcherCallback != null) {
                                        videoCatcherCallback.onError(-5, e.toString());
                                    }
                                }
                            }
                            Transport.MediaPacket mediaPacketPoll = H264Dumper.this.mPacketQueue.poll();
                            if (mediaPacketPoll != null && (fileOutputStream = this.mH264OutputStream) != null) {
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream).write(mediaPacketPoll.buffer);
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.av.liv2.fi.VideoCatcher$H264Dumper$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    VideoCatcherCallback videoCatcherCallback2 = VideoCatcher.this.mCallback;
                                    if (videoCatcherCallback2 != null) {
                                        videoCatcherCallback2.onError(-5, e2.toString());
                                    }
                                }
                            }
                        } else {
                            onQuit();
                            return;
                        }
                    }
                }
            });
            this.mDumpThread = transmitThread;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LSDumpH264@");
            sb.append(this.mDumpThread.hashCode());
            ThreadMethodProxy.setName(transmitThread, StringBuilderCache.release(sb));
            ThreadMethodProxy.start(this.mDumpThread);
            return true;
        }

        public int stop(int i) {
            this.mRunning = false;
            this.codeOnQuit = i;
            synchronized (this.mDumpFence) {
                this.mDumpFence.notifyAll();
            }
            try {
                ThreadMethodProxy.join(this.mDumpThread, 5000L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.VideoCatcher$H264Dumper", "sto", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.mDumpThread = null;
            if (i == 0) {
                this.codeOnQuit = this.mSaveResult.get();
            } else {
                this.codeOnQuit = i;
            }
            return this.codeOnQuit;
        }
    }

    public int stop(int i) {
        VideoTrack videoTrack;
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null) {
            mediaEncodeStream.stop();
        }
        MediaEncodeStream mediaEncodeStream2 = this.mMediaEncodeStream;
        if (mediaEncodeStream2 != null && (videoTrack = this.mVideoTrack) != null) {
            mediaEncodeStream2.removeTrack(videoTrack);
        }
        H264Dumper h264Dumper = this.mH264Dumper;
        if (h264Dumper != null) {
            i = h264Dumper.stop(i);
            this.mH264Dumper = null;
        }
        TEBundle tEBundle = this.mEncodeStreamOpt;
        if (tEBundle != null) {
            tEBundle.release();
            this.mEncodeStreamOpt = null;
        }
        MediaEncodeStream mediaEncodeStream3 = this.mMediaEncodeStream;
        if (mediaEncodeStream3 != null) {
            mediaEncodeStream3.registerObserver(null);
            this.mMediaEncodeStream.release();
            this.mMediaEncodeStream = null;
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
        ExternalVideoCapturer externalVideoCapturer = this.mVideoCapturer;
        if (externalVideoCapturer != null) {
            externalVideoCapturer.stop();
            this.mVideoCapturer.release();
            this.mVideoCapturer = null;
        }
        VideoTrack videoTrack2 = this.mVideoTrack;
        if (videoTrack2 != null) {
            videoTrack2.release();
            this.mVideoTrack = null;
        }
        PngShotter pngShotter = this.mPngShotter;
        if (pngShotter != null) {
            i = pngShotter.stop(i);
            this.mPngShotter = null;
        }
        this.mStarted.set(false);
        return i;
    }

    public void onFrame(VideoFrame videoFrame) {
        boolean z;
        if (this.mMode == 0) {
            VideoFrame.Buffer buffer = videoFrame.getBuffer();
            if (!(buffer instanceof VideoFrame.TextureBuffer)) {
                VideoCatcherCallback videoCatcherCallback = this.mCallback;
                if (videoCatcherCallback != null) {
                    videoCatcherCallback.onError(-4, "Video frame type not supported.");
                    return;
                }
                return;
            }
            int width = buffer.getWidth();
            int height = buffer.getHeight();
            if (width == this.mWidth && height == this.mHeight) {
                if (this.mVideoCapturer != null) {
                    VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) buffer;
                    VideoFrame.TextureBuffer.Type type = textureBuffer.getType();
                    float[] fArrConvertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(textureBuffer.getTransformMatrix());
                    ExternalVideoCapturer externalVideoCapturer = this.mVideoCapturer;
                    int textureId = textureBuffer.getTextureId();
                    if (type == VideoFrame.TextureBuffer.Type.OES) {
                        z = true;
                    } else {
                        z = false;
                    }
                    externalVideoCapturer.pushVideoFrame(textureId, z, width, height, 0, fArrConvertMatrixFromAndroidGraphicsMatrix, videoFrame.getTimestampNs() / 1000, null, TimeUtils.currentTimeMs(), null);
                    return;
                }
                return;
            }
            VideoCatcherCallback videoCatcherCallback2 = this.mCallback;
            if (videoCatcherCallback2 == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Video frame size (");
            sb.append(width);
            sb.append(", ");
            sb.append(height);
            sb.append(") does not match the init size (");
            sb.append(this.mWidth);
            sb.append(", ");
            sb.append(this.mHeight);
            sb.append(")");
            videoCatcherCallback2.onError(-4, StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer.VideoCapturerObserver
    public void onVideoCaptureError(int i, Exception exc) {
        VideoCatcherCallback videoCatcherCallback = this.mCallback;
        if (videoCatcherCallback != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVideoCaptureError: ");
            sb.append(i);
            sb.append(", ");
            sb.append(exc.toString());
            videoCatcherCallback.onError(-3, StringBuilderCache.release(sb));
        }
    }

    public void readPixels(int i, int i2) {
        PngShotter pngShotter;
        if (this.mMode == 1 && (pngShotter = this.mPngShotter) != null) {
            this.mWidth = i;
            this.mHeight = i2;
            if (pngShotter.readPixels(i, i2) && this.mCallback != null) {
                this.mPngShotter.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.VideoCatcher.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        VideoCatcher videoCatcher = VideoCatcher.this;
                        if (videoCatcher.mCallback.onCatchedBuffer(videoCatcher)) {
                            VideoCatcher.this.mPngShotter.mSaveResult.set(0);
                        }
                    }
                });
            }
        }
    }

    public byte[] getCompressedStream(int i, int i2, float f) throws IOException {
        ByteBuffer pixelBuffer = getPixelBuffer();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i * i2 * 4);
        Bitmap bitmap = this.reusableBitmap;
        if (bitmap == null || bitmap.getWidth() != this.mWidth || this.reusableBitmap.getHeight() != this.mHeight) {
            Bitmap bitmap2 = this.reusableBitmap;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.reusableBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(this.mWidth, this.mHeight, Bitmap.Config.ARGB_8888);
        }
        this.reusableBitmap.copyPixelsFromBuffer(pixelBuffer);
        Bitmap bitmap3 = this.compressedBitmap;
        if (bitmap3 == null || bitmap3.getWidth() != i || this.compressedBitmap.getHeight() != i2) {
            Bitmap bitmap4 = this.compressedBitmap;
            if (bitmap4 != null) {
                bitmap4.recycle();
            }
            this.compressedBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        }
        new Canvas(this.compressedBitmap).drawBitmap(this.reusableBitmap, (Rect) null, new RectF(0.0f, 0.0f, i, i2), (Paint) null);
        this.compressedBitmap.compress(Bitmap.CompressFormat.JPEG, (int) (f * 100.0f), byteArrayOutputStream);
        try {
            byteArrayOutputStream.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.VideoCatcher", "gcom60str1", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.avframework.engine.MediaEncodeStream.Observer
    public void onMediaEncodeStreamEvent(final int i, final int i2, final long j, final String str) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.VideoCatcher.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int i3 = i;
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 == 5) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Video encoder format changed: code1 ");
                            sb.append(i);
                            sb.append(", code2 ");
                            sb.append(i2);
                            sb.append(", code3 ");
                            sb.append(j);
                            sb.append(", msg \"");
                            sb.append(str);
                            sb.append("\"");
                            AVLog.iow("VideoCatcher", StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    VideoCatcher.this.onCreateEncoderError();
                    return;
                }
                AVLog.iod("VideoCatcher", "Video encoder created");
            }
        });
    }

    public void start(boolean z, int i, int i2, VideoCatcherCallback videoCatcherCallback, Object obj, Handler handler) {
        start(1, z, i, i2, 0, 0, false, null, videoCatcherCallback, obj, null, handler);
    }

    public void start(int i, boolean z, int i2, int i3, int i4, int i5, boolean z2, String str, VideoCatcherCallback videoCatcherCallback, Object obj, MediaEngineFactory mediaEngineFactory, Handler handler) {
        if (this.mStarted.get()) {
            if (videoCatcherCallback != null) {
                videoCatcherCallback.onError(-2, "Video catching already started.");
                return;
            }
            return;
        }
        this.mStarted.set(true);
        if (i2 > 0 && i3 > 0 && handler != null) {
            this.mMode = i;
            this.mWidth = i2;
            this.mHeight = i3;
            this.mFps = i4;
            this.mCallback = videoCatcherCallback;
            this.mHandler = handler;
            this.mIsEffect = z;
            this.mOriginCallback = obj;
            if (i == 0) {
                if (i4 > 0 && !TextUtils.isEmpty(str) && mediaEngineFactory != null) {
                    ExternalVideoCapturer externalVideoCapturer = new ExternalVideoCapturer(this, handler);
                    this.mVideoCapturer = externalVideoCapturer;
                    this.mVideoTrack = mediaEngineFactory.createVideoTrack(externalVideoCapturer);
                    this.mUseHardwareEncoder = z2;
                    this.mVideoEncoderFactory = new DefaultVideoEncoderFactory();
                    this.mAudioEncoderFactory = new DefaultAudioEncoderFactory();
                    this.mH264Dumper = new H264Dumper();
                    MediaEncodeStream mediaEncodeStreamCreateMediaEncodeStream = mediaEngineFactory.createMediaEncodeStream(this.mVideoEncoderFactory, this.mAudioEncoderFactory);
                    this.mMediaEncodeStream = mediaEncodeStreamCreateMediaEncodeStream;
                    mediaEncodeStreamCreateMediaEncodeStream.setupTransport(this.mH264Dumper);
                    this.mMediaEncodeStream.registerObserver(this);
                    this.mMediaEncodeStream.start();
                    setupParameter();
                    this.mH264Dumper.setupUrl(str);
                    this.mMediaEncodeStream.addTrack(this.mVideoTrack);
                    this.mVideoCapturer.start(this.mWidth, this.mHeight, this.mFps);
                    return;
                }
                if (videoCatcherCallback != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Param error: mode ");
                    sb.append(i);
                    sb.append(",fps ");
                    sb.append(i4);
                    sb.append(", outputPath ");
                    sb.append(str);
                    sb.append(", MediaEngineFactory ");
                    sb.append(mediaEngineFactory);
                    videoCatcherCallback.onError(-1, StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            PngShotter pngShotter = new PngShotter();
            this.mPngShotter = pngShotter;
            pngShotter.setShouldCatch(i5);
            this.mPngShotter.start(this.mWidth, this.mHeight, str);
            return;
        }
        if (videoCatcherCallback != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Param error: mode ");
            sb2.append(i);
            sb2.append(", width ");
            sb2.append(i2);
            sb2.append(", height ");
            sb2.append(i3);
            sb2.append(", handler ");
            sb2.append(handler);
            videoCatcherCallback.onError(-1, StringBuilderCache.release(sb2));
        }
    }
}
