package com.ss.android.ugc.aweme.launcher.config.impl;

import X.InterfaceC1323240kQh;
import com.ss.android.ugc.aweme.app.IInitAllService;
import com.ss.android.ugc.aweme.app.InitAllServiceDefaultImpl;
import com.ss.android.ugc.aweme.commerce_challenge_api.depend.ICommerceChallengeDependProvider;

/* loaded from: classes21.dex */
public final class CommerceChallengeDependProviderImpl implements ICommerceChallengeDependProvider {
    public static CommerceChallengeDependProviderImpl LIZ() {
        return new CommerceChallengeDependProviderImpl();
    }

    @Override // com.ss.android.ugc.aweme.commerce_challenge_api.depend.ICommerceChallengeDependProvider
    public final InterfaceC1323240kQh LIZJ() {
        IInitAllService iInitAllServiceLJJI = InitAllServiceDefaultImpl.LJJI();
        if (iInitAllServiceLJJI != null) {
            return iInitAllServiceLJJI.LIZJ();
        }
        return null;
    }
}
