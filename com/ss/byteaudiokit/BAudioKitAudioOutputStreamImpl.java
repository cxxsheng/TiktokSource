package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAACWriterConfig;
import com.ss.byteaudiokit.type.BAudioKitAudioProperty;
import com.ss.byteaudiokit.type.BAudioKitMp4WriterConfig;
import com.ss.byteaudiokit.type.BAudioKitStatus;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioOutputStreamConfig;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioStreamPropertyKey;
import com.ss.byteaudiokit.type.stream.BAudioKitOutputStreamReport;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes49.dex */
public class BAudioKitAudioOutputStreamImpl extends BAudioKitAudioOutputStream {
    public final ReentrantLock lock;
    public final ReentrantReadWriteLock.ReadLock mJniReadLock;
    public long mNativeOutputStream;
    public final ReentrantReadWriteLock mReadWriteLock;
    public String mStreamName;

    private boolean outputStreamInvalid() {
        if (this.mNativeOutputStream == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int getGainFactor() {
        int iNativeGetGainFactor;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeGetGainFactor = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeGetGainFactor = NativeByteAudioKitOutputStreamFunctions.nativeGetGainFactor(this.mNativeOutputStream);
            }
            return iNativeGetGainFactor;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public boolean getMute() {
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                this.lock.unlock();
                return false;
            }
            return NativeByteAudioKitOutputStreamFunctions.nativeGetMute(this.mNativeOutputStream);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public BAudioKitOutputStreamReport getOutputStreamReport() {
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                this.lock.unlock();
                return null;
            }
            return NativeByteAudioKitOutputStreamFunctions.nativeGetOutputStreamReport(this.mNativeOutputStream);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int init() {
        int iNativeInit;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeInit = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeInit = NativeByteAudioKitOutputStreamFunctions.nativeInit(this.mNativeOutputStream);
            }
            return iNativeInit;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int release() {
        int iNativeRelease;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeRelease = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeRelease = NativeByteAudioKitOutputStreamFunctions.nativeRelease(this.mNativeOutputStream);
                this.mNativeOutputStream = 0L;
            }
            return iNativeRelease;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int stop() {
        int iNativeStop;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeStop = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStop = NativeByteAudioKitOutputStreamFunctions.nativeStop(this.mNativeOutputStream);
            }
            return iNativeStop;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int stopAACWriter() {
        int iNativeStopAACWriter;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeStopAACWriter = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStopAACWriter = NativeByteAudioKitOutputStreamFunctions.nativeStopAACWriter(this.mNativeOutputStream);
            }
            return iNativeStopAACWriter;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int stopMp4Writer() {
        int iNativeStopMp4Writer;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeStopMp4Writer = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStopMp4Writer = NativeByteAudioKitOutputStreamFunctions.nativeStopMp4Writer(this.mNativeOutputStream);
            }
            return iNativeStopMp4Writer;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int addAudioProcessor(IBAudioKitAudioStreamProcessor iBAudioKitAudioStreamProcessor) {
        int iNativeAddAudioProcessor;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeAddAudioProcessor = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeAddAudioProcessor = NativeByteAudioKitOutputStreamFunctions.nativeAddAudioProcessor(this.mNativeOutputStream, iBAudioKitAudioStreamProcessor);
            }
            return iNativeAddAudioProcessor;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public BAudioKitAudioProperty getAudioProperty(BAudioKitAudioStreamPropertyKey bAudioKitAudioStreamPropertyKey) {
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                this.lock.unlock();
                return null;
            }
            return NativeByteAudioKitOutputStreamFunctions.nativeGetAudioProperty(this.mNativeOutputStream, bAudioKitAudioStreamPropertyKey.value());
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int removeAudioProcessor(IBAudioKitAudioStreamProcessor iBAudioKitAudioStreamProcessor) {
        int iNativeRemoveAudioProcessor;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeRemoveAudioProcessor = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeRemoveAudioProcessor = NativeByteAudioKitOutputStreamFunctions.nativeRemoveAudioProcessor(this.mNativeOutputStream, iBAudioKitAudioStreamProcessor);
            }
            return iNativeRemoveAudioProcessor;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int removeAudioSink(IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink) {
        int iNativeRemoveAudioSink;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeRemoveAudioSink = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeRemoveAudioSink = NativeByteAudioKitOutputStreamFunctions.nativeRemoveAudioSink(this.mNativeOutputStream, iBAudioKitAudioStreamSink);
            }
            return iNativeRemoveAudioSink;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int setAudioStreamConfig(BAudioKitAudioOutputStreamConfig bAudioKitAudioOutputStreamConfig) {
        int iNativeSetAudioStreamConfig;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeSetAudioStreamConfig = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAudioStreamConfig = NativeByteAudioKitOutputStreamFunctions.nativeSetAudioStreamConfig(this.mNativeOutputStream, bAudioKitAudioOutputStreamConfig);
            }
            return iNativeSetAudioStreamConfig;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int setGainFactor(int i) {
        int iNativeSetGainFactor;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeSetGainFactor = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetGainFactor = NativeByteAudioKitOutputStreamFunctions.nativeSetGainFactor(this.mNativeOutputStream, i);
            }
            return iNativeSetGainFactor;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int setMute(boolean z) {
        int iNativeSetMute;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeSetMute = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetMute = NativeByteAudioKitOutputStreamFunctions.nativeSetMute(this.mNativeOutputStream, z);
            }
            return iNativeSetMute;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int setVolume(int i) {
        int iNativeSetVolume;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeSetVolume = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetVolume = NativeByteAudioKitOutputStreamFunctions.nativeSetVolume(this.mNativeOutputStream, i);
            }
            return iNativeSetVolume;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int startAACWriter(BAudioKitAACWriterConfig bAudioKitAACWriterConfig) {
        int iNativeStartAACWriter;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeStartAACWriter = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStartAACWriter = NativeByteAudioKitOutputStreamFunctions.nativeStartAACWriter(this.mNativeOutputStream, bAudioKitAACWriterConfig);
            }
            return iNativeStartAACWriter;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int startMp4Writer(BAudioKitMp4WriterConfig bAudioKitMp4WriterConfig) {
        int iNativeStartMp4Writer;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeStartMp4Writer = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStartMp4Writer = NativeByteAudioKitOutputStreamFunctions.nativeStartMp4Writer(this.mNativeOutputStream, bAudioKitMp4WriterConfig);
            }
            return iNativeStartMp4Writer;
        } finally {
            this.lock.unlock();
        }
    }

