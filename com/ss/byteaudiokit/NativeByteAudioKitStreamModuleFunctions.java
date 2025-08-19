package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAudioDuckingConfig;
import com.ss.byteaudiokit.type.BAudioKitVocalsMusicBalanceConfig;
import com.ss.byteaudiokit.type.BAudioKitVoiceChangerEffectConfig;
import com.ss.byteaudiokit.type.BAudioKitVoiceEqualizationConfig;
import com.ss.byteaudiokit.type.BAudioKitVoicePitchConfig;
import com.ss.byteaudiokit.type.BAudioKitVoiceReverbEffectConfig;

/* loaded from: classes49.dex */
public class NativeByteAudioKitStreamModuleFunctions {
    public static native int nativeAddOtherObserver(long j, BAudioKitASMObserver bAudioKitASMObserver);

    public static native long nativeAllocAudioStreamModule(long j, BAudioKitASMObserver bAudioKitASMObserver, long j2);

    public static native long nativeCreateAudioAuxStream(long j, String str, BAudioKitAudioAuxStreamObserver bAudioKitAudioAuxStreamObserver);

    public static native long nativeCreateAudioInputStream(long j, String str);

    public static native long nativeCreateAudioOutputStream(long j, String str);

    public static native int nativeDestroyAudioAuxStream(long j, String str);

    public static native int nativeDestroyAudioInputStream(long j, String str);

    public static native int nativeDestroyAudioOutputStream(long j, String str);

    public static native int nativeRelease(long j);

    public static native int nativeRemoveOtherObserver(long j, BAudioKitASMObserver bAudioKitASMObserver);

    public static native int nativeSetAudioDucking(long j, BAudioKitAudioDuckingConfig bAudioKitAudioDuckingConfig);

    public static native int nativeSetAudioVolumeIndicationInterval(long j, int i);

    public static native int nativeSetCustomVoiceReverbEffect(long j, BAudioKitVoiceReverbEffectConfig bAudioKitVoiceReverbEffectConfig);

    public static native int nativeSetStreamSyncStrategy(long j, String str);

    public static native int nativeSetVocalsMusicBalance(long j, BAudioKitVocalsMusicBalanceConfig bAudioKitVocalsMusicBalanceConfig);

    public static native int nativeSetVoiceChangeEffect(long j, BAudioKitVoiceChangerEffectConfig bAudioKitVoiceChangerEffectConfig);

    public static native int nativeSetVoiceEqualizationEffect(long j, BAudioKitVoiceEqualizationConfig bAudioKitVoiceEqualizationConfig);

    public static native int nativeSetVoicePitch(long j, BAudioKitVoicePitchConfig bAudioKitVoicePitchConfig);

    public static native int nativeSetVoiceReverbTypeEffect(long j, BAudioKitVoiceReverbEffectConfig bAudioKitVoiceReverbEffectConfig);
}
