package com.ss.android.ugc.aweme.innerpush.handler;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.service.sessionlist.IFlowSessionService;
import com.ss.android.ugc.aweme.innerpush.InAppInnerPushChecker;
import com.ss.android.ugc.aweme.innerpush.api.ab.BannerPlatformExp;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.handler.IMCBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.QueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushDisplayQueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class GeneralInnerPushHandler extends IMCBaseInnerPushHandler {
    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public String businessType() {
        return "default_business_type";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
    }

    private final boolean flowDisableShowPush(Activity activity) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IFlowSessionService iFlowSessionService = (IFlowSessionService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IFlowSessionService.class));
        if (iFlowSessionService == null || !iFlowSessionService.disableShowPush(activity)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LegouBizServiceDefault.LJJIJLIJ().shouldShowInnerPush(message);
        if (BannerPlatformExp.INSTANCE.accessedPlatform(message)) {
            return new CheckResult(true, "");
        }
        return super.shouldShowInnerPush(message);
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
            addInnerPushRequest(new InnerPushRequest(businessType, InnerPushPriority.Priority50, bannerConfig, KickInnerPushPolicy.None, message, new ALambdaS573S0200000_48(this, message, 55)));
        }
    }

    public final QueryResult isEnableToDisplayNoticePush(InnerPushMessage innerPushMessage) {
        Object objCreateFailure;
        boolean zFlowDisableShowPush;
        Object obj = "";
        try {
            String extraStr = innerPushMessage.getExtraStr();
            if (extraStr == null) {
                extraStr = "{}";
            }
            objCreateFailure = new JSONObject(extraStr).optString("push_type", "");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.ha.gen37", "isenatdis1notpus", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
            obj = objCreateFailure;
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            zFlowDisableShowPush = flowDisableShowPush(topActivity);
        } else {
            zFlowDisableShowPush = false;
        }
        if (Intrinsics.areEqual(obj, "im") && zFlowDisableShowPush) {
            InnerPushLog2.i(InnerPushModuleTag.GENERAL, "flow, isEnableToDisplayNoticePush return abandon", null);
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "in_flow_page");
        }
        CheckResult checkResultCheckShowNotification = InAppInnerPushChecker.INSTANCE.checkShowNotification();
        if (!BannerPlatformExp.INSTANCE.accessedPlatform(getLastShowMsg()) && !checkResultCheckShowNotification.getPass()) {
            InnerPushLog2.i(InnerPushModuleTag.GENERAL, "other condition, isEnableToDisplayNoticePush return next", null);
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, checkResultCheckShowNotification.getReason());
        }
        InnerPushLog2.i(InnerPushModuleTag.GENERAL, "can show, isEnableToDisplayNoticePush return yes", null);
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
    }

    private final BannerWindowConfig getBannerConfig(BannerInfo bannerInfo, String str) {
        BaseBannerView defaultInnerPushWidget = InnerPushService.createIInnerPushServicebyMonsterPlugin(false).getDefaultInnerPushWidget(this);
        if (defaultInnerPushWidget != null) {
            return new BannerWindowConfig(defaultInnerPushWidget, bannerInfo, str);
        }
        return null;
    }
}
