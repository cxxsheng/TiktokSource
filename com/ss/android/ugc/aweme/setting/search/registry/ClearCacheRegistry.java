package com.ss.android.ugc.aweme.setting.search.registry;

import X.C01DO;
import X.C03BO;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ClearCacheRegistry extends C03BO {
    public static volatile ClearCacheRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ClearCacheRegistry LJI() {
        if (LJ == null) {
            synchronized (ClearCacheRegistry.class) {
                if (LJ == null) {
                    LJ = new ClearCacheRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public ClearCacheRegistry() {
        String title;
        if (C01DO.LIZ) {
            title = C03BS.LIZ(R.string.__res_0x7f11147a);
        } else {
            title = C03BS.LIZ(R.string.__res_0x7f113315);
        }
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "clear_cache";
        this.LIZLLL = title;
    }
}
