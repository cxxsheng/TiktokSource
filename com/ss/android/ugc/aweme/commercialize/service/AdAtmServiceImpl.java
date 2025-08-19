package com.ss.android.ugc.aweme.commercialize.service;

import com.ss.android.ugc.aweme.commercialize.feed.atm.AtmSDKInitHelper;

/* loaded from: classes40.dex */
public final class AdAtmServiceImpl implements IAdAtmService {
    public static volatile AdAtmServiceImpl LIZ;

    public static AdAtmServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AdAtmServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdAtmServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdAtmService
    public final void LIZ() {
        AtmSDKInitHelper.LIZ(null);
    }
}
