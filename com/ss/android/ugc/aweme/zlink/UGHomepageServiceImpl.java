package com.ss.android.ugc.aweme.zlink;

import com.ss.android.ugc.aweme.service.UGHomepageService;

/* loaded from: classes21.dex */
public final class UGHomepageServiceImpl implements UGHomepageService {
    public static volatile UGHomepageServiceImpl LIZ;

    public static UGHomepageServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (UGHomepageServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new UGHomepageServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.UGHomepageService
    public final ZlinkInitRequest getZlinkInitRequest() {
        return new ZlinkInitRequest();
    }
}
