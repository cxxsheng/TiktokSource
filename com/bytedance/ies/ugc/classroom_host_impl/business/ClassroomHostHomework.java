package com.bytedance.ies.ugc.classroom_host_impl.business;

import X.InterfaceC525700Kcn;
import com.bytedance.classroom.hostapi.business.IHostHomework;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ClassroomHostHomework implements IHostHomework {
    @Override // com.bytedance.classroom.hostapi.business.IHostHomework
    public String getDraft(String key) {
        Object storageItem;
        Intrinsics.checkNotNullParameter(key, "key");
        INativeStorage iNativeStorageProviderNativeStorage = NativeProviderFactory.providerNativeStorage(AppContextManager.INSTANCE.getApplicationContext());
        if (iNativeStorageProviderNativeStorage instanceof InterfaceC525700Kcn) {
            storageItem = ((InterfaceC525700Kcn) iNativeStorageProviderNativeStorage).LIZ("classroom_homework", key, "x.getStorageItem", null);
        } else {
            storageItem = iNativeStorageProviderNativeStorage.getStorageItem(key, "x.getStorageItem", null);
        }
        if (!(storageItem instanceof String)) {
            return null;
        }
        return (String) storageItem;
    }

    @Override // com.bytedance.classroom.hostapi.business.IHostHomework
    public boolean saveDraft(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        INativeStorage iNativeStorageProviderNativeStorage = NativeProviderFactory.providerNativeStorage(AppContextManager.INSTANCE.getApplicationContext());
        if (iNativeStorageProviderNativeStorage instanceof InterfaceC525700Kcn) {
            return ((InterfaceC525700Kcn) iNativeStorageProviderNativeStorage).LIZIZ("classroom_homework", key, str, "x.setStorageItem", null);
        }
        return iNativeStorageProviderNativeStorage.setStorageItem(key, str, null, "x.setStorageItem", null);
    }
}
