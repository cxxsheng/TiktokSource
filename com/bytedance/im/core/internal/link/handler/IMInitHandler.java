package com.bytedance.im.core.internal.link.handler;

import X.InterfaceC20383414ib;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.link.handler.IMInitHandler;
import com.bytedance.im.core.internal.link.mi.WaitChecker;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.PreAsyncInfo;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ClientMetricType;
import com.bytedance.im.core.proto.ConversationInfoV2;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.InitType;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessagesPerUserInitV2RequestBody;
import com.bytedance.im.core.proto.MessagesPerUserInitV2ResponseBody;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.stranger.StrangerManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class IMInitHandler extends IMBaseHandler {
    public final int d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public long j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f7845m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public int f7846t;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    public final void F3(final boolean z) {
        if (getIMClient().getOptions().isAsyncAfterIMInit) {
            execute("IMInitHandler_afterIMInit", new ITaskRunnable<Object>() { // from class: com.bytedance.im.core.internal.link.handler.IMInitHandler.2
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMInitHandler.this.K3(z);
                    return null;
                }
            }, null);
        } else {
            K3(z);
        }
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.messages_per_user_init_v2_body != null) {
            return true;
        }
        return false;
    }

    public final void G3(long j) {
        this.s = j;
        long jUptimeMillis = SystemClock.uptimeMillis();
        MessagesPerUserInitV2RequestBody.Builder builder = new MessagesPerUserInitV2RequestBody.Builder();
        builder.cursor(Long.valueOf(j));
        builder.new_user(Integer.valueOf(getIMClient().getBridge().isNewUser() ? 1 : 0));
        if (getIMClient().getOptions().initSubType != null) {
            builder.init_sub_type(getIMClient().getOptions().initSubType);
        }
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.messages_per_user_init_v2_body(builder.build());
        RequestBody requestBodyBuild = builder2.build();
        getIMPerfMonitor().getClass();
        B3(this.d, requestBodyBuild, new Object[0]);
        this.f7845m += SystemClock.uptimeMillis() - jUptimeMillis;
        this.k = SystemClock.uptimeMillis();
    }

    public final void H3(boolean z) {
        this.e = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMInitHandler init, isRetry:");
        sb.append(z);
        sb.append(", inbox:");
        sb.append(this.d);
        logi(StringBuilderCache.release(sb));
        if (getTaskCheckerManager().f.LIZJ(Integer.valueOf(this.d))) {
            logi("IMInitHandler init, already doing, return");
            return;
        }
        SPUtils sPUtils = getSPUtils();
        if (sPUtils.a.getBoolean(sPUtils.e4(this.d, "im_init"), false)) {
            logi("IMInitHandler init, already inited");
            DbTaskParams dbTaskParams = new DbTaskParams("IMInitHandler_markAllSendingFailed", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14kg
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMInitHandler iMInitHandler = this.a;
                    return Boolean.valueOf(iMInitHandler.getIMMsgDaoDelegate().markUnSendFail(iMInitHandler.getIMClient().getBridge().getUid()));
                }
            });
            dbTaskParams.LJFF = new ITaskCallback() { // from class: X.14mL
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    IMInitHandler iMInitHandler = this.a;
                    iMInitHandler.getIMClient().getBridge().onIMInitResult(iMInitHandler.d, 3);
                    iMInitHandler.F3(false);
                }
            };
            executeDB(dbTaskParams);
            getMsgMultiTableOptManager().a = true;
            return;
        }
        SPUtils sPUtils2 = getSPUtils();
        sPUtils2.a.putBoolean(sPUtils2.f4("msg_flag_bits_updated"), true);
        if (!z) {
            int i = this.d;
            if (getOptions().pullConversationMode == 2) {
                getTaskCheckerManager().a.LIZ(Integer.valueOf(i));
                getBridge().onGlobalPulling(i, 0);
            }
        }
        getTaskCheckerManager().f.LIZ(Integer.valueOf(this.d));
        getIMClient().getBridge().onIMInitResult(this.d, 0);
        this.j = SystemClock.uptimeMillis();
        SPUtils sPUtils3 = getSPUtils();
        G3(sPUtils3.a.getLong(sPUtils3.e4(this.d, "im_init_page_cursor"), 0L));
        IMMonitor.LJ(this.imSdkContext, "im_total_pull", "get_session");
    }

    public final void K3(boolean z) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        getTaskCheckerManager().f.LIZLLL(Integer.valueOf(this.d));
        if (!getIMClient().isPagination()) {
            executeDB(new DbTaskParams("IMInitHandler_updateConversationSortOrder", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14mW
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    return Boolean.valueOf(this.a.getIMConversationDaoDelegate().updateConversationSortOrder());
                }
            }));
        }
        ConversationListModel conversationListModel = getConversationListModel();
        PreAsyncInfo.Builder builder = new PreAsyncInfo.Builder(getModuleDepend());
        builder.LIZ.LIZ = z;
        builder.LIZIZ("IMInitHandler_realAfterIMInit");
        conversationListModel.P2(builder.LIZ());
        if (this.e) {
            if (!ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                getWaitChecker().n3(false);
            } else {
                getWaitChecker().o3();
            }
        } else {
            getIMHandlerCenter().getMessageByLinkMode(this.d, 0);
        }
        this.q += SystemClock.uptimeMillis() - jUptimeMillis;
        getConvReadInfoHelper().g3();
    }

    public IMInitHandler(IMSdkContext iMSdkContext, int i) {
        super(IMCMD.GET_MESSAGES_BY_USER_INIT_V2.getValue(), iMSdkContext);
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.l = 0L;
        this.f7845m = 0L;
        this.n = 0L;
        this.o = 0L;
        this.p = 0L;
        this.q = 0L;
        this.r = 0L;
        this.s = 0L;
        this.f7846t = 0;
        this.d = i;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, Runnable runnable) {
        boolean z;
        this.l += SystemClock.uptimeMillis() - this.k;
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z2 = false;
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMInitHandler handleResponse, seqId:");
        sb.append(requestItem.a);
        sb.append(", isSuccess:");
        sb.append(z);
        logi(StringBuilderCache.release(sb));
        if (z) {
            this.g++;
            final MessagesPerUserInitV2ResponseBody messagesPerUserInitV2ResponseBody = requestItem.e.body.messages_per_user_init_v2_body;
            long jLongValue = 0;
            if (getSPUtils().q3(this.d) <= 0) {
                SPUtils sPUtils = getSPUtils();
                int i = this.d;
                Long l = messagesPerUserInitV2ResponseBody.per_user_cursor;
                if (l != null) {
                    jLongValue = l.longValue();
                }
                sPUtils.v4(i, jLongValue);
            }
            if (messagesPerUserInitV2ResponseBody.init_type == InitType.TYPE_BY_USER) {
                z2 = true;
            }
            this.f = z2;
            this.r += SystemClock.uptimeMillis() - jUptimeMillis;
            final long jUptimeMillis2 = SystemClock.uptimeMillis();
            DbTaskParams dbTaskParams = new DbTaskParams("IMInitHandler_handleResponse", DbType.CONV, DbAction.WRITE, DbExePriority.HIGH, new ITaskRunnable() { // from class: X.14ln
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() throws Throwable {
                    long jMax;
                    HashMap map;
                    HashMap map2;
                    IMInitHandler iMInitHandler = this.a;
                    RequestItem requestItem2 = requestItem;
                    MessagesPerUserInitV2ResponseBody messagesPerUserInitV2ResponseBody2 = messagesPerUserInitV2ResponseBody;
                    iMInitHandler.getClass();
                    int iIntValue = requestItem2.e.inbox_type.intValue();
                    long j = requestItem2.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("IMInitHandler doInit inbox:");
                    sb2.append(iIntValue);
                    sb2.append(", seqId:");
                    sb2.append(j);
                    iMInitHandler.logi(StringBuilderCache.release(sb2));
                    Long l2 = messagesPerUserInitV2ResponseBody2.next_conversation_version;
                    Long l3 = messagesPerUserInitV2ResponseBody2.cmd_start_index;
                    if (l2 != null && l2.longValue() > 0) {
                        if (l2.longValue() > iMInitHandler.getSPUtils().j2(iMInitHandler.d)) {
                            iMInitHandler.getSPUtils().M4(iMInitHandler.d, l2.longValue());
                        }
                    }
                    if (l3 != null && l3.longValue() > 0) {
                        if (l3.longValue() > iMInitHandler.getSPUtils().l3(iMInitHandler.d)) {
                            iMInitHandler.getSPUtils().LLIZ(iMInitHandler.d, l3.longValue());
                        }
                    }
                    ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
                    long jMin = Long.MAX_VALUE;
                    try {
                        iSQLiteDatabaseStartTransaction = iMInitHandler.getIMDBProxy().startTransaction("IMInitHandler.doInit(int,ResponseBody)");
                        try {
                            try {
                                map = new HashMap();
                                try {
                                    map2 = new HashMap();
                                    ArrayList arrayList = new ArrayList();
                                    if (messagesPerUserInitV2ResponseBody2.messages != null) {
                                        try {
                                            try {
                                                long jUptimeMillis3 = SystemClock.uptimeMillis();
                                                jMin = Long.MAX_VALUE;
                                                jMax = 0;
                                                for (MessageBody messageBody : messagesPerUserInitV2ResponseBody2.messages) {
                                                    try {
                                                        try {
                                                            try {
                                                                int i2 = iIntValue;
                                                                try {
                                                                    try {
                                                                        iMInitHandler.J3(messageBody, i2, map, map2, arrayList, messagesPerUserInitV2ResponseBody2);
                                                                        jMin = Math.min(jMin, messageBody.create_time.longValue());
                                                                    } catch (Exception e) {
                                                                        e = e;
                                                                    }
                                                                    try {
                                                                        jMax = Math.max(jMax, messageBody.create_time.longValue());
                                                                        iIntValue = i2;
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        try {
                                                                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.imi", "doin", "java/lang/Exception", ProfileManager.VERSION);
                                                                            iMInitHandler.loge("IMInitHandler doInit", e);
                                                                            HashMap map3 = new HashMap();
                                                                            map3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                                                            iMInitHandler.getReportManager().h3(ClientMetricType.COUNTER, "init_msg_handle_fail", map3);
                                                                            iMInitHandler.getIMPerfMonitor().V3(2, e);
                                                                            iMInitHandler.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMInitHandler.doInit(int,ResponseBody)", false);
                                                                            return new Pair(Long.valueOf(jMin), Long.valueOf(jMax));
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            iMInitHandler.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMInitHandler.doInit(int,ResponseBody)", false);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    iMInitHandler.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMInitHandler.doInit(int,ResponseBody)", false);
                                                                    throw th;
                                                                }
                                                            } catch (Exception e3) {
                                                                e = e3;
                                                            }
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                        }
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                    }
                                                }
                                                try {
                                                    JSONObject jSONObject = new JSONObject();
                                                    jSONObject.put("duration", SystemClock.uptimeMillis() - jUptimeMillis3);
                                                    jSONObject.put("msg_count", messagesPerUserInitV2ResponseBody2.messages.size());
                                                    jSONObject.put("msg_source", 2);
                                                    IMMonitor.LIZJ(iMInitHandler.imSdkContext, "im_save_msg_list_duration", jSONObject);
                                                } catch (Exception e6) {
                                                    try {
                                                        CatcherTrace.reportThrowable(e6, "c.b.i.co.in.lin.ha.imi", "doin", "java/lang/Exception", ProfileManager.VERSION);
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.imi", "doin", "java/lang/Exception", ProfileManager.VERSION);
                                                        iMInitHandler.loge("IMInitHandler doInit", e);
                                                        HashMap map32 = new HashMap();
                                                        map32.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                                        iMInitHandler.getReportManager().h3(ClientMetricType.COUNTER, "init_msg_handle_fail", map32);
                                                        iMInitHandler.getIMPerfMonitor().V3(2, e);
                                                        iMInitHandler.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMInitHandler.doInit(int,ResponseBody)", false);
                                                        return new Pair(Long.valueOf(jMin), Long.valueOf(jMax));
                                                    }
                                                }
                                                try {
                                                    iMInitHandler.n += SystemClock.uptimeMillis() - jUptimeMillis3;
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.imi", "doin", "java/lang/Exception", ProfileManager.VERSION);
                                                    iMInitHandler.loge("IMInitHandler doInit", e);
                                                    HashMap map322 = new HashMap();
                                                    map322.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                                    iMInitHandler.getReportManager().h3(ClientMetricType.COUNTER, "init_msg_handle_fail", map322);
                                                    iMInitHandler.getIMPerfMonitor().V3(2, e);
                                                    iMInitHandler.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMInitHandler.doInit(int,ResponseBody)", false);
                                                    return new Pair(Long.valueOf(jMin), Long.valueOf(jMax));
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                            }
                                        } catch (Exception e9) {
                                            e = e9;
                                            jMax = 0;
                                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.imi", "doin", "java/lang/Exception", ProfileManager.VERSION);
                                            iMInitHandler.loge("IMInitHandler doInit", e);
                                            HashMap map3222 = new HashMap();
                                            map3222.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                            iMInitHandler.getReportManager().h3(ClientMetricType.COUNTER, "init_msg_handle_fail", map3222);
                                            iMInitHandler.getIMPerfMonitor().V3(2, e);
                                            iMInitHandler.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMInitHandler.doInit(int,ResponseBody)", false);
                                            return new Pair(Long.valueOf(jMin), Long.valueOf(jMax));
                                        }
                                    } else {
                                        jMax = 0;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        } catch (Exception e10) {
                            e = e10;
                        }
                    } catch (Exception e11) {
                        e = e11;
                    } catch (Throwable th6) {
                        th = th6;
                    }
                    try {
                        if (messagesPerUserInitV2ResponseBody2.conversations != null) {
                            iMInitHandler.I3(messagesPerUserInitV2ResponseBody2, iIntValue, map, map2);
                        }
                        iMInitHandler.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMInitHandler.doInit(int,ResponseBody)", true);
                    } catch (Exception e12) {
                        e = e12;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.imi", "doin", "java/lang/Exception", ProfileManager.VERSION);
                        iMInitHandler.loge("IMInitHandler doInit", e);
                        HashMap map32222 = new HashMap();
                        map32222.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                        iMInitHandler.getReportManager().h3(ClientMetricType.COUNTER, "init_msg_handle_fail", map32222);
                        iMInitHandler.getIMPerfMonitor().V3(2, e);
                        iMInitHandler.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMInitHandler.doInit(int,ResponseBody)", false);
                        return new Pair(Long.valueOf(jMin), Long.valueOf(jMax));
                    } catch (Throwable th7) {
                        th = th7;
                        iMInitHandler.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMInitHandler.doInit(int,ResponseBody)", false);
                        throw th;
                    }
                    return new Pair(Long.valueOf(jMin), Long.valueOf(jMax));
                }
            });
            dbTaskParams.LJFF = new ITaskCallback() { // from class: X.14lo
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    IMInitHandler iMInitHandler = this.a;
                    RequestItem requestItem2 = requestItem;
                    MessagesPerUserInitV2ResponseBody messagesPerUserInitV2ResponseBody2 = messagesPerUserInitV2ResponseBody;
                    Pair pair = (Pair) obj;
                    iMInitHandler.p += SystemClock.uptimeMillis() - jUptimeMillis2;
                    long jUptimeMillis3 = SystemClock.uptimeMillis();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("IMInitHandler handleResponse onCallback, has_more:");
                    sb2.append(messagesPerUserInitV2ResponseBody2.has_more);
                    sb2.append(", nextCursor:");
                    sb2.append(messagesPerUserInitV2ResponseBody2.next_cursor);
                    sb2.append(", isByUser:");
                    sb2.append(iMInitHandler.f);
                    sb2.append(", seqId:");
                    sb2.append(requestItem2.a);
                    iMInitHandler.logi(StringBuilderCache.release(sb2));
                    iMInitHandler.getIMClient().getBridge().onIMInitPageResult(iMInitHandler.d, ((Long) pair.first).longValue(), ((Long) pair.second).longValue());
                    if (messagesPerUserInitV2ResponseBody2.has_more.booleanValue() && messagesPerUserInitV2ResponseBody2.next_cursor != null) {
                        if (iMInitHandler.f) {
                            SPUtils sPUtils2 = iMInitHandler.getSPUtils();
                            sPUtils2.a.putLong(sPUtils2.e4(iMInitHandler.d, "im_init_page_cursor"), Long.valueOf(messagesPerUserInitV2ResponseBody2.next_cursor.longValue()));
                        }
                        iMInitHandler.r += SystemClock.uptimeMillis() - jUptimeMillis3;
                        iMInitHandler.G3(messagesPerUserInitV2ResponseBody2.next_cursor.longValue());
                        long jUptimeMillis4 = SystemClock.uptimeMillis();
                        if (iMInitHandler.getIMClient().getOptions().pullConversationMode == 1) {
                            if (!ImSdkWaitCheckerOptAB.LIZ(iMInitHandler.imSdkContext)) {
                                iMInitHandler.getWaitChecker().n3(true);
                            } else {
                                iMInitHandler.getWaitChecker().o3();
                            }
                        }
                        iMInitHandler.r += SystemClock.uptimeMillis() - jUptimeMillis4;
                    } else {
                        SPUtils sPUtils3 = iMInitHandler.getSPUtils();
                        sPUtils3.a.putBoolean(sPUtils3.e4(iMInitHandler.d, "im_init"), true);
                        iMInitHandler.getIMClient().getBridge().onIMInitResult(iMInitHandler.d, 2);
                        iMInitHandler.r += SystemClock.uptimeMillis() - jUptimeMillis3;
                        iMInitHandler.F3(true);
                        long jUptimeMillis5 = SystemClock.uptimeMillis();
                        if (!ImSdkWaitCheckerOptAB.LIZ(iMInitHandler.imSdkContext)) {
                            iMInitHandler.getWaitChecker().n3(true);
                        } else {
                            iMInitHandler.getWaitChecker().o3();
                        }
                        iMInitHandler.r += SystemClock.uptimeMillis() - jUptimeMillis5;
                        iMInitHandler.getIMPerfMonitor().J3(true, SystemClock.uptimeMillis() - iMInitHandler.j, iMInitHandler.g, iMInitHandler.h, iMInitHandler.i, IMError.LIZ(requestItem2), iMInitHandler.l, iMInitHandler.f7845m, iMInitHandler.n, iMInitHandler.o, iMInitHandler.p, iMInitHandler.q, iMInitHandler.r);
                    }
                    IMMonitor.LJI(requestItem2, true).LIZ();
                }
            };
            dbTaskParams.LJI = getExecutorFactory().LLLLLLLLL();
            executeDB(dbTaskParams);
            return;
        }
        if (this.f7846t < 10 && requestItem.e.status_code.intValue() != -1000 && requestItem.e.body != null) {
            this.f7846t++;
            G3(this.s);
            return;
        }
        getIMClient().getBridge().onIMInitResult(this.d, 1);
        this.r += SystemClock.uptimeMillis() - jUptimeMillis;
        F3(true);
        IMMonitor.LJI(requestItem, false).LIZ();
        getIMPerfMonitor().J3(false, SystemClock.uptimeMillis() - this.j, this.g, this.h, this.i, IMError.LIZ(requestItem), this.l, this.f7845m, this.n, this.o, this.p, this.q, this.r);
    }

    public final void I3(MessagesPerUserInitV2ResponseBody messagesPerUserInitV2ResponseBody, int i, Map<String, Message> map, Map<String, List<Message>> map2) {
        int iIntValue;
        Conversation conversationQ3;
        long jUptimeMillis = SystemClock.uptimeMillis();
        final HashMap map3 = new HashMap();
        for (ConversationInfoV2 conversationInfoV2 : messagesPerUserInitV2ResponseBody.conversations) {
            this.h++;
            List listP3 = getConvertUtils().p3(conversationInfoV2.conversation_id, conversationInfoV2.first_page_participants.participants, null);
            InterfaceC20383414ib iMConversationMemberDaoDelegate = getIMConversationMemberDaoDelegate();
            String str = conversationInfoV2.conversation_id;
            Integer num = conversationInfoV2.conversation_type;
            if (num == null) {
                iIntValue = -1;
            } else {
                iIntValue = num.intValue();
            }
            iMConversationMemberDaoDelegate.insertOrUpdateMemberNoTrans(str, iIntValue, listP3);
            if (getIMClient().getOptions().optOfflineMsgPullCost) {
                conversationQ3 = getConvertUtils().q3(i, conversationInfoV2, (Message) ((HashMap) map).get(conversationInfoV2.conversation_id), listP3, false);
                List<Message> list = (List) ((HashMap) map2).get(conversationInfoV2.conversation_id);
                long j = 0;
                if (list != null) {
                    for (Message message : list) {
                        if (!message.isDeleted() && message.getIndex() > conversationQ3.getReadIndex() && !message.isSelf() && message.getSvrStatus() == 0 && message.getReadStatus() == 0) {
                            j++;
                        }
                    }
                }
                conversationQ3.setUnreadCount(j);
            } else {
                conversationQ3 = getConvertUtils().q3(i, conversationInfoV2, null, null, true);
            }
            getIMConversationDaoDelegate().insertConversation(conversationQ3);
            map3.put(conversationQ3.getConversationId(), conversationQ3);
            if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                getDelayTaskWrapperManager().a.r3(i, conversationInfoV2.conversation_id);
            } else {
                getWaitChecker().s3(i, conversationInfoV2.conversation_id);
            }
            Boolean bool = conversationInfoV2.first_page_participants.has_more;
            if (bool != null && bool.booleanValue()) {
                if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                    getDelayTaskWrapperManager().c.g3(500L, conversationInfoV2.conversation_id);
                } else {
                    WaitChecker waitChecker = getWaitChecker();
                    String str2 = conversationInfoV2.conversation_id;
                    waitChecker.getClass();
                    if (!TextUtils.isEmpty(str2)) {
                        ((CopyOnWriteArraySet) waitChecker.g).add(str2);
                    }
                }
            }
        }
        if (getIMClient().getOptions().pullConversationMode == 1) {
            ThreadUtils.LIZJ(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.IMInitHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ConversationListModel conversationListModel = IMInitHandler.this.getConversationListModel();
                    ArrayList arrayList = new ArrayList(map3.values());
                    int i2 = conversationListModel.getIMClient().getOptions().firstLoadConversationCount;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ConversationListModel handlerInitConversionList, totalCount:");
                    sb.append(Integer.valueOf(arrayList.size()));
                    sb.append(", limit:");
                    sb.append(i2);
                    conversationListModel.logd(StringBuilderCache.release(sb));
                    if (!arrayList.isEmpty()) {
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.from("ConversationListModel_handlerInitConversionList");
                        builder.LIZ.conversations = (Conversation[]) arrayList.toArray(new Conversation[arrayList.size()]);
                        builder.withOldReason(18);
                        conversationListModel.k1(builder.build());
                    }
                }
            });
        }
        this.o += SystemClock.uptimeMillis() - jUptimeMillis;
    }

    public final void J3(MessageBody messageBody, int i, Map<String, Message> map, Map<String, List<Message>> map2, List<Message> list, MessagesPerUserInitV2ResponseBody messagesPerUserInitV2ResponseBody) {
        List<ConversationInfoV2> list2;
        boolean zR3;
        List<ConversationInfoV2> list3;
        Message message;
        if (messageBody == null) {
            return;
        }
        getStrangerManager().getClass();
        if (StrangerManager.l3(messageBody)) {
            getStrangerManager().k3(i, messageBody);
            return;
        }
        this.i++;
        SaveMsgResult saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(i, messageBody, true, 2);
        if (saveMsgResultO3 != null && saveMsgResultO3.LIZIZ) {
            HashMap map3 = (HashMap) map;
            Message message2 = (Message) map3.get(messageBody.conversation_id);
            if (message2 == null || ((message = saveMsgResultO3.message) != null && message.getOrderIndex() > message2.getOrderIndex())) {
                map3.put(messageBody.conversation_id, saveMsgResultO3.message);
            }
            HashMap map4 = (HashMap) map2;
            List arrayList = (List) map4.get(messageBody.conversation_id);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(saveMsgResultO3.message);
            map4.put(messageBody.conversation_id, arrayList);
            ((ArrayList) list).add(saveMsgResultO3.message);
            if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                if (this.f && (((list3 = messagesPerUserInitV2ResponseBody.conversations) == null || list3.isEmpty()) && !getDelayTaskWrapperManager().a.p3(i, messageBody.conversation_id))) {
                    getGetConversationInfoHandlerMultiInstanceExt().k3(i, messageBody);
                }
                getDelayTaskWrapperManager().a.m3(i, messageBody, true, null, 500L);
                return;
            }
            if (this.f && ((list2 = messagesPerUserInitV2ResponseBody.conversations) == null || list2.isEmpty())) {
                if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                    zR3 = getDelayTaskWrapperManager().a.p3(i, messageBody.conversation_id);
                } else {
                    zR3 = getWaitChecker().r3(i, messageBody.conversation_id);
                }
                if (!zR3) {
                    getGetConversationInfoHandlerMultiInstanceExt().k3(i, messageBody);
                }
            }
            if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                getDelayTaskWrapperManager().a.m3(i, messageBody, true, null, 500L);
            } else {
                getWaitChecker().j3(i, messageBody, null);
            }
        }
    }
}
