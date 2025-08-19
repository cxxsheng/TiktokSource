package com.bytedance.grecorder.audio.unity;

import X.AbstractC1799630wp4;
import X.InterfaceC1799870wpS;
import com.bytedance.grecorder.base.api.IEncoder;
import com.bytedance.grecorder.base.log.RecorderLog;

/* loaded from: classes30.dex */
public class UnityAudioSource extends AbstractC1799630wp4 {
    public static volatile UnityAudioSource LJFF;
    public IEncoder LIZIZ;
    public UnityAudioListener LIZJ;
    public InterfaceC1799870wpS LIZLLL;
    public int LJ;

    public static class UnityAudioConfig {
        public int sampleRate = 44100;
    }

    public interface UnityAudioListener {
        void onAudioConfig(UnityAudioConfig unityAudioConfig);

        void onAudioRead(int i, byte[] bArr, int i2, int i3);

        void onAudioRead(int i, float[] fArr, int i2, int i3);
    }

    @Override // com.bytedance.grecorder.base.api.IAudioSource
    public final void start() {
        InterfaceC1799870wpS interfaceC1799870wpS = this.LIZLLL;
        if (interfaceC1799870wpS != null) {
            interfaceC1799870wpS.enableUnityVoice();
        }
    }

    @Override // com.bytedance.grecorder.base.api.IAudioSource
    public final void stop() {
        InterfaceC1799870wpS interfaceC1799870wpS = this.LIZLLL;
        if (interfaceC1799870wpS != null) {
            interfaceC1799870wpS.disableUnityVoice();
        }
    }

    public static UnityAudioSource getInstance() {
        if (LJFF == null) {
            synchronized (UnityAudioSource.class) {
                if (LJFF == null) {
                    LJFF = new UnityAudioSource();
                }
            }
        }
        return LJFF;
    }

    public void encoder(IEncoder iEncoder) {
        RecorderLog.LJ("UnityAudioSource", "#encoder");
        this.LIZIZ = iEncoder;
    }

    public void setUnityAudioListener(UnityAudioListener unityAudioListener) {
        RecorderLog.LJ("UnityAudioSource", "#setUnityAudioListener");
        this.LIZJ = unityAudioListener;
    }
}
