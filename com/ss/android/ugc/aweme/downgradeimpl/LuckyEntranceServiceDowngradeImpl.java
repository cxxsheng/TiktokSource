package com.ss.android.ugc.aweme.downgradeimpl;

import com.ss.android.ugc.aweme.goldbooster_api.luckyentrance.ILuckyEntranceService;

/* loaded from: classes12.dex */
public final class LuckyEntranceServiceDowngradeImpl implements ILuckyEntranceService {
    public static volatile LuckyEntranceServiceDowngradeImpl LIZ;

    public static LuckyEntranceServiceDowngradeImpl LIZ() {
        if (LIZ == null) {
            synchronized (LuckyEntranceServiceDowngradeImpl.class) {
                if (LIZ == null) {
                    LIZ = new LuckyEntranceServiceDowngradeImpl();
                }
            }
        }
        return LIZ;
    }
}
