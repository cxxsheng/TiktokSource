package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt;

import X.C0FEA;
import X.C0FF8;
import X.C1355370lGW;
import X.C1705330uMy;
import X.C1712640uYl;
import X.C1723450uqC;
import X.C1729700v0H;
import X.C1743790vN0;
import X.C1743830vN4;
import X.C1743890vNA;
import X.C1745550vPq;
import X.C1745560vPr;
import X.C1754270vdu;
import X.C1835430xko;
import X.C1838770xqC;
import X.C1865790yXm;
import X.C2245651CoC;
import X.C2246341CpJ;
import X.C2246801Cq3;
import X.C2246851Cq8;
import X.C559630LqQ;
import X.C781070Udi;
import X.InterfaceC2247141Cqb;
import Y.ACallableS12S0210000_12;
import Y.ACallableS12S2100000_48;
import Y.ACallableS139S0200000_48;
import Y.ACallableS399S0100000_12;
import android.os.SystemClock;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.AppLogOptAB;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.DiffAction;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContentBuilder;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.ImInnerPushManager;
import com.ss.android.ugc.aweme.im.sdk.notification.performance.InAppPushMetricsCollect;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIntensifyActionAreaExperiment;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushOptExp;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushBizInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.QueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushDisplayQueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.utils.ProcessUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS27S0300100_48;
import kotlin.jvm.internal.ALambdaS92S0201000_48;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "该类已经废弃，请使用ImInnerPushManagerNew")
/* loaded from: classes44.dex */
public final class ImInnerPushManager extends LocalBaseInnerPushHandler implements InterfaceC2247141Cqb {
    public static final ImInnerPushManager INSTANCE;
    public static final InnerPushBizInfo bizInfo;
    public static boolean hasNotRequestedAssemble;
    public static final IInnerPushService innerPushService;
    public static boolean isBackGround;
    public static final CopyOnWriteArrayList<C2246341CpJ> mIMAssembleMessageList;
    public static final Map<String, Integer> mRecentLinkMessageCountMap;
    public static boolean needReportIMMetrics;
    public static final boolean useNewWidget;

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public String businessType() {
        return "im_banner_id";
    }

    @Override // X.InterfaceC2247141Cqb
    public void onAppEnterBackGround() {
        isBackGround = true;
    }

