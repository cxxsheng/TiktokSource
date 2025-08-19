package com.bytedance.im.core.internal.link.handler;

import android.os.SystemClock;
import com.bytedance.im.core.client.GetUserMsgParams;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.exp.ImPullUserMsgSamplingSettings;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.db.kv.KVDBMigration;
import com.bytedance.im.core.internal.db.migrate.AbsDBMigration;
import com.bytedance.im.core.internal.link.handler.GetUserMsgColdUpOptHandler;
import com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2;
import com.bytedance.im.core.internal.link.mi.WaitChecker;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.utils.CmdMessageChainV2Helper;
import com.bytedance.im.core.internal.utils.ConversationCheckEventUtils;
import com.bytedance.im.core.internal.utils.GetUserMsgFreqUtils;
import com.bytedance.im.core.internal.utils.KtUtils;
import com.bytedance.im.core.internal.utils.TestUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.RecentLinkRangeManager;
import com.bytedance.im.core.proto.ConsultGetConversationListResponseBody;
import com.bytedance.im.core.proto.GetRecentConvAndMsgRequestBody;
import com.bytedance.im.core.proto.GetRecentMessageRespBody;
import com.bytedance.im.core.proto.GetRecentMsgVersionRange;
import com.bytedance.im.core.proto.GetUserMessageRequestBody;
import com.bytedance.im.core.proto.MessageDirection;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.report.GetUserMsgV2Monitor;
import com.bytedance.im.core.report.InitMsgMonitor;
import com.bytedance.im.core.utils.MergePigeonHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class GetUserMsgColdUpOptHandler extends GetUserMsgHandlerV2 {
    public String p;
    public MessageDirection q;

    @Override // com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2
    public final void X3(GetUserMsgParams getUserMsgParams) {
        super.X3(getUserMsgParams);
    }

    public GetUserMsgColdUpOptHandler(IMSdkContext iMSdkContext, int i) {
        this(iMSdkContext, i, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W3(com.bytedance.im.core.proto.GetRecentMessageRespBody r10, com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2.FetchResult r11) throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r3 = "GetUserMsgHandler.processRecentAsync()"
            com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2$ProcessRecentResult r5 = new com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2$ProcessRecentResult
            r5.<init>()
            r11.LJII = r5
            r4 = 1
            r2 = 0
            java.util.List<com.bytedance.im.core.proto.ConversationRecentMessage> r0 = r10.messages     // Catch: java.lang.Throwable -> L41
            if (r0 == 0) goto L1d
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L41
            if (r0 <= 0) goto L1d
            com.bytedance.im.core.internal.db.splitdb.transaction.TransactionDelegate r0 = r9.getTransactionDelegate()     // Catch: java.lang.Throwable -> L41
            com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase r2 = r0.g3(r3)     // Catch: java.lang.Throwable -> L41
        L1d:
            int r1 = r9.d     // Catch: java.lang.Throwable -> L41
            java.util.List<com.bytedance.im.core.proto.ConversationRecentMessage> r0 = r10.messages     // Catch: java.lang.Throwable -> L41
            r9.c4(r1, r5, r0)     // Catch: java.lang.Throwable -> L41
            com.bytedance.im.core.proto.MessageDirection r1 = r9.q     // Catch: java.lang.Throwable -> L3e
            com.bytedance.im.core.proto.MessageDirection r0 = com.bytedance.im.core.proto.MessageDirection.OLDER     // Catch: java.lang.Throwable -> L3e
            if (r1 != r0) goto L32
            java.lang.Long r1 = r10.next_conversation_version     // Catch: java.lang.Throwable -> L3e
            com.bytedance.im.core.proto.GetRecentMsgVersionRange r0 = r10.range     // Catch: java.lang.Throwable -> L3e
            r9.k4(r11, r1, r0)     // Catch: java.lang.Throwable -> L3e
            goto L7d
        L32:
            com.bytedance.im.core.proto.MessageDirection r0 = com.bytedance.im.core.proto.MessageDirection.NEWER     // Catch: java.lang.Throwable -> L3e
            if (r1 != r0) goto L7d
            java.lang.Long r1 = r10.next_conversation_version     // Catch: java.lang.Throwable -> L3e
            com.bytedance.im.core.proto.GetRecentMsgVersionRange r0 = r10.range     // Catch: java.lang.Throwable -> L3e
            r9.l4(r11, r1, r0)     // Catch: java.lang.Throwable -> L3e
            goto L7d
        L3e:
            r8 = move-exception
            r7 = 1
            goto L43
        L41:
            r8 = move-exception
            r7 = 0
        L43:
            java.lang.String r6 = "c.b.i.co.in.lin.ha.get93"
            java.lang.String r5 = "prrec5as"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r6, r5, r1, r0)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r0 = "processRecentAsync"
            r9.loge(r0, r8)     // Catch: java.lang.Throwable -> L8a
            com.bytedance.im.core.mi.IMSdkContext r0 = r9.imSdkContext     // Catch: java.lang.Throwable -> L8a
            com.bytedance.im.core.metric.IMMonitor.LIZLLL(r0, r8)     // Catch: java.lang.Throwable -> L8a
            com.bytedance.im.core.report.IMPerfMonitor r1 = r9.getIMPerfMonitor()     // Catch: java.lang.Throwable -> L8a
            r0 = 4
            r1.V3(r0, r8)     // Catch: java.lang.Throwable -> L8a
            com.bytedance.im.core.internal.utils.SPUtils r1 = r9.getSPUtils()     // Catch: java.lang.Throwable -> L8a
            int r0 = r9.d     // Catch: java.lang.Throwable -> L8a
            boolean r0 = r1.Z4(r0)     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L74
            java.lang.Long r1 = r10.next_conversation_version     // Catch: java.lang.Throwable -> L8d
            com.bytedance.im.core.proto.GetRecentMsgVersionRange r0 = r10.range     // Catch: java.lang.Throwable -> L8d
            r9.m4(r11, r1, r0)     // Catch: java.lang.Throwable -> L8d
            goto L7a
        L74:
            java.lang.String r0 = "processRecentAsync forbid to update version"
            r9.loge(r0)     // Catch: java.lang.Throwable -> L87
            r4 = 0
        L7a:
            if (r2 == 0) goto L86
            goto L7f
        L7d:
            if (r2 == 0) goto L86
        L7f:
            com.bytedance.im.core.internal.db.splitdb.transaction.TransactionDelegate r0 = r9.getTransactionDelegate()
            r0.h3(r2, r3, r4)
        L86:
            return
        L87:
            r1 = move-exception
            r4 = 0
            goto L8e
        L8a:
            r1 = move-exception
            r4 = r7
            goto L8e
        L8d:
            r1 = move-exception
        L8e:
            if (r2 == 0) goto L97
            com.bytedance.im.core.internal.db.splitdb.transaction.TransactionDelegate r0 = r9.getTransactionDelegate()
            r0.h3(r2, r3, r4)
        L97:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.GetUserMsgColdUpOptHandler.W3(com.bytedance.im.core.proto.GetRecentMessageRespBody, com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2$FetchResult):void");
    }

    @Override // com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2
    public final void V3(RequestItem requestItem, GetUserMsgHandlerV2.FetchResult fetchResult) {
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
        if (fetchResult.LIZ == null && fetchResult.LIZLLL == null && fetchResult.LJ == null && !fetchResult.LJIIJ && !this.f7844m) {
            logi("onResultEnd2 notifyInitMessageEnd");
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
            getIMHandlerCenter().postRunnable(new GetUserMsgHandlerV2.AnonymousClass1(true));
            this.f7844m = true;
            e4(100);
        }
        if (!fetchResult.LIZ()) {
            e4(5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x021c  */
    @Override // com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F3(com.bytedance.im.core.client.GetUserMsgParams r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 970
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.GetUserMsgColdUpOptHandler.F3(com.bytedance.im.core.client.GetUserMsgParams, java.lang.String):void");
    }

    @Override // com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2, com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        boolean z;
        getInitCostMonitor().setFinishRequestTime(System.currentTimeMillis());
        this.n.LJIIJ = true;
        this.p = requestItem.LJLLI();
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
        sb.append(" logId: ");
        sb.append(this.p);
        logi(StringBuilderCache.release(sb));
        ConversationCheckEventUtils conversationCheckEventUtils = getConversationCheckEventUtils();
        String strLJLLI = requestItem.LJLLI();
        conversationCheckEventUtils.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("logId: ");
        sb2.append(strLJLLI);
        conversationCheckEventUtils.logi(StringBuilderCache.release(sb2));
        Range rangeP3 = null;
        if (!z) {
            if (getDebugConfigUtils().isDebug()) {
                TestUtils testUtils = getTestUtils();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("拉取失败终止!!!!! logId: ");
                sb3.append(this.p);
                testUtils.g3(StringBuilderCache.release(sb3));
            }
            getTaskCheckerManager().d.LIZLLL(Integer.valueOf(this.d));
            Boolean bool = Boolean.FALSE;
            n3(bool);
            getIMHandlerCenter().postRunnable(new GetUserMsgHandlerV2.AnonymousClass1(false));
            this.k.g3(false, requestItem, 0L, this.f.getReason(), I3(0));
            GetUserMsgV2Monitor getUserMsgV2Monitor = this.l;
            if (getUserMsgV2Monitor != null) {
                getUserMsgV2Monitor.g3(false, null);
                this.l = null;
                GetUserMsgParams getUserMsgParams = this.f;
                if (getUserMsgParams != null && getUserMsgParams.getCallback() != null) {
                    this.f.getCallback().invoke(bool, bool);
                }
            }
            logi("getUserMsgReportOptEnable handleResponse() failed!");
            InitMsgMonitor initMsgMonitor = this.n;
            IMSdkContext iMSdkContext = this.imSdkContext;
            String from = this.f.getFrom();
            initMsgMonitor.getClass();
            InitMsgMonitor.LIZ(iMSdkContext, null, from);
            if (this.f.getReason() == 0) {
                ((AbsDBMigration) getInstance(KVDBMigration.class)).F3("pull_msg_failed");
                return;
            }
            return;
        }
        KtUtils.LIZ(requestItem);
        GetUserMsgHandlerV2.FetchResult fetchResult = new GetUserMsgHandlerV2.FetchResult();
        GetUserMessageRequestBody getUserMessageRequestBody = requestItem.d.body.get_user_message;
        if (getUserMessageRequestBody.stranger_version != null) {
            O3(requestItem, fetchResult);
        }
        if (getUserMessageRequestBody.consult_version != null) {
            L3(requestItem, fetchResult);
        }
        if (getUserMessageRequestBody.get_recent_conv_and_msg != null) {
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
        this.k.g3(true, requestItem, J3(SystemClock.uptimeMillis() - this.g), this.f.getReason(), I3(1));
        GetUserMsgV2Monitor getUserMsgV2Monitor2 = this.l;
        if (getUserMsgV2Monitor2 != null) {
            getUserMsgV2Monitor2.g3(true, requestItem.e.body.get_user_message);
            this.l = null;
            GetUserMsgParams getUserMsgParams2 = this.f;
            if (getUserMsgParams2 != null && getUserMsgParams2.getCallback() != null) {
                this.f.getCallback().invoke(Boolean.TRUE, Boolean.valueOf(GetUserMsgHandlerV2.R3(requestItem.e.body.get_user_message)));
            }
        }
        boolean zLIZ = fetchResult.LIZ();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("handleResponse() end, seqId: ");
        sb4.append(requestItem.a);
        sb4.append(", hasMore: ");
        sb4.append(zLIZ);
        sb4.append(", versions: ");
        sb4.append(fetchResult);
        logi(StringBuilderCache.release(sb4));
        int iLIZIZ = getRecentLinkRangeManager().imSdkContext.getOptions().getUserMsgOptConfig.LIZIZ();
        int i = getRecentLinkRangeManager().b;
        if (iLIZIZ > i) {
            RecentLinkRangeManager recentLinkRangeManager = getRecentLinkRangeManager();
            synchronized (recentLinkRangeManager) {
                if (recentLinkRangeManager.a.size() > 1) {
                    long j = recentLinkRangeManager.a.get(r2.size() - 2).end;
                    ArrayList<Range> arrayList = recentLinkRangeManager.a;
                    Range range = new Range(j, arrayList.get(arrayList.size() - 1).start);
                    if (range.isValid()) {
                        rangeP3 = range;
                    }
                }
            }
        } else {
            rangeP3 = getRecentLinkRangeManager().p3();
        }
        if (rangeP3 != null) {
            if (iLIZIZ > i) {
                logi("load from new to old");
                j4("", this.e, Long.valueOf(rangeP3.start), Long.valueOf(rangeP3.end), null, fetchResult.LIZIZ, fetchResult.LIZJ, fetchResult.LIZLLL, fetchResult.LJ, fetchResult.LJFF, false, fetchResult.LJI);
                return;
            } else {
                logi("load from old to new");
                i4("", this.e, Long.valueOf(rangeP3.start), Long.valueOf(rangeP3.end), null, fetchResult.LIZIZ, fetchResult.LIZJ, fetchResult.LIZLLL, fetchResult.LJ, fetchResult.LJFF, fetchResult.LJI);
                return;
            }
        }
        if (zLIZ) {
            i4("", this.e, fetchResult.LIZ, Long.MAX_VALUE, null, fetchResult.LIZIZ, fetchResult.LIZJ, fetchResult.LIZLLL, fetchResult.LJ, fetchResult.LJFF, fetchResult.LJI);
            return;
        }
        this.j = System.currentTimeMillis();
        getTaskCheckerManager().d.LIZLLL(Integer.valueOf(this.d));
        if (getDebugConfigUtils().isDebug()) {
            TestUtils testUtils2 = getTestUtils();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("拉取结束: ");
            sb5.append(getRecentLinkRangeManager().LLIIJLIL(this.d));
            sb5.append("\n");
            testUtils2.g3(StringBuilderCache.release(sb5));
        }
        logi("load end~");
        if (i == 1) {
            getUnReadCountHelper().r3(false);
        }
        getSPUtils().A4(this.d, 0L, "im_get_user_v2_real_all_duration");
        getSPUtils().A4(this.d, 0L, "im_get_user_v2_page_size");
        if (this.f.getReason() != 0) {
            return;
        }
        ((AbsDBMigration) getInstance(KVDBMigration.class)).F3("pull_msg_done");
    }

    public GetUserMsgColdUpOptHandler(IMSdkContext iMSdkContext, int i, IRequestListener<Boolean> iRequestListener) {
        super(iMSdkContext, i, iRequestListener);
        this.p = "";
    }

    public final void m4(GetUserMsgHandlerV2.FetchResult fetchResult, Long l, GetRecentMsgVersionRange getRecentMsgVersionRange) {
        long jLongValue;
        long jJ2 = getSPUtils().j2(this.d);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRecentVersion serverVersion: ");
        long jLongValue2 = -1;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        sb.append(jLongValue);
        sb.append(", local:");
        sb.append(jJ2);
        logi(StringBuilderCache.release(sb));
        if (l != null && l.longValue() > jJ2 && getRecentMsgVersionRange != null) {
            getSPUtils().M4(this.d, l.longValue());
            fetchResult.LIZ = l;
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateRecentVersion version invalid, next:");
        if (l != null) {
            jLongValue2 = l.longValue();
        }
        sb2.append(jLongValue2);
        sb2.append(", local:");
        sb2.append(jJ2);
        loge(StringBuilderCache.release(sb2));
        fetchResult.LIZ = null;
    }

    public final void l4(GetUserMsgHandlerV2.FetchResult fetchResult, Long l, GetRecentMsgVersionRange getRecentMsgVersionRange) {
        Long lValueOf = null;
        if (l != null && getRecentMsgVersionRange != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nextVersion: ");
            sb.append(l);
            sb.append(", remote range: [");
            sb.append(getRecentMsgVersionRange.left_side);
            sb.append(", ");
            sb.append(getRecentMsgVersionRange.right_side);
            sb.append("], local range: ");
            sb.append(getRecentLinkRangeManager().LLIIJLIL(this.d));
            sb.append(", logId: ");
            sb.append(this.p);
            logi(StringBuilderCache.release(sb));
            if (getDebugConfigUtils().isDebug()) {
                TestUtils testUtils = getTestUtils();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("服务端下发区间: [");
                sb2.append(getRecentMsgVersionRange.left_side);
                sb2.append(", ");
                sb2.append(getRecentMsgVersionRange.right_side);
                sb2.append("]\n");
                testUtils.g3(StringBuilderCache.release(sb2));
            }
            getRecentLinkRangeManager().l3(0, getRecentMsgVersionRange.right_side.longValue());
            getRecentLinkRangeManager().j3();
            getRecentLinkRangeManager().o3(this.d);
            if (getDebugConfigUtils().isDebug()) {
                TestUtils testUtils2 = getTestUtils();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("本地区间(合并后): ");
                sb3.append(getRecentLinkRangeManager().LLIIJLIL(this.d));
                sb3.append("\n");
                testUtils2.g3(StringBuilderCache.release(sb3));
            }
            ArrayList<Range> arrayListLLIIJLIL = getRecentLinkRangeManager().LLIIJLIL(this.d);
            if (arrayListLLIIJLIL.size() > 0) {
                Range range = arrayListLLIIJLIL.get(0);
                if (range != null) {
                    lValueOf = Long.valueOf(range.end);
                }
                m4(fetchResult, lValueOf, getRecentMsgVersionRange);
                return;
            }
            return;
        }
        fetchResult.LIZ = null;
    }

    public final void k4(GetUserMsgHandlerV2.FetchResult fetchResult, Long l, GetRecentMsgVersionRange getRecentMsgVersionRange) {
        Long lValueOf = null;
        if (l != null && getRecentMsgVersionRange != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nextVersion: ");
            sb.append(l);
            sb.append(", remote range: [");
            sb.append(getRecentMsgVersionRange.left_side);
            sb.append(", ");
            sb.append(getRecentMsgVersionRange.right_side);
            sb.append("], local range: ");
            sb.append(getRecentLinkRangeManager().LLIIJLIL(this.d));
            sb.append(", logId: ");
            sb.append(this.p);
            logi(StringBuilderCache.release(sb));
            if (getDebugConfigUtils().isDebug()) {
                TestUtils testUtils = getTestUtils();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("服务端下发区间: [");
                sb2.append(getRecentMsgVersionRange.left_side);
                sb2.append(", ");
                sb2.append(getRecentMsgVersionRange.right_side);
                sb2.append("]\n");
                testUtils.g3(StringBuilderCache.release(sb2));
            }
            getRecentLinkRangeManager().h3(new Range(getRecentMsgVersionRange.left_side.longValue(), getRecentMsgVersionRange.right_side.longValue()));
            if (getDebugConfigUtils().isDebug()) {
                TestUtils testUtils2 = getTestUtils();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("addToList: ");
                sb3.append(getRecentLinkRangeManager().LLIIJLIL(this.d));
                sb3.append("\n");
                testUtils2.g3(StringBuilderCache.release(sb3));
            }
            getRecentLinkRangeManager().j3();
            if (getDebugConfigUtils().isDebug()) {
                TestUtils testUtils3 = getTestUtils();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("checkMergeLocalRangeList: ");
                sb4.append(getRecentLinkRangeManager().LLIIJLIL(this.d));
                sb4.append("\n");
                testUtils3.g3(StringBuilderCache.release(sb4));
            }
            getRecentLinkRangeManager().o3(this.d);
            if (getDebugConfigUtils().isDebug()) {
                TestUtils testUtils4 = getTestUtils();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("本地区间(合并后): ");
                sb5.append(getRecentLinkRangeManager().LLIIJLIL(this.d));
                sb5.append("\n");
                testUtils4.g3(StringBuilderCache.release(sb5));
            }
            ArrayList<Range> arrayListLLIIJLIL = getRecentLinkRangeManager().LLIIJLIL(this.d);
            if (arrayListLLIIJLIL.size() > 0) {
                Range range = arrayListLLIIJLIL.get(0);
                if (range != null) {
                    lValueOf = Long.valueOf(range.end);
                }
                if (arrayListLLIIJLIL.size() > 1) {
                    fetchResult.LJIIJ = true;
                }
                m4(fetchResult, lValueOf, getRecentMsgVersionRange);
                return;
            }
            return;
        }
        fetchResult.LIZ = null;
    }

    public final void i4(String str, String str2, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, Long l9) {
        if (getDebugConfigUtils().isDebug()) {
            TestUtils testUtils = getTestUtils();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("---------- \n本地区间(请求前): ");
            sb.append(getRecentLinkRangeManager().LLIIJLIL(this.d));
            sb.append("\n从旧到新请求范围: [");
            sb.append(l);
            sb.append(", ");
            sb.append(l2);
            sb.append("] \n");
            testUtils.g3(StringBuilderCache.release(sb));
        }
        h4(str, str2, l, l2, l3, l4, l5, l6, l7, l8, MessageDirection.NEWER, false, l9);
    }

    public final void j4(String str, String str2, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, boolean z, Long l9) {
        if (getDebugConfigUtils().isDebug()) {
            TestUtils testUtils = getTestUtils();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("---------- \n本地区间(请求前): ");
            sb.append(getRecentLinkRangeManager().LLIIJLIL(this.d));
            sb.append("\n从新到旧请求范围: [");
            sb.append(l);
            sb.append(", ");
            sb.append(l2);
            sb.append("] \n");
            testUtils.g3(StringBuilderCache.release(sb));
        }
        h4(str, str2, l, l2, l3, l4, l5, l6, l7, l8, MessageDirection.OLDER, z, l9);
    }

    public final void h4(String from, String source, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, MessageDirection messageDirection, boolean z, Long l9) {
        GetRecentConvAndMsgRequestBody.Builder builder;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Long lastNotConnectTime;
        boolean z8;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request(), source:");
        sb.append(source);
        sb.append(", leftSideVersion:");
        sb.append(l);
        sb.append(", rightSideVersion:");
        sb.append(l2);
        sb.append(", direction:");
        sb.append(messageDirection.getValue());
        sb.append(", strangerVersion:");
        sb.append(l3);
        sb.append(", markReadVersion:");
        sb.append(l4);
        sb.append(", cmdIndex: ");
        sb.append(l5);
        sb.append(", consultVersion");
        sb.append(l6);
        sb.append(", threadVersion:");
        sb.append(l7);
        sb.append(", threadReadVersion:");
        sb.append(l8);
        sb.append(", cmdMsgChainV2Index:");
        sb.append(l9);
        logi(StringBuilderCache.release(sb));
        this.e = source;
        getTaskCheckerManager().d.LIZ(Integer.valueOf(this.d));
        GetUserMessageRequestBody.Builder builder2 = new GetUserMessageRequestBody.Builder();
        builder2.source(source);
        if (l != null && l2 != null) {
            builder = new GetRecentConvAndMsgRequestBody.Builder();
            builder.left_side(l);
            builder.right_side(l2);
            this.q = messageDirection;
            builder.direction(messageDirection);
        } else {
            builder = null;
        }
        if (l3 != null) {
            builder2.stranger_version(l3);
        }
        if (l4 != null) {
            builder2.read_version(l4);
        }
        if (l5 != null) {
            builder2.cmd_index(l5);
        }
        if (l6 != null) {
            builder2.consult_version(l6);
        }
        if (l7 != null) {
            builder2.thread_version(l7);
        }
        if (l8 != null) {
            builder2.thread_read_version(l8);
        }
        if (builder != null) {
            builder2.get_recent_conv_and_msg(builder.build());
        }
        if (z) {
            builder2.need_recent_conv_read_info(Boolean.TRUE);
            logi("need_recent_conv_read_info: true");
        }
        if (l9 != null) {
            builder2.cmd_message_chain_v2_index(l9);
        }
        RequestBody.Builder builder3 = new RequestBody.Builder();
        builder3.get_user_message(builder2.build());
        B3(this.d, builder3.build(), new Object[0]);
        boolean z9 = true;
        if (messageDirection == MessageDirection.OLDER) {
            getRecentLinkRangeManager().b++;
        }
        this.g = SystemClock.uptimeMillis();
        MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14mS
            @Override // java.lang.Runnable
            public final void run() {
                GetUserMsgColdUpOptHandler getUserMsgColdUpOptHandler = this.a;
                getUserMsgColdUpOptHandler.k.k3(getUserMsgColdUpOptHandler.f.getReason());
            }
        });
        GetUserMsgV2Monitor getUserMsgV2Monitor = this.l;
        if (getUserMsgV2Monitor != null) {
            GetUserMsgParams getUserMsgParams = this.f;
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(source, "source");
            if (GetUserMsgV2Monitor.r < ImPullUserMsgSamplingSettings.LIZ(getUserMsgV2Monitor.imSdkContext)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (GetUserMsgV2Monitor.p <= 0) {
                    GetUserMsgV2Monitor.p = jCurrentTimeMillis;
                }
                if (GetUserMsgV2Monitor.q <= 0) {
                    GetUserMsgV2Monitor.q = jCurrentTimeMillis;
                }
                getUserMsgV2Monitor.a = source;
                getUserMsgV2Monitor.b = from;
                getUserMsgV2Monitor.d = Long.valueOf(jCurrentTimeMillis - GetUserMsgV2Monitor.p);
                getUserMsgV2Monitor.e = Long.valueOf(jCurrentTimeMillis - GetUserMsgV2Monitor.q);
                if (l != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                getUserMsgV2Monitor.g = z2;
                if (l2 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                getUserMsgV2Monitor.h = z3;
                if (l3 != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                getUserMsgV2Monitor.i = z4;
                if (l4 != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                getUserMsgV2Monitor.j = z5;
                if (l5 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                getUserMsgV2Monitor.k = z6;
                if (l6 != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                getUserMsgV2Monitor.l = z7;
                if (getUserMsgParams != null) {
                    lastNotConnectTime = getUserMsgParams.getLastNotConnectTime();
                } else {
                    lastNotConnectTime = null;
                }
                getUserMsgV2Monitor.f7869m = lastNotConnectTime;
                GetUserMsgV2Monitor.q = jCurrentTimeMillis;
                if (l7 != null) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                getUserMsgV2Monitor.n = z8;
                if (l8 == null) {
                    z9 = false;
                }
                getUserMsgV2Monitor.o = z9;
            }
        }
        GetUserMsgFreqUtils getUserMsgFreqUtils = getGetUserMsgFreqUtils();
        getUserMsgFreqUtils.getClass();
        getUserMsgFreqUtils.a = SystemClock.uptimeMillis();
        getUserMsgFreqUtils.b = false;
    }
}
