package com.ss.android.ugc.aweme.innerpush;

import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.services.external.IAVInnerPushService;
import com.ss.android.ugc.aweme.shortvideo.sticker.AsyncEffectInnerPushWidget;

/* loaded from: classes19.dex */
public final class AVInnerPushServiceImpl implements IAVInnerPushService {
    @Override // com.ss.android.ugc.aweme.services.external.IAVInnerPushService
    public BaseBannerView getAsyncEffectPushWidget() {
        return new AsyncEffectInnerPushWidget();
    }
}
