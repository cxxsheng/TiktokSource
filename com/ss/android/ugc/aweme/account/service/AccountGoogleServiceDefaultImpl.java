package com.ss.android.ugc.aweme.account.service;

/* loaded from: classes12.dex */
public final class AccountGoogleServiceDefaultImpl implements IAccountGoogleService {
    public static volatile AccountGoogleServiceDefaultImpl LIZ;

    public static AccountGoogleServiceDefaultImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AccountGoogleServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new AccountGoogleServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountGoogleService
    public final boolean LIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountGoogleService
    public final boolean enable() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountGoogleService
    public final boolean isReady() {
        return false;
    }
}
