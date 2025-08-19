package com.ss.android.ugc.aweme.favorites;

import com.ss.android.ugc.aweme.feed.service.IExposeCollectService;

/* loaded from: classes12.dex */
public final class ExposeCollectServiceImp implements IExposeCollectService {
    public static volatile ExposeCollectServiceImp LIZ;

    public static ExposeCollectServiceImp LIZ() {
        if (LIZ == null) {
            synchronized (ExposeCollectServiceImp.class) {
                if (LIZ == null) {
                    LIZ = new ExposeCollectServiceImp();
                }
            }
        }
        return LIZ;
    }
}
