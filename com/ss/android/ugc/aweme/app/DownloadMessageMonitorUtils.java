package com.ss.android.ugc.aweme.app;

import X.C14CB;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes38.dex */
public final class DownloadMessageMonitorUtils {

    public enum ForbidType {
        PRIVATE,
        AUDITING,
        SDCARD,
        AWEME,
        NETWORK,
        DOWNLOAD_URL,
        SUFFIX_LOGO_DOWNLOAD_URL,
        PLAY_URL,
        PREVENT_DOWNLOAD,
        UI_ALIKE_WATERMARK_DOWNLOAD_URL,
        SUFFIX_SCREEN_DOWNLOAD_URL
    }

    public static final void LIZ(ForbidType forbidType, Aweme aweme) {
        StringBuilder sb = new StringBuilder("ForbidDownload:ForbidType:");
        sb.append(forbidType);
        if (aweme != null) {
            sb.append(",aweme_id");
            sb.append(aweme.getAid());
        }
        C14CB.LIZ("aweme_movie_download_error_message", "download", sb.toString(), "");
    }
}
