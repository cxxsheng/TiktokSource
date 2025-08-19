package com.ss.avframework.livestreamv2.core;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.avframework.capture.audio.AudioRecordThread;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.IInputAudioStream;
import com.ss.avframework.mixer.AudioMixer;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class ScreenAudioPlaybackObserver implements AudioRecordThread.IAudioRecordThreadObserver {
    public final AudioDeviceModule mAudioDeviceModule;
    public final IInputAudioStream mInputAudioStream;
    public final AudioRecordThread.IAudioRecordThreadObserver mOutObserver;
    public double mPowerSmoothL;
    public double mPowerSmoothR;
    public float mTotalDuration;
    public int mPowerDb = -100;
    public volatile boolean mEnableAec = true;

    public int getPowerDb() {
        return this.mPowerDb;
    }

    @Override // com.ss.avframework.capture.audio.AudioRecordThread.IAudioRecordThreadObserver
    public void onAudioDataIsSilence() {
        AudioRecordThread.IAudioRecordThreadObserver iAudioRecordThreadObserver = this.mOutObserver;
        if (iAudioRecordThreadObserver != null) {
            iAudioRecordThreadObserver.onAudioDataIsSilence();
        }
    }

    public void release() {
        this.mAudioDeviceModule.enableOuterAudioFarend(false);
        this.mInputAudioStream.stop();
        this.mInputAudioStream.release();
    }

    public void enableAec(boolean z) {
        this.mEnableAec = z;
    }

    public void setVolume(float f) {
        AudioMixer.AudioMixerDescription mixerDescription = this.mInputAudioStream.getMixerDescription();
        mixerDescription.volumeCoeff = f;
        this.mInputAudioStream.setMixerDescription(mixerDescription);
    }

    @Override // com.ss.avframework.capture.audio.AudioRecordThread.IAudioRecordThreadObserver
    public void onError(int i, Exception exc) {
        AudioRecordThread.IAudioRecordThreadObserver iAudioRecordThreadObserver = this.mOutObserver;
        if (iAudioRecordThreadObserver != null) {
            iAudioRecordThreadObserver.onError(i, exc);
        }
    }

    public ScreenAudioPlaybackObserver(IInputAudioStream iInputAudioStream, AudioRecordThread.IAudioRecordThreadObserver iAudioRecordThreadObserver, AudioDeviceModule audioDeviceModule) {
        this.mAudioDeviceModule = audioDeviceModule;
        audioDeviceModule.enableOuterAudioFarend(true);
        this.mOutObserver = iAudioRecordThreadObserver;
        this.mInputAudioStream = iInputAudioStream;
        this.mTotalDuration = 0.0f;
        iInputAudioStream.start();
    }

    public void calculatePowerDb(ByteBuffer byteBuffer, int i, int i2, int i3) {
        if (byteBuffer == null) {
            this.mPowerDb = -1000;
        }
        if (i <= 0 || i2 <= 0) {
            this.mPowerDb = -1000;
        }
        this.mTotalDuration += (i * 1000.0f) / i2;
        double d = 0.0d;
        double d2 = 0.0d;
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = i4 * 2 * i3;
            short s = (short) ((byteBuffer.get(i5) & 255) | ((byteBuffer.get(i5 + 1) & 255) << 8));
            d += s * s;
            if (2 == i3) {
                short s2 = (short) ((byteBuffer.get(i5 + 2) & 255) | ((byteBuffer.get(i5 + 3) & 255) << 8));
                d2 += s2 * s2;
            }
        }
        double d3 = i;
        double d4 = ((d * 0.2d) / d3) + (this.mPowerSmoothL * 0.8d);
        this.mPowerSmoothL = d4;
        this.mPowerSmoothR = ((d2 * 0.2d) / d3) + (this.mPowerSmoothR * 0.8d);
        if (this.mTotalDuration > 2000.0f) {
            int iLog10 = (int) ((Math.log10((d4 / 1.073676289E9d) + 9.999999682655225E-21d) * 10.0d) + 127.0d);
            int iLog102 = (int) ((Math.log10((this.mPowerSmoothR / 1.073676289E9d) + 9.999999682655225E-21d) * 10.0d) + 127.0d);
            if (iLog10 < 0) {
                iLog10 = 0;
            } else if (iLog10 > 127) {
                iLog10 = NitaOptAB.OPEN_ALL;
            }
            if (iLog102 < 0) {
                iLog102 = 0;
            } else if (iLog102 > 127) {
                iLog102 = NitaOptAB.OPEN_ALL;
            }
            if (2 == i3) {
                this.mPowerDb = iLog10 + (iLog102 * 1000);
            } else {
                this.mPowerDb = iLog10 + (iLog10 * 1000);
            }
            this.mTotalDuration = 0.0f;
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioRecordThread.IAudioRecordThreadObserver
    public void onData(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        calculatePowerDb(byteBuffer, i, i2, i3);
        this.mInputAudioStream.pushAudioFrame(byteBuffer, i2, i3, 16, i * i3, j);
        if (this.mAudioDeviceModule != null && this.mEnableAec) {
            this.mAudioDeviceModule.pushOuterAudioFarend(byteBuffer, i, i2, i3, j);
        }
        AudioRecordThread.IAudioRecordThreadObserver iAudioRecordThreadObserver = this.mOutObserver;
        if (iAudioRecordThreadObserver != null) {
            iAudioRecordThreadObserver.onData(byteBuffer, i, i2, i3, j);
        }
    }
}
