package com.ss.android.ugc.aweme.im.sdk.service;

import com.ss.android.ugc.aweme.im.service.service.IIMExternalStreakService;

/* loaded from: classes12.dex */
public final class ImStreakExternalServiceImpl implements IIMExternalStreakService {
    public static final ImStreakExternalServiceImpl LIZ = new ImStreakExternalServiceImpl();
    public static volatile ImStreakExternalServiceImpl LIZIZ;

    public static ImStreakExternalServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (ImStreakExternalServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ImStreakExternalServiceImpl();
                }
            }
        }
        return LIZIZ;
    }
}
