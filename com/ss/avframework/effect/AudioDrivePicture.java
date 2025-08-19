package com.ss.avframework.effect;

import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.utils.JniCommon;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class AudioDrivePicture {
    public IVideoEffectProcessor mEffect;
    public boolean mEnable;
    public boolean mFixEffectAudioIssue;
    public boolean mInMic;
    public ByteBuffer mOutData;
    public boolean mPause;
    public AudioDeviceModule.AudioRenderSink mSink;
    public boolean mUseOutPlay;
    public boolean mUseOutPublish;
    public Object mAudioEffectLock = new Object();
    public float mPlayVolume = 1.0f;
    public float mPublishVolume = 1.0f;

    public void stop() {
        synchronized (this.mAudioEffectLock) {
            if (!this.mEnable) {
                return;
            }
            this.mEnable = false;
            this.mInMic = false;
            this.mSink.stop();
            ByteBuffer byteBuffer = this.mOutData;
            if (byteBuffer != null) {
                JniCommon.nativeFreeByteBuffer(byteBuffer);
                this.mOutData = null;
            }
            IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
            if (iVideoEffectProcessor != null) {
                iVideoEffectProcessor.destroyEffectAudioHandler();
            }
        }
    }

    private void checkResource() {
        if (this.mFixEffectAudioIssue) {
            if (!this.mInMic && !this.mUseOutPlay && !this.mUseOutPublish) {
                this.mSink.stop();
            } else {
                this.mSink.start();
            }
        } else if (this.mInMic) {
            this.mSink.start();
        } else {
            this.mSink.stop();
        }
        boolean z = this.mUseOutPlay;
        if (!z && !this.mUseOutPublish) {
            return;
        }
        if (!z) {
            if (this.mUseOutPublish) {
                this.mSink.setQuirks(1L);
                this.mSink.enableMix2Output(false);
                return;
            }
        } else if (!this.mUseOutPublish) {
            this.mSink.setQuirks(0L);
            return;
        }
        this.mSink.setQuirks(1L);
    }

    public void pause(boolean z) {
        synchronized (this.mAudioEffectLock) {
            this.mPause = z;
        }
    }

    public AudioDrivePicture(boolean z) {
        this.mFixEffectAudioIssue = z;
    }

    public void update(boolean z, boolean z2, boolean z3, boolean z4) {
        synchronized (this.mAudioEffectLock) {
            if (!this.mEnable) {
                return;
            }
            this.mInMic = z;
            this.mUseOutPlay = z3;
            this.mUseOutPublish = z4;
            checkResource();
        }
    }

    public void process(Buffer buffer, int i, int i2, int i3, long j) {
        if (this.mEnable && !this.mPause) {
            if (!this.mInMic && !this.mUseOutPlay && !this.mUseOutPublish) {
                return;
            }
            synchronized (this.mAudioEffectLock) {
                if (this.mOutData == null) {
                    this.mOutData = JniCommon.nativeAllocateByteBuffer(i * i3 * 2);
                }
                this.mEffect.effectAudioProcessData(buffer, i, i2, i3, this.mOutData);
                AudioDeviceModule.AudioRenderSink audioRenderSink = this.mSink;
                if (audioRenderSink != null) {
                    audioRenderSink.onData(this.mOutData, i, i2, i3, j);
                }
            }
        }
    }

    public void update(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2) {
        synchronized (this.mAudioEffectLock) {
            if (!this.mEnable) {
                return;
            }
            this.mInMic = z;
            this.mUseOutPlay = z3;
            this.mUseOutPublish = z4;
            this.mPlayVolume = f;
            this.mPublishVolume = f2;
            checkResource();
            this.mSink.setPlayerVolume2(this.mPlayVolume);
            this.mSink.setPushVolume2(this.mPublishVolume);
        }
    }

    public void start(AudioDeviceModule.AudioRenderSink audioRenderSink, IVideoEffectProcessor iVideoEffectProcessor, boolean z, boolean z2, boolean z3, boolean z4) {
        synchronized (this.mAudioEffectLock) {
            if (this.mEnable) {
                return;
            }
            if (audioRenderSink != null && iVideoEffectProcessor != null) {
                if (iVideoEffectProcessor.setupEffectAudioHandler() != 0) {
                    return;
                }
                this.mSink = audioRenderSink;
                this.mEffect = iVideoEffectProcessor;
                this.mInMic = z;
                this.mUseOutPlay = z3;
                this.mUseOutPublish = z4;
                checkResource();
                this.mEnable = true;
            }
        }
    }

    public void start(AudioDeviceModule.AudioRenderSink audioRenderSink, IVideoEffectProcessor iVideoEffectProcessor, boolean z, boolean z2, boolean z3, boolean z4, float f, float f2) {
        synchronized (this.mAudioEffectLock) {
            if (this.mEnable) {
                return;
            }
            if (audioRenderSink != null && iVideoEffectProcessor != null) {
                if (iVideoEffectProcessor.setupEffectAudioHandler() != 0) {
                    return;
                }
                this.mSink = audioRenderSink;
                this.mEffect = iVideoEffectProcessor;
                this.mInMic = z;
                this.mUseOutPlay = z3;
                this.mUseOutPublish = z4;
                this.mPlayVolume = f;
                this.mPublishVolume = f2;
                checkResource();
                this.mSink.setPlayerVolume2(this.mPlayVolume);
                this.mSink.setPushVolume2(this.mPublishVolume);
                this.mEnable = true;
            }
        }
    }
}
