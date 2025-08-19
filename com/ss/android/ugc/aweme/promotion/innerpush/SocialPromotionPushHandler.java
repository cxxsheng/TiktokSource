package com.ss.android.ugc.aweme.promotion.innerpush;

import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushIgnoreCheckSituations;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SocialPromotionPushHandler extends AbsBaseInnerPushHandler {
    public final Lazy innerPushService$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(540));

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public String businessType() {
        return "social_promotion_common";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
    }

    private final IInnerPushService getInnerPushService() {
        return (IInnerPushService) this.innerPushService$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return super.shouldShowInnerPush(message).or(getInnerPushService().shouldAddToAssembleList(InnerPushIgnoreCheckSituations.MESSAGE));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        InnerPushContent innerPushContent = new InnerPushContent(message.getTitle(), message.getText(), message.getImageUrl(), message.getOpenUrl(), message.getBusinessType(), false, message.getExtraStr(), message.getPushType(), null, message);
        String businessType = message.getBusinessType();
        if (businessType == null) {
            businessType = businessType();
        }
        BannerWindowConfig bannerConfig = getBannerConfig(innerPushContent, businessType);
        if (bannerConfig != null) {
            InnerPushRequest innerPushRequest = new InnerPushRequest(businessType, InnerPushPriority.Priority60, bannerConfig, KickInnerPushPolicy.None, message, AFLambdaS346S0000000_48.get$arr$(541));
            innerPushRequest.setForceUseDialogWindow(true);
            InnerPushService.createIInnerPushServicebyMonsterPlugin(false).addInnerPushRequest(innerPushRequest, this);
        }
    }

    private final BannerWindowConfig getBannerConfig(BannerInfo bannerInfo, String str) {
        BaseBannerView defaultInnerPushWidget = InnerPushService.createIInnerPushServicebyMonsterPlugin(false).getDefaultInnerPushWidget(this);
        if (defaultInnerPushWidget != null) {
            return new BannerWindowConfig(defaultInnerPushWidget, bannerInfo, str);
        }
        return null;
    }
}
