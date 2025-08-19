package com.mammon.audiosdk;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.speech.speechaudio.SpeechAudioLoader;
import com.mammon.audiosdk.bridge.SAMICoreBridge;
import com.mammon.audiosdk.enums.SAMICoreContextType;
import com.mammon.audiosdk.enums.SAMICoreIdentify;
import com.mammon.audiosdk.enums.SAMICorePropertyId;
import com.mammon.audiosdk.structures.SAMICoreBlock;
import com.mammon.audiosdk.structures.SAMICoreConnectPoolContextParameter;
import com.mammon.audiosdk.structures.SAMICoreConnectPoolSetting;
import com.mammon.audiosdk.structures.SAMICoreFrontierClientContextParameter;
import com.mammon.audiosdk.structures.SAMICoreProperty;
import com.mammon.audiosdk.structures.SAMICoreWSConnectPoolParameter;
import com.mammon.audiosdk.structures.SAMICoreWakeupFingerprintInitParameter;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes47.dex */
public class SAMICore {
    public static SAMICoreBridge globalBridge;
    public static boolean isInitContext;
    public static SAMICoreNativeLogCallback nativeLogCallBack;
    public static SAMICoreNativeTraceSpanCallback nativeTraceSpanCallback;
    public SAMICoreIdentify identify;
    public SAMICoreBridge bridge = SpeechAudioLoader.getInstance().createSAMICoreBridge();
    public ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    public boolean enableSyncInterface = false;
    public long resourceHandle = 0;
    public int[] retAarry = {100000};

    public long getHandle() {
        return this.resourceHandle;
    }

