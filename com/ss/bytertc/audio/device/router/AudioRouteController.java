package com.ss.bytertc.audio.device.router;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.realx.base.RXLogging;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes43.dex */
public class AudioRouteController implements IAudioRouteCallback {
    public static int EVENT_ONLY_LOG = 0;
    public static int EVENT_SCO_FAILED_FORCE_TO_MEDIA_MODE = 1;
    public int currentRouting = -1;
    public boolean isMediaMode = true;
    public ReadWriteLock lock;
    public AudioRouteDeviceManager mAudioRouteDeviceManager;
    public long nativeAudioRouteControllerPtr;
    public Lock rLock;
    public Lock wLock;

    private native void onDeviceEvent(long j, int i, boolean z, String str);

    private native void onError(long j, int i);

    private String getCaptureDeviceName() {
        String captureDeviceName;
        this.rLock.lock();
        try {
            if (this.nativeAudioRouteControllerPtr == 0) {
                captureDeviceName = "nativePtr is 0";
            } else {
                captureDeviceName = this.mAudioRouteDeviceManager.getCaptureDeviceName();
            }
            return captureDeviceName;
        } finally {
            this.rLock.unlock();
        }
    }

    private String getRenderDeviceName() {
        String renderDeviceName;
        this.rLock.lock();
        try {
            if (this.nativeAudioRouteControllerPtr == 0) {
                renderDeviceName = "nativePtr is 0";
            } else {
                renderDeviceName = this.mAudioRouteDeviceManager.getRenderDeviceName();
            }
            return renderDeviceName;
        } finally {
            this.rLock.unlock();
        }
    }

    private String getSessionInfo() {
        String sessionInfo;
        this.rLock.lock();
        try {
            if (this.nativeAudioRouteControllerPtr == 0) {
                sessionInfo = "nativePtr is 0";
            } else {
                sessionInfo = this.mAudioRouteDeviceManager.getSessionInfo();
            }
            return sessionInfo;
        } finally {
            this.rLock.unlock();
        }
    }

    private int init() {
        this.rLock.lock();
        try {
            if (this.nativeAudioRouteControllerPtr == 0 || initAudioRouteDeviceManager() != 0) {
                return -1;
            }
            return this.mAudioRouteDeviceManager.getDeviceState();
        } finally {
            this.rLock.unlock();
        }
    }

    private int initAudioRouteDeviceManager() {
        int iInit = this.mAudioRouteDeviceManager.init();
        if (iInit != 0) {
            release();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init failed. code: ");
            sb.append(iInit);
            RXLogging.e("AudioRouteController", StringBuilderCache.release(sb));
        }
        return iInit;
    }

    private int release() {
        int iRelease;
        this.wLock.lock();
        RXLogging.w("AudioRouteController", "AudioRouteController: release begin");
        try {
            this.nativeAudioRouteControllerPtr = 0L;
            AudioRouteDeviceManager audioRouteDeviceManager = this.mAudioRouteDeviceManager;
            if (audioRouteDeviceManager != null) {
                iRelease = audioRouteDeviceManager.release();
                this.mAudioRouteDeviceManager = null;
            } else {
                iRelease = 0;
            }
            this.currentRouting = -1;
            this.isMediaMode = true;
            return iRelease;
        } finally {
            RXLogging.w("AudioRouteController", "AudioRouteController: release end");
            this.wLock.unlock();
        }
    }

    private void restartBluetoothSco() {
        this.rLock.lock();
        try {
            if (this.nativeAudioRouteControllerPtr == 0) {
                return;
            }
            AudioRouteDeviceManager audioRouteDeviceManager = this.mAudioRouteDeviceManager;
            if (audioRouteDeviceManager != null) {
                audioRouteDeviceManager.restartBluetoothSco();
            }
        } finally {
            this.rLock.unlock();
        }
    }

