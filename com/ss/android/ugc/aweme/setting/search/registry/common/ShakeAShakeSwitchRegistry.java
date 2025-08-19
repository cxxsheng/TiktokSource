package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C0W6H;
import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ShakeAShakeSwitchRegistry extends AbstractC761502rS {
    public static volatile ShakeAShakeSwitchRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ShakeAShakeSwitchRegistry LJI() {
        if (LJ == null) {
            synchronized (ShakeAShakeSwitchRegistry.class) {
                if (LJ == null) {
                    LJ = new ShakeAShakeSwitchRegistry();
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
        return RelationService.INSTANCE.shakeService().LIZ();
    }

    public ShakeAShakeSwitchRegistry() {
        String title = C0W6H.LIZ();
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "shake_a_shake_switch";
        this.LIZLLL = title;
    }
}
