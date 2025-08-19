package com.tt.miniapp.storage.kv;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.storage.BdpKVStorageService;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.mmkv.NullPointerSafeSP;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class StorageUtils {
    public static final StorageUtils INSTANCE = new StorageUtils();

    public final void deleteSharedPreferences(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        new ExternalStorage(appId).clear();
        new InnerUserStorage().clear();
    }

    public final SharedPreferences getSharedPreferences(Context context, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (context == null) {
            return new NullPointerSafeSP();
        }
        String strAppendPrefix = KVUtil.appendPrefix(name);
        Intrinsics.checkNotNullExpressionValue(strAppendPrefix, "appendPrefix(name)");
        SharedPreferences kVStorage = ((BdpKVStorageService) BdpManager.getInst().getService(BdpKVStorageService.class)).getKVStorage(context, strAppendPrefix);
        Intrinsics.checkNotNullExpressionValue(kVStorage, "storageService.getKVStorage(context, fullName)");
        return kVStorage;
    }
}
