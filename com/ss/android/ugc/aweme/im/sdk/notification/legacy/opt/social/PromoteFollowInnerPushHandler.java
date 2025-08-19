package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social;

import X.C2245741CoL;
import X.C2245811CoS;
import X.C2246801Cq3;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.ab.BannerPlatformExp;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.handler.IMCBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInnerPushMessage;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class PromoteFollowInnerPushHandler extends IMCBaseInnerPushHandler {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(337));

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public final String businessType() {
        return "promote_follow";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public final void showAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
    }

    public final IInnerPushService getInnerPushService() {
        return (IInnerPushService) this.a.getValue();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public final CheckResult shouldShowInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return new CheckResult(false, "error");
        }
        if (!TextUtils.equals(currentActivity.getLocalClassName(), "socialnotice.view.activity.NotificationDetailActivity") && !TextUtils.equals(currentActivity.getLocalClassName(), "com.ss.android.ugc.aweme.socialnotice.view.activity.NotificationDetailActivity")) {
            if (TextUtils.equals(currentActivity.getLocalClassName(), "socialnotice.fans.FansDetailActivity")) {
                return new CheckResult(false, "fans_detail");
            }
            C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
            if (C2246801Cq3.LJI()) {
                return new CheckResult(false, "anti_addiction");
            }
            return getInnerPushService().checkShowNotification();
        }
        return new CheckResult(false, "notification_detail");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public final void showInnerPush(InnerPushMessage message) {
        BaseBannerView promoteFollowInnerPushWidget;
        Intrinsics.checkNotNullParameter(message, "message");
        String extraStr = message.getExtraStr();
        if (extraStr != null) {
            try {
                if (Intrinsics.areEqual(new JSONObject(extraStr).optString("aggr_notice_type"), "promote_follow")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PromoteFollowInnerPushHandler, 走新模版, templateInfo = ");
                    sb.append(message.getTemplateInfo());
                    CrashlyticsWrapper.log("wyy", StringBuilderCache.release(sb));
                    SocialInnerPushMessage.Companion.getClass();
                    SocialInnerPushMessage socialInnerPushMessageLIZ = C2245741CoL.LIZ(message);
                    SocialNotificationContent.Companion.getClass();
                    SocialNotificationContent socialNotificationContentLIZ = C2245811CoS.LIZ(socialInnerPushMessageLIZ, false);
                    if (socialNotificationContentLIZ != null) {
                        if (BannerPlatformExp.INSTANCE.accessedPlatform(message)) {
                            promoteFollowInnerPushWidget = new PromoteFollowInnerPushWidgetNB(this);
                        } else {
                            promoteFollowInnerPushWidget = new PromoteFollowInnerPushWidget();
                        }
                        BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(promoteFollowInnerPushWidget, socialNotificationContentLIZ, "notice_banner_tag");
                        bannerWindowConfig.setShowDuration(5000);
                        InnerPushRequest innerPushRequest = new InnerPushRequest(bannerWindowConfig.getBannerType(), InnerPushPriority.Priority30, bannerWindowConfig, KickInnerPushPolicy.None, message, new ALambdaS573S0200000_48(this, message, 48));
                        innerPushRequest.setMaxOverTime(120000);
                        innerPushRequest.setAdaptOldPush(true);
                        String strAddInnerPushRequest = addInnerPushRequest(innerPushRequest);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onGetNoticeMessage addBannerRequest ");
                        sb2.append(strAddInnerPushRequest);
                        CrashlyticsWrapper.log("PromoteFollow", StringBuilderCache.release(sb2));
                    }
                    CrashlyticsWrapper.log("PromoteFollow-showInnerPush", "showInnerPush");
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.so.pro244", "isfpro6fol", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }
}