    public AudioRouteController(long j) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.lock = reentrantReadWriteLock;
        this.rLock = reentrantReadWriteLock.readLock();
        this.wLock = this.lock.writeLock();
        this.nativeAudioRouteControllerPtr = j;
        this.mAudioRouteDeviceManager = new AudioRouteDeviceManager(this);
    }

    private void setAudioRouteEnable(boolean z) {
        this.rLock.lock();
        try {
            if (this.nativeAudioRouteControllerPtr == 0) {
                return;
            }
            AudioRouteDeviceManager audioRouteDeviceManager = this.mAudioRouteDeviceManager;
            if (audioRouteDeviceManager != null) {
                audioRouteDeviceManager.setAudioRouteEnable(z);
            }
        } finally {
            this.rLock.unlock();
        }
    }

    private int setUseAudioDeviceCallback(boolean z) {
        this.rLock.lock();
        try {
            if (this.nativeAudioRouteControllerPtr != 0) {
                AudioRouteDeviceManager audioRouteDeviceManager = this.mAudioRouteDeviceManager;
                if (audioRouteDeviceManager != null) {
                    audioRouteDeviceManager.release();
                    this.mAudioRouteDeviceManager.setUseAudioDeviceCallback(z, this);
                    if (initAudioRouteDeviceManager() == 0) {
                        return this.mAudioRouteDeviceManager.getDeviceState();
                    }
                } else {
                    this.rLock.unlock();
                    return 0;
                }
            }
            return -1;
        } finally {
            this.rLock.unlock();
        }
    }

    @Override // com.ss.bytertc.audio.device.router.IAudioRouteCallback
    public void onError(int i, String str) {
        this.rLock.lock();
        try {
            if (this.nativeAudioRouteControllerPtr == 0) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioRouteController: ERROR-");
            sb.append(i);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str);
            RXLogging.e("AudioRouteController", StringBuilderCache.release(sb));
            if (i == EVENT_SCO_FAILED_FORCE_TO_MEDIA_MODE) {
                onError(this.nativeAudioRouteControllerPtr, i);
            }
        } finally {
            this.rLock.unlock();
        }
    }

    private int setAudioRoute(int i, boolean z) {
        int i2;
        this.rLock.lock();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioRouteController: setAudioRoute, begin, routing: ");
        sb.append(i);
        sb.append(", isMediaMode: ");
        sb.append(z);
        RXLogging.w("AudioRouteController", StringBuilderCache.release(sb));
        try {
            if (this.nativeAudioRouteControllerPtr == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("AudioRouteController: setAudioRoute, end, routing: ");
                sb2.append(i);
                sb2.append(", isMediaMode: ");
                sb2.append(z);
                RXLogging.w("AudioRouteController", StringBuilderCache.release(sb2));
                this.rLock.unlock();
                return -5;
            }
            this.isMediaMode = z;
            int audioRoute = this.mAudioRouteDeviceManager.setAudioRoute(i, z);
            if (audioRoute == 0) {
                i2 = i;
            } else {
                i2 = this.currentRouting;
            }
            this.currentRouting = i2;
            return audioRoute;
        } finally {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("AudioRouteController: setAudioRoute, end, routing: ");
            sb3.append(i);
            sb3.append(", isMediaMode: ");
            sb3.append(z);
            RXLogging.w("AudioRouteController", StringBuilderCache.release(sb3));
            this.rLock.unlock();
        }
    }

    @Override // com.ss.bytertc.audio.device.router.IAudioRouteCallback
    public void onDeviceEvent(int i, boolean z, String str) {
        this.rLock.lock();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDeviceEvent, begin, deviceType: ");
        sb.append(i);
        sb.append(", connected: ");
        sb.append(z);
        sb.append(", deviceInfo:");
        sb.append(str);
        RXLogging.w("AudioRouteController", StringBuilderCache.release(sb));
        try {
            if (this.nativeAudioRouteControllerPtr == 0) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AudioRouteController: onDeviceEvent(Java) deviceType:");
            sb2.append(i);
            sb2.append(", connected:");
            sb2.append(z);
            sb2.append(", deviceInfo:");
            sb2.append(str);
            RXLogging.e("AudioRouteController", StringBuilderCache.release(sb2));
            onDeviceEvent(this.nativeAudioRouteControllerPtr, i, z, str);
        } finally {
            RXLogging.w("AudioRouteController", "AudioRouteController: onDeviceEvent, end");
            this.rLock.unlock();
        }
    }
}
