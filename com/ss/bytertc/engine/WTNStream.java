package com.ss.bytertc.engine;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.adapter.VideoSinkAdapter;
import com.ss.bytertc.engine.data.ReturnStatus;
import com.ss.bytertc.engine.handler.NativeWTNStreamEventHandler;
import com.ss.bytertc.engine.utils.LogUtil;
import com.ss.bytertc.engine.video.IVideoSink;
import com.ss.bytertc.engine.video.RemoteVideoSinkConfig;
import com.ss.bytertc.engine.video.VideoRenderColorFilter;
import java.nio.ByteBuffer;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes8.dex */
public class WTNStream implements IWTNStream {
    public final ReentrantReadWriteLock.ReadLock mJniReadLock;
    public final ReentrantReadWriteLock.WriteLock mJniWriteLock;
    public NativeWTNStreamEventHandler mNativeHandler;
    public long mNativeWTNStream;
    public long mNativeWTNStreamEventHandlerPtr;
    public final ReentrantReadWriteLock mReadWriteLock;
    public IWTNStreamEventHandler mWTNStreamEventHandler;

    public IWTNStreamEventHandler getWTNStreamEventHandler() {
        return this.mWTNStreamEventHandler;
    }

    public void destroy() {
        this.mJniWriteLock.lock();
        try {
            long j = this.mNativeWTNStream;
            if (j != 0) {
                NativeWTNStreamFunctions.nativeRegisterWTNAudioFrameObserver(j, null);
                NativeWTNStreamFunctions.nativeSetWTNStreamEventHandler(this.mNativeWTNStream, null);
                NativeWTNStreamFunctions.nativeDestroy(this.mNativeWTNStream);
                this.mNativeWTNStream = 0L;
            }
            long j2 = this.mNativeWTNStreamEventHandlerPtr;
            if (j2 != 0) {
                NativeWTNStreamFunctions.nativeReleaseWTNStreamEventHandler(j2);
                this.mNativeWTNStreamEventHandlerPtr = 0L;
            }
        } finally {
            this.mJniWriteLock.unlock();
        }
    }

