package com.ss.android.ugc.aweme.awemepaas_adapt.douyin;

import com.ss.android.ugc.aweme.awemepaas_adapt.service.IShortLinkHandlerService;

/* loaded from: classes12.dex */
public final class ShortLinkHandlerServiceImpl implements IShortLinkHandlerService {
    public static volatile ShortLinkHandlerServiceImpl LIZ;

    public static ShortLinkHandlerServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (ShortLinkHandlerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ShortLinkHandlerServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
