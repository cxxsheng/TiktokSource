package com.ss.android.vesdk.audio;

import X.C1763530vsq;
import X.C1763770vtE;
import X.C1765120vvP;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEAudioCaptureSettings;
import com.ss.android.vesdk.VEAudioEncodeSettings;
import com.ss.android.vesdk.VEInfo;

/* loaded from: classes30.dex */
public enum VEAudioCaptureHolder implements VEAudioCaptureListener {
    INSTANCE;

    public VEAudioCaptureListener mAudioDataInterface;
    public boolean mFeedPcm = true;
    public C1763530vsq mPresenter;
    public VEAudioEncodeSettings mVEAudioEncodeSettings;

    public void startFeedPCM() {
        this.mFeedPcm = true;
    }

    public void stopFeedPCM() {
        this.mFeedPcm = false;
    }

    public void setAudioEncodeSettings(VEAudioEncodeSettings vEAudioEncodeSettings) {
        this.mVEAudioEncodeSettings = vEAudioEncodeSettings;
    }

    @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener
    public void onReceive(VEAudioSample vEAudioSample) {
        if (this.mPresenter == null) {
            C1765120vvP.LIZJ("AudioCaptureHolder", "onReceiver error: please set buffer consumer, before init AudioCapture");
            return;
        }
        if (!this.mFeedPcm) {
            C1765120vvP.LJI("AudioCaptureHolder", "pcm feed stop");
            return;
        }
        if (vEAudioSample.getSampleBuffer() instanceof C1763770vtE) {
            C1763530vsq c1763530vsq = this.mPresenter;
            vEAudioSample.getByteSize();
            vEAudioSample.getTimeStamp();
            c1763530vsq.getClass();
            return;
        }
        VEAudioCaptureListener vEAudioCaptureListener = this.mAudioDataInterface;
        if (vEAudioCaptureListener == null) {
            return;
        }
        vEAudioCaptureListener.onReceive(vEAudioSample);
    }

    VEAudioCaptureHolder() {
    }

    public void setAudioBufferConsumer(C1763530vsq c1763530vsq, VEAudioCaptureListener vEAudioCaptureListener) {
        this.mPresenter = c1763530vsq;
        this.mAudioDataInterface = vEAudioCaptureListener;
    }

    @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener, X.InterfaceC1763680vt5
    public void onError(int i, int i2, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errType");
        sb.append(i);
        sb.append("ret:");
        sb.append(i2);
        sb.append("msg:");
        sb.append(str);
        C1765120vvP.LJI("AudioCaptureHolder", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener, X.InterfaceC1763680vt5
    public void onInfo(int i, int i2, double d, Object obj) {
        if (i == VEInfo.TE_INFO_RECORD_AUDIO_CAPTURE_INIT) {
            VEAudioCaptureListener vEAudioCaptureListener = this.mAudioDataInterface;
            if (vEAudioCaptureListener != null) {
                vEAudioCaptureListener.onInfo(i, i2, d, obj);
            }
            if (i2 == 0) {
                VEAudioCaptureSettings vEAudioCaptureSettings = (VEAudioCaptureSettings) obj;
                if (this.mVEAudioEncodeSettings == null) {
                    C1765120vvP.LIZJ("AudioCaptureHolder", "please set VEAudioEncodeSettings, before init AudioCapture");
                    return;
                }
                C1763530vsq c1763530vsq = this.mPresenter;
                if (c1763530vsq == null) {
                    C1765120vvP.LIZJ("AudioCaptureHolder", "please set buffer consumer, before init AudioCapture");
                    return;
                }
                vEAudioCaptureSettings.getSampleRate();
                vEAudioCaptureSettings.getChannel();
                this.mVEAudioEncodeSettings.getSampleRate();
                this.mVEAudioEncodeSettings.getChannelCount();
                this.mVEAudioEncodeSettings.getBps();
                c1763530vsq.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mVEAudioCapture inited: channelCount:");
                sb.append(vEAudioCaptureSettings.getChannel());
                sb.append(" sampleHz:");
                sb.append(vEAudioCaptureSettings.getSampleRate());
                sb.append(" encode sample rate:");
                sb.append(this.mVEAudioEncodeSettings.getSampleRate());
                sb.append(" encode channel count:");
                sb.append(this.mVEAudioEncodeSettings.getChannelCount());
                C1765120vvP.LJI("AudioCaptureHolder", StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("initAudio error:");
                sb2.append(i2);
                C1765120vvP.LJI("AudioCaptureHolder", StringBuilderCache.release(sb2));
            }
            if (i == VEInfo.TE_INFO_RECORD_AUDIO_CAPTURE_START) {
                this.mFeedPcm = true;
            }
        }
    }
}
