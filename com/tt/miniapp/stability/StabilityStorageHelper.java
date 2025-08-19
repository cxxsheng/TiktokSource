package com.tt.miniapp.stability;

import X.C1802120wt5;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.storage.StorageService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class StabilityStorageHelper {
    public final BdpAppContext appContext;
    public final String appId;
    public final Lazy storageService$delegate;

    private final StorageService getStorageService() {
        return (StorageService) this.storageService$delegate.getValue();
    }

    private final boolean containInnerStorage(String str) {
        return getInnerStorage(str).LIZ;
    }

    private final C1802120wt5 getInnerStorage(String str) {
        return getStorageService().getStorage(StorageService.StorageType.InnerUser, createInnerStorageKey(str));
    }

    private final void removeInnerStorage(String str) {
        getStorageService().removeStorage(StorageService.StorageType.InnerUser, createInnerStorageKey(str));
    }

    public final boolean contains(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return containInnerStorage(key);
    }

    public final void remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        removeInnerStorage(key);
    }

    private final String createInnerStorageKey(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stability_indicator_verify_");
        sb.append(this.appId);
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    private final String getInnerStorageString(String str, String str2) {
        C1802120wt5 innerStorage = getInnerStorage(str);
        if (innerStorage.LIZ) {
            return innerStorage.LIZLLL;
        }
        if (str2 != null) {
            return str2;
        }
        return "";
    }

    public final boolean getBoolean(String key, Boolean bool) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getInnerStorageBoolean(key, bool);
    }

    public final long getLong(String key, Long l) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getInnerStorageLong(key, l);
    }

    public final String getString(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getInnerStorageString(key, str);
    }

    public final void putBoolean(String key, Boolean bool) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (bool != null) {
            bool.booleanValue();
            setInnerStorage(key, bool);
        }
    }

    public final void putLong(String key, Long l) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (l != null) {
            l.longValue();
            setInnerStorage(key, l);
        }
    }

    public final void putString(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            setInnerStorage(key, str);
        }
    }

    public StabilityStorageHelper(String appId, BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appId = appId;
        this.appContext = appContext;
        this.storageService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 660));
    }

    private final boolean getInnerStorageBoolean(String str, Boolean bool) {
        C1802120wt5 innerStorage = getInnerStorage(str);
        if (innerStorage.LIZ) {
            return Boolean.parseBoolean(innerStorage.LIZLLL);
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final long getInnerStorageLong(String str, Long l) {
        C1802120wt5 innerStorage = getInnerStorage(str);
        if (innerStorage.LIZ) {
            return Long.parseLong(innerStorage.LIZLLL);
        }
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    private final void setInnerStorage(String str, Object obj) {
        getStorageService().setStorage(StorageService.StorageType.InnerUser, createInnerStorageKey(str), String.valueOf(obj), "");
    }
}
