package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.microgame;

/* loaded from: classes12.dex */
public final class DouyinMicroGameService implements IMicroGameService {
    public static volatile DouyinMicroGameService LIZIZ;

    public static DouyinMicroGameService LIZ() {
        if (LIZIZ == null) {
            synchronized (DouyinMicroGameService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new DouyinMicroGameService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.microgame.IMicroGameService
    public final void getScene() {
    }
}
