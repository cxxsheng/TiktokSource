package com.ss.android.ugc.aweme.setting.services;

import X.C01DO;
import X.C0IJ1;
import X.C2221071Bpe;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.android.ug.debugtools.DebugToastUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.IDiskCacheService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.IFileCacheManagerService;
import com.ss.android.ugc.aweme.experiment.UninstallCleanEnable;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class DiskCacheService implements IDiskCacheService {
    public static volatile DiskCacheService LIZJ;
    public long LIZ = -1;
    public int LIZIZ = -1;

    public static DiskCacheService LJIIIIZZ() {
        if (LIZJ == null) {
            synchronized (DiskCacheService.class) {
                if (LIZJ == null) {
                    LIZJ = new DiskCacheService();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.example.ug.explore.api.IDiskCacheService
    public final boolean LJFF() {
        return C01DO.LIZ;
    }

    public static IDiskCacheService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDiskCacheService.class, false);
        if (serviceFromMap != null) {
            return (IDiskCacheService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    @Override // com.example.ug.explore.api.IDiskCacheService
    public final long LIZJ() {
        FileCacheManagerServiceImpl.LJIIJ().registerStorage();
        IStorageManagerService iStorageManagerService = DiskManagerActivity.v2;
        return (long) (C2221071Bpe.LIZIZ("CACHE") + C2221071Bpe.LIZIZ("RESOURCE"));
    }

    @Override // com.example.ug.explore.api.IDiskCacheService
    public final double LIZLLL() {
        FileCacheManagerServiceImpl.LJIIJ().registerStorage();
        IStorageManagerService iStorageManagerService = DiskManagerActivity.v2;
        return C2221071Bpe.LIZIZ("CACHE") + C2221071Bpe.LIZIZ("RESOURCE");
    }

    @Override // com.example.ug.explore.api.IDiskCacheService
    public final int LIZ() {
        int i = this.LIZIZ;
        if (i >= 0) {
            return i;
        }
        IFileCacheManagerService iFileCacheManagerServiceLJIIJ = FileCacheManagerServiceImpl.LJIIJ();
        if (!((Boolean) UninstallCleanEnable.LIZ.getValue()).booleanValue()) {
            iFileCacheManagerServiceLJIIJ.LJI();
            this.LIZIZ = 0;
            return 0;
        }
        return iFileCacheManagerServiceLJIIJ.LJ();
    }

    @Override // com.example.ug.explore.api.IDiskCacheService
    public final long LIZIZ() {
        if (this.LIZ < 0) {
            IStorageManagerService iStorageManagerService = DiskManagerActivity.v2;
            this.LIZ = (long) (C2221071Bpe.LIZIZ("CACHE") + C2221071Bpe.LIZIZ("RESOURCE"));
            Lazy lazy = DebugToastUtils.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已占用");
            sb.append(this.LIZ);
            sb.append(" MB");
            DebugToastUtils.LIZ(StringBuilderCache.release(sb), "unInstall_debug_key");
        }
        return this.LIZ;
    }

    @Override // com.example.ug.explore.api.IDiskCacheService
    public final double LJ(String cleanScene, C0IJ1 c0ij1) {
        Intrinsics.checkNotNullParameter(cleanScene, "cleanScene");
        IStorageManagerService iStorageManagerService = DiskManagerActivity.v2;
        return C2221071Bpe.LIZ(cleanScene, c0ij1, true);
    }

    @Override // com.example.ug.explore.api.IDiskCacheService
    public final double LJI(String cleanScene, boolean z) {
        Intrinsics.checkNotNullParameter(cleanScene, "cleanScene");
        IStorageManagerService iStorageManagerService = DiskManagerActivity.v2;
        return C2221071Bpe.LIZ(cleanScene, null, z);
    }
}
