package com.ss.android.ugc.aweme.commerce.sdk.localtest;

import com.ss.android.ugc.aweme.commerce.service.localtest.IECShoppingLocalTestService;

/* loaded from: classes12.dex */
public final class ECLocalTestService implements IECShoppingLocalTestService {
    public static volatile ECLocalTestService LIZ;

    public static ECLocalTestService LIZ() {
        if (LIZ == null) {
            synchronized (ECLocalTestService.class) {
                if (LIZ == null) {
                    LIZ = new ECLocalTestService();
                }
            }
        }
        return LIZ;
    }
}
