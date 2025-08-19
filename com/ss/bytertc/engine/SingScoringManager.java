package com.ss.bytertc.engine;

import com.ss.bytertc.engine.audio.ISingScoringManager;
import com.ss.bytertc.engine.data.SingScoringConfig;
import com.ss.bytertc.engine.data.StandardPitchInfo;
import com.ss.bytertc.engine.handler.NativeSingScoringEventHandler;
import com.ss.bytertc.engine.utils.LogUtil;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes49.dex */
public class SingScoringManager extends ISingScoringManager {
    public final ReentrantReadWriteLock.ReadLock mJniReadLock;
    public final ReentrantReadWriteLock.WriteLock mJniWriteLock;
    public NativeSingScoringEventHandler mNativeHandler;
    public long mNativeRTCVideoEngine;
    public long mNativeSingScoringManager;
    public final ReentrantReadWriteLock mReadWriteLock;
    public WeakReference<ISingScoringEventHandler> mSingScoringEventHandler;

    public ISingScoringEventHandler getSingScoringEventHandler() {
        return this.mSingScoringEventHandler.get();
    }

    public void destroy() {
        this.mJniWriteLock.lock();
        try {
            this.mNativeSingScoringManager = 0L;
        } finally {
            this.mJniWriteLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.audio.ISingScoringManager
    public int getAverageScore() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeSingScoringManager;
            if (j == 0) {
                LogUtil.e("SingScoringManager", "native SingScoringManager is invalid, getAverageScore failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            return NativeSingScoringManagerFunctions.nativeGetAverageScore(j);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.audio.ISingScoringManager
    public int getLastSentenceScore() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeSingScoringManager;
            if (j == 0) {
                LogUtil.e("SingScoringManager", "native SingScoringManager is invalid, getLastSentenceScore failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            return NativeSingScoringManagerFunctions.nativeGetLastSentenceScore(j);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.audio.ISingScoringManager
    public int getTotalScore() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeSingScoringManager;
            if (j == 0) {
                LogUtil.e("SingScoringManager", "native SingScoringManager is invalid, getTotalScore failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            return NativeSingScoringManagerFunctions.nativeGetTotalScore(j);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.audio.ISingScoringManager
    public int stopSingScoring() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeSingScoringManager;
            if (j == 0) {
                LogUtil.e("SingScoringManager", "native SingScoringManager is invalid, stopSingScoring failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            return NativeSingScoringManagerFunctions.nativeStopSingScoring(j);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.audio.ISingScoringManager
    public List<StandardPitchInfo> getStandardPitchInfo(String str) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeSingScoringManager;
            if (j == 0) {
                LogUtil.e("SingScoringManager", "native SingScoringManager is invalid, getStandardPitchInfo failed.");
                this.mJniReadLock.unlock();
                return null;
            }
            return Arrays.asList(NativeSingScoringManagerFunctions.nativeGetStandardPitchInfo(j, str));
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.audio.ISingScoringManager
    public int setSingScoringConfig(SingScoringConfig singScoringConfig) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeSingScoringManager;
            if (j == 0) {
                LogUtil.e("SingScoringManager", "native SingScoringManager is invalid, setSingScoringConfig failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            return NativeSingScoringManagerFunctions.nativeSetSingScoringConfig(j, singScoringConfig.sampleRate.value(), singScoringConfig.mode.value(), singScoringConfig.lyricsFilepath, singScoringConfig.midiFilepath);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public SingScoringManager(long j, long j2) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.mJniWriteLock = reentrantReadWriteLock.writeLock();
        this.mNativeRTCVideoEngine = j;
        this.mNativeSingScoringManager = j2;
        this.mNativeHandler = new NativeSingScoringEventHandler(this);
    }

    @Override // com.ss.bytertc.engine.audio.ISingScoringManager
    public int startSingScoring(int i, int i2) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeSingScoringManager;
            if (j == 0) {
                LogUtil.e("SingScoringManager", "native SingScoringManager is invalid, startSingScoring failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            return NativeSingScoringManagerFunctions.nativeStartSingScoring(j, i, i2);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.audio.ISingScoringManager
    public int initSingScoring(String str, String str2, ISingScoringEventHandler iSingScoringEventHandler) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeSingScoringManager == 0) {
                LogUtil.e("SingScoringManager", "native SingScoringManager is invalid, initSingScoring failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            this.mSingScoringEventHandler = new WeakReference<>(iSingScoringEventHandler);
            if (iSingScoringEventHandler == null) {
                return NativeSingScoringManagerFunctions.nativeInitSingScoring(this.mNativeRTCVideoEngine, this.mNativeSingScoringManager, str, str2, null);
            }
            return NativeSingScoringManagerFunctions.nativeInitSingScoring(this.mNativeRTCVideoEngine, this.mNativeSingScoringManager, str, str2, this.mNativeHandler);
        } finally {
            this.mJniReadLock.unlock();
        }
    }
}
