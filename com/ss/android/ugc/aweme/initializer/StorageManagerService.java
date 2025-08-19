package com.ss.android.ugc.aweme.initializer;

import X.C01DO;
import X.C1289480jYF;
import X.InterfaceC2221041Bpb;
import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.launcher.config.impl.StorageManagerConfigServiceImpl;
import com.ss.android.ugc.aweme.services.IStorageManagerConfigService;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity;
import com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class StorageManagerService implements IStorageManagerService {
    public static StorageManagerService LIZIZ() {
        return new StorageManagerService();
    }

    @Override // com.ss.android.ugc.aweme.services.IStorageManagerService
    public final boolean isReinforceStorageManagementEnabled() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.IStorageManagerService
    public final void showStorageFullDialog(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.services.IStorageManagerService
    public final void showStorageFullDialog() {
        AppMonitor.INSTANCE.getCurrentActivity();
    }

    public static IStorageManagerService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IStorageManagerService.class, false);
        if (serviceFromMap != null) {
            return (IStorageManagerService) serviceFromMap;
        }
        return new StorageManagerService();
    }

    @Override // com.ss.android.ugc.aweme.services.IStorageManagerService
    public final List<InterfaceC2221041Bpb> getStorageList() {
        IStorageManagerConfigService storageManagerConfigServiceImpl;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IStorageManagerConfigService.class, false);
        if (serviceFromMap != null) {
            storageManagerConfigServiceImpl = (IStorageManagerConfigService) serviceFromMap;
        } else {
            storageManagerConfigServiceImpl = new StorageManagerConfigServiceImpl();
        }
        storageManagerConfigServiceImpl.registerStorage();
        return C1289480jYF.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IStorageManagerService
    public final void launchDiskManagerActivity() {
        if (C01DO.LIZ) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            Intent intent = new Intent(appContextManager.getApplicationContext(), (Class<?>) DiskDeepCleanActivity.class);
            intent.putExtra("enter_from", "service");
            intent.addFlags(268435456);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(appContextManager.getApplicationContext(), intent);
        }
        AppContextManager appContextManager2 = AppContextManager.INSTANCE;
        Intent intent2 = new Intent(appContextManager2.getApplicationContext(), (Class<?>) DiskManagerActivity.class);
        intent2.putExtra("enter_from", "service");
        intent2.addFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(appContextManager2.getApplicationContext(), intent2);
    }

    @Override // com.ss.android.ugc.aweme.services.IStorageManagerService
    public final void cleanTempFiles(String clearScene) {
        String module;
        Intrinsics.checkNotNullParameter(clearScene, "clearScene");
        List<InterfaceC2221041Bpb> storageList = getStorageList();
        if (storageList != null) {
            ArrayList arrayList = new ArrayList();
            for (InterfaceC2221041Bpb interfaceC2221041Bpb : storageList) {
                InterfaceC2221041Bpb interfaceC2221041Bpb2 = interfaceC2221041Bpb;
                if (interfaceC2221041Bpb2 != null) {
                    module = interfaceC2221041Bpb2.getModule();
                } else {
                    module = null;
                }
                if (Intrinsics.areEqual("CACHE", module)) {
                    arrayList.add(interfaceC2221041Bpb);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC2221041Bpb interfaceC2221041Bpb3 = (InterfaceC2221041Bpb) it.next();
                if (interfaceC2221041Bpb3 instanceof IStorageManagerService.StorageClearScene) {
                    ((IStorageManagerService.StorageClearScene) interfaceC2221041Bpb3).markerClearScene(clearScene);
                }
                if (interfaceC2221041Bpb3 != null) {
                    interfaceC2221041Bpb3.LIZJ();
                }
            }
        }
    }
}
