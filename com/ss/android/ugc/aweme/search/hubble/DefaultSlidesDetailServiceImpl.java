package com.ss.android.ugc.aweme.search.hubble;

import X.C03A8;

/* loaded from: classes12.dex */
public final class DefaultSlidesDetailServiceImpl implements ISlidesDetailService {
    public static volatile DefaultSlidesDetailServiceImpl LIZ;

    public static DefaultSlidesDetailServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (DefaultSlidesDetailServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DefaultSlidesDetailServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.hubble.ISlidesDetailService
    public final boolean enableMute() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.hubble.ISlidesDetailService
    public final C03A8 getAutoPlayInterceptor() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.hubble.ISlidesDetailService
    public final C03A8 getMuteBGMInterceptor() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.hubble.ISlidesDetailService
    public final boolean getMuteStatus() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.hubble.ISlidesDetailService
    public final void setMuteStatue(boolean z) {
    }
}