    public WTNStream(long j) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.mJniWriteLock = reentrantReadWriteLock.writeLock();
        this.mNativeWTNStream = j;
        this.mNativeHandler = new NativeWTNStreamEventHandler(this);
    }

    @Override // com.ss.bytertc.engine.IWTNStream
    public void enableWTNRemoteAudioFrameCallback(boolean z) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeWTNStream == 0) {
                LogUtil.e("WTNStream", "native engine is invalid, enableWTNRemoteAudioFrameCallback failed.");
            }
            LogUtil.d("WTNStream", "enableWTNRemoteAudioFrameCallback...");
            NativeWTNStreamFunctions.nativeEnableWTNRemoteAudioFrameCallback(this.mNativeWTNStream, z);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IWTNStream
    public int registerWTNAudioFrameObserver(IWTNAudioFrameObserver iWTNAudioFrameObserver) {
        int iNativeRegisterWTNAudioFrameObserver;
        this.mJniReadLock.lock();
        try {
            if (this.mNativeWTNStream == 0) {
                LogUtil.e("WTNStream", "native engine is invalid, registerWTNAudioFrameObserver failed.");
                iNativeRegisterWTNAudioFrameObserver = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                LogUtil.d("WTNStream", "registerWTNAudioFrameObserver...");
                iNativeRegisterWTNAudioFrameObserver = NativeWTNStreamFunctions.nativeRegisterWTNAudioFrameObserver(this.mNativeWTNStream, iWTNAudioFrameObserver);
            }
            return iNativeRegisterWTNAudioFrameObserver;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IWTNStream
    public int setWTNStreamEventHandler(IWTNStreamEventHandler iWTNStreamEventHandler) {
        NativeWTNStreamEventHandler nativeWTNStreamEventHandler;
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeWTNStream;
            if (j == 0) {
                LogUtil.e("WTNStream", "native WTNStream is invalid, setWTNStreamEventHandler failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            this.mWTNStreamEventHandler = iWTNStreamEventHandler;
            long j2 = this.mNativeWTNStreamEventHandlerPtr;
            if (iWTNStreamEventHandler == null) {
                nativeWTNStreamEventHandler = null;
            } else {
                nativeWTNStreamEventHandler = this.mNativeHandler;
            }
            this.mNativeWTNStreamEventHandlerPtr = NativeWTNStreamFunctions.nativeSetWTNStreamEventHandler(j, nativeWTNStreamEventHandler);
            if (j2 != 0) {
                NativeWTNStreamFunctions.nativeReleaseWTNStreamEventHandler(j2);
            }
            this.mJniReadLock.unlock();
            return 0;
        } catch (Throwable th) {
            this.mJniReadLock.unlock();
            throw th;
        }
    }

    @Override // com.ss.bytertc.engine.IWTNStream
    public int stopPlayWTN(String str) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeWTNStream == 0) {
                LogUtil.e("WTNStream", "native WTNStream is invalid, stopPlayWTN failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopPlayWTN...public stream id: ");
            sb.append(str);
            LogUtil.d("WTNStream", StringBuilderCache.release(sb));
            return NativeWTNStreamFunctions.nativeStopPlayWTN(this.mNativeWTNStream, str);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IWTNStream
    public int stopPushWTN(String str) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeWTNStream == 0) {
                LogUtil.e("WTNStream", "native WTNStream is invalid, stopPushWTN failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopPushWTN...public stream id: ");
            sb.append(str);
            LogUtil.d("WTNStream", StringBuilderCache.release(sb));
            return NativeWTNStreamFunctions.nativeStopPushWTN(this.mNativeWTNStream, str);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IWTNStream
    public int muteWTNLocalAudio(String str, boolean z) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeWTNStream == 0) {
                LogUtil.e("WTNStream", "native WTNStream is invalid, muteWTNLocalAudio failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("muteWTNLocalAudio...public stream id: ");
            sb.append(str);
            sb.append(", mute: ");
            sb.append(z);
            LogUtil.d("WTNStream", StringBuilderCache.release(sb));
            return NativeWTNStreamFunctions.nativeMuteWTNLocalAudio(this.mNativeWTNStream, str, z);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IWTNStream
    public int muteWTNLocalVideo(String str, boolean z) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeWTNStream == 0) {
                LogUtil.e("WTNStream", "native WTNStream is invalid, muteWTNLocalVideo failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("muteWTNLocalVideo...public stream id: ");
            sb.append(str);
            sb.append(", mute: ");
            sb.append(z);
            LogUtil.d("WTNStream", StringBuilderCache.release(sb));
            return NativeWTNStreamFunctions.nativeMuteWTNLocalVideo(this.mNativeWTNStream, str, z);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IWTNStream
    public int muteWTNRemoteAudio(String str, boolean z) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeWTNStream == 0) {
                LogUtil.e("WTNStream", "native WTNStream is invalid, muteWTNRemoteAudio failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("muteWTNRemoteAudio...public stream id: ");
            sb.append(str);
            sb.append(", mute: ");
            sb.append(z);
            LogUtil.d("WTNStream", StringBuilderCache.release(sb));
            return NativeWTNStreamFunctions.nativeMuteWTNRemoteAudio(this.mNativeWTNStream, str, z);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IWTNStream
    public int muteWTNRemoteVideo(String str, boolean z) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeWTNStream == 0) {
                LogUtil.e("WTNStream", "native WTNStream is invalid, muteWTNRemoteVideo failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("muteWTNRemoteVideo...public stream id: ");
            sb.append(str);
            sb.append(", mute: ");
            sb.append(z);
            LogUtil.d("WTNStream", StringBuilderCache.release(sb));
            return NativeWTNStreamFunctions.nativeMuteWTNRemoteVideo(this.mNativeWTNStream, str, z);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IWTNStream
    public int setWTNRemoteAudioPlaybackVolume(String str, int i) {
        int iNativeSetWTNRemoteAudioPlaybackVolume;
        this.mJniReadLock.lock();
        try {
            if (this.mNativeWTNStream == 0) {
                LogUtil.e("WTNStream", "native engine is invalid, setWTNRemoteAudioPlaybackVolume failed.");
                iNativeSetWTNRemoteAudioPlaybackVolume = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setWTNRemoteAudioPlaybackVolume...public stream id: ");
                sb.append(str);
                sb.append(", volume: ");
                sb.append(i);
                LogUtil.d("WTNStream", StringBuilderCache.release(sb));
                iNativeSetWTNRemoteAudioPlaybackVolume = NativeWTNStreamFunctions.nativeSetWTNRemoteAudioPlaybackVolume(this.mNativeWTNStream, str, i);
            }
            return iNativeSetWTNRemoteAudioPlaybackVolume;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IWTNStream
    public int setWTNRemoteVideoCanvas(String str, VideoCanvas videoCanvas) {
        int iNativeSetWTNRemoteVideoCanvas;
        this.mJniReadLock.lock();
        try {
            if (this.mNativeWTNStream == 0) {
                LogUtil.e("WTNStream", "native engine is invalid, setWTNRemoteVideoCanvas failed.");
                iNativeSetWTNRemoteVideoCanvas = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setWTNRemoteVideoCanvas...public stream id: ");
                sb.append(str);
                LogUtil.d("WTNStream", StringBuilderCache.release(sb));
                iNativeSetWTNRemoteVideoCanvas = NativeWTNStreamFunctions.nativeSetWTNRemoteVideoCanvas(this.mNativeWTNStream, str, videoCanvas.renderView, videoCanvas.renderSurface, videoCanvas.renderMode, videoCanvas.backgroundColor, videoCanvas.renderRotation.value());
            }
            return iNativeSetWTNRemoteVideoCanvas;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IWTNStream
    public int setWTNRemoteVideoRenderColorFilter(String str, VideoRenderColorFilter videoRenderColorFilter) {
        int iNativeSetWTNRemoteVideoRenderColorFilter;
        this.mJniReadLock.lock();
        try {
            if (this.mNativeWTNStream == 0) {
                LogUtil.e("WTNStream", "native engine is invalid, SetWTNRemoteVideoRenderColorFilter failed.");
            }
            LogUtil.d("WTNStream", "SetWTNRemoteVideoRenderColorFilter...");
            Bitmap bitmap = videoRenderColorFilter.lut;
            if (bitmap == null) {
                iNativeSetWTNRemoteVideoRenderColorFilter = NativeWTNStreamFunctions.nativeSetWTNRemoteVideoRenderColorFilter(this.mNativeWTNStream, str, null, 0, 0, videoRenderColorFilter.strength);
            } else {
                int width = bitmap.getWidth();
                int height = videoRenderColorFilter.lut.getHeight();
                int i = width * height;
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i * 4);
                int[] iArr = new int[i];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(videoRenderColorFilter.lut, iArr, 0, width, 0, 0, width, height);
                for (int i2 = 0; i2 < i; i2++) {
                    int i3 = iArr[i2];
                    byteBufferAllocateDirect.put((byte) ((i3 >> 16) & 255));
                    byteBufferAllocateDirect.put((byte) ((i3 >> 8) & 255));
                    byteBufferAllocateDirect.put((byte) (i3 & 255));
                    byteBufferAllocateDirect.put((byte) ((i3 >> 24) & 255));
                }
                byteBufferAllocateDirect.rewind();
                iNativeSetWTNRemoteVideoRenderColorFilter = NativeWTNStreamFunctions.nativeSetWTNRemoteVideoRenderColorFilter(this.mNativeWTNStream, str, byteBufferAllocateDirect, width, height, videoRenderColorFilter.strength);
            }
            return iNativeSetWTNRemoteVideoRenderColorFilter;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IWTNStream
    public int setWTNRemoteVideoSink(String str, IVideoSink iVideoSink, RemoteVideoSinkConfig remoteVideoSinkConfig) {
        VideoSinkAdapter videoSinkAdapter;
        int iNativeSetWTNRemoteVideoSink;
        this.mJniReadLock.lock();
        try {
            if (this.mNativeWTNStream == 0) {
                LogUtil.e("WTNStream", "native engine is invalid, setWTNRemoteVideoSink failed.");
                iNativeSetWTNRemoteVideoSink = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setWTNRemoteVideoSink...public stream id: ");
                sb.append(str);
                LogUtil.d("WTNStream", StringBuilderCache.release(sb));
                if (iVideoSink == null) {
                    videoSinkAdapter = null;
                } else {
                    videoSinkAdapter = new VideoSinkAdapter(iVideoSink);
                }
                iNativeSetWTNRemoteVideoSink = NativeWTNStreamFunctions.nativeSetWTNRemoteVideoSink(this.mNativeWTNStream, str, videoSinkAdapter, remoteVideoSinkConfig.pixelFormat.value(), remoteVideoSinkConfig.position.getValue(), remoteVideoSinkConfig.applyRotation.getValue(), remoteVideoSinkConfig.mirrorType.getValue());
            }
            return iNativeSetWTNRemoteVideoSink;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IWTNStream
    public int sendPublicStreamSEIMessage(String str, int i, byte[] bArr, int i2) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeWTNStream;
            if (j == 0) {
                LogUtil.e("WTNStream", "native WTNStream is invalid, sendPublicStreamSEIMessage failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            return NativeWTNStreamFunctions.nativeSendPublicStreamSEIMessage(j, str, i, bArr, i2);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IWTNStream
    public int startPlayWTN(String str, String str2, boolean z, boolean z2) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeWTNStream == 0) {
                LogUtil.e("WTNStream", "native WTNStream is invalid, startPlayWTN failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startPlayWTN...public stream id: ");
            sb.append(str);
            sb.append(", videoMute: ");
            sb.append(z);
            sb.append(", audioMute: ");
            sb.append(z2);
            LogUtil.d("WTNStream", StringBuilderCache.release(sb));
            return NativeWTNStreamFunctions.nativeStartPlayWTN(this.mNativeWTNStream, str, str2, z, z2);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IWTNStream
    public int startPushWTN(String str, String str2, boolean z, boolean z2) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeWTNStream == 0) {
                LogUtil.e("WTNStream", "native WTNStream is invalid, startPushWTN failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startPushWTN...public stream id: ");
            sb.append(str);
            sb.append(", videoMute: ");
            sb.append(z);
            sb.append(", audioMute: ");
            sb.append(z2);
            LogUtil.d("WTNStream", StringBuilderCache.release(sb));
            return NativeWTNStreamFunctions.nativeStartPushWTN(this.mNativeWTNStream, str, str2, z, z2);
        } finally {
            this.mJniReadLock.unlock();
        }
    }
}
