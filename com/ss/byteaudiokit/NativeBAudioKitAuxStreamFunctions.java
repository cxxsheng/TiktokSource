package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAudioFrame;
import com.ss.byteaudiokit.type.BAudioKitAudioProperty;
import com.ss.byteaudiokit.type.BAudioKitAuxStreamReport;
import com.ss.byteaudiokit.type.BAudioKitMixingWithInputStreamOption;
import com.ss.byteaudiokit.type.BAudioKitReadOptions;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioAuxStreamConfig;
import com.ss.byteaudiokit.type.stream.BAudioKitSingScoringConfig;

/* loaded from: classes49.dex */
public class NativeBAudioKitAuxStreamFunctions {
    public static native int nativeAddExternalTrack(long j, int i, IBAudioKitAudioTrackSource iBAudioKitAudioTrackSource);

    public static native int nativeChangeSource(long j, int i);

    public static native BAudioKitAudioProperty nativeGetAudioProperty(long j, int i);

    public static native BAudioKitAuxStreamReport nativeGetAuxStreamReport(long j);

    public static native int nativeGetCurrentPositionsMs(long j);

    public static native int nativeGetDurationMs(long j);

    public static native float nativeGetLastScore(long j);

    public static native float nativeGetTotalScore(long j);

    public static native int nativeGetTrackCount(long j);

    public static native int nativeInit(long j);

    public static native boolean nativeIsPaused(long j);

    public static native boolean nativeIsPlaying(long j);

    public static native boolean nativeIsPrepared(long j);

    public static native int nativePause(long j);

    public static native int nativePrepare(long j);

    public static native int nativePushAudioFrame(long j, BAudioKitAudioFrame bAudioKitAudioFrame);

    public static native int nativeRelease(long j);

    public static native int nativeRemoveAllTracks(long j);

    public static native int nativeRemoveExternalTrack(long j, int i);

    public static native int nativeRemoveTrackWithId(long j, int i);

    public static native int nativeResume(long j);

    public static native int nativeSeekTo(long j, int i);

    public static native int nativeSelectTrack(long j, int i);

    public static native int nativeSetAudioProperty(long j, int i, BAudioKitAudioProperty bAudioKitAudioProperty);

    public static native int nativeSetAudioStreamConfig(long j, BAudioKitAudioAuxStreamConfig bAudioKitAudioAuxStreamConfig);

    public static native int nativeSetAuxFrameObserver(long j, IBAudioKitAuxStreamFrameObserver iBAudioKitAuxStreamFrameObserver);

    public static native int nativeSetDataSourceWithFilePath(long j, String str, BAudioKitReadOptions bAudioKitReadOptions);

    public static native int nativeSetDataSourceWithMemBlock(long j, IBAudioKitAudioStreamSource iBAudioKitAudioStreamSource);

    public static native int nativeSetDataSourceWithPreloadCache(long j, String str, BAudioKitReadOptions bAudioKitReadOptions);

    public static native int nativeSetDualDataSourceWithFilePath(long j, String str, String str2, BAudioKitReadOptions bAudioKitReadOptions);

    public static native int nativeSetMixingOptionWithADMOption(long j, BAudioKitAudioAuxStreamConfig.BAudioKitMixingWithADMOption bAudioKitMixingWithADMOption);

    public static native int nativeSetMixingOptionWithInputStreamOption(long j, BAudioKitMixingWithInputStreamOption bAudioKitMixingWithInputStreamOption);

    public static native int nativeSetVolume(long j, int i);

    public static native int nativeStart(long j);

    public static native int nativeStartSingScoring(long j, BAudioKitSingScoringConfig bAudioKitSingScoringConfig);

    public static native int nativeStop(long j);

    public static native int nativeStopSingScoring(long j);
}
