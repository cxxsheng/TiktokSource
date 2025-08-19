package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.Map;

/* loaded from: classes44.dex */
public final class IMGameShareInviteContentKt {
    public static final boolean checkDownloadStatus(IMGameShareInviteContent iMGameShareInviteContent) {
        String str;
        if (iMGameShareInviteContent.getPackageName() == null || !iMGameShareInviteContent.getShouldCheckAppExists()) {
            return false;
        }
        Map<String, String> extra = iMGameShareInviteContent.getExtra();
        if (extra != null) {
            str = extra.get("download_title_hint");
        } else {
            str = null;
        }
        if (!IMExtensionsKt.isNonNullOrEmpty(str)) {
            return false;
        }
        return true;
    }
}
