package com.ss.android.ugc.aweme.app.service;

import com.ss.android.ugc.aweme.deeplink.IUGLandingService;

/* loaded from: classes12.dex */
public final class DefaultUGLandingImpl implements IUGLandingService {
    public static DefaultUGLandingImpl LIZ() {
        return new DefaultUGLandingImpl();
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IUGLandingService
    public final boolean isShowLoginInSplash() {
        return false;
    }
}
