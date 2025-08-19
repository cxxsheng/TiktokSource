package com.ss.android.ugc.aweme.goldbooster_api;

/* loaded from: classes12.dex */
public final class LuckyMobHelperServiceDowngradeImpl implements ILuckyMobHelperService {
    public static volatile LuckyMobHelperServiceDowngradeImpl LIZ;

    public static LuckyMobHelperServiceDowngradeImpl LIZ() {
        if (LIZ == null) {
            synchronized (LuckyMobHelperServiceDowngradeImpl.class) {
                if (LIZ == null) {
                    LIZ = new LuckyMobHelperServiceDowngradeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyMobHelperService
    public final void sendLuckyBagShowIconMob() {
    }
}
