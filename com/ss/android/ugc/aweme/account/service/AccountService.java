package com.ss.android.ugc.aweme.account.service;

import X.C0VUW;
import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes12.dex */
public final class AccountService extends C0VUW {
    public static volatile AccountService LJIL;

    public static AccountService LJ() {
        if (LJIL == null) {
            synchronized (AccountService.class) {
                if (LJIL == null) {
                    LJIL = new AccountService();
                }
            }
        }
        return LJIL;
    }

    @Override // X.C0VUW, X.AbstractC803710VXy
    public final void LIZ() {
        super.LIZ();
    }

    public static IAccountService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAccountService.class, false);
        if (serviceFromMap != null) {
            return (IAccountService) serviceFromMap;
        }
        return LJ();
    }
}
