package com.ss.android.ugc.aweme.services.storage;

import X.C1339120kqJ;
import X.C1894340zHp;
import X.C1G59;
import X.C2268221DjV;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.effect.EffectService;
import java.io.File;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Deprecated;
import kotlin.Unit;

/* loaded from: classes32.dex */
public final class StorageServiceImpl implements IAVStorageService {
    @Override // com.ss.android.ugc.aweme.services.storage.IAVStorageService
    public Set<String> getPrefixWhiteList() {
        return C2268221DjV.LIZ().LIZ().getWhiteListService().getPrefixWhiteList();
    }

    @Override // com.ss.android.ugc.aweme.services.storage.IAVStorageService
    public boolean isMonitorEnabled() {
        return C2268221DjV.LIZ().LIZ().getMonitor().isEnabled();
    }

    @Override // com.ss.android.ugc.aweme.services.storage.IAVStorageService
    public void checkStorageClean() {
        if (C1894340zHp.LIZIZ().getBoolean("key_is_effect_storage_cleaning", false)) {
            C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "av storage clean not finished last time!!!! effect resources maybe not intact");
            Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.services.storage.StorageServiceImpl.checkStorageClean.1
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() {
                    call();
                    return Unit.INSTANCE;
                }

                @Override // java.util.concurrent.Callable
                public final void call() {
                    StorageServiceImpl.this.removeAllFilesAndDirectoriesUnderPath(EffectService.getInstance().getCacheDir());
                }
            });
        }
        if (C1894340zHp.LIZIZ().getBoolean("key_is_effect_ugc_storage_cleaning", false)) {
            C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "av storage clean not finished last time!!!! effect ugc resources maybe not intact");
            Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.services.storage.StorageServiceImpl.checkStorageClean.2
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() {
                    call();
                    return Unit.INSTANCE;
                }

                @Override // java.util.concurrent.Callable
                public final void call() {
                    StorageServiceImpl storageServiceImpl = StorageServiceImpl.this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C2268221DjV.LIZ().LIZ().getFileProvider().LJII("creativeTools"));
                    sb.append("effect_ugc_read_dir");
                    storageServiceImpl.removeAllFilesAndDirectoriesUnderPath(StringBuilderCache.release(sb));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.services.storage.IAVStorageService
    public void setMonitorLocalSwitch(boolean z) {
        C2268221DjV.LIZ().LIZ().getMonitor().LIZJ(z);
    }

    @Deprecated(message = "Use FilesKt.deleteRecursively() instead")
    public final void removeAllFilesAndDirectoriesUnderPath(String str) {
        File[] fileArrListFiles;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                removeAllFilesAndDirectoriesUnderPath(file2.getPath());
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }
}
