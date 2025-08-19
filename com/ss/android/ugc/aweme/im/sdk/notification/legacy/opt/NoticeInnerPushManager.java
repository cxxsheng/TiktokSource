package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt;

import X.C1355370lGW;
import X.C1724860usT;
import X.C1754270vdu;
import X.C1864130yV6;
import X.C1865790yXm;
import X.C2245831CoU;
import X.C2245861CoX;
import X.C580930Mjg;
import X.InterfaceC1854380yFN;
import X.InterfaceC2247141Cqb;
import X.RunnableC2245931Coe;
import Y.ACallableS434S0100000_48;
import android.os.SystemClock;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.model.NoticePushResponse;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidgetNB;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContentBuilder;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.NoticeInnerPushManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.QRCodeSocialInnerPushWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.QRCodeSocialInnerPushWidgetNB;
import com.ss.android.ugc.aweme.im.sdk.notification.performance.InAppPushMetricsCollect;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.utils.NoticePushApi;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.model.NoticePushMessage;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.QueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushDisplayQueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.socialnotice.innerpush.InteractivePushType;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class NoticeInnerPushManager implements InterfaceC2247141Cqb, IInnerPushHandler {
    public static final NoticeInnerPushManager INSTANCE;
    public static boolean firstBuildNoticeAssemble;
    public static final IInnerPushService innerPushService;
    public static boolean isBackGround;
    public static NotificationContent mAssembleNoticeContent;
    public static final ArrayList<NoticePushMessage> mNoticeAssembleMessageList;
    public static final boolean useNewWidget;

    @Override // X.InterfaceC2247141Cqb
    public void onAppEnterBackGround() {
        isBackGround = true;
    }

    @Override // X.InterfaceC2247141Cqb
    public void onMainActivityResumed() {
    }

    public final void stopTask() {
        stopNoticeTask();
    }

    private final void stopNoticeTask() {
        Task.call(new Callable() { // from class: X.1CoY
            @Override // java.util.concurrent.Callable
            public final Object call() {
                NoticeInnerPushManager.innerPushService.removeInnerPushByType("notice_banner_tag");
                NoticeInnerPushManager.mNoticeAssembleMessageList.clear();
                NoticeInnerPushManager.mAssembleNoticeContent = null;
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public final boolean isNotificationMessageQueueEmpty() {
        return mNoticeAssembleMessageList.isEmpty();
    }

    public final void checkAssembleNotification() {
        C1754270vdu.LIZ().getProxy().registerIMPushCallback(false, AFLambdaS300S0000000_4.get$arr$(607));
    }

    public final QueryResult isEnableToAssembleNoticePush() {
        CheckResult checkResultLIZ = C2245831CoU.LIZ();
        if (checkResultLIZ.getPass()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, checkResultLIZ.getReason());
    }

    public final void observeAntiAddictionState() {
        PlatformAbility.LIZIZ.getCommonFeed().LJIJI(AFLambdaS407S0000000_48.get$arr$(79));
    }

    @Override // X.InterfaceC2247141Cqb
    public void onAppEnterForeground() {
        if (UIUtils.isInUIThread()) {
            onEnterForeground();
        } else {
            Task.call(new Callable() { // from class: X.1Coc
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    NoticeInnerPushManager.INSTANCE.onEnterForeground();
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    public final void onEnterForeground() {
        isBackGround = false;
        if (!C1865790yXm.LJI() && (!mNoticeAssembleMessageList.isEmpty())) {
            checkAssembleNotification();
        }
    }

    static {
        NoticeInnerPushManager noticeInnerPushManager = new NoticeInnerPushManager();
        INSTANCE = noticeInnerPushManager;
        mNoticeAssembleMessageList = new ArrayList<>();
        IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
        innerPushService = iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin;
        useNewWidget = iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.useNormativeBanner();
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null) {
            proxy.registerAppStateCallback(noticeInnerPushManager);
        }
        C1355370lGW c1355370lGW = InAppPushMetricsCollect.LIZIZ;
        C1355370lGW.LIZJ(c1355370lGW, "duration_module_load");
        c1355370lGW.LIZ(SystemClock.uptimeMillis(), "duration_request_wait");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delay inapp_push for ");
        sb.append(15000L);
        sb.append(' ');
        CrashlyticsWrapper.log(3, "im", StringBuilderCache.release(sb));
        Task.delay(15000L).continueWith((Continuation<Void, TContinuationResult>) new Continuation() { // from class: X.1CoZ
            @Override // bolts.Continuation
            public final Object then(Task task) {
                NoticeInnerPushManager.INSTANCE.fetchPushUnReadMessage(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.NoticeInnerPushManager$2$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                });
                return Unit.INSTANCE;
            }
        }, ImThreadManager.LIZ());
        try {
            RunnableC2245931Coe runnableC2245931Coe = RunnableC2245931Coe.a;
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                runnableC2245931Coe.run();
            } else {
                C580930Mjg.LIZIZ(runnableC2245931Coe);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.NoticeInnerPushManager", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        firstBuildNoticeAssemble = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0251  */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r23v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.bytedance.im.core.model.Message] */
    /* JADX WARN: Type inference failed for: r26v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r27v0, types: [com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent] */
    /* JADX WARN: Type inference failed for: r28v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r29v0, types: [com.ss.android.ugc.aweme.base.model.UrlModel] */
    /* JADX WARN: Type inference failed for: r37v0, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r38v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r49v0, types: [com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent$NoticeUserAction] */
    /* JADX WARN: Type inference failed for: r54v0, types: [X.1Com] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void buildNoticeAssembleNotificationContent() {
        /*
            Method dump skipped, instructions count: 1078
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.NoticeInnerPushManager.buildNoticeAssembleNotificationContent():void");
    }

    public final void showAggregatedNotification(boolean z) {
        showAssembleNotification(this);
    }

    public final void showInnerPushRequest(InnerPushRequest innerPushRequest) {
        innerPushService.addInnerPushRequest(innerPushRequest, this);
    }

    private final void buildFetchNoticeData(List<NoticePushMessage> list) {
        if (list != null) {
            Task.call(new ACallableS434S0100000_48(list, 11), Task.UI_THREAD_EXECUTOR);
        }
    }

    private final boolean isCanShowQRCodeFollowInnerPush(NoticePushMessage noticePushMessage) {
        Boolean fromQRCode;
        if (!PlatformAbility.LIZIZ.getRelation().LJIILJJIL() || (fromQRCode = noticePushMessage.getFromQRCode()) == null || !fromQRCode.booleanValue()) {
            return false;
        }
        return true;
    }

    public final QueryResult isEnableToDisplayNoticePush(NoticePushMessage noticePushMessage) {
        if (C2245831CoU.LIZIZ(noticePushMessage)) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "unknown");
    }

    private final void showNoticePush(NoticePushMessage noticePushMessage) {
        if (!C2245831CoU.LJ(noticePushMessage)) {
            return;
        }
        if (C2245831CoU.LIZIZ(noticePushMessage)) {
            if (isCanShowQRCodeFollowInnerPush(noticePushMessage)) {
                showQRCodeFollowInnerPush(noticePushMessage, this);
                CrashlyticsWrapper.log("InnerNoticePushManager-showNoticePush", "showQRCodeFollowInnerPush");
                return;
            } else {
                showDefaultInnerPush(noticePushMessage);
                CrashlyticsWrapper.log("InnerNoticePushManager-showNoticePush", "showDefaultInnerPush");
                return;
            }
        }
        mNoticeAssembleMessageList.add(noticePushMessage);
    }

    public final void onGetNoticeMessage(NoticePushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        logNoticeMessageArrive(message, false);
        message.setSource("ws");
        if (isBackGround) {
            if (C2245831CoU.LJ(message)) {
                IMLog.i("InnerNoticePushManager", "onGetNoticeMessage shouldAddToNoticeAssembleList ");
                mNoticeAssembleMessageList.add(message);
                return;
            }
            return;
        }
        IMLog.i("InnerNoticePushManager", "onGetNoticeMessage showNoticePush");
        showNoticePush(message);
    }

    public final void fetchPushUnReadMessage(IBDNetworkTagContextProvider iBDNetworkTagContextProvider) {
        if (!IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getExperimentService().LJJJJZ() || ComplianceServiceProvider.teenModeService().isTeenModeON() || !PlatformAbility.LIZIZ.getAccount().isLogin()) {
            return;
        }
        C1355370lGW c1355370lGW = InAppPushMetricsCollect.LIZIZ;
        C1355370lGW.LIZJ(c1355370lGW, "duration_request_wait");
        c1355370lGW.LIZ(SystemClock.uptimeMillis(), "duration_request");
        NoticePushApi noticePushApi = C1864130yV6.LIZ;
        C1864130yV6.LIZ.fetchNoticePush((String) BDNetworkTagManager.getInstance().buildBDNetworkTag(iBDNetworkTagContextProvider).second).continueWith(new Continuation() { // from class: X.1Coa
            @Override // bolts.Continuation
            public final Object then(Task task) {
                NoticeInnerPushManager noticeInnerPushManager = NoticeInnerPushManager.INSTANCE;
                Intrinsics.checkNotNull(task);
                noticeInnerPushManager.onFetchNoticeData(task);
                return Unit.INSTANCE;
            }
        });
    }

    public final void onFetchNoticeData(Task<NoticePushResponse> task) {
        List<NoticePushMessage> data;
        C1355370lGW c1355370lGW = InAppPushMetricsCollect.LIZIZ;
        C1355370lGW.LIZJ(c1355370lGW, "duration_request");
        if (!task.isCompleted()) {
            IMLog.e("InnerNoticePushManager", "task meet error!");
            return;
        }
        Exception error = task.getError();
        if (error != null) {
            InAppPushMetricsCollect.LIZIZ(error);
        }
        NoticePushResponse result = task.getResult();
        Integer numValueOf = null;
        if (result != null) {
            data = result.getData();
        } else {
            data = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchPushUnReadMessage getMessage size:");
        if (data != null) {
            numValueOf = Integer.valueOf(data.size());
        }
        sb.append(numValueOf);
        IMLog.i("InnerNoticePushManager", StringBuilderCache.release(sb));
        if (data != null && data.size() == 0) {
            return;
        }
        INSTANCE.buildFetchNoticeData(data);
        c1355370lGW.LIZ(SystemClock.uptimeMillis(), "duration_notice_delay");
        Task.delay(5000L).continueWith((Continuation<Void, TContinuationResult>) new Continuation() { // from class: X.1Cob
            @Override // bolts.Continuation
            public final Object then(Task task2) {
                NoticeInnerPushManager.INSTANCE.checkAssembleNotification();
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public final void showAssembleNotification(IInnerPushHandler handler) {
        BaseBannerView imPushNotificationWidget;
        if (C2245831CoU.LIZ().getPass()) {
            buildNoticeAssembleNotificationContent();
            NotificationContent notificationContent = mAssembleNoticeContent;
            if (notificationContent != null) {
                boolean z = useNewWidget;
                Intrinsics.checkNotNullParameter(handler, "handler");
                if (z) {
                    imPushNotificationWidget = new ImPushNotificationWidgetNB(handler);
                } else {
                    imPushNotificationWidget = new ImPushNotificationWidget();
                }
                BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(imPushNotificationWidget, notificationContent, "notice_banner_tag");
                bannerWindowConfig.setShowDuration(5000);
                InnerPushRequest innerPushRequest = new InnerPushRequest(bannerWindowConfig.getBannerType(), InnerPushPriority.Priority50, bannerWindowConfig, KickInnerPushPolicy.ReplaceOwn, null, AFLambdaS346S0000000_48.get$arr$(324));
                innerPushRequest.setMaxOverTime(120000);
                innerPushRequest.setAdaptOldPush(true);
                innerPushService.addInnerPushRequest(innerPushRequest, INSTANCE);
            }
            mAssembleNoticeContent = null;
        }
    }

    private final void showDefaultInnerPush(NoticePushMessage noticePushMessage) {
        BaseBannerView imPushNotificationWidget;
        NotificationContentBuilder.LIZLLL.getValue().getClass();
        NotificationContent notificationContentLIZ = C2245861CoX.LIZ(noticePushMessage, false, false);
        if (notificationContentLIZ != null) {
            boolean z = useNewWidget;
            NoticeInnerPushManager handler = INSTANCE;
            Intrinsics.checkNotNullParameter(handler, "handler");
            if (z) {
                imPushNotificationWidget = new ImPushNotificationWidgetNB(handler);
            } else {
                imPushNotificationWidget = new ImPushNotificationWidget();
            }
            BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(imPushNotificationWidget, notificationContentLIZ, "notice_banner_tag");
            bannerWindowConfig.setShowDuration(5000);
            final InnerPushRequest innerPushRequest = new InnerPushRequest(bannerWindowConfig.getBannerType(), InnerPushPriority.Priority50, bannerWindowConfig, KickInnerPushPolicy.ReplaceOwn, null, new ALambdaS879S0100000_48(noticePushMessage, 302));
            innerPushRequest.setMaxOverTime(120000);
            innerPushRequest.setAdaptOldPush(true);
            if (notificationContentLIZ.getType() == 6 && StringUtilKt.isNotNullOrEmpty(notificationContentLIZ.getFromSecUid())) {
                String fromSecUid = notificationContentLIZ.getFromSecUid();
                if (fromSecUid != null) {
                    UserActiveStatusManager.LJII(UserActiveFetchScene.PUSH_PULL, SetsKt__SetsKt.mutableSetOf(C1724860usT.LIZIZ(fromSecUid)), new InterfaceC1854380yFN() { // from class: X.1Cod
                        @Override // X.InterfaceC1854380yFN
                        public final void ML(Throwable th) {
                            NoticeInnerPushManager.INSTANCE.showInnerPushRequest(innerPushRequest);
                        }

                        @Override // X.InterfaceC1854380yFN
                        public final void bF(C1733480v6N fetchedResult) {
                            Intrinsics.checkNotNullParameter(fetchedResult, "fetchedResult");
                            NoticeInnerPushManager.INSTANCE.showInnerPushRequest(innerPushRequest);
                        }
                    }, false);
                    return;
                }
                return;
            }
            handler.showInnerPushRequest(innerPushRequest);
        }
    }

    private final void showQRCodeFollowInnerPush(NoticePushMessage noticePushMessage, IInnerPushHandler handler) {
        BaseBannerView qRCodeSocialInnerPushWidget;
        NotificationContentBuilder.LIZLLL.getValue().getClass();
        NotificationContent notificationContentLIZ = C2245861CoX.LIZ(noticePushMessage, false, false);
        if (notificationContentLIZ != null) {
            int type = notificationContentLIZ.getType();
            String title = notificationContentLIZ.getTitle();
            String userName = notificationContentLIZ.getUserName();
            String secondTitle = notificationContentLIZ.getSecondTitle();
            CharSequence description = notificationContentLIZ.getDescription();
            CharSequence firstDescription = notificationContentLIZ.getFirstDescription();
            String avatarUrl = notificationContentLIZ.getAvatarUrl();
            String schema = notificationContentLIZ.getSchema();
            String pushType = notificationContentLIZ.getPushType();
            SocialNotificationContent socialNotificationContent = new SocialNotificationContent(null, null, null, null, null, null, type, null, avatarUrl, userName, title, null, null, secondTitle, description, firstDescription, schema, notificationContentLIZ.isAssemble(), null, pushType, "", 0, notificationContentLIZ.getFromUserId(), notificationContentLIZ.getAId(), notificationContentLIZ.getCommentId(), notificationContentLIZ.getParentCommentId(), notificationContentLIZ.getCommentLevel(), notificationContentLIZ.getFromSecUid(), null, null, null, false, null, null, null, 0, "click_inner_push", InteractivePushType.TYPE_DEFAULT.getType(), null, null, null, 0L, null, null, null);
            boolean z = useNewWidget;
            Intrinsics.checkNotNullParameter(handler, "handler");
            if (z) {
                qRCodeSocialInnerPushWidget = new QRCodeSocialInnerPushWidgetNB(handler);
            } else {
                qRCodeSocialInnerPushWidget = new QRCodeSocialInnerPushWidget();
            }
            BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(qRCodeSocialInnerPushWidget, socialNotificationContent, "notice_banner_tag");
            bannerWindowConfig.setShowDuration(5000);
            InnerPushRequest innerPushRequest = new InnerPushRequest(bannerWindowConfig.getBannerType(), InnerPushPriority.Priority70, bannerWindowConfig, KickInnerPushPolicy.KickLowPriorityPush, null, new ALambdaS879S0100000_48(noticePushMessage, 303));
            innerPushRequest.setMaxOverTime(180000);
            innerPushRequest.setAdaptOldPush(true);
            innerPushService.addInnerPushRequest(innerPushRequest, INSTANCE);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logNoticeMessageArrive(com.ss.android.ugc.aweme.im.service.model.NoticePushMessage r16, boolean r17) {
        /*
            r15 = this;
            com.ss.android.ugc.aweme.experiment.AppLogOptAB r0 = com.ss.android.ugc.aweme.experiment.AppLogOptAB.LIZJ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.experiment.AppLogOptAB.LJI()
            if (r0 == 0) goto Lc
            return
        Lc:
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            java.lang.String r8 = "7"
            java.lang.String r7 = "4"
            java.lang.String r6 = "3"
            java.lang.String r5 = "2"
            java.lang.String r4 = "1"
            r3 = 55
            if (r17 == 0) goto L72
            java.lang.String r1 = r16.getInAppPushType()
            if (r1 == 0) goto L2e
            int r0 = r1.hashCode()
            if (r0 == r3) goto L69
            switch(r0) {
                case 49: goto L45;
                case 50: goto L4e;
                case 51: goto L57;
                case 52: goto L60;
                default: goto L2e;
            }
        L2e:
            java.lang.String r1 = ""
        L30:
            java.lang.String r0 = "inner_push_type"
            r9.put(r0, r1)
            java.lang.String r8 = "inner_push_reach"
            java.lang.String r10 = "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.NoticeInnerPushManager"
            java.lang.String r11 = "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.NoticeInnerPushManager"
            java.lang.String r12 = "logNoticeMessageArrive"
            java.lang.String r13 = "(Lcom/ss/android/ugc/aweme/im/service/model/NoticePushMessage;Z)V"
            java.lang.String r14 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r8, r9, r10, r11, r12, r13, r14)
            return
        L45:
            boolean r0 = r1.equals(r4)
            if (r0 == 0) goto L2e
            java.lang.String r1 = "follow_aggregate"
            goto L30
        L4e:
            boolean r0 = r1.equals(r5)
            if (r0 == 0) goto L2e
            java.lang.String r1 = "comment_aggregate"
            goto L30
        L57:
            boolean r0 = r1.equals(r6)
            if (r0 == 0) goto L2e
            java.lang.String r1 = "like_aggregate"
            goto L30
        L60:
            boolean r0 = r1.equals(r7)
            if (r0 == 0) goto L2e
            java.lang.String r1 = "at_aggregate"
            goto L30
        L69:
            boolean r0 = r1.equals(r8)
            if (r0 == 0) goto L2e
            java.lang.String r1 = "pure_follow_aggregate"
            goto L30
        L72:
            java.lang.String r2 = r16.getInAppPushType()
            if (r2 == 0) goto L2e
            int r1 = r2.hashCode()
            if (r1 == r3) goto Lb6
            r0 = 57
            if (r1 == r0) goto Laa
            switch(r1) {
                case 49: goto L86;
                case 50: goto L8f;
                case 51: goto L98;
                case 52: goto La1;
                default: goto L85;
            }
        L85:
            goto L2e
        L86:
            boolean r0 = r2.equals(r4)
            if (r0 == 0) goto L2e
            java.lang.String r1 = "follow_back"
            goto L30
        L8f:
            boolean r0 = r2.equals(r5)
            if (r0 == 0) goto L2e
            java.lang.String r1 = "comment"
            goto L30
        L98:
            boolean r0 = r2.equals(r6)
            if (r0 == 0) goto L2e
            java.lang.String r1 = "like"
            goto L30
        La1:
            boolean r0 = r2.equals(r7)
            if (r0 == 0) goto L2e
            java.lang.String r1 = "at"
            goto L30
        Laa:
            java.lang.String r0 = "9"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L2e
            java.lang.String r1 = "repost"
            goto L30
        Lb6:
            boolean r0 = r2.equals(r8)
            if (r0 == 0) goto L2e
            java.lang.String r1 = "pure_follow"
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.NoticeInnerPushManager.logNoticeMessageArrive(com.ss.android.ugc.aweme.im.service.model.NoticePushMessage, boolean):void");
    }
}
