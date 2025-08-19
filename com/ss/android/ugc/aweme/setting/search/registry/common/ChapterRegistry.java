package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC762502rc;
import X.C03BS;
import X.C1516605px;
import X.C19UD;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ChapterRegistry extends AbstractC762502rc {
    public static volatile ChapterRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static ChapterRegistry LJI() {
        if (LJFF == null) {
            synchronized (ChapterRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ChapterRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public ChapterRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d54);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "manage_video_chapter";
        this.LIZLLL = title;
        this.LJ = "//manage_video_chapter";
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        boolean z;
        if (IExternalService.Companion.getOrNull() != null) {
            z = true;
        } else {
            z = false;
        }
        C19UD.LIZ.getClass();
        boolean zLIZJ = C19UD.LIZJ();
        boolean zLIZ = C1516605px.LIZ();
        if (z) {
            if (zLIZJ || zLIZ) {
                return true;
            }
            return false;
        }
        return false;
    }
}
