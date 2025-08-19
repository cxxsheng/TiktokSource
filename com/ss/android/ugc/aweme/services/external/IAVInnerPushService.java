package com.ss.android.ugc.aweme.services.external;

import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "废弃", replaceWith = @ReplaceWith(expression = "可以直接使用com.ss.android.ugc.aweme.innerpush.api.IInnerPushService", imports = {}))
/* loaded from: classes5.dex */
public interface IAVInnerPushService {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    BaseBannerView getAsyncEffectPushWidget();
}
