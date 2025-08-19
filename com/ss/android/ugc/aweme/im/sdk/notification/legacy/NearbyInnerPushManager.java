package com.ss.android.ugc.aweme.im.sdk.notification.legacy;

import X.C2245831CoU;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.NoticePushMessage;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.QueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushDisplayQueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "不再被使用，后续由业务方下线")
/* loaded from: classes44.dex */
public final class NearbyInnerPushManager implements IInnerPushHandler {
    public static final NearbyInnerPushManager INSTANCE = new NearbyInnerPushManager();
    public static final Lazy innerPushService$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(299));

    private final IInnerPushService getInnerPushService() {
        return (IInnerPushService) innerPushService$delegate.getValue();
    }

    private final BannerWindowConfig getPushBannerConfig(BannerInfo bannerInfo) {
        return new BannerWindowConfig(new NearbyUgcActivityBannerView(), bannerInfo, "nearby_life_service_banner_id");
    }

    public final QueryResult isEnableToDisplayNoticePush(NoticePushMessage noticePushMessage) {
        if (C2245831CoU.LIZIZ(noticePushMessage)) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "unknown");
    }

    @JvmStatic
    public static final void onGetLifeServiceActNoticeMessage(NoticePushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        NearbyInnerPushManager nearbyInnerPushManager = INSTANCE;
        NearbyUgcActInfo.Companion.getClass();
        BannerWindowConfig pushBannerConfig = nearbyInnerPushManager.getPushBannerConfig(new NearbyUgcActInfo(message.getTitle(), message.getContent(), message.getImageUrl(), message.getOpenUrl()));
        String strAddInnerPushRequest = nearbyInnerPushManager.getInnerPushService().addInnerPushRequest(new InnerPushRequest(pushBannerConfig.getBannerType(), InnerPushPriority.PriorityMin, pushBannerConfig, KickInnerPushPolicy.None, null, new ALambdaS879S0100000_48(message, 287)), nearbyInnerPushManager);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGetNoticeMessage addBannerRequest ");
        sb.append(strAddInnerPushRequest);
        StringBuilderCache.release(sb);
    }
}
