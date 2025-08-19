package com.ss.android.ugc.aweme.account.service;

import X.C0VWL;
import X.C0VWQ;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AccountMobService implements IAccountMobService {
    public static volatile AccountMobService LIZ;

    public static AccountMobService LIZIZ() {
        if (LIZ == null) {
            synchronized (AccountMobService.class) {
                if (LIZ == null) {
                    LIZ = new AccountMobService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountMobService
    public final void LIZ(C0VWQ param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C0VWL.LIZ(param);
    }
}
