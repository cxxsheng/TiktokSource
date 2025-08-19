package com.bytedance.minigame.merge.appbase.service.protocol.storage;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.entity.BaseStorageResult;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.entity.GetStorageInfoResult;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.entity.GetStorageResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class StorageService extends ContextService<BdpAppContext> {
    public abstract BaseStorageResult clearStorage(StorageType storageType);

    public abstract GetStorageResult getStorage(String str, StorageType storageType);

    public abstract String getStorageFilePath(StorageType storageType);

    public abstract GetStorageInfoResult getStorageInfo(StorageType storageType);

    public abstract BaseStorageResult removeStorage(String str, StorageType storageType);

    public abstract BaseStorageResult setStorage(String str, String str2, String str3, StorageType storageType);

    public enum StorageType {
        Developer(false),
        InnerApp(false),
        InnerPermanent(true),
        InnerUser(true);

        public final boolean isGlobal;

        public final boolean isGlobal() {
            return this.isGlobal;
        }

        StorageType(boolean z) {
            this.isGlobal = z;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorageService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
