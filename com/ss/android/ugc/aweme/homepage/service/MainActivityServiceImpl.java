package com.ss.android.ugc.aweme.homepage.service;

import X.C21632919ee;

/* loaded from: classes12.dex */
public final class MainActivityServiceImpl implements IMainActivityService {
    public static volatile MainActivityServiceImpl LIZ;

    public static MainActivityServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (MainActivityServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MainActivityServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.service.IMainActivityService
    public final Class<?> getMainRootFragmentClass() {
        return C21632919ee.class;
    }
}
