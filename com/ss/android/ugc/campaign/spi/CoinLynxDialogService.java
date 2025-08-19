package com.ss.android.ugc.campaign.spi;

/* loaded from: classes12.dex */
public final class CoinLynxDialogService implements ICoinLynxDialogService {
    public static volatile CoinLynxDialogService LIZ;

    public static CoinLynxDialogService LIZ() {
        if (LIZ == null) {
            synchronized (CoinLynxDialogService.class) {
                if (LIZ == null) {
                    LIZ = new CoinLynxDialogService();
                }
            }
        }
        return LIZ;
    }
}
