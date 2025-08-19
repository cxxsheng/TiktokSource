package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SwitchProfileMemoriesSwitchRegistry extends AbstractC761502rS {
    public static volatile SwitchProfileMemoriesSwitchRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static SwitchProfileMemoriesSwitchRegistry LJI() {
        if (LJ == null) {
            synchronized (SwitchProfileMemoriesSwitchRegistry.class) {
                if (LJ == null) {
                    LJ = new SwitchProfileMemoriesSwitchRegistry();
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
        if (IExternalService.Companion.getOrNull() == null) {
            return false;
        }
        return true;
    }

    public SwitchProfileMemoriesSwitchRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117ea3);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "switch_profile_memories_switch";
        this.LIZLLL = title;
    }
}
