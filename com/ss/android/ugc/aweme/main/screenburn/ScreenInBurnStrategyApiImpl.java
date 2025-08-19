package com.ss.android.ugc.aweme.main.screenburn;

import X.C1918820zvJ;
import com.ss.android.ugc.aweme.main.screenburn.v5.IScreenInBurnStrategyApi;

/* loaded from: classes14.dex */
public final class ScreenInBurnStrategyApiImpl implements IScreenInBurnStrategyApi {
    public static volatile ScreenInBurnStrategyApiImpl LIZ;

    public static ScreenInBurnStrategyApiImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ScreenInBurnStrategyApiImpl.class) {
                if (LIZ == null) {
                    LIZ = new ScreenInBurnStrategyApiImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.main.screenburn.v5.IScreenInBurnStrategyApi
    public final float LIZ() {
        C1918820zvJ.LIZ.getClass();
        return C1918820zvJ.LIZ("bottom", false);
    }
}
