package com.ss.byteaudiokit;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.byteaudiokit.type.BAudioKitAudioDuckingConfig;
import com.ss.byteaudiokit.type.BAudioKitVocalsMusicBalanceConfig;
import com.ss.byteaudiokit.type.BAudioKitVoiceChangerEffectConfig;
import com.ss.byteaudiokit.type.BAudioKitVoiceEqualizationConfig;
import com.ss.byteaudiokit.type.BAudioKitVoicePitchConfig;
import com.ss.byteaudiokit.type.BAudioKitVoiceReverbEffectConfig;

/* loaded from: classes49.dex */
public abstract class ByteAudioKitStreamModule {
    public abstract int addOtherObserver(IBAudioKitASMObserver iBAudioKitASMObserver);

    public abstract BAudioKitAudioAuxStream createAudioAuxStream(String str, IBAudioKitAudioAuxStreamObserver iBAudioKitAudioAuxStreamObserver);

    public abstract BAudioKitAudioInputStream createAudioInputStream(String str);

    public abstract BAudioKitAudioOutputStream createAudioOutputStream(String str);

    public abstract int destroyAudioAuxStream(String str);

    public abstract int destroyAudioInputStream(String str);

    public abstract int destroyAudioInputStreamSafe(String str);

    public abstract int destroyAudioOutputStream(String str);

    public abstract BAudioKitAudioAuxStream getAudioAuxStream(String str);

    public abstract BAudioKitAudioInputStream getAudioInputStream(String str);

    public abstract BAudioKitAudioOutputStream getAudioOutputStream(String str);

    public abstract ByteAudioKitDevice getDevice();

    public abstract int init(ByteAudioKitDevice byteAudioKitDevice);

    public abstract int release();

    public abstract int removeOtherObserver(IBAudioKitASMObserver iBAudioKitASMObserver);

    public abstract int setAudioDucking(BAudioKitAudioDuckingConfig bAudioKitAudioDuckingConfig);

    public abstract int setAudioVolumeIndicationInterval(int i);

    public abstract int setCustomVoiceReverbEffect(BAudioKitVoiceReverbEffectConfig bAudioKitVoiceReverbEffectConfig);

    public abstract int setStreamSyncStrategy(String str);

    public abstract int setVocalsMusicBalance(BAudioKitVocalsMusicBalanceConfig bAudioKitVocalsMusicBalanceConfig);

    public abstract int setVoiceChangeEffect(BAudioKitVoiceChangerEffectConfig bAudioKitVoiceChangerEffectConfig);

    public abstract int setVoiceEqualizationEffect(BAudioKitVoiceEqualizationConfig bAudioKitVoiceEqualizationConfig);

    public abstract int setVoicePitch(BAudioKitVoicePitchConfig bAudioKitVoicePitchConfig);

    public abstract int setVoiceReverbTypeEffect(BAudioKitVoiceReverbEffectConfig bAudioKitVoiceReverbEffectConfig);

    public static synchronized ByteAudioKitStreamModule createByteAudioKitStreamModule(ByteAudioKitDevice byteAudioKitDevice, IBAudioKitASMObserver iBAudioKitASMObserver, long j) {
        try {
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.byteaudiokit.ByteAudioKitStreamModule", "createByteAudioKitStreamModule", "java/lang/IllegalStateException", ProfileManager.VERSION);
            return null;
        }
        return new ByteAudioKitStreamModuleImpl(byteAudioKitDevice, iBAudioKitASMObserver, j);
    }
}
