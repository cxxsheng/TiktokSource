package com.ss.byteaudiokit;

import android.content.Context;
import com.ss.byteaudiokit.type.BAudioKitAudioDiagnosisConfig;
import com.ss.byteaudiokit.type.BAudioKitAudioDumpConfig;
import com.ss.byteaudiokit.type.BAudioKitAudioFrame;
import com.ss.byteaudiokit.type.BAudioKitAudioProperty;
import com.ss.byteaudiokit.type.device.BAudioKitADMConfig;
import com.ss.byteaudiokit.type.device.BAudioKitADMInputReport;
import com.ss.byteaudiokit.type.device.BAudioKitADMOutputReport;
import com.ss.byteaudiokit.type.device.BAudioKitADMStats;

/* loaded from: classes49.dex */
public class NativeByteAudioKitDeviceFunctions {
    public static native int nativeAdaptSoundCard(long j, boolean z);

    public static native int nativeAddAudioProcessor(long j, IBAudioKitAudioDeviceProcessor iBAudioKitAudioDeviceProcessor);

    public static native int nativeAddAudioSink(long j, IBAudioKitAudioDeviceSink iBAudioKitAudioDeviceSink, boolean z);

    public static native int nativeAddAudioSource(long j, IBAudioKitAudioDeviceSource iBAudioKitAudioDeviceSource);

    public static native int nativeAddOtherObserver(long j, BAudioKitADMObserver bAudioKitADMObserver);

    public static native long nativeAllocAudioDeviceModule(int i, BAudioKitADMObserver bAudioKitADMObserver, long j, BAudioKitADMConfig bAudioKitADMConfig, Context context);

    public static native int nativeChangeDeviceConfigAndApply(long j, BAudioKitADMConfig bAudioKitADMConfig);

    public static native int nativeClose(long j);

    public static native int nativeCloseAsync(long j, long j2);

    public static native int nativeEnableAudioAEDReport(long j, int i, float f);

    public static native int nativeEnableAudioVADReport(long j, int i, float f);

    public static native int nativeEnableCaptureVolumeReport(long j, int i);

    public static native BAudioKitADMInputReport nativeGetADMInputReport(long j);

    public static native BAudioKitADMOutputReport nativeGetADMOutputReport(long j);

    public static native BAudioKitADMStats nativeGetADMStats(long j);

    public static native BAudioKitAudioProperty nativeGetAudioProperty(long j, int i);

    public static native int nativeGetCurrentAudioRoute(long j);

    public static native int nativeGetDeviceLoopDelayMs(long j);

    public static native int nativeGetMute(long j, int i);

    public static native int nativeOpen(long j);

    public static native int nativeOpenAsync(long j, long j2);

    public static native int nativePullExternalAudioFrame(long j, BAudioKitAudioFrame bAudioKitAudioFrame);

    public static native int nativePushExternalAudioFrame(long j, BAudioKitAudioFrame bAudioKitAudioFrame);

    public static native int nativePushScreenAudioFrame(long j, BAudioKitAudioFrame bAudioKitAudioFrame);

    public static native int nativeRemoveAudioProcessor(long j, IBAudioKitAudioDeviceProcessor iBAudioKitAudioDeviceProcessor);

    public static native int nativeRemoveAudioSink(long j, IBAudioKitAudioDeviceSink iBAudioKitAudioDeviceSink);

    public static native int nativeRemoveAudioSource(long j, IBAudioKitAudioDeviceSource iBAudioKitAudioDeviceSource);

    public static native int nativeRemoveOtherObserver(long j, BAudioKitADMObserver bAudioKitADMObserver);

    public static native int nativeSetAGCMode(long j, int i);

    public static native int nativeSetAnsMode(long j, int i);

    public static native int nativeSetAudioBlueToothMode(long j, int i);

    public static native int nativeSetAudioProperty(long j, int i, BAudioKitAudioProperty bAudioKitAudioProperty);

    public static native int nativeSetAudioRenderType(long j, int i);

    public static native int nativeSetAudioScenario(long j, int i);

    public static native int nativeSetAudioScenario3(long j, int i, int i2, String str);

    public static native int nativeSetAudioScreenVolume(long j, int i);

    public static native int nativeSetAudioSourceType(long j, int i);

    public static native int nativeSetCaptureVolume(long j, int i);

    public static native int nativeSetDefaultAudioRoute(long j, int i);

    public static native int nativeSetEarMonitorMode(long j, int i);

    public static native int nativeSetEarMonitorVolume(long j, int i);

    public static native int nativeSetPlaybackVolume(long j, int i);

    public static native int nativeSetRouteInCommunicationMode(long j, int i);

    public static native int nativeSetScreenAudioSourceType(long j, int i);

    public static native int nativeSetServerConfigure(long j, String str);

    public static native int nativeStartAudioDiagnosis(long j, BAudioKitAudioDiagnosisConfig bAudioKitAudioDiagnosisConfig);

    public static native int nativeStartAudioDump(long j, BAudioKitAudioDumpConfig bAudioKitAudioDumpConfig, String str);

    public static native int nativeStartCapture(long j);

    public static native int nativeStartFakeCapture(long j);

    public static native int nativeStartHWEchoTest(long j, String str);

    public static native int nativeStartPlayback(long j);

    public static native int nativeStartScreenCapture(long j);

    public static native int nativeStopAudioDiagnosis(long j);

    public static native int nativeStopAudioDump(long j);

    public static native int nativeStopCapture(long j);

    public static native int nativeStopFakeCapture(long j);

    public static native int nativeStopHWEchoTest(long j);

    public static native int nativeStopPlayback(long j);

    public static native int nativeStopScreenCapture(long j);
}