    @Override // X.InterfaceC2247141Cqb
    public void onMainActivityResumed() {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public String imcGroup() {
        return bizInfo.getImcGroup();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public String imcType() {
        return bizInfo.getImcType();
    }

    public final boolean isNotificationMessageQueueEmpty() {
        return mIMAssembleMessageList.isEmpty();
    }

    public final void stopTask() {
        Task.call(new Callable() { // from class: X.0Jhk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    ImInnerPushManager.innerPushService.removeInnerPushByType(ImInnerPushManager.INSTANCE.businessType());
                    ImInnerPushManager.mIMAssembleMessageList.clear();
                    ImInnerPushManager.mRecentLinkMessageCountMap.clear();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.ImInnerPushManager$stopTask$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public long templateID() {
        return bizInfo.getTemplateID();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public String templateTag() {
        return bizInfo.getTemplateTag();
    }

    public final void clear() {
        IMLog2.LIZ(IMModuleTag.INNER_PUSH, "clear", null);
        stopTask();
    }

    public final void hideNotification() {
        IMLog2.LJIIL(IMModuleTag.INNER_PUSH, "hideNotification");
        innerPushService.hideShowingInnerPush();
    }

    private final void observeAntiAddictionState() {
        PlatformAbility.LIZIZ.getCommonFeed().LJIJI(AFLambdaS365S0000000_12.get$arr$(434));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void sortMessages() {
        Object[] array = mIMAssembleMessageList.toArray();
        Arrays.sort(array);
        int length = array.length;
        for (int i = 0; i < length; i++) {
            CopyOnWriteArrayList<C2246341CpJ> copyOnWriteArrayList = mIMAssembleMessageList;
            if (copyOnWriteArrayList.size() > i) {
                copyOnWriteArrayList.set(i, array[i]);
            }
        }
    }

    public final boolean isInMainFeed() {
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy == null || !proxy.isInMainFeed()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2247141Cqb
    public void onAppEnterForeground() {
        if (UIUtils.isInUIThread()) {
            onEnterForeground();
        } else {
            Task.call(new Callable() { // from class: X.0Jhi
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ImInnerPushManager.INSTANCE.onEnterForeground();
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    public final void onEnterForeground() {
        isBackGround = false;
        if (!C1865790yXm.LJI() && (!mIMAssembleMessageList.isEmpty())) {
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("ImInnerPushManager_onEnterForeground", true);
            checkAssembleNotification(0L, false, true, traceLog);
        }
    }

    static {
        ImInnerPushManager imInnerPushManager = new ImInnerPushManager();
        INSTANCE = imInnerPushManager;
        mRecentLinkMessageCountMap = new LinkedHashMap();
        mIMAssembleMessageList = new CopyOnWriteArrayList<>();
        hasNotRequestedAssemble = true;
        innerPushService = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
        useNewWidget = true;
        InnerPushBizInfo innerPushBizInfo = new InnerPushBizInfo("", 0L, "", "");
        innerPushBizInfo.setImcGroup("immessage");
        innerPushBizInfo.setTemplateTag("immessage");
        bizInfo = innerPushBizInfo;
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null) {
            proxy.registerAppStateCallback(imInnerPushManager);
        }
        C1355370lGW c1355370lGW = InAppPushMetricsCollect.LIZIZ;
        C1355370lGW.LIZJ(c1355370lGW, "duration_module_load");
        c1355370lGW.LIZ(SystemClock.uptimeMillis(), "duration_request_wait");
        try {
            imInnerPushManager.observeAntiAddictionState();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.imi2", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
    }

    public final QueryResult isEnableToDisplayImAssemblePush() {
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        CopyOnWriteArrayList<C2246341CpJ> copyOnWriteArrayList = mIMAssembleMessageList;
        Message message = null;
        if (copyOnWriteArrayList.size() > 0) {
            message = copyOnWriteArrayList.get(0).a;
        }
        CheckResult checkResultLIZIZ = c2246801Cq3.LIZIZ(message);
        if (checkResultLIZIZ.getPass()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
        }
        if (Intrinsics.areEqual(checkResultLIZIZ.getReason(), "read_index")) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, checkResultLIZIZ.getReason());
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, checkResultLIZIZ.getReason());
    }

    private final void logMsgReach(Message message) {
        if (isBackGround) {
            logMsgReach(message, "aggregation", "message_fetch_type_push");
        } else {
            logMsgReach(message, null, "message_fetch_type_push");
        }
    }

    private final boolean needPushAIStreamMessage(Message message) {
        if (CommonExtKt.LJJJJ(message) && !CommonExtKt.LJJJJI(message) && CommonExtKt.LJJJLIIL(message)) {
            return true;
        }
        return false;
    }

    private final boolean noPushConversation(String str) {
        if (ConversationExtKt.LLIILII(C1723450uqC.LIZ().LJII(str))) {
            return true;
        }
        return false;
    }

    private final void handleAIStreamMessageInnerPush(List<Message> list) {
        for (Message message : list) {
            if (C1705330uMy.LIZJ(message)) {
                ImInnerPushManager imInnerPushManager = INSTANCE;
                if (imInnerPushManager.needPushAIStreamMessage(message)) {
                    imInnerPushManager.onGetNewMsg(CollectionsKt__CollectionsJVMKt.listOf(message), 0, new ReceiveMsgExtra());
                }
            }
        }
    }

    public final QueryResult isEnableToDisplayImPush(C1745560vPr c1745560vPr) {
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        CheckResult checkResultLIZJ = C2246801Cq3.LIZJ(c1745560vPr);
        if (checkResultLIZJ.getPass()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
        }
        if (Intrinsics.areEqual(checkResultLIZJ.getReason(), "read_index")) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, checkResultLIZJ.getReason());
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, checkResultLIZJ.getReason());
    }

    public final void checkWaitPushMsgRead(Conversation conversation) {
        if (conversation != null) {
            CopyOnWriteArrayList<C2246341CpJ> copyOnWriteArrayList = mIMAssembleMessageList;
            if (!copyOnWriteArrayList.isEmpty()) {
                Iterator<C2246341CpJ> it = copyOnWriteArrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                while (it.hasNext()) {
                    C2246341CpJ next = it.next();
                    if (next != null && Intrinsics.areEqual(conversation.getConversationId(), next.a.getConversationId()) && next.a.getIndex() <= conversation.getReadIndex()) {
                        linkedHashSet.add(next);
                    }
                }
                if (linkedHashSet.size() > 0) {
                    mIMAssembleMessageList.removeAll(linkedHashSet);
                }
            }
        }
    }

    public final void onUpdateMsg(List<Message> listUpdate) {
        Intrinsics.checkNotNullParameter(listUpdate, "listUpdate");
        if (InnerPushOptExp.INSTANCE.optImPushThread()) {
            AhaUtil.Companion.getClass();
            if (UIUtils.isInUIThread()) {
                ImTask.callInBackground("ImInnerPushManager_onUpdateMsg", new ACallableS399S0100000_12(listUpdate, (List<? extends MediaModel>) 25));
                return;
            }
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (!C2246801Cq3.LJIIZILJ()) {
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_onUpdateMsg onUpdateMsg can not update for settings", null);
            return;
        }
        ProcessUtil processUtil = ProcessUtil.INSTANCE;
        if (!processUtil.isMainProcess()) {
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_onUpdateMsg push notice in invalid process", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("processName", processUtil.getCurrentProcessName())));
            return;
        }
        Iterator<C2246341CpJ> it = mIMAssembleMessageList.iterator();
        while (it.hasNext()) {
            C2246341CpJ next = it.next();
            for (Message message : listUpdate) {
                if (Intrinsics.areEqual(next.a.getUuid(), message.getUuid())) {
                    next.a = message;
                    IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_onUpdateMsg success", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("msgID", Long.valueOf(message.getMsgId()))));
                }
            }
        }
        handleAIStreamMessageInnerPush(listUpdate);
    }

    private final void buildNameString(String str, StringBuilder sb) {
        if (sb.length() > 0 && !TextUtils.isEmpty(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((char) 12289);
            sb2.append(str);
            sb.append(StringBuilderCache.release(sb2));
            return;
        }
        sb.append(str);
    }

    private final void showImPushInner(final C1745560vPr c1745560vPr, final TraceLog traceLog) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (InnerPushOptExp.INSTANCE.optImPushThread()) {
            NotificationContent notificationContentBuildNotificationContent = buildNotificationContent(c1745560vPr, false);
            if (notificationContentBuildNotificationContent != null) {
                INSTANCE.addImInnerPushRequest(notificationContentBuildNotificationContent, c1745560vPr, jCurrentTimeMillis, traceLog);
                return;
            }
            return;
        }
        ImTask.callInBackground("ImInnerPushManager_showImPushInner", new ACallableS399S0100000_12(c1745560vPr, 26)).continueWith(new Continuation() { // from class: X.0Jhn
            @Override // bolts.Continuation
            public final Object then(Task task) {
                NotificationContent notificationContent = (NotificationContent) task.getResult();
                if (notificationContent != null) {
                    ImInnerPushManager.INSTANCE.addImInnerPushRequest(notificationContent, c1745560vPr, jCurrentTimeMillis, traceLog);
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public final InnerPushMessage generateInnerPushMessage(NotificationContent notificationContent, InnerPushBizInfo innerPushBizInfo) {
        InnerPushMessage innerPushMessage = new InnerPushMessage();
        innerPushMessage.setId(notificationContent.getMsgId());
        innerPushMessage.setBusinessType("im_banner_id");
        innerPushMessage.setSourceType("client");
        innerPushMessage.setTemplateInfo(new InnerPushTemplateInfo(innerPushBizInfo.getImcGroup(), innerPushBizInfo.getImcType(), null, null, null, null));
        innerPushMessage.setTemplateId(Long.valueOf(innerPushBizInfo.getTemplateID()));
        return innerPushMessage;
    }

    public final NotificationContent buildNotificationContent(C1745560vPr message, boolean z) {
        boolean z2;
        NotificationContent notificationContentCreateNotification;
        boolean z3;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.LIZIZ == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        NotificationContent notificationContent = null;
        notificationContent = null;
        String str = null;
        if (z2) {
            Object value = NotificationContentBuilder.LIZ.getValue();
            Message message2 = message.LIZ;
            Boolean bool = Boolean.TRUE;
            int i = message.LJ;
            value.getClass();
            notificationContentCreateNotification = C1745550vPq.LIZIZ(message2, z, false, bool, i);
            if (notificationContentCreateNotification != null) {
                notificationContentCreateNotification.setNewMessageArriveMetrics(message.LIZLLL);
                notificationContentCreateNotification.setLikeReplyStr(null);
                notificationContent = notificationContentCreateNotification;
            }
        } else {
            notificationContentCreateNotification = createNotification(message, z);
            if (notificationContentCreateNotification != null) {
                C1743790vN0 c1743790vN0 = message.LIZIZ;
                if (c1743790vN0 != null) {
                    str = c1743790vN0.LIZIZ;
                }
                if (C1712640uYl.LIZJ(str)) {
                    notificationContentCreateNotification.setLikeReplyStr("emoji_like");
                } else {
                    notificationContentCreateNotification.setLikeReplyStr("emoji_reply");
                }
                notificationContent = notificationContentCreateNotification;
            }
        }
        IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
        Pair[] pairArr = new Pair[2];
        if (notificationContent == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        pairArr[0] = TuplesKt.to("content is null", Boolean.valueOf(z3));
        pairArr[1] = TuplesKt.to("isAssemble", String.valueOf(z));
        IMLog2.LJIIJ(iMModuleTag, "ImInnerPushManager_buildNotificationContent", MapsKt__MapsKt.mapOf(pairArr));
        return notificationContent;
    }

    public final void onGetModifyPropertyMsg(final Message message, final C1743890vNA pairPropertyDiff) {
        Intrinsics.checkNotNullParameter(pairPropertyDiff, "pairPropertyDiff");
        final TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("ImInnerPushManager_onGetModifyPropertyMsg", true);
        if (InnerPushOptExp.INSTANCE.optImPushThread()) {
            AhaUtil.Companion.getClass();
            if (UIUtils.isInUIThread()) {
                ImTask.callInBackground("ImInnerPushManager_onGetModifyPropertyMsg", new ACallableS139S0200000_48(message, pairPropertyDiff, 6));
                return;
            }
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (!C2246801Cq3.LJIIZILJ()) {
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_onGetModifyPropertyMsg, can not show push: for settings", null);
            return;
        }
        ProcessUtil processUtil = ProcessUtil.INSTANCE;
        if (!processUtil.isMainProcess()) {
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_onGetModifyPropertyMsg, can not show push: in invalid process", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("process_name", processUtil.getCurrentProcessName())));
            return;
        }
        if (message == null) {
            return;
        }
        if (C2246801Cq3.LJIJI(message)) {
            IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImInnerPushManager_onGetModifyPropertyMsg,isMarkedAsInvalidB2CConversation:");
            sb.append(message.getConversationId());
            IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb));
            return;
        }
        if (!C2246801Cq3.LIZ(message)) {
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_onGetModifyPropertyMsg, can not show push: for new push settings", null);
            return;
        }
        List<C1743830vN4> list = pairPropertyDiff.LIZ;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C1743830vN4) obj).LIZIZ == DiffAction.ADD) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C1743830vN4) it.next()).LIZ);
            }
            if (!arrayList2.isEmpty()) {
                IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_onGetModifyPropertyMsg start", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("msg.msgId", Long.valueOf(message.getMsgId()))));
                logMsgReach(message);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    final C1743790vN0 c1743790vN0 = (C1743790vN0) it2.next();
                    C1723450uqC.LIZ().LJIIIIZZ(message.getConversationId(), new IRequestListener<Conversation>() { // from class: X.1CpD
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            Throwable throwable;
                            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_onGetModifyPropertyMsg add fail due error", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("msgId", Long.valueOf(message.getMsgId())), TuplesKt.to("error", String.valueOf(iMError))));
                            if (iMError != null && (throwable = iMError.getThrowable()) != null) {
                                IMLog2.LJI(throwable);
                            }
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Conversation conversation) {
                            final long jCurrentTimeMillis = System.currentTimeMillis();
                            C2246801Cq3 c2246801Cq32 = C2246801Cq3.LIZ;
                            if (C2246801Cq3.LJ(conversation, message, true)) {
                                if (InnerPushOptExp.INSTANCE.optImPushThread()) {
                                    ImInnerPushManager.INSTANCE.tryShowImPush(C1745570vPs.LIZ(message, c1743790vN0, pairPropertyDiff.LIZIZ, null, 0, 8), jCurrentTimeMillis, traceLog);
                                    return;
                                }
                                final Message message2 = message;
                                final C1743790vN0 c1743790vN02 = c1743790vN0;
                                final C1743890vNA c1743890vNA = pairPropertyDiff;
                                final TraceLog traceLog2 = traceLog;
                                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1CpL
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ImInnerPushManager.INSTANCE.tryShowImPush(C1745570vPs.LIZ(message2, c1743790vN02, c1743890vNA.LIZIZ, null, 0, 8), jCurrentTimeMillis, traceLog2);
                                    }
                                });
                                return;
                            }
                            IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(ImInnerPushManager.innerPushService, message, "stage_pre_request", System.currentTimeMillis() - jCurrentTimeMillis, new CheckResult(false, "conversation_unmute_state"), null, 16, null);
                            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_onGetModifyPropertyMsg add fail due mute", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("msgId", Long.valueOf(message.getMsgId()))));
                        }
                    });
                }
            }
        }
    }

    public final NotificationContent buildImAssembleNotificationContent(boolean z, ArrayList<C2246341CpJ> arrayList) {
        String string;
        boolean z2;
        int i;
        NotificationContent notificationContent;
        boolean z3;
        Conversation conversationLJII;
        String name;
        int iIntValue;
        StringBuilder sb = new StringBuilder();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        if (!arrayList.isEmpty()) {
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            int size = arrayList.size();
            String conversationId = "";
            int i2 = 0;
            int i3 = 0;
            int conversationType = 0;
            int msgType = 0;
            BaseContent baseContentLJLIL = null;
            Map<String, String> ext = null;
            UrlModel urlModelLIZIZ = null;
            for (int i4 = 0; i4 < size; i4++) {
                C2246341CpJ c2246341CpJ = arrayList.get(i4);
                Intrinsics.checkNotNullExpressionValue(c2246341CpJ, "get(...)");
                C2246341CpJ c2246341CpJ2 = c2246341CpJ;
                Map<String, Integer> map = mRecentLinkMessageCountMap;
                if (map.containsKey(c2246341CpJ2.a.getConversationId())) {
                    if (!linkedHashSet3.contains(c2246341CpJ2.a.getConversationId())) {
                        Integer num = map.get(c2246341CpJ2.a.getConversationId());
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        i2 += iIntValue;
                        String conversationId2 = c2246341CpJ2.a.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                        linkedHashSet3.add(conversationId2);
                    }
                } else {
                    i2++;
                }
                int conversationType2 = arrayList.get(i4).a.getConversationType();
                int i5 = IMEnum.ConversationType.SINGLE_CHAT;
                if (conversationType2 == i5) {
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = String.valueOf(arrayList.get(i4).a.getSender());
                    c0ff8.LIZ.LIZIZ = arrayList.get(i4).a.getSecSender();
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "ImInnerPushManager-buildImAssembleNotificationContent";
                    IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam);
                    if (iMUserLJJIFFI != null) {
                        String strLIZ = C1729700v0H.LIZ(iMUserLJJIFFI);
                        if (!linkedHashSet.contains(iMUserLJJIFFI) && i3 < 2) {
                            ImInnerPushManager imInnerPushManager = INSTANCE;
                            if (strLIZ == null) {
                                strLIZ = "";
                            }
                            imInnerPushManager.buildNameString(strLIZ, sb);
                            i3++;
                        }
                        linkedHashSet.add(iMUserLJJIFFI);
                    }
                } else if (arrayList.get(i4).a.getConversationType() == IMEnum.ConversationType.GROUP_CHAT && (conversationLJII = C1723450uqC.LIZ().LJII(arrayList.get(i4).a.getConversationId())) != null) {
                    ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
                    if (coreInfo == null || (name = coreInfo.getName()) == null) {
                        name = "";
                    }
                    if (!linkedHashSet2.contains(conversationLJII) && i3 < 2) {
                        INSTANCE.buildNameString(name, sb);
                        i3++;
                    }
                    linkedHashSet2.add(conversationLJII);
                }
                if (i4 == 0) {
                    msgType = arrayList.get(i4).a.getMsgType();
                    baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(arrayList.get(i4).a, true);
                    ext = arrayList.get(i4).a.getExt();
                    conversationType = arrayList.get(i4).a.getConversationType();
                    conversationId = arrayList.get(i4).a.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    if (arrayList.get(i4).a.getConversationType() == i5) {
                        if (!linkedHashSet.isEmpty()) {
                            urlModelLIZIZ = ((IMUser) CollectionsKt___CollectionsKt.first(linkedHashSet)).getAvatarThumb();
                        }
                    } else if (arrayList.get(i4).a.getConversationType() == IMEnum.ConversationType.GROUP_CHAT && (!linkedHashSet2.isEmpty())) {
                        C1835430xko c1835430xko = C1838770xqC.LIZ;
                        Conversation conversation = (Conversation) CollectionsKt___CollectionsKt.first(linkedHashSet2);
                        c1835430xko.getClass();
                        urlModelLIZIZ = C1835430xko.LIZIZ(conversation);
                    }
                }
            }
            if (1 == arrayList.size()) {
                IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "buildImAssembleNotificationContent if true", null);
                Object value = NotificationContentBuilder.LIZ.getValue();
                Message message = arrayList.get(0).a;
                if (linkedHashSet2.size() + linkedHashSet.size() <= 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z3);
                int i6 = arrayList.get(0).b;
                value.getClass();
                notificationContent = C1745550vPq.LIZIZ(message, true, z, boolValueOf, i6);
                if (notificationContent != null) {
                    notificationContent.setMsgNumber(Integer.valueOf(arrayList.size()));
                } else {
                    return null;
                }
            } else {
                IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "buildImAssembleNotificationContent if false", null);
                if (linkedHashSet2.size() + linkedHashSet.size() > 2) {
                    sb.append("等");
                    string = sb.toString();
                } else {
                    string = sb.toString();
                }
                Intrinsics.checkNotNull(string);
                String strLIZIZ = C0FEA.LIZIZ(R.string.__res_0x7f1146be, Integer.valueOf(i2));
                if (linkedHashSet2.size() + linkedHashSet.size() <= 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z) {
                    i = 1;
                } else {
                    i = 5;
                }
                notificationContent = new NotificationContent(i, Integer.valueOf(conversationType), conversationId, null, Integer.valueOf(msgType), baseContentLJLIL, ext, urlModelLIZIZ, null, null, C781070Udi.LIZ(string), null, strLIZIZ, null, null, null, null, true, null, Integer.valueOf(arrayList.size()), null, "", null, "", "", 0, null, null, null, Boolean.FALSE, Boolean.valueOf(z2), false, null, false, 0, Boolean.TRUE, null, null, -1L, null);
            }
            boolean z4 = needReportIMMetrics;
            if (z4) {
                C1355370lGW.LIZJ(InAppPushMetricsCollect.LIZ, "duration_im_delay");
            }
            notificationContent.setNeedReportMetrics(z4);
            return notificationContent;
        }
        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "buildImAssembleNotificationContent mIMAssembleMessageList is Empty", null);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0239  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent createNotification(X.C1745560vPr r56, boolean r57) {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.ImInnerPushManager.createNotification(X.0vPr, boolean):com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent");
    }

    private final void logMsgReach(Message message, String str, String str2) {
        if (message != null) {
            IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(innerPushService, message, "arrive", 0L, null, null, 24, null);
        }
        AppLogOptAB.LIZJ.getClass();
        if (AppLogOptAB.LJI()) {
            return;
        }
        ImTask.callInBackground("ImInnerPushManager_logMsgReach", new ACallableS12S2100000_48(message, str, str2, 0));
    }

    public final void tryShowImPush(C1745560vPr c1745560vPr, long j, TraceLog traceLog) {
        boolean z;
        if (C1865790yXm.LJI() && !C1865790yXm.LJIIIIZZ() && !C1865790yXm.LJIIIZ() && !C1865790yXm.LJIIJJI() && !C1865790yXm.LJFF()) {
            z = true;
        } else {
            z = false;
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        CheckResult checkResultLIZJ = C2246801Cq3.LIZJ(c1745560vPr);
        if (checkResultLIZJ.getPass() && (z || !C1865790yXm.LJI())) {
            IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(innerPushService, c1745560vPr.LIZ, "stage_pre_request", System.currentTimeMillis() - j, new CheckResult(true, ""), null, 16, null);
            showImPushInner(c1745560vPr, traceLog);
        } else {
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_tryShowImPush failed", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to(MiPushCommandMessage.KEY_REASON, checkResultLIZJ.getReason())));
            IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(innerPushService, c1745560vPr.LIZ, "stage_pre_request", System.currentTimeMillis() - j, checkResultLIZJ, null, 16, null);
            addToImAssembleList(c1745560vPr.LIZ, false, c1745560vPr.LJ, traceLog);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onGetNewMsg(java.util.List<com.bytedance.im.core.model.Message> r18, final int r19, com.bytedance.im.core.model.ReceiveMsgExtra r20) {
        /*
            Method dump skipped, instructions count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.ImInnerPushManager.onGetNewMsg(java.util.List, int, com.bytedance.im.core.model.ReceiveMsgExtra):void");
    }

    private final void addToImAssembleList(Message message, boolean z, int i, TraceLog traceLog) {
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        C2246801Cq3.LJIL(message, PushCheckerScene.DEFAULT, new ALambdaS92S0201000_48(traceLog, message, i, 3), z);
    }

    public final void addImInnerPushRequest(NotificationContent notificationContent, C1745560vPr c1745560vPr, long j, TraceLog traceLog) {
        C2245651CoC.LIZ(notificationContent, useNewWidget, this, new ALambdaS27S0300100_48(notificationContent, j, c1745560vPr, traceLog, 0));
    }

    private final void checkAssembleNotification(final long j, final boolean z, final boolean z2, final TraceLog traceLog) {
        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_checkAssembleNotification", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("callPath", traceLog.LIZ()), TuplesKt.to("delayTime", String.valueOf(j)), TuplesKt.to("isColdStart", String.valueOf(z)), TuplesKt.to("isFromAppStart", String.valueOf(z2))));
        C1754270vdu.LIZ().getProxy().registerIMPushCallback(z, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.ImInnerPushManager.checkAssembleNotification.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ImInnerPushManager$checkAssembleNotification$1_invoke_handler");
                final boolean z3 = z2;
                final boolean z4 = z;
                final TraceLog traceLog2 = traceLog;
                transmitHandler.postDelayed(new Runnable() { // from class: X.0Jhh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ImInnerPushManager.INSTANCE.showAggregatedNotification(false, z3, z4, traceLog2);
                    }
                }, j);
                return Unit.INSTANCE;
            }
        });
    }

    public final void showAggregatedNotification(boolean z, final boolean z2, final boolean z3, final TraceLog traceLog) {
        Message message;
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        CopyOnWriteArrayList<C2246341CpJ> copyOnWriteArrayList = mIMAssembleMessageList;
        NotificationContent notificationContentBuildImAssembleNotificationContent = null;
        boolean z4 = false;
        if (copyOnWriteArrayList.size() > 0) {
            message = copyOnWriteArrayList.get(0).a;
        } else {
            message = null;
        }
        CheckResult checkResultLIZIZ = c2246801Cq3.LIZIZ(message);
        if (!copyOnWriteArrayList.isEmpty()) {
            IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(innerPushService, copyOnWriteArrayList.get(0).a, "stage_pre_request", System.currentTimeMillis() - jCurrentTimeMillis, checkResultLIZIZ, null, 16, null);
        }
        if (checkResultLIZIZ.getPass()) {
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_showAggregatedNotification start", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("callPath", traceLog.LIZ())));
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            sortMessages();
            ArrayList<C2246341CpJ> arrayList = new ArrayList<>(copyOnWriteArrayList);
            if (InnerPushOptExp.INSTANCE.optImPushThread()) {
                try {
                    notificationContentBuildImAssembleNotificationContent = buildImAssembleNotificationContent(z, arrayList);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.imi2", "saggnot2", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJI(e, false, false, 14);
                }
                IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("opID", Long.valueOf(traceLog.LIZ));
                if (notificationContentBuildImAssembleNotificationContent == null) {
                    z4 = true;
                }
                pairArr[1] = TuplesKt.to("content is null", Boolean.valueOf(z4));
                IMLog2.LJIIJ(iMModuleTag, "ImInnerPushManager_showAggregatedNotification after build", MapsKt__MapsKt.mapOf(pairArr));
                mIMAssembleMessageList.clear();
                mRecentLinkMessageCountMap.clear();
                if (notificationContentBuildImAssembleNotificationContent != null) {
                    INSTANCE.addImAsbInnerPushRequest(notificationContentBuildImAssembleNotificationContent, z2, jCurrentTimeMillis2, z3, traceLog);
                    return;
                }
                return;
            }
            ImTask.callInBackground("ImInnerPushManager_showAggregatedNotification", new ACallableS12S0210000_12(arrayList, traceLog, z, 0)).continueWith(new Continuation() { // from class: X.0Jhj
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    ImInnerPushManager.mIMAssembleMessageList.clear();
                    ImInnerPushManager.mRecentLinkMessageCountMap.clear();
                    IMModuleTag iMModuleTag2 = IMModuleTag.INNER_PUSH;
                    Pair[] pairArr2 = new Pair[2];
                    boolean z5 = false;
                    pairArr2[0] = TuplesKt.to("opID", Long.valueOf(traceLog.LIZ));
                    if (task.getResult() == null) {
                        z5 = true;
                    }
                    pairArr2[1] = TuplesKt.to("content is null", Boolean.valueOf(z5));
                    IMLog2.LJIIJ(iMModuleTag2, "ImInnerPushManager_showAggregatedNotification after build", MapsKt__MapsKt.mapOf(pairArr2));
                    NotificationContent notificationContent = (NotificationContent) task.getResult();
                    if (notificationContent != null) {
                        ImInnerPushManager.INSTANCE.addImAsbInnerPushRequest(notificationContent, z2, jCurrentTimeMillis2, z3, traceLog);
                    }
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_showAggregatedNotification failed", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("callPath", traceLog.LIZ()), TuplesKt.to(MiPushCommandMessage.KEY_REASON, checkResultLIZIZ.getReason())));
    }

    public final void addImAsbInnerPushRequest(final NotificationContent notificationContent, final boolean z, final long j, final boolean z2, final TraceLog traceLog) {
        C2245651CoC.LIZ(notificationContent, useNewWidget, this, new Function1<BannerWindowConfig, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.ImInnerPushManager.addImAsbInnerPushRequest.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BannerWindowConfig bannerWindowConfig) {
                boolean z3;
                BannerWindowConfig config = bannerWindowConfig;
                Intrinsics.checkNotNullParameter(config, "config");
                if (InnerPushIntensifyActionAreaExperiment.canSlidePullDown() && ImInnerPushManager.useNewWidget && notificationContent.isImPush() && Intrinsics.areEqual(notificationContent.isSameUserPush(), Boolean.TRUE)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                config.setCanSlidePullDown(z3);
                if (z) {
                    InnerPushBizInfo innerPushBizInfo = ImInnerPushManager.bizInfo;
                    innerPushBizInfo.setTemplateID(17547L);
                    innerPushBizInfo.setImcType("immessage_launch_aggregate");
                } else {
                    InnerPushBizInfo innerPushBizInfo2 = ImInnerPushManager.bizInfo;
                    innerPushBizInfo2.setTemplateID(17548L);
                    innerPushBizInfo2.setImcType("immessage_aggregate");
                }
                ImInnerPushManager imInnerPushManager = ImInnerPushManager.INSTANCE;
                InnerPushMessage innerPushMessageGenerateInnerPushMessage = imInnerPushManager.generateInnerPushMessage(notificationContent, ImInnerPushManager.bizInfo);
                InnerPushRequest innerPushRequest = new InnerPushRequest(config.getBannerType(), InnerPushPriority.PriorityMax, config, KickInnerPushPolicy.ReplaceOwn, innerPushMessageGenerateInnerPushMessage, AFLambdaS346S0000000_48.get$arr$(321));
                boolean z4 = z2;
                TraceLog traceLog2 = traceLog;
                innerPushRequest.setMaxOverTime(120000);
                innerPushRequest.setAdaptOldPush(true);
                if (z4) {
                    innerPushRequest.setDynamicOptLayer(false);
                }
                innerPushRequest.setTraceLog(traceLog2);
                if (notificationContent.isImPush() && notificationContent.getImMessage() != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - j;
                    IInnerPushService iInnerPushService = ImInnerPushManager.innerPushService;
                    Message imMessage = notificationContent.getImMessage();
                    Intrinsics.checkNotNull(imMessage);
                    IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(iInnerPushService, imMessage, "stage_build_request", jCurrentTimeMillis, null, innerPushMessageGenerateInnerPushMessage, 8, null);
                }
                String strAddInnerPushRequest = imInnerPushManager.addInnerPushRequest(innerPushRequest);
                ImInnerPushManager.hasNotRequestedAssemble = false;
                Message imMessage2 = notificationContent.getImMessage();
                if (imMessage2 != null) {
                    C2246851Cq8.LIZ.LIZ(imMessage2);
                }
                IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_addImAsbInnerPushRequest success", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("isFromAppStart", Boolean.valueOf(z)), TuplesKt.to("type", Integer.valueOf(notificationContent.getType())), TuplesKt.to("addBannerRequest", strAddInnerPushRequest)));
                return Unit.INSTANCE;
            }
        });
    }
}
