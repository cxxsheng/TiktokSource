package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAACWriterConfig;
import com.ss.byteaudiokit.type.BAudioKitAudioProperty;
import com.ss.byteaudiokit.type.BAudioKitMp4WriterConfig;
import com.ss.byteaudiokit.type.BAudioKitStatus;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioInputStreamConfig;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioStreamPropertyKey;
import com.ss.byteaudiokit.type.stream.BAudioKitInputStreamReport;
import com.ss.byteaudiokit.type.stream.BAudioKitRecordingResult;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes49.dex */
public class BAudioKitAudioInputStreamImpl extends BAudioKitAudioInputStream {
    public final ReentrantLock lock;
    public final ReentrantReadWriteLock.ReadLock mJniReadLock;
    public long mNativeInputStream;
    public final ReentrantReadWriteLock mReadWriteLock;
    public String mStreamName;
    public IBAudioKitAudioRecorderObserver recorderObserver;

    private boolean inputStreamInvalid() {
        if (this.mNativeInputStream == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public double getAudioLevelFullRange() {
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                this.lock.unlock();
                return 0.0d;
            }
            return NativeByteAudioKitInputStreamFunctions.nativeGetAudioLevelFullRange(this.mNativeInputStream);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public boolean getEnableMixingReport() {
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                this.lock.unlock();
                return false;
            }
            return NativeByteAudioKitInputStreamFunctions.nativeGetEnableMixingReport(this.mNativeInputStream);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int getGainFactor() {
        int iNativeGetGainFactor;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeGetGainFactor = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeGetGainFactor = NativeByteAudioKitInputStreamFunctions.nativeGetGainFactor(this.mNativeInputStream);
            }
            return iNativeGetGainFactor;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public BAudioKitInputStreamReport getInputStreamReport() {
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                this.lock.unlock();
                return null;
            }
            return NativeByteAudioKitInputStreamFunctions.nativeGetInputStreamReport(this.mNativeInputStream);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public boolean getMute() {
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                this.lock.unlock();
                return false;
            }
            return NativeByteAudioKitInputStreamFunctions.nativeGetMute(this.mNativeInputStream);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public float[] getSendSpectrumIndication() {
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                this.lock.unlock();
                return null;
            }
            return NativeByteAudioKitInputStreamFunctions.nativeGetSendSpectrumIndication(this.mNativeInputStream);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int getSendVadIndication() {
        int iNativeGetSendVadIndication;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeGetSendVadIndication = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeGetSendVadIndication = NativeByteAudioKitInputStreamFunctions.nativeGetSendVadIndication(this.mNativeInputStream);
            }
            return iNativeGetSendVadIndication;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int getSyncInfoQueueSize() {
        int iNativeGetSyncInfoQueueSize;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeGetSyncInfoQueueSize = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeGetSyncInfoQueueSize = NativeByteAudioKitInputStreamFunctions.nativeGetSyncInfoQueueSize(this.mNativeInputStream);
            }
            return iNativeGetSyncInfoQueueSize;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int init() {
        int iNativeInit;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeInit = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeInit = NativeByteAudioKitInputStreamFunctions.nativeInit(this.mNativeInputStream);
            }
            return iNativeInit;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int release() {
        int iNativeRelease;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeRelease = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeRelease = NativeByteAudioKitInputStreamFunctions.nativeRelease(this.mNativeInputStream);
                this.mNativeInputStream = 0L;
            }
            return iNativeRelease;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int stop() {
        int iNativeStop;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeStop = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStop = NativeByteAudioKitInputStreamFunctions.nativeStop(this.mNativeInputStream);
            }
            return iNativeStop;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int stopAACWriter() {
        int iNativeStopAACWriter;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeStopAACWriter = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStopAACWriter = NativeByteAudioKitInputStreamFunctions.nativeStopAACWriter(this.mNativeInputStream);
            }
            return iNativeStopAACWriter;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int stopMp4Writer() {
        int iNativeStopMp4Writer;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeStopMp4Writer = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStopMp4Writer = NativeByteAudioKitInputStreamFunctions.nativeStopMp4Writer(this.mNativeInputStream);
            }
            return iNativeStopMp4Writer;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public BAudioKitRecordingResult stopMp4WriterWithResult() {
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                this.lock.unlock();
                return null;
            }
            return NativeByteAudioKitInputStreamFunctions.nativeStopMp4WriterWithResult(this.mNativeInputStream);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public BAudioKitAudioProperty getAudioProperty(BAudioKitAudioStreamPropertyKey bAudioKitAudioStreamPropertyKey) {
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                this.lock.unlock();
                return null;
            }
            return NativeByteAudioKitInputStreamFunctions.nativeGetAudioProperty(this.mNativeInputStream, bAudioKitAudioStreamPropertyKey.value());
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int removeAudioProcessor(IBAudioKitAudioStreamProcessor iBAudioKitAudioStreamProcessor) {
        int iNativeRemoveAudioProcessor;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeRemoveAudioProcessor = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeRemoveAudioProcessor = NativeByteAudioKitInputStreamFunctions.nativeRemoveAudioProcessor(this.mNativeInputStream, iBAudioKitAudioStreamProcessor);
            }
            return iNativeRemoveAudioProcessor;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int removeAudioSink(IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink) {
        int iNativeRemoveAudioSink;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeRemoveAudioSink = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeRemoveAudioSink = NativeByteAudioKitInputStreamFunctions.nativeRemoveAudioSink(this.mNativeInputStream, iBAudioKitAudioStreamSink);
            }
            return iNativeRemoveAudioSink;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int setAudioStreamConfig(BAudioKitAudioInputStreamConfig bAudioKitAudioInputStreamConfig) {
        int iNativeSetAudioStreamConfig;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeSetAudioStreamConfig = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAudioStreamConfig = NativeByteAudioKitInputStreamFunctions.nativeSetAudioStreamConfig(this.mNativeInputStream, bAudioKitAudioInputStreamConfig);
            }
            return iNativeSetAudioStreamConfig;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int setGainFactor(int i) {
        int iNativeSetGainFactor;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeSetGainFactor = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetGainFactor = NativeByteAudioKitInputStreamFunctions.nativeSetGainFactor(this.mNativeInputStream, i);
            }
            return iNativeSetGainFactor;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int setMute(boolean z) {
        int iNativeSetMute;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeSetMute = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetMute = NativeByteAudioKitInputStreamFunctions.nativeSetMute(this.mNativeInputStream, z);
            }
            return iNativeSetMute;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int setVolume(int i) {
        int iNativeSetVolume;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeSetVolume = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetVolume = NativeByteAudioKitInputStreamFunctions.nativeSetVolume(this.mNativeInputStream, i);
            }
            return iNativeSetVolume;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int startAACWriter(BAudioKitAACWriterConfig bAudioKitAACWriterConfig) {
        int iNativeStartAACWriter;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeStartAACWriter = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStartAACWriter = NativeByteAudioKitInputStreamFunctions.nativeStartAACWriter(this.mNativeInputStream, bAudioKitAACWriterConfig);
            }
            return iNativeStartAACWriter;
        } finally {
            this.lock.unlock();
        }
    }

