package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;

/* loaded from: classes44.dex */
public final class BannerPlatformExp {
    public static final BannerPlatformExp INSTANCE = new BannerPlatformExp();

    public final boolean accessedPlatform(InnerPushMessage innerPushMessage) {
        InnerPushTemplateInfo templateInfo;
        if (innerPushMessage != null && (templateInfo = innerPushMessage.getTemplateInfo()) != null && templateInfo.getGroupTag() != null) {
            return true;
        }
        return false;
    }
}
