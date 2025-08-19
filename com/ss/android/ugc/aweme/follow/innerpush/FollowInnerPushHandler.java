package com.ss.android.ugc.aweme.follow.innerpush;

import X.C1149880fv5;
import X.C142P;
import X.C1D5G;
import X.C2124408Dv;
import X.C2246791Cq2;
import X.C2397141Ilx;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.ab.BannerPlatformExp;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.handler.IMCBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FollowInnerPushHandler extends IMCBaseInnerPushHandler {
    public static final C2246791Cq2 Companion = new Object() { // from class: X.1Cq2
    };

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public String businessType() {
        return "following_post";
    }

    private final CheckResult canShowPush() {
        if (C2397141Ilx.LIZIZ.LJIIL()) {
            return new CheckResult(false, "in_follow_tab");
        }
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        String strYE = null;
        if (mPFHomeTabBubbleAbility != null) {
            strYE = mPFHomeTabBubbleAbility.yE();
        }
        if (TextUtils.equals(strYE, "homepage_follow")) {
            return new CheckResult(false, "bubble_home_follow");
        }
        return new CheckResult(true, "");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (BannerPlatformExp.INSTANCE.accessedPlatform(message)) {
            return canShowPush();
        }
        return canShowPush().and(super.shouldShowInnerPush(message));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        InnerPushMessage innerPushMessage = (InnerPushMessage) CollectionsKt___CollectionsKt.lastOrNull((List) messages);
        if (innerPushMessage != null) {
            showInnerPush(innerPushMessage);
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showInnerPush(InnerPushMessage message) {
        FollowInnerPushContent followInnerPushContent;
        Intrinsics.checkNotNullParameter(message, "message");
        FollowInnerPushContent.Companion.getClass();
        try {
            Object objFromJson = GsonUtil.fromJson(message.getExtraStr(), (Class<Object>) FollowInnerPushContent.class);
            FollowInnerPushContent followInnerPushContent2 = (FollowInnerPushContent) objFromJson;
            Intrinsics.checkNotNull(followInnerPushContent2);
            C1149880fv5.LIZ(message, followInnerPushContent2);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "apply(...)");
            followInnerPushContent = (FollowInnerPushContent) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.inn.fol70", "ccon2", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("FollowInnerPushHandler", "showInnerPush error " + e);
            followInnerPushContent = new FollowInnerPushContent();
            C1149880fv5.LIZ(message, followInnerPushContent);
        }
        String businessType = message.getBusinessType();
        if (businessType == null) {
            businessType = businessType();
        }
        addInnerPushRequest(new InnerPushRequest(businessType, InnerPushPriority.Priority30, getBannerConfig(followInnerPushContent, businessType, message), KickInnerPushPolicy.None, message, AFLambdaS346S0000000_48.get$arr$(180)));
        C142P.LJ.storeLong(C2124408Dv.LIZ("key_last_follow_inner_push_time"), System.currentTimeMillis());
    }

    private final BannerWindowConfig getBannerConfig(BannerInfo bannerInfo, String str, InnerPushMessage innerPushMessage) {
        BaseBannerView followInnerPushWidget;
        if (BannerPlatformExp.INSTANCE.accessedPlatform(innerPushMessage)) {
            followInnerPushWidget = new FollowInnerPushWidgetNB(this);
        } else {
            followInnerPushWidget = new FollowInnerPushWidget();
        }
        return new BannerWindowConfig(followInnerPushWidget, bannerInfo, str);
    }
}
