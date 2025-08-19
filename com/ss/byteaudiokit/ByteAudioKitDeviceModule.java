package com.ss.byteaudiokit;

import android.content.Context;
import com.ss.byteaudiokit.type.BAudioKitADMType;
import com.ss.byteaudiokit.type.BAudioKitAudioDiagnosisConfig;
import com.ss.byteaudiokit.type.BAudioKitAudioDumpConfig;
import com.ss.byteaudiokit.type.BAudioKitAudioFrame;
import com.ss.byteaudiokit.type.BAudioKitAudioProperty;
import com.ss.byteaudiokit.type.BAudioKitAudioSceneType;
import com.ss.byteaudiokit.type.BAudioKitStatus;
import com.ss.byteaudiokit.type.device.BAudioKitADMConfig;
import com.ss.byteaudiokit.type.device.BAudioKitADMInputReport;
import com.ss.byteaudiokit.type.device.BAudioKitADMOutputReport;
import com.ss.byteaudiokit.type.device.BAudioKitADMStats;
import com.ss.byteaudiokit.type.device.BAudioKitAGCMode;
import com.ss.byteaudiokit.type.device.BAudioKitAnsMode;
import com.ss.byteaudiokit.type.device.BAudioKitAudioBlueToothMode;
import com.ss.byteaudiokit.type.device.BAudioKitAudioDevicePropertyKey;
import com.ss.byteaudiokit.type.device.BAudioKitAudioDeviceRenderType;
import com.ss.byteaudiokit.type.device.BAudioKitAudioDeviceSourceType;
import com.ss.byteaudiokit.type.device.BAudioKitAudioDeviceType;
import com.ss.byteaudiokit.type.device.BAudioKitAudioRouteType;
import com.ss.byteaudiokit.type.device.BAudioKitAudioScenarioType;
import com.ss.byteaudiokit.type.device.BAudioKitAudioScreenSourceType;
import com.ss.byteaudiokit.type.device.BAudioKitEarMonitorMode;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes49.dex */
public class ByteAudioKitDeviceModule extends ByteAudioKitDevice {
    public final ReentrantLock lock;
    public BAudioKitADMObserver mAudiokitObserver;
    public Context mContext;
    public final ReentrantReadWriteLock.ReadLock mJniReadLock;
    public long mNativeAdm;
    public Map<Integer, BAudioKitADMObserver> mOtherAudiokitObservers;
    public final ReentrantReadWriteLock mReadWriteLock;

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public long getADM() {
        return this.mNativeAdm;
    }

