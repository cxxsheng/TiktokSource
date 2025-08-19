package com.ss.bytertc.engine;

import com.ss.bytertc.engine.data.ReturnStatus;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes49.dex */
public class RTCAudioDeviceManager implements IRTCAudioDeviceManager {
    public long mAudioDeviceManager;
    public final ReentrantReadWriteLock.ReadLock mJniReadLock;
    public final ReentrantReadWriteLock.WriteLock mJniWriteLock;
    public final ReentrantReadWriteLock mReadWriteLock;

    public void destroy() {
        this.mJniWriteLock.lock();
        try {
            this.mAudioDeviceManager = -1L;
        } finally {
            this.mJniWriteLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IRTCAudioDeviceManager
    public int stopAudioDevicePlayTest() {
        int iNativeStopAudioDevicePlayTest;
        this.mJniReadLock.lock();
        try {
            long j = this.mAudioDeviceManager;
            if (j == -1) {
                iNativeStopAudioDevicePlayTest = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStopAudioDevicePlayTest = NativeAudioDeviceManagerFunctions.nativeStopAudioDevicePlayTest(j);
            }
            return iNativeStopAudioDevicePlayTest;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IRTCAudioDeviceManager
    public int stopAudioDeviceRecordAndPlayTest() {
        int iNativeStopAudioDeviceRecordAndPlayTest;
        this.mJniReadLock.lock();
        try {
            long j = this.mAudioDeviceManager;
            if (j == -1) {
                iNativeStopAudioDeviceRecordAndPlayTest = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStopAudioDeviceRecordAndPlayTest = NativeAudioDeviceManagerFunctions.nativeStopAudioDeviceRecordAndPlayTest(j);
            }
            return iNativeStopAudioDeviceRecordAndPlayTest;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IRTCAudioDeviceManager
    public int stopAudioPlaybackDeviceTest() {
        int iNativeStopAudioPlaybackDeviceTest;
        this.mJniReadLock.lock();
        try {
            long j = this.mAudioDeviceManager;
            if (j == -1) {
                iNativeStopAudioPlaybackDeviceTest = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStopAudioPlaybackDeviceTest = NativeAudioDeviceManagerFunctions.nativeStopAudioPlaybackDeviceTest(j);
            }
            return iNativeStopAudioPlaybackDeviceTest;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public RTCAudioDeviceManager(long j) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.mJniWriteLock = reentrantReadWriteLock.writeLock();
        this.mAudioDeviceManager = j;
    }

    @Override // com.ss.bytertc.engine.IRTCAudioDeviceManager
    public int startAudioDeviceRecordTest(int i) {
        int iNativeStartAudioDeviceRecordTest;
        this.mJniReadLock.lock();
        try {
            long j = this.mAudioDeviceManager;
            if (j == -1) {
                iNativeStartAudioDeviceRecordTest = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStartAudioDeviceRecordTest = NativeAudioDeviceManagerFunctions.nativeStartAudioDeviceRecordTest(j, i);
            }
            return iNativeStartAudioDeviceRecordTest;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IRTCAudioDeviceManager
    public int startAudioPlaybackDeviceTest(String str, int i) {
        int iNativeStartAudioPlaybackDeviceTest;
        this.mJniReadLock.lock();
        try {
            long j = this.mAudioDeviceManager;
            if (j == -1) {
                iNativeStartAudioPlaybackDeviceTest = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStartAudioPlaybackDeviceTest = NativeAudioDeviceManagerFunctions.nativeStartAudioPlaybackDeviceTest(j, str, i);
            }
            return iNativeStartAudioPlaybackDeviceTest;
        } finally {
            this.mJniReadLock.unlock();
        }
    }
}
