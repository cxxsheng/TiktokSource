package com.ss.android.ugc.aweme.services.social.push;

import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushConfig;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class AIGCDraftInnerPushHandler extends AbsBaseInnerPushHandler {
    public final BannerInfo bannerInfo;
    public final BaseBannerView bannerView;
    public final Lazy pushService$delegate;

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public String businessType() {
        return "aigc_draft_inner_push";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void receiveInnerPush(InnerPushMessage message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public final BannerInfo getBannerInfo() {
        return this.bannerInfo;
    }

    public final BaseBannerView getBannerView() {
        return this.bannerView;
    }

    public AIGCDraftInnerPushHandler() {
        this(null, null);
    }

    private final IInnerPushService getPushService() {
        return (IInnerPushService) this.pushService$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        return new CheckResult(true, "");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Iterator<T> it = messages.iterator();
        while (it.hasNext()) {
            showInnerPush((InnerPushMessage) it.next());
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showInnerPush(InnerPushMessage message) {
        BaseBannerView baseBannerView;
        Intrinsics.checkNotNullParameter(message, "message");
        BannerInfo bannerInfo = this.bannerInfo;
        if (bannerInfo == null || (baseBannerView = this.bannerView) == null) {
            return;
        }
        getPushService().showLocalInnerPush(new InnerPushConfig(bannerInfo, baseBannerView, businessType(), InnerPushPriority.Priority50, 5000, true, KickInnerPushPolicy.None, false, true, false, 180000, 30, 0, AFLambdaS346S0000000_48.get$arr$(359)), this);
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcStickerService().getAigcStickerMobService().LJI("show");
    }

    public AIGCDraftInnerPushHandler(BannerInfo bannerInfo, BaseBannerView baseBannerView) {
        this.bannerInfo = bannerInfo;
        this.bannerView = baseBannerView;
        this.pushService$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS323S0000000_25.get$arr$(442));
    }
}