    public boolean admInvalid() {
        if (this.mNativeAdm == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int close() {
        int iNativeClose;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeClose = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeClose = NativeByteAudioKitDeviceFunctions.nativeClose(this.mNativeAdm);
                this.mNativeAdm = 0L;
            }
            return iNativeClose;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public BAudioKitADMInputReport getADMInputReport() {
        this.lock.lock();
        try {
            if (admInvalid()) {
                this.lock.unlock();
                return null;
            }
            return NativeByteAudioKitDeviceFunctions.nativeGetADMInputReport(this.mNativeAdm);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public BAudioKitADMOutputReport getADMOutputReport() {
        this.lock.lock();
        try {
            if (admInvalid()) {
                this.lock.unlock();
                return null;
            }
            return NativeByteAudioKitDeviceFunctions.nativeGetADMOutputReport(this.mNativeAdm);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public BAudioKitADMStats getADMStats() {
        this.lock.lock();
        try {
            if (admInvalid()) {
                this.lock.unlock();
                return null;
            }
            return NativeByteAudioKitDeviceFunctions.nativeGetADMStats(this.mNativeAdm);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public BAudioKitAudioRouteType getCurrentAudioRoute() {
        int iNativeGetCurrentAudioRoute;
        BAudioKitAudioRouteType bAudioKitAudioRouteTypeFromId;
        this.lock.lock();
        try {
            if (admInvalid() || (iNativeGetCurrentAudioRoute = NativeByteAudioKitDeviceFunctions.nativeGetCurrentAudioRoute(this.mNativeAdm)) < 0) {
                bAudioKitAudioRouteTypeFromId = BAudioKitAudioRouteType.UNKNOWN;
            } else {
                bAudioKitAudioRouteTypeFromId = BAudioKitAudioRouteType.fromId(iNativeGetCurrentAudioRoute);
            }
            return bAudioKitAudioRouteTypeFromId;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int getDeviceLoopDelayMs() {
        this.lock.lock();
        try {
            if (admInvalid()) {
                this.lock.unlock();
                return -1;
            }
            return NativeByteAudioKitDeviceFunctions.nativeGetDeviceLoopDelayMs(this.mNativeAdm);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int open() {
        int iNativeOpen;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeOpen = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeOpen = NativeByteAudioKitDeviceFunctions.nativeOpen(this.mNativeAdm);
            }
            return iNativeOpen;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int startCapture() {
        int iNativeStartCapture;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeStartCapture = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStartCapture = NativeByteAudioKitDeviceFunctions.nativeStartCapture(this.mNativeAdm);
            }
            return iNativeStartCapture;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int startFakeCapture() {
        int iNativeStartFakeCapture;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeStartFakeCapture = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStartFakeCapture = NativeByteAudioKitDeviceFunctions.nativeStartFakeCapture(this.mNativeAdm);
            }
            return iNativeStartFakeCapture;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int startPlayback() {
        int iNativeStartPlayback;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeStartPlayback = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStartPlayback = NativeByteAudioKitDeviceFunctions.nativeStartPlayback(this.mNativeAdm);
            }
            return iNativeStartPlayback;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int startScreenCapture() {
        int iNativeStartScreenCapture;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeStartScreenCapture = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStartScreenCapture = NativeByteAudioKitDeviceFunctions.nativeStartScreenCapture(this.mNativeAdm);
            }
            return iNativeStartScreenCapture;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int stopAudioDiagnosis() {
        int iNativeStopAudioDiagnosis;
        this.mJniReadLock.lock();
        try {
            if (admInvalid()) {
                iNativeStopAudioDiagnosis = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStopAudioDiagnosis = NativeByteAudioKitDeviceFunctions.nativeStopAudioDiagnosis(this.mNativeAdm);
            }
            return iNativeStopAudioDiagnosis;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int stopAudioDump() {
        int iNativeStopAudioDump;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeStopAudioDump = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStopAudioDump = NativeByteAudioKitDeviceFunctions.nativeStopAudioDump(this.mNativeAdm);
            }
            return iNativeStopAudioDump;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int stopCapture() {
        int iNativeStopCapture;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeStopCapture = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStopCapture = NativeByteAudioKitDeviceFunctions.nativeStopCapture(this.mNativeAdm);
            }
            return iNativeStopCapture;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int stopFakeCapture() {
        int iNativeStopFakeCapture;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeStopFakeCapture = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStopFakeCapture = NativeByteAudioKitDeviceFunctions.nativeStopFakeCapture(this.mNativeAdm);
            }
            return iNativeStopFakeCapture;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int stopHWEchoTest() {
        int iNativeStopHWEchoTest;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeStopHWEchoTest = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStopHWEchoTest = NativeByteAudioKitDeviceFunctions.nativeStopHWEchoTest(this.mNativeAdm);
            }
            return iNativeStopHWEchoTest;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int stopPlayback() {
        int iNativeStopPlayback;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeStopPlayback = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStopPlayback = NativeByteAudioKitDeviceFunctions.nativeStopPlayback(this.mNativeAdm);
            }
            return iNativeStopPlayback;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int stopScreenCapture() {
        int iNativeStopScreenCapture;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeStopScreenCapture = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStopScreenCapture = NativeByteAudioKitDeviceFunctions.nativeStopScreenCapture(this.mNativeAdm);
            }
            return iNativeStopScreenCapture;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int adaptSoundCard(boolean z) {
        int iNativeAdaptSoundCard;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeAdaptSoundCard = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeAdaptSoundCard = NativeByteAudioKitDeviceFunctions.nativeAdaptSoundCard(this.mNativeAdm, z);
            }
            return iNativeAdaptSoundCard;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int addAudioProcessor(IBAudioKitAudioDeviceProcessor iBAudioKitAudioDeviceProcessor) {
        int iNativeAddAudioProcessor;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeAddAudioProcessor = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeAddAudioProcessor = NativeByteAudioKitDeviceFunctions.nativeAddAudioProcessor(this.mNativeAdm, iBAudioKitAudioDeviceProcessor);
            }
            return iNativeAddAudioProcessor;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int addAudioSource(IBAudioKitAudioDeviceSource iBAudioKitAudioDeviceSource) {
        int iNativeAddAudioSource;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeAddAudioSource = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeAddAudioSource = NativeByteAudioKitDeviceFunctions.nativeAddAudioSource(this.mNativeAdm, iBAudioKitAudioDeviceSource);
            }
            return iNativeAddAudioSource;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int changeDeviceConfigAndApply(BAudioKitADMConfig bAudioKitADMConfig) {
        this.lock.lock();
        try {
            if (admInvalid()) {
                return BAudioKitStatus.INVALID_STATE.value();
            }
            this.lock.unlock();
            return 0;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int closeAsync(long j) {
        int iNativeCloseAsync;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeCloseAsync = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeCloseAsync = NativeByteAudioKitDeviceFunctions.nativeCloseAsync(this.mNativeAdm, j);
            }
            return iNativeCloseAsync;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int enableCaptureVolumeReport(int i) {
        int iNativeEnableCaptureVolumeReport;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeEnableCaptureVolumeReport = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeEnableCaptureVolumeReport = NativeByteAudioKitDeviceFunctions.nativeEnableCaptureVolumeReport(this.mNativeAdm, i);
            }
            return iNativeEnableCaptureVolumeReport;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public BAudioKitAudioProperty getAudioProperty(BAudioKitAudioDevicePropertyKey bAudioKitAudioDevicePropertyKey) {
        this.lock.lock();
        try {
            if (admInvalid()) {
                this.lock.unlock();
                return null;
            }
            return NativeByteAudioKitDeviceFunctions.nativeGetAudioProperty(this.mNativeAdm, bAudioKitAudioDevicePropertyKey.value());
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int getMute(BAudioKitAudioDeviceType bAudioKitAudioDeviceType) {
        this.lock.lock();
        try {
            if (admInvalid()) {
                this.lock.unlock();
                return -1;
            }
            return NativeByteAudioKitDeviceFunctions.nativeGetMute(this.mNativeAdm, bAudioKitAudioDeviceType.value());
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int openAsync(long j) {
        int iNativeOpenAsync;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeOpenAsync = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeOpenAsync = NativeByteAudioKitDeviceFunctions.nativeOpenAsync(this.mNativeAdm, j);
            }
            return iNativeOpenAsync;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int pullExternalAudioFrame(BAudioKitAudioFrame bAudioKitAudioFrame) {
        int iNativePullExternalAudioFrame;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativePullExternalAudioFrame = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativePullExternalAudioFrame = NativeByteAudioKitDeviceFunctions.nativePullExternalAudioFrame(this.mNativeAdm, bAudioKitAudioFrame);
            }
            return iNativePullExternalAudioFrame;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int pushExternalAudioFrame(BAudioKitAudioFrame bAudioKitAudioFrame) {
        int iNativePushExternalAudioFrame;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativePushExternalAudioFrame = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativePushExternalAudioFrame = NativeByteAudioKitDeviceFunctions.nativePushExternalAudioFrame(this.mNativeAdm, bAudioKitAudioFrame);
            }
            return iNativePushExternalAudioFrame;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int pushScreenAudioFrame(BAudioKitAudioFrame bAudioKitAudioFrame) {
        int iNativePushScreenAudioFrame;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativePushScreenAudioFrame = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativePushScreenAudioFrame = NativeByteAudioKitDeviceFunctions.nativePushScreenAudioFrame(this.mNativeAdm, bAudioKitAudioFrame);
            }
            return iNativePushScreenAudioFrame;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int removeAudioProcessor(IBAudioKitAudioDeviceProcessor iBAudioKitAudioDeviceProcessor) {
        int iNativeRemoveAudioProcessor;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeRemoveAudioProcessor = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeRemoveAudioProcessor = NativeByteAudioKitDeviceFunctions.nativeRemoveAudioProcessor(this.mNativeAdm, iBAudioKitAudioDeviceProcessor);
            }
            return iNativeRemoveAudioProcessor;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int removeAudioSink(IBAudioKitAudioDeviceSink iBAudioKitAudioDeviceSink) {
        int iNativeRemoveAudioSink;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeRemoveAudioSink = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeRemoveAudioSink = NativeByteAudioKitDeviceFunctions.nativeRemoveAudioSink(this.mNativeAdm, iBAudioKitAudioDeviceSink);
            }
            return iNativeRemoveAudioSink;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int removeAudioSource(IBAudioKitAudioDeviceSource iBAudioKitAudioDeviceSource) {
        int iNativeRemoveAudioSource;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeRemoveAudioSource = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeRemoveAudioSource = NativeByteAudioKitDeviceFunctions.nativeRemoveAudioSource(this.mNativeAdm, iBAudioKitAudioDeviceSource);
            }
            return iNativeRemoveAudioSource;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int setAGCMode(BAudioKitAGCMode bAudioKitAGCMode) {
        int iNativeSetAGCMode;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeSetAGCMode = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAGCMode = NativeByteAudioKitDeviceFunctions.nativeSetAGCMode(this.mNativeAdm, bAudioKitAGCMode.value());
            }
            return iNativeSetAGCMode;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int setAnsMode(BAudioKitAnsMode bAudioKitAnsMode) {
        int iNativeSetAnsMode;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeSetAnsMode = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAnsMode = NativeByteAudioKitDeviceFunctions.nativeSetAnsMode(this.mNativeAdm, bAudioKitAnsMode.value());
            }
            return iNativeSetAnsMode;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int setAudioBlueToothMode(BAudioKitAudioBlueToothMode bAudioKitAudioBlueToothMode) {
        int iNativeSetAudioBlueToothMode;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeSetAudioBlueToothMode = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAudioBlueToothMode = NativeByteAudioKitDeviceFunctions.nativeSetAudioBlueToothMode(this.mNativeAdm, bAudioKitAudioBlueToothMode.value());
            }
            return iNativeSetAudioBlueToothMode;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int setAudioRenderType(BAudioKitAudioDeviceRenderType bAudioKitAudioDeviceRenderType) {
        int iNativeSetAudioRenderType;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeSetAudioRenderType = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAudioRenderType = NativeByteAudioKitDeviceFunctions.nativeSetAudioRenderType(this.mNativeAdm, bAudioKitAudioDeviceRenderType.value());
            }
            return iNativeSetAudioRenderType;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int setAudioScenario(BAudioKitAudioScenarioType bAudioKitAudioScenarioType) {
        int iNativeSetAudioScenario;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeSetAudioScenario = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAudioScenario = NativeByteAudioKitDeviceFunctions.nativeSetAudioScenario(this.mNativeAdm, bAudioKitAudioScenarioType.value());
            }
            return iNativeSetAudioScenario;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int setAudioScreenVolume(int i) {
        int iNativeSetAudioScreenVolume;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeSetAudioScreenVolume = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAudioScreenVolume = NativeByteAudioKitDeviceFunctions.nativeSetAudioScreenVolume(this.mNativeAdm, i);
            }
            return iNativeSetAudioScreenVolume;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int setAudioSourceType(BAudioKitAudioDeviceSourceType bAudioKitAudioDeviceSourceType) {
        int iNativeSetAudioSourceType;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeSetAudioSourceType = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAudioSourceType = NativeByteAudioKitDeviceFunctions.nativeSetAudioSourceType(this.mNativeAdm, bAudioKitAudioDeviceSourceType.value());
            }
            return iNativeSetAudioSourceType;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int setCaptureVolume(int i) {
        int iNativeSetCaptureVolume;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeSetCaptureVolume = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetCaptureVolume = NativeByteAudioKitDeviceFunctions.nativeSetCaptureVolume(this.mNativeAdm, i);
            }
            return iNativeSetCaptureVolume;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int setDefaultAudioRoute(BAudioKitAudioRouteType bAudioKitAudioRouteType) {
        int iNativeSetDefaultAudioRoute;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeSetDefaultAudioRoute = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetDefaultAudioRoute = NativeByteAudioKitDeviceFunctions.nativeSetDefaultAudioRoute(this.mNativeAdm, bAudioKitAudioRouteType.value());
            }
            return iNativeSetDefaultAudioRoute;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int setEarMonitorMode(BAudioKitEarMonitorMode bAudioKitEarMonitorMode) {
        int iNativeSetEarMonitorMode;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeSetEarMonitorMode = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetEarMonitorMode = NativeByteAudioKitDeviceFunctions.nativeSetEarMonitorMode(this.mNativeAdm, bAudioKitEarMonitorMode.value());
            }
            return iNativeSetEarMonitorMode;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int setEarMonitorVolume(int i) {
        int iNativeSetEarMonitorVolume;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeSetEarMonitorVolume = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetEarMonitorVolume = NativeByteAudioKitDeviceFunctions.nativeSetEarMonitorVolume(this.mNativeAdm, i);
            }
            return iNativeSetEarMonitorVolume;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int setPlaybackVolume(int i) {
        int iNativeSetPlaybackVolume;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeSetPlaybackVolume = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetPlaybackVolume = NativeByteAudioKitDeviceFunctions.nativeSetPlaybackVolume(this.mNativeAdm, i);
            }
            return iNativeSetPlaybackVolume;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int setRouteInCommunicationMode(BAudioKitAudioRouteType bAudioKitAudioRouteType) {
        int iNativeSetRouteInCommunicationMode;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeSetRouteInCommunicationMode = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetRouteInCommunicationMode = NativeByteAudioKitDeviceFunctions.nativeSetRouteInCommunicationMode(this.mNativeAdm, bAudioKitAudioRouteType.value());
            }
            return iNativeSetRouteInCommunicationMode;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int setScreenAudioSourceType(BAudioKitAudioScreenSourceType bAudioKitAudioScreenSourceType) {
        int iNativeSetScreenAudioSourceType;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeSetScreenAudioSourceType = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetScreenAudioSourceType = NativeByteAudioKitDeviceFunctions.nativeSetScreenAudioSourceType(this.mNativeAdm, bAudioKitAudioScreenSourceType.value());
            }
            return iNativeSetScreenAudioSourceType;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int setServerConfigure(String str) {
        int iNativeSetServerConfigure;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeSetServerConfigure = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetServerConfigure = NativeByteAudioKitDeviceFunctions.nativeSetServerConfigure(this.mNativeAdm, str);
            }
            return iNativeSetServerConfigure;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int startAudioDiagnosis(BAudioKitAudioDiagnosisConfig bAudioKitAudioDiagnosisConfig) {
        int iNativeStartAudioDiagnosis;
        this.mJniReadLock.lock();
        try {
            if (admInvalid()) {
                iNativeStartAudioDiagnosis = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStartAudioDiagnosis = NativeByteAudioKitDeviceFunctions.nativeStartAudioDiagnosis(this.mNativeAdm, bAudioKitAudioDiagnosisConfig);
            }
            return iNativeStartAudioDiagnosis;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int addOtherObserver(IBAudioKitADMObserver iBAudioKitADMObserver) {
        int iNativeAddOtherObserver;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeAddOtherObserver = BAudioKitStatus.INVALID_STATE.value();
            } else if (iBAudioKitADMObserver == null) {
                iNativeAddOtherObserver = BAudioKitStatus.INVALID_PARAM.value();
            } else {
                if (this.mOtherAudiokitObservers == null) {
                    this.mOtherAudiokitObservers = new HashMap();
                }
                int iHashCode = iBAudioKitADMObserver.hashCode();
                if (this.mOtherAudiokitObservers.containsKey(Integer.valueOf(iHashCode))) {
                    iNativeAddOtherObserver = BAudioKitStatus.INVALID_PARAM.value();
                } else {
                    BAudioKitADMObserver bAudioKitADMObserver = new BAudioKitADMObserver();
                    bAudioKitADMObserver.setBAudioKitADMObserver(iBAudioKitADMObserver, this);
                    this.mOtherAudiokitObservers.put(Integer.valueOf(iHashCode), bAudioKitADMObserver);
                    iNativeAddOtherObserver = NativeByteAudioKitDeviceFunctions.nativeAddOtherObserver(this.mNativeAdm, bAudioKitADMObserver);
                }
            }
            return iNativeAddOtherObserver;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int removeOtherObserver(IBAudioKitADMObserver iBAudioKitADMObserver) {
        int iValue;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iValue = BAudioKitStatus.INVALID_STATE.value();
            } else if (iBAudioKitADMObserver == null) {
                iValue = BAudioKitStatus.INVALID_PARAM.value();
            } else {
                int iHashCode = iBAudioKitADMObserver.hashCode();
                Map<Integer, BAudioKitADMObserver> map = this.mOtherAudiokitObservers;
                if (map != null && map.containsKey(Integer.valueOf(iHashCode))) {
                    BAudioKitADMObserver bAudioKitADMObserver = this.mOtherAudiokitObservers.get(Integer.valueOf(iHashCode));
                    int iNativeRemoveOtherObserver = NativeByteAudioKitDeviceFunctions.nativeRemoveOtherObserver(this.mNativeAdm, bAudioKitADMObserver);
                    bAudioKitADMObserver.setBAudioKitADMObserver(null, null);
                    this.mOtherAudiokitObservers.remove(Integer.valueOf(iHashCode));
                    return iNativeRemoveOtherObserver;
                }
                iValue = BAudioKitStatus.INVALID_PARAM.value();
            }
            return iValue;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int addAudioSink(IBAudioKitAudioDeviceSink iBAudioKitAudioDeviceSink, boolean z) {
        int iNativeAddAudioSink;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeAddAudioSink = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeAddAudioSink = NativeByteAudioKitDeviceFunctions.nativeAddAudioSink(this.mNativeAdm, iBAudioKitAudioDeviceSink, z);
            }
            return iNativeAddAudioSink;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int enableAudioAEDReport(int i, float f) {
        int iNativeEnableAudioAEDReport;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeEnableAudioAEDReport = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeEnableAudioAEDReport = NativeByteAudioKitDeviceFunctions.nativeEnableAudioAEDReport(this.mNativeAdm, i, f);
            }
            return iNativeEnableAudioAEDReport;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int enableAudioVADReport(int i, float f) {
        int iNativeEnableAudioVADReport;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeEnableAudioVADReport = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeEnableAudioVADReport = NativeByteAudioKitDeviceFunctions.nativeEnableAudioVADReport(this.mNativeAdm, i, f);
            }
            return iNativeEnableAudioVADReport;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int setAudioProperty(BAudioKitAudioDevicePropertyKey bAudioKitAudioDevicePropertyKey, BAudioKitAudioProperty bAudioKitAudioProperty) {
        int iNativeSetAudioProperty;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeSetAudioProperty = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAudioProperty = NativeByteAudioKitDeviceFunctions.nativeSetAudioProperty(this.mNativeAdm, bAudioKitAudioDevicePropertyKey.value(), bAudioKitAudioProperty);
            }
            return iNativeSetAudioProperty;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int startAudioDump(BAudioKitAudioDumpConfig bAudioKitAudioDumpConfig, String str) {
        int iNativeStartAudioDump;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeStartAudioDump = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStartAudioDump = NativeByteAudioKitDeviceFunctions.nativeStartAudioDump(this.mNativeAdm, bAudioKitAudioDumpConfig, str);
            }
            return iNativeStartAudioDump;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int startHWEchoTest(String str, Object obj) {
        int iNativeStartHWEchoTest;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeStartHWEchoTest = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStartHWEchoTest = NativeByteAudioKitDeviceFunctions.nativeStartHWEchoTest(this.mNativeAdm, str);
            }
            return iNativeStartHWEchoTest;
        } finally {
            this.lock.unlock();
        }
    }

    public ByteAudioKitDeviceModule(BAudioKitADMType bAudioKitADMType, IBAudioKitADMObserver iBAudioKitADMObserver, BAudioKitADMConfig bAudioKitADMConfig) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.lock = new ReentrantLock();
        this.mNativeAdm = 0L;
        this.mOtherAudiokitObservers = null;
        Context context = bAudioKitADMConfig.context;
        this.mContext = context;
        this.mContext = context.getApplicationContext();
        if (iBAudioKitADMObserver == null) {
            this.mNativeAdm = NativeByteAudioKitDeviceFunctions.nativeAllocAudioDeviceModule(bAudioKitADMType.value(), null, hashCode(), bAudioKitADMConfig, this.mContext);
            return;
        }
        BAudioKitADMObserver bAudioKitADMObserver = new BAudioKitADMObserver();
        this.mAudiokitObserver = bAudioKitADMObserver;
        bAudioKitADMObserver.setBAudioKitADMObserver(iBAudioKitADMObserver, this);
        this.mNativeAdm = NativeByteAudioKitDeviceFunctions.nativeAllocAudioDeviceModule(bAudioKitADMType.value(), this.mAudiokitObserver, hashCode(), bAudioKitADMConfig, this.mContext);
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitDevice
    public int setAudioScenario(BAudioKitAudioSceneType bAudioKitAudioSceneType, BAudioKitAudioScenarioType bAudioKitAudioScenarioType, String str) {
        int iNativeSetAudioScenario3;
        this.lock.lock();
        try {
            if (admInvalid()) {
                iNativeSetAudioScenario3 = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAudioScenario3 = NativeByteAudioKitDeviceFunctions.nativeSetAudioScenario3(this.mNativeAdm, bAudioKitAudioSceneType.value(), bAudioKitAudioScenarioType.value(), str);
            }
            return iNativeSetAudioScenario3;
        } finally {
            this.lock.unlock();
        }
    }
}
