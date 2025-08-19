package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C03BS;
import X.C228100nc;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchAutoScanWhenPausedRegistry extends AbstractC761502rS {
    public static volatile SwitchAutoScanWhenPausedRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static SwitchAutoScanWhenPausedRegistry LJI() {
        if (LJ == null) {
            synchronized (SwitchAutoScanWhenPausedRegistry.class) {
                if (LJ == null) {
                    LJ = new SwitchAutoScanWhenPausedRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return C228100nc.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public SwitchAutoScanWhenPausedRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117b3c);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "switch_auto_scan_when_paused";
        this.LIZLLL = title;
    }
}
