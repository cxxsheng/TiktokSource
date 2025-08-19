package com.bytedance.im.core.internal.link.handler;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.dependency.config.IMInitV2SlowdownConfig;
import com.bytedance.im.core.exp.IMSdkCmdV2ArchOpAB;
import com.bytedance.im.core.exp.ImColdLaunchIntAB;
import com.bytedance.im.core.exp.ImGroupMemberVersionExp;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt1AB;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.exp.ImSupportThreadSettings;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.link.handler.IMInitHandlerV2;
import com.bytedance.im.core.internal.manager.ConCoreInfoUpdateCreatorManager;
import com.bytedance.im.core.internal.manager.ConversationLastMsgInfoUpdateManager;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.internal.utils.SlimMessageRollBackUtils;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.DbUpdateConversationParam;
import com.bytedance.im.core.model.GroupMemberHelper;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.PreAsyncInfo;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.proto.ConversationInfoV2;
import com.bytedance.im.core.proto.ConversationMessage;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MemberParam;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageByInitRequestBody;
import com.bytedance.im.core.proto.MessageByInitResponseBody;
import com.bytedance.im.core.proto.MessageDirection;
import com.bytedance.im.core.proto.ParticipantsPage;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.report.ExceptionMonitor;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.report.IMSDKMonitor;
import com.bytedance.im.core.report.OnePageIMInitMsgMonitorInfo;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.im.core.utils.MergePigeonHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes37.dex */
public final class IMInitHandlerV2 extends IMBaseHandler {
    public int d;
    public int e;
    public final int f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f7847m;
    public long n;
    public long o;
    public long p;
    public volatile long q;
    public final OnePageIMInitMsgMonitorInfo r;
    public volatile long s;

