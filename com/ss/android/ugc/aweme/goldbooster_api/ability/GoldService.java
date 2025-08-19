package com.ss.android.ugc.aweme.goldbooster_api.ability;

import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class GoldService {
    public static final GoldService INSTANCE = new GoldService();

    public final <T extends IGoldAbility> T query(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null) {
            return (T) iGoldBoosterServiceLIZ.query(clazz);
        }
        return null;
    }
}
