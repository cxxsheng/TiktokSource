package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAudioFrame;
import com.ss.byteaudiokit.type.BAudioKitAudioProperty;
import com.ss.byteaudiokit.type.BAudioKitAuxStreamReport;
import com.ss.byteaudiokit.type.BAudioKitMixingWithInputStreamOption;
import com.ss.byteaudiokit.type.BAudioKitReadOptions;
import com.ss.byteaudiokit.type.BAudioKitStatus;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioAuxStreamConfig;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioStreamPropertyKey;
import com.ss.byteaudiokit.type.stream.BAudioKitSingScoringConfig;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes49.dex */
public class BAudioKitAudioAuxStreamImpl extends BAudioKitAudioAuxStream {
    public final ReentrantLock lock;
    public final ReentrantReadWriteLock.ReadLock mJniReadLock;
    public long mNativeAuxStream;
    public final ReentrantReadWriteLock mReadWriteLock;
    public String mStreamName;

    private boolean auxStreamInvalid() {
        if (this.mNativeAuxStream == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public BAudioKitAuxStreamReport getAuxStreamReport() {
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                this.lock.unlock();
                return null;
            }
            return NativeBAudioKitAuxStreamFunctions.nativeGetAuxStreamReport(this.mNativeAuxStream);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int getCurrentPositionsMs() {
        int iNativeGetCurrentPositionsMs;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeGetCurrentPositionsMs = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeGetCurrentPositionsMs = NativeBAudioKitAuxStreamFunctions.nativeGetCurrentPositionsMs(this.mNativeAuxStream);
            }
            return iNativeGetCurrentPositionsMs;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int getDurationMs() {
        int iNativeGetDurationMs;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeGetDurationMs = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeGetDurationMs = NativeBAudioKitAuxStreamFunctions.nativeGetDurationMs(this.mNativeAuxStream);
            }
            return iNativeGetDurationMs;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public float getLastScore() {
        float fNativeGetLastScore;
        this.lock.lock();
        try {
            if (!auxStreamInvalid()) {
                fNativeGetLastScore = NativeBAudioKitAuxStreamFunctions.nativeGetLastScore(this.mNativeAuxStream);
            } else {
                fNativeGetLastScore = BAudioKitStatus.INVALID_STATE.value();
            }
            return fNativeGetLastScore;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public float getTotalScore() {
        float fNativeGetTotalScore;
        this.lock.lock();
        try {
            if (!auxStreamInvalid()) {
                fNativeGetTotalScore = NativeBAudioKitAuxStreamFunctions.nativeGetTotalScore(this.mNativeAuxStream);
            } else {
                fNativeGetTotalScore = BAudioKitStatus.INVALID_STATE.value();
            }
            return fNativeGetTotalScore;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int getTrackCount() {
        int iNativeGetTrackCount;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeGetTrackCount = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeGetTrackCount = NativeBAudioKitAuxStreamFunctions.nativeGetTrackCount(this.mNativeAuxStream);
            }
            return iNativeGetTrackCount;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int init() {
        int iNativeInit;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeInit = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeInit = NativeBAudioKitAuxStreamFunctions.nativeInit(this.mNativeAuxStream);
            }
            return iNativeInit;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public boolean isPaused() {
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                this.lock.unlock();
                return false;
            }
            return NativeBAudioKitAuxStreamFunctions.nativeIsPaused(this.mNativeAuxStream);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public boolean isPlaying() {
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                this.lock.unlock();
                return false;
            }
            return NativeBAudioKitAuxStreamFunctions.nativeIsPlaying(this.mNativeAuxStream);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public boolean isPrepared() {
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                this.lock.unlock();
                return false;
            }
            return NativeBAudioKitAuxStreamFunctions.nativeIsPrepared(this.mNativeAuxStream);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int pause() {
        int iNativePause;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativePause = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativePause = NativeBAudioKitAuxStreamFunctions.nativePause(this.mNativeAuxStream);
            }
            return iNativePause;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int prepare() {
        int iNativePrepare;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativePrepare = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativePrepare = NativeBAudioKitAuxStreamFunctions.nativePrepare(this.mNativeAuxStream);
            }
            return iNativePrepare;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int release() {
        int iNativeRelease;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeRelease = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeRelease = NativeBAudioKitAuxStreamFunctions.nativeRelease(this.mNativeAuxStream);
                this.mNativeAuxStream = 0L;
            }
            return iNativeRelease;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int removeAllTracks() {
        int iNativeRemoveAllTracks;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeRemoveAllTracks = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeRemoveAllTracks = NativeBAudioKitAuxStreamFunctions.nativeRemoveAllTracks(this.mNativeAuxStream);
            }
            return iNativeRemoveAllTracks;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int resume() {
        int iNativeResume;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeResume = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeResume = NativeBAudioKitAuxStreamFunctions.nativeResume(this.mNativeAuxStream);
            }
            return iNativeResume;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int start() {
        int iNativeStart;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeStart = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStart = NativeBAudioKitAuxStreamFunctions.nativeStart(this.mNativeAuxStream);
            }
            return iNativeStart;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int stop() {
        int iNativeStop;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeStop = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStop = NativeBAudioKitAuxStreamFunctions.nativeStop(this.mNativeAuxStream);
            }
            return iNativeStop;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int stopSingScoring() {
        int iNativeStopSingScoring;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeStopSingScoring = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStopSingScoring = NativeBAudioKitAuxStreamFunctions.nativeStopSingScoring(this.mNativeAuxStream);
            }
            return iNativeStopSingScoring;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int changeSource(int i) {
        int iNativeChangeSource;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeChangeSource = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeChangeSource = NativeBAudioKitAuxStreamFunctions.nativeChangeSource(this.mNativeAuxStream, i);
            }
            return iNativeChangeSource;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public BAudioKitAudioProperty getAudioProperty(BAudioKitAudioStreamPropertyKey bAudioKitAudioStreamPropertyKey) {
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                this.lock.unlock();
                return null;
            }
            return NativeBAudioKitAuxStreamFunctions.nativeGetAudioProperty(this.mNativeAuxStream, bAudioKitAudioStreamPropertyKey.value());
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int pushAudioFrame(BAudioKitAudioFrame bAudioKitAudioFrame) {
        int iNativePushAudioFrame;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativePushAudioFrame = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativePushAudioFrame = NativeBAudioKitAuxStreamFunctions.nativePushAudioFrame(this.mNativeAuxStream, bAudioKitAudioFrame);
            }
            return iNativePushAudioFrame;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int removeExternalTrack(int i) {
        int iNativeRemoveExternalTrack;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeRemoveExternalTrack = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeRemoveExternalTrack = NativeBAudioKitAuxStreamFunctions.nativeRemoveExternalTrack(this.mNativeAuxStream, i);
            }
            return iNativeRemoveExternalTrack;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int removeTrackWithId(int i) {
        int iNativeRemoveTrackWithId;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeRemoveTrackWithId = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeRemoveTrackWithId = NativeBAudioKitAuxStreamFunctions.nativeRemoveTrackWithId(this.mNativeAuxStream, i);
            }
            return iNativeRemoveTrackWithId;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int seekTo(int i) {
        int iNativeSeekTo;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeSeekTo = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSeekTo = NativeBAudioKitAuxStreamFunctions.nativeSeekTo(this.mNativeAuxStream, i);
            }
            return iNativeSeekTo;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int selectTrack(int i) {
        int iNativeSelectTrack;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeSelectTrack = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSelectTrack = NativeBAudioKitAuxStreamFunctions.nativeSelectTrack(this.mNativeAuxStream, i);
            }
            return iNativeSelectTrack;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int setAudioStreamConfig(BAudioKitAudioAuxStreamConfig bAudioKitAudioAuxStreamConfig) {
        int iNativeSetAudioStreamConfig;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeSetAudioStreamConfig = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAudioStreamConfig = NativeBAudioKitAuxStreamFunctions.nativeSetAudioStreamConfig(this.mNativeAuxStream, bAudioKitAudioAuxStreamConfig);
            }
            return iNativeSetAudioStreamConfig;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int setAuxFrameObserver(IBAudioKitAuxStreamFrameObserver iBAudioKitAuxStreamFrameObserver) {
        int iNativeSetAuxFrameObserver;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeSetAuxFrameObserver = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAuxFrameObserver = NativeBAudioKitAuxStreamFunctions.nativeSetAuxFrameObserver(this.mNativeAuxStream, iBAudioKitAuxStreamFrameObserver);
            }
            return iNativeSetAuxFrameObserver;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int setDataSourceWithMemBlock(IBAudioKitAudioStreamSource iBAudioKitAudioStreamSource) {
        int iNativeSetDataSourceWithMemBlock;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeSetDataSourceWithMemBlock = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetDataSourceWithMemBlock = NativeBAudioKitAuxStreamFunctions.nativeSetDataSourceWithMemBlock(this.mNativeAuxStream, iBAudioKitAudioStreamSource);
            }
            return iNativeSetDataSourceWithMemBlock;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int setMixingOptionWithADMOption(BAudioKitAudioAuxStreamConfig.BAudioKitMixingWithADMOption bAudioKitMixingWithADMOption) {
        int iNativeSetMixingOptionWithADMOption;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeSetMixingOptionWithADMOption = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetMixingOptionWithADMOption = NativeBAudioKitAuxStreamFunctions.nativeSetMixingOptionWithADMOption(this.mNativeAuxStream, bAudioKitMixingWithADMOption);
            }
            return iNativeSetMixingOptionWithADMOption;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int setMixingOptionWithInputStreamOption(BAudioKitMixingWithInputStreamOption bAudioKitMixingWithInputStreamOption) {
        int iNativeSetMixingOptionWithInputStreamOption;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeSetMixingOptionWithInputStreamOption = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetMixingOptionWithInputStreamOption = NativeBAudioKitAuxStreamFunctions.nativeSetMixingOptionWithInputStreamOption(this.mNativeAuxStream, bAudioKitMixingWithInputStreamOption);
            }
            return iNativeSetMixingOptionWithInputStreamOption;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int setVolume(int i) {
        int iNativeSetVolume;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeSetVolume = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetVolume = NativeBAudioKitAuxStreamFunctions.nativeSetVolume(this.mNativeAuxStream, i);
            }
            return iNativeSetVolume;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int startSingScoring(BAudioKitSingScoringConfig bAudioKitSingScoringConfig) {
        int iNativeStartSingScoring;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeStartSingScoring = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStartSingScoring = NativeBAudioKitAuxStreamFunctions.nativeStartSingScoring(this.mNativeAuxStream, bAudioKitSingScoringConfig);
            }
            return iNativeStartSingScoring;
        } finally {
            this.lock.unlock();
        }
    }

    public BAudioKitAudioAuxStreamImpl(long j, String str) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.lock = new ReentrantLock();
        this.mNativeAuxStream = j;
        this.mStreamName = str;
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int addExternalTrack(int i, IBAudioKitAudioTrackSource iBAudioKitAudioTrackSource) {
        int iNativeAddExternalTrack;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeAddExternalTrack = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeAddExternalTrack = NativeBAudioKitAuxStreamFunctions.nativeAddExternalTrack(this.mNativeAuxStream, i, iBAudioKitAudioTrackSource);
            }
            return iNativeAddExternalTrack;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int setAudioProperty(BAudioKitAudioStreamPropertyKey bAudioKitAudioStreamPropertyKey, BAudioKitAudioProperty bAudioKitAudioProperty) {
        int iNativeSetAudioProperty;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeSetAudioProperty = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAudioProperty = NativeBAudioKitAuxStreamFunctions.nativeSetAudioProperty(this.mNativeAuxStream, bAudioKitAudioStreamPropertyKey.value(), bAudioKitAudioProperty);
            }
            return iNativeSetAudioProperty;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int setDataSourceWithFilePath(String str, BAudioKitReadOptions bAudioKitReadOptions) {
        int iNativeSetDataSourceWithFilePath;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeSetDataSourceWithFilePath = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetDataSourceWithFilePath = NativeBAudioKitAuxStreamFunctions.nativeSetDataSourceWithFilePath(this.mNativeAuxStream, str, bAudioKitReadOptions);
            }
            return iNativeSetDataSourceWithFilePath;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int setDataSourceWithPreloadCache(String str, BAudioKitReadOptions bAudioKitReadOptions) {
        int iNativeSetDataSourceWithPreloadCache;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeSetDataSourceWithPreloadCache = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetDataSourceWithPreloadCache = NativeBAudioKitAuxStreamFunctions.nativeSetDataSourceWithPreloadCache(this.mNativeAuxStream, str, bAudioKitReadOptions);
            }
            return iNativeSetDataSourceWithPreloadCache;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioAuxStream
    public int setDualDataSourceWithFilePath(String str, String str2, BAudioKitReadOptions bAudioKitReadOptions) {
        int iNativeSetDualDataSourceWithFilePath;
        this.lock.lock();
        try {
            if (auxStreamInvalid()) {
                iNativeSetDualDataSourceWithFilePath = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetDualDataSourceWithFilePath = NativeBAudioKitAuxStreamFunctions.nativeSetDualDataSourceWithFilePath(this.mNativeAuxStream, str, str2, bAudioKitReadOptions);
            }
            return iNativeSetDualDataSourceWithFilePath;
        } finally {
            this.lock.unlock();
        }
    }
}
