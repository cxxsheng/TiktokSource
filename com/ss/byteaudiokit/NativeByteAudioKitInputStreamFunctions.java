package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAACWriterConfig;
import com.ss.byteaudiokit.type.BAudioKitAudioProperty;
import com.ss.byteaudiokit.type.BAudioKitMp4WriterConfig;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioInputStreamConfig;
import com.ss.byteaudiokit.type.stream.BAudioKitInputStreamReport;
import com.ss.byteaudiokit.type.stream.BAudioKitRecordingResult;

/* loaded from: classes49.dex */
public class NativeByteAudioKitInputStreamFunctions {
    public static native int nativeAddAudioProcessor(long j, IBAudioKitAudioStreamProcessor iBAudioKitAudioStreamProcessor);

    public static native int nativeAddAudioSink(long j, IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink, boolean z);

    public static native double nativeGetAudioLevelFullRange(long j);

    public static native BAudioKitAudioProperty nativeGetAudioProperty(long j, int i);

    public static native boolean nativeGetEnableMixingReport(long j);

    public static native int nativeGetGainFactor(long j);

    public static native BAudioKitInputStreamReport nativeGetInputStreamReport(long j);

    public static native boolean nativeGetMute(long j);

    public static native float[] nativeGetSendSpectrumIndication(long j);

    public static native int nativeGetSendVadIndication(long j);

    public static native int nativeGetSyncInfoQueueSize(long j);

    public static native int nativeInit(long j);

    public static native int nativeRelease(long j);

    public static native int nativeRemoveAudioProcessor(long j, IBAudioKitAudioStreamProcessor iBAudioKitAudioStreamProcessor);

    public static native int nativeRemoveAudioSink(long j, IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink);

    public static native int nativeSetAudioProperty(long j, int i, BAudioKitAudioProperty bAudioKitAudioProperty);

    public static native int nativeSetAudioStreamConfig(long j, BAudioKitAudioInputStreamConfig bAudioKitAudioInputStreamConfig);

    public static native int nativeSetGainFactor(long j, int i);

    public static native int nativeSetMute(long j, boolean z);

    public static native int nativeSetStreamSyncInfo(long j, String str, int i, int i2);

    public static native int nativeSetVolume(long j, int i);

    public static native int nativeStart(long j, IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink, boolean z);

    public static native int nativeStartAACWriter(long j, BAudioKitAACWriterConfig bAudioKitAACWriterConfig);

    public static native int nativeStartMp4Writer(long j, BAudioKitMp4WriterConfig bAudioKitMp4WriterConfig, IBAudioKitAudioRecorderObserver iBAudioKitAudioRecorderObserver);

    public static native int nativeStartMp4WriterWithResult(long j, BAudioKitMp4WriterConfig bAudioKitMp4WriterConfig, IBAudioKitAudioRecorderObserver iBAudioKitAudioRecorderObserver);

    public static native int nativeStop(long j);

    public static native int nativeStopAACWriter(long j);

    public static native int nativeStopMp4Writer(long j);

    public static native BAudioKitRecordingResult nativeStopMp4WriterWithResult(long j);
}
