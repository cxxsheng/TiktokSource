package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC762602rd;
import X.C03BS;
import X.C777202tz;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchVideoQualityRegistry extends AbstractC762602rd {
    public static volatile SwitchVideoQualityRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static SwitchVideoQualityRegistry LJI() {
        if (LJ == null) {
            synchronized (SwitchVideoQualityRegistry.class) {
                if (LJ == null) {
                    LJ = new SwitchVideoQualityRegistry();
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
        return C777202tz.LIZ().LIZJ();
    }

    public SwitchVideoQualityRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117bb8);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "switch_video_quality";
        this.LIZLLL = title;
    }
}
