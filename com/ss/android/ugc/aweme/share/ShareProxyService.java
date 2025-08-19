package com.ss.android.ugc.aweme.share;

/* loaded from: classes18.dex */
public class ShareProxyService {
    public static ShareExtService sShareExtService;
    public static ShareService sShareService;

    static {
        tryInit();
    }

    public static ShareExtService extService() {
        return sShareExtService;
    }

    public static ShareService shareService() {
        return sShareService;
    }

    public static void tryInit() {
        if (sShareService == null) {
            sShareService = ShareServiceImpl.LIZIZ();
        }
        if (sShareExtService == null) {
            sShareExtService = ShareExtServiceImpl.LJJIJL();
        }
    }
}