    public static int CloseFrontierClient() {
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.FrontierClientClose.getValue(), null);
    }

    public static int FetchWakeupFingerPrintAudio() {
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.WakeupFingerprintFetchAudio.getValue(), null);
    }

    public static int InitABContext() {
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.SAMICoreContextType_AbConfig.getValue(), null);
    }

    public static int InitTTNetDynamicContext() {
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.TTNETDynamicInit.getValue(), null);
    }

    public static int ShutDownConnectPool() {
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.ConnectPoolShutDown.getValue(), null);
    }

    public static int ShutDownWSConnectPool() {
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.WebSocketConnectPoolContextShutDown.getValue(), null);
    }

    static {
        SpeechAudioLoader.getInstance().load();
        globalBridge = SpeechAudioLoader.getInstance().createSAMICoreBridge();
        isInitContext = false;
    }

    public int SAMICoreDestroyHandle() {
        int iNative_SAMICoreDestroyHandle;
        if (this.enableSyncInterface) {
            if (nativeLogCallBack != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[mammon] destroy handle with sync interface lock ");
                sb.append(this.resourceHandle);
                SAMICoreNativeLogCallback.onLogReceived(4, StringBuilderCache.release(sb));
            }
            this.readWriteLock.writeLock().lock();
        }
        try {
            long j = this.resourceHandle;
            if (j != 0) {
                iNative_SAMICoreDestroyHandle = this.bridge.Native_SAMICoreDestroyHandle(j);
                this.resourceHandle = 0L;
            } else {
                iNative_SAMICoreDestroyHandle = 0;
            }
            return iNative_SAMICoreDestroyHandle;
        } finally {
            if (this.enableSyncInterface) {
                this.readWriteLock.writeLock().unlock();
                if (nativeLogCallBack != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[mammon] destroy handle with sync interface unlock ");
                    sb2.append(this.resourceHandle);
                    SAMICoreNativeLogCallback.onLogReceived(4, StringBuilderCache.release(sb2));
                }
            }
        }
    }

    public void setEnableSyncInterface(boolean z) {
        this.enableSyncInterface = z;
    }

    public void setHostCallBackListener(SAMICoreHostCallBackListener sAMICoreHostCallBackListener) {
        this.bridge.setHostCallBackListener(sAMICoreHostCallBackListener);
    }

    public void setListener(SAMICoreCallBackListener sAMICoreCallBackListener) {
        this.bridge.setListener(sAMICoreCallBackListener);
    }

    public static int AddConnectPoolClient(SAMICoreConnectPoolContextParameter sAMICoreConnectPoolContextParameter) {
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.ConnectPoolAddConnectClient.getValue(), sAMICoreConnectPoolContextParameter);
    }

    public static int InitConnectPool(SAMICoreConnectPoolSetting sAMICoreConnectPoolSetting) {
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.ConnectPoolInit.getValue(), sAMICoreConnectPoolSetting);
    }

    public static int InitFrontierClient(SAMICoreFrontierClientContextParameter sAMICoreFrontierClientContextParameter) {
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.FrontierClientInit.getValue(), sAMICoreFrontierClientContextParameter);
    }

    public static int InitWSConnectPool(SAMICoreWSConnectPoolParameter sAMICoreWSConnectPoolParameter) {
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.WebSocketConnectPoolContext.getValue(), sAMICoreWSConnectPoolParameter);
    }

    public static int InitWakeupFingerPrintContext(SAMICoreWakeupFingerprintInitParameter sAMICoreWakeupFingerprintInitParameter) {
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.WakeupFingerprintInit.getValue(), sAMICoreWakeupFingerprintInitParameter);
    }

    public static int RemoveConnectPoolClient(SAMICoreConnectPoolContextParameter sAMICoreConnectPoolContextParameter) {
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.ConnectPoolRemoveConnectClient.getValue(), sAMICoreConnectPoolContextParameter);
    }

    public static int UpdateFrontierClientPingInterval(Integer num) {
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.FrontierClientUpdatePingInterval.getValue(), num);
    }

    public static int UpdateWakeupFingerPrintFWEngineVersion(String str) {
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.WakeupFingerprintUpdateFWEngineVersion.getValue(), str);
    }

    public static int UpdateWakeupFingerPrintModelPath(String str) {
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.WakeupFingerprintUpdateModelPath.getValue(), str);
    }

    public static int UpdateWakeupFingerPrintUid(String str) {
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.WakeupFingerprintUpdateUid.getValue(), str);
    }

    public int SAMICoreProcessAsync(SAMICoreBlock sAMICoreBlock) {
        return this.bridge.Native_SAMICoreProcessAsync(this.resourceHandle, this.identify.getValue(), sAMICoreBlock);
    }

    public static long RegisterLog(SAMICoreLogCallback sAMICoreLogCallback) {
        if (nativeLogCallBack == null) {
            nativeLogCallBack = new SAMICoreNativeLogCallback();
        }
        SAMICoreNativeLogCallback.setLogCallback(sAMICoreLogCallback);
        return globalBridge.Native_SAMICoreRegisterLogger(nativeLogCallBack);
    }

    public static long RegisterTraceSpanCallback(SAMICoreTraceSpanCallback sAMICoreTraceSpanCallback) {
        if (nativeTraceSpanCallback == null) {
            nativeTraceSpanCallback = new SAMICoreNativeTraceSpanCallback();
        }
        SAMICoreNativeTraceSpanCallback.setTraceSpanCallback(sAMICoreTraceSpanCallback);
        return globalBridge.Native_SAMICoreRegisterTraceSpanCallback(nativeTraceSpanCallback);
    }

    public static int SetWakeupFingerPrintThreshold(float f) {
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.WakeupFingerprintSetSidThreshold.getValue(), Float.valueOf(f));
    }

    public int SAMICoreGetPropertyById(SAMICorePropertyId sAMICorePropertyId, SAMICoreProperty sAMICoreProperty) {
        return this.bridge.Native_SAMICoreGetPropertyById(this.resourceHandle, sAMICorePropertyId.getValue(), sAMICoreProperty);
    }

    public int SAMICoreProcess(SAMICoreBlock sAMICoreBlock, SAMICoreBlock sAMICoreBlock2) {
        if (this.enableSyncInterface) {
            this.readWriteLock.readLock().lock();
        }
        try {
            return this.bridge.Native_SAMICoreProcess(this.resourceHandle, this.identify.getValue(), sAMICoreBlock, sAMICoreBlock2);
        } finally {
            if (this.enableSyncInterface) {
                this.readWriteLock.readLock().unlock();
            }
        }
    }

    public int SAMICoreSetProperty(SAMICorePropertyId sAMICorePropertyId, SAMICoreProperty sAMICoreProperty) {
        int iNative_SAMICoreSetProperty;
        if (this.enableSyncInterface) {
            this.readWriteLock.readLock().lock();
        }
        try {
            long j = this.resourceHandle;
            if (j != 0) {
                iNative_SAMICoreSetProperty = this.bridge.Native_SAMICoreSetProperty(j, sAMICorePropertyId.getValue(), sAMICoreProperty);
            } else {
                iNative_SAMICoreSetProperty = 0;
            }
            return iNative_SAMICoreSetProperty;
        } finally {
            if (this.enableSyncInterface) {
                this.readWriteLock.readLock().unlock();
            }
        }
    }

    public int SAMICoreCreateHandleByIdentify(SAMICoreIdentify sAMICoreIdentify, Object obj) {
        if (this.enableSyncInterface) {
            if (nativeLogCallBack != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[mammon] create handle with sync interface lock ");
                sb.append(this.resourceHandle);
                SAMICoreNativeLogCallback.onLogReceived(4, StringBuilderCache.release(sb));
            }
            this.readWriteLock.readLock().lock();
        }
        try {
            this.identify = sAMICoreIdentify;
            this.retAarry[0] = 100000;
            this.resourceHandle = this.bridge.Native_SAMICoreCreateHandleByIdentify(sAMICoreIdentify.getValue(), obj, this.retAarry);
            return this.retAarry[0];
        } finally {
            if (this.enableSyncInterface) {
                this.readWriteLock.readLock().unlock();
                if (nativeLogCallBack != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[mammon] create handle with sync interface unlock ");
                    sb2.append(this.resourceHandle);
                    SAMICoreNativeLogCallback.onLogReceived(4, StringBuilderCache.release(sb2));
                }
            }
        }
    }

    public static int InitWSConnectPool(String str, boolean z, int i, int i2) {
        SAMICoreWSConnectPoolParameter sAMICoreWSConnectPoolParameter = new SAMICoreWSConnectPoolParameter();
        sAMICoreWSConnectPoolParameter.url = str;
        sAMICoreWSConnectPoolParameter.enable = z;
        sAMICoreWSConnectPoolParameter.poolSize = i;
        sAMICoreWSConnectPoolParameter.retryCount = i2;
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.WebSocketConnectPoolContext.getValue(), sAMICoreWSConnectPoolParameter);
    }

    public static int InitWSConnectPool(String str, String str2, boolean z, int i, int i2) {
        SAMICoreWSConnectPoolParameter sAMICoreWSConnectPoolParameter = new SAMICoreWSConnectPoolParameter();
        sAMICoreWSConnectPoolParameter.business = str;
        sAMICoreWSConnectPoolParameter.url = str2;
        sAMICoreWSConnectPoolParameter.enable = z;
        sAMICoreWSConnectPoolParameter.poolSize = i;
        sAMICoreWSConnectPoolParameter.retryCount = i2;
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.WebSocketConnectPoolContext.getValue(), sAMICoreWSConnectPoolParameter);
    }

    public static int InitWSConnectPool(String str, String str2, boolean z, int i, int i2, String str3) {
        SAMICoreWSConnectPoolParameter sAMICoreWSConnectPoolParameter = new SAMICoreWSConnectPoolParameter();
        sAMICoreWSConnectPoolParameter.business = str;
        sAMICoreWSConnectPoolParameter.url = str2;
        sAMICoreWSConnectPoolParameter.enable = z;
        sAMICoreWSConnectPoolParameter.poolSize = i;
        sAMICoreWSConnectPoolParameter.retryCount = i2;
        sAMICoreWSConnectPoolParameter.header = str3;
        return (int) globalBridge.Native_SAMICoreInitContext(SAMICoreContextType.WebSocketConnectPoolContext.getValue(), sAMICoreWSConnectPoolParameter);
    }
}