    /* renamed from: t, reason: collision with root package name */
    public volatile long f7848t;
    public final long u;
    public boolean v;
    public boolean w;
    public String x;
    public long y;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.HIGH, DbType.MSG);
    }

    public final boolean G3() {
        if (getIMClient().getOptions().initV2GetOpt) {
            if (this.f7848t >= this.imSdkContext.getOptions().initConversationLimit || this.s - this.k >= this.imSdkContext.getOptions().initV2MillisTimeLimit) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Q3() {
        IMInitV2SlowdownConfig iMInitV2SlowdownConfig = getIMClient().getOptions().imInitV2SlowdownConfig;
        if (iMInitV2SlowdownConfig.enableSlowdown && iMInitV2SlowdownConfig.slowdownLevel1PageSize > 0 && iMInitV2SlowdownConfig.slowdownLevel1Duration > 0 && iMInitV2SlowdownConfig.slowdownLevel2PageSize > 0 && iMInitV2SlowdownConfig.slowdownLevel2Duration > 0) {
            int i = this.h;
            if (i > iMInitV2SlowdownConfig.slowdownLevel1PageSize || i > iMInitV2SlowdownConfig.slowdownLevel2PageSize) {
                return true;
            }
            return false;
        }
        loge("IMInitHandlerV2 disable slowdown");
        return false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getIMClient().getOptions().enableMergePiegonIMCloudSdk) {
            if (Q3()) {
                return ExecutorType.NORM_PRIORITY_SINGLE;
            }
            if (!this.v) {
                if (!getCommonUtil().useHandlerExecutor(2)) {
                    return null;
                }
                return ExecutorType.NORM_PRIORITY_SINGLE;
            }
            return ExecutorType.RECEIVE_MESSAGE_DB;
        }
        if (!this.v) {
            if (!getCommonUtil().useHandlerExecutor(2)) {
                return null;
            }
            return ExecutorType.NORM_PRIORITY_SINGLE;
        }
        return ExecutorType.RECEIVE_MESSAGE_DB;
    }

    /* renamed from: com.bytedance.im.core.internal.link.handler.IMInitHandlerV2$3, reason: invalid class name */
    public class AnonymousClass3 implements IRequestListener<List<Message>> {
        public AnonymousClass3() {
        }

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onFailure(IMError iMError) {
            IMInitHandlerV2.this.loge("getLoadMessageListener onFailure: ", iMError.toString());
        }

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onSuccess(List<Message> list) {
            final List<Message> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                Executor executorLLIILII = IMInitHandlerV2.this.getExecutorFactory().LLIILII();
                ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14gl
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        IMInitHandlerV2.AnonymousClass3 anonymousClass3 = this.a;
                        List<Message> list3 = list2;
                        IMInitHandlerV2 iMInitHandlerV2 = IMInitHandlerV2.this;
                        iMInitHandlerV2.getClass();
                        Message message = list3.get(0);
                        for (Message message2 : list3) {
                            if (message2.getOrderIndex() > message.getOrderIndex()) {
                                message = message2;
                            }
                        }
                        IMConversationDaoReadDelegate iMConversationDaoReadDelegate = iMInitHandlerV2.getIMConversationDaoReadDelegate();
                        String conversationId = message.getConversationId();
                        message.getConversationType();
                        Conversation conversationK3 = iMConversationDaoReadDelegate.k3(conversationId);
                        if (ImSdkHighFreqSqlOpt2AB.LIZ(iMInitHandlerV2.imSdkContext)) {
                            if (((ConversationLastMsgInfoUpdateManager) iMInitHandlerV2.getInstance(ConversationLastMsgInfoUpdateManager.class)).h3(conversationK3, list3)) {
                                DbUpdateConversationParam.Builder builder = new DbUpdateConversationParam.Builder();
                                builder.LIZIZ();
                                iMInitHandlerV2.getIMConversationDaoDelegate().LJJIJIL(conversationK3, builder.LIZ());
                            }
                        } else if (conversationK3 != null) {
                            conversationK3.setLastMessage(message);
                            ConversationExtUtilKt.LJIIZILJ(conversationK3, iMInitHandlerV2.imSdkContext);
                            iMInitHandlerV2.getIMConversationDaoDelegate().updateConversation(conversationK3);
                            return conversationK3;
                        }
                        return conversationK3;
                    }
                };
                ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14gm
                    @Override // com.bytedance.im.core.internal.task.ITaskCallback
                    public final void LLIIJI(Object obj) {
                        IMInitHandlerV2.AnonymousClass3 anonymousClass3 = this.a;
                        Conversation conversation = (Conversation) obj;
                        if (conversation != null) {
                            ConversationListModel conversationListModel = IMInitHandlerV2.this.getConversationListModel();
                            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                            builder.withConversation(conversation);
                            builder.LIZ.LIZJ = true;
                            builder.withOldReason(5);
                            builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                            builder.from("getLoadMessageListener");
                            conversationListModel.k1(builder.build());
                            return;
                        }
                        anonymousClass3.getClass();
                    }
                };
                IMInitHandlerV2 iMInitHandlerV2 = IMInitHandlerV2.this;
                DbTaskParams dbTaskParams = new DbTaskParams("IMInitHandlerV2_onSuccess", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable);
                dbTaskParams.LJFF = iTaskCallback;
                dbTaskParams.LJI = executorLLIILII;
                iMInitHandlerV2.executeDB(dbTaskParams);
                return;
            }
            IMInitHandlerV2 iMInitHandlerV22 = IMInitHandlerV2.this;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("result: ");
            sb.append(list2);
            iMInitHandlerV22.logi(StringBuilderCache.release(sb));
        }
    }

    public final long J3(long j) {
        long jW3 = getSPUtils().w3(this.f, "im_init_v2_real_duration");
        if (j == 0) {
            return jW3;
        }
        long j2 = jW3 + j;
        getSPUtils().A4(this.f, j2, "im_init_v2_real_duration");
        return j2;
    }

    public final long K3(int i) {
        long jW3 = getSPUtils().w3(this.f, "im_init_v2_real_conv_count");
        if (i == 0) {
            return jW3;
        }
        long j = jW3 + i;
        getSPUtils().A4(this.f, j, "im_init_v2_real_conv_count");
        return j;
    }

    public final long L3(int i) {
        long jW3 = getSPUtils().w3(this.f, "im_init_v2_real_total_msg_count");
        if (i == 0) {
            return jW3;
        }
        long j = jW3 + i;
        getSPUtils().A4(this.f, j, "im_init_v2_real_total_msg_count");
        return j;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.p3() && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.message_by_init != null) {
            return true;
        }
        return false;
    }

    public IMInitHandlerV2(IMSdkContext iMSdkContext, int i) {
        super(IMCMD.GET_MESSAGE_BY_INIT.getValue(), iMSdkContext);
        this.d = -1;
        this.e = 5;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.f7847m = 0L;
        this.n = 0L;
        this.o = 0L;
        this.p = 0L;
        this.q = 0L;
        this.r = new OnePageIMInitMsgMonitorInfo();
        this.s = 0L;
        this.f7848t = 0L;
        this.v = true;
        this.w = false;
        this.y = 0L;
        this.f = i;
        this.u = getUid();
    }

    public final void H3(String logId, List emptyCidList) {
        if (!((ArrayList) emptyCidList).isEmpty()) {
            ExceptionMonitor exceptionMonitor = IMSDKMonitor.LIZ;
            IMSdkContext iMSdkContext = this.imSdkContext;
            exceptionMonitor.getClass();
            Intrinsics.checkNotNullParameter(emptyCidList, "emptyCidList");
            Intrinsics.checkNotNullParameter(logId, "logId");
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMSdkContext);
            teaEventMonitorBuilder.LIZ = "im_sdk_error_conv";
            teaEventMonitorBuilder.LIZ(CollectionsKt___CollectionsKt.joinToString$default(emptyCidList, null, null, null, 0, null, null, 63, null), "error_msg");
            teaEventMonitorBuilder.LIZ(logId, "log_id");
            teaEventMonitorBuilder.LJ(1.0f);
        }
    }

    public final void M3(boolean z, final IMEnum.LoginSdkSource loginSdkSource) {
        boolean z2;
        final TraceLog traceLog = new TraceLog();
        traceLog.LIZIZ("IMInitHandlerV2_init", true);
        HashMap map = new HashMap();
        map.put("opID", Long.valueOf(traceLog.LIZ));
        map.put("inboxType", Integer.valueOf(this.f));
        map.put("isRetry", Boolean.valueOf(z));
        map.put("isFirstInit", Boolean.valueOf(this.v));
        map.put("hasInitingBox(mInboxType)", Boolean.valueOf(getTaskCheckerManager().f.LIZJ(Integer.valueOf(this.f))));
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.SESSION_LIST;
        logI(imsdkModuleTag, "IMInitHandlerV2_init", map);
        this.g = z;
        if (getTaskCheckerManager().f.LIZJ(Integer.valueOf(this.f))) {
            getIMDebugUtils().g3("duplicated call");
            return;
        }
        getWaitChecker().i = true;
        SPUtils sPUtils = getSPUtils();
        if (!sPUtils.a.getBoolean(sPUtils.e4(this.f, "im_init"), false)) {
            SPUtils sPUtils2 = getSPUtils();
            if (!sPUtils2.a.getBoolean(sPUtils2.e4(this.f, "im_init_v2"), false)) {
                SPUtils sPUtils3 = getSPUtils();
                sPUtils3.a.putBoolean(sPUtils3.f4("msg_flag_bits_updated"), true);
                getSPUtils().setConCoreInfoCreatorUpdated(true);
                getSPUtils().z4(this.f, 1);
                getTaskCheckerManager().f.LIZ(Integer.valueOf(this.f));
                getIMClient().getBridge().onIMInitResult(this.f, 0);
                this.k = SystemClock.uptimeMillis();
                this.f7848t = 0L;
                long jY3 = getSPUtils().y3(this.f);
                this.h = getSPUtils().t(this.f);
                if (jY3 > 0) {
                    ConversationListModel conversationListModel = getConversationListModel();
                    PreAsyncInfo.Builder builder = new PreAsyncInfo.Builder(getModuleDepend());
                    PreAsyncInfo preAsyncInfo = builder.LIZ;
                    preAsyncInfo.LIZ = true;
                    preAsyncInfo.LIZIZ = false;
                    builder.LIZJ(traceLog);
                    builder.LIZIZ("init_failCursor>0");
                    conversationListModel.P2(builder.LIZ());
                    this.v = true;
                    I3(jY3, false, traceLog);
                    return;
                }
                MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14m0
                    @Override // java.lang.Runnable
                    public final void run() {
                        IMInitHandlerV2 iMInitHandlerV2 = this.a;
                        iMInitHandlerV2.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        iMInitHandlerV2.getSPUtils().A4(iMInitHandlerV2.f, jCurrentTimeMillis, "im_init_v2_start_timestamp");
                        IMPerfMonitor iMPerfMonitor = iMInitHandlerV2.getIMPerfMonitor();
                        int i = iMInitHandlerV2.f;
                        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
                        teaEventMonitorBuilder.LIZ = "im_sdk_init_handler_start";
                        teaEventMonitorBuilder.LIZ(ProfileManager.VERSION, "use_new_init");
                        teaEventMonitorBuilder.LIZ(Long.valueOf(jCurrentTimeMillis), "start_time");
                        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "inbox_type");
                        teaEventMonitorBuilder.LJ(1.0f);
                    }
                });
                this.v = false;
                I3(0L, true, traceLog);
                return;
            }
        }
        traceLog.LIZIZ("IMInitHandlerV2_handleHasInited", false);
        HashMap map2 = new HashMap();
        map2.put("opID", Long.valueOf(traceLog.LIZ));
        map2.put("inboxType", Integer.valueOf(this.f));
        logI(imsdkModuleTag, "IMInitHandlerV2_handleHasInited already initialized", map2);
        SlimMessageRollBackUtils slimMessageRollBackUtils = getSlimMessageRollBackUtils();
        int i = this.f;
        if (slimMessageRollBackUtils.getSPUtils().L3(i) > -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inbox:");
        sb.append(i);
        sb.append(" alreadySaveRollBack: ");
        sb.append(z2);
        slimMessageRollBackUtils.logi(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isMessageSlimming: ");
        sb2.append(false);
        sb2.append(" alreadySave: ");
        sb2.append(z2);
        sb2.append(" needRollBack:");
        sb2.append(z2);
        sb2.append(" inbox:");
        sb2.append(i);
        sb2.append(" isMain: ");
        sb2.append(ThreadUtils.LIZIZ());
        slimMessageRollBackUtils.logi(StringBuilderCache.release(sb2));
        if (z2) {
            SlimMessageRollBackUtils slimMessageRollBackUtils2 = getSlimMessageRollBackUtils();
            int i2 = this.f;
            SPUtils sPUtils4 = slimMessageRollBackUtils2.getSPUtils();
            String strG4 = sPUtils4.g4(i2, "slim_roll_back_time_stamp");
            long j = sPUtils4.a.getLong(strG4, -1L);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("IMSDK_SPUtils key:");
            sb3.append(strG4);
            sb3.append(", version:");
            sb3.append(j);
            sPUtils4.logi(StringBuilderCache.release(sb3));
            long jL3 = slimMessageRollBackUtils2.getSPUtils().L3(i2);
            SPUtils sPUtils5 = slimMessageRollBackUtils2.getSPUtils();
            String strG42 = sPUtils5.g4(2, "slim_roll_back_consult_conv_version");
            long j2 = sPUtils5.a.getLong(strG42, -1L);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("IMSDK_SPUtils key:");
            sb4.append(strG42);
            sb4.append(", version:");
            sb4.append(j2);
            sPUtils5.logi(StringBuilderCache.release(sb4));
            SPUtils sPUtils6 = slimMessageRollBackUtils2.getSPUtils();
            String strG43 = sPUtils6.g4(i2, "slim_roll_back_strange_conv_version");
            long j3 = sPUtils6.a.getLong(strG43, 0L);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("IMSDK_SPUtils key:");
            sb5.append(strG43);
            sb5.append(", version:");
            sb5.append(j3);
            sPUtils6.logi(StringBuilderCache.release(sb5));
            long jJ2 = slimMessageRollBackUtils2.getSPUtils().j2(i2);
            long jM3 = slimMessageRollBackUtils2.getSPUtils().m3(2);
            long jO3 = slimMessageRollBackUtils2.getSPUtils().O3();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("rollBack() recentVersion fromVersion:");
            sb6.append(jJ2);
            sb6.append(" toVersion:");
            sb6.append(jL3);
            sb6.append(" consultVersion fromVersion:");
            sb6.append(jM3);
            sb6.append(" toVersion:");
            sb6.append(j2);
            sb6.append(" strangeVersion fromVersion:");
            sb6.append(jO3);
            sb6.append(" toVersion:");
            sb6.append(j3);
            sb6.append(" rollBackTimeStamp:");
            sb6.append(j);
            sb6.append("  isMain: ");
            sb6.append(ThreadUtils.LIZIZ());
            slimMessageRollBackUtils2.logi(StringBuilderCache.release(sb6));
            IMPerfMonitor iMPerfMonitor = slimMessageRollBackUtils2.getIMPerfMonitor();
            iMPerfMonitor.logi("monitorSlimingRollback()");
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
            teaEventMonitorBuilder.LIZ = "message_slimming_roll_back";
            teaEventMonitorBuilder.LJ(1.0f);
            SPUtils sPUtils7 = slimMessageRollBackUtils2.getSPUtils();
            String strG44 = sPUtils7.g4(i2, "slim_roll_back_time_stamp");
            sPUtils7.a.putLong(strG44, -1L);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("IMSDK_SPUtils key:");
            sb7.append(strG44);
            sb7.append(", version:");
            sb7.append(-1L);
            sPUtils7.logi(StringBuilderCache.release(sb7));
            SPUtils sPUtils8 = slimMessageRollBackUtils2.getSPUtils();
            String strG45 = sPUtils8.g4(i2, "slim_roll_back_recent_conv_version");
            sPUtils8.a.putLong(strG45, -1L);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("IMSDK_SPUtils key:");
            sb8.append(strG45);
            sb8.append(", version:");
            sb8.append(-1L);
            sPUtils8.logi(StringBuilderCache.release(sb8));
        }
        traceLog.LIZIZ("IMInitHandlerV2_markAllSendingFailed", true);
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14mG
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                IMInitHandlerV2 iMInitHandlerV2 = this.a;
                TraceLog traceLog2 = traceLog;
                IMEnum.LoginSdkSource loginSdkSource2 = loginSdkSource;
                iMInitHandlerV2.getIMClient().getBridge().onIMInitResult(iMInitHandlerV2.f, 3);
                iMInitHandlerV2.F3(false, true, traceLog2, loginSdkSource2);
            }
        };
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!context.getOptions().optConfig.LJ() && !ImColdLaunchIntAB.LIZ(this.imSdkContext)) {
            DbTaskParams dbTaskParams = new DbTaskParams("IMInitHandlerV2_markAllSendingFailed", DbType.MSG, DbAction.WRITE, DbExePriority.LOW, new ITaskRunnable() { // from class: X.14kh
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMInitHandlerV2 iMInitHandlerV2 = this.a;
                    if (iMInitHandlerV2.getIMClient().getOptions().autoRetrySend) {
                        return Boolean.TRUE;
                    }
                    return Boolean.valueOf(iMInitHandlerV2.getIMMsgDaoDelegate().markUnSendFail());
                }
            });
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
        } else {
            iTaskCallback.LLIIJI(null);
        }
        getMsgMultiTableOptManager().a = true;
        getConCoreInfoUpdateCreatorManager().getClass();
        ConCoreInfoUpdateCreatorManager.a = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0158  */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x3(final com.bytedance.im.core.internal.queue.RequestItem r41, java.lang.Runnable r42) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.IMInitHandlerV2.x3(com.bytedance.im.core.internal.queue.RequestItem, java.lang.Runnable):void");
    }

    public final void I3(long j, boolean z, TraceLog traceLog) {
        MemberParam memberParam;
        if (this.g) {
            this.x = "retry";
        } else if (j <= 0) {
            this.x = "firstInit";
        } else {
            this.x = "loadMore";
        }
        traceLog.LIZIZ("IMInitHandlerV2_get", true);
        HashMap map = new HashMap();
        map.put("opID", Long.valueOf(traceLog.LIZ));
        map.put("version", Long.valueOf(j));
        map.put("isFirstRequest", Boolean.valueOf(z));
        map.put("mPageSize", Integer.valueOf(this.h));
        map.put("callPath", traceLog.LIZ());
        logI(ImsdkModuleTag.SESSION_LIST, "IMInitHandlerV2_get", map);
        MessageByInitRequestBody.Builder builder = new MessageByInitRequestBody.Builder();
        builder.page(Integer.valueOf(this.h + 1));
        if (!z) {
            builder.version(Long.valueOf(j));
        }
        int i = this.d;
        if (i > 0) {
            builder.conv_limit(Integer.valueOf(i));
        }
        GroupMemberHelper groupMemberHelper = getGroupMemberHelper();
        groupMemberHelper.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDefaultMemberParam from:");
        sb.append("IMInitHandlerV2 ");
        groupMemberHelper.logi(StringBuilderCache.release(sb));
        if (!ImGroupMemberVersionExp.LIZ(groupMemberHelper.imSdkContext)) {
            memberParam = null;
        } else {
            memberParam = new MemberParam(1, -1L);
        }
        builder.member_param(memberParam);
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.message_by_init(builder.build());
        RequestBody requestBodyBuild = builder2.build();
        SendRequestParams sendRequestParams = new SendRequestParams();
        sendRequestParams.LIZJ = traceLog;
        sendRequestParams.LIZIZ = this.f;
        sendRequestParams.LIZ = requestBodyBuild;
        D3(sendRequestParams);
        this.l = SystemClock.uptimeMillis();
        MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14m2
            @Override // java.lang.Runnable
            public final void run() {
                IMInitHandlerV2 iMInitHandlerV2 = this.a;
                OnePageIMInitMsgMonitorInfo onePageIMInitMsgMonitorInfo = iMInitHandlerV2.r;
                onePageIMInitMsgMonitorInfo.LIZ = SystemClock.uptimeMillis();
                onePageIMInitMsgMonitorInfo.LIZIZ = 0L;
                onePageIMInitMsgMonitorInfo.LIZJ = 0;
                onePageIMInitMsgMonitorInfo.LIZLLL = 0L;
                onePageIMInitMsgMonitorInfo.LJ = 0L;
                onePageIMInitMsgMonitorInfo.LJFF = 0L;
                onePageIMInitMsgMonitorInfo.LJI = 0;
                IMPerfMonitor iMPerfMonitor = iMInitHandlerV2.getIMPerfMonitor();
                int i2 = iMInitHandlerV2.f;
                int i3 = iMInitHandlerV2.h;
                TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
                teaEventMonitorBuilder.LIZ = "im_sdk_init_handler_once_start";
                teaEventMonitorBuilder.LIZ(ProfileManager.VERSION, "use_new_init");
                teaEventMonitorBuilder.LIZ(Integer.valueOf(i3), "page_size");
                teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "inbox_type");
                teaEventMonitorBuilder.LJ(1.0f);
            }
        });
    }

    public final Message P3(MessageBody messageBody, Message message, List<Message> list) {
        long orderIndex;
        if (messageBody == null) {
            return message;
        }
        SaveMsgResult saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(this.f, messageBody, true, 2);
        boolean z = false;
        if (saveMsgResultO3 != null && saveMsgResultO3.LIZIZ) {
            list.add(saveMsgResultO3.message);
            long orderIndex2 = saveMsgResultO3.message.getOrderIndex();
            if (message != null) {
                orderIndex = message.getOrderIndex();
            } else {
                orderIndex = Long.MIN_VALUE;
            }
            if (orderIndex2 > orderIndex && !saveMsgResultO3.message.isDeleted() && saveMsgResultO3.message.getSvrStatus() == 0) {
                message = saveMsgResultO3.message;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("currentMessageOrderIndex lower lastMessage or lastMsg is Null?");
                if (message == null) {
                    z = true;
                }
                sb.append(z);
                sb.append(",old:");
                sb.append(orderIndex);
                sb.append(",current:");
                sb.append(orderIndex2);
                sb.append(" msg delete ");
                sb.append(saveMsgResultO3.message.isDeleted());
                sb.append(" svr status ");
                sb.append(saveMsgResultO3.message.getSvrStatus());
                logi(StringBuilderCache.release(sb));
            }
            if (!ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                getWaitChecker().j3(this.f, messageBody, null);
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("saveMsgResult fail,result  null?");
            if (saveMsgResultO3 == null) {
                z = true;
            }
            sb2.append(z);
            logi(StringBuilderCache.release(sb2));
        }
        this.i++;
        return message;
    }

    public final void N3(final boolean z, MessageByInitResponseBody messageByInitResponseBody, RequestItem requestItem) {
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        long jCurrentTimeMillis;
        boolean z5;
        Boolean bool;
        TraceLog traceLog = requestItem.z;
        Response response = requestItem.e;
        if (response == null) {
            str = null;
            z3 = true;
            z4 = true;
            z2 = true;
        } else {
            ResponseBody responseBody = response.body;
            str = response.error_desc;
            if (responseBody == null) {
                z4 = true;
                z2 = true;
                z3 = false;
            } else {
                if (responseBody.message_by_init == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = false;
                z4 = false;
            }
        }
        HashMap map = new HashMap();
        map.put("opID", Long.valueOf(traceLog.LIZ));
        map.put("isSuccess", Boolean.valueOf(z));
        map.put("errorDesc", str);
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.SESSION_LIST;
        logI(imsdkModuleTag, "IMInitHandlerV2_onResponseResult", map);
        final long jJ3 = J3(0L);
        long jW3 = getSPUtils().w3(this.f, "im_init_v2_start_timestamp");
        if (jW3 > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - jW3;
        } else {
            jCurrentTimeMillis = -1;
        }
        if (z) {
            TraceLog traceLog2 = requestItem.z;
            traceLog2.LIZIZ("IMInitHandlerV2_handleResponseSuccess", true);
            if (messageByInitResponseBody.next_init_version != null && (bool = messageByInitResponseBody.has_more) != null && bool.booleanValue()) {
                getSPUtils().D4(this.f, messageByInitResponseBody.next_init_version.longValue());
                getSPUtils().C4(this.f, this.h);
            }
            Boolean bool2 = messageByInitResponseBody.has_more;
            if ((bool2 == null || bool2.booleanValue()) && messageByInitResponseBody.next_init_version != null) {
                z5 = false;
            } else {
                z5 = true;
            }
            boolean zG3 = G3();
            HashMap map2 = new HashMap();
            map2.put("opID", Long.valueOf(traceLog2.LIZ));
            map2.put("isInitOver", Boolean.valueOf(z5));
            map2.put("breakGetConversation", Boolean.valueOf(zG3));
            map2.put("body.next_init_version", messageByInitResponseBody.next_init_version);
            logI(imsdkModuleTag, "IMInitHandlerV2_handleResponseSuccess", map2);
            if (zG3 || z5) {
                getIMClient().getBridge().onIMInitResult(this.f, 2);
                if (z5) {
                    getSPUtils().v3(3);
                    SPUtils sPUtils = getSPUtils();
                    sPUtils.a.putBoolean(sPUtils.e4(this.f, "im_init_v2"), true);
                    getSPUtils().D4(this.f, -1L);
                }
                F3(true, true, traceLog2, IMEnum.LoginSdkSource.INTERNAL);
                MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14mM
                    @Override // java.lang.Runnable
                    public final void run() {
                        IMInitHandlerV2 iMInitHandlerV2 = this.a;
                        iMInitHandlerV2.getSPUtils().A4(iMInitHandlerV2.f, 0L, "im_init_v2_real_duration");
                        iMInitHandlerV2.getSPUtils().A4(iMInitHandlerV2.f, 0L, "im_init_v2_start_timestamp");
                        iMInitHandlerV2.getSPUtils().A4(iMInitHandlerV2.f, 0L, "im_init_v2_real_total_msg_count");
                        iMInitHandlerV2.getSPUtils().A4(iMInitHandlerV2.f, 0L, "im_init_v2_real_conv_count");
                    }
                });
                String str2 = str;
                getIMPerfMonitor().I3(true, SystemClock.uptimeMillis() - this.k, this.h, this.j, this.i, IMError.LIZ(requestItem), this.f7847m, this.n, this.o, this.p, this.f, z3, z4, z2, str2, G3(), jJ3, jCurrentTimeMillis, K3(0), L3(0), getSPUtils().w3(this.f, "im_init_v2_start_timestamp"), this.x);
            }
            if (Q3()) {
                boolean z6 = this.v;
                if (!this.w) {
                    traceLog2.LIZIZ("IMInitHandlerV2_afterIMInitOnSlowdownGet", true);
                    this.w = true;
                    getIMClient().getBridge().onIMInitResult(this.f, 4);
                    F3(z6, true, traceLog2, IMEnum.LoginSdkSource.INTERNAL);
                }
            }
        } else {
            getSPUtils().z4(this.f, 2);
            getIMClient().getBridge().onIMInitResult(this.f, 1);
            F3(true, false, traceLog, IMEnum.LoginSdkSource.INTERNAL);
            getIMPerfMonitor().I3(false, SystemClock.uptimeMillis() - this.k, this.h, this.j, this.i, IMError.LIZ(requestItem), this.f7847m, this.n, this.o, this.p, this.f, z3, z4, z2, str, G3(), jJ3, jCurrentTimeMillis, L3(0), K3(0), getSPUtils().w3(this.f, "im_init_v2_start_timestamp"), this.x);
        }
        final long j = jCurrentTimeMillis;
        MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14m1
            @Override // java.lang.Runnable
            public final void run() {
                String str3;
                IMInitHandlerV2 iMInitHandlerV2 = this.a;
                boolean z7 = z;
                long j2 = jJ3;
                long j3 = j;
                IMPerfMonitor iMPerfMonitor = iMInitHandlerV2.getIMPerfMonitor();
                OnePageIMInitMsgMonitorInfo onePageIMInitMsgMonitorInfo = iMInitHandlerV2.r;
                int i = iMInitHandlerV2.f;
                int i2 = iMInitHandlerV2.h;
                TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
                teaEventMonitorBuilder.LIZ = "im_sdk_init_handler_once";
                if (z7) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                teaEventMonitorBuilder.LIZ(str3, "is_success");
                teaEventMonitorBuilder.LIZ(Long.valueOf(onePageIMInitMsgMonitorInfo.LIZIZ), "total_cost");
                teaEventMonitorBuilder.LIZ(Integer.valueOf(onePageIMInitMsgMonitorInfo.LJI), "conv_count");
                teaEventMonitorBuilder.LIZ(Integer.valueOf(onePageIMInitMsgMonitorInfo.LIZJ), "total_msg_count");
                teaEventMonitorBuilder.LIZ(Long.valueOf(onePageIMInitMsgMonitorInfo.LIZLLL), "response_time_cost");
                teaEventMonitorBuilder.LIZ(Long.valueOf(onePageIMInitMsgMonitorInfo.LJ), "save_msg_list_time_cost");
                teaEventMonitorBuilder.LIZ(Long.valueOf(onePageIMInitMsgMonitorInfo.LJFF), "save_conversation_list_time_cost");
                teaEventMonitorBuilder.LIZ(ProfileManager.VERSION, "use_new_init");
                teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "page_size");
                teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "inbox_type");
                teaEventMonitorBuilder.LIZ(Long.valueOf(j2), "real_duration");
                teaEventMonitorBuilder.LIZ(Long.valueOf(j3), "total_duration");
                teaEventMonitorBuilder.LJ(1.0f);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F3(boolean r15, boolean r16, com.bytedance.im.core.model.metrics.TraceLog r17, com.bytedance.im.core.client.IMEnum.LoginSdkSource r18) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.IMInitHandlerV2.F3(boolean, boolean, com.bytedance.im.core.model.metrics.TraceLog, com.bytedance.im.core.client.IMEnum$LoginSdkSource):void");
    }

    public final void S3(final TraceLog traceLog, final List list, final List list2, final List list3, final List list4) {
        if (getIMClient().getOptions().pullConversationMode == 1) {
            if (!isPigeon()) {
                ensureInSubThread("IMInitHandlerV2_tryInitConversationList", new ITaskRunnable() { // from class: X.14mU
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() throws JSONException {
                        IMInitHandlerV2 iMInitHandlerV2 = this.a;
                        TraceLog traceLog2 = traceLog;
                        List list5 = list;
                        List list6 = list2;
                        List list7 = list3;
                        List list8 = list4;
                        iMInitHandlerV2.getClass();
                        traceLog2.LIZIZ("IMInitHandlerV2_tryInitConversationList1", true);
                        iMInitHandlerV2.getConversationListModel().n3(list5, list6, list7, list8, traceLog2);
                        return null;
                    }
                }, null);
            } else {
                getIMHandlerCenter().postRunnable(this.u, new Runnable() { // from class: X.14mT
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        IMInitHandlerV2 iMInitHandlerV2 = this.a;
                        TraceLog traceLog2 = traceLog;
                        List list5 = list;
                        List list6 = list2;
                        List list7 = list3;
                        List list8 = list4;
                        iMInitHandlerV2.getClass();
                        traceLog2.LIZIZ("IMInitHandlerV2_tryInitConversationList2", true);
                        iMInitHandlerV2.getConversationListModel().n3(list5, list6, list7, list8, traceLog2);
                    }
                });
            }
        }
    }

    public final Conversation R3(ConversationInfoV2 conversationInfoV2, Message message, List<Member> list, long j, List<Message> list2) {
        Conversation conversation;
        Conversation conversation2 = getIMConversationDaoDelegate().getConversation(conversationInfoV2.conversation_id);
        if (conversation2 != null) {
            conversation = getConvertUtils().k3("IMInitHandlerV2_1", this.f, conversation2, conversationInfoV2, 0L, message, list, false).LIZ;
            conversation.setUnreadCount(conversation.getBadgeCount() - conversation.getReadBadgeCount());
            if (ImSupportThreadSettings.LIZ(this.imSdkContext)) {
                conversation.setTotalThreadImportantUnreadBadgeCount(conversation.getTotalThreadImportantBadgeCount() - conversation.getTotalThreadImportantReadBadgeCount());
                conversation.setThreadImportantUnreadBadgeCount(conversation.getThreadImportantBadgeCount() - conversation.getThreadImportantReadBadgeCount());
            }
            if (ImSdkHighFreqSqlOpt1AB.LIZ(this.imSdkContext)) {
                ((ConversationLastMsgInfoUpdateManager) getInstance(ConversationLastMsgInfoUpdateManager.class)).h3(conversation, list2);
            }
            if (getIMConversationDaoDelegate().updateConversation(conversation)) {
                if (!ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                    getWaitChecker().s3(this.f, conversation.getConversationId());
                }
            } else if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                getDelayTaskWrapperManager().a.j3(this.f, conversationInfoV2.conversation_short_id.longValue(), conversationInfoV2.inbox_type.intValue(), conversation.getUpdatedTime(), conversationInfoV2.conversation_id);
                return conversation;
            }
        } else {
            conversation = getConvertUtils().k3("IMInitHandlerV2_2", this.f, null, conversationInfoV2, 0L, message, list, false).LIZ;
            conversation.setUnreadCount(conversation.getBadgeCount() - conversation.getReadBadgeCount());
            if (ImSupportThreadSettings.LIZ(this.imSdkContext)) {
                conversation.setTotalThreadImportantUnreadBadgeCount(conversation.getTotalThreadImportantBadgeCount() - conversation.getTotalThreadImportantReadBadgeCount());
                conversation.setThreadImportantUnreadBadgeCount(conversation.getThreadImportantBadgeCount() - conversation.getThreadImportantReadBadgeCount());
            }
            conversation.setLegalUid(j);
            if (getDebugConfigUtils().isDebug()) {
                conversation.setLegalFrom("IMInitHandlerV2");
            }
            if (ImSdkHighFreqSqlOpt1AB.LIZ(this.imSdkContext)) {
                ((ConversationLastMsgInfoUpdateManager) getInstance(ConversationLastMsgInfoUpdateManager.class)).h3(conversation, list2);
            }
            getLabelManager().g3(conversation, "doInit");
            if (getIMConversationDaoDelegate().insertConversation(conversation)) {
                if (!ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                    getWaitChecker().s3(this.f, conversation.getConversationId());
                    return conversation;
                }
            } else if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                getDelayTaskWrapperManager().a.j3(this.f, conversationInfoV2.conversation_short_id.longValue(), conversationInfoV2.inbox_type.intValue(), conversation.getUpdatedTime(), conversationInfoV2.conversation_id);
                return conversation;
            }
        }
        return conversation;
    }

    public final void T3(long j, long j2, long j3, long j4, long j5, long j6) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateVersionCursorCmdIndex newRecentVersion: ");
        sb.append(j);
        sb.append(" newUserCursor: ");
        sb.append(j2);
        sb.append(" newCmdIndex: ");
        sb.append(j3);
        sb.append(" newMarkReadVersion: ");
        sb.append(j4);
        sb.append(" cmdMessageChainV2Index ");
        sb.append(j5);
        sb.append(" recentCmdConvVersion ");
        sb.append(j6);
        logi("IMInitHandlerV2 ", StringBuilderCache.release(sb));
        if (j > getSPUtils().j2(this.f)) {
            getSPUtils().M4(this.f, j);
        }
        if (j3 > getSPUtils().l3(this.f)) {
            SPUtils.R3(this.q, this.imSdkContext).LLIZ(this.f, j3);
        }
        getGetUserMsgHandlerV2MultiInstanceExt().g3(this.f, Long.valueOf(j4));
        if (IMSdkCmdV2ArchOpAB.LIZ(this.imSdkContext)) {
            if (j5 > getCmdMessageChainV2Helper().g3(this.f)) {
                getCmdMessageChainV2Helper().j3(this.f, j5);
            }
            if (j6 > getRecentCmdConvHelper().g3(this.f)) {
                getRecentCmdConvHelper().i3(this.f, j6);
            }
        }
    }

    public final void O3(final ConversationMessage conversationMessage, List<Conversation> list, List<Conversation> list2, List<Conversation> list3, List<Conversation> list4, List<String> list5, final long j, StringBuilder sb) {
        final ConversationInfoV2 conversationInfoV2;
        Message messageP3;
        int iIntValue;
        Conversation conversationR3;
        if (conversationMessage != null && conversationMessage.messages != null && (conversationInfoV2 = conversationMessage.conversations) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start to process one conversation,cid:");
            sb2.append(conversationInfoV2.conversation_id);
            logi(StringBuilderCache.release(sb2));
            final ArrayList arrayList = new ArrayList();
            long jUptimeMillis = SystemClock.uptimeMillis();
            boolean zO3 = getIMDBManager().o3();
            List<? extends Member> listP3 = null;
            if (zO3) {
                messageP3 = (Message) getIMMessageDBProxy().v3(conversationMessage.conversations.conversation_id, "process_conv_messages_split", new Function0() { // from class: X.14mO
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        IMInitHandlerV2 iMInitHandlerV2 = this.a;
                        ConversationMessage conversationMessage2 = conversationMessage;
                        List<Message> list6 = arrayList;
                        iMInitHandlerV2.getClass();
                        Iterator<MessageBody> it = conversationMessage2.messages.iterator();
                        Message messageP32 = null;
                        while (it.hasNext()) {
                            messageP32 = iMInitHandlerV2.P3(it.next(), messageP32, list6);
                        }
                        return messageP32;
                    }
                });
            } else {
                Iterator<MessageBody> it = conversationMessage.messages.iterator();
                messageP3 = null;
                while (it.hasNext()) {
                    messageP3 = P3(it.next(), messageP3, arrayList);
                }
            }
            final long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
            this.n += jUptimeMillis2;
            MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14mn
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.r.LJ = jUptimeMillis2;
                }
            });
            long jUptimeMillis3 = SystemClock.uptimeMillis();
            Integer num = conversationInfoV2.conversation_type;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            ParticipantsPage participantsPage = conversationInfoV2.first_page_participants;
            if (participantsPage != null && participantsPage.participants != null) {
                listP3 = getConvertUtils().p3(conversationInfoV2.conversation_id, conversationInfoV2.first_page_participants.participants, null);
            }
            if (zO3) {
                final int i = iIntValue;
                final List<? extends Member> list6 = listP3;
                final Message message = messageP3;
                conversationR3 = (Conversation) getSplitConvDBProxy().u3("IMInit.processConversation", new Function0() { // from class: X.14mP
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        IMInitHandlerV2 iMInitHandlerV2 = this.a;
                        ConversationInfoV2 conversationInfoV22 = conversationInfoV2;
                        int i2 = i;
                        List<? extends Member> list7 = list6;
                        Message message2 = message;
                        long j2 = j;
                        List<Message> list8 = arrayList;
                        iMInitHandlerV2.getIMConversationMemberDaoDelegate().insertOrUpdateMemberNoTrans(conversationInfoV22.conversation_id, i2, list7);
                        return iMInitHandlerV2.R3(conversationInfoV22, message2, list7, j2, list8);
                    }
                });
            } else {
                getIMConversationMemberDaoDelegate().insertOrUpdateMemberNoTrans(conversationInfoV2.conversation_id, iIntValue, listP3);
                conversationR3 = R3(conversationInfoV2, messageP3, listP3, j, arrayList);
            }
            if (conversationR3.isInStrangerBox()) {
                ((ArrayList) list2).add(conversationR3);
            } else if (conversationR3.isFolded() && getFoldGroupBoxManager().g3()) {
                ((ArrayList) list3).add(conversationR3);
            } else if (getIMClient().getOptions().enableNotDisplayConversation && !conversationR3.isDisplayed()) {
                ((ArrayList) list4).add(conversationR3);
            } else {
                ((ArrayList) list).add(conversationR3);
            }
            sb.append(conversationR3.getConversationId());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            this.j++;
            final long jUptimeMillis4 = SystemClock.uptimeMillis() - jUptimeMillis3;
            this.o += jUptimeMillis4;
            MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14mo
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.r.LJFF = jUptimeMillis4;
                }
            });
            if (messageP3 == null) {
                ((ArrayList) list5).add(conversationR3.getConversationId());
                logi("lastMsg is null need request more msg");
                if (getOptions().recentLinkConfig.pullMoreMsgWhenInit) {
                    new LoadMessageHandler(this.imSdkContext, new AnonymousClass3()).G3(conversationR3, conversationR3.getInboxType(), conversationR3.getConversationId(), conversationR3.getConversationShortId(), MessageDirection.OLDER, Long.MAX_VALUE, 50);
                }
            }
        }
    }
}
