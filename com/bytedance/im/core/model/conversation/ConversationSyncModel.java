package com.bytedance.im.core.model.conversation;

import X.InterfaceC20414914ng;
import X.InterfaceC20415614nn;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.abtest.InitUnreadConfig;
import com.bytedance.im.core.db.model.ConversationLoadMetrics;
import com.bytedance.im.core.db.model.IMConversationBuildParams;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.AsyncRangeInfo;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.PreAsyncInfo;
import com.bytedance.im.core.model.UnReadCountHelper;
import com.bytedance.im.core.model.conversation.ConversationSyncModel;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S0201000_41;
import kotlin.jvm.internal.ALambdaS160S0400000_41;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class ConversationSyncModel extends MultiInstanceBaseObject {
    public final InterfaceC20415614nn a;
    public volatile boolean b;
    public final ConversationLoadMetrics c;
    public long d;
    public long e;
    public boolean f;
    public volatile boolean g;
    public volatile boolean h;
    public final AtomicInteger i;
    public volatile boolean j;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    public final void P2(PreAsyncInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationSyncModel.forceAsync():start,from=");
        sb.append(info.LIZJ);
        sb.append(' ');
        sb.append(getIMClient().getOptions().paginationLoad);
        sb.append(' ');
        sb.append(getIMClient().isPagination());
        sb.append(' ');
        sb.append(getIMClient().updatePaginationFlag());
        logi(StringBuilderCache.release(sb));
        if (getIMClient().getOptions().paginationLoad && getIMClient().isPagination()) {
            k3(info);
        } else if (getIMClient().updatePaginationFlag()) {
            k3(info);
        } else {
            this.g = true;
        }
    }

    public final void g3(AsyncRangeInfo params) {
        Intrinsics.checkNotNullParameter(params, "params");
        logI(ImsdkModuleTag.SESSION_LIST, "ConversationSyncModel_asyncRange begin", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(params.LJ.LIZ)), TuplesKt.to("maxSortOrder", Long.valueOf(params.LIZIZ)), TuplesKt.to("minSortOrder", Long.valueOf(params.LIZJ)), TuplesKt.to("limit", Integer.valueOf(params.LIZLLL)), TuplesKt.to("isSyncing", Boolean.valueOf(this.f)), TuplesKt.to("hasPreAsync", Boolean.valueOf(this.j)), TuplesKt.to("uid", Long.valueOf(getUid()))));
        if (this.b) {
            return;
        }
        if (!this.j) {
            PreAsyncInfo.Builder builder = new PreAsyncInfo.Builder(getModuleDepend());
            builder.LIZ.LIZIZ = true;
            builder.LIZJ(params.LJ);
            builder.LIZIZ("beforeAsyncRange");
            P2(builder.LIZ());
            return;
        }
        this.b = true;
        executeDB(new DbTaskParams("ConversationSyncModel_asyncRange2", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, new ConversationSyncModel$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(new ALambdaS566S0200000_41(this, params, 43))));
    }

    public final void i3(boolean z) {
        final IMConversationBuildParams iMConversationBuildParams = new IMConversationBuildParams();
        iMConversationBuildParams.LIZ();
        List<Conversation> list = (List) executeReadBlock("consumeAllUnreadConversation", DbType.CONV, DbExePriority.NORMAL, CollectionsKt__CollectionsKt.emptyList(), new ITaskRunnable() { // from class: com.bytedance.im.core.model.conversation.ConversationSyncModel$calculateConversationUnreadCountWithReport$conversations$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return this.a.getIMConversationDaoDelegate().LJJJLIIL(iMConversationBuildParams);
            }
        });
        Intrinsics.checkNotNull(list);
        for (final Conversation conversation : list) {
            UnReadCountHelper unReadCountHelper = getUnReadCountHelper();
            unReadCountHelper.g3(conversation, "ConversationSyncModel_calculateConversationUnreadCountWithReport", unReadCountHelper.n3(), false);
            if (z) {
                final ConversationListModel conversationListModel = getConversationListModel();
                conversationListModel.getClass();
                if (conversation.getLastMessage() != null && conversation.getLastMessage().getCreatedAt() != conversation.getLastMessageCreateTime() && conversationListModel.getAspectWrapper().f2(conversation.getLastMessage(), "ConversationListModel.updateConversationLastMsgCreateTime")) {
                    conversationListModel.executeDB(new DbTaskParams("ConversationListModel_updateConversationLastMsgCreateTime", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, new ITaskRunnable() { // from class: X.14jv
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            ConversationListModel conversationListModel2 = conversationListModel;
                            Conversation conversation2 = conversation;
                            conversationListModel2.getIMConversationDaoDelegate().M(conversation2, conversation2.getLastMessage());
                            return null;
                        }
                    }));
                }
            }
        }
        UnReadCountHelper unReadCountHelper2 = getUnReadCountHelper();
        unReadCountHelper2.g = true;
        if (!unReadCountHelper2.f && !unReadCountHelper2.imSdkContext.isPigeon()) {
            unReadCountHelper2.f = true;
            unReadCountHelper2.r3(true);
        }
    }

    public final void j3(PreAsyncInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        InitUnreadConfig initUnreadConfig = getIMClient().getOptions().unreadConfig;
        logI(ImsdkModuleTag.UNREAD, "calculateUnreadCount start unreadConfig", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(info.LIZLLL.LIZ)), TuplesKt.to("needCalculateUnreadCount", Boolean.valueOf(info.LIZIZ))));
        if (info.LIZIZ) {
            info.LIZLLL.LIZIZ("ConversationSyncModel_calculateUnreadCount", true);
            this.c.begin("unread_count_cost");
            int i = initUnreadConfig.c;
            if (getCommonUtil().h3()) {
                info.LIZLLL.LIZIZ("pscl4", false);
                ALambdaS129S0201000_41 aLambdaS129S0201000_41 = new ALambdaS129S0201000_41(this, i, info, 4);
                if (initUnreadConfig.b) {
                    info.LIZLLL.LIZIZ("pscl8", false);
                    DbTaskParams dbTaskParams = new DbTaskParams("ConversationSyncModel_computeBizUnreadCount", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, new ConversationSyncModel$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(aLambdaS129S0201000_41));
                    dbTaskParams.LJI = getExecutorFactory().LLIIIZ();
                    executeDB(dbTaskParams);
                } else {
                    info.LIZLLL.LIZIZ("pscl9", false);
                    aLambdaS129S0201000_41.invoke();
                }
            } else {
                info.LIZLLL.LIZIZ("pscl10", false);
                SPUtils sPUtils = getSPUtils();
                if (sPUtils.a.getInt(sPUtils.f4("unread_opt_version"), 0) == initUnreadConfig.c) {
                    getSPUtils().T4(0);
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                i3(false);
                getIMPerfMonitor().Z3(SystemClock.uptimeMillis() - jUptimeMillis, "old_unread", false, true);
            }
            info.LIZLLL.LIZIZ("pscl11", false);
            this.c.end("unread_count_cost");
        }
    }

    public final void k3(final PreAsyncInfo preAsyncInfo) {
        final long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.b) {
            logI(ImsdkModuleTag.SESSION_LIST, "ConversationSyncModel_preAsync already isSyncing", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", Long.valueOf(preAsyncInfo.LIZLLL.LIZ))));
            this.i.compareAndSet(0, -1);
            return;
        }
        this.b = true;
        this.i.set(1);
        this.c.LIZLLL = preAsyncInfo.LIZJ;
        logI(ImsdkModuleTag.SESSION_LIST, "ConversationSyncModel_preAsync begin", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(preAsyncInfo.LIZLLL.LIZ)), TuplesKt.to("from", preAsyncInfo.LIZJ), TuplesKt.to("isFirstInit", Boolean.valueOf(preAsyncInfo.LIZ))));
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.LongRef longRef = new Ref.LongRef();
        if (!isPigeon()) {
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.im.core.model.conversation.ConversationSyncModel$preAsync$runFunction$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    this.this$0.getInitCostMonitor().setQueryTaskStartTime(System.currentTimeMillis());
                    if (this.this$0.h) {
                        longRef.element = System.currentTimeMillis() - this.this$0.getIMClient().getBridge().getHostUtils().getColdBootTs();
                        this.this$0.h = false;
                    }
                    ConversationSyncModel.ConversationListResult conversationListResultL3 = this.this$0.l3(preAsyncInfo);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    intRef.element = this.this$0.getIMClient().getBridge().getHostUtils().getMemorySize((Serializable) CollectionsKt___CollectionsKt.getOrNull(conversationListResultL3.LIZ, 0));
                    this.this$0.logI(ImsdkModuleTag.SESSION_LIST, "ConversationSyncModel_preAsync callback", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(preAsyncInfo.LIZLLL.LIZ)), TuplesKt.to("perConversationSize", Integer.valueOf(intRef.element)), TuplesKt.to("cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis))));
                    IMPerfMonitor iMPerfMonitor = this.this$0.getIMPerfMonitor();
                    int size = conversationListResultL3.LIZ.size();
                    boolean z = preAsyncInfo.LIZ;
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                    ConversationSyncModel conversationSyncModel = this.this$0;
                    iMPerfMonitor.r3(size, z, jUptimeMillis2, conversationSyncModel.d, conversationSyncModel.e, intRef.element, conversationSyncModel.c, longRef.element);
                    ((ConversationListModel) this.this$0.a).g3(conversationListResultL3.LIZ, conversationListResultL3.LIZIZ, conversationListResultL3.LIZJ, preAsyncInfo, conversationListResultL3.LIZLLL);
                    this.this$0.b = false;
                    this.this$0.j = true;
                    return Unit.INSTANCE;
                }
            };
            getInitCostMonitor().setQueryTaskExecuteTime(System.currentTimeMillis());
            executeDB(new DbTaskParams("ConversationSyncModel_preAsync3", DbType.CONV, DbAction.READ, DbExePriority.HIGH, new ConversationSyncModel$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(function0)));
        } else {
            ALambdaS160S0400000_41 aLambdaS160S0400000_41 = new ALambdaS160S0400000_41(this, longRef, preAsyncInfo, intRef, 4);
            final Function1<ConversationListResult, Unit> function1 = new Function1<ConversationListResult, Unit>() { // from class: com.bytedance.im.core.model.conversation.ConversationSyncModel$preAsync$afterRunCallback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ConversationSyncModel.ConversationListResult conversationListResult) {
                    ConversationSyncModel.ConversationListResult result = conversationListResult;
                    Intrinsics.checkNotNullParameter(result, "result");
                    IMPerfMonitor iMPerfMonitor = this.this$0.getIMPerfMonitor();
                    int size = result.LIZ.size();
                    boolean z = preAsyncInfo.LIZ;
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                    ConversationSyncModel conversationSyncModel = this.this$0;
                    iMPerfMonitor.r3(size, z, jUptimeMillis2, conversationSyncModel.d, conversationSyncModel.e, intRef.element, conversationSyncModel.c, longRef.element);
                    ((ConversationListModel) this.this$0.a).g3(result.LIZ, result.LIZIZ, result.LIZJ, preAsyncInfo, result.LIZLLL);
                    this.this$0.b = false;
                    this.this$0.j = true;
                    return Unit.INSTANCE;
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("ConversationSyncModel_preAsync2", DbType.CONV, DbAction.READ, DbExePriority.HIGH, new ConversationSyncModel$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(aLambdaS160S0400000_41));
            dbTaskParams.LJFF = new ITaskCallback(function1) { // from class: com.bytedance.im.core.model.conversation.ConversationSyncModel$sam$com_bytedance_im_core_internal_task_ITaskCallback$0
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final /* synthetic */ void LLIIJI(Object obj) {
                    this.a.invoke(obj);
                }
            };
            executeDB(dbTaskParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00df A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.model.conversation.ConversationSyncModel.ConversationListResult l3(com.bytedance.im.core.model.PreAsyncInfo r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.model.conversation.ConversationSyncModel.l3(com.bytedance.im.core.model.PreAsyncInfo):com.bytedance.im.core.model.conversation.ConversationSyncModel$ConversationListResult");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationSyncModel(InterfaceC20415614nn callback, IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = callback;
        this.c = new ConversationLoadMetrics();
        this.h = true;
        this.i = new AtomicInteger(0);
    }

    public static final class ConversationListResult {
        public final List<? extends Conversation> LIZ;
        public final boolean LIZIZ;
        public final long LIZJ;
        public final TraceLog LIZLLL;

        public ConversationListResult(List<? extends Conversation> list, boolean z, long j, TraceLog traceLog) {
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(traceLog, "traceLog");
            this.LIZ = list;
            this.LIZIZ = z;
            this.LIZJ = j;
            this.LIZLLL = traceLog;
        }
    }

    public final void h3(final int[] types, final long j, final int i, final boolean z, final InterfaceC20414914ng observer) {
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(observer, "observer");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("types = ");
        sb.append(types);
        sb.append(", maxSortOrder:");
        sb.append(j);
        sb.append(", minSortOrder:");
        sb.append(1L);
        sb.append(", limit:");
        sb.append(i);
        logi(StringBuilderCache.release(sb));
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = j;
        final long j2 = 1;
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.model.conversation.ConversationSyncModel$asyncRangeByType$task$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() throws JSONException {
                boolean z2;
                ConversationSyncModel conversationSyncModel = this.a;
                int[] iArr = types;
                long j3 = j;
                long j4 = j2;
                int i2 = i;
                boolean z3 = z;
                conversationSyncModel.getClass();
                long jUptimeMillis = SystemClock.uptimeMillis();
                long sortOrder = j3;
                List<Conversation> conversationBelowSortOrder = conversationSyncModel.getIMConversationDaoDelegate().getConversationBelowSortOrder(iArr, j3, j4, i2, z3);
                if (!conversationBelowSortOrder.isEmpty()) {
                    sortOrder = conversationBelowSortOrder.get(conversationBelowSortOrder.size() - 1).getSortOrder();
                    if (j3 == sortOrder) {
                        conversationBelowSortOrder = conversationSyncModel.getIMConversationDaoDelegate().getConversationBySortOrderByType(iArr, j3);
                        sortOrder--;
                    }
                }
                conversationSyncModel.getUnReadCountHelper().k3("asyncRangeByType", conversationBelowSortOrder, false);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", SystemClock.uptimeMillis() - jUptimeMillis);
                    IMMonitor.LIZJ(conversationSyncModel.imSdkContext, "im_sync_conversation_range_duration", jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.mo.con3.con64", "asyncRangeByTypeInner", "java/lang/Exception", ProfileManager.VERSION);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("types:");
                sb2.append(iArr);
                sb2.append(", maxSortOrder:");
                sb2.append(j3);
                sb2.append(", minSortOrder:");
                sb2.append(j4);
                sb2.append(", limit:");
                sb2.append(i2);
                sb2.append(", totalCount:");
                sb2.append(conversationBelowSortOrder.size());
                conversationSyncModel.logi(StringBuilderCache.release(sb2));
                Pair pair = new Pair(conversationBelowSortOrder, Long.valueOf(sortOrder));
                List list = (List) pair.getFirst();
                longRef.element = ((Number) pair.getSecond()).longValue();
                Ref.BooleanRef booleanRef2 = booleanRef;
                if (list.size() >= i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                booleanRef2.element = z2;
                return list;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback(types, booleanRef, longRef) { // from class: com.bytedance.im.core.model.conversation.ConversationSyncModel$asyncRangeByType$callback$1
            public final /* synthetic */ Ref.BooleanRef b;
            public final /* synthetic */ Ref.LongRef c;

            {
                this.b = booleanRef;
                this.c = longRef;
            }

            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                this.a.LIZ((List) obj, this.b.element, this.c.element);
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("ConversationSyncModel_asyncRangeByType", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }
}
