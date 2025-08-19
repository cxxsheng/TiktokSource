package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC762502rc;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SaveWatermarkRegistry extends AbstractC762502rc {
    public static volatile SaveWatermarkRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static SaveWatermarkRegistry LJI() {
        if (LJ == null) {
            synchronized (SaveWatermarkRegistry.class) {
                if (LJ == null) {
                    LJ = new SaveWatermarkRegistry();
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
        return PrivacyPermissionService.LIZIZ.selfWaterMarkSettingExperimentIsEnabled();
    }

    public SaveWatermarkRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117fac);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "save_watermark";
        this.LIZLLL = title;
    }
}