    public BAudioKitAudioInputStreamImpl(long j, String str) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.lock = new ReentrantLock();
        this.recorderObserver = null;
        this.mNativeInputStream = j;
        this.mStreamName = str;
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int addAudioProcessor(IBAudioKitAudioStreamProcessor iBAudioKitAudioStreamProcessor, boolean z) {
        int iNativeAddAudioProcessor;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeAddAudioProcessor = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeAddAudioProcessor = NativeByteAudioKitInputStreamFunctions.nativeAddAudioProcessor(this.mNativeInputStream, iBAudioKitAudioStreamProcessor);
            }
            return iNativeAddAudioProcessor;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int addAudioSink(IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink, boolean z) {
        int iNativeAddAudioSink;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeAddAudioSink = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeAddAudioSink = NativeByteAudioKitInputStreamFunctions.nativeAddAudioSink(this.mNativeInputStream, iBAudioKitAudioStreamSink, z);
            }
            return iNativeAddAudioSink;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int setAudioProperty(BAudioKitAudioStreamPropertyKey bAudioKitAudioStreamPropertyKey, BAudioKitAudioProperty bAudioKitAudioProperty) {
        int iNativeSetAudioProperty;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeSetAudioProperty = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAudioProperty = NativeByteAudioKitInputStreamFunctions.nativeSetAudioProperty(this.mNativeInputStream, bAudioKitAudioStreamPropertyKey.value(), bAudioKitAudioProperty);
            }
            return iNativeSetAudioProperty;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int start(IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink, boolean z) {
        int iNativeStart;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeStart = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStart = NativeByteAudioKitInputStreamFunctions.nativeStart(this.mNativeInputStream, iBAudioKitAudioStreamSink, z);
            }
            return iNativeStart;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int startMp4Writer(BAudioKitMp4WriterConfig bAudioKitMp4WriterConfig, IBAudioKitAudioRecorderObserver iBAudioKitAudioRecorderObserver) {
        int iNativeStartMp4Writer;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeStartMp4Writer = BAudioKitStatus.INVALID_STATE.value();
            } else {
                this.recorderObserver = iBAudioKitAudioRecorderObserver;
                iNativeStartMp4Writer = NativeByteAudioKitInputStreamFunctions.nativeStartMp4Writer(this.mNativeInputStream, bAudioKitMp4WriterConfig, iBAudioKitAudioRecorderObserver);
            }
            return iNativeStartMp4Writer;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int startMp4WriterWithResult(BAudioKitMp4WriterConfig bAudioKitMp4WriterConfig, IBAudioKitAudioRecorderObserver iBAudioKitAudioRecorderObserver) {
        int iNativeStartMp4WriterWithResult;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeStartMp4WriterWithResult = BAudioKitStatus.INVALID_STATE.value();
            } else {
                this.recorderObserver = iBAudioKitAudioRecorderObserver;
                iNativeStartMp4WriterWithResult = NativeByteAudioKitInputStreamFunctions.nativeStartMp4WriterWithResult(this.mNativeInputStream, bAudioKitMp4WriterConfig, iBAudioKitAudioRecorderObserver);
            }
            return iNativeStartMp4WriterWithResult;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioInputStream
    public int setStreamSyncInfo(String str, int i, int i2) {
        int iNativeSetStreamSyncInfo;
        this.lock.lock();
        try {
            if (inputStreamInvalid()) {
                iNativeSetStreamSyncInfo = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetStreamSyncInfo = NativeByteAudioKitInputStreamFunctions.nativeSetStreamSyncInfo(this.mNativeInputStream, str, i, i2);
            }
            return iNativeSetStreamSyncInfo;
        } finally {
            this.lock.unlock();
        }
    }
}
