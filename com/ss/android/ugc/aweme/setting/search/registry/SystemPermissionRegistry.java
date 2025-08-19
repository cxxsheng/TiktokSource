package com.ss.android.ugc.aweme.setting.search.registry;

import X.AnonymousClass1164;
import X.C03BO;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SystemPermissionRegistry extends C03BO {
    public static volatile SystemPermissionRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static SystemPermissionRegistry LJI() {
        if (LJFF == null) {
            synchronized (SystemPermissionRegistry.class) {
                if (LJFF == null) {
                    LJFF = new SystemPermissionRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.C03BM, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.C03BM, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return AnonymousClass1164.LIZIZ.LJIIJJI().LJIILJJIL();
    }

    public SystemPermissionRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e2e);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "system_permission";
        this.LIZLLL = title;
        this.LJ = "//setting/system_permission";
    }
}
