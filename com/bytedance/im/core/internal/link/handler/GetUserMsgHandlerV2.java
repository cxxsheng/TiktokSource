package com.bytedance.im.core.internal.link.handler;

import X.C20408814mh;
import X.C20413414nR;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.GetUserMsgParams;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.IMSdkCmdV2ArchOpAB;
import com.bytedance.im.core.exp.ImPullUserMsgSamplingSettings;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.db.splitdb.repair.DBRepairModelDelegate;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2;
import com.bytedance.im.core.internal.link.mi.WaitChecker;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CmdMessageChainV2Helper;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.internal.utils.CommonUtil;
import com.bytedance.im.core.internal.utils.ConversationCheckEventUtils;
import com.bytedance.im.core.internal.utils.GetUserMsgFreqUtils;
import com.bytedance.im.core.internal.utils.KtUtils;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.internal.utils.TestUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.CheckCmdReceivedCompleteInfo;
import com.bytedance.im.core.model.CmdAsyncExecutedVersionRangeManager;
import com.bytedance.im.core.model.CmdExecutedVersionRangeManager;
import com.bytedance.im.core.model.CmdMsgChainV2ExecuteVersionRangeManager;
import com.bytedance.im.core.model.CmdNotCompleteInfo;
import com.bytedance.im.core.model.CmdReceivedVersionRangeManager;
import com.bytedance.im.core.model.CmdVersionRangeManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.IAspectWrapper;
import com.bytedance.im.core.model.IAspectWrapper$FilterMsgParam$Builder$build$1;
import com.bytedance.im.core.model.MarkReadVersionRangeManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.model.ThreadReadVersionRangeManager;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ConsultGetConversationListResponseBody;
import com.bytedance.im.core.proto.ConversationReadInfo;
import com.bytedance.im.core.proto.ConversationReadInfoRespBody;
import com.bytedance.im.core.proto.ConversationRecentMessage;
import com.bytedance.im.core.proto.GetCmdMessageRespBody;
import com.bytedance.im.core.proto.GetRecentMessageRespBody;
import com.bytedance.im.core.proto.GetUserMessageRequestBody;
import com.bytedance.im.core.proto.GetUserMessageResponseBody;
import com.bytedance.im.core.proto.HintInfo;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.report.GetUserMsgMonitor;
import com.bytedance.im.core.report.GetUserMsgV2Monitor;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.report.InitMsgMonitor;
import com.bytedance.im.core.stranger.handler.mi.GetRecentStrangerHandlerMultiInstanceExt;
import com.bytedance.im.core.utils.CheckDuplicateShortIdUtils;
import com.bytedance.im.core.utils.MergePigeonHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class GetUserMsgHandlerV2 extends IMBaseHandler<Boolean> {
    public final int d;
    public String e;
    public GetUserMsgParams f;
    public long g;
    public long h;
    public long i;
    public long j;
    public final GetUserMsgMonitor k;
    public GetUserMsgV2Monitor l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7844m;
    public final InitMsgMonitor n;
    public long o;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        return ExecutorType.RECEIVE_MESSAGE_DB;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.HIGH, DbType.MSG);
    }

    public static class FetchResult {
        public Long LIZ;
        public Long LIZIZ;
        public Long LIZJ;
        public Long LIZLLL;
        public Long LJ;
        public Long LJFF;
        public Long LJI;
        public ProcessRecentResult LJII;
        public ProcessRecentResult LJIIIIZZ;
        public ProcessRecentResult LJIIIZ;
        public boolean LJIIJ;

        public final boolean LIZ() {
            if (this.LIZ == null && this.LIZIZ == null && this.LIZJ == null && this.LIZLLL == null && this.LJ == null && this.LJFF == null && this.LJI == null) {
                return false;
            }
            return true;
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FetchResult{strangeVersion=");
            sb.append((Object) null);
            sb.append(", recentVersion=");
            sb.append(this.LIZ);
            sb.append(", markReadVersion=");
            sb.append(this.LIZIZ);
            sb.append(", cmdVersion=");
            sb.append(this.LIZJ);
            sb.append(", consultVersion=");
            sb.append(this.LIZLLL);
            sb.append(", threadVersion=");
            sb.append(this.LJ);
            sb.append(", threadReadVersion=");
            sb.append(this.LJFF);
            sb.append(", cmdMessageChainV2Index=");
            sb.append(this.LJI);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static class ProcessRecentResult {
        public final Set<Conversation> LIZ = new LinkedHashSet();
        public final Set<String> LIZIZ = new LinkedHashSet();
        public final Set<Conversation> LIZJ = new LinkedHashSet();
        public final Map<String, Integer> LIZLLL = new HashMap();
        public final Map<String, List<Message>> LJ = new LinkedHashMap();
        public final List<Message> LJFF = new ArrayList();
        public final HashSet<IMEnum.ConversationChangeReason> LJI = new HashSet<>();

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ProcessResult{has:");
            sb.append(this.LIZ.size());
            sb.append(", waiting:");
            sb.append(this.LIZIZ.size());
            sb.append(", msgListMap:");
            sb.append(this.LJ.size());
            sb.append(", pushMsgList:");
            sb.append(((ArrayList) this.LJFF).size());
            sb.append("}");
            return StringBuilderCache.release(sb);
        }
    }

    /* renamed from: com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ boolean a;

        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            boolean z2;
            GetUserMsgHandlerV2 getUserMsgHandlerV2 = GetUserMsgHandlerV2.this;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyInitMessageEnd() isSuccess: ");
            sb.append(this.a);
            sb.append(" mPullReason: ");
            sb.append(GetUserMsgHandlerV2.this.f);
            getUserMsgHandlerV2.logi(StringBuilderCache.release(sb));
            boolean z3 = GetUserMsgHandlerV2.this.getIMClient().getOptions().adjustConversationCheck;
            if (z3) {
                ObserverUtils observerUtils = GetUserMsgHandlerV2.this.getObserverUtils();
                if (GetUserMsgHandlerV2.this.f.getReason() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                observerUtils.l3(z2, this.a);
            }
            if (GetUserMsgHandlerV2.this.f.getReason() == 0 && !GetUserMsgHandlerV2.this.getGetUserMsgHandlerV2MultiInstanceExt().a) {
                GetUserMsgHandlerV2.this.k.logi("onInitEnd()");
                GetUserMsgHandlerV2 getUserMsgHandlerV22 = GetUserMsgHandlerV2.this;
                InitMsgMonitor initMsgMonitor = getUserMsgHandlerV22.n;
                IMSdkContext imSdkContext = getUserMsgHandlerV22.imSdkContext;
                long j = getUserMsgHandlerV22.i;
                int i = getUserMsgHandlerV22.d;
                boolean z4 = this.a;
                long j2 = getUserMsgHandlerV22.h;
                long j3 = getUserMsgHandlerV22.j;
                initMsgMonitor.getClass();
                Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
                if (initMsgMonitor.LIZJ == -1) {
                    initMsgMonitor.LIZJ = System.currentTimeMillis();
                }
                initMsgMonitor.LJFF = z4;
                initMsgMonitor.LJI = j;
                initMsgMonitor.LJII = i;
                initMsgMonitor.LJIIIIZZ = j2;
                initMsgMonitor.LJIIIZ = j3;
                initMsgMonitor.LJ = System.currentTimeMillis();
                initMsgMonitor.LJIIJJI = true;
                initMsgMonitor.LIZIZ(imSdkContext, 0.01f, true, false, "0");
                GetUserMsgHandlerV2.this.getObserverUtils().i3(GetUserMsgHandlerV2.this.d);
                GetUserMsgHandlerV2.this.getGetUserMsgHandlerV2MultiInstanceExt().a = true;
            }
            if (!z3) {
                ObserverUtils observerUtils2 = GetUserMsgHandlerV2.this.getObserverUtils();
                if (GetUserMsgHandlerV2.this.f.getReason() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                observerUtils2.l3(z, this.a);
            }
        }

        public AnonymousClass1(boolean z) {
            this.a = z;
        }
    }

    public final void e4(final int i) {
        MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14mI
            @Override // java.lang.Runnable
            public final void run() {
                GetUserMsgHandlerV2 getUserMsgHandlerV2 = this.a;
                int i2 = i;
                if (getUserMsgHandlerV2.f.getReason() != 8) {
                    getUserMsgHandlerV2.getIMClient().getBridge().onPullMsg(getUserMsgHandlerV2.d, i2);
                }
            }
        });
    }

    public final long I3(int i) {
        long jW3 = getSPUtils().w3(this.d, "im_get_user_v2_page_size");
        if (i == 0) {
            return jW3;
        }
        long j = jW3 + i;
        getSPUtils().A4(this.d, j, "im_get_user_v2_page_size");
        return j;
    }

    public final long J3(long j) {
        long jW3 = getSPUtils().w3(this.d, "im_get_user_v2_real_all_duration");
        if (j == 0) {
            return jW3;
        }
        long j2 = jW3 + j;
        getSPUtils().A4(this.d, j2, "im_get_user_v2_real_all_duration");
        return j2;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.get_user_message != null) {
            return true;
        }
        return false;
    }

    public static boolean R3(GetUserMessageResponseBody getUserMessageResponseBody) {
        List<ConversationRecentMessage> list;
        List<ConversationReadInfo> list2;
        List<MessageBody> list3;
        List<ConversationRecentMessage> list4;
        if (getUserMessageResponseBody == null) {
            return false;
        }
        GetRecentMessageRespBody getRecentMessageRespBody = getUserMessageResponseBody.messages;
        if (getRecentMessageRespBody != null && (list4 = getRecentMessageRespBody.messages) != null && list4.size() > 0) {
            return true;
        }
        GetCmdMessageRespBody getCmdMessageRespBody = getUserMessageResponseBody.cmd_messages;
        if (getCmdMessageRespBody != null && (list3 = getCmdMessageRespBody.messages) != null && list3.size() > 0) {
            return true;
        }
        Boolean bool = getUserMessageResponseBody.has_stranger_message;
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        ConversationReadInfoRespBody conversationReadInfoRespBody = getUserMessageResponseBody.read_info;
        if (conversationReadInfoRespBody != null && (list2 = conversationReadInfoRespBody.read_info) != null && list2.size() > 0) {
            return true;
        }
        ConsultGetConversationListResponseBody consultGetConversationListResponseBody = getUserMessageResponseBody.consult_messages;
        if (consultGetConversationListResponseBody == null || (list = consultGetConversationListResponseBody.messages) == null || list.size() <= 0) {
            return false;
        }
        return true;
    }

    public void X3(final GetUserMsgParams getUserMsgParams) {
        int i;
        CommonUtil commonUtil = getCommonUtil();
        int reason = getUserMsgParams.getReason();
        commonUtil.getClass();
        if (reason == 4) {
            i = 1;
        } else {
            i = 0;
        }
        this.c = i;
        if (getUserMsgParams.getReason() != 0) {
            long recentMsgInterval = getCloudConfig().getRecentMsgInterval() * 1000;
            long jUptimeMillis = SystemClock.uptimeMillis() - getGetUserMsgFreqUtils().a;
            if (recentMsgInterval > 0 && jUptimeMillis < recentMsgInterval) {
                if (getGetUserMsgFreqUtils().b) {
                    return;
                }
                GetUserMsgFreqUtils getUserMsgFreqUtils = getGetUserMsgFreqUtils();
                getUserMsgFreqUtils.b = true;
                getUserMsgFreqUtils.logi("The request is pending !!");
                executeDelay("GetUserMsgHandlerV2_pull", new C20413414nR(), new ITaskCallback() { // from class: X.14mB
                    @Override // com.bytedance.im.core.internal.task.ITaskCallback
                    public final void LLIIJI(Object obj) {
                        GetUserMsgHandlerV2 getUserMsgHandlerV2 = this.a;
                        GetUserMsgParams getUserMsgParams2 = getUserMsgParams;
                        getUserMsgHandlerV2.getClass();
                        C20408814mh c20408814mh = new C20408814mh(getUserMsgHandlerV2, getUserMsgParams2);
                        if (getUserMsgHandlerV2.getIMClient().getOptions().enableRequestAsync) {
                            getUserMsgHandlerV2.ensureInSubThread("GetUserMsgHandlerV2_triggerPull", c20408814mh, null);
                        } else {
                            c20408814mh.LJLJLLL();
                        }
                    }
                }, recentMsgInterval - jUptimeMillis);
                return;
            }
        }
        C20408814mh c20408814mh = new C20408814mh(this, getUserMsgParams);
        if (getIMClient().getOptions().enableRequestAsync) {
            ensureInSubThread("GetUserMsgHandlerV2_triggerPull", c20408814mh, null);
        } else {
            c20408814mh.LJLJLLL();
        }
    }

    public final void U3(ProcessRecentResult processRecentResult) {
        HashSet hashSet = new HashSet();
        for (Conversation conversation : processRecentResult.LIZ) {
            String conversationId = conversation.getConversationId();
            hashSet.add(conversationId);
            T3(conversationId, conversation, (List) ((LinkedHashMap) processRecentResult.LJ).get(conversationId), (Integer) ((HashMap) processRecentResult.LIZLLL).get(conversationId), processRecentResult);
            if (conversation.getLocalKV() != null && !conversation.getLocalKV().containsKey("has_check_duplicate_short_id")) {
                CheckDuplicateShortIdUtils checkDuplicateShortIdUtils = getCheckDuplicateShortIdUtils();
                checkDuplicateShortIdUtils.getClass();
                if (ImSdkHighFreqSqlOpt2AB.LIZ(checkDuplicateShortIdUtils.imSdkContext)) {
                    continue;
                } else {
                    synchronized (checkDuplicateShortIdUtils.a) {
                        checkDuplicateShortIdUtils.a.add(conversation);
                    }
                }
            }
        }
        for (String str : processRecentResult.LIZIZ) {
            if (!hashSet.contains(str)) {
                T3(str, null, (List) ((LinkedHashMap) processRecentResult.LJ).get(str), null, processRecentResult);
            }
        }
        if (!((ArrayList) processRecentResult.LJFF).isEmpty()) {
            getIMClient().getBridge().onLocalPush(processRecentResult.LJFF);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0090 A[LOOP:0: B:24:0x008a->B:26:0x0090, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d4(com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2.FetchResult r8) {
        /*
            r7 = this;
            com.bytedance.im.core.client.IMEnterListMobHelper r2 = r7.getEnterListMober()
            long r0 = java.lang.System.currentTimeMillis()
            r2.setFinishRequestTime(r0)
            com.bytedance.im.core.client.IMEnterListMobHelper r1 = r7.getEnterListMober()
            boolean r0 = r8.LIZ()
            r1.setHasMore(r0)
            com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2$ProcessRecentResult r0 = r8.LJII
            if (r0 != 0) goto L4a
            com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2$ProcessRecentResult r0 = r8.LJIIIIZZ
            if (r0 != 0) goto L6b
            r5 = 0
            r4 = 0
        L20:
            com.bytedance.im.core.client.IMEnterListMobHelper r0 = r7.getEnterListMober()
            r0.tryTriggerMob()
            com.bytedance.im.core.internal.utils.CommonUtil r1 = r7.getCommonUtil()
            com.bytedance.im.core.client.GetUserMsgParams r0 = r7.f
            int r0 = r0.getReason()
            r1.getClass()
            java.lang.String r3 = com.bytedance.im.core.internal.utils.CommonUtil.k3(r0)
            com.bytedance.im.core.dependency.IClientBridge r1 = r7.getBridge()
            com.bytedance.im.core.client.GetUserMsgParams r0 = r7.f
            int r2 = r0.getReason()
            boolean r6 = r8.LIZ()
            r1.onRecentLinkEnd(r2, r3, r4, r5, r6)
            return
        L4a:
            java.util.Map<java.lang.String, java.util.List<com.bytedance.im.core.model.Message>> r0 = r0.LJ
            if (r0 == 0) goto L6b
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.util.Collection r0 = r0.values()
            java.util.Iterator r1 = r0.iterator()
            r5 = 0
        L59:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r1.next()
            java.util.List r0 = (java.util.List) r0
            int r0 = r0.size()
            int r5 = r5 + r0
            goto L59
        L6b:
            r4 = 0
            r5 = 0
            goto L78
        L6e:
            com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2$ProcessRecentResult r0 = r8.LJII
            java.util.Set<com.bytedance.im.core.model.Conversation> r0 = r0.LIZ
            if (r0 == 0) goto L9c
            int r4 = r0.size()
        L78:
            com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2$ProcessRecentResult r0 = r8.LJIIIIZZ
            if (r0 == 0) goto L9e
            java.util.Map<java.lang.String, java.util.List<com.bytedance.im.core.model.Message>> r0 = r0.LJ
            if (r0 == 0) goto L9e
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.util.Collection r0 = r0.values()
            java.util.Iterator r1 = r0.iterator()
        L8a:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L9e
            java.lang.Object r0 = r1.next()
            java.util.List r0 = (java.util.List) r0
            int r0 = r0.size()
            int r5 = r5 + r0
            goto L8a
        L9c:
            r4 = 0
            goto L78
        L9e:
            com.bytedance.im.core.client.IMEnterListMobHelper r2 = r7.getEnterListMober()
            long r0 = (long) r5
            r2.setRequestMsgSize(r0)
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2.d4(com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2$FetchResult):void");
    }

    public final void Z3(final GetUserMsgParams getUserMsgParams) {
        boolean z;
        CommonUtil commonUtil = getCommonUtil();
        int reason = getUserMsgParams.getReason();
        commonUtil.getClass();
        final String strK3 = CommonUtil.k3(reason);
        if (getTaskCheckerManager().d.LIZJ(Integer.valueOf(this.d))) {
            if (getIMClient().getOptions().allowDBReconstructExp && getUserMsgParams.getReason() == 0) {
                DBRepairModelDelegate dBRepairModelDelegate = getDBRepairModelDelegate();
                if (dBRepairModelDelegate.h3()) {
                    z = dBRepairModelDelegate.getSplitDBRepairModel().i;
                } else {
                    z = dBRepairModelDelegate.getDBRepairModel().f;
                }
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("source:");
                    sb.append(strK3);
                    sb.append(", inbox:");
                    sb.append(this.d);
                    sb.append(", already doing, but reconstruct need");
                    logi(StringBuilderCache.release(sb));
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("source:");
            sb2.append(strK3);
            sb2.append(", inbox:");
            sb2.append(this.d);
            sb2.append(", already doing, return");
            logi(StringBuilderCache.release(sb2));
            return;
        }
        try {
            getGetUserMsgHandlerV2MultiInstanceExt().b = Integer.valueOf(getUserMsgParams.getReason());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.get2", "pulloc4inn", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.f = getUserMsgParams;
        SystemClock.uptimeMillis();
        InitMsgMonitor initMsgMonitor = this.n;
        int reason2 = this.f.getReason();
        boolean z2 = getGetUserMsgHandlerV2MultiInstanceExt().a;
        initMsgMonitor.getClass();
        if (reason2 == 0 && !z2 && InitMsgMonitor.LJIILIIL == null) {
            InitMsgMonitor.LJIILIIL = initMsgMonitor;
        }
        GetUserMsgMonitor getUserMsgMonitor = this.k;
        int i = this.d;
        int reason3 = this.f.getReason();
        getUserMsgMonitor.logi("onStartPull()");
        if (reason3 == 0) {
            Set<String> set = GetUserMsgMonitor.f7868m;
            set.add("puller_wakeup_pull");
            set.add("puller_wakeup_pull_cmd");
            set.add("puller_wakeup_pull_all");
        }
        getUserMsgMonitor.b = i;
        getUserMsgMonitor.c = SystemClock.uptimeMillis();
        getStrangerManager().g3(new Runnable() { // from class: X.14mp
            @Override // java.lang.Runnable
            public final void run() {
                this.a.F3(getUserMsgParams, strK3);
            }
        });
        getBridge().onRecentLinkStart(getUserMsgParams.getReason(), strK3);
    }

    public GetUserMsgHandlerV2(IMSdkContext iMSdkContext, int i) {
        this(iMSdkContext, i, null);
        if (useOldMixChain()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("should not reach here when use old mix chain from ");
            sb.append(Log.getStackTraceString(new Exception()));
            loge(StringBuilderCache.release(sb));
        }
    }

    public final void N3(final RequestItem requestItem, final FetchResult fetchResult) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seqId:");
        sb.append(requestItem.a);
        logi(StringBuilderCache.release(sb));
        GetRecentMessageRespBody getRecentMessageRespBody = requestItem.e.body.get_user_message.messages;
        if (getRecentMessageRespBody == null) {
            fetchResult.LIZ = null;
        } else {
            W3(getRecentMessageRespBody, fetchResult);
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14m5
                @Override // java.lang.Runnable
                public final void run() {
                    GetUserMsgHandlerV2 getUserMsgHandlerV2 = this.a;
                    RequestItem requestItem2 = requestItem;
                    GetUserMsgHandlerV2.FetchResult fetchResult2 = fetchResult;
                    getUserMsgHandlerV2.getClass();
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("seqId:");
                    sb2.append(requestItem2.a);
                    sb2.append(", result:");
                    sb2.append(fetchResult2.LJII);
                    getUserMsgHandlerV2.logi(StringBuilderCache.release(sb2));
                    getUserMsgHandlerV2.U3(fetchResult2.LJII);
                    SystemClock.uptimeMillis();
                    GetUserMsgMonitor getUserMsgMonitor = getUserMsgHandlerV2.k;
                    getUserMsgMonitor.f.LJ += SystemClock.uptimeMillis() - jUptimeMillis;
                }
            });
        }
    }

    public final void S3(Message message, Map<String, String> filterLocalExt) {
        IMConversationDaoReadDelegate iMConversationDaoReadDelegate = getIMConversationDaoReadDelegate();
        String conversationId = message.getConversationId();
        message.getConversationType();
        Conversation conversationK3 = iMConversationDaoReadDelegate.k3(conversationId);
        IAspectWrapper.FilterMsgParam.Builder builder = new IAspectWrapper.FilterMsgParam.Builder();
        builder.LIZ = conversationK3;
        builder.LIZIZ = message;
        Intrinsics.checkNotNullParameter(filterLocalExt, "filterLocalExt");
        builder.LIZJ = filterLocalExt;
        builder.LIZLLL = "GetUserMsgHandlerV2.msgFilter";
        getAspectWrapper().K0(new IAspectWrapper$FilterMsgParam$Builder$build$1(builder));
    }

    public final void O3(RequestItem requestItem, FetchResult fetchResult) {
        String str;
        Boolean bool = requestItem.e.body.get_user_message.has_stranger_message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seqId:");
        sb.append(requestItem.a);
        sb.append(", hasMoreStrange:");
        sb.append(bool);
        logi(StringBuilderCache.release(sb));
        if (getCommonUtil().isStrangerSyncOptimization() && bool != null && bool.booleanValue()) {
            GetRecentStrangerHandlerMultiInstanceExt getRecentStrangerHandlerMultiInstanceExt = getGetRecentStrangerHandlerMultiInstanceExt();
            int i = this.d;
            CommonUtil commonUtil = getCommonUtil();
            int reason = this.f.getReason();
            commonUtil.getClass();
            if (reason != 0) {
                if (reason != 3) {
                    if (reason != 4) {
                        str = "unknown";
                    } else {
                        str = "manual";
                    }
                } else {
                    str = "net";
                }
            } else {
                str = "code_up";
            }
            getRecentStrangerHandlerMultiInstanceExt.h3(i, str);
        }
    }

    public final void b4(List<HintInfo> list, Map<String, String> map) {
        if (list != null && !CollectionUtils.LIZ(list)) {
            for (HintInfo hintInfo : list) {
                String strZ0 = getAspectWrapper().z0(String.valueOf(hintInfo.hint_type));
                if (!TextUtils.isEmpty(strZ0)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(hintInfo.hint_type);
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(hintInfo.hint_string);
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(hintInfo.end_time);
                    ((HashMap) map).put(strZ0, StringBuilderCache.release(sb));
                }
            }
        }
    }

    public final void L3(final RequestItem requestItem, final FetchResult fetchResult) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleConsultResponse, seqId:");
        sb.append(requestItem.a);
        logi(StringBuilderCache.release(sb));
        ConsultGetConversationListResponseBody consultGetConversationListResponseBody = requestItem.e.body.get_user_message.consult_messages;
        ISQLiteDatabase iSQLiteDatabaseG3 = null;
        if (consultGetConversationListResponseBody == null) {
            fetchResult.LIZLLL = null;
            return;
        }
        ProcessRecentResult processRecentResult = new ProcessRecentResult();
        fetchResult.LJIIIIZZ = processRecentResult;
        boolean z = false;
        try {
            try {
                iSQLiteDatabaseG3 = getTransactionDelegate().g3("GetUserMsgHandlerV2.processRecent()");
                c4(consultGetConversationListResponseBody.inbox_type.intValue(), processRecentResult, consultGetConversationListResponseBody.messages);
                z = true;
                g4(consultGetConversationListResponseBody.inbox_type.intValue(), fetchResult, consultGetConversationListResponseBody.next_version);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.get2", "prcon24", "java/lang/Exception", ProfileManager.VERSION);
                loge("handleResponse saveMessage error", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
                getIMPerfMonitor().V3(4, e);
                if (getSPUtils().Y4(consultGetConversationListResponseBody.inbox_type.intValue())) {
                    g4(consultGetConversationListResponseBody.inbox_type.intValue(), fetchResult, consultGetConversationListResponseBody.next_version);
                } else {
                    loge("processConsult forbid to update version");
                }
            }
            getTransactionDelegate().h3(iSQLiteDatabaseG3, "GetUserMsgHandlerV2.processRecent()", z);
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14m4
                @Override // java.lang.Runnable
                public final void run() {
                    GetUserMsgHandlerV2 getUserMsgHandlerV2 = this.a;
                    RequestItem requestItem2 = requestItem;
                    GetUserMsgHandlerV2.FetchResult fetchResult2 = fetchResult;
                    getUserMsgHandlerV2.getClass();
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("seqId:");
                    sb2.append(requestItem2.a);
                    sb2.append(", result:");
                    sb2.append(fetchResult2.LJIIIIZZ);
                    getUserMsgHandlerV2.logi(StringBuilderCache.release(sb2));
                    getUserMsgHandlerV2.U3(fetchResult2.LJIIIIZZ);
                    SystemClock.uptimeMillis();
                    GetUserMsgMonitor getUserMsgMonitor = getUserMsgHandlerV2.k;
                    getUserMsgMonitor.i.LJ += SystemClock.uptimeMillis() - jUptimeMillis;
                }
            });
        } catch (Throwable th) {
            getTransactionDelegate().h3(iSQLiteDatabaseG3, "GetUserMsgHandlerV2.processRecent()", z);
            throw th;
        }
    }

    public final void M3(RequestItem requestItem, FetchResult fetchResult) {
        ConversationReadInfoRespBody conversationReadInfoRespBody = requestItem.e.body.get_user_message.read_info;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seqId:");
        sb.append(requestItem.a);
        sb.append(" readInfo: ");
        sb.append(conversationReadInfoRespBody);
        logi(StringBuilderCache.release(sb));
        if (conversationReadInfoRespBody == null) {
            fetchResult.LIZIZ = null;
            return;
        }
        List<ConversationReadInfo> list = conversationReadInfoRespBody.read_info;
        if (list != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("processMarkReadAsync() conversationReadInfoList.size(): ");
            sb2.append(list.size());
            logi(StringBuilderCache.release(sb2));
            long jUptimeMillis = SystemClock.uptimeMillis();
            for (ConversationReadInfo conversationReadInfo : list) {
                getCommandMessageHandler().C3(conversationReadInfo.ConversationId, -1, conversationReadInfo.read_index.longValue(), conversationReadInfo.read_index_v2.longValue(), conversationReadInfo.read_badge_count.intValue(), conversationReadInfo.mute_read_badge_count_infos, conversationReadInfo.conv_unread_union, conversationReadInfo.thread_read_badge_count_info, true);
            }
            GetUserMsgMonitor getUserMsgMonitor = this.k;
            getUserMsgMonitor.h.LJFF += list.size();
            GetUserMsgMonitor getUserMsgMonitor2 = this.k;
            getUserMsgMonitor2.h.LIZJ += SystemClock.uptimeMillis() - jUptimeMillis;
            Long l = conversationReadInfoRespBody.next_version;
            getGetUserMsgHandlerV2MultiInstanceExt().g3(this.d, l);
            fetchResult.LIZIZ = l;
            MarkReadVersionRangeManager markReadVersionRangeManager = getMarkReadVersionRangeManager();
            markReadVersionRangeManager.h3(new Range(1L, l.longValue()));
            markReadVersionRangeManager.j3();
            markReadVersionRangeManager.q3(this.d);
            Boolean bool = conversationReadInfoRespBody.has_more;
            if (bool == null || !bool.booleanValue()) {
                fetchResult.LIZIZ = null;
            }
        }
    }

    public final void P3(RequestItem requestItem, FetchResult fetchResult) {
        long j;
        ConversationReadInfoRespBody conversationReadInfoRespBody = requestItem.e.body.get_user_message.thread_read_info;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleThreadReadResponse seqId=");
        sb.append(requestItem.a);
        sb.append(", readInfo=");
        sb.append(conversationReadInfoRespBody);
        logi(StringBuilderCache.release(sb));
        if (conversationReadInfoRespBody == null) {
            fetchResult.LJFF = null;
            return;
        }
        List<ConversationReadInfo> list = conversationReadInfoRespBody.read_info;
        loge("processThreadReadAsync()");
        if (list != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("processThreadReadAsync() conversationReadInfoList.size(): ");
            sb2.append(list.size());
            loge(StringBuilderCache.release(sb2));
            long jUptimeMillis = SystemClock.uptimeMillis();
            for (ConversationReadInfo conversationReadInfo : list) {
                getCommandMessageHandler().C3(conversationReadInfo.ConversationId, -1, conversationReadInfo.read_index.longValue(), conversationReadInfo.read_index_v2.longValue(), conversationReadInfo.read_badge_count.intValue(), conversationReadInfo.mute_read_badge_count_infos, conversationReadInfo.conv_unread_union, conversationReadInfo.thread_read_badge_count_info, true);
            }
            GetUserMsgMonitor getUserMsgMonitor = this.k;
            getUserMsgMonitor.h.LJFF += list.size();
            GetUserMsgMonitor getUserMsgMonitor2 = this.k;
            getUserMsgMonitor2.h.LIZJ += SystemClock.uptimeMillis() - jUptimeMillis;
            Long l = conversationReadInfoRespBody.next_version;
            ThreadReadVersionRangeManager threadReadVersionManager = getThreadReadVersionManager();
            ArrayList<Range> arrayListM3 = threadReadVersionManager.m3(this.d);
            long jLongValue = -1;
            if (!arrayListM3.isEmpty()) {
                j = arrayListM3.get(0).end;
            } else {
                j = -1;
            }
            if (l != null) {
                jLongValue = l.longValue();
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("updateThreadReadVersion serverVersion=");
            sb3.append(jLongValue);
            sb3.append(", localVersion=");
            sb3.append(j);
            sb3.append(", localRangeList=");
            sb3.append(arrayListM3);
            logi(StringBuilderCache.release(sb3));
            if (jLongValue > j) {
                threadReadVersionManager.h3(new Range(1L, jLongValue));
                threadReadVersionManager.j3();
                threadReadVersionManager.q3(this.d);
                fetchResult.LJFF = Long.valueOf(jLongValue);
            } else {
                fetchResult.LJFF = null;
            }
            Boolean bool = conversationReadInfoRespBody.has_more;
            if (bool == null || !bool.booleanValue()) {
                fetchResult.LJFF = null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
    
        if (r2 != null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q3(final com.bytedance.im.core.internal.queue.RequestItem r12, final com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2.FetchResult r13) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2.Q3(com.bytedance.im.core.internal.queue.RequestItem, com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2$FetchResult):void");
    }

    public void V3(RequestItem requestItem, FetchResult fetchResult) {
        boolean z;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecentAndConsultResultEnd2 fetchResult: ");
        sb.append(fetchResult);
        logi(StringBuilderCache.release(sb));
        GetRecentMessageRespBody getRecentMessageRespBody = requestItem.e.body.get_user_message.messages;
        ConsultGetConversationListResponseBody consultGetConversationListResponseBody = requestItem.e.body.get_user_message.consult_messages;
        GetRecentMessageRespBody getRecentMessageRespBody2 = requestItem.e.body.get_user_message.thread_messages;
        if (getRecentMessageRespBody == null || ((bool3 = getRecentMessageRespBody.has_more) != null && !bool3.booleanValue())) {
            fetchResult.LIZ = null;
        }
        if (consultGetConversationListResponseBody == null || ((bool2 = consultGetConversationListResponseBody.has_more) != null && !bool2.booleanValue())) {
            fetchResult.LIZLLL = null;
        }
        if (getRecentMessageRespBody2 == null || ((bool = getRecentMessageRespBody2.has_more) != null && !bool.booleanValue())) {
            fetchResult.LJ = null;
        }
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z2 = false;
        if ((!context.isPigeon()) && getIMClient().getOptions().pullConversationMode == 1) {
            if (!ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                WaitChecker waitChecker = getWaitChecker();
                if (this.f.getReason() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                waitChecker.n3(z);
            } else {
                getWaitChecker().o3();
            }
        }
        if (fetchResult.LIZ == null && fetchResult.LIZLLL == null && fetchResult.LJ == null && !this.f7844m) {
            IMSdkContext context2 = this.imSdkContext;
            Intrinsics.checkNotNullParameter(context2, "context");
            if (!(!context2.isPigeon()) && getIMClient().getOptions().pullConversationMode == 1) {
                if (!ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                    WaitChecker waitChecker2 = getWaitChecker();
                    if (this.f.getReason() == 0) {
                        z2 = true;
                    }
                    waitChecker2.n3(z2);
                } else {
                    getWaitChecker().o3();
                }
            }
            n3(Boolean.TRUE);
            getIMHandlerCenter().postRunnable(new AnonymousClass1(true));
            e4(100);
            this.f7844m = true;
        }
        if (!fetchResult.LIZ()) {
            e4(5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        if (r2 != null) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void W3(com.bytedance.im.core.proto.GetRecentMessageRespBody r12, com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2.FetchResult r13) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2.W3(com.bytedance.im.core.proto.GetRecentMessageRespBody, com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2$FetchResult):void");
    }

    public final void f4(Long l, Long l2) {
        if (l == null) {
            return;
        }
        if (getCmdVersionRangeManager().m3(this.d).isEmpty()) {
            if (l.longValue() >= 1) {
                getCmdVersionRangeManager().h3(new Range(1L, l.longValue() - 1));
            } else {
                getCmdVersionRangeManager().h3(new Range(0L, 0L));
            }
        }
        CmdExecutedVersionRangeManager cmdExecutedVersionRangeManager = (CmdExecutedVersionRangeManager) getInstance(CmdExecutedVersionRangeManager.class);
        if (cmdExecutedVersionRangeManager.g3().isEmpty() && l.longValue() >= 1) {
            cmdExecutedVersionRangeManager.i3(new Range(1L, l.longValue() - 1));
            cmdExecutedVersionRangeManager.j3();
        }
        SPUtils sPUtils = getSPUtils();
        String strG4 = sPUtils.g4(1, "last_check_cmd_integrity_version");
        long j = sPUtils.a.getLong(strG4, 0L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils getLastCheckCmdIntegrityVersion key=");
        sb.append(strG4);
        sb.append(", value=");
        sb.append(j);
        sPUtils.logi(StringBuilderCache.release(sb));
        if (j < 1 && l.longValue() > 0) {
            SPUtils sPUtils2 = getSPUtils();
            long jLongValue = l.longValue() - 1;
            String strG42 = sPUtils2.g4(1, "last_check_cmd_integrity_version");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMSDK_SPUtils setLastCheckCmdIntegrityVersion key=");
            sb2.append(strG42);
            sb2.append(", value=");
            sb2.append(jLongValue);
            sPUtils2.logi(StringBuilderCache.release(sb2));
            sPUtils2.a.putLong(strG42, Long.valueOf(jLongValue));
        }
        if (getSPUtils().A3() < 1 && l.longValue() > 0) {
            getSPUtils().F4(l.longValue() - 1);
        }
        CmdAsyncExecutedVersionRangeManager cmdAsyncExecutedVersionRangeManager = getCmdAsyncExecutedVersionRangeManager();
        if (cmdAsyncExecutedVersionRangeManager.g3().isEmpty() && l.longValue() >= 1) {
            cmdAsyncExecutedVersionRangeManager.h3(new Range(1L, l.longValue() - 1));
            cmdAsyncExecutedVersionRangeManager.i3();
        }
        if (getSPUtils().z3() < 1 && l.longValue() > 0) {
            getSPUtils().E4(l.longValue() - 1);
        }
        CmdMsgChainV2ExecuteVersionRangeManager cmdMsgChainV2ExecuteVersionRangeManager = getCmdMsgChainV2ExecuteVersionRangeManager();
        int i = this.d;
        synchronized (cmdMsgChainV2ExecuteVersionRangeManager) {
            if (l2 != null) {
                l2.longValue();
                if (!IMSdkCmdV2ArchOpAB.LIZ(cmdMsgChainV2ExecuteVersionRangeManager.imSdkContext)) {
                    return;
                }
                if (l2.longValue() < 2) {
                    return;
                }
                if (cmdMsgChainV2ExecuteVersionRangeManager.j3(i).ranges.isEmpty()) {
                    cmdMsgChainV2ExecuteVersionRangeManager.j3(i).merge(new Range(1L, l2.longValue() - 1));
                    cmdMsgChainV2ExecuteVersionRangeManager.n3(i);
                    long jLongValue2 = l2.longValue();
                    cmdMsgChainV2ExecuteVersionRangeManager.getSPUtils().X4(i, Long.valueOf(jLongValue2), cmdMsgChainV2ExecuteVersionRangeManager.p3("cmd_message_chain_v2_integrity_last_check_index"));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void F3(com.bytedance.im.core.client.GetUserMsgParams r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2.F3(com.bytedance.im.core.client.GetUserMsgParams, java.lang.String):void");
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public void x3(RequestItem requestItem, Runnable runnable) {
        boolean z;
        getInitCostMonitor().setFinishRequestTime(System.currentTimeMillis());
        this.i++;
        this.h += SystemClock.uptimeMillis() - this.g;
        this.k.j3();
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResponse() start seqId: ");
        sb.append(requestItem.a);
        sb.append(" isItemSuccess: ");
        sb.append(z);
        sb.append(" logid: ");
        sb.append(requestItem.LJLLI());
        logi(StringBuilderCache.release(sb));
        ConversationCheckEventUtils conversationCheckEventUtils = getConversationCheckEventUtils();
        String strLJLLI = requestItem.LJLLI();
        conversationCheckEventUtils.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("logId: ");
        sb2.append(strLJLLI);
        conversationCheckEventUtils.logi(StringBuilderCache.release(sb2));
        if (!z) {
            getTaskCheckerManager().d.LIZLLL(Integer.valueOf(this.d));
            Boolean bool = Boolean.FALSE;
            n3(bool);
            getIMHandlerCenter().postRunnable(new AnonymousClass1(false));
            long jI3 = I3(0);
            this.k.g3(false, requestItem, 0L, this.f.getReason(), jI3);
            this.k.i3(this.f.getReason(), jI3, false);
            logi("getUserMsgReportOptEnable handleResponse() failed!");
            GetUserMsgV2Monitor getUserMsgV2Monitor = this.l;
            if (getUserMsgV2Monitor != null) {
                getUserMsgV2Monitor.g3(false, null);
                this.l = null;
                GetUserMsgParams getUserMsgParams = this.f;
                if (getUserMsgParams != null && getUserMsgParams.getCallback() != null) {
                    this.f.getCallback().invoke(bool, bool);
                }
            }
            e4(7);
            InitMsgMonitor initMsgMonitor = this.n;
            IMSdkContext iMSdkContext = this.imSdkContext;
            String from = this.f.getFrom();
            initMsgMonitor.getClass();
            InitMsgMonitor.LIZ(iMSdkContext, null, from);
            return;
        }
        KtUtils.LIZ(requestItem);
        FetchResult fetchResult = new FetchResult();
        GetUserMessageRequestBody getUserMessageRequestBody = requestItem.d.body.get_user_message;
        if (getUserMessageRequestBody.stranger_version != null) {
            O3(requestItem, fetchResult);
        }
        if (getUserMessageRequestBody.consult_version != null) {
            L3(requestItem, fetchResult);
        }
        if (getUserMessageRequestBody.version != null) {
            N3(requestItem, fetchResult);
        }
        if (getUserMessageRequestBody.read_version != null) {
            M3(requestItem, fetchResult);
        }
        if (getUserMessageRequestBody.thread_version != null) {
            Q3(requestItem, fetchResult);
        }
        if (getUserMessageRequestBody.thread_read_version != null) {
            P3(requestItem, fetchResult);
        }
        Long l = getUserMessageRequestBody.cmd_index;
        if (l != null) {
            K3(requestItem, fetchResult, l.longValue());
        }
        getCmdChainV1MigrateV2Helper().n3(requestItem);
        CmdMessageChainV2Helper cmdMessageChainV2Helper = getCmdMessageChainV2Helper();
        this.f.getReason();
        cmdMessageChainV2Helper.h3(requestItem, fetchResult);
        getRecentCmdConvHelper().h3(requestItem);
        InitMsgMonitor initMsgMonitor2 = this.n;
        IMSdkContext iMSdkContext2 = this.imSdkContext;
        String from2 = this.f.getFrom();
        initMsgMonitor2.getClass();
        InitMsgMonitor.LIZ(iMSdkContext2, requestItem, from2);
        V3(requestItem, fetchResult);
        d4(fetchResult);
        long jI32 = I3(1);
        this.k.g3(true, requestItem, J3(SystemClock.uptimeMillis() - this.g), this.f.getReason(), jI32);
        this.k.i3(this.f.getReason(), jI32, true);
        GetUserMsgV2Monitor getUserMsgV2Monitor2 = this.l;
        if (getUserMsgV2Monitor2 != null) {
            getUserMsgV2Monitor2.g3(true, requestItem.e.body.get_user_message);
            this.l = null;
            GetUserMsgParams getUserMsgParams2 = this.f;
            if (getUserMsgParams2 != null && getUserMsgParams2.getCallback() != null) {
                this.f.getCallback().invoke(Boolean.TRUE, Boolean.valueOf(R3(requestItem.e.body.get_user_message)));
            }
        }
        boolean zLIZ = fetchResult.LIZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("handleResponse() end seqId: ");
        sb3.append(requestItem.a);
        sb3.append(" hasMore: ");
        sb3.append(zLIZ);
        sb3.append(" versions: ");
        sb3.append(fetchResult);
        sb3.append(" body:");
        sb3.append(requestItem.e.body);
        logi(StringBuilderCache.release(sb3));
        if (zLIZ) {
            logi("load More~");
            a4(null, this.e, fetchResult.LIZ, null, fetchResult.LIZIZ, fetchResult.LIZJ, fetchResult.LIZLLL, fetchResult.LJ, fetchResult.LJFF, fetchResult.LJI);
            return;
        }
        this.j = System.currentTimeMillis();
        if (isPigeon()) {
            this.imSdkContext.LJIIZILJ().h3();
        }
        getTaskCheckerManager().d.LIZLLL(Integer.valueOf(this.d));
        getSPUtils().A4(this.d, 0L, "im_get_user_v2_real_all_duration");
        getSPUtils().A4(this.d, 0L, "im_get_user_v2_page_size");
        logi("load end~");
    }

    public GetUserMsgHandlerV2(IMSdkContext iMSdkContext, int i, IRequestListener<Boolean> iRequestListener) {
        super(IMCMD.GET_USER_MESSAGE.getValue(), iMSdkContext, iRequestListener);
        this.h = 0L;
        this.i = 0L;
        this.j = 0L;
        this.f7844m = false;
        this.o = -1L;
        this.n = new InitMsgMonitor(getIMClient().appStartTime, getIMClient().loginTime);
        this.k = new GetUserMsgMonitor(iMSdkContext);
        this.l = new GetUserMsgV2Monitor(iMSdkContext);
        this.d = i;
    }

    public final void G3(int i, List<MessageBody> list, Map<String, String> map) {
        Message message;
        Iterator<MessageBody> it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            SaveMsgResult saveMsgResultP3 = getNewMsgNotifyHandlerMultiInstanceExt().p3(i, it.next(), false, new Pair<>("s:msg_get_by_pull", String.valueOf(System.currentTimeMillis())), 4);
            if (saveMsgResultP3 != null && (message = saveMsgResultP3.message) != null) {
                i2++;
                S3(message, map);
            }
        }
        GetUserMsgMonitor getUserMsgMonitor = this.k;
        if (i == 2) {
            getUserMsgMonitor.i.LIZIZ += i2;
        } else {
            getUserMsgMonitor.f.LIZIZ += i2;
        }
    }

    public final void g4(int i, FetchResult fetchResult, Long l) {
        long jLongValue;
        long jM3 = getSPUtils().m3(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateConsultVersion serverVersion: ");
        long jLongValue2 = -1;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        sb.append(jLongValue);
        sb.append(", local:");
        sb.append(jM3);
        loge(StringBuilderCache.release(sb));
        if (l != null && l.longValue() > jM3) {
            getSPUtils().q4(i, l.longValue());
            fetchResult.LIZLLL = l;
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateConsultVersion version invalid, next:");
        if (l != null) {
            jLongValue2 = l.longValue();
        }
        sb2.append(jLongValue2);
        sb2.append(", local:");
        sb2.append(jM3);
        loge(StringBuilderCache.release(sb2));
        fetchResult.LIZLLL = null;
    }

    public final void K3(RequestItem requestItem, FetchResult fetchResult, long j) {
        Long l;
        final long j2;
        Integer numValueOf;
        long jLongValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seqId:");
        sb.append(requestItem.a);
        logi(StringBuilderCache.release(sb));
        final GetCmdMessageRespBody getCmdMessageRespBody = requestItem.e.body.get_user_message.cmd_messages;
        if (getCmdMessageRespBody == null) {
            fetchResult.LIZJ = null;
            return;
        }
        if (getCmdMessageRespBody.messages != null) {
            String str = requestItem.e.log_id;
            List<MessageBody> list = getCmdMessageRespBody.messages;
            if (list != null && list.size() > 0) {
                CmdReceivedVersionRangeManager cmdReceivedVersionRangeManager = getCmdReceivedVersionRangeManager();
                CheckCmdReceivedCompleteInfo checkCmdReceivedCompleteInfoG3 = cmdReceivedVersionRangeManager.g3();
                for (MessageBody messageBody : list) {
                    CommandMessageHandler commandMessageHandler = getCommandMessageHandler();
                    if (commandMessageHandler.z3(messageBody)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("command message add to received range: ");
                        sb2.append(messageBody.cmd_message_index);
                        sb2.append(" msg type ");
                        sb2.append(messageBody.message_type);
                        commandMessageHandler.logi(StringBuilderCache.release(sb2));
                        commandMessageHandler.getCmdReceivedVersionRangeManager().m3(messageBody.cmd_message_index);
                        commandMessageHandler.getCmdPerformanceManager().h3(5, messageBody);
                    }
                }
                CheckCmdReceivedCompleteInfo checkCmdReceivedCompleteInfoG32 = cmdReceivedVersionRangeManager.g3();
                if (!checkCmdReceivedCompleteInfoG32.LIZ && checkCmdReceivedCompleteInfoG3.LIZ) {
                    ArrayList arrayList = new ArrayList();
                    for (MessageBody messageBody2 : list) {
                        arrayList.add(new Pair(messageBody2.cmd_message_index, messageBody2.message_type));
                    }
                    getIMPerfMonitor().p3(new CmdNotCompleteInfo(true, true, false, arrayList.toString(), getCmdMessageRespBody.next_cmd_index, Long.valueOf(getSPUtils().l3(this.d)), Long.valueOf(this.o), -1L, str, checkCmdReceivedCompleteInfoG3, checkCmdReceivedCompleteInfoG32));
                }
            }
            final IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
            final String strLJLLI = requestItem.LJLLI();
            iMPerfMonitor.logi("start handler monitorCmdReceive");
            if (j == -1) {
                j2 = 0;
            } else {
                j2 = j;
            }
            iMPerfMonitor.execute("monitorCmdReceive", new ITaskRunnable() { // from class: X.14m3
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    Long l2;
                    IMPerfMonitor iMPerfMonitor2 = iMPerfMonitor;
                    GetCmdMessageRespBody getCmdMessageRespBody2 = getCmdMessageRespBody;
                    long j3 = j2;
                    String str2 = strLJLLI;
                    iMPerfMonitor2.getClass();
                    Long l3 = getCmdMessageRespBody2.next_cmd_index;
                    if (l3 != null) {
                        int iLongValue = (int) (l3.longValue() - j3);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("the server next cmd index ");
                        sb3.append(l3);
                        sb3.append(" local cmd index ");
                        sb3.append(j3);
                        sb3.append(" logId ");
                        sb3.append(str2);
                        iMPerfMonitor2.logi(StringBuilderCache.release(sb3));
                        if (iLongValue > 0) {
                            List<MessageBody> list2 = getCmdMessageRespBody2.messages;
                            if (list2 == null) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("message list is null, report logId ");
                                sb4.append(str2);
                                iMPerfMonitor2.logi(StringBuilderCache.release(sb4));
                                iMPerfMonitor2.k3(iLongValue, "count_not_match", l3.longValue(), "", j3, 0, str2);
                                return null;
                            }
                            int size = list2.size();
                            if (size == 0) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("server resp result 0, report logId ");
                                sb5.append(str2);
                                iMPerfMonitor2.logi(StringBuilderCache.release(sb5));
                                iMPerfMonitor2.k3(iLongValue, "count_not_match", l3.longValue(), "", j3, 0, str2);
                                return null;
                            }
                            if (size != iLongValue) {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("count not match, report logId ");
                                sb6.append(str2);
                                iMPerfMonitor2.logi(StringBuilderCache.release(sb6));
                                iMPerfMonitor2.k3(iLongValue, "count_not_match", l3.longValue(), "", j3, size, str2);
                                return null;
                            }
                            Long l4 = 0L;
                            StringBuilder sb7 = new StringBuilder();
                            boolean z = true;
                            int i = 0;
                            for (MessageBody messageBody3 : list2) {
                                if (messageBody3 != null && (l2 = messageBody3.cmd_message_index) != null) {
                                    sb7.append(l2);
                                    sb7.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                    if (i == 0) {
                                        l4 = messageBody3.cmd_message_index;
                                        i = 1;
                                    } else {
                                        if (messageBody3.cmd_message_index.longValue() != l4.longValue() + 1) {
                                            z = false;
                                        }
                                        i++;
                                        l4 = messageBody3.cmd_message_index;
                                    }
                                }
                            }
                            if (!z) {
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("index not continue, report logId ");
                                sb8.append(str2);
                                iMPerfMonitor2.logi(StringBuilderCache.release(sb8));
                                iMPerfMonitor2.k3(iLongValue, "index_not_continues", l3.longValue(), sb7.toString(), j3, 0, str2);
                                return null;
                            }
                            iMPerfMonitor2.logi("serer cmd index reponse continue");
                            iMPerfMonitor2.k3(iLongValue, "index_continues", l3.longValue(), "", j3, size, str2);
                            return null;
                        }
                        return null;
                    }
                    return null;
                }
            });
            List<MessageBody> list2 = getCmdMessageRespBody.messages;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("processCmdMessagesAsync msgBodyList.size:");
            if (list2 == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(list2.size());
            }
            sb3.append(numValueOf);
            loge(StringBuilderCache.release(sb3));
            if (!CollectionUtils.LIZ(list2)) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                HashSet<String> hashSet = new HashSet<>();
                getCmdMsgProcessUtils().h3(this.d, list2, 5, hashSet);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("processCmdMessagesAsync processCmdMsgList cost time ");
                sb4.append(SystemClock.uptimeMillis() - jUptimeMillis);
                logi(StringBuilderCache.release(sb4));
                GetUserMsgMonitor getUserMsgMonitor = this.k;
                int size = list2.size();
                getUserMsgMonitor.g.LIZ += size;
                getUserMsgMonitor.l.LJ = size;
                GetUserMsgMonitor getUserMsgMonitor2 = this.k;
                getUserMsgMonitor2.g.LJFF += hashSet.size();
                GetUserMsgMonitor getUserMsgMonitor3 = this.k;
                getUserMsgMonitor3.g.LIZJ += SystemClock.uptimeMillis() - jUptimeMillis;
            }
            Long l2 = getCmdMessageRespBody.next_cmd_index;
            long jL3 = getSPUtils().l3(this.d);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("updateCmdVersion serverVersion:");
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = -1;
            }
            sb5.append(jLongValue);
            sb5.append(", local:");
            sb5.append(jL3);
            loge(StringBuilderCache.release(sb5));
            if (l2 != null && l2.longValue() > jL3) {
                if (j != -1 || jL3 == -1) {
                    getSPUtils().LLIZ(this.d, l2.longValue());
                } else {
                    logi("local cmd index is legal, and request index is illegal, ignore result");
                }
                fetchResult.LIZJ = l2;
                CmdVersionRangeManager cmdVersionRangeManager = getCmdVersionRangeManager();
                cmdVersionRangeManager.h3(new Range(1L, l2.longValue() - 1));
                cmdVersionRangeManager.j3();
                cmdVersionRangeManager.q3(this.d);
                l = null;
            } else {
                loge("updateCmdVersion version invalid!");
                l = null;
                fetchResult.LIZJ = null;
            }
        } else {
            l = null;
        }
        Boolean bool = getCmdMessageRespBody.has_more;
        if (bool == null || !bool.booleanValue()) {
            fetchResult.LIZJ = l;
        }
        if (!IMSdkCmdV2ArchOpAB.LIZ(this.imSdkContext)) {
            getCmdChainV1MigrateV2Helper().k3(requestItem.e.inbox_type.intValue(), getCmdMessageRespBody.messages, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0203 A[PHI: r6
      0x0203: PHI (r6v7 com.bytedance.im.core.model.Message) = (r6v6 com.bytedance.im.core.model.Message), (r6v31 com.bytedance.im.core.model.Message) binds: [B:76:0x01e2, B:78:0x0201] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c4(final int r36, com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2.ProcessRecentResult r37, java.util.List<com.bytedance.im.core.proto.ConversationRecentMessage> r38) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1011
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2.c4(int, com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2$ProcessRecentResult, java.util.List):void");
    }

    public final int H3(int i, List list, List list2, Map map) {
        Message message;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SaveMsgResult saveMsgResultP3 = getNewMsgNotifyHandlerMultiInstanceExt().p3(this.d, (MessageBody) it.next(), false, new Pair<>("s:msg_get_by_pull", String.valueOf(System.currentTimeMillis())), 4);
            if (saveMsgResultP3 != null && (message = saveMsgResultP3.message) != null) {
                S3(message, map);
                list2.add(saveMsgResultP3.message);
                i = saveMsgResultP3.message.getConversationType();
                GetUserMsgV2Monitor getUserMsgV2Monitor = this.l;
                if (getUserMsgV2Monitor != null) {
                    getUserMsgV2Monitor.h3(saveMsgResultP3.message, this.f.getFrom());
                }
            }
        }
        return i;
    }

    public final void T3(String str, Conversation conversation, List<Message> list, Integer num, ProcessRecentResult processRecentResult) {
        Object objValueOf;
        int iIntValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(str);
        sb.append(", msgList:");
        if (list != null) {
            objValueOf = Integer.valueOf(list.size());
        } else {
            objValueOf = "null";
        }
        sb.append(objValueOf);
        logi(StringBuilderCache.release(sb));
        if (!CollectionUtils.LIZ(list)) {
            ReceiveMsgExtra receiveMsgExtra = new ReceiveMsgExtra();
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            receiveMsgExtra.LIZ = iIntValue;
            getObserverUtils().onGetMessage(list, 4, receiveMsgExtra);
        }
        Conversation conversation2 = getConversationListModel().getConversation(str);
        if (conversation2 != null) {
            conversation = conversation2;
        } else if (conversation == null) {
            return;
        }
        ConversationListModel conversationListModel = getConversationListModel();
        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
        builder.LIZ.conversations = new Conversation[]{conversation};
        builder.withOldReason(2);
        UpdateConversationInfo updateConversationInfo = builder.LIZ;
        updateConversationInfo.LIZJ = true;
        HashSet<IMEnum.ConversationChangeReason> hashSet = processRecentResult.LJI;
        if (hashSet != null) {
            if (updateConversationInfo.LJFF == null) {
                updateConversationInfo.LJFF = new HashSet<>();
            }
            builder.LIZ.LJFF.addAll(hashSet);
        }
        builder.from("notifyConversationByRecent");
        conversationListModel.k1(builder.build());
    }

    public final void a4(String from, String source, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8) {
        long jLongValue;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Long lastNotConnectTime;
        boolean z6;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request(), source:");
        sb.append(source);
        sb.append(", recentVersion:");
        sb.append(l);
        sb.append(", strangerVersion:");
        sb.append(l2);
        sb.append(", markReadVersion:");
        sb.append(l3);
        sb.append(", cmdIndex: ");
        sb.append(l4);
        sb.append(", consultVersion:");
        sb.append(l5);
        sb.append(", threadVersion:");
        sb.append(l6);
        sb.append(", threadReadVersion:");
        sb.append(l7);
        logi(StringBuilderCache.release(sb));
        this.e = source;
        if (l4 != null) {
            jLongValue = l4.longValue();
        } else {
            jLongValue = -1;
        }
        this.o = jLongValue;
        getTaskCheckerManager().d.LIZ(Integer.valueOf(this.d));
        GetUserMessageRequestBody.Builder builder = new GetUserMessageRequestBody.Builder();
        builder.source(source);
        if (l != null) {
            builder.version(l);
        }
        if (l2 != null) {
            builder.stranger_version(l2);
        }
        if (l3 != null) {
            builder.read_version(l3);
        }
        if (l4 != null) {
            builder.cmd_index(l4);
        }
        if (l5 != null) {
            builder.consult_version(l5);
        }
        if (l6 != null) {
            builder.thread_version(l6);
        }
        if (l7 != null) {
            builder.thread_read_version(l7);
        }
        if (l8 != null) {
            builder.cmd_message_chain_v2_index(l8);
        }
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_user_message(builder.build());
        RequestBody requestBodyBuild = builder2.build();
        if (getDebugConfigUtils().isDebug() && getSPUtils().V()) {
            return;
        }
        if (getDebugConfigUtils().isDebug()) {
            TestUtils testUtils = getTestUtils();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("---------- \n请求水位: ");
            sb2.append(l);
            sb2.append("\n");
            testUtils.g3(StringBuilderCache.release(sb2));
        }
        B3(this.d, requestBodyBuild, new Object[0]);
        this.g = SystemClock.uptimeMillis();
        this.k.k3(this.f.getReason());
        GetUserMsgV2Monitor getUserMsgV2Monitor = this.l;
        if (getUserMsgV2Monitor != null) {
            GetUserMsgParams getUserMsgParams = this.f;
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(source, "source");
            if (GetUserMsgV2Monitor.r < ImPullUserMsgSamplingSettings.LIZ(getUserMsgV2Monitor.imSdkContext)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (GetUserMsgV2Monitor.p <= 0) {
                    GetUserMsgV2Monitor.p = jCurrentTimeMillis;
                    getUserMsgV2Monitor.c = Long.valueOf(jCurrentTimeMillis - getUserMsgV2Monitor.getHostUtils().getColdBootTs());
                } else {
                    getUserMsgV2Monitor.c = 0L;
                }
                if (GetUserMsgV2Monitor.q <= 0) {
                    GetUserMsgV2Monitor.q = jCurrentTimeMillis;
                }
                getUserMsgV2Monitor.a = source;
                getUserMsgV2Monitor.b = from;
                getUserMsgV2Monitor.d = Long.valueOf(jCurrentTimeMillis - GetUserMsgV2Monitor.p);
                getUserMsgV2Monitor.e = Long.valueOf(jCurrentTimeMillis - GetUserMsgV2Monitor.q);
                boolean z7 = true;
                if (l != null) {
                    z = true;
                } else {
                    z = false;
                }
                getUserMsgV2Monitor.f = z;
                if (l2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                getUserMsgV2Monitor.i = z2;
                if (l3 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                getUserMsgV2Monitor.j = z3;
                if (l4 != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                getUserMsgV2Monitor.k = z4;
                if (l5 != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                getUserMsgV2Monitor.l = z5;
                if (getUserMsgParams != null) {
                    lastNotConnectTime = getUserMsgParams.getLastNotConnectTime();
                } else {
                    lastNotConnectTime = null;
                }
                getUserMsgV2Monitor.f7869m = lastNotConnectTime;
                GetUserMsgV2Monitor.q = jCurrentTimeMillis;
                if (l6 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                getUserMsgV2Monitor.n = z6;
                if (l7 == null) {
                    z7 = false;
                }
                getUserMsgV2Monitor.o = z7;
            }
        }
        GetUserMsgFreqUtils getUserMsgFreqUtils = getGetUserMsgFreqUtils();
        getUserMsgFreqUtils.getClass();
        getUserMsgFreqUtils.a = SystemClock.uptimeMillis();
        getUserMsgFreqUtils.b = false;
    }
}
