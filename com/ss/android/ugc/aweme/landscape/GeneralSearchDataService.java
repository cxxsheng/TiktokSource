package com.ss.android.ugc.aweme.landscape;

import X.C0Y9V;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.service.IGeneralSearchDataService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GeneralSearchDataService implements IGeneralSearchDataService {
    public static volatile GeneralSearchDataService LIZ;

    public static GeneralSearchDataService LIZJ() {
        if (LIZ == null) {
            synchronized (GeneralSearchDataService.class) {
                if (LIZ == null) {
                    LIZ = new GeneralSearchDataService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IGeneralSearchDataService
    public final BatchDetailList LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C0Y9V.LIZ(key);
    }

    @Override // com.ss.android.ugc.aweme.service.IGeneralSearchDataService
    public final void LIZ(BatchDetailList value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C0Y9V.LIZ.put(key, value);
    }

    @Override // com.ss.android.ugc.aweme.service.IGeneralSearchDataService
    public final ILandscapeDataSource createGeneralSearchDataSource(String str, String str2, String str3) {
        return new GeneralSearchLandscapeDataSource(str, str2, str3);
    }
}
