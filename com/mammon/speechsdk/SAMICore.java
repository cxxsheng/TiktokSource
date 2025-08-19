package com.mammon.speechsdk;

import X.C1207100hPN;
import X.C1207110hPO;
import X.InterfaceC1207120hPP;
import X.InterfaceC1207130hPQ;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.mammon.speechsdk.enums.SAMICoreCallBackEventType;
import com.mammon.speechsdk.enums.SAMICoreIdentify;
import com.mammon.speechsdk.enums.SAMICorePropertyId;
import com.mammon.speechsdk.structures.SAMICoreBlock;
import com.mammon.speechsdk.structures.SAMICoreProperty;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes20.dex */
public class SAMICore {
    public static C1207100hPN nativeLogCallBack;
    public static C1207110hPO nativeTraceSpanCallback;
    public SAMICoreIdentify identify;
    public SAMICoreCallBackListener listener;
    public ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    public boolean enableSyncInterface = false;
    public long resourceHandle = 0;
    public int[] retAarry = {100000};

    private native long Native_SAMICoreCreateHandleByIdentify(int i, Object obj, int[] iArr);

    private native int Native_SAMICoreDestroyHandle(long j);

    private native int Native_SAMICoreGetPropertyById(long j, int i, SAMICoreProperty sAMICoreProperty);

    public static native long Native_SAMICoreInitContext(int i, Object obj);

    private native int Native_SAMICoreProcess(long j, int i, SAMICoreBlock sAMICoreBlock, SAMICoreBlock sAMICoreBlock2);

    private native int Native_SAMICoreProcessAsync(long j, int i, SAMICoreBlock sAMICoreBlock);

    public static native long Native_SAMICoreRegisterLogger(Object obj);

    public static native long Native_SAMICoreRegisterTraceSpanCallback(Object obj);

    public static native int Native_SAMICoreReleaseContext(int i);

    private native int Native_SAMICoreSetProperty(long j, int i, SAMICoreProperty sAMICoreProperty);

    public static native long Native_SAMICoreUnregisterLogger(Object obj);

    public long getHandle() {
        return this.resourceHandle;
    }

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("audioeffectdls");
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public int SAMICoreDestroyHandle() {
        int iNative_SAMICoreDestroyHandle;
        if (this.enableSyncInterface) {
            if (nativeLogCallBack != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[mammon] destroy handle with sync interface lock ");
                sb.append(this.resourceHandle);
                StringBuilderCache.release(sb);
            }
            this.readWriteLock.writeLock().lock();
        }
        try {
            long j = this.resourceHandle;
            if (j != 0) {
                iNative_SAMICoreDestroyHandle = Native_SAMICoreDestroyHandle(j);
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
                    StringBuilderCache.release(sb2);
                }
            }
        }
    }

    public void setEnableSyncInterface(boolean z) {
        this.enableSyncInterface = z;
    }

    public void setListener(SAMICoreCallBackListener sAMICoreCallBackListener) {
        this.listener = sAMICoreCallBackListener;
    }

    public int SAMICoreProcessAsync(SAMICoreBlock sAMICoreBlock) {
        return Native_SAMICoreProcessAsync(this.resourceHandle, this.identify.getValue(), sAMICoreBlock);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hPN] */
    public static long RegisterLog(InterfaceC1207120hPP interfaceC1207120hPP) {
        if (nativeLogCallBack == null) {
            nativeLogCallBack = new Object() { // from class: X.0hPN
            };
        }
        return Native_SAMICoreRegisterLogger(nativeLogCallBack);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hPO] */
    public static long RegisterTraceSpanCallback(InterfaceC1207130hPQ interfaceC1207130hPQ) {
        if (nativeTraceSpanCallback == null) {
            nativeTraceSpanCallback = new Object() { // from class: X.0hPO
            };
        }
        return Native_SAMICoreRegisterTraceSpanCallback(nativeTraceSpanCallback);
    }

    public int SAMICoreGetPropertyById(SAMICorePropertyId sAMICorePropertyId, SAMICoreProperty sAMICoreProperty) {
        return Native_SAMICoreGetPropertyById(this.resourceHandle, sAMICorePropertyId.getValue(), sAMICoreProperty);
    }

    public void onMessageReceived(int i, SAMICoreBlock sAMICoreBlock) {
        SAMICoreCallBackListener sAMICoreCallBackListener = this.listener;
        if (sAMICoreCallBackListener != null) {
            sAMICoreCallBackListener.onMessageReceived(SAMICoreCallBackEventType.fromInt(i), sAMICoreBlock);
        }
    }

    public int SAMICoreProcess(SAMICoreBlock sAMICoreBlock, SAMICoreBlock sAMICoreBlock2) {
        if (this.enableSyncInterface) {
            this.readWriteLock.readLock().lock();
        }
        try {
            return Native_SAMICoreProcess(this.resourceHandle, this.identify.getValue(), sAMICoreBlock, sAMICoreBlock2);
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
                StringBuilderCache.release(sb);
            }
            this.readWriteLock.readLock().lock();
        }
        try {
            this.identify = sAMICoreIdentify;
            this.retAarry[0] = 100000;
            this.resourceHandle = Native_SAMICoreCreateHandleByIdentify(sAMICoreIdentify.getValue(), obj, this.retAarry);
            return this.retAarry[0];
        } finally {
            if (this.enableSyncInterface) {
                this.readWriteLock.readLock().unlock();
                if (nativeLogCallBack != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[mammon] create handle with sync interface unlock ");
                    sb2.append(this.resourceHandle);
                    StringBuilderCache.release(sb2);
                }
            }
        }
    }

    public int SAMICoreSetProperty(SAMICorePropertyId sAMICorePropertyId, SAMICoreProperty sAMICoreProperty) {
        int iNative_SAMICoreSetProperty;
        SAMICorePropertyId sAMICorePropertyId2;
        if (this.enableSyncInterface) {
            if (nativeLogCallBack != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[mammon] SetProperty with sync interface lock ");
                sb.append(this.resourceHandle);
                sb.append(" ");
                if (sAMICoreProperty != null) {
                    sAMICorePropertyId2 = sAMICoreProperty.id;
                } else {
                    sAMICorePropertyId2 = sAMICorePropertyId;
                }
                sb.append(sAMICorePropertyId2);
                StringBuilderCache.release(sb);
            }
            this.readWriteLock.readLock().lock();
        }
        try {
            long j = this.resourceHandle;
            if (j != 0) {
                iNative_SAMICoreSetProperty = Native_SAMICoreSetProperty(j, sAMICorePropertyId.getValue(), sAMICoreProperty);
            } else {
                iNative_SAMICoreSetProperty = 0;
            }
            return iNative_SAMICoreSetProperty;
        } finally {
            if (this.enableSyncInterface) {
                this.readWriteLock.readLock().unlock();
                if (nativeLogCallBack != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[mammon] SetProperty with sync interface unlock ");
                    sb2.append(this.resourceHandle);
                    sb2.append(" ");
                    if (sAMICoreProperty != null) {
                        sAMICorePropertyId = sAMICoreProperty.id;
                    }
                    sb2.append(sAMICorePropertyId);
                    StringBuilderCache.release(sb2);
                }
            }
        }
    }
}
