package com.ss.avframework.livestreamv2.player;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.Receiver;
import com.ss.avframework.livestreamv2.core.AudioDeviceControl;
import com.ss.avframework.livestreamv2.core.IAudioDeviceControl;
import com.ss.avframework.player.AVPlayerBase;
import com.ss.avframework.player.IAVPlayer;
import com.ss.avframework.receiver.NativeReceiver;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.MiscUtils;
import com.ss.avframework.utils.SafeHandlerThread;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.ThreadUtils;
import com.ss.avframework.utils.TimeUtils;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class AVPlayer extends AVPlayerBase {
    public final int STATUS_ERROR;
    public final int STATUS_INIT;
    public final int STATUS_PAUSE;
    public final int STATUS_PREPARED;
    public final int STATUS_RELEASE;
    public final int STATUS_STARTED;
    public final int STATUS_STOP;
    public int mAudioBufferSize;
    public IAudioDeviceControl.IAudioTrack mAudioTrack;
    public ByteBuffer mBuffer;
    public ByteBuffer mBufferMute;
    public int mChannels;
    public long mConnectTimeoutMs;
    public Runnable mConsumerAudioBufferRunnable;
    public IAudioDeviceControl mControl;
    public boolean mHaveControl;
    public long mPauseCostTimeMs;
    public SafeHandlerThread mPlayerThread;
    public long mProgressMs;
    public Receiver mReceiver;
    public int mReconnectCounts;
    public long mReconnectDelayMaxMs;
    public int mSampleHz;
    public long mStartPlayerTimeMs;
    public int mStatus;
    public ThreadUtils.ThreadChecker mThreadCheck;
    public long mTotalDurationMs;
    public String mUrl;

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public float getVolume() {
        IAudioDeviceControl.IAudioTrack iAudioTrack = this.mAudioTrack;
        if (iAudioTrack != null) {
            return iAudioTrack.getVolume();
        }
        return 0.0f;
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public boolean isPlaying() {
        if (this.mStatus == 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void pause() {
        this.mPlayerThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.player.AVPlayer.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AVPlayer aVPlayer = AVPlayer.this;
                if (aVPlayer.mStatus == 3) {
                    aVPlayer.mStatus = 5;
                    aVPlayer.mPauseCostTimeMs = System.currentTimeMillis();
                    AVPlayer aVPlayer2 = AVPlayer.this;
                    aVPlayer2.mPlayerThread.removeCallbacks(aVPlayer2.mConsumerAudioBufferRunnable);
                    AVPlayer.this.onPause(null, 0);
                    IAudioDeviceControl.IAudioTrack iAudioTrack = AVPlayer.this.mAudioTrack;
                    if (iAudioTrack != null) {
                        iAudioTrack.stop();
                    }
                }
            }
        });
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void prepare() {
        ThreadUtils.invokeAtFrontUninterruptibly(this.mPlayerThread.getHandler(), new Runnable() { // from class: com.ss.avframework.livestreamv2.player.AVPlayer.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AVPlayer.this.prepareOnThread();
            }
        });
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void prepareAsync() {
        this.mPlayerThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.player.AVPlayer.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AVPlayer.this.prepare();
            }
        });
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void start() {
        this.mPlayerThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.player.AVPlayer.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AVPlayer aVPlayer = AVPlayer.this;
                int i = aVPlayer.mStatus;
                if (i != 2) {
                    if (i == 5) {
                        if (aVPlayer.mPauseCostTimeMs != 0) {
                            long j = aVPlayer.mStartPlayerTimeMs;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            AVPlayer aVPlayer2 = AVPlayer.this;
                            aVPlayer.mStartPlayerTimeMs = j + (jCurrentTimeMillis - aVPlayer2.mPauseCostTimeMs);
                            aVPlayer2.mPauseCostTimeMs = 0L;
                        }
                    } else {
                        return;
                    }
                }
                IAudioDeviceControl.IAudioTrack iAudioTrack = AVPlayer.this.mAudioTrack;
                if (iAudioTrack != null) {
                    iAudioTrack.start();
                }
                AVPlayer aVPlayer3 = AVPlayer.this;
                aVPlayer3.mStatus = 3;
                aVPlayer3.mPlayerThread.post(aVPlayer3.mConsumerAudioBufferRunnable);
                AVPlayer.this.onStarted(null, 0);
                String str = AVPlayerBase.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("will Sleep  vs ");
                sb.append(System.currentTimeMillis() - AVPlayer.this.mStartPlayerTimeMs);
                sb.append(" progressMs ");
                sb.append(AVPlayer.this.mProgressMs);
                AVLog.e(str, StringBuilderCache.release(sb));
            }
        });
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void stop() {
        this.mPlayerThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.player.AVPlayer.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AVPlayer aVPlayer = AVPlayer.this;
                if (aVPlayer.mStatus != 6) {
                    aVPlayer.mStatus = 4;
                    aVPlayer.mPlayerThread.removeCallbacks(aVPlayer.mConsumerAudioBufferRunnable);
                    Receiver receiver = AVPlayer.this.mReceiver;
                    if (receiver != null) {
                        receiver.closeStream();
                        AVPlayer.this.onStop(null, 0);
                    }
                    IAudioDeviceControl.IAudioTrack iAudioTrack = AVPlayer.this.mAudioTrack;
                    if (iAudioTrack != null) {
                        iAudioTrack.stop();
                    }
                }
            }
        });
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public IAVPlayer.MetaData getMetaData() {
        Receiver receiver = this.mReceiver;
        if (receiver != null) {
            IAVPlayer.MetaData metaData = new IAVPlayer.MetaData();
            if (receiver.getStreamInfo(metaData) == 0) {
                return metaData;
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public synchronized void release() {
        AudioDeviceControl audioDeviceControl;
        String str = AVPlayerBase.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release this ");
        sb.append(this);
        AVLog.iod(str, StringBuilderCache.release(sb));
        if (this.mStatus == 6) {
            return;
        }
        stop();
        this.mPlayerThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.player.AVPlayer.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IAudioDeviceControl.IAudioTrack iAudioTrack = AVPlayer.this.mAudioTrack;
                if (iAudioTrack != null) {
                    iAudioTrack.dispose();
                    AVPlayer.this.mAudioTrack = null;
                }
                AVPlayer.this.mStatus = 6;
            }
        });
        if (this.mHaveControl && (audioDeviceControl = (AudioDeviceControl) this.mControl) != null) {
            audioDeviceControl.release();
        }
        this.mControl = null;
        SafeHandlerThreadPoolExecutor.unlockThread(this.mPlayerThread);
    }

    public void consumerAudioBuffer() {
        if (this.mBuffer == null) {
            this.mBuffer = ByteBuffer.allocateDirect(this.mAudioBufferSize);
        }
        if (this.mProgressMs == 0) {
            this.mStartPlayerTimeMs = System.currentTimeMillis();
        }
        if (this.mReceiver.readAudioBuffer(this.mBuffer, false) != 0) {
            onCompletion(null);
            pause();
            return;
        }
        IAudioDeviceControl.IAudioTrack iAudioTrack = this.mAudioTrack;
        ByteBuffer byteBuffer = this.mBuffer;
        int i = this.mSampleHz;
        iAudioTrack.onData(byteBuffer, i, this.mChannels, i / 100, TimeUtils.nanoTime());
        this.mProgressMs += 10;
        onProgress(null, this.mReceiver.getCurrentPos(true));
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.mStartPlayerTimeMs) - this.mProgressMs;
        if (jCurrentTimeMillis > 0) {
            this.mPlayerThread.post(this.mConsumerAudioBufferRunnable);
            return;
        }
        long jAbs = Math.abs(jCurrentTimeMillis);
        String str = AVPlayerBase.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Sleep ");
        sb.append(jAbs);
        sb.append(" vs ");
        sb.append(System.currentTimeMillis() - this.mStartPlayerTimeMs);
        sb.append(" progressMs ");
        sb.append(this.mProgressMs);
        AVLog.e(str, StringBuilderCache.release(sb));
        this.mPlayerThread.postDelayed(this.mConsumerAudioBufferRunnable, jAbs);
    }

    public void prepareOnThread() {
        int i = this.mStatus;
        if ((i == 1 || i == 4) && this.mUrl != null) {
            Receiver receiver = this.mReceiver;
            if (receiver != null) {
                receiver.closeStream();
            }
            if (this.mReceiver == null) {
                this.mReceiver = new NativeReceiver(null, null);
            }
            setupReceiverOpt(this.mReceiver);
            int iOpenStream = this.mReceiver.openStream(this.mUrl);
            if (iOpenStream != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("OpenStream error ret ");
                sb.append(iOpenStream);
                onError(this, iOpenStream, new Exception(StringBuilderCache.release(sb)));
                this.mStatus = 7;
                return;
            }
            this.mReceiver.getStreamInfo(this.mMetaData);
            this.mTotalDurationMs = this.mMetaData.getLong("receiver_total_duration");
            this.mProgressMs = 0L;
            String str = AVPlayerBase.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AVPlayer at ");
            sb2.append(this.mUrl);
            AVLog.iod(str, StringBuilderCache.release(sb2));
            AVLog.iod(str, this.mMetaData.toString());
            if (this.mAudioTrack == null) {
                IAudioDeviceControl iAudioDeviceControl = this.mControl;
                if (iAudioDeviceControl == null) {
                    onError(this, 0, new Exception("Create AudioTrack failed and not found AudioDeviceControl."));
                    this.mStatus = 7;
                } else {
                    IAudioDeviceControl.IAudioTrack iAudioTrackCreateTrack = iAudioDeviceControl.createTrack(MiscUtils.getUUID("avplayer"), this.mSampleHz, this.mChannels, 16);
                    this.mAudioTrack = iAudioTrackCreateTrack;
                    if (iAudioTrackCreateTrack == null) {
                        onError(this, 0, new Exception("Create AudioTrack failed."));
                        this.mStatus = 7;
                    }
                }
            }
            this.mStatus = 2;
            onPrepared(this, 0);
        }
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void setVolume(float f) {
        IAudioDeviceControl.IAudioTrack iAudioTrack = this.mAudioTrack;
        if (iAudioTrack != null) {
            iAudioTrack.setVolume(f);
        }
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void seekTo(final long j) {
        this.mPlayerThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.player.AVPlayer.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Receiver receiver = AVPlayer.this.mReceiver;
                if (receiver != null) {
                    boolean z = true;
                    int iSeek = receiver.seek(j, true);
                    AVPlayer aVPlayer = AVPlayer.this;
                    long j2 = j;
                    if (iSeek != 0) {
                        z = false;
                    }
                    aVPlayer.onSeeked(null, j2, z);
                }
            }
        });
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void setConnectTimeoutMs(long j) {
        if (j <= 0) {
            j = 0;
        }
        this.mConnectTimeoutMs = j;
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void setLoop(boolean z) {
        super.setLoop(z);
        ThreadUtils.invokeAtFrontUninterruptibly(this.mPlayerThread.getHandler(), new Runnable() { // from class: com.ss.avframework.livestreamv2.player.AVPlayer.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int i;
                AVPlayer aVPlayer = AVPlayer.this;
                int i2 = aVPlayer.mStatus;
                if (i2 == 3 || i2 == 5) {
                    TEBundle option = aVPlayer.mReceiver.getOption();
                    if (AVPlayer.this.isLoop()) {
                        i = -1;
                    } else {
                        i = 1;
                    }
                    option.setInt("decode_stream_loop", i);
                    AVPlayer.this.mReceiver.setOption(option);
                }
            }
        });
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void setMixerEnable(boolean z) {
        long j;
        super.setMixerEnable(z);
        IAudioDeviceControl.IAudioTrack iAudioTrack = this.mAudioTrack;
        if (iAudioTrack != null) {
            if (z) {
                j = 7;
            } else {
                j = 0;
            }
            iAudioTrack.setQuirks(j);
        }
    }

    private void setupReceiverOpt(Receiver receiver) {
        int i;
        TEBundle option = receiver.getOption();
        option.setInt("decode_stream_audio_channel", this.mChannels);
        option.setInt("decode_stream_audio_sample", this.mSampleHz);
        if (isLoop()) {
            i = -1;
        } else {
            i = 1;
        }
        option.setInt("decode_stream_loop", i);
        if (this.mConnectTimeoutMs > 0 || this.mReconnectCounts > -1) {
            TEBundle tEBundle = new TEBundle();
            long j = this.mConnectTimeoutMs;
            if (j > 0) {
                tEBundle.setLong("timeout", j * 1000);
            }
            int i2 = this.mReconnectCounts;
            if (i2 > -1) {
                tEBundle.setInt("reconnect_count", i2);
                long j2 = this.mReconnectDelayMaxMs;
                if (j2 > 0) {
                    tEBundle.setLong("reconnect_delay_max", j2 * 1000);
                }
            }
            option.setBundle("ff_open_params", tEBundle);
            tEBundle.release();
        }
        receiver.setOption(option);
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void setDataSource(Context context, final String str) {
        this.mPlayerThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.player.AVPlayer.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AVPlayer.this.mUrl = str;
            }
        });
    }

    public AVPlayer(int i, int i2) {
        this.STATUS_INIT = 1;
        this.STATUS_PREPARED = 2;
        this.STATUS_STARTED = 3;
        this.STATUS_STOP = 4;
        this.STATUS_PAUSE = 5;
        this.STATUS_RELEASE = 6;
        this.STATUS_ERROR = 7;
        this.mStatus = 1;
        this.mConnectTimeoutMs = 4000L;
        this.mReconnectCounts = -1;
        this.mSampleHz = i;
        this.mChannels = i2;
        this.mAudioBufferSize = ((i2 * 2) * i) / 100;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LSAVPLayer@");
        sb.append(hashCode());
        SafeHandlerThread safeHandlerThreadLockThread = SafeHandlerThreadPoolExecutor.lockThread(StringBuilderCache.release(sb));
        this.mPlayerThread = safeHandlerThreadLockThread;
        ThreadMethodProxy.start(safeHandlerThreadLockThread);
        this.mPlayerThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.player.AVPlayer.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AVPlayer.this.mThreadCheck = new ThreadUtils.ThreadChecker();
                AVPlayer.this.mThreadCheck.checkIsOnValidThread();
            }
        });
        this.mConsumerAudioBufferRunnable = new Runnable() { // from class: com.ss.avframework.livestreamv2.player.AVPlayer.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AVPlayer.this.mPlayerThread.removeCallbacks(this);
                AVPlayer aVPlayer = AVPlayer.this;
                int i3 = aVPlayer.mStatus;
                if (i3 == 3 || i3 == 5) {
                    aVPlayer.consumerAudioBuffer();
                }
            }
        };
    }

    public AVPlayer(IAudioDeviceControl iAudioDeviceControl, int i, int i2) {
        this(i, i2);
        this.mControl = iAudioDeviceControl;
    }

    public AVPlayer(AudioDeviceModule audioDeviceModule, int i, int i2) {
        this(i, i2);
        this.mControl = new AudioDeviceControl(audioDeviceModule);
        this.mHaveControl = true;
    }

    public AVPlayer(IAudioDeviceControl.IAudioTrack iAudioTrack, int i, int i2) {
        this(i, i2);
        this.mAudioTrack = iAudioTrack;
    }
}
