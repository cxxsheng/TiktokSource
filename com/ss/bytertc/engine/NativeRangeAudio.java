package com.ss.bytertc.engine;

import com.ss.bytertc.engine.audio.IRangeAudio;
import com.ss.bytertc.engine.data.Position;
import com.ss.bytertc.engine.data.ReceiveRange;
import com.ss.bytertc.engine.type.AttenuationType;
import com.ss.bytertc.engine.utils.LogUtil;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes8.dex */
public class NativeRangeAudio implements IRangeAudio {
    public final ReentrantReadWriteLock.ReadLock mJniReadLock;
    public final ReentrantReadWriteLock.WriteLock mJniWriteLock;
    public long mNaiveInstance;
    public final ReentrantReadWriteLock mReadWriteLock;

    public static native void nativeEnableRangeAudio(long j, boolean z);

    public static native int nativeSetAttenuationType(long j, int i, float f);

    public static native void nativeSetNoAttenuationFlags(long j, String[] strArr);

    public static native int nativeUpdatePosition(long j, float f, float f2, float f3);

    public static native int nativeUpdateReceiveRange(long j, int i, int i2);

    public void destroy() {
        this.mJniWriteLock.lock();
        try {
            this.mNaiveInstance = 0L;
        } finally {
            this.mJniWriteLock.unlock();
        }
    }

    public NativeRangeAudio(long j) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.mJniWriteLock = reentrantReadWriteLock.writeLock();
        this.mNaiveInstance = j;
    }

    @Override // com.ss.bytertc.engine.audio.IRangeAudio
    public void enableRangeAudio(boolean z) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNaiveInstance;
            if (j == 0) {
                LogUtil.e("NativeRangeAudio", "native RangeAudio is invalid, enableRangeAudio failed.");
            } else {
                nativeEnableRangeAudio(j, z);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.audio.IRangeAudio
    public void setNoAttenuationFlags(List<String> list) {
        this.mJniReadLock.lock();
        try {
            if (this.mNaiveInstance == 0) {
                LogUtil.e("NativeRangeAudio", "native range audio is invalid, setNoAttenuationFlags failed.");
                return;
            }
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            nativeSetNoAttenuationFlags(this.mNaiveInstance, strArr);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.audio.IRangeAudio
    public int updatePosition(Position position) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNaiveInstance;
            if (j == 0) {
                LogUtil.e("NativeRangeAudio", "native RangeAudio is invalid, updatePosition failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            return nativeUpdatePosition(j, position.x, position.y, position.z);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.audio.IRangeAudio
    public int updateReceiveRange(ReceiveRange receiveRange) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNaiveInstance;
            if (j == 0) {
                LogUtil.e("NativeRangeAudio", "native RangeAudio is invalid, updateReceiveRange failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            return nativeUpdateReceiveRange(j, receiveRange.min, receiveRange.max);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.audio.IRangeAudio
    public int setAttenuationModel(AttenuationType attenuationType, float f) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNaiveInstance;
            if (j == 0) {
                LogUtil.e("NativeRangeAudio", "native range audio is invalid, setAttenuationModel failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            return nativeSetAttenuationType(j, attenuationType.value(), f);
        } finally {
            this.mJniReadLock.unlock();
        }
    }
}
