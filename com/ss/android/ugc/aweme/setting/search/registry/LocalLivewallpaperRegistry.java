package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BO;
import X.C03BS;
import X.C20715015uz;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LocalLivewallpaperRegistry extends C03BO {
    public static volatile LocalLivewallpaperRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static LocalLivewallpaperRegistry LJI() {
        if (LJ == null) {
            synchronized (LocalLivewallpaperRegistry.class) {
                if (LJ == null) {
                    LJ = new LocalLivewallpaperRegistry();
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

    @Override // X.C03BM, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return !C20715015uz.LJFF();
    }

    public LocalLivewallpaperRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f11542f);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "local_livewallpaper";
        this.LIZLLL = title;
    }
}
