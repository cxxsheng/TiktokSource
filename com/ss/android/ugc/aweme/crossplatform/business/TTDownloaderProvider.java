package com.ss.android.ugc.aweme.crossplatform.business;

/* loaded from: classes12.dex */
public class TTDownloaderProvider implements ITTDownloaderProvider {
    public static volatile TTDownloaderProvider LIZ;

    public static TTDownloaderProvider LIZ() {
        if (LIZ == null) {
            synchronized (TTDownloaderProvider.class) {
                if (LIZ == null) {
                    LIZ = new TTDownloaderProvider();
                }
            }
        }
        return LIZ;
    }
}
