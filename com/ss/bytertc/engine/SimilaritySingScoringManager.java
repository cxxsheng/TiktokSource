package com.ss.bytertc.engine;

import com.ss.bytertc.engine.audio.ISimilaritySingScoringManager;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.SimilaritySingScoringConfig;
import com.ss.bytertc.engine.data.SimilaritySingScoringMode;
import com.ss.bytertc.engine.utils.LogUtil;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes8.dex */
public class SimilaritySingScoringManager extends ISimilaritySingScoringManager {
    public final ReentrantReadWriteLock.ReadLock mJniReadLock;
    public final ReentrantReadWriteLock.WriteLock mJniWriteLock;
    public long mNativeSimilaritySingScoringManager;
    public final ReentrantReadWriteLock mReadWriteLock;

    public void destroy() {
        this.mJniWriteLock.lock();
        try {
            this.mNativeSimilaritySingScoringManager = 0L;
        } finally {
            this.mJniWriteLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.audio.ISimilaritySingScoringManager
    public int getAverageScore() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeSimilaritySingScoringManager;
            if (j == 0) {
                LogUtil.e("SimilaritySingScoringManager", "native SingScoringManager is invalid, getAverageScore failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            return NativeSimilaritySingScoringManagerFunctions.nativeGetAverageSimilarityScore(j);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.audio.ISimilaritySingScoringManager
    public int getLastScore() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeSimilaritySingScoringManager;
            if (j == 0) {
                LogUtil.e("SimilaritySingScoringManager", "native SingScoringManager is invalid, getLastSentenceScore failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            return NativeSimilaritySingScoringManagerFunctions.nativeGetLastSimilarityScore(j);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.audio.ISimilaritySingScoringManager
    public int getTotalScore() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeSimilaritySingScoringManager;
            if (j == 0) {
                LogUtil.e("SimilaritySingScoringManager", "native SingScoringManager is invalid, getTotalScore failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            return NativeSimilaritySingScoringManagerFunctions.nativeGetTotalSimilarityScore(j);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.audio.ISimilaritySingScoringManager
    public int stopSingScoring() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeSimilaritySingScoringManager;
            if (j == 0) {
                LogUtil.e("SimilaritySingScoringManager", "native SingScoringManager is invalid, stopSingScoring failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            return NativeSimilaritySingScoringManagerFunctions.nativeStopSimilaritySingScoring(j);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public SimilaritySingScoringManager(long j) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.mJniWriteLock = reentrantReadWriteLock.writeLock();
        this.mNativeSimilaritySingScoringManager = j;
    }

    @Override // com.ss.bytertc.engine.audio.ISimilaritySingScoringManager
    public int startSingScoring(SimilaritySingScoringConfig similaritySingScoringConfig) {
        SimilaritySingScoringMode similaritySingScoringMode;
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeSimilaritySingScoringManager;
            if (j == 0) {
                LogUtil.e("SimilaritySingScoringManager", "native SingScoringManager is invalid, startSingScoring failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            if (similaritySingScoringConfig != null && similaritySingScoringConfig.refStream != null && (similaritySingScoringMode = similaritySingScoringConfig.mode) != null) {
                int i = similaritySingScoringConfig.calculateIntervalMs;
                int iValue = similaritySingScoringMode.value();
                RemoteStreamKey remoteStreamKey = similaritySingScoringConfig.refStream;
                return NativeSimilaritySingScoringManagerFunctions.nativeStartSimilaritySingScoring(j, i, iValue, remoteStreamKey.roomId, remoteStreamKey.userId, remoteStreamKey.streamIndex.value());
            }
            LogUtil.e("SimilaritySingScoringManager", "native SingScoringManager is invalid, invalid param.");
            this.mJniReadLock.unlock();
            return -2;
        } finally {
            this.mJniReadLock.unlock();
        }
    }
}
