package com.ss.bytertc.audio.device.hwearback;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.RXLogging;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes41.dex */
public class SlientPlayer {
    public boolean mIsPlaying;
    public PlaybackThread mPlaybackThread;
    public boolean mRequireDeepBuffer;
    public AudioTrack mTrack;
    public int mSampleRate = 44100;
    public int mChannelConfig = 12;
    public int mAudioFormat = 2;
    public int mTrackBufSize = AudioTrack.getMinBufferSize(44100, 12, 2);

    public boolean isPlaying() {
        return this.mIsPlaying;
    }

    public void stop() {
        PlaybackThread playbackThread = this.mPlaybackThread;
        if (playbackThread != null) {
            this.mIsPlaying = false;
            playbackThread.closeThread();
            this.mPlaybackThread = null;
        }
    }

    /* loaded from: classes43.dex */
    public class PlaybackThread extends TransmitThread {
        public CallbackRunnable _d_p;
        public boolean isStop;

        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_ss_bytertc_audio_device_hwearback_SlientPlayer$PlaybackThread_fork_by_async_run();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        public synchronized void closeThread() {
            try {
                notify();
                this.isStop = true;
                interrupt();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.hwe.sli8", "cloth", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public void com_ss_bytertc_audio_device_hwearback_SlientPlayer$PlaybackThread_fork_by_async_run() throws UnsupportedOperationException, IllegalStateException {
            AudioTrack audioTrack;
            try {
                if (SlientPlayer.this.mRequireDeepBuffer && Build.VERSION.SDK_INT >= 26) {
                    AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(SlientPlayer.this.mSampleRate).setChannelMask(SlientPlayer.this.mChannelConfig).setEncoding(SlientPlayer.this.mAudioFormat).build();
                    audioTrack = new AudioTrack.Builder().setAudioFormat(audioFormatBuild).setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(3).build()).setBufferSizeInBytes(SlientPlayer.this.mTrackBufSize).setPerformanceMode(2).build();
                } else {
                    SlientPlayer slientPlayer = SlientPlayer.this;
                    audioTrack = new AudioTrack(3, slientPlayer.mSampleRate, slientPlayer.mChannelConfig, slientPlayer.mAudioFormat, slientPlayer.mTrackBufSize, 1);
                }
                audioTrack.play();
                int i = SlientPlayer.this.mTrackBufSize;
                byte[] bArr = new byte[i];
                while (!this.isStop && !isInterrupted()) {
                    try {
                        audioTrack.write(bArr, 0, i);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.hwe.sli8", "com_ss_bytertc_audio_device_hwearback_SlientPlayer$PlaybackThread_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                audioTrack.stop();
                audioTrack.flush();
                audioTrack.release();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.au.dev.hwe.sli8", "com_ss_bytertc_audio_device_hwearback_SlientPlayer$PlaybackThread_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SlientPlayer createAudioTrack has exception: ");
                sb.append(Log.getStackTraceString(e2));
                RXLogging.w("SlientPlayer", StringBuilderCache.release(sb));
            }
        }

        public PlaybackThread() {
        }
    }

    public void play() {
        if (!this.mIsPlaying && this.mPlaybackThread == null) {
            this.mIsPlaying = true;
            PlaybackThread playbackThread = new PlaybackThread();
            this.mPlaybackThread = playbackThread;
            ThreadMethodProxy.start(playbackThread);
        }
    }

    public void setRequireDeepBuffer(boolean z) {
        this.mRequireDeepBuffer = z;
    }

    public void setSampleRate(int i) {
        this.mSampleRate = i;
    }
}
