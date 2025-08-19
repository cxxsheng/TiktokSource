package com.ss.android.ugc.aweme.socialnotice.innerpush;

import X.C19362310iI;
import X.C194969119o;
import X.C2242961Cjr;
import X.C2245741CoL;
import X.C2245811CoS;
import X.C2245961Coh;
import X.C2319041FjH;
import X.C440180H7t;
import X.InterfaceC1277160jEN;
import X.InterfaceC1866240yYV;
import X.InterfaceC2246511Cpa;
import Y.ACallableS406S0100000_19;
import Y.AConsumerS129S0100000_42;
import Y.AObjectS183S0100000_48;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.handler.IMCBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.notice.NoticeListServiceImpl;
import com.ss.android.ugc.aweme.notice.api.list.NoticeListService;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInteractionInnerPushHandler;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS270S0300000_48;
import kotlin.jvm.internal.ALambdaS321S0300000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class SocialInteractionInnerPushHandler extends IMCBaseInnerPushHandler implements InterfaceC1277160jEN {
    public static final /* synthetic */ int h = 0;
    public SocialNotificationContent c;
    public boolean e;
    public final ArrayList<SocialInnerPushMessage> a = new ArrayList<>();
    public final ArrayList<InnerPushMessage> b = new ArrayList<>();
    public boolean d = true;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(628));
    public boolean g = true;

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public final String businessType() {
        return "social_interaction";
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        this.e = true;
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        this.e = false;
    }

    public final IInnerPushService getInnerPushService() {
        return (IInnerPushService) this.f.getValue();
    }

    public static boolean LIZJ() {
        IIMXRtcProxy xrtcProxy;
        IIMXRtcProxy xrtcProxy2 = IMProxy.get().getImMainProxy().getXrtcProxy();
        if (xrtcProxy2 != null && xrtcProxy2.LJIIJJI() && (xrtcProxy = IMProxy.get().getImMainProxy().getXrtcProxy()) != null && !xrtcProxy.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
        if (this.g) {
            this.g = false;
        } else {
            if (!(!this.b.isEmpty()) || !shouldShowAssembleInnerPush(this.b).getPass()) {
                return;
            }
            showAssembleInnerPush(this.b);
            this.b.clear();
        }
    }

    public SocialInteractionInnerPushHandler() {
        BusinessComponentServiceUtils.getAppStateReporter().LIZJ(this);
        Runnable runnable = new Runnable() { // from class: X.15Bz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SocialInteractionInnerPushHandler socialInteractionInnerPushHandler = this.a;
                socialInteractionInnerPushHandler.getClass();
                try {
                    CommonFeedServiceImpl.LJJJ().LJIJJ().observeForever(new AObjectS183S0100000_48(socialInteractionInnerPushHandler, 77));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.inn.soc19", "obsantadd1sta1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
        if (ThreadUtils.isMainThread()) {
            runnable.run();
        } else {
            Task.call(new ACallableS406S0100000_19(runnable, 51), Task.UI_THREAD_EXECUTOR);
        }
    }

    public static CheckResult LIZLLL(InnerPushMessage innerPushMessage) {
        InterfaceC2246511Cpa experimentService;
        IIMMainProxy imMainProxy;
        InterfaceC1866240yYV publishNoticeProxy;
        if (!C440180H7t.LIZJ()) {
            return new CheckResult(false, "main_process");
        }
        IIMInternalService iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin = IMInternalService.createIIMInternalServicebyMonsterPlugin(false);
        if (iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin != null && (experimentService = iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin.getExperimentService()) != null && experimentService.LJJJ() != null) {
            if (NotificationManager.LIZ().LIZLLL() && IMProxy.get().getExperimentService().LJJJJZ()) {
                SocialInnerPushMessage.Companion.getClass();
                if (Intrinsics.areEqual(C2245741CoL.LIZ(innerPushMessage).getAggrNoticeType(), "publish") && (imMainProxy = IMProxy.get().getImMainProxy()) != null && (publishNoticeProxy = imMainProxy.getPublishNoticeProxy()) != null && !((C2245961Coh) publishNoticeProxy).LIZIZ()) {
                    return new CheckResult(false, "publish_notice_proxy");
                }
                return new CheckResult(true, "");
            }
            return new CheckResult(false, "notice_in_app_push");
        }
        return new CheckResult(false, "notice_in_app_push");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public final CheckResult shouldShowAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        CheckResult checkResultShouldAddToAssembleList = InnerPushService.createIInnerPushServicebyMonsterPlugin(false).shouldAddToAssembleList();
        if (!checkResultShouldAddToAssembleList.getPass()) {
            return checkResultShouldAddToAssembleList;
        }
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        Activity currentActivity = appMonitor.getCurrentActivity();
        if (currentActivity == null) {
            return new CheckResult(false, "error");
        }
        if (IMProxy.get().getInnerPushService().LJJIIZ(currentActivity, IMProxy.get().getExperimentService().LJJZ())) {
            return new CheckResult(false, "live_playing");
        }
        CheckResult checkResultCheckShowNotification = getInnerPushService().checkShowNotification();
        if (!checkResultCheckShowNotification.getPass()) {
            return checkResultCheckShowNotification;
        }
        if (NotificationManager.LIZ().LJJJLL(appMonitor.getCurrentActivity())) {
            return new CheckResult(false, "publish_page");
        }
        if (LIZJ()) {
            return new CheckResult(false, "chat_calling");
        }
        Activity currentActivity2 = appMonitor.getCurrentActivity();
        if (currentActivity2 != null && NotificationManager.LIZ().isInRedPacket(currentActivity2)) {
            return new CheckResult(false, "red_pack");
        }
        if (IMProxy.get().getInnerPushService().LJIILLIIL()) {
            return new CheckResult(false, "shake_a_shake");
        }
        return new CheckResult(true, "");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public final void showInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getExtraStr() != null) {
            try {
                if (Intrinsics.areEqual(new JSONObject(message.getExtraStr()).optString("update_intimate_moment_widget"), ProfileManager.VERSION) && !ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode() && C2319041FjH.LIZIZ.LJIIIIZZ(AppContextManager.INSTANCE.getApplicationContext())) {
                    C2319041FjH.LIZIZ.LJIILLIIL(AppContextManager.INSTANCE.getApplicationContext());
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.inn.soc19", "isuclofri1wid", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        SocialInnerPushMessage.Companion.getClass();
        SocialInnerPushMessage socialInnerPushMessageLIZ = C2245741CoL.LIZ(message);
        SocialNotificationContent.Companion.getClass();
        SocialNotificationContent socialNotificationContentLIZ = C2245811CoS.LIZ(socialInnerPushMessageLIZ, false);
        if (socialNotificationContentLIZ != null) {
            String innerCoverImageUrl = socialNotificationContentLIZ.getInnerCoverImageUrl();
            if (innerCoverImageUrl == null) {
                innerCoverImageUrl = "";
            }
            if (StringExtKt.isNotNullOrEmpty(innerCoverImageUrl)) {
                CrashlyticsWrapper.log(4, "SocialInteraction", "start prefetch cover");
                final ALambdaS321S0300000_48 aLambdaS321S0300000_48 = new ALambdaS321S0300000_48(this, socialNotificationContentLIZ, message, 17);
                final ALambdaS321S0300000_48 aLambdaS321S0300000_482 = new ALambdaS321S0300000_48(this, socialNotificationContentLIZ, message, 18);
                ImageRequest imageRequestLJIIIZ = IMProxy.get().getInnerPushService().LJIIIZ(innerCoverImageUrl);
                if (imageRequestLJIIIZ == null) {
                    CrashlyticsWrapper.log(4, "SocialInteraction", "prefetch cover canceled");
                    aLambdaS321S0300000_482.invoke();
                } else {
                    Fresco.getImagePipeline().prefetchToBitmapCache(imageRequestLJIIIZ, null).subscribe(new BaseDataSubscriber<Void>() { // from class: X.0z4Z
                        @Override // com.facebook.datasource.BaseDataSubscriber
                        public final void onNewResultImpl(DataSource<Void> dataSource) {
                            CrashlyticsWrapper.log(4, "SocialInteraction", "prefetch cover succeeded");
                            aLambdaS321S0300000_48.invoke();
                        }

                        @Override // com.facebook.datasource.BaseDataSubscriber
                        public final void onFailureImpl(DataSource<Void> dataSource) {
                            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                            CrashlyticsWrapper.log(4, "SocialInteraction", "prefetch cover failed");
                            aLambdaS321S0300000_482.invoke();
                        }
                    }, UiThreadImmediateExecutorService.getInstance());
                }
            } else {
                LJ(socialNotificationContentLIZ, message);
            }
        }
        CrashlyticsWrapper.log("SocialInteraction-showInnerPush", "showDefaultInnerPush");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public final CheckResult shouldShowInnerPush(InnerPushMessage message) {
        InterfaceC1866240yYV publishNoticeProxy;
        Intrinsics.checkNotNullParameter(message, "message");
        CheckResult checkResultLIZLLL = LIZLLL(message);
        if (!checkResultLIZLLL.getPass()) {
            CrashlyticsWrapper.log(4, "SocialInteraction", "shouldAddToTempList false");
            return checkResultLIZLLL;
        }
        SocialInnerPushMessage.Companion.getClass();
        SocialInnerPushMessage socialInnerPushMessageLIZ = C2245741CoL.LIZ(message);
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        Activity currentActivity = appMonitor.getCurrentActivity();
        if (currentActivity == null) {
            return new CheckResult(false, "error");
        }
        if (IMProxy.get().getInnerPushService().LJJIIZ(currentActivity, IMProxy.get().getExperimentService().LJJZ())) {
            CrashlyticsWrapper.log(4, "SocialInteraction", "isLivePlaying true");
            return new CheckResult(false, "live_playing");
        }
        if (IMProxy.get().getInnerPushService().LJIILIIL()) {
            CrashlyticsWrapper.log(4, "SocialInteraction", "enableAggregate true");
            return new CheckResult(false, "anti_addiction");
        }
        if (IMProxy.get().getInnerPushService().LJIILLIIL()) {
            CrashlyticsWrapper.log(4, "SocialInteraction", "isShakeAShakePushShowing true");
            return new CheckResult(false, "shake_a_shake");
        }
        if (IMProxy.get().getInnerPushService().LJIJJ()) {
            CrashlyticsWrapper.log(4, "SocialInteraction", "isPictureChanging true");
            return new CheckResult(false, "change_picture");
        }
        if (IMProxy.get().getInnerPushService().LJIILJJIL()) {
            return new CheckResult(false, "red_pack");
        }
        if (Intrinsics.areEqual(socialInnerPushMessageLIZ.getAggrNoticeType(), "normal_notice_type") && socialInnerPushMessageLIZ.getExtInteractivePushType() == InteractivePushType.TYPE_VISITOR_AUTHORIZATION.getType() && C194969119o.LIZIZ.LJ(appMonitor.getCurrentActivity())) {
            return new CheckResult(false, "in_visitor_list");
        }
        if (Intrinsics.areEqual(socialInnerPushMessageLIZ.getAggrNoticeType(), "normal_notice_type") && socialInnerPushMessageLIZ.getExtInteractivePushType() == InteractivePushType.TYPE_MATE_APPLY_NOTICE.getType() && C19362310iI.LIZIZ.LJIJJLI(appMonitor.getCurrentActivity())) {
            return new CheckResult(false, "mate_manage_page_activity");
        }
        InnerPushMessage message2 = socialInnerPushMessageLIZ.getMessage();
        String openUrl = null;
        if (message2 != null) {
            openUrl = message2.getOpenUrl();
        }
        Uri uri = Uri.parse(openUrl);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check uri = ");
        sb.append(uri);
        CrashlyticsWrapper.log("SocialInteraction", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(socialInnerPushMessageLIZ.getAggrNoticeType(), "publish")) {
            IIMMainProxy imMainProxy = IMProxy.get().getImMainProxy();
            if (imMainProxy != null && (publishNoticeProxy = imMainProxy.getPublishNoticeProxy()) != null && !((C2245961Coh) publishNoticeProxy).LIZIZ()) {
                CrashlyticsWrapper.log("SocialInteraction", "canShowInnerPublicNotification false");
                return new CheckResult(false, "publish_notice_proxy");
            }
            if (FamiliarTabService.INSTANCE.baseService().LLIIL(currentActivity)) {
                CrashlyticsWrapper.log("SocialInteraction", "under familiarTab");
                return new CheckResult(false, "in_familiar_tab");
            }
        } else if (!TextUtils.equals(currentActivity.getLocalClassName(), "socialnotice.view.activity.NotificationDetailActivity") && !TextUtils.equals(currentActivity.getLocalClassName(), "com.ss.android.ugc.aweme.socialnotice.view.activity.NotificationDetailActivity")) {
            CheckResult checkResultCheckShowNotification = getInnerPushService().checkShowNotification();
            if (!checkResultCheckShowNotification.getPass()) {
                return checkResultCheckShowNotification;
            }
            if (TextUtils.equals(currentActivity.getLocalClassName(), "socialnotice.fans.FansDetailActivity")) {
                return new CheckResult(false, "fans_detail");
            }
        } else {
            return new CheckResult(false, "notification_detail");
        }
        if (NotificationManager.LIZ().LJJJLL(appMonitor.getCurrentActivity())) {
            return new CheckResult(false, "publish_page");
        }
        if (LIZJ()) {
            return new CheckResult(false, "chat_calling");
        }
        Activity currentActivity2 = appMonitor.getCurrentActivity();
        if (currentActivity2 != null && NotificationManager.LIZ().isInRedPacket(currentActivity2)) {
            return new CheckResult(false, "red_pack");
        }
        return new CheckResult(true, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x035f  */
    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showAssembleInnerPush(java.util.List<com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage> r68) {
        /*
            Method dump skipped, instructions count: 1019
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInteractionInnerPushHandler.showAssembleInnerPush(java.util.List):void");
    }

    public final void LJ(SocialNotificationContent socialNotificationContent, InnerPushMessage innerPushMessage) {
        NoticeListService noticeListServiceLIZ;
        if (socialNotificationContent.getNoticeId() != 0 && !socialNotificationContent.isAssemble() && C2242961Cjr.LIZJ(socialNotificationContent)) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(NoticeListService.class, false);
            if (serviceFromMap != null) {
                noticeListServiceLIZ = (NoticeListService) serviceFromMap;
            } else {
                noticeListServiceLIZ = NoticeListServiceImpl.LIZ();
            }
            noticeListServiceLIZ.getNoticeObserver(socialNotificationContent.getNoticeId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS270S0300000_48(this, socialNotificationContent, innerPushMessage, 22), 100), new AConsumerS129S0100000_42((Function1) new ALambdaS270S0300000_48(this, socialNotificationContent, innerPushMessage, 23), 100));
        } else {
            LIZ(socialNotificationContent, innerPushMessage, null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notice push noticeId = ");
        sb.append(socialNotificationContent.getNoticeId());
        sb.append(", checkExperiment = ");
        sb.append(C2242961Cjr.LIZJ(socialNotificationContent));
        CrashlyticsWrapper.log(4, "SocialInteraction", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void receiveInnerPush(com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage r11, boolean r12) {
        /*
            r10 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            X.1CoL r0 = com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInnerPushMessage.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInnerPushMessage r3 = X.C2245741CoL.LIZ(r11)
            com.ss.android.ugc.aweme.experiment.AppLogOptAB r0 = com.ss.android.ugc.aweme.experiment.AppLogOptAB.LIZJ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.experiment.AppLogOptAB.LJI()
            if (r0 != 0) goto L4c
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r2 = r3.getAggrNoticeType()
            if (r2 == 0) goto L2b
            int r0 = r2.hashCode()
            switch(r0) {
                case -2026635240: goto L7c;
                case -1268958287: goto L87;
                case -914629680: goto L92;
                case -250286814: goto L9b;
                case 3083301: goto La4;
                case 91156633: goto Lb0;
                case 950345194: goto Lbc;
                case 950398559: goto Lc8;
                default: goto L2b;
            }
        L2b:
            java.lang.String r1 = ""
        L2d:
            java.lang.String r0 = "inner_push_type"
            r4.put(r0, r1)
            com.ss.android.ugc.aweme.innerpush.api.IInnerPushService r0 = X.C2245181CnR.LIZ
            java.lang.String r1 = r3.getNormalMobParams()
            java.lang.String r0 = "inner_push_reach"
            X.C2245181CnR.LIZ(r1, r0, r4)
            java.lang.String r3 = "inner_push_reach"
            java.lang.String r5 = "com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInteractionInnerPushHandler"
            java.lang.String r6 = "com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInteractionInnerPushHandler"
            java.lang.String r7 = "logNoticeMessageArrive"
            java.lang.String r8 = "(Lcom/ss/android/ugc/aweme/socialnotice/innerpush/SocialInnerPushMessage;Z)V"
            java.lang.String r9 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r3, r4, r5, r6, r7, r8, r9)
        L4c:
            if (r12 != 0) goto L7b
            com.ss.android.ugc.aweme.innerpush.api.model.CheckResult r0 = r10.shouldShowInnerPush(r11)
            boolean r0 = r0.getPass()
            if (r0 != 0) goto L7b
            com.ss.android.ugc.aweme.innerpush.api.model.CheckResult r0 = LIZLLL(r11)
            boolean r0 = r0.getPass()
            if (r0 == 0) goto L7b
            java.lang.String r1 = "SocialInteraction"
            java.lang.String r0 = "onReceiveInnerPush shouldAddToTempList"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0)
            com.ss.android.ugc.aweme.innerpush.api.IInnerPushService r0 = r10.getInnerPushService()
            com.ss.android.ugc.aweme.innerpush.api.callback.InnerPushMessageStateCallback r1 = r0.getMessageStateCallback()
            com.ss.android.ugc.aweme.innerpush.api.callback.InnerPushMessageStateCallback$State r0 = com.ss.android.ugc.aweme.innerpush.api.callback.InnerPushMessageStateCallback.State.ASSEMBLED
            r1.onChange(r11, r0)
            java.util.ArrayList<com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage> r0 = r10.b
            r0.add(r11)
        L7b:
            return
        L7c:
            java.lang.String r0 = "followback"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L2b
            java.lang.String r1 = "follow_back"
            goto L2d
        L87:
            java.lang.String r0 = "follow"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L2b
            java.lang.String r1 = "pure_follow"
            goto L2d
        L92:
            java.lang.String r1 = "digg_mention"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L2d
            goto L2b
        L9b:
            java.lang.String r1 = "digg_recommend"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L2d
            goto L2b
        La4:
            java.lang.String r0 = "digg"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L2b
            java.lang.String r1 = "like"
            goto L2d
        Lb0:
            java.lang.String r0 = "new_year_red_packet"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L2b
            java.lang.String r1 = "sf_redpacket"
            goto L2d
        Lbc:
            java.lang.String r0 = "mention"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L2b
            java.lang.String r1 = "at"
            goto L2d
        Lc8:
            java.lang.String r1 = "comment"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L2d
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInteractionInnerPushHandler.receiveInnerPush(com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage, boolean):void");
    }

    public final void LIZ(SocialNotificationContent socialNotificationContent, InnerPushMessage innerPushMessage, BaseNotice baseNotice) {
        BannerWindowConfig bannerWindowConfigLIZIZ = LIZIZ(socialNotificationContent, baseNotice, this, innerPushMessage);
        InnerPushRequest innerPushRequest = new InnerPushRequest(bannerWindowConfigLIZIZ.getBannerType(), InnerPushPriority.Priority50, bannerWindowConfigLIZIZ, KickInnerPushPolicy.ReplaceOwn, innerPushMessage, new ALambdaS573S0200000_48(this, innerPushMessage, 86));
        innerPushRequest.setMaxOverTime(120000);
        innerPushRequest.setAdaptOldPush(true);
        String strAddInnerPushRequest = addInnerPushRequest(innerPushRequest);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGetNoticeMessage addBannerRequest ");
        sb.append(strAddInnerPushRequest);
        CrashlyticsWrapper.log(4, "SocialInteraction", StringBuilderCache.release(sb));
    }

    public static BannerWindowConfig LIZIZ(BannerInfo bannerInfo, BaseNotice baseNotice, AbsBaseInnerPushHandler absBaseInnerPushHandler, InnerPushMessage innerPushMessage) {
        InnerPushTemplateInfo templateInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialInteractionInnerPushHandler, 走互动新模版平台化UI, templateInfo = ");
        if (innerPushMessage != null) {
            templateInfo = innerPushMessage.getTemplateInfo();
        } else {
            templateInfo = null;
        }
        sb.append(templateInfo);
        CrashlyticsWrapper.log("SocialInteraction", StringBuilderCache.release(sb));
        BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(new SocialInnerPushWidgetNB(baseNotice, absBaseInnerPushHandler), bannerInfo, "notice_banner_tag");
        bannerWindowConfig.setShowDuration(5000);
        return bannerWindowConfig;
    }
}