    public BAudioKitAudioOutputStreamImpl(long j, String str) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.lock = new ReentrantLock();
        this.mNativeOutputStream = j;
        this.mStreamName = str;
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int addAudioSink(IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink, boolean z) {
        int iNativeAddAudioSink;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeAddAudioSink = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeAddAudioSink = NativeByteAudioKitOutputStreamFunctions.nativeAddAudioSink(this.mNativeOutputStream, iBAudioKitAudioStreamSink, z);
            }
            return iNativeAddAudioSink;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int setAudioProperty(BAudioKitAudioStreamPropertyKey bAudioKitAudioStreamPropertyKey, BAudioKitAudioProperty bAudioKitAudioProperty) {
        int iNativeSetAudioProperty;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeSetAudioProperty = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAudioProperty = NativeByteAudioKitOutputStreamFunctions.nativeSetAudioProperty(this.mNativeOutputStream, bAudioKitAudioStreamPropertyKey.value(), bAudioKitAudioProperty);
            }
            return iNativeSetAudioProperty;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int start(IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink, boolean z) {
        int iNativeStart;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeStart = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeStart = NativeByteAudioKitOutputStreamFunctions.nativeStart(this.mNativeOutputStream, iBAudioKitAudioStreamSink, z);
            }
            return iNativeStart;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.BAudioKitAudioOutputStream
    public int setVolume(int i, int i2) {
        int iNativeSetVolumeWithFade;
        this.lock.lock();
        try {
            if (outputStreamInvalid()) {
                iNativeSetVolumeWithFade = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetVolumeWithFade = NativeByteAudioKitOutputStreamFunctions.nativeSetVolumeWithFade(this.mNativeOutputStream, i, i2);
            }
            return iNativeSetVolumeWithFade;
        } finally {
            this.lock.unlock();
        }
    }
}
