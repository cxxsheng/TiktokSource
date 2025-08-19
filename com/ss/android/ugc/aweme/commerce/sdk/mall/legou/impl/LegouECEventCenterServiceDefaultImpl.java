package com.ss.android.ugc.aweme.commerce.sdk.mall.legou.impl;

import com.bytedance.android.shopping.api.mall.ILegouECEventCenterService;

/* loaded from: classes12.dex */
public final class LegouECEventCenterServiceDefaultImpl implements ILegouECEventCenterService {
    public static volatile LegouECEventCenterServiceDefaultImpl LIZ;

    public static LegouECEventCenterServiceDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (LegouECEventCenterServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new LegouECEventCenterServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }
}
