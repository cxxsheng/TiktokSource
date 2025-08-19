package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC762502rc;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PreUploadRegistry extends AbstractC762502rc {
    public static volatile PreUploadRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static PreUploadRegistry LJI() {
        if (LJ == null) {
            synchronized (PreUploadRegistry.class) {
                if (LJ == null) {
                    LJ = new PreUploadRegistry();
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

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (IExternalService.Companion.getOrNull() != null) {
            return true;
        }
        return false;
    }

    public PreUploadRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f116b92);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "pre_upload";
        this.LIZLLL = title;
    }
}
