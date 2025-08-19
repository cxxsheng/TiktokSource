package com.bytedance.unisus.uniservice.cloud;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.proto.Deserializer;
import com.bytedance.unisus.uniservice.IUnisusService;
import com.bytedance.unisus.uniservice.logger.UnisusLogger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NotImplementedError;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class UnisusCloudSyncService implements IUnisusService {
    public volatile boolean hasUpdated;
    public final String TAG = "UnisusCloudService";
    public final CopyOnWriteArrayList<Function0<Unit>> listeners = new CopyOnWriteArrayList<>();

    private final native long getCloudConfigTimeStampNative();

    private final native int getCloudConfigVersionNative();

    private final native String getCloudCustomSpaceConfigNative(String str);

    private final native String getCloudMpConfigNative(String str);

    private final native String getCloudSdkConfigNative(String str);

    private final native String getCloudUpdateRecordNative();

    private final native void initCloudNative();

    private final native void initPathNative();

    private final native void monitorMpIdIfNeedNative(String str, String str2);

    private final native void monitorMpIdsIfNeedNative(String[] strArr, String str);

    private final native void requestCloudNative(int i, String str, boolean z, int i2);

    private final native void updateCloudSyncCacheNative(long j);

    public abstract void commonParamsUpdated(Map<String, String> map);

    public abstract JSONObject getLocalAppidConfig();

    public abstract int getRequestIntervalFromAB();

    public final native void onReceiveSyncDataNative(String str);

    public abstract void registerSyncDataUpdate(Function1<? super UnisusCloudSyncData, Unit> function1);

    public final void request(RequestType requestType, String str, boolean z) {
        request$default(this, requestType, str, z, 0, 8, null);
    }

    public enum RequestType {
        OPTIONAL(1),
        CHECK_VERSION(2),
        FORCE(3);

        public static final Companion Companion = new Companion();
        public final int intVal;

        public final int getIntVal() {
            return this.intVal;
        }

        public static final class Companion {
            public final RequestType fromInt(int i) {
                for (RequestType requestType : RequestType.values()) {
                    if (requestType.getIntVal() == i) {
                        return requestType;
                    }
                }
                return RequestType.OPTIONAL;
            }
        }

        RequestType(int i) {
            this.intVal = i;
        }
    }

    public final long getCloudConfigTimeStamp() {
        return getCloudConfigTimeStampNative();
    }

    public final int getCloudConfigVersion() {
        return getCloudConfigVersionNative();
    }

    public final int nativeGetRequestIntervalFromAB() {
        return getRequestIntervalFromAB();
    }

    public final String nativeGetLocalAppidConfig() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(getLocalAppidConfig());
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "getLocalAppidConfig().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public UnisusCloudSyncService() {
        initCloudNative();
    }

    public final JSONObject getUpdateRecord() {
        String cloudUpdateRecordNative = getCloudUpdateRecordNative();
        if (cloudUpdateRecordNative == null) {
            return null;
        }
        try {
            return new JSONObject(cloudUpdateRecordNative);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.uni3.uni7.clo3.UnisusCloudSyncService", "getUpdateRecord", "java/lang/Throwable", ProfileManager.VERSION);
            UnisusLogger.e(this.TAG, th);
            return null;
        }
    }

    public final void nativeNotifyCloudUpdated() {
        this.hasUpdated = true;
        UnisusLogger.i(this.TAG, "nativeNotifyCloudUpdated");
        Iterator<Function0<Unit>> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
    }

    public final void updateCloudSyncCache(long j) {
        updateCloudSyncCacheNative(j);
    }

    public final void unregisterListener(Function0<Unit> function0) {
        this.listeners.remove(function0);
    }

    public final void init(boolean z) {
        initPathNative();
        if (z) {
            registerSyncDataUpdate(new ALambdaS895S0100000_11(this, 63));
        }
    }

    public final JSONObject getCustomSpaceConfig(String str) {
        String cloudCustomSpaceConfigNative = getCloudCustomSpaceConfigNative(str);
        if (cloudCustomSpaceConfigNative == null) {
            return null;
        }
        try {
            return new JSONObject(cloudCustomSpaceConfigNative);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.uni3.uni7.clo3.UnisusCloudSyncService", "getCustomSpaceConfig", "java/lang/Throwable", ProfileManager.VERSION);
            UnisusLogger.e(this.TAG, th);
            return null;
        }
    }

    public final JSONObject getMpConfig(String str) {
        String cloudMpConfigNative = getCloudMpConfigNative(str);
        if (cloudMpConfigNative == null) {
            return null;
        }
        try {
            return new JSONObject(cloudMpConfigNative);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.uni3.uni7.clo3.UnisusCloudSyncService", "getMpConfig", "java/lang/Throwable", ProfileManager.VERSION);
            UnisusLogger.e(this.TAG, th);
            return null;
        }
    }

    public final JSONObject getSdkConfig(String str) {
        String cloudSdkConfigNative = getCloudSdkConfigNative(str);
        if (cloudSdkConfigNative == null) {
            return null;
        }
        try {
            return new JSONObject(cloudSdkConfigNative);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.uni3.uni7.clo3.UnisusCloudSyncService", "getSdkConfig", "java/lang/Throwable", ProfileManager.VERSION);
            UnisusLogger.e(this.TAG, th);
            return null;
        }
    }

    public final void nativeCommonParamsUpdated(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice;
        ByteBuffer buffer;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Deserializer deserializer = new Deserializer(byteBuffer);
        ByteBuffer buffer2 = deserializer.getBuffer();
        int iLimit = buffer2.limit();
        int iPosition = buffer2.position();
        while (iPosition < iLimit) {
            int id = deserializer.readId();
            int iPosition2 = buffer2.position();
            int i = id & 7;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 5) {
                            iPosition = iPosition2 + 4;
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("An operation is not implemented: ");
                            sb.append("unreachable");
                            throw new NotImplementedError(StringBuilderCache.release(sb));
                        }
                    } else {
                        int varLen = deserializer.readVarLen();
                        iPosition = buffer2.position() + varLen;
                        byteBufferSlice = buffer2.slice();
                        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferSlice.limit(varLen);
                        Deserializer deserializer2 = new Deserializer(byteBufferSlice);
                        buffer = deserializer2.getBuffer();
                        if (buffer.position() >= buffer.limit() && deserializer2.readId() == 10) {
                            buffer.position();
                            int varLen2 = deserializer2.readVarLen();
                            int iPosition3 = buffer.position() + varLen2;
                            ByteBuffer byteBufferSlice2 = buffer.slice();
                            byteBufferSlice2.order(ByteOrder.LITTLE_ENDIAN);
                            byteBufferSlice2.limit(varLen2);
                            int iLimit2 = byteBufferSlice2.limit();
                            byte[] bArr = new byte[iLimit2];
                            byteBufferSlice2.get(bArr, 0, iLimit2);
                            String str = new String(bArr, Charsets.UTF_8);
                            buffer.position(iPosition3);
                            ByteBuffer buffer3 = deserializer2.getBuffer();
                            if (buffer3.position() < buffer3.limit() && deserializer2.readId() == 18) {
                                buffer3.position();
                                int varLen3 = deserializer2.readVarLen();
                                int iPosition4 = buffer3.position() + varLen3;
                                ByteBuffer byteBufferSlice3 = buffer3.slice();
                                byteBufferSlice3.order(ByteOrder.LITTLE_ENDIAN);
                                byteBufferSlice3.limit(varLen3);
                                int iLimit3 = byteBufferSlice3.limit();
                                byte[] bArr2 = new byte[iLimit3];
                                byteBufferSlice3.get(bArr2, 0, iLimit3);
                                String str2 = new String(bArr2, Charsets.UTF_8);
                                buffer3.position(iPosition4);
                                linkedHashMap.put(str, str2);
                                buffer2.position(iPosition);
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    iPosition = iPosition2 + 8;
                }
            } else {
                iPosition = iPosition2 + 1;
            }
            byteBufferSlice = buffer2;
            Deserializer deserializer22 = new Deserializer(byteBufferSlice);
            buffer = deserializer22.getBuffer();
            if (buffer.position() >= buffer.limit()) {
                return;
            } else {
                return;
            }
        }
        UnisusLogger.i(this.TAG, "nativeCommonParamsUpdated", linkedHashMap);
        commonParamsUpdated(linkedHashMap);
    }

    public final void monitorMpIdIfNeed(String str, String str2) {
        monitorMpIdIfNeedNative(str, str2);
    }

    public final void registerListener(Function0<Unit> function0, boolean z) {
        if (z && this.hasUpdated) {
            function0.invoke();
        }
        this.listeners.add(function0);
    }

    public final void monitorMpIdsIfNeed(List<String> list, String str) {
        Object[] array = list.toArray(new String[0]);
        if (array != null) {
            monitorMpIdsIfNeedNative((String[]) array, str);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final void request(RequestType requestType, String str, boolean z, int i) {
        String str2 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request from: ");
        sb.append(str);
        sb.append(", type: ");
        sb.append(requestType);
        sb.append(", dyeTagType: ");
        sb.append(z);
        sb.append(", target version: ");
        sb.append(i);
        UnisusLogger.i(str2, StringBuilderCache.release(sb));
        requestCloudNative(requestType.getIntVal(), str, z, i);
    }

    public static /* synthetic */ void request$default(UnisusCloudSyncService unisusCloudSyncService, RequestType requestType, String str, boolean z, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 8) != 0) {
                i = -1;
            }
            unisusCloudSyncService.request(requestType, str, z, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: request");
    }
}
