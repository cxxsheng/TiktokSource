package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether;

import X.C1723450uqC;
import X.C1731290v2q;
import X.C1745320vPT;
import X.C1745560vPr;
import X.C1745570vPs;
import X.C1754270vdu;
import X.C1865790yXm;
import X.C2246011Com;
import X.C2246341CpJ;
import X.C2246391CpO;
import X.C2246801Cq3;
import X.C2246811Cq4;
import X.InterfaceC2247141Cqb;
import Y.ACListenerS46S0200000_34;
import Y.ACallableS12S2100000_48;
import Y.ACallableS35S0201000_48;
import Y.AComparatorS97S0000000_48;
import android.app.Activity;
import android.net.Uri;
import android.os.SystemClock;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.AppLogOptAB;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushTimeOptTimeIntervalSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.PushCheckerScene;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.ImPushCheckStage;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeBannerNB;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMRefactorOpt;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ProcessUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.AFLambdaS462S0000000_48;
import kotlin.jvm.internal.ALambdaS144S0101000_48;
import kotlin.jvm.internal.ALambdaS17S0101100_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class STFinishNoticeHelper extends LocalBaseInnerPushHandler implements InterfaceC2247141Cqb {
    public static final STFinishNoticeHelper a;
    public static final CopyOnWriteArrayList<C2246341CpJ> b;
    public static boolean c;
    public static final boolean d;
    public static final IInnerPushService e;

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String businessType() {
        return "ST_FINISH";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcGroup() {
        return "special_approval_requirements";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcType() {
        return "mango";
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterBackGround() {
        c = true;
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onMainActivityResumed() {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final long templateID() {
        return 24855L;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String templateTag() {
        return "ST_FINISH";
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterForeground() {
        if (UIUtils.isInUIThread()) {
            c = false;
            if (!C1865790yXm.LJI() && (!b.isEmpty())) {
                LJIIIIZZ(0L, false, true);
                return;
            }
            return;
        }
        Task.call(new Callable() { // from class: X.1Cp9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                STFinishNoticeHelper.a.getClass();
                STFinishNoticeHelper.c = false;
                if (!C1865790yXm.LJI() && (!STFinishNoticeHelper.b.isEmpty())) {
                    STFinishNoticeHelper.LJIIIIZZ(0L, false, true);
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    static {
        STFinishNoticeHelper sTFinishNoticeHelper = new STFinishNoticeHelper();
        a = sTFinishNoticeHelper;
        C1754270vdu.LIZ().getProxy().registerAppStateCallback(sTFinishNoticeHelper);
        try {
            PlatformAbility.LIZIZ.getCommonFeed().LJIJI(AFLambdaS403S0000000_44.get$arr$(166));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.no.leg.op.sho19.STFinishNoticeHelper", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        EventBusWrapper.register(a);
        b = new CopyOnWriteArrayList<>();
        d = true;
        e = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public static void LJIIL() {
        Message message;
        int i;
        IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
        IMLog2.LJIIJ(iMModuleTag, "STFinishNoticeHelper_showAggregatedNotification", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        CopyOnWriteArrayList<C2246341CpJ> copyOnWriteArrayList = b;
        if (copyOnWriteArrayList.size() > 0) {
            message = copyOnWriteArrayList.get(0).a;
        } else {
            message = null;
        }
        CheckResult checkResultLIZIZ = c2246801Cq3.LIZIZ(message);
        if (!copyOnWriteArrayList.isEmpty()) {
            i = 1;
            IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(e, copyOnWriteArrayList.get(0).a, "stage_pre_request", System.currentTimeMillis() - jCurrentTimeMillis, checkResultLIZIZ, null, 16, null);
        } else {
            i = 1;
        }
        if (checkResultLIZIZ.getPass()) {
            IMLog2.LJIIJ(iMModuleTag, "showAggregatedNotification start", null);
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList(copyOnWriteArrayList);
            if (arrayList.size() > i) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS97S0000000_48(0));
            }
            C2246341CpJ c2246341CpJ = (C2246341CpJ) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList);
            if (c2246341CpJ != null) {
                LJIILJJIL(c2246341CpJ.a);
            }
            copyOnWriteArrayList.clear();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImLog_Push show aggregated notification failed for: ");
        sb.append(checkResultLIZIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public static void LJIILIIL() {
        Message message;
        IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
        IMLog2.LJIIJ(iMModuleTag, "STFinishNoticeHelper_showAggregatedNotificationV2", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        CopyOnWriteArrayList<C2246341CpJ> copyOnWriteArrayList = b;
        if (copyOnWriteArrayList.size() > 0) {
            message = copyOnWriteArrayList.get(0).a;
        } else {
            message = null;
        }
        ImPushCheckStage imPushCheckStage = ImPushCheckStage.EVADE_BEFORE_CACHE_SHOW;
        PushCheckerScene pushCheckerScene = PushCheckerScene.ST_NOTICE;
        CheckResult checkResultLIZ = C2246811Cq4.LIZ(message, new C2246391CpO(imPushCheckStage, pushCheckerScene, false, 4));
        if (!copyOnWriteArrayList.isEmpty()) {
            IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(e, copyOnWriteArrayList.get(0).a, "stage_pre_request", System.currentTimeMillis() - jCurrentTimeMillis, checkResultLIZ, null, 16, null);
        }
        if (checkResultLIZ.getPass()) {
            IMLog2.LJIIJ(iMModuleTag, "STFinishNoticeHelper_showAggregatedNotificationV2 start", null);
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList(copyOnWriteArrayList);
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS97S0000000_48(1));
            }
            C2246341CpJ c2246341CpJ = (C2246341CpJ) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList);
            if (c2246341CpJ != null) {
                C2246811Cq4.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(c2246341CpJ.a), new C2246391CpO(ImPushCheckStage.FILTER_BEFORE_CACHE_SHOW, pushCheckerScene, false, 4), AFLambdaS462S0000000_48.get$arr$(5));
            }
            copyOnWriteArrayList.clear();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("STFinishNoticeHelper_showAggregatedNotificationV2 show aggregated failed for: ");
        sb.append(checkResultLIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    @JvmStatic
    public static final void LJIILJJIL(final Message message) {
        String schema;
        try {
            final Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
            SystemContent systemContent = (SystemContent) CommonExtKt.LJJJZ(message, SystemContent.class, true);
            if (systemContent != null) {
                schema = systemContent.getSchema();
            } else {
                schema = null;
            }
            String queryParameter = Uri.parse(schema).getQueryParameter("message_id");
            if (conversationLJII == null) {
                IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receiveAIShootTogetherCompleteNotice, conversation=");
                sb.append(conversationLJII);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return;
            }
            if (queryParameter != null && queryParameter.length() != 0) {
                C1745320vPT.LIZ().LJFF(Long.parseLong(queryParameter), conversationLJII, new IRequestListener<Message>() { // from class: X.0Lp2
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("receiveAIShootTogetherCompleteNotice, error=");
                        sb2.append(iMError);
                        IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Message message2) {
                        final Message message3 = message2;
                        if (message3 != null) {
                            if (message3.getMsgType() == 141 || message3.getMsgType() == 153) {
                                final Conversation conversation = conversationLJII;
                                final Message message4 = message;
                                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1CoI
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Long lValueOf;
                                        Conversation conversationLJII2;
                                        STFinishNoticeHelper sTFinishNoticeHelper = STFinishNoticeHelper.a;
                                        String conversationId = conversation.getConversationId();
                                        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                                        Message message5 = message3;
                                        Intrinsics.checkNotNull(message5);
                                        Message message6 = message4;
                                        sTFinishNoticeHelper.getClass();
                                        IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("STFinishNoticeTag tryShowSTFinishNotice() called, conversationId = ");
                                        sb2.append(conversationId);
                                        sb2.append(", targetMsgId = ");
                                        if (message5 != null) {
                                            lValueOf = Long.valueOf(message5.getMsgId());
                                        } else {
                                            lValueOf = null;
                                        }
                                        sb2.append(lValueOf);
                                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                                        Activity activityLJ = C1740710vI2.LJ();
                                        if (activityLJ != null && !activityLJ.isFinishing() && (conversationLJII2 = C1723450uqC.LIZ().LJII(conversationId)) != null) {
                                            InnerPushPriority innerPushPriority = InnerPushPriority.Priority70;
                                            BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(new STFinishNoticeBannerNB(sTFinishNoticeHelper), new STFinishNoticeBannerNB.STFinishNoticeBannerInfo(conversationId, new ACListenerS46S0200000_34(conversationLJII2, message5, 17), "去查看", message6), "ST_FINISH");
                                            bannerWindowConfig.setShowDuration((int) TimeUnit.SECONDS.toMillis(5L));
                                            sTFinishNoticeHelper.addInnerPushRequest(new InnerPushRequest("ST_FINISH", innerPushPriority, bannerWindowConfig, KickInnerPushPolicy.ReplaceOwn, null, AFLambdaS346S0000000_48.get$arr$(334)));
                                            IMLog2.LJIIJ(iMModuleTag2, "STFinishNoticeTag tryShowSTFinishNotice() finish", null);
                                        }
                                    }
                                });
                            }
                        }
                    }
                });
                return;
            }
            IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("receiveAIShootTogetherCompleteNotice, msg = ");
            sb2.append(message);
            sb2.append(", shootTogetherMsgId=");
            sb2.append(queryParameter);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.no.leg.op.sho19.STFinishNoticeHelper", "tryShowSTFinishNotice", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZJ(IMModuleTag.SHOOT_TOGETHER, e2.toString());
        }
    }

    public static void LJIIIIZZ(final long j, final boolean z, final boolean z2) {
        IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkAssembleNotification start, isColdStart=");
        sb.append(z);
        sb.append(", isFromAppStart=");
        sb.append(z2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1754270vdu.LIZ().getProxy().registerIMPushCallback(z, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeHelper$checkAssembleNotification$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "STFinishNoticeHelper$checkAssembleNotification$1_invoke_handler");
                if (InnerPushIMRefactorOpt.INSTANCE.enable()) {
                    transmitHandler.postDelayed(new Runnable(z2, z) { // from class: X.18JH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            STFinishNoticeHelper.a.getClass();
                            STFinishNoticeHelper.LJIILIIL();
                        }
                    }, j);
                } else {
                    transmitHandler.postDelayed(new Runnable(z2, z) { // from class: X.18JI
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            STFinishNoticeHelper.a.getClass();
                            STFinishNoticeHelper.LJIIL();
                        }
                    }, j);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIIZ(Message message, String str, String str2) {
        if (message != null) {
            IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(e, message, "arrive", 0L, null, null, 24, null);
        }
        AppLogOptAB.LIZJ.getClass();
        if (AppLogOptAB.LJI()) {
            return;
        }
        ImTask.callInBackground("ImInnerPushManager_logMsgReach", new ACallableS12S2100000_48(message, str, str2, 2));
    }

    public static void LJIIJJI(final List listOrigin, final int i, ReceiveMsgExtra extra) {
        Intrinsics.checkNotNullParameter(listOrigin, "listOrigin");
        Intrinsics.checkNotNullParameter(extra, "extra");
        AhaUtil.Companion.getClass();
        if (UIUtils.isInUIThread()) {
            ImTask.callInBackground("ImInnerPushManager_onGetNewMsg", new ACallableS35S0201000_48(listOrigin, i, extra, 1));
        } else {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C2246811Cq4.LIZJ(listOrigin, new C2246391CpO(ImPushCheckStage.FILTER_INITIAL, PushCheckerScene.ST_NOTICE, false, 4), new Function2<List<? extends Message>, CheckResult, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeHelper$onGetFinishMessageV2$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends Message> list, CheckResult checkResult) {
                    boolean z;
                    boolean z2;
                    long jCurrentTimeMillis2;
                    List<? extends Message> list2 = list;
                    CheckResult checkResult2 = checkResult;
                    Intrinsics.checkNotNullParameter(list2, "list");
                    Intrinsics.checkNotNullParameter(checkResult2, "checkResult");
                    int i2 = i;
                    boolean z3 = true;
                    boolean z4 = false;
                    if (i2 == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != 3 && !z) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (list2.isEmpty()) {
                        if (!z2 && !STFinishNoticeHelper.c && (!listOrigin.isEmpty())) {
                            IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(STFinishNoticeHelper.e, listOrigin.get(0), "stage_pre_request", System.currentTimeMillis() - jCurrentTimeMillis, checkResult2, null, 16, null);
                        }
                        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "can not show push: filter need hide messages", null);
                    } else if (i != 3 && !z) {
                        if (STFinishNoticeHelper.c) {
                            STFinishNoticeHelper sTFinishNoticeHelper = STFinishNoticeHelper.a;
                            Message message = list2.get(0);
                            sTFinishNoticeHelper.getClass();
                            STFinishNoticeHelper.LJIIIZ(message, "aggregation", "message_fetch_type_push");
                            Iterator<? extends Message> it = list2.iterator();
                            while (it.hasNext()) {
                                STFinishNoticeHelper.b.add(new C2246341CpJ(it.next(), i));
                            }
                        } else if (list2.size() == 1) {
                            Message message2 = list2.get(0);
                            STFinishNoticeHelper.a.getClass();
                            STFinishNoticeHelper.LJIIIZ(message2, null, "message_fetch_type_push");
                            C1745560vPr c1745560vPrLIZ = C1745570vPs.LIZ(message2, null, null, new C2246011Com(i, SystemClock.elapsedRealtime()), i, 6);
                            long j = jCurrentTimeMillis;
                            Message message3 = c1745560vPrLIZ.LIZ;
                            ImPushCheckStage imPushCheckStage = ImPushCheckStage.EVADE_BEFORE_CACHE;
                            PushCheckerScene pushCheckerScene = PushCheckerScene.ST_NOTICE;
                            if (c1745560vPrLIZ.LIZIZ != null) {
                                z4 = true;
                            }
                            CheckResult checkResultLIZ = C2246811Cq4.LIZ(message3, new C2246391CpO(imPushCheckStage, pushCheckerScene, z4));
                            if (checkResultLIZ.getPass()) {
                                IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(STFinishNoticeHelper.e, c1745560vPrLIZ.LIZ, "stage_pre_request", System.currentTimeMillis() - j, new CheckResult(true, ""), null, 16, null);
                                STFinishNoticeHelper.LJIILJJIL(c1745560vPrLIZ.LIZ);
                            } else {
                                IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManagerNew_tryShowImPush failed", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, checkResultLIZ.getReason())));
                                IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(STFinishNoticeHelper.e, c1745560vPrLIZ.LIZ, "stage_pre_request", System.currentTimeMillis() - j, checkResultLIZ, null, 16, null);
                                STFinishNoticeHelper.b.add(new C2246341CpJ(c1745560vPrLIZ.LIZ, c1745560vPrLIZ.LJ));
                            }
                        }
                    } else {
                        int size = list2.size();
                        STFinishNoticeHelper sTFinishNoticeHelper2 = STFinishNoticeHelper.a;
                        Message message4 = list2.get(0);
                        sTFinishNoticeHelper2.getClass();
                        STFinishNoticeHelper.LJIIIZ(message4, "aggregation", "message_fetch_type_pull");
                        if (!list2.isEmpty()) {
                            jCurrentTimeMillis2 = list2.get(0).getCreatedAt();
                        } else {
                            jCurrentTimeMillis2 = System.currentTimeMillis();
                        }
                        if (!STFinishNoticeHelper.d || jCurrentTimeMillis2 >= STFinishNoticeHelper.e.FirstFrameFinishTime()) {
                            z3 = false;
                        }
                        Iterator<? extends Message> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            size--;
                            STFinishNoticeHelper.b.add(new C2246341CpJ(it2.next(), i));
                            if (size == 0) {
                                STFinishNoticeHelper sTFinishNoticeHelper3 = STFinishNoticeHelper.a;
                                long jLIZ = ImPushTimeOptTimeIntervalSetting.LIZ();
                                sTFinishNoticeHelper3.getClass();
                                STFinishNoticeHelper.LJIIIIZZ(jLIZ, z3, z3);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LJIIJ(List listOrigin, int i, ReceiveMsgExtra extra) {
        boolean z;
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(listOrigin, "listOrigin");
        Intrinsics.checkNotNullParameter(extra, "extra");
        AhaUtil.Companion.getClass();
        if (UIUtils.isInUIThread()) {
            ImTask.callInBackground("ImInnerPushManager_onGetNewMsg", new ACallableS35S0201000_48(listOrigin, i, extra, 0));
            return;
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (!C2246801Cq3.LJIIZILJ()) {
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "can not show push: for settings", null);
            return;
        }
        ProcessUtil processUtil = ProcessUtil.INSTANCE;
        if (!processUtil.isMainProcess()) {
            IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can not show push: in invalid process, process name ");
            sb.append(processUtil.getCurrentProcessName());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listOrigin) {
            if (!C1731290v2q.LJIIL((Message) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "can not show push: filter need hide messages", null);
            return;
        }
        boolean z2 = true;
        if (i == 4) {
            z = true;
        } else {
            z = false;
        }
        if (i != 3 && !z) {
            if (c) {
                LJIIIZ((Message) arrayList.get(0), "aggregation", "message_fetch_type_push");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Message message = (Message) it.next();
                    C2246801Cq3 c2246801Cq32 = C2246801Cq3.LIZ;
                    C2246801Cq3.LJIL(message, PushCheckerScene.ST_NOTICE, new ALambdaS144S0101000_48(message, i, 0), false);
                }
                return;
            }
            if (arrayList.size() == 1) {
                Message message2 = (Message) arrayList.get(0);
                LJIIIZ(message2, null, "message_fetch_type_push");
                C2246801Cq3.LJJ(message2, new ALambdaS17S0101100_48(message2, i, System.currentTimeMillis(), 0), AFLambdaS346S0000000_48.get$arr$(333), null, PushCheckerScene.ST_NOTICE, 8);
                return;
            }
            return;
        }
        int size = arrayList.size();
        LJIIIZ((Message) arrayList.get(0), "aggregation", "message_fetch_type_pull");
        if (!arrayList.isEmpty()) {
            jCurrentTimeMillis = ((Message) arrayList.get(0)).getCreatedAt();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        if (!d || jCurrentTimeMillis >= e.FirstFrameFinishTime()) {
            z2 = false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Message message3 = (Message) it2.next();
            size--;
            C2246801Cq3 c2246801Cq33 = C2246801Cq3.LIZ;
            C2246801Cq3.LJIL(message3, PushCheckerScene.ST_NOTICE, new ALambdaS144S0101000_48(message3, i, 0), false);
            if (size == 0) {
                LJIIIIZZ(ImPushTimeOptTimeIntervalSetting.LIZ(), z2, z2);
            }
        }
    }
}
