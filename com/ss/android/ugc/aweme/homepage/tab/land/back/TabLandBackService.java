package com.ss.android.ugc.aweme.homepage.tab.land.back;

import com.ss.android.ugc.aweme.homepage.api.ITabLandBackService;
import com.ss.android.ugc.aweme.homepage.tab.land.back.experiment.TabLandBackComponentExp;

/* loaded from: classes36.dex */
public final class TabLandBackService implements ITabLandBackService {
    public static volatile TabLandBackService LIZ;

    public static TabLandBackService LIZIZ() {
        if (LIZ == null) {
            synchronized (TabLandBackService.class) {
                if (LIZ == null) {
                    LIZ = new TabLandBackService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.ITabLandBackService
    public final boolean LIZ() {
        if (((Boolean) TabLandBackComponentExp.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
