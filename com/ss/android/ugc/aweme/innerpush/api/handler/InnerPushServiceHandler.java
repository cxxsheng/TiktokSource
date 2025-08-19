package com.ss.android.ugc.aweme.innerpush.api.handler;

import android.content.Context;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseNormativeBanner;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushServiceHandler {
    public static final InnerPushServiceHandler INSTANCE = new InnerPushServiceHandler();
    public static final IInnerPushService innerPushService = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);

    public final void reportBannerClickedToCenter(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        innerPushService.reportBannerClickedToCenter(id);
    }

    public final void logInnerPushEvent(InnerPushMobParams innerPushParams, InnerPushMessage innerPushMessage) {
        Intrinsics.checkNotNullParameter(innerPushParams, "innerPushParams");
        innerPushService.logInnerPush(innerPushParams, innerPushMessage);
    }

    public final BaseNormativeBanner buildNormativeBanner(Context context, String bannerStyle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bannerStyle, "bannerStyle");
        return innerPushService.buildNotmativeBanner(context, bannerStyle);
    }
}
