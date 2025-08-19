package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAACWriterConfig;
import com.ss.byteaudiokit.type.BAudioKitAudioProperty;
import com.ss.byteaudiokit.type.BAudioKitMp4WriterConfig;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioOutputStreamConfig;
import com.ss.byteaudiokit.type.stream.BAudioKitOutputStreamReport;

/* loaded from: classes49.dex */
public class NativeByteAudioKitOutputStreamFunctions {
    public static native int nativeAddAudioProcessor(long j, IBAudioKitAudioStreamProcessor iBAudioKitAudioStreamProcessor);

    public static native int nativeAddAudioSink(long j, IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink, boolean z);

    public static native BAudioKitAudioProperty nativeGetAudioProperty(long j, int i);

    public static native int nativeGetGainFactor(long j);

    public static native boolean nativeGetMute(long j);

    public static native BAudioKitOutputStreamReport nativeGetOutputStreamReport(long j);

    public static native int nativeInit(long j);

    public static native int nativeRelease(long j);

    public static native int nativeRemoveAudioProcessor(long j, IBAudioKitAudioStreamProcessor iBAudioKitAudioStreamProcessor);

    public static native int nativeRemoveAudioSink(long j, IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink);

    public static native int nativeSetAudioProperty(long j, int i, BAudioKitAudioProperty bAudioKitAudioProperty);

    public static native int nativeSetAudioStreamConfig(long j, BAudioKitAudioOutputStreamConfig bAudioKitAudioOutputStreamConfig);

    public static native int nativeSetGainFactor(long j, int i);

    public static native int nativeSetMute(long j, boolean z);

    public static native int nativeSetVolume(long j, int i);

    public static native int nativeSetVolumeWithFade(long j, int i, int i2);

    public static native int nativeStart(long j, IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink, boolean z);

    public static native int nativeStartAACWriter(long j, BAudioKitAACWriterConfig bAudioKitAACWriterConfig);

    public static native int nativeStartMp4Writer(long j, BAudioKitMp4WriterConfig bAudioKitMp4WriterConfig);

    public static native int nativeStop(long j);

    public static native int nativeStopAACWriter(long j);

    public static native int nativeStopMp4Writer(long j);
}
