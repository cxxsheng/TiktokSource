package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAudioDuckingConfig;
import com.ss.byteaudiokit.type.BAudioKitStatus;
import com.ss.byteaudiokit.type.BAudioKitVocalsMusicBalanceConfig;
import com.ss.byteaudiokit.type.BAudioKitVoiceChangerEffectConfig;
import com.ss.byteaudiokit.type.BAudioKitVoiceEqualizationConfig;
import com.ss.byteaudiokit.type.BAudioKitVoicePitchConfig;
import com.ss.byteaudiokit.type.BAudioKitVoiceReverbEffectConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes49.dex */
public class ByteAudioKitStreamModuleImpl extends ByteAudioKitStreamModule {
    public final ReentrantLock lock;
    public Map<String, BAudioKitAudioAuxStream> mAuxStreamMap;
    public Map<String, BAudioKitAudioAuxStreamObserver> mAuxStreamObvMap;
    public Map<String, BAudioKitAudioInputStream> mInputStreamMap;
    public final ReentrantReadWriteLock.ReadLock mJniReadLock;
    public long mNativeAsm;
    public BAudioKitASMObserver mObserver;
    public Map<Integer, BAudioKitASMObserver> mOtherObservers;
    public Map<String, BAudioKitAudioOutputStream> mOutputStreamMap;
    public final ReentrantReadWriteLock mReadWriteLock;

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public ByteAudioKitDevice getDevice() {
        return null;
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public int init(ByteAudioKitDevice byteAudioKitDevice) {
        return 0;
    }

    private boolean asmInvalid() {
        if (this.mNativeAsm == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public int release() {
        int iNativeRelease;
        this.lock.lock();
        try {
            if (asmInvalid()) {
                iNativeRelease = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeRelease = NativeByteAudioKitStreamModuleFunctions.nativeRelease(this.mNativeAsm);
                Map<String, BAudioKitAudioInputStream> map = this.mInputStreamMap;
                if (map != null) {
                    map.clear();
                    this.mInputStreamMap = null;
                }
                Map<String, BAudioKitAudioOutputStream> map2 = this.mOutputStreamMap;
                if (map2 != null) {
                    map2.clear();
                    this.mOutputStreamMap = null;
                }
                Map<String, BAudioKitAudioAuxStreamObserver> map3 = this.mAuxStreamObvMap;
                if (map3 != null) {
                    Iterator<String> it = map3.keySet().iterator();
                    while (it.hasNext()) {
                        this.mAuxStreamObvMap.get(it.next()).setBAudioKitAudioAuxStreamObserver(null, null);
                    }
                    this.mAuxStreamObvMap.clear();
                    this.mAuxStreamObvMap = null;
                }
                Map<String, BAudioKitAudioAuxStream> map4 = this.mAuxStreamMap;
                if (map4 != null) {
                    map4.clear();
                    this.mAuxStreamMap = null;
                }
                BAudioKitASMObserver bAudioKitASMObserver = this.mObserver;
                if (bAudioKitASMObserver != null) {
                    bAudioKitASMObserver.setASMObserver(null);
                    this.mObserver = null;
                }
                Map<Integer, BAudioKitASMObserver> map5 = this.mOtherObservers;
                if (map5 != null) {
                    Iterator<Integer> it2 = map5.keySet().iterator();
                    while (it2.hasNext()) {
                        this.mOtherObservers.get(it2.next()).setASMObserver(null);
                    }
                    this.mOtherObservers.clear();
                    this.mOtherObservers = null;
                }
                this.mNativeAsm = 0L;
            }
            return iNativeRelease;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public int addOtherObserver(IBAudioKitASMObserver iBAudioKitASMObserver) {
        int iNativeAddOtherObserver;
        this.lock.lock();
        try {
            if (asmInvalid()) {
                iNativeAddOtherObserver = BAudioKitStatus.INVALID_STATE.value();
            } else {
                BAudioKitASMObserver bAudioKitASMObserver = new BAudioKitASMObserver(iBAudioKitASMObserver);
                this.mOtherObservers.put(Integer.valueOf(iBAudioKitASMObserver.hashCode()), bAudioKitASMObserver);
                iNativeAddOtherObserver = NativeByteAudioKitStreamModuleFunctions.nativeAddOtherObserver(this.mNativeAsm, bAudioKitASMObserver);
            }
            return iNativeAddOtherObserver;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public BAudioKitAudioInputStream createAudioInputStream(String str) {
        this.lock.lock();
        try {
            if (asmInvalid()) {
                this.lock.unlock();
                return null;
            }
            BAudioKitAudioInputStreamImpl bAudioKitAudioInputStreamImpl = new BAudioKitAudioInputStreamImpl(NativeByteAudioKitStreamModuleFunctions.nativeCreateAudioInputStream(this.mNativeAsm, str), str);
            this.mInputStreamMap.put(str, bAudioKitAudioInputStreamImpl);
            return bAudioKitAudioInputStreamImpl;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public BAudioKitAudioOutputStream createAudioOutputStream(String str) {
        this.lock.lock();
        try {
            if (asmInvalid()) {
                this.lock.unlock();
                return null;
            }
            BAudioKitAudioOutputStreamImpl bAudioKitAudioOutputStreamImpl = new BAudioKitAudioOutputStreamImpl(NativeByteAudioKitStreamModuleFunctions.nativeCreateAudioOutputStream(this.mNativeAsm, str), str);
            this.mOutputStreamMap.put(str, bAudioKitAudioOutputStreamImpl);
            return bAudioKitAudioOutputStreamImpl;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public int destroyAudioInputStream(String str) {
        this.lock.lock();
        try {
            if (asmInvalid()) {
                return BAudioKitStatus.INVALID_STATE.value();
            }
            int iNativeDestroyAudioInputStream = NativeByteAudioKitStreamModuleFunctions.nativeDestroyAudioInputStream(this.mNativeAsm, str);
            Map<String, BAudioKitAudioInputStream> map = this.mInputStreamMap;
            if (map != null && map.containsKey(str)) {
                this.mInputStreamMap.remove(str);
            }
            return iNativeDestroyAudioInputStream;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public int destroyAudioOutputStream(String str) {
        this.lock.lock();
        try {
            if (asmInvalid()) {
                return BAudioKitStatus.INVALID_STATE.value();
            }
            int iNativeDestroyAudioOutputStream = NativeByteAudioKitStreamModuleFunctions.nativeDestroyAudioOutputStream(this.mNativeAsm, str);
            Map<String, BAudioKitAudioOutputStream> map = this.mOutputStreamMap;
            if (map != null && map.containsKey(str)) {
                this.mOutputStreamMap.remove(str);
            }
            return iNativeDestroyAudioOutputStream;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public BAudioKitAudioAuxStream getAudioAuxStream(String str) {
        this.lock.lock();
        try {
            if (!asmInvalid() && this.mAuxStreamMap.containsKey(str)) {
                return this.mAuxStreamMap.get(str);
            }
            this.lock.unlock();
            return null;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public BAudioKitAudioInputStream getAudioInputStream(String str) {
        this.lock.lock();
        try {
            if (!asmInvalid() && this.mInputStreamMap.containsKey(str)) {
                return this.mInputStreamMap.get(str);
            }
            this.lock.unlock();
            return null;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public BAudioKitAudioOutputStream getAudioOutputStream(String str) {
        this.lock.lock();
        try {
            if (!asmInvalid() && this.mOutputStreamMap.containsKey(str)) {
                return this.mOutputStreamMap.get(str);
            }
            this.lock.unlock();
            return null;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public int setAudioDucking(BAudioKitAudioDuckingConfig bAudioKitAudioDuckingConfig) {
        int iNativeSetAudioDucking;
        this.lock.lock();
        try {
            if (asmInvalid()) {
                iNativeSetAudioDucking = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAudioDucking = NativeByteAudioKitStreamModuleFunctions.nativeSetAudioDucking(this.mNativeAsm, bAudioKitAudioDuckingConfig);
            }
            return iNativeSetAudioDucking;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public int setAudioVolumeIndicationInterval(int i) {
        int iNativeSetAudioVolumeIndicationInterval;
        this.lock.lock();
        try {
            if (asmInvalid()) {
                iNativeSetAudioVolumeIndicationInterval = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetAudioVolumeIndicationInterval = NativeByteAudioKitStreamModuleFunctions.nativeSetAudioVolumeIndicationInterval(this.mNativeAsm, i);
            }
            return iNativeSetAudioVolumeIndicationInterval;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public int setCustomVoiceReverbEffect(BAudioKitVoiceReverbEffectConfig bAudioKitVoiceReverbEffectConfig) {
        int iNativeSetCustomVoiceReverbEffect;
        this.lock.lock();
        try {
            if (asmInvalid()) {
                iNativeSetCustomVoiceReverbEffect = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetCustomVoiceReverbEffect = NativeByteAudioKitStreamModuleFunctions.nativeSetCustomVoiceReverbEffect(this.mNativeAsm, bAudioKitVoiceReverbEffectConfig);
            }
            return iNativeSetCustomVoiceReverbEffect;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public int setStreamSyncStrategy(String str) {
        int iNativeSetStreamSyncStrategy;
        this.lock.lock();
        try {
            if (asmInvalid()) {
                iNativeSetStreamSyncStrategy = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetStreamSyncStrategy = NativeByteAudioKitStreamModuleFunctions.nativeSetStreamSyncStrategy(this.mNativeAsm, str);
            }
            return iNativeSetStreamSyncStrategy;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public int setVocalsMusicBalance(BAudioKitVocalsMusicBalanceConfig bAudioKitVocalsMusicBalanceConfig) {
        int iNativeSetVocalsMusicBalance;
        this.lock.lock();
        try {
            if (asmInvalid()) {
                iNativeSetVocalsMusicBalance = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetVocalsMusicBalance = NativeByteAudioKitStreamModuleFunctions.nativeSetVocalsMusicBalance(this.mNativeAsm, bAudioKitVocalsMusicBalanceConfig);
            }
            return iNativeSetVocalsMusicBalance;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public int setVoiceChangeEffect(BAudioKitVoiceChangerEffectConfig bAudioKitVoiceChangerEffectConfig) {
        int iNativeSetVoiceChangeEffect;
        this.lock.lock();
        try {
            if (asmInvalid()) {
                iNativeSetVoiceChangeEffect = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetVoiceChangeEffect = NativeByteAudioKitStreamModuleFunctions.nativeSetVoiceChangeEffect(this.mNativeAsm, bAudioKitVoiceChangerEffectConfig);
            }
            return iNativeSetVoiceChangeEffect;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public int setVoiceEqualizationEffect(BAudioKitVoiceEqualizationConfig bAudioKitVoiceEqualizationConfig) {
        int iNativeSetVoiceEqualizationEffect;
        this.lock.lock();
        try {
            if (asmInvalid()) {
                iNativeSetVoiceEqualizationEffect = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetVoiceEqualizationEffect = NativeByteAudioKitStreamModuleFunctions.nativeSetVoiceEqualizationEffect(this.mNativeAsm, bAudioKitVoiceEqualizationConfig);
            }
            return iNativeSetVoiceEqualizationEffect;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public int setVoicePitch(BAudioKitVoicePitchConfig bAudioKitVoicePitchConfig) {
        int iNativeSetVoicePitch;
        this.lock.lock();
        try {
            if (asmInvalid()) {
                iNativeSetVoicePitch = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetVoicePitch = NativeByteAudioKitStreamModuleFunctions.nativeSetVoicePitch(this.mNativeAsm, bAudioKitVoicePitchConfig);
            }
            return iNativeSetVoicePitch;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public int setVoiceReverbTypeEffect(BAudioKitVoiceReverbEffectConfig bAudioKitVoiceReverbEffectConfig) {
        int iNativeSetVoiceReverbTypeEffect;
        this.lock.lock();
        try {
            if (asmInvalid()) {
                iNativeSetVoiceReverbTypeEffect = BAudioKitStatus.INVALID_STATE.value();
            } else {
                iNativeSetVoiceReverbTypeEffect = NativeByteAudioKitStreamModuleFunctions.nativeSetVoiceReverbTypeEffect(this.mNativeAsm, bAudioKitVoiceReverbEffectConfig);
            }
            return iNativeSetVoiceReverbTypeEffect;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public int destroyAudioAuxStream(String str) {
        this.lock.lock();
        try {
            if (asmInvalid()) {
                return BAudioKitStatus.INVALID_STATE.value();
            }
            int iNativeDestroyAudioAuxStream = NativeByteAudioKitStreamModuleFunctions.nativeDestroyAudioAuxStream(this.mNativeAsm, str);
            Map<String, BAudioKitAudioAuxStreamObserver> map = this.mAuxStreamObvMap;
            if (map != null && map.containsKey(str)) {
                this.mAuxStreamObvMap.get(str).setBAudioKitAudioAuxStreamObserver(null, null);
                this.mAuxStreamObvMap.remove(str);
            }
            Map<String, BAudioKitAudioAuxStream> map2 = this.mAuxStreamMap;
            if (map2 != null && map2.containsKey(str)) {
                this.mAuxStreamMap.remove(str);
            }
            return iNativeDestroyAudioAuxStream;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public int destroyAudioInputStreamSafe(String str) {
        BAudioKitAudioInputStream bAudioKitAudioInputStream;
        this.lock.lock();
        try {
            if (asmInvalid()) {
                return BAudioKitStatus.INVALID_STATE.value();
            }
            Map<String, BAudioKitAudioInputStream> map = this.mInputStreamMap;
            if (map != null && map.containsKey(str) && (bAudioKitAudioInputStream = this.mInputStreamMap.get(str)) != null) {
                bAudioKitAudioInputStream.release();
            }
            int iNativeDestroyAudioInputStream = NativeByteAudioKitStreamModuleFunctions.nativeDestroyAudioInputStream(this.mNativeAsm, str);
            Map<String, BAudioKitAudioInputStream> map2 = this.mInputStreamMap;
            if (map2 != null && map2.containsKey(str)) {
                this.mInputStreamMap.remove(str);
            }
            return iNativeDestroyAudioInputStream;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public int removeOtherObserver(IBAudioKitASMObserver iBAudioKitASMObserver) {
        BAudioKitASMObserver bAudioKitASMObserver;
        this.lock.lock();
        try {
            int iHashCode = iBAudioKitASMObserver.hashCode();
            if (!asmInvalid() && this.mOtherObservers.containsKey(Integer.valueOf(iHashCode))) {
                if (this.mOtherObservers.containsKey(Integer.valueOf(iHashCode))) {
                    bAudioKitASMObserver = this.mOtherObservers.get(Integer.valueOf(iHashCode));
                } else {
                    bAudioKitASMObserver = null;
                }
                int iNativeRemoveOtherObserver = NativeByteAudioKitStreamModuleFunctions.nativeRemoveOtherObserver(this.mNativeAsm, bAudioKitASMObserver);
                if (bAudioKitASMObserver != null) {
                    bAudioKitASMObserver.setASMObserver(null);
                    this.mOtherObservers.remove(Integer.valueOf(iHashCode));
                }
                return iNativeRemoveOtherObserver;
            }
            return BAudioKitStatus.INVALID_STATE.value();
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.ss.byteaudiokit.ByteAudioKitStreamModule
    public BAudioKitAudioAuxStream createAudioAuxStream(String str, IBAudioKitAudioAuxStreamObserver iBAudioKitAudioAuxStreamObserver) {
        this.lock.lock();
        try {
            if (asmInvalid()) {
                this.lock.unlock();
                return null;
            }
            BAudioKitAudioAuxStreamObserver bAudioKitAudioAuxStreamObserver = new BAudioKitAudioAuxStreamObserver();
            BAudioKitAudioAuxStreamImpl bAudioKitAudioAuxStreamImpl = new BAudioKitAudioAuxStreamImpl(NativeByteAudioKitStreamModuleFunctions.nativeCreateAudioAuxStream(this.mNativeAsm, str, bAudioKitAudioAuxStreamObserver), str);
            bAudioKitAudioAuxStreamObserver.setBAudioKitAudioAuxStreamObserver(iBAudioKitAudioAuxStreamObserver, bAudioKitAudioAuxStreamImpl);
            this.mAuxStreamObvMap.put(str, bAudioKitAudioAuxStreamObserver);
            this.mAuxStreamMap.put(str, bAudioKitAudioAuxStreamImpl);
            return bAudioKitAudioAuxStreamImpl;
        } finally {
            this.lock.unlock();
        }
    }

    public ByteAudioKitStreamModuleImpl(ByteAudioKitDevice byteAudioKitDevice, IBAudioKitASMObserver iBAudioKitASMObserver, long j) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.lock = new ReentrantLock();
        this.mNativeAsm = 0L;
        if (iBAudioKitASMObserver == null) {
            this.mNativeAsm = NativeByteAudioKitStreamModuleFunctions.nativeAllocAudioStreamModule(byteAudioKitDevice.getADM(), null, j);
        } else {
            this.mObserver = new BAudioKitASMObserver(iBAudioKitASMObserver);
            this.mNativeAsm = NativeByteAudioKitStreamModuleFunctions.nativeAllocAudioStreamModule(byteAudioKitDevice.getADM(), this.mObserver, j);
        }
        this.mOtherObservers = new HashMap();
        this.mInputStreamMap = new HashMap();
        this.mOutputStreamMap = new HashMap();
        this.mAuxStreamMap = new HashMap();
        this.mAuxStreamObvMap = new HashMap();
    }
}
