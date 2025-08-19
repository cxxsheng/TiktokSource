package com.minigame.merge.miniapp.base.storage;

import X.AbstractC1802640wtv;
import X.C1802650wtw;
import X.C1802670wty;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.entity.BaseStorageResult;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.entity.GetStorageInfoResult;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.entity.GetStorageResult;
import com.minigame.merge.miniapp.storage.kv.SetValueResult;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import java.text.DecimalFormat;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class StorageServiceImpl extends StorageService {
    public final String a;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorageServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "StorageServiceImpl";
    }

    public final AbstractC1802640wtv LIZ(StorageService.StorageType storageType) {
        AbstractC1802640wtv abstractC1802640wtvLIZJ = C1802650wtw.LIZJ(getAppContext().getAppInfo().getAppId(), storageType);
        Intrinsics.checkNotNullExpressionValue(abstractC1802640wtvLIZJ, "getStorage(storageType, …ntext.appInfo.getAppId())");
        return abstractC1802640wtvLIZJ;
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
    public String getStorageFilePath(StorageService.StorageType storageType) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        AbstractC1802640wtv abstractC1802640wtvLIZ = LIZ(storageType);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(abstractC1802640wtvLIZ.LIZIZ);
        sb.append(abstractC1802640wtvLIZ.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("com.bytedance.mgl.shared_sp_new_");
        sb2.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullExpressionValue(strRelease2, "getDataSource(storageType).spPath");
        return strRelease2;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService
    public BaseStorageResult clearStorage(StorageService.StorageType storageType) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        boolean zLIZ = LIZ(storageType).LIZ(getAppContext().getAppInfo().getAppId());
        RemoteDebugManager remoteDebugManager = (RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class);
        if (remoteDebugManager.getMIsRemoteDebug() && remoteDebugManager.isConnected()) {
            remoteDebugManager.notifyClearRemoteStorage(true);
        }
        if (zLIZ) {
            return new BaseStorageResult(true);
        }
        return new BaseStorageResult(4, "");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService
    public GetStorageInfoResult getStorageInfo(StorageService.StorageType storageType) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        AbstractC1802640wtv abstractC1802640wtvLIZ = LIZ(storageType);
        String appId = getAppContext().getAppInfo().getAppId();
        long jCeil = (long) Math.ceil(abstractC1802640wtvLIZ.LIZJ() / 1024.0d);
        long jCeil2 = (long) Math.ceil(abstractC1802640wtvLIZ.LIZJ / 1024.0d);
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayLIZ = C1802650wtw.LIZ(appId);
        int length = jSONArrayLIZ.length();
        for (int i = 0; i < length; i++) {
            String strOptString = jSONArrayLIZ.optString(i);
            Intrinsics.checkNotNullExpressionValue(strOptString, "keys.optString(index)");
            arrayList.add(strOptString);
        }
        return new GetStorageInfoResult(true, jCeil, jCeil2, arrayList);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService
    public BaseStorageResult removeStorage(String key, StorageService.StorageType storageType) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        boolean zLJFF = LIZ(storageType).LJFF(key);
        RemoteDebugManager remoteDebugManager = (RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class);
        if (remoteDebugManager.getMIsRemoteDebug() && remoteDebugManager.isConnected()) {
            remoteDebugManager.notifyRemoveRemoteStorage(key, true);
        }
        if (zLJFF) {
            return new BaseStorageResult(true);
        }
        return new BaseStorageResult(4, "");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService
    public GetStorageResult getStorage(String key, StorageService.StorageType storageType) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        AbstractC1802640wtv abstractC1802640wtvLIZ = LIZ(storageType);
        getAppContext().getAppInfo().getAppId();
        String strLJ = abstractC1802640wtvLIZ.LJ(key);
        String strLIZIZ = abstractC1802640wtvLIZ.LIZIZ(key);
        if (strLJ != null && strLIZIZ != null) {
            return new GetStorageResult(true, strLJ, strLIZIZ);
        }
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStorage failed: value:");
        sb.append(strLJ);
        sb.append(" type:");
        sb.append(strLIZIZ);
        BdpLogger.e(str, StringBuilderCache.release(sb));
        return new GetStorageResult(false, "", "String");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService
    public BaseStorageResult setStorage(String key, String data, String dataType, StorageService.StorageType storageType) {
        SetValueResult setValueResultLJI;
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(storageType, "storageType");
        AbstractC1802640wtv abstractC1802640wtvLIZ = LIZ(storageType);
        RemoteDebugManager remoteDebugManager = (RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class);
        getAppContext().getAppInfo().getAppId();
        if (remoteDebugManager.getMIsRemoteDebug() && remoteDebugManager.isConnected()) {
            String strLJ = abstractC1802640wtvLIZ.LJ(key);
            setValueResultLJI = abstractC1802640wtvLIZ.LJI(key, data, dataType);
            Intrinsics.checkNotNullExpressionValue(setValueResultLJI, "dataSource.setValue(key, data, dataType)");
            if (setValueResultLJI == SetValueResult.OK) {
                z = true;
            } else {
                z = false;
            }
            remoteDebugManager.notifyUpdateRemoteStorage(key, strLJ, data, z);
        } else {
            setValueResultLJI = abstractC1802640wtvLIZ.LJI(key, data, dataType);
            Intrinsics.checkNotNullExpressionValue(setValueResultLJI, "dataSource.setValue(key, data, dataType)");
        }
        int i = C1802670wty.LIZ[setValueResultLJI.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new BaseStorageResult(4, "");
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return new BaseStorageResult(3, byte2Mb(abstractC1802640wtvLIZ.LIZJ));
            }
            return new BaseStorageResult(2, byte2Mb(abstractC1802640wtvLIZ.LIZLLL));
        }
        return new BaseStorageResult(true);
    }
}
