package com.ss.android.ugc.aweme.ad.feed.doushop;

/* loaded from: classes.dex */
public final class DouShopServiceImpl implements IDouShopService {
    public static volatile DouShopServiceImpl LIZ;

    public static DouShopServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DouShopServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DouShopServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.doushop.IDouShopService
    public final boolean LIZ() {
        return ((Boolean) DouShopClickItemCheckAB.LIZ.getValue()).booleanValue();
    }
}
