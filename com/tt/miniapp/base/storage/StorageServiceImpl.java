package com.tt.miniapp.base.storage;

import X.C1802120wt5;
import X.C1802450wtc;
import X.C1802520wtj;
import android.util.Pair;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.storage.StorageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.storage.Storage;
import com.tt.miniapp.storage.kv.AbsKVStorage;
import com.tt.miniapp.storage.kv.SetValueResult;
import com.tt.miniapp.util.ToolUtils;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class StorageServiceImpl extends StorageService {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SetValueResult.values().length];
            try {
                iArr[SetValueResult.OK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ba.sto1.StorageServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[SetValueResult.ITEM_LIMIT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.ba.sto1.StorageServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[SetValueResult.TOTAL_LIMIT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.ba.sto1.StorageServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[SetValueResult.FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.ba.sto1.StorageServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorageServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.storage.StorageService
    public void preHotStorage(StorageService.StorageType storageType) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        getDataSource(storageType).getCurrentSize();
    }

    private final AbsKVStorage getDataSource(StorageService.StorageType storageType) {
        AbsKVStorage storage = Storage.getStorage(storageType, getAppContext().getAppInfo().getAppId());
        Intrinsics.checkNotNullExpressionValue(storage, "getStorage(storageType, appId)");
        return storage;
    }

    private final String byte2Mb(long j) {
        long j2 = 1048576;
        if (j >= j2 && j % j2 == 0) {
            return String.valueOf(j / j2);
        }
        String str = new DecimalFormat("0.0").format(j / 1048576);
        Intrinsics.checkNotNullExpressionValue(str, "{\n            val df = D… mb.toDouble())\n        }");
        return str;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.storage.StorageService
    public C1802450wtc clearStorage(StorageService.StorageType storageType) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        getDataSource(storageType).clear();
        if (storageType == StorageService.StorageType.Developer) {
            ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).notifyClearRemoteStorage(true);
        }
        return new C1802450wtc(true);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.storage.StorageService
    public C1802520wtj getStorageInfo(StorageService.StorageType storageType) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        AbsKVStorage dataSource = getDataSource(storageType);
        long jByte2Kb = ToolUtils.byte2Kb(dataSource.getCurrentSize(), true);
        long jByte2Kb2 = ToolUtils.byte2Kb(dataSource.getLimitSize(), true);
        JSONArray keys = dataSource.getKeys();
        if (keys == null) {
            keys = new JSONArray();
        }
        return new C1802520wtj(jByte2Kb, jByte2Kb2, keys);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.storage.StorageService
    public C1802450wtc clearStorageNS(StorageService.StorageType storageType, String ns) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        Intrinsics.checkNotNullParameter(ns, "ns");
        getDataSource(storageType).clearNS(ns);
        return new C1802450wtc(true);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.storage.StorageService
    public C1802120wt5 getStorage(StorageService.StorageType storageType, String key) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        Intrinsics.checkNotNullParameter(key, "key");
        Pair<String, String> valueAndDataType = getDataSource(storageType).getValueAndDataType(key);
        String str = (String) valueAndDataType.first;
        String str2 = (String) valueAndDataType.second;
        if (str != null && str2 != null) {
            return new C1802120wt5(true, str, str2);
        }
        return new C1802120wt5(false, "", "String");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.storage.StorageService
    public C1802450wtc removeStorage(StorageService.StorageType storageType, String key) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        Intrinsics.checkNotNullParameter(key, "key");
        getDataSource(storageType).remove(key);
        if (storageType == StorageService.StorageType.Developer) {
            ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).notifyRemoveRemoteStorage(key, true);
        }
        return new C1802450wtc(true);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.storage.StorageService
    public C1802520wtj getStorageInfoNS(StorageService.StorageType storageType, String ns) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        Intrinsics.checkNotNullParameter(ns, "ns");
        AbsKVStorage dataSource = getDataSource(storageType);
        Map<String, String> all = dataSource.getAllNS(ns);
        JSONArray jSONArray = new JSONArray();
        Intrinsics.checkNotNullExpressionValue(all, "all");
        Iterator<Map.Entry<String, String>> it = all.entrySet().iterator();
        long length = 0;
        while (it.hasNext()) {
            jSONArray.put(it.next().getKey());
            length += r1.getValue().length();
        }
        return new C1802520wtj(ToolUtils.byte2Kb(length, true), ToolUtils.byte2Kb(dataSource.getLimitSize(), true), jSONArray);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.storage.StorageService
    public C1802120wt5 getStorageNS(StorageService.StorageType storageType, String ns, String key) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        Intrinsics.checkNotNullParameter(ns, "ns");
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ns);
        sb.append("::");
        sb.append(key);
        return getStorage(storageType, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.storage.StorageService
    public C1802450wtc removeStorageNS(StorageService.StorageType storageType, String ns, String key) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        Intrinsics.checkNotNullParameter(ns, "ns");
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ns);
        sb.append("::");
        sb.append(key);
        return removeStorage(storageType, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.storage.StorageService
    public C1802450wtc setStorage(StorageService.StorageType storageType, String key, String data, String dataType) {
        SetValueResult value;
        boolean z;
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        AbsKVStorage dataSource = getDataSource(storageType);
        if (storageType == StorageService.StorageType.Developer && ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).getMIsRemoteDebug()) {
            String value2 = dataSource.getValue(key);
            value = dataSource.setValue(key, data, dataType);
            Intrinsics.checkNotNullExpressionValue(value, "dataSource.setValue(key, data, dataType)");
            RemoteDebugManager remoteDebugManager = (RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class);
            if (value == SetValueResult.OK) {
                z = true;
            } else {
                z = false;
            }
            remoteDebugManager.notifyUpdateRemoteStorage(key, value2, data, z);
        } else {
            value = dataSource.setValue(key, data, dataType);
            Intrinsics.checkNotNullExpressionValue(value, "dataSource.setValue(key, data, dataType)");
        }
        int i = WhenMappings.$EnumSwitchMapping$0[value.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return new C1802450wtc(4, "");
                    }
                    return new C1802450wtc(4, "");
                }
                return new C1802450wtc(3, byte2Mb(dataSource.getLimitSize()));
            }
            return new C1802450wtc(2, byte2Mb(dataSource.getItemLimitSize()));
        }
        return new C1802450wtc(true);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.storage.StorageService
    public C1802450wtc setStorageNS(StorageService.StorageType storageType, String ns, String key, String data, String dataType) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        Intrinsics.checkNotNullParameter(ns, "ns");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ns);
        sb.append("::");
        sb.append(key);
        return setStorage(storageType, StringBuilderCache.release(sb), data, dataType);
    }
}
