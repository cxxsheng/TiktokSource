package com.ss.avframework.effect;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.utils.AVLog;
import java.io.File;
import java.nio.Buffer;

/* loaded from: classes8.dex */
public class NativeAudioStrange extends IAudioStrangeVoice {
    public int mChannel;
    public long mNativeObj;
    public AudioDeviceModule.AudioRenderSink mPlayer;
    public boolean mRelease;
    public int mSampleHz;

    private native long nativeCreate(int i, int i2, String str, String str2);

    private native int nativeProcess(long j, Buffer buffer, int i, int i2, int i3, long j2);

    private native void nativeRelease(long j);

    private native int nativeUpdateResource(long j, String str, String str2);

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public int setAudioStrangeResource(String str) {
        return -1;
    }

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public void release() {
        super.release();
        if (this.mPlayInVoipMode) {
            this.mPlayer.openForceMediaMode(Boolean.TRUE);
        }
        this.mPlayer = null;
        this.mRelease = true;
        synchronized (this) {
            long j = this.mNativeObj;
            if (j != 0) {
                nativeRelease(j);
            }
        }
    }

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public void setEnable(boolean z) {
        if (!this.mRelease) {
            super.setEnable(z);
            if (!isEnable()) {
                synchronized (this) {
                    long j = this.mNativeObj;
                    if (j != 0) {
                        nativeRelease(j);
                        this.mNativeObj = 0L;
                    }
                }
                return;
            }
            long jNativeCreate = nativeCreate(this.mSampleHz, this.mChannel, null, null);
            this.mNativeObj = jNativeCreate;
            if (jNativeCreate == 0) {
                AVLog.ioe("NativeAudioStrange", "Create strange error.");
            }
        }
    }

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public void enablePlayerMode(boolean z, boolean z2) {
        this.mIsPlayerMode = z;
        this.mPlayInVoipMode = z2;
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.mPlayer;
        if (audioRenderSink != null) {
            if (z2) {
                audioRenderSink.openForceMediaMode(Boolean.valueOf(!z));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isEnable()");
            sb.append(isEnable());
            sb.append(", enablePlayerMode enable:");
            sb.append(z);
            AVLog.ioi("AudioStrangeVoice", StringBuilderCache.release(sb));
            if (isEnable()) {
                if (this.mIsPlayerMode) {
                    this.mPlayer.start();
                } else {
                    this.mPlayer.stop();
                }
            }
        }
    }

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public int setAudioStrangeResource(String str, String str2) {
        if (str2 == null) {
            if (!TextUtils.isEmpty(str)) {
                str2 = new File(str).getParent();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Using ");
            sb.append(str2);
            sb.append(" as search path");
            AVLog.iow("NativeAudioStrange", StringBuilderCache.release(sb));
        }
        if (!TextUtils.isEmpty(str) && !new File(str).canRead()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Resource ");
            sb2.append(str);
            sb2.append("invalid.");
            AVLog.iow("NativeAudioStrange", StringBuilderCache.release(sb2));
            return -1;
        }
        synchronized (this) {
            long j = this.mNativeObj;
            if (j == 0) {
                return -1;
            }
            return nativeUpdateResource(j, str, str2);
        }
    }

    public NativeAudioStrange(AudioDeviceModule.AudioRenderSink audioRenderSink, int i, int i2) {
        this.mSampleHz = i;
        this.mChannel = i2;
        this.mPlayer = audioRenderSink;
    }

    @Override // com.ss.avframework.effect.IAudioStrangeVoice
    public Buffer process(Buffer buffer, int i, int i2, int i3, long j) {
        AudioDeviceModule.AudioRenderSink audioRenderSink;
        if (!isEnable()) {
            return buffer;
        }
        synchronized (this) {
            long j2 = this.mNativeObj;
            if (j2 != 0) {
                if (nativeProcess(j2, buffer, i, i2, i3, j) != 0) {
                    return buffer;
                }
                if (this.mIsPlayerMode && (audioRenderSink = this.mPlayer) != null) {
                    audioRenderSink.onData(buffer, i, i2, i3, j);
                }
            }
            return buffer;
        }
    }
}
