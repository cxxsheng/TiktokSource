package com.minigame.merge.interactgame.storage;

import X.C1802600wtr;
import android.util.Pair;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.entity.BaseStorageResult;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.entity.GetStorageInfoResult;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.entity.GetStorageResult;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.storage.Storage;
import com.tt.miniapp.storage.kv.AbsKVStorage;
import com.tt.miniapp.storage.kv.SetValueResult;
import com.tt.miniapp.util.ToolUtils;
import java.text.DecimalFormat;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class InteractStorageServiceImpl extends StorageService {
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService
    public String getStorageFilePath(StorageService.StorageType storageType) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        return "";
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final AbsKVStorage LIZ() {
        AbsKVStorage storage = Storage.getStorage(getAppContext().getAppInfo().getAppId());
        Intrinsics.checkNotNullExpressionValue(storage, "getStorage(appId)");
        return storage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractStorageServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final String byte2Mb(long j) {
        long j2 = 1048576;
        if (j >= j2 && j % j2 == 0) {
            return String.valueOf(j / j2);
        }
        String str = new DecimalFormat("0.0").format(j / 1048576);
        Intrinsics.checkNotNullExpressionValue(str, "{\n            val df = D… mb.toDouble())\n        }");
        return str;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService
    public BaseStorageResult clearStorage(StorageService.StorageType storageType) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        LIZ().clear();
        ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).notifyClearRemoteStorage(true);
        return new BaseStorageResult(true);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService
    public GetStorageInfoResult getStorageInfo(StorageService.StorageType storageType) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        AbsKVStorage absKVStorageLIZ = LIZ();
        long jByte2Kb = ToolUtils.byte2Kb(absKVStorageLIZ.getCurrentSize(), true);
        long jByte2Kb2 = ToolUtils.byte2Kb(absKVStorageLIZ.getLimitSize(), true);
        JSONArray keys = absKVStorageLIZ.getKeys();
        if (keys == null) {
            keys = new JSONArray();
        }
        ArrayList arrayList = new ArrayList();
        int length = keys.length();
        for (int i = 0; i < length; i++) {
            String strOptString = keys.optString(i);
            Intrinsics.checkNotNullExpressionValue(strOptString, "keys.optString(index)");
            arrayList.add(strOptString);
        }
        return new GetStorageInfoResult(true, jByte2Kb, jByte2Kb2, arrayList);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService
    public GetStorageResult getStorage(String key, StorageService.StorageType storageType) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        Pair<String, String> valueAndDataType = LIZ().getValueAndDataType(key);
        String str = (String) valueAndDataType.first;
        String str2 = (String) valueAndDataType.second;
        if (str != null && str2 != null) {
            return new GetStorageResult(true, str, str2);
        }
        return new GetStorageResult(false, "", "String");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService
    public BaseStorageResult removeStorage(String key, StorageService.StorageType storageType) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        LIZ().remove(key);
        ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).notifyRemoveRemoteStorage(key, true);
        return new BaseStorageResult(true);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService
    public BaseStorageResult setStorage(String key, String data, String dataType, StorageService.StorageType storageType) {
        SetValueResult value;
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        AbsKVStorage absKVStorageLIZ = LIZ();
        if (((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).getMIsRemoteDebug()) {
            String value2 = absKVStorageLIZ.getValue(key);
            value = absKVStorageLIZ.setValue(key, data, dataType);
            Intrinsics.checkNotNullExpressionValue(value, "dataSource.setValue(key, data, dataType)");
            RemoteDebugManager remoteDebugManager = (RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class);
            if (value == SetValueResult.OK) {
                z = true;
            } else {
                z = false;
            }
            remoteDebugManager.notifyUpdateRemoteStorage(key, value2, data, z);
        } else {
            value = absKVStorageLIZ.setValue(key, data, dataType);
            Intrinsics.checkNotNullExpressionValue(value, "dataSource.setValue(key, data, dataType)");
        }
        int i = C1802600wtr.LIZ[value.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return new BaseStorageResult(4, "");
                    }
                    return new BaseStorageResult(4, "");
                }
                return new BaseStorageResult(3, byte2Mb(absKVStorageLIZ.getLimitSize()));
            }
            return new BaseStorageResult(2, byte2Mb(absKVStorageLIZ.getItemLimitSize()));
        }
        return new BaseStorageResult(true);
    }
}
