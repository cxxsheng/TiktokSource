package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live;

import X.C0ZP4;
import X.C0ZP5;
import X.C0ZP6;
import X.C2246761Cpz;
import X.C904400ZTf;
import X.C904430ZTi;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.platform.LivePlatformNotificationWidget;
import com.ss.android.ugc.aweme.im.service.model.LivePushExtraMessage;
import com.ss.android.ugc.aweme.innerpush.api.ab.BannerPlatformExp;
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
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.List;
import kotlin.jvm.internal.ALambdaS105S1300000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public final class LiveInnerPushHandler extends IMCBaseInnerPushHandler {
    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public String businessType() {
        return "live";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showAssembleInnerPush(List<InnerPushMessage> messageList) {
        Intrinsics.checkNotNullParameter(messageList, "messageList");
    }

    public final void addInnerPushRequestWrapper(InnerPushRequest innerPushRequest) {
        addInnerPushRequest(innerPushRequest);
    }

    public final QueryResult isEnableToDisplayLivePush(InnerPushMessage innerPushMessage) {
        CheckResult checkResultShouldShowInnerPush = shouldShowInnerPush(innerPushMessage);
        if (checkResultShouldShowInnerPush.getPass()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, checkResultShouldShowInnerPush.getReason());
    }

    private final InnerPushContent buildInAppLivePushData(InnerPushMessage innerPushMessage) {
        if (innerPushMessage != null) {
            return new InnerPushContent(innerPushMessage.getTitle(), innerPushMessage.getText(), innerPushMessage.getImageUrl(), innerPushMessage.getOpenUrl(), innerPushMessage.getBusinessType(), false, innerPushMessage.getExtraStr(), "inapp_live_push", null, innerPushMessage);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showInnerPush(InnerPushMessage message) {
        BaseBannerView liveNotificationWidget;
        String extraStr;
        Intrinsics.checkNotNullParameter(message, "message");
        String businessType = message.getBusinessType();
        if (businessType == null) {
            businessType = businessType();
        }
        InnerPushContent innerPushContentBuildInAppLivePushData = buildInAppLivePushData(message);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            Gson gson = GsonHelper.get();
            if (innerPushContentBuildInAppLivePushData != null) {
                extraStr = innerPushContentBuildInAppLivePushData.getExtraStr();
            } else {
                extraStr = null;
            }
            objectRef.element = gson.fromJson(extraStr, LivePushExtraMessage.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.l.liv292", "sinnpus", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (BannerPlatformExp.INSTANCE.accessedPlatform(message)) {
            liveNotificationWidget = new LivePlatformNotificationWidget(this);
        } else {
            liveNotificationWidget = new LiveNotificationWidget();
        }
        InnerPushRequest innerPushRequest = new InnerPushRequest(businessType, InnerPushPriority.Priority40, new BannerWindowConfig(liveNotificationWidget, innerPushContentBuildInAppLivePushData, businessType), KickInnerPushPolicy.None, message, new ALambdaS105S1300000_48(this, (LiveInnerPushHandler) message, (InnerPushMessage) objectRef, (Ref.ObjectRef<LivePushExtraMessage>) businessType, (String) 4));
        LivePushExtraMessage livePushExtraMessage = (LivePushExtraMessage) objectRef.element;
        if (livePushExtraMessage != null && livePushExtraMessage.getIsPaidLive() == 0) {
            innerPushRequest.setMaxRetryCount(1);
        }
        addInnerPushRequestWithPrefetch(innerPushContentBuildInAppLivePushData, innerPushRequest, (LivePushExtraMessage) objectRef.element);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.android.ugc.aweme.innerpush.api.model.CheckResult shouldShowInnerPush(com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage r13) {
        /*
            r12 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent r0 = r12.buildInAppLivePushData(r13)
            r5 = 0
            com.google.gson.Gson r2 = com.bytedance.android.live.GsonHelper.get()     // Catch: java.lang.Exception -> L21
            if (r0 == 0) goto L1d
            java.lang.String r1 = r0.getExtraStr()     // Catch: java.lang.Exception -> L21
        L14:
            java.lang.Class<com.ss.android.ugc.aweme.im.service.model.LivePushExtraMessage> r0 = com.ss.android.ugc.aweme.im.service.model.LivePushExtraMessage.class
            java.lang.Object r0 = r2.fromJson(r1, r0)     // Catch: java.lang.Exception -> L21
            com.ss.android.ugc.aweme.im.service.model.LivePushExtraMessage r0 = (com.ss.android.ugc.aweme.im.service.model.LivePushExtraMessage) r0     // Catch: java.lang.Exception -> L21
            goto L1f
        L1d:
            r1 = r5
            goto L14
        L1f:
            r5 = r0
            goto L2d
        L21:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.no.leg.op.l.liv292"
            java.lang.String r2 = "shosinnpus"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L2d:
            r4 = 1
            r3 = 0
            if (r5 == 0) goto L99
            int r0 = r5.getIsPaidLive()
            if (r0 != 0) goto L99
            r0 = 1
        L38:
            java.lang.String r2 = "live_rule"
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.innerpush.api.model.CheckResult r3 = new com.ss.android.ugc.aweme.innerpush.api.model.CheckResult
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABLiveInnerPushAvoidRulesExp.LIZ()
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper r0 = com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper.LIZ
            r0.getClass()
            boolean r4 = com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper.LIZIZ(r13, r4)
        L4d:
            r3.<init>(r4, r2)
            return r3
        L51:
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper r0 = com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.im.service.INotificationManager r0 = com.ss.android.ugc.aweme.im.NotificationManager.LIZ()
            boolean r0 = r0.LJFF()
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            boolean r0 = r0.isLiveAvailable()
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r0 = r0.isTeenModeON()
            if (r0 != 0) goto L94
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper.LJ()
            if (r0 == 0) goto L4d
            r1 = 1
            r0 = 0
            java.lang.String r5 = "livesdk_inner_push_frequence_control"
            java.util.Map r6 = com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper.LIZLLL(r13)
            java.lang.String r7 = "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper"
            java.lang.String r8 = "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper"
            java.lang.String r9 = "satisfyHardCondition"
            java.lang.String r10 = "(ZLcom/ss/android/ugc/aweme/innerpush/api/model/InnerPushMessage;)Z"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            if (r0 != 0) goto L94
            if (r1 != 0) goto L97
            goto L4d
        L94:
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper.LJI(r13)
        L97:
            r4 = 0
            goto L4d
        L99:
            r0 = 0
            goto L38
        L9b:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABLiveInnerPushAvoidRulesExp.LIZ()
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.innerpush.api.model.CheckResult r1 = new com.ss.android.ugc.aweme.innerpush.api.model.CheckResult
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper r0 = com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper.LIZIZ(r13, r3)
            r1.<init>(r0, r2)
        Laf:
            return r1
        Lb0:
            com.ss.android.ugc.aweme.innerpush.api.model.CheckResult r1 = super.shouldShowInnerPush(r13)
            boolean r0 = r1.getPass()
            if (r0 != 0) goto Laf
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper r0 = com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper.LJI(r13)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHandler.shouldShowInnerPush(com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage):com.ss.android.ugc.aweme.innerpush.api.model.CheckResult");
    }

    private final void addInnerPushRequestWithPrefetch(InnerPushContent innerPushContent, InnerPushRequest innerPushRequest, LivePushExtraMessage livePushExtraMessage) {
        String str;
        String avatarUrl;
        Room roomLIZIZ = C2246761Cpz.LIZIZ(livePushExtraMessage);
        boolean zLIZJ = C2246761Cpz.LIZJ(roomLIZIZ, livePushExtraMessage);
        boolean zLIZ = C904430ZTi.LIZ();
        if (zLIZ) {
            ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
            if (innerPushContent != null) {
                avatarUrl = innerPushContent.getAvatarUrl();
            } else {
                avatarUrl = null;
            }
            imFrescoUtils.getClass();
            ImFrescoUtils.LJFF(avatarUrl, "LiveInnerPushHandler");
        }
        if (zLIZJ && zLIZ) {
            if (ABManager.getInstance().getIntValue(true, "live_inner_push_preview_opt", 31744, 0) == 1) {
                str = "ld";
            } else {
                str = "";
            }
            C0ZP5 c0zp5 = C0ZP4.LIZ;
            LiveOuterService.LLLLLLIL().LJLLILLLL().LIZIZ(roomLIZIZ, new C904400ZTf(C0ZP6.LIZ("avatar_view"), str), new ALambdaS520S0200000_48(this, innerPushRequest, 62));
            return;
        }
        addInnerPushRequest(innerPushRequest);
    }
}
