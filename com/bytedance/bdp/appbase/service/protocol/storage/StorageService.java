package com.bytedance.bdp.appbase.service.protocol.storage;

import X.C1802120wt5;
import X.C1802450wtc;
import X.C1802520wtj;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class StorageService extends ContextService<BdpAppContext> {
    public abstract C1802450wtc clearStorage(StorageType storageType);

    public abstract C1802450wtc clearStorageNS(StorageType storageType, String str);

    public abstract C1802120wt5 getStorage(StorageType storageType, String str);

    public abstract C1802520wtj getStorageInfo(StorageType storageType);

    public abstract C1802520wtj getStorageInfoNS(StorageType storageType, String str);

    public abstract C1802120wt5 getStorageNS(StorageType storageType, String str, String str2);

    public void preHotStorage(StorageType storageType) {
        Intrinsics.checkNotNullParameter(storageType, "storageType");
    }

    public abstract C1802450wtc removeStorage(StorageType storageType, String str);

    public abstract C1802450wtc removeStorageNS(StorageType storageType, String str, String str2);

    public abstract C1802450wtc setStorage(StorageType storageType, String str, String str2, String str3);

    public abstract C1802450wtc setStorageNS(StorageType storageType, String str, String str2, String str3, String str4);

    public enum StorageType {
        Developer(false),
        Plugin(false),
        InnerPermanent(true),
        InnerUser(false);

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
