package com.ss.android.ugc.aweme.decoupling.service;

import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.AwemeModelAdaptService;

/* loaded from: classes12.dex */
public final class AwemeModelAdaptServiceImpl implements AwemeModelAdaptService {
    public static volatile AwemeModelAdaptServiceImpl LIZ;

    public static AwemeModelAdaptServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (AwemeModelAdaptServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AwemeModelAdaptServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.utils.AwemeModelAdaptService
    public final Aweme getAwemeById(String str) {
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null) {
            return iAwemeServiceLJIJI.getAwemeById(str);
        }
        return null;
    }
}
