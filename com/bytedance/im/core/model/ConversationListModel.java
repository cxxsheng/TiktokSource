package com.bytedance.im.core.model;

import X.C1753880vdH;
import X.C1838790xqE;
import X.C1855570yHI;
import X.C1855580yHJ;
import X.C1858190yLW;
import X.C1858420yLt;
import X.C20405714mC;
import X.C20434214qn;
import X.C20583315Zk;
import X.C530180Kk1;
import X.InterfaceC1481305kG;
import X.InterfaceC1753900vdJ;
import X.InterfaceC1858510yM2;
import X.InterfaceC1858560yM7;
import X.InterfaceC20407614mV;
import X.InterfaceC20413214nP;
import X.InterfaceC20414614nd;
import X.InterfaceC20414914ng;
import X.InterfaceC20415614nn;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.GroupMemberVersionConfig;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.UnreadCountCalculator;
import com.bytedance.im.core.client.callback.IPageRequestListener;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.dependency.ISP;
import com.bytedance.im.core.exp.ImConversationCacheOptAB;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt1AB;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.exp.ImSupportThreadSettings;
import com.bytedance.im.core.fold.FoldGroupBoxManager;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.link.handler.GetCoreExtHandler;
import com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2MultiInstanceExt;
import com.bytedance.im.core.internal.link.handler.IMHandlerCenter;
import com.bytedance.im.core.internal.link.handler.LoadMessageHandler;
import com.bytedance.im.core.internal.link.handler.conversation.PullConversationInfoListHandler;
import com.bytedance.im.core.internal.link.handler.conversation.member.GetConvMemberListResult;
import com.bytedance.im.core.internal.manager.ConCoreInfoUpdateCreatorManager;
import com.bytedance.im.core.internal.manager.MsgMultiTableOptManager;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.label.UnReadCountInfo;
import com.bytedance.im.core.live.LiveConsultBoxManager;
import com.bytedance.im.core.live.LiveConsultBoxManager$refreshConsultBox$1;
import com.bytedance.im.core.live.LiveUserBoxManager;
import com.bytedance.im.core.live.LiveUserBoxManager$refreshUserBox$1;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.ConvReadInfoHelper;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationBaseInfo;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.PreAsyncInfo;
import com.bytedance.im.core.model.QueryConversationResultBean;
import com.bytedance.im.core.model.UnReadCountHelper;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.conversation.ConversationSyncModel;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.notdisplay.NotDisplayConversationManager;
import com.bytedance.im.core.proto.ConversationMessageListType;
import com.bytedance.im.core.proto.GetConversationCoreInfoExtRequestBody;
import com.bytedance.im.core.proto.MessageDirection;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.SortType;
import com.bytedance.im.core.proto.SyncScene;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.stranger.StrangerManager;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.im.core.utils.MarkAllConversationReadHelper;
import com.bytedance.im.core.utils.MergePigeonHelper;
import com.bytedance.im.core.utils.ThreadPoolUtil;
import com.bytedance.im.core.utils.recycle.IMDiskCleanOrRestore;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class ConversationListModel extends MultiInstanceBaseObject implements InterfaceC20415614nn, IConversationListModel {
    public final com.bytedance.im.core.model.cache.ConversationMemoryCache a;
    public final Map<String, Conversation> b;
    public volatile List<IMessageFilter> c;
    public volatile List<InterfaceC1753900vdJ> d;
    public volatile List<InterfaceC1753900vdJ> e;
    public volatile InterfaceC20414614nd f;
    public final Map<Integer, Boolean> g;
    public final Set<String> h;
    public final Set<IConversationListObserver> i;
    public final Map<String, Long> j;
    public final Map<String, Boolean> k;
    public final Object l;

    /* renamed from: m, reason: collision with root package name */
    public Conversation f7859m;
    public IMDiskCleanOrRestore n;
    public final ConversationSyncModel o;

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final com.bytedance.im.core.model.cache.ConversationMemoryCache LLZLI() {
        return this.a;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final List<IMessageFilter> getGroupOwnerMsgFilters() {
        return this.c;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final boolean LJLL() {
        return this.o.f;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final Set LLLLLLLZIL() {
        return new HashSet(this.h);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final boolean c0() {
        return getUnReadCountHelper().g;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final UnreadCountCalculator getUnreadCountCalculator() {
        return getUnReadCountHelper().d;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final Map<String, UnReadCountInfo> LLJJJJ() {
        UnReadCountHelper unReadCountHelper = getUnReadCountHelper();
        unReadCountHelper.getClass();
        return new HashMap(unReadCountHelper.b);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final InterfaceC1481305kG T() {
        if (this.n == null) {
            this.n = new IMDiskCleanOrRestore(this.imSdkContext);
        }
        return this.n;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final synchronized List<Conversation> getAllConversationSyncNoSort() {
        logi("getAllConversationSync");
        return j3();
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void markAllConversationRead() {
        ((MarkAllConversationReadHelper) getInstance(MarkAllConversationReadHelper.class)).markAllConversationRead();
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void M0() {
        executeDB(new DbTaskParams("ConversationListModel#calculateUnreadCount", DbType.CONV, DbAction.READ, DbExePriority.HIGH, new ITaskRunnable() { // from class: X.14mD
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationListModel conversationListModel = this.a;
                ConversationSyncModel conversationSyncModel = conversationListModel.o;
                PreAsyncInfo.Builder builder = new PreAsyncInfo.Builder(conversationListModel.getModuleDepend());
                builder.LIZIZ("countUnreadCount");
                builder.LIZ.LIZIZ = true;
                conversationSyncModel.j3(builder.LIZ());
                return null;
            }
        }));
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final boolean e0() {
        GetUserMsgHandlerV2MultiInstanceExt getUserMsgHandlerV2MultiInstanceExt = getGetUserMsgHandlerV2MultiInstanceExt();
        if (getUserMsgHandlerV2MultiInstanceExt.b != null && getUserMsgHandlerV2MultiInstanceExt.b.intValue() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final synchronized List<Conversation> getAllConversationSync() {
        List<Conversation> listJ3;
        logi("getAllConversationSync");
        listJ3 = j3();
        if (((ArrayList) listJ3).size() > 0) {
            y3(listJ3);
        }
        return listJ3;
    }

    /* renamed from: com.bytedance.im.core.model.ConversationListModel$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            ConversationListModel conversationListModel = ConversationListModel.this;
            Conversation conversation = conversationListModel.f7859m;
            if (conversation != null) {
                conversationListModel.r3(conversation, false);
                ConversationListModel.this.f7859m = null;
            }
            ConversationListModel.this.logI(ImsdkModuleTag.SESSION_LIST, "ConversationListModel_afterPreAsyncConversation run", null);
            MergePigeonHelper.LIZ(ConversationListModel.this, new Runnable() { // from class: X.14jX
                @Override // java.lang.Runnable
                public final void run() {
                    ConvReadInfoHelper convReadInfoHelper = ConversationListModel.this.getConvReadInfoHelper();
                    if (convReadInfoHelper.getIMClient().getOptions().isOpenReadInfoQuery) {
                        ThreadPoolUtil threadPoolUtil = ThreadPoolUtil.LIZ;
                        IMSdkContext iMSdkContext = convReadInfoHelper.imSdkContext;
                        ALambdaS872S0100000_41 aLambdaS872S0100000_41 = new ALambdaS872S0100000_41(convReadInfoHelper, 83);
                        threadPoolUtil.getClass();
                        ThreadPoolUtil.LIZ(iMSdkContext, "loadAllConReadInfo", aLambdaS872S0100000_41);
                    }
                }
            });
        }

        public AnonymousClass1() {
        }
    }

    public final void A3() {
        if (this.o.j) {
            return;
        }
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_query_memory_conv_before_pre_async";
        teaEventMonitorBuilder.LIZ(Log.getStackTraceString(new Exception()), "stack");
        teaEventMonitorBuilder.LJFF();
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void LJIILL() {
        HashMap map = new HashMap();
        map.put("hashCode", Integer.toHexString(hashCode()));
        logI(ImsdkModuleTag.SESSION_LIST, "ConversationListModel clearMemoryCache", map);
        this.a.clear();
        ((ConcurrentHashMap) this.b).clear();
        ConversationSyncModel conversationSyncModel = this.o;
        conversationSyncModel.b = false;
        conversationSyncModel.f = false;
        conversationSyncModel.i.set(0);
        ((ConcurrentHashMap) this.j).clear();
        ((ConcurrentHashMap) this.k).clear();
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final synchronized List<Conversation> S2() {
        List<Conversation> listLIZIZ;
        Object objValueOf;
        listLIZIZ = this.a.LIZIZ(new Function1() { // from class: X.14jl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                ConversationListModel conversationListModel = this.a;
                Conversation conversation = (Conversation) obj;
                conversationListModel.getClass();
                if (conversation != null && conversation.isGroupChat() && conversationListModel.getIMClient().getBridge().canShowConversation(conversation) > 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationListModel getGroupConversationSync:start,convListSize=");
        if (listLIZIZ != null) {
            objValueOf = Integer.valueOf(listLIZIZ.size());
        } else {
            objValueOf = "null";
        }
        sb.append(objValueOf);
        logi(StringBuilderCache.release(sb));
        if (listLIZIZ == null) {
            listLIZIZ = Collections.emptyList();
        }
        if (listLIZIZ.size() > 0) {
            y3(listLIZIZ);
        }
        return listLIZIZ;
    }

    public final void clear() {
        HashMap map = new HashMap();
        map.put("hashCode", Integer.toHexString(hashCode()));
        logI(ImsdkModuleTag.SESSION_LIST, "ConversationListModel_clear", map);
        this.a.clear();
        ((ConcurrentHashMap) this.b).clear();
        ConversationSyncModel conversationSyncModel = this.o;
        conversationSyncModel.b = false;
        conversationSyncModel.f = false;
        conversationSyncModel.i.set(0);
        ((ConcurrentHashMap) this.j).clear();
        ((ConcurrentHashMap) this.k).clear();
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final boolean i0() {
        Map<String, Boolean> map = getUnReadCountHelper().c;
        if (map != null) {
            Iterator it = ((ConcurrentHashMap) map).entrySet().iterator();
            while (it.hasNext()) {
                if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final synchronized List<Conversation> j3() {
        ArrayList arrayList = new ArrayList();
        List<Conversation> listLIZIZ = this.a.LIZIZ(new Function1() { // from class: X.14f1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                if (this.a.getIMClient().getBridge().canShowConversation((Conversation) obj) > 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        if (listLIZIZ == null) {
            return arrayList;
        }
        arrayList.addAll(listLIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationListModel filterShowList:");
        sb.append(arrayList.size());
        logi(StringBuilderCache.release(sb));
        return arrayList;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void loadRemainConversations() {
        ConversationSyncModel conversationSyncModel = this.o;
        if (conversationSyncModel.f) {
            logi("ConversationListModel loadRemainConversations, already allLoaded");
            return;
        }
        if (conversationSyncModel.b) {
            logi("ConversationListModel loadRemainConversations, already isSyncing");
            return;
        }
        this.o.b = true;
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14lr
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() throws JSONException {
                Integer numValueOf;
                ConversationListModel conversationListModel = this.a;
                conversationListModel.getClass();
                long jUptimeMillis = SystemClock.uptimeMillis();
                List<Conversation> allRemainConversation = conversationListModel.getIMConversationDaoDelegate().getAllRemainConversation();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", SystemClock.uptimeMillis() - jUptimeMillis);
                    IMMonitor.LIZJ(conversationListModel.imSdkContext, "im_sync_remain_conversation_list_duration", jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.mo.con42", "lambda$loadRemainConversations$7", "java/lang/Exception", ProfileManager.VERSION);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ConversationListModel loadRemainConversations:");
                if (allRemainConversation == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(allRemainConversation.size());
                }
                sb.append(numValueOf);
                conversationListModel.logi(StringBuilderCache.release(sb));
                TraceLog traceLog = new TraceLog();
                traceLog.LIZIZ("ConversationListModel_loadRemainConversations", true);
                conversationListModel.M2(allRemainConversation, "loadRemainConversations", traceLog);
                conversationListModel.o.f = true;
                return Boolean.TRUE;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14lw
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                ConversationListModel conversationListModel = this.a;
                if (!((CopyOnWriteArraySet) conversationListModel.i).isEmpty()) {
                    conversationListModel.logi("ConversationListModel_loadRemainConversations:onCallback");
                    List<Conversation> listLIZIZ = conversationListModel.a.LIZIZ(new Function1() { // from class: X.14nZ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Boolean.TRUE;
                        }
                    });
                    if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                        Iterator it = ((CopyOnWriteArraySet) conversationListModel.i).iterator();
                        while (it.hasNext()) {
                            IConversationListObserver iConversationListObserver = (IConversationListObserver) it.next();
                            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                            builder.LIZ(new ArrayList(listLIZIZ));
                            builder.from("ConversationListModel_onCallback");
                            iConversationListObserver.onUpdateConversation2(builder.build());
                        }
                    }
                }
                conversationListModel.o.b = false;
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("ConversationListModel_loadRemainConversations", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void printAllUnreadInfo() {
        UnReadCountHelper unReadCountHelper = getUnReadCountHelper();
        unReadCountHelper.getClass();
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(unReadCountHelper.b);
        map.put("mUnreadCountMap", StringBuilderCache.release(sb));
        map.put("mIsUnreadCountReported", Boolean.valueOf(unReadCountHelper.f));
        map.put("hasCalcUnreadCount", Boolean.valueOf(unReadCountHelper.g));
        unReadCountHelper.logI(ImsdkModuleTag.UNREAD, "UnReadCountHelper_printAllUnreadInfo", map);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void refreshLoadedConversations() {
        if (!((CopyOnWriteArraySet) this.i).isEmpty()) {
            logi("ConversationListModel refreshLoadedConversations");
            List<Conversation> listLIZIZ = this.a.LIZIZ(new Function1() { // from class: X.14nV
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.TRUE;
                }
            });
            if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                Iterator it = ((CopyOnWriteArraySet) this.i).iterator();
                while (it.hasNext()) {
                    IConversationListObserver iConversationListObserver = (IConversationListObserver) it.next();
                    UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                    builder.LIZ(new ArrayList(listLIZIZ));
                    builder.from("ConversationListModel_refreshLoadedConversations");
                    iConversationListObserver.onUpdateConversation2(builder.build());
                }
            }
        }
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void getAllConversation() {
        List<Conversation> listLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAllConversation isSyncing:");
        sb.append(this.o.b);
        logi(StringBuilderCache.release(sb));
        if (!this.o.b) {
            if (!this.a.LIZLLL.isEmpty()) {
                logi("conversationMap not empty");
                if (!((CopyOnWriteArraySet) this.i).isEmpty() && (listLIZIZ = this.a.LIZIZ(new Function1() { // from class: X.14nX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.TRUE;
                    }
                })) != null && !listLIZIZ.isEmpty()) {
                    Iterator it = ((CopyOnWriteArraySet) this.i).iterator();
                    while (it.hasNext()) {
                        IConversationListObserver iConversationListObserver = (IConversationListObserver) it.next();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.LIZ(new ArrayList(listLIZIZ));
                        builder.from("ConversationListModel_getAllConversation");
                        iConversationListObserver.onUpdateConversation2(builder.build());
                    }
                }
                getUnReadCountHelper().o3("getAllConversation");
                return;
            }
            logi("conversationMap empty, start async");
            ConversationSyncModel conversationSyncModel = this.o;
            PreAsyncInfo.Builder builder2 = new PreAsyncInfo.Builder(getModuleDepend());
            builder2.LIZ.LIZ = false;
            builder2.LIZIZ("getAllConversation");
            conversationSyncModel.P2(builder2.LIZ());
        }
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void E2(List<IMessageFilter> list) {
        this.c = list;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void G2(C1753880vdH c1753880vdH) {
        this.f = c1753880vdH;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void j1(List<InterfaceC1753900vdJ> list) {
        this.e = list;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void y0(List<InterfaceC1753900vdJ> list) {
        this.d = list;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void P2(PreAsyncInfo preAsyncInfo) {
        this.o.P2(preAsyncInfo);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void fetchAllOpenConversation(int i) {
        getIMHandlerCenter().fetchAllOpenConversations(i);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void injectUnreadCountCalculator(UnreadCountCalculator unreadCountCalculator) {
        getUnReadCountHelper().d = unreadCountCalculator;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void LLLJIL(String str) {
        getIMHandlerCenter().getConversationInfoByConversationId(str, null);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void e2(final String str) {
        if (str != null) {
            execute("ConversationListModel_notDisplayConversation", new ITaskRunnable() { // from class: X.14i0
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ConversationListModel conversationListModel = this.a;
                    conversationListModel.getNotDisplayConversationManager().g3(conversationListModel.LJLILLLLZI(str, false));
                    return null;
                }
            }, null);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final int getTotalUnreadCount(Conversation conversation) {
        return getUnReadCountHelper().getTotalUnreadCount(conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void markConversationRead(String str) {
        getIMHandlerCenter().markConversationRead(str);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final List<Member> LLILLIZIL(final List<String> list) {
        return (List) executeReadBlock("queryGroupMembersByUidFromDb", DbType.CONV, DbExePriority.NORMAL, new ArrayList(0), new ITaskRunnable() { // from class: X.14id
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationListModel conversationListModel = this.a;
                return conversationListModel.getIMConversationMemberDaoDelegate().queryGroupMembersByUid(list);
            }
        });
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void LLJJJJJIL(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            z3((Conversation) it.next(), "getTargetLabeledConvsByIntersect");
        }
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final long LLLZL(final String str) {
        return ((Long) executeReadBlock("getConversationDiskSize", DbType.CONV, DbExePriority.LOW, 0L, new ITaskRunnable() { // from class: X.14gQ
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                final ConversationListModel conversationListModel = this.a;
                final String str2 = str;
                long jLJIILLIIL = conversationListModel.getIMMsgDaoDelegate().LJIILLIIL(str2);
                long jLongValue = ((Long) conversationListModel.queryKvDBSync("getConversationDiskSize", DbExePriority.NORMAL, 0L, new ITaskRunnable() { // from class: X.14gP
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        ConversationListModel conversationListModel2 = conversationListModel;
                        return Long.valueOf(conversationListModel2.getIMConversationKvDaoDelegate().LJJJJI(str2));
                    }
                })).longValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getConversationDiskSize in ConversationListModel cid: ");
                sb.append(str2);
                sb.append(" msgSize: ");
                sb.append(jLJIILLIIL);
                sb.append(" kvSize: ");
                sb.append(jLongValue);
                conversationListModel.logd(StringBuilderCache.release(sb));
                return Long.valueOf(jLJIILLIIL + jLongValue);
            }
        })).longValue();
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void U1(final String str) {
        final GroupMemberHelper groupMemberHelper = getGroupMemberHelper();
        groupMemberHelper.getClass();
        if (str != null) {
            groupMemberHelper.executeDB(new DbTaskParams("GroupMemberHelper_checkGroupMemberVersion", DbType.CONV, DbAction.READ, DbExePriority.LOW, new ITaskRunnable() { // from class: com.bytedance.im.core.model.GroupMemberHelper$checkGroupMemberData$task$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    Conversation conversationI3 = groupMemberHelper.getIMConversationDaoReadDelegate().i3(str);
                    if (conversationI3 != null && conversationI3.isGroupChat() && conversationI3.isMember()) {
                        final long jLJII = ConversationExtUtilKt.LJII(conversationI3, groupMemberHelper.imSdkContext);
                        final long jLIZLLL = ConversationExtUtilKt.LIZLLL(conversationI3, groupMemberHelper.imSdkContext);
                        if (jLIZLLL < 0) {
                            GroupMemberHelper groupMemberHelper2 = groupMemberHelper;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("checkGroupMemberVersion conversationId: ");
                            sb.append(str);
                            sb.append(", localVersion:");
                            sb.append(jLIZLLL);
                            groupMemberHelper2.logi(StringBuilderCache.release(sb));
                        } else {
                            GroupMemberHelper groupMemberHelper3 = groupMemberHelper;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("checkGroupMemberVersion conversationId: ");
                            sb2.append(str);
                            sb2.append(", serverVersion:");
                            sb2.append(jLJII);
                            sb2.append(", localVersion:");
                            sb2.append(jLIZLLL);
                            groupMemberHelper3.logi(StringBuilderCache.release(sb2));
                            if (jLJII > jLIZLLL) {
                                groupMemberHelper.getIMHandlerCenter().getConversationMemberList(conversationI3, SyncScene.Default, null);
                            } else {
                                final List<Member> memberList = groupMemberHelper.getIMConversationMemberDaoDelegate().getMemberList(str);
                                GroupMemberHelper groupMemberHelper4 = groupMemberHelper;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("checkGroupMemberVersion conversationId: ");
                                sb3.append(str);
                                sb3.append(", memberCount:");
                                sb3.append(conversationI3.getMemberCount());
                                sb3.append(",  memberList.size:");
                                sb3.append(memberList.size());
                                groupMemberHelper4.logi(StringBuilderCache.release(sb3));
                                if (conversationI3.getMemberCount() != memberList.size()) {
                                    groupMemberHelper.getIMHandlerCenter().getConversationMemberList(conversationI3, SyncScene.Default, null);
                                } else if (!groupMemberHelper.getTaskCheckerManager().h.LJFF(str)) {
                                    IMSdkContext context = groupMemberHelper.imSdkContext;
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
                                    GroupMemberVersionConfig groupMemberVersionConfig = new GroupMemberVersionConfig();
                                    aBSettingsManager.getClass();
                                    long checkInternal = ((GroupMemberVersionConfig) ABSettingsManager.LIZLLL(context, "im_group_member_version_setting", groupMemberVersionConfig, true)).getCheckInternal();
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    SPUtils sPUtils = groupMemberHelper.getSPUtils();
                                    String str2 = str;
                                    ISP isp = sPUtils.a;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(str2);
                                    sb4.append("_group_member_check_time");
                                    if (jCurrentTimeMillis - isp.getLong(StringBuilderCache.release(sb4), 0L) > checkInternal) {
                                        SPUtils sPUtils2 = groupMemberHelper.getSPUtils();
                                        String str3 = str;
                                        ISP isp2 = sPUtils2.a;
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append(str3);
                                        sb5.append("_group_member_check_time");
                                        isp2.putLong(StringBuilderCache.release(sb5), Long.valueOf(jCurrentTimeMillis));
                                        IMHandlerCenter iMHandlerCenter = groupMemberHelper.getIMHandlerCenter();
                                        SyncScene syncScene = SyncScene.Full;
                                        final GroupMemberHelper groupMemberHelper5 = groupMemberHelper;
                                        final String str4 = str;
                                        iMHandlerCenter.getConversationMemberList(conversationI3, syncScene, new IRequestListener<GetConvMemberListResult>() { // from class: com.bytedance.im.core.model.GroupMemberHelper$checkGroupMemberData$task$1.1
                                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                                            public final void onFailure(IMError iMError) {
                                                GroupMemberHelper groupMemberHelper6 = groupMemberHelper5;
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append("checkGroupMemberVersion error ");
                                                sb6.append(iMError);
                                                groupMemberHelper6.logi(StringBuilderCache.release(sb6));
                                            }

                                            /* JADX WARN: Removed duplicated region for block: B:91:0x0421 A[SYNTHETIC] */
                                            /* JADX WARN: Removed duplicated region for block: B:92:0x0441 A[SYNTHETIC] */
                                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                                To view partially-correct add '--show-bad-code' argument
                                            */
                                            public final void onSuccess(com.bytedance.im.core.internal.link.handler.conversation.member.GetConvMemberListResult r38) {
                                                /*
                                                    Method dump skipped, instructions count: 1374
                                                    To view this dump add '--comments-level debug' option
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.model.GroupMemberHelper$checkGroupMemberData$task$1.AnonymousClass1.onSuccess(java.lang.Object):void");
                                            }
                                        });
                                    }
                                }
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            }));
        }
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void clearUnreadCountInfoData(final IRequestListener<Boolean> iRequestListener) {
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14m7
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                List<Conversation> listLIZIZ;
                ConversationListModel conversationListModel = this.a;
                boolean zClearTableData = conversationListModel.getIMConversationUnreadCountDaoDelegate().clearTableData();
                if (zClearTableData && (listLIZIZ = conversationListModel.a.LIZIZ(new Function1() { // from class: X.14nW
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.TRUE;
                    }
                })) != null && !listLIZIZ.isEmpty()) {
                    Iterator<Conversation> it = listLIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().setConvUnreadCountInfo(null);
                    }
                }
                return Boolean.valueOf(zClearTableData);
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14lv
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                ConversationListModel conversationListModel = this.a;
                IRequestListener iRequestListener2 = iRequestListener;
                Boolean bool = (Boolean) obj;
                conversationListModel.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ConversationListModel clearUnreadCountInfoData ");
                sb.append(bool);
                conversationListModel.loge(StringBuilderCache.release(sb));
                if (iRequestListener2 != null) {
                    if (bool.booleanValue()) {
                        iRequestListener2.onSuccess(Boolean.TRUE);
                    } else {
                        IMError iMError = IMError.LIZIZ().LIZ;
                        iMError.LJ = "clearUnreadCountInfoData failure";
                        iRequestListener2.onFailure(iMError);
                    }
                }
                List<Conversation> listLIZIZ = conversationListModel.a.LIZIZ(new Function1() { // from class: X.14nY
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.TRUE;
                    }
                });
                if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                    UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                    builder.LIZ(listLIZIZ);
                    builder.withOldReason(3);
                    builder.from("ConversationListModel_onCallback");
                    conversationListModel.k1(builder.build());
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("ConversationListModel_clearUnreadCountInfoData", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final Conversation getLastUnreadConversationByTargetLabel(final List<String> list) {
        return (Conversation) executeReadBlock("getLastUnreadConversationByTargetLabel", DbType.CONV, DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: X.14jz
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationListModel conversationListModel = this.a;
                return conversationListModel.getIMConversationDaoDelegate().getLastUnreadConversationByTargetLabel(list);
            }
        });
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final boolean isConversationForeground(String str) {
        if (!TextUtils.isEmpty(str) && ((CopyOnWriteArraySet) this.h).contains(str)) {
            return true;
        }
        return false;
    }

    public final synchronized List<Conversation> k3(final int[] iArr) {
        ArrayList arrayList = new ArrayList();
        List<Conversation> listLIZIZ = this.a.LIZIZ(new Function1() { // from class: X.14f0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                ConversationListModel conversationListModel = this.a;
                int[] iArr2 = iArr;
                Conversation conversation = (Conversation) obj;
                if (conversationListModel.getIMClient().getBridge().canShowConversation(conversation) > 0 && Collections.singletonList(iArr2).contains(Integer.valueOf(conversation.getInboxType()))) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        if (listLIZIZ == null) {
            return arrayList;
        }
        arrayList.addAll(listLIZIZ);
        return arrayList;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void D(final String str) {
        final Conversation conversation = getConversation(str);
        if (conversation != null) {
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14ft
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    boolean zDeleteConversation;
                    ConversationListModel conversationListModel = this.a;
                    String str2 = str;
                    if (conversationListModel.getCommonUtil().l3()) {
                        zDeleteConversation = conversationListModel.getIMConversationDaoDelegate().markDeleteConversation(str2);
                    } else {
                        zDeleteConversation = conversationListModel.getIMConversationDaoDelegate().deleteConversation(str2);
                    }
                    return Boolean.valueOf(zDeleteConversation);
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14mi
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    ConversationListModel conversationListModel = this.a;
                    Conversation conversation2 = conversation;
                    conversationListModel.getClass();
                    if (((Boolean) obj).booleanValue()) {
                        conversationListModel.r3(conversation2, false);
                    }
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("ConversationListModel_deleteConversationOnlyLocal", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void LLZZZZ(InterfaceC20413214nP interfaceC20413214nP) {
        UnReadCountHelper unReadCountHelper = getUnReadCountHelper();
        unReadCountHelper.getClass();
        if (interfaceC20413214nP != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addUnreadCountObserver:");
            sb.append(interfaceC20413214nP);
            unReadCountHelper.logd(StringBuilderCache.release(sb));
            ((CopyOnWriteArraySet) unReadCountHelper.e).add(interfaceC20413214nP);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void addObserver(IConversationListObserver iConversationListObserver) {
        if (iConversationListObserver != null) {
            HashMap map = new HashMap();
            map.put("hashCode", Integer.toHexString(hashCode()));
            map.put("observer", iConversationListObserver.toString());
            logI(ImsdkModuleTag.SESSION_LIST, "ConversationListModel_addObserver", map);
            ((CopyOnWriteArraySet) this.i).add(iConversationListObserver);
        }
    }

    public final void onUpdateMembers(List<Member> list) {
        if (list != null && !list.isEmpty()) {
            getObserverUtils().onUpdateMembers(list);
            Iterator it = ((CopyOnWriteArraySet) this.i).iterator();
            while (it.hasNext()) {
                ((IConversationObserver) it.next()).onUpdateMembers(list);
            }
        }
    }

    public final boolean p3(Long l) {
        if (l.longValue() <= 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArraySet) this.h).iterator();
        while (it.hasNext()) {
            Conversation conversation = getThreadConversationManager().getConversation((String) it.next());
            if (conversation != null && conversation.isThreadChat() && conversation.getRootConversationShortId() == l.longValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final long r(List<String> list) {
        int i = 0;
        for (Map.Entry entry : ((ConcurrentHashMap) getUnReadCountHelper().b).entrySet()) {
            if (((UnReadCountInfo) entry.getValue()).LIZ(list)) {
                i = (int) (i + ((UnReadCountInfo) entry.getValue()).LIZ);
            }
        }
        return i;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void removeObserver(IConversationListObserver iConversationListObserver) {
        if (iConversationListObserver != null) {
            HashMap map = new HashMap();
            map.put("hashCode", Integer.toHexString(hashCode()));
            map.put("observer", iConversationListObserver.toString());
            logI(ImsdkModuleTag.SESSION_LIST, "ConversationListModel_removeObserver", map);
            ((CopyOnWriteArraySet) this.i).remove(iConversationListObserver);
        }
    }

    public final void t3(Conversation conversation) {
        if (conversation != null) {
            DeleteConversationInfo deleteConversationInfo = new DeleteConversationInfo(1);
            w3(conversation.getConversationId());
            getObserverUtils().onDeleteConversation(conversation, deleteConversationInfo);
            getUnReadCountHelper().LJJJLL(conversation);
            Iterator it = ((CopyOnWriteArraySet) this.i).iterator();
            while (it.hasNext()) {
                ((IConversationObserver) it.next()).onDeleteConversation(conversation, deleteConversationInfo);
            }
        }
    }

    public final void v3(Conversation conversation) {
        if (conversation != null && this.o.b) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recordConversationWhileSyncing:");
            sb.append(conversation.getConversationId());
            logi(StringBuilderCache.release(sb));
            ((ConcurrentHashMap) this.b).put(conversation.getConversationId(), conversation);
        }
    }

    public final void w3(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeConversation map sizes ");
        sb.append(this.a.size());
        sb.append(" ");
        sb.append(this.a.containsKey(str));
        logi(StringBuilderCache.release(sb));
        this.a.remove(str);
        getUnReadCountHelper().p3(str);
        ((ConcurrentHashMap) this.b).remove(str);
    }

    public final void y3(List<Conversation> list) {
        if (list != null && !list.isEmpty()) {
            if (getIMClient().getOptions().paginationLoad && getIMClient().isPagination()) {
                Collections.sort(list, new Comparator<Conversation>(this) { // from class: com.bytedance.im.core.model.ConversationListModel.2
                    @Override // java.util.Comparator
                    public final int compare(Conversation conversation, Conversation conversation2) {
                        long sortOrder = conversation2.getSortOrder() - conversation.getSortOrder();
                        if (sortOrder > 0) {
                            return 1;
                        }
                        if (sortOrder < 0) {
                            return -1;
                        }
                        return 0;
                    }
                });
            } else {
                Collections.sort(list, getIMClient().getConversationComparator());
            }
        }
    }

    public ConversationListModel(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.a = new com.bytedance.im.core.model.cache.ConversationMemoryCache(ImConversationCacheOptAB.LIZ(this.imSdkContext).LIZIZ, ImConversationCacheOptAB.LIZ(this.imSdkContext).LIZ);
        this.b = new ConcurrentHashMap();
        this.g = new ConcurrentHashMap();
        this.h = new CopyOnWriteArraySet();
        this.i = new CopyOnWriteArraySet();
        this.j = new ConcurrentHashMap();
        this.k = new ConcurrentHashMap();
        this.l = new Object();
        this.o = new ConversationSyncModel(this, this.imSdkContext);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void C2(AsyncRangeInfo asyncRangeInfo) {
        boolean z = this.o.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationListModel.getConversationBelowSortOrder():hashCode=");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(",maxSortOrder=");
        sb.append(asyncRangeInfo.LIZIZ);
        sb.append(",minSortOrder=");
        sb.append(asyncRangeInfo.LIZJ);
        sb.append(",limit=");
        sb.append(asyncRangeInfo.LIZLLL);
        sb.append(",isSyncing=");
        sb.append(z);
        sb.append(",from=convListLoadMore");
        logi(StringBuilderCache.release(sb));
        if (!z) {
            asyncRangeInfo.LIZIZ = Math.max(asyncRangeInfo.LIZIZ, 0L);
            this.o.g3(asyncRangeInfo);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void k1(final UpdateConversationInfo updateConversationInfo) {
        if (updateConversationInfo == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateConversation info ");
        sb.append(updateConversationInfo);
        logi(StringBuilderCache.release(sb));
        if (updateConversationInfo.LJI) {
            Iterator it = ((CopyOnWriteArraySet) this.i).iterator();
            while (it.hasNext()) {
                ((IConversationListObserver) it.next()).onUpdateConversation2(updateConversationInfo);
            }
            return;
        }
        if (updateConversationInfo.isBatchConversations()) {
            final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.bytedance.im.core.model.ConversationListModel.3
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Boolean bool) {
                    Boolean bool2 = bool;
                    if (bool2 != null && bool2.booleanValue()) {
                        ConversationListModel.this.getStrangerManager().LLJLL();
                        return null;
                    }
                    return null;
                }
            };
            Conversation[] conversationArr = updateConversationInfo.conversations;
            final int[] iArr = {conversationArr.length};
            final boolean[] zArr = {false};
            for (final Conversation conversation : conversationArr) {
                u3(conversation, updateConversationInfo, new Runnable(this) { // from class: com.bytedance.im.core.model.ConversationListModel.4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function1 function12;
                        int[] iArr2 = iArr;
                        iArr2[0] = iArr2[0] - 1;
                        Conversation conversation2 = conversation;
                        if (conversation2 != null && (conversation2.isStranger() || conversation.isInStrangerBox())) {
                            zArr[0] = true;
                        }
                        if (iArr[0] == 0 && (function12 = function1) != null) {
                            function12.invoke(Boolean.valueOf(zArr[0]));
                        }
                    }
                });
            }
            return;
        }
        Conversation conversation2 = updateConversationInfo.conversation;
        if (conversation2 != null) {
            u3(conversation2, updateConversationInfo, new Runnable() { // from class: X.14mK
                @Override // java.lang.Runnable
                public final void run() {
                    ConversationListModel conversationListModel = this.a;
                    UpdateConversationInfo updateConversationInfo2 = updateConversationInfo;
                    conversationListModel.getClass();
                    if (updateConversationInfo2.conversation.isStranger() || updateConversationInfo2.conversation.isInStrangerBox()) {
                        conversationListModel.getStrangerManager().LLJLL();
                    }
                }
            });
        }
    }

    public final void s3(Conversation conversation) {
        if (conversation != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLeaveConversation:");
            sb.append(conversation.getConversationId());
            logi(StringBuilderCache.release(sb));
            getObserverUtils().onLeaveConversation(conversation);
            Iterator it = ((CopyOnWriteArraySet) this.i).iterator();
            while (it.hasNext()) {
                ((IConversationObserver) it.next()).onLeaveConversation(conversation);
            }
            UnReadCountHelper unReadCountHelper = getUnReadCountHelper();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onLeaveConversation_");
            sb2.append("leaveLocalConversation");
            String strRelease = StringBuilderCache.release(sb2);
            unReadCountHelper.getClass();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onLeaveConversation_");
            sb3.append(strRelease);
            unReadCountHelper.l3(conversation, StringBuilderCache.release(sb3), true);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void LJJLIIJ(Message message) {
        final String conversationId;
        final List<TopMessageModel> topMessageModels;
        if (message != null) {
            conversationId = message.getConversationId();
            if (conversationId != null) {
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversationId invalid: ");
            sb.append(conversationId);
            logi(StringBuilderCache.release(sb));
        }
        conversationId = "";
        if (!conversationId.isEmpty()) {
            long msgId = message.getMsgId();
            if (msgId <= 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("messageId invalid: ");
                sb2.append(msgId);
                logi(StringBuilderCache.release(sb2));
                return;
            }
            final Conversation conversation = getConversation(conversationId);
            if (conversation != null) {
                topMessageModels = conversation.getTopMessageModels();
            } else {
                topMessageModels = null;
            }
            boolean z = false;
            if (topMessageModels != null && !topMessageModels.isEmpty()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("before: ");
                sb3.append(topMessageModels);
                logi(StringBuilderCache.release(sb3));
                Iterator<TopMessageModel> it = topMessageModels.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    TopMessageModel next = it.next();
                    if (next.getTopMessageId() == msgId) {
                        next.setHasClicked(true);
                        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14eY
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                ConversationListModel conversationListModel = this.a;
                                List list = topMessageModels;
                                Conversation conversation2 = conversation;
                                String str = conversationId;
                                conversationListModel.getClass();
                                try {
                                    String json = GsonUtil.getGson().toJson(list);
                                    conversation2.addLocalKV("top_msg_models", json);
                                    conversationListModel.getIMConversationKvDaoDelegate().insertOrUpdateKV(str, "top_msg_models", json);
                                    return conversation2;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.i.co.mo.con42", "lambda$markTopMessageClicked$46", "java/lang/Throwable", ProfileManager.VERSION);
                                    conversationListModel.loge(th.getMessage());
                                    return null;
                                }
                            }
                        };
                        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14ek
                            @Override // com.bytedance.im.core.internal.task.ITaskCallback
                            public final void LLIIJI(Object obj) {
                                this.a.getObserverUtils().onTopMessageUpdate((Conversation) obj);
                            }
                        };
                        if (enableKVSplit()) {
                            writeKvDB("ConversationListModel_markTopMessageClicked", DbExePriority.NORMAL, iTaskRunnable, iTaskCallback);
                        } else {
                            DbTaskParams dbTaskParams = new DbTaskParams("ConversationListModel_markTopMessageClicked", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable);
                            dbTaskParams.LJFF = iTaskCallback;
                            executeDB(dbTaskParams);
                        }
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("after: ");
                sb4.append(topMessageModels);
                logi(StringBuilderCache.release(sb4));
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("topMessageModels invalid: ");
            if (topMessageModels == null) {
                z = true;
            }
            sb5.append(z);
            logi(StringBuilderCache.release(sb5));
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("conversationId invalid: ");
        sb6.append(conversationId);
        logi(StringBuilderCache.release(sb6));
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final Conversation Q0(final long j) {
        boolean z;
        if (j == 0) {
            return null;
        }
        Conversation conversation = getConversation(j);
        if (conversation != null) {
            return conversation;
        }
        Conversation conversation2 = (Conversation) executeReadBlock("getConversationOnlyForListModel", DbType.CONV, DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: X.14j0
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationListModel conversationListModel = this.a;
                return conversationListModel.getIMConversationDaoReadDelegate().getIMConversationDaoDelegate().getConversation(j);
            }
        });
        if (conversation2 != null) {
            if (getLiveConsultBoxManager().h3() && conversation2.getConversationType() == IMEnum.ConversationType.CONSULT_CHAT && conversation2.getRole() == IMEnum.ConversationRole.USER) {
                getLiveConsultBoxManager().Jh(conversation2);
            } else {
                if (getLiveUserBoxManager().h3() && conversation2.getConversationType() == IMEnum.ConversationType.CONSULT_CHAT && conversation2.getRole() == IMEnum.ConversationRole.CUSTOMER_SERVICE) {
                    getLiveUserBoxManager().Jh(conversation2);
                    return conversation2;
                }
                if (!conversation2.isStranger() && !conversation2.isInStrangerBox()) {
                    z = true;
                } else {
                    getStrangerManager().Jh(conversation2);
                    z = false;
                }
                if (getFoldGroupBoxManager().g3() && getFoldGroupBoxManager().Jh(conversation2)) {
                    z = false;
                }
                if (getIMClient().getOptions().enableNotDisplayConversation && getNotDisplayConversationManager().Jh(conversation2)) {
                    z = false;
                }
                if ((!ImSupportThreadSettings.LIZ(this.imSdkContext) || !getThreadConversationManager().Jh(conversation2)) && z) {
                    o3("getConversationSyn4", conversation2);
                    return conversation2;
                }
            }
        }
        return conversation2;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void d0(List<String> list) {
        if (!this.a.LIZLLL.isEmpty() && list != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
            if (!copyOnWriteArrayList.isEmpty()) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    Conversation conversation = this.a.get(str);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("conversationId = ");
                    sb.append(str);
                    logi(StringBuilderCache.release(sb));
                    if (conversation != null) {
                        if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                            getDelayTaskWrapperManager().a.j3(conversation.getInboxType(), conversation.getConversationShortId(), conversation.getConversationType(), conversation.getUpdatedTime(), str);
                        } else {
                            getWaitChecker().h3(conversation.getInboxType(), conversation.getConversationShortId(), conversation.getConversationType(), conversation.getUpdatedTime(), str);
                        }
                    }
                }
                if (!ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                    getWaitChecker().n3(false);
                } else {
                    getWaitChecker().o3();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089 A[PHI: r1
      0x0089: PHI (r1v5 com.bytedance.im.core.model.Conversation) = (r1v4 com.bytedance.im.core.model.Conversation), (r1v8 com.bytedance.im.core.model.Conversation) binds: [B:26:0x0076, B:31:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009b A[PHI: r1
      0x009b: PHI (r1v2 com.bytedance.im.core.model.Conversation) = 
      (r1v1 com.bytedance.im.core.model.Conversation)
      (r1v4 com.bytedance.im.core.model.Conversation)
      (r1v6 com.bytedance.im.core.model.Conversation)
      (r1v8 com.bytedance.im.core.model.Conversation)
      (r1v11 com.bytedance.im.core.model.Conversation)
      (r1v12 com.bytedance.im.core.model.Conversation)
      (r1v13 com.bytedance.im.core.model.Conversation)
     binds: [B:6:0x0010, B:24:0x006a, B:35:0x0099, B:31:0x0087, B:22:0x0060, B:10:0x0026, B:12:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.im.core.model.IConversationListModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.model.Conversation getConversation(java.lang.String r4) {
        /*
            r3 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r2 = 0
            if (r0 == 0) goto L8
            return r2
        L8:
            com.bytedance.im.core.model.cache.ConversationMemoryCache r0 = r3.a
            java.lang.Object r1 = r0.get(r4)
            com.bytedance.im.core.model.Conversation r1 = (com.bytedance.im.core.model.Conversation) r1
            if (r1 != 0) goto L9b
            com.bytedance.im.core.client.IMClient r0 = r3.getIMClient()
            com.bytedance.im.core.client.IMOptions r0 = r0.getOptions()
            boolean r0 = r0.enableLiveConsult
            if (r0 == 0) goto L32
            com.bytedance.im.core.live.LiveUserBoxManager r0 = r3.getLiveUserBoxManager()
            com.bytedance.im.core.model.Conversation r1 = r0.getConversation(r4)
            if (r1 != 0) goto L9b
            com.bytedance.im.core.live.LiveConsultBoxManager r0 = r3.getLiveConsultBoxManager()
            com.bytedance.im.core.model.Conversation r1 = r0.getConversation(r4)
            if (r1 != 0) goto L9b
        L32:
            com.bytedance.im.core.fold.FoldGroupBoxManager r0 = r3.getFoldGroupBoxManager()
            boolean r0 = r0.g3()
            if (r0 == 0) goto L62
            com.bytedance.im.core.fold.FoldGroupBoxManager r1 = r3.getFoldGroupBoxManager()
            r1.getClass()
            java.lang.String r0 = "conversationId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = r1.g3()
            if (r0 == 0) goto L62
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L62
            java.util.Map<java.lang.String, com.bytedance.im.core.model.Conversation> r0 = r1.c
            if (r0 == 0) goto L62
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r1 = r0.get(r4)
            com.bytedance.im.core.model.Conversation r1 = (com.bytedance.im.core.model.Conversation) r1
            if (r1 != 0) goto L9b
        L62:
            com.bytedance.im.core.stranger.StrangerManager r0 = r3.getStrangerManager()
            com.bytedance.im.core.model.Conversation r1 = r0.getConversation(r4)
            if (r1 != 0) goto L9b
            com.bytedance.im.core.client.IMClient r0 = r3.getIMClient()
            com.bytedance.im.core.client.IMOptions r0 = r0.getOptions()
            boolean r0 = r0.enableNotDisplayConversation
            if (r0 == 0) goto L89
            com.bytedance.im.core.notdisplay.NotDisplayConversationManager r0 = r3.getNotDisplayConversationManager()
            if (r4 == 0) goto La3
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.im.core.model.Conversation> r0 = r0.a
            java.lang.Object r2 = r0.get(r4)
        L84:
            r1 = r2
            com.bytedance.im.core.model.Conversation r1 = (com.bytedance.im.core.model.Conversation) r1
            if (r1 != 0) goto L9b
        L89:
            com.bytedance.im.core.mi.IMSdkContext r0 = r3.imSdkContext
            boolean r0 = com.bytedance.im.core.exp.ImSupportThreadSettings.LIZ(r0)
            if (r0 == 0) goto L9f
            X.14m9 r0 = r3.getThreadConversationManager()
            com.bytedance.im.core.model.Conversation r1 = r0.getConversation(r4)
            if (r1 == 0) goto L9f
        L9b:
            r0 = 0
            r1.setFromDB(r0)
        L9f:
            r3.A3()
            return r1
        La3:
            r0.getClass()
            goto L84
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.model.ConversationListModel.getConversation(java.lang.String):com.bytedance.im.core.model.Conversation");
    }

    public final void onDissolveConversation(Conversation conversation) {
        if (conversation != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDissolveConversation:");
            sb.append(conversation.getConversationId());
            logi(StringBuilderCache.release(sb));
            if (this.a.containsKey(conversation.getConversationId())) {
                this.a.put(conversation.getConversationId(), conversation);
            } else {
                if (getFoldGroupBoxManager().g3() && conversation.isFolded()) {
                    FoldGroupBoxManager foldGroupBoxManager = getFoldGroupBoxManager();
                    if (foldGroupBoxManager.g3() && foldGroupBoxManager.d != null) {
                        Map<String, Conversation> map = foldGroupBoxManager.c;
                        Intrinsics.checkNotNull(map);
                        if (((ConcurrentHashMap) map).containsKey(conversation.getConversationId())) {
                            foldGroupBoxManager.logi("dissolveConversation");
                            Map<String, Conversation> map2 = foldGroupBoxManager.c;
                            Intrinsics.checkNotNull(map2);
                            ((ConcurrentHashMap) map2).put(conversation.getConversationId(), conversation);
                            FoldGroupBox foldGroupBox = foldGroupBoxManager.d;
                            if (foldGroupBox != null) {
                                foldGroupBox.LIZ = foldGroupBoxManager.i3();
                            }
                            foldGroupBoxManager.k3("dissolveConversation", true);
                            return;
                        }
                        return;
                    }
                    foldGroupBoxManager.loge("dissolveConversation", "dissolve conversation failure");
                    return;
                }
                if (getIMClient().getOptions().enableNotDisplayConversation && !conversation.isDisplayed()) {
                    getNotDisplayConversationManager().Jh(conversation);
                    return;
                } else if (conversation.isThreadChat() && ImSupportThreadSettings.LIZ(this.imSdkContext)) {
                    getThreadConversationManager().i(conversation);
                    getObserverUtils().onDissolveConversation(conversation);
                    return;
                }
            }
            getObserverUtils().onDissolveConversation(conversation);
            Iterator it = ((CopyOnWriteArraySet) this.i).iterator();
            while (it.hasNext()) {
                ((IConversationObserver) it.next()).onDissolveConversation(conversation);
            }
            UnReadCountHelper unReadCountHelper = getUnReadCountHelper();
            unReadCountHelper.getClass();
            unReadCountHelper.q3(conversation.getConversationId());
            ((ConcurrentHashMap) unReadCountHelper.c).remove(conversation.getConversationId());
            unReadCountHelper.o3("onDissolveConversation");
        }
    }

    public final synchronized void x3(Collection<Conversation> collection) {
        if (collection != null) {
            if (!collection.isEmpty()) {
                for (Conversation conversation : collection) {
                    if (conversation != null && conversation.isWaitingInfo()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("conversationId = ");
                        sb.append(conversation.getConversationId());
                        logi(StringBuilderCache.release(sb));
                        if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                            getDelayTaskWrapperManager().a.j3(conversation.getInboxType(), conversation.getConversationShortId(), conversation.getConversationType(), conversation.getUpdatedTime(), conversation.getConversationId());
                        } else {
                            getWaitChecker().h3(conversation.getInboxType(), conversation.getConversationShortId(), conversation.getConversationType(), conversation.getUpdatedTime(), conversation.getConversationId());
                        }
                    }
                }
                if (!ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                    getWaitChecker().n3(false);
                } else {
                    getWaitChecker().o3();
                }
            }
        }
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final long G0(String str) {
        long jJ3;
        int i;
        int size;
        UnReadCountHelper unReadCountHelper = getUnReadCountHelper();
        if (str != null) {
            Map<String, UnReadCountInfo> map = unReadCountHelper.b;
            if (map != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                int i2 = 0;
                for (Map.Entry entry : ((ConcurrentHashMap) map).entrySet()) {
                    HashMap map2 = new HashMap();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("imUnreadCountMap");
                    sb.append("");
                    map2.put("from", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append("");
                    map2.put("label", StringBuilderCache.release(sb2));
                    if (entry == null) {
                        unReadCountHelper.logI(ImsdkModuleTag.UNREAD, "UnReadCountHelper_getUnreadCountWithoutLabel error: entry is null", map2);
                    } else if (((UnReadCountInfo) entry.getValue()).LIZ < 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append((String) entry.getKey());
                        sb3.append("");
                        map2.put("key", StringBuilderCache.release(sb3));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(entry.getValue());
                        sb4.append("");
                        map2.put("unreadInfo", StringBuilderCache.release(sb4));
                        unReadCountHelper.logI(ImsdkModuleTag.UNREAD, "UnReadCountHelper_getUnreadCountWithoutLabel error: getUnreadCount() < 0", map2);
                    } else if (((UnReadCountInfo) entry.getValue()).LIZ > 0) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append((String) entry.getKey());
                        sb5.append("");
                        map2.put("key", StringBuilderCache.release(sb5));
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(entry.getValue());
                        sb6.append("");
                        map2.put("unreadInfo", StringBuilderCache.release(sb6));
                        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.UNREAD;
                        unReadCountHelper.logI(imsdkModuleTag, "UnReadCountHelper_getUnreadCountWithoutLabel error: getUnreadCount() < 0", map2);
                        if (((UnReadCountInfo) entry.getValue()).LIZ(arrayList)) {
                            unReadCountHelper.logI(imsdkModuleTag, "UnReadCountHelper_getUnreadCountWithoutLabel without this item", map2);
                        } else {
                            i2 = (int) (i2 + ((UnReadCountInfo) entry.getValue()).LIZ);
                        }
                    }
                }
                i = 0 + i2;
                size = ((ConcurrentHashMap) unReadCountHelper.b).size();
            } else {
                i = 0;
                size = 0;
            }
            HashMap map3 = new HashMap();
            map3.put("total", Integer.valueOf(i));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(str);
            sb7.append("");
            map3.put("label", StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(unReadCountHelper.hashCode());
            sb8.append("");
            map3.put("hashCode", StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(size);
            sb9.append("");
            map3.put("size", StringBuilderCache.release(sb9));
            unReadCountHelper.logI(ImsdkModuleTag.UNREAD, "UnReadCountHelper_getTotalWithoutLabel", map3);
            jJ3 = i;
        } else {
            jJ3 = unReadCountHelper.j3(null);
        }
        HashMap map4 = new HashMap();
        map4.put("unreadCount", Long.valueOf(jJ3));
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(str);
        sb10.append("");
        map4.put("label", StringBuilderCache.release(sb10));
        unReadCountHelper.logI(ImsdkModuleTag.UNREAD, "UnReadCountHelper_getImUnreadTotal", map4);
        return jJ3;
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void getAllConversationByInboxType(final int i) {
        boolean z;
        Boolean bool = (Boolean) ((ConcurrentHashMap) this.g).get(Integer.valueOf(i));
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        boolean zBooleanValue = bool.booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationListModel getAllConversationWithInboxType, isSyncing:");
        sb.append(zBooleanValue);
        sb.append(" inbox=");
        sb.append(i);
        logi(StringBuilderCache.release(sb));
        if (!zBooleanValue) {
            List<Conversation> listLIZIZ = this.a.LIZIZ(new Function1() { // from class: X.14nU
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.TRUE;
                }
            });
            if (listLIZIZ != null) {
                Iterator<Conversation> it = listLIZIZ.iterator();
                while (it.hasNext()) {
                    if (it.next().getInboxType() == i) {
                        z = true;
                        break;
                    }
                }
                z = false;
            } else {
                z = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ConversationListModel  containsTargetInbox");
            sb2.append(z);
            logi(StringBuilderCache.release(sb2));
            if (z) {
                if (!((CopyOnWriteArraySet) this.i).isEmpty()) {
                    Iterator it2 = ((CopyOnWriteArraySet) this.i).iterator();
                    while (it2.hasNext()) {
                        IConversationListObserver iConversationListObserver = (IConversationListObserver) it2.next();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.withOldReason(19);
                        builder.LIZ(new ArrayList(listLIZIZ));
                        builder.from("ConversationListModel_getAllConversationByInboxType");
                        iConversationListObserver.onUpdateConversation2(builder.build());
                    }
                }
                getUnReadCountHelper().o3("getAllConversationByInboxType");
                return;
            }
            Boolean bool2 = (Boolean) ((ConcurrentHashMap) this.g).get(Integer.valueOf(i));
            if (bool2 == null) {
                bool2 = Boolean.FALSE;
            }
            if (bool2.booleanValue()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ConversationListModel asyncAllConvByInboxType, already isSyncing ");
                sb3.append(i);
                logi(StringBuilderCache.release(sb3));
                return;
            }
            ((ConcurrentHashMap) this.g).put(Integer.valueOf(i), Boolean.TRUE);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("ConversationListModel start asyncAllConvByInboxType");
            sb4.append(i);
            logi(StringBuilderCache.release(sb4));
            DbTaskParams dbTaskParams = new DbTaskParams("ConversationListModel_asyncAllConvByInboxType", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14ly
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() throws JSONException {
                    ConversationListModel conversationListModel = this.a;
                    int i2 = i;
                    conversationListModel.getClass();
                    TraceLog traceLog = new TraceLog();
                    traceLog.LIZIZ("ConversationListModel_syncAllConversionListByInboxType", true);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("ConversationListModel_syncAllConversionListByInboxType:inboxType=");
                    sb5.append(i2);
                    sb5.append(",useSqlSort=");
                    sb5.append(false);
                    conversationListModel.logi(StringBuilderCache.release(sb5));
                    final List<Conversation> allConversationByInboxType = conversationListModel.getIMConversationDaoDelegate().getAllConversationByInboxType(i2, false);
                    final UnReadCountHelper unReadCountHelper = conversationListModel.getUnReadCountHelper();
                    unReadCountHelper.k3("syncAllConversionListByInboxType", allConversationByInboxType, false);
                    MergePigeonHelper.LIZ(unReadCountHelper, new Runnable() { // from class: X.14lp
                        @Override // java.lang.Runnable
                        public final void run() {
                            UnReadCountInfo unReadCountInfo;
                            UnReadCountHelper unReadCountHelper2 = unReadCountHelper;
                            List<Conversation> list = allConversationByInboxType;
                            if (!unReadCountHelper2.f && !unReadCountHelper2.imSdkContext.isPigeon() && !unReadCountHelper2.getIMClient().getBridge().forbidReportUnreadCount()) {
                                unReadCountHelper2.f = true;
                                if (unReadCountHelper2.getIMClient().getOptions().reportUnreadCountByInbox) {
                                    HashMap map = new HashMap();
                                    for (Conversation conversation : list) {
                                        if (map.get(Integer.valueOf(conversation.getInboxType())) == null) {
                                            map.put(Integer.valueOf(conversation.getInboxType()), new ArrayList());
                                        }
                                        List list2 = (List) map.get(Integer.valueOf(conversation.getInboxType()));
                                        if (list2 != null) {
                                            list2.add(conversation);
                                        }
                                    }
                                    HashMap map2 = new HashMap(unReadCountHelper2.b);
                                    for (Map.Entry entry : map.entrySet()) {
                                        List<Conversation> list3 = (List) entry.getValue();
                                        if (list3 != null) {
                                            long j = 0;
                                            for (Conversation conversation2 : list3) {
                                                if (map2.containsKey(conversation2.getConversationId()) && (unReadCountInfo = (UnReadCountInfo) map2.get(conversation2.getConversationId())) != null) {
                                                    j += unReadCountInfo.LIZ;
                                                }
                                            }
                                            if (j < 0) {
                                                j = Long.MAX_VALUE;
                                            }
                                            unReadCountHelper2.getIMHandlerCenter().reportUnreadCount(((Integer) entry.getKey()).intValue(), j, false, 0L);
                                        }
                                    }
                                    return;
                                }
                                unReadCountHelper2.getIMHandlerCenter().reportUnreadCount(0, unReadCountHelper2.getTotalUnreadCount(null), false, 0L);
                            }
                        }
                    });
                    if (allConversationByInboxType != null && !allConversationByInboxType.isEmpty()) {
                        conversationListModel.y3(allConversationByInboxType);
                        conversationListModel.M2(allConversationByInboxType, "syncAllConversionListByInboxType", traceLog);
                        return allConversationByInboxType;
                    }
                    return new ArrayList();
                }
            });
            dbTaskParams.LJFF = new ITaskCallback() { // from class: X.14lt
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    ConversationListModel conversationListModel = this.a;
                    int i2 = i;
                    ((ConcurrentHashMap) conversationListModel.g).put(Integer.valueOf(i2), Boolean.FALSE);
                    if (!((CopyOnWriteArraySet) conversationListModel.i).isEmpty()) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("ConversationListModel asyncAllConvByInboxType onCallback");
                        sb5.append(i2);
                        conversationListModel.logi(StringBuilderCache.release(sb5));
                        List<Conversation> listLIZIZ2 = conversationListModel.a.LIZIZ(new Function1() { // from class: X.14nT
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Boolean.TRUE;
                            }
                        });
                        if (listLIZIZ2 != null && !listLIZIZ2.isEmpty()) {
                            Iterator it3 = ((CopyOnWriteArraySet) conversationListModel.i).iterator();
                            while (it3.hasNext()) {
                                IConversationListObserver iConversationListObserver2 = (IConversationListObserver) it3.next();
                                UpdateConversationInfo.Builder builder2 = new UpdateConversationInfo.Builder();
                                builder2.LIZ(new ArrayList(listLIZIZ2));
                                builder2.from("ConversationListModel_onCallback");
                                iConversationListObserver2.onUpdateConversation2(builder2.build());
                            }
                        }
                    }
                }
            };
            executeDB(dbTaskParams);
        }
    }

    public final void onCreateConversation(Conversation conversation) {
        if (conversation != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreateConversation:");
            sb.append(conversation.getConversationId());
            sb.append(", isStranger:");
            sb.append(conversation.isStranger());
            sb.append(", isInStrangerBox:");
            sb.append(conversation.isInStrangerBox());
            logi(StringBuilderCache.release(sb));
            if (!conversation.isStranger() && !conversation.isInStrangerBox()) {
                if (getFoldGroupBoxManager().g3() && conversation.isFolded()) {
                    w3(conversation.getConversationId());
                    getFoldGroupBoxManager().Jh(conversation);
                    return;
                }
                if (conversation.isThreadChat() && ImSupportThreadSettings.LIZ(this.imSdkContext)) {
                    getThreadConversationManager().Z(conversation);
                    return;
                }
                if (getLiveConsultBoxManager().h3() && conversation.getConversationType() == IMEnum.ConversationType.CONSULT_CHAT && conversation.getRole() == IMEnum.ConversationRole.USER) {
                    getLiveConsultBoxManager().Jh(conversation);
                } else if (getLiveUserBoxManager().h3() && conversation.getConversationType() == IMEnum.ConversationType.CONSULT_CHAT && conversation.getRole() == IMEnum.ConversationRole.CUSTOMER_SERVICE) {
                    getLiveUserBoxManager().Jh(conversation);
                } else if (getIMClient().getOptions().enableNotDisplayConversation && !conversation.isDisplayed()) {
                    getNotDisplayConversationManager().Jh(conversation);
                    getObserverUtils().onCreateConversation(conversation);
                    return;
                }
                o3("onCreateConversation", conversation);
                getObserverUtils().onCreateConversation(conversation);
                Iterator it = ((CopyOnWriteArraySet) this.i).iterator();
                while (it.hasNext()) {
                    ((IConversationObserver) it.next()).onCreateConversation(conversation);
                }
                return;
            }
            w3(conversation.getConversationId());
            getStrangerManager().Jh(conversation);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f5 A[PHI: r8
      0x01f5: PHI (r8v8 com.bytedance.im.core.model.Conversation) = (r8v7 com.bytedance.im.core.model.Conversation), (r8v10 com.bytedance.im.core.model.Conversation) binds: [B:86:0x01c8, B:94:0x01f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0207 A[PHI: r8
      0x0207: PHI (r8v4 com.bytedance.im.core.model.Conversation) = 
      (r8v3 com.bytedance.im.core.model.Conversation)
      (r8v9 com.bytedance.im.core.model.Conversation)
      (r8v10 com.bytedance.im.core.model.Conversation)
      (r8v15 com.bytedance.im.core.model.Conversation)
      (r8v19 com.bytedance.im.core.model.Conversation)
     binds: [B:64:0x0148, B:98:0x0205, B:94:0x01f3, B:84:0x01bc, B:75:0x0186] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.im.core.model.IConversationListModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.model.Conversation getConversation(final long r12) {
        /*
            Method dump skipped, instructions count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.model.ConversationListModel.getConversation(long):com.bytedance.im.core.model.Conversation");
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void createConversation(CreateConversationBean createConversationBean, IRequestListener<Conversation> iRequestListener) {
        getIMHandlerCenter().createConversation(createConversationBean, iRequestListener);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void deleteConversation(String str, IRequestListener<String> iRequestListener) {
        getIMHandlerCenter().deleteConversation(str, iRequestListener);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void getConversation(String str, IRequestListener<Conversation> iRequestListener) {
        LLJJL(str, false, iRequestListener);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void markConversationRead(String str, long j) {
        getIMHandlerCenter().markConversationRead(str, j);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final Boolean B1(String str, String str2) {
        return Boolean.valueOf(getIMConversationCoreDaoDelegate().updateName(str, str2));
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final List LJLIL(int i, String str) {
        return getIMMsgDaoDelegate().getConMessagesDesc(str, i);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void LLILZIL(List list, C1858190yLW c1858190yLW) {
        getIMHandlerCenter().createConsultConversation(2, list, c1858190yLW);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final Member LLJILJILJ(final String str, final String str2) {
        return (Member) executeReadBlock("queryMemberFromDb", DbType.CONV, DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: X.14ji
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationListModel conversationListModel = this.a;
                return conversationListModel.getIMConversationMemberDaoDelegate().queryMember(str, str2);
            }
        });
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final Conversation LLJJIJIIJIL(final String str, final String str2) {
        return (Conversation) executeReadBlock("getConversationFromDb", DbType.CONV, DbExePriority.NORMAL, null, new ITaskRunnable(str, str2) { // from class: X.14lm
            public final /* synthetic */ String b;

            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationListModel conversationListModel = this.a;
                return conversationListModel.getIMConversationDaoReadDelegate().i3(this.b);
            }
        });
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void LLLIZZ(final List<String> list, final IRequestListener<Boolean> iRequestListener) {
        executeDB(new DbTaskParams("makeSureHasConvInDB", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14eI
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                final ConversationListModel conversationListModel = this.a;
                List<String> list2 = list;
                IRequestListener iRequestListener2 = iRequestListener;
                synchronized (conversationListModel.l) {
                    List<String> leakConvIdList = conversationListModel.getIMConversationDaoDelegate().getLeakConvIdList(list2);
                    if (leakConvIdList != null && leakConvIdList.size() != 0) {
                        int size = leakConvIdList.size() / 30;
                        if (leakConvIdList.size() % 30 != 0) {
                            size++;
                        }
                        final CountDownLatch countDownLatch = new CountDownLatch(size);
                        ArrayList arrayList = new ArrayList();
                        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                        IRequestListener<List<Conversation>> iRequestListener3 = new IRequestListener<List<Conversation>>() { // from class: com.bytedance.im.core.model.ConversationListModel.7
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(List<Conversation> list3) {
                                countDownLatch.countDown();
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                String string;
                                atomicBoolean.set(false);
                                countDownLatch.countDown();
                                if (iMError != null) {
                                    string = iMError.toString();
                                } else {
                                    string = "";
                                }
                                ConversationListModel conversationListModel2 = ConversationListModel.this;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("makeSureHasGroupConvInDB request fail ");
                                sb.append(string);
                                conversationListModel2.logi(StringBuilderCache.release(sb));
                            }
                        };
                        for (String str : leakConvIdList) {
                            arrayList.add(new ConversationBaseInfo(str, Long.parseLong(str), IMEnum.ConversationType.GROUP_CHAT));
                            if (arrayList.size() == 30) {
                                new PullConversationInfoListHandler(conversationListModel.imSdkContext, iRequestListener3).F3(0, new ArrayList(arrayList));
                                arrayList.clear();
                            }
                        }
                        if (arrayList.size() != 0) {
                            new PullConversationInfoListHandler(conversationListModel.imSdkContext, iRequestListener3).F3(0, arrayList);
                        }
                        try {
                            boolean zAwait = countDownLatch.await(size * 10 * 1000, TimeUnit.MILLISECONDS);
                            if (atomicBoolean.get() && zAwait) {
                                conversationListModel.logi("makeSureHasGroupConvInDB callback success");
                                iRequestListener2.onSuccess(Boolean.TRUE);
                            } else {
                                conversationListModel.logi("makeSureHasGroupConvInDB callback fail");
                                IMError iMError = IMError.LIZIZ().LIZ;
                                iMError.LIZ = -2;
                                iMError.LJ = "request fail";
                                iRequestListener2.onFailure(iMError);
                            }
                            return null;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.mo.con42", "lambda$makeSureHasGroupConvInDB$61", "java/lang/Throwable", ProfileManager.VERSION);
                            conversationListModel.loge("wait makeSureHasGroupConvInDB timeout");
                            IMError iMError2 = IMError.LIZIZ().LIZ;
                            iMError2.LIZ = -10086;
                            iMError2.LJ = "request time out";
                            iRequestListener2.onFailure(iMError2);
                            return null;
                        }
                    }
                    iRequestListener2.onSuccess(Boolean.TRUE);
                    return null;
                }
            }
        }));
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void LLLLLL(List list, IRequestListener iRequestListener) {
        ((C1858420yLt) iRequestListener).onSuccess(Boolean.valueOf(getUnReadCountHelper().k3("putIntoImMap", list, true)));
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void e1(Conversation conversation, int i) {
        UnReadCountHelper unReadCountHelper = getUnReadCountHelper();
        if (unReadCountHelper.n3() && conversation.getBizUnreadCount() != i) {
            unReadCountHelper.g3(conversation, "SessionData", true, false);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void h(final List list, final C530180Kk1 c530180Kk1) {
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14ju
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationListModel conversationListModel = this.a;
                List list2 = list;
                conversationListModel.getClass();
                if (list2.isEmpty()) {
                    return Collections.emptyList();
                }
                return conversationListModel.getIMConversationDaoDelegate().LJIJJLI(new HashSet(list2));
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14mw
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                c530180Kk1.onSuccess(obj);
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("getCommonGroupListAsync", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final List<Message> initMessageList(final String str, final int i) {
        return (List) executeReadBlock("initMessageList", DbType.MSG, DbExePriority.HIGH, new ArrayList(0), new ITaskRunnable() { // from class: X.14mc
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationListModel conversationListModel = this.a;
                return conversationListModel.getIMMsgDaoDelegate().initMessageList(str, i);
            }
        });
    }

    public final void onLoadMember2(String str, List<Member> list) {
        getObserverUtils().onLoadMember2(str, list);
        Iterator it = ((CopyOnWriteArraySet) this.i).iterator();
        while (it.hasNext()) {
            ((IConversationObserver) it.next()).onLoadMember2(str, list);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void queryMemberList(final String str, final IRequestListener<List<Member>> iRequestListener) {
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14dk
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationListModel conversationListModel = this.a;
                return conversationListModel.getIMConversationMemberDaoDelegate().getMemberList(str);
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14n5
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                IRequestListener iRequestListener2 = iRequestListener;
                if (iRequestListener2 != null) {
                    iRequestListener2.onSuccess(obj);
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("ConversationListModel_loadRemainConversations", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void LLFII(InterfaceC20413214nP interfaceC20413214nP, boolean z) {
        UnReadCountHelper unReadCountHelper = getUnReadCountHelper();
        unReadCountHelper.getClass();
        if (interfaceC20413214nP != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeUnreadCountObserver:");
            sb.append(interfaceC20413214nP);
            unReadCountHelper.logd(StringBuilderCache.release(sb));
            ((CopyOnWriteArraySet) unReadCountHelper.e).remove(interfaceC20413214nP);
        }
        if (z) {
            ((ConcurrentHashMap) unReadCountHelper.b).clear();
            ((ConcurrentHashMap) unReadCountHelper.c).clear();
        }
    }

    public final void l3(String str, List list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationListModel_handleInitThreadList:start,hashCode=");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(",threadCount=");
        sb.append(list.size());
        sb.append(",from=");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        getThreadConversationManager().LLFZ(list);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void LLLZZIL(long j, IRequestListener<Conversation> iRequestListener) {
        String strFindConversationIdByUid = getConversationModelMultiInstanceExt().findConversationIdByUid(0, j);
        if (getConversation(strFindConversationIdByUid) == null) {
            final Conversation conversation = new Conversation(getModuleDepend());
            conversation.setInboxType(0);
            conversation.setConversationId(strFindConversationIdByUid);
            conversation.setConversationType(IMEnum.ConversationType.SINGLE_CHAT);
            conversation.setUpdatedTime(System.currentTimeMillis());
            conversation.setMemberCount(2);
            conversation.setIsMember(true);
            conversation.setLegalUid(getUid());
            if (getDebugConfigUtils().isDebug()) {
                conversation.setLegalFrom("buildSingleTempConversation");
            }
            getAspectWrapper().LLLLLLLLLL(conversation, "ConversationListModel.buildSingleTempConversation");
            onCreateConversation(conversation);
            executeDB(new DbTaskParams("ConversationListModel_buildSingleTempConversation", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14mX
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ConversationListModel conversationListModel = this.a;
                    conversationListModel.getIMConversationDaoDelegate().insertConversation(conversation);
                    return null;
                }
            }));
        }
        getIMHandlerCenter().createSingleConversation(0, j, iRequestListener);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void j(final String str, final ArrayList<Conversation> arrayList) {
        if (!arrayList.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("from=");
            sb.append(str);
            sb.append(" conversations.size=");
            sb.append(arrayList.size());
            logd(StringBuilderCache.release(sb));
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14lz
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ConversationListModel conversationListModel = this.a;
                    ArrayList arrayList2 = arrayList;
                    conversationListModel.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    conversationListModel.getIMConversationDaoDelegate().s(arrayList2);
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        Conversation conversation = (Conversation) it.next();
                        if (conversation != null) {
                            UnReadCountHelper unReadCountHelper = conversationListModel.getUnReadCountHelper();
                            String conversationId = conversation.getConversationId();
                            HashSet<String> labelSet = conversation.getLabelSet();
                            UnReadCountInfo unReadCountInfo = (UnReadCountInfo) ((ConcurrentHashMap) unReadCountHelper.b).get(conversationId);
                            if (unReadCountInfo != null) {
                                unReadCountInfo.LIZIZ = labelSet;
                            }
                            if (!conversation.isStranger() && !conversation.isInStrangerBox() && !conversation.isFolded()) {
                                arrayList3.add(conversation);
                            }
                        }
                    }
                    return arrayList3;
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14lx
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    boolean z;
                    ConversationListModel conversationListModel = this.a;
                    String str2 = str;
                    List list = (List) obj;
                    if (!conversationListModel.imSdkContext.getBridge().getAllExprCollection().isSupportImEnterpriseMode() && TextUtils.equals("labelHistoryConv", str2)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (list != null && !list.isEmpty() && z) {
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.LIZ(list);
                        builder.withOldReason(13);
                        builder.withNewReason(IMEnum.ConversationChangeReason.LABEL_CHANGE);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("batchUpdateConversationLabel_");
                        sb2.append(str2);
                        builder.from(StringBuilderCache.release(sb2));
                        UpdateConversationInfo updateConversationInfo = builder.LIZ;
                        updateConversationInfo.LIZJ = false;
                        updateConversationInfo.LJI = true;
                        conversationListModel.k1(builder.build());
                    }
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("ConversationListModel_batchUpdateConversationLabel", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
        }
    }

    public final synchronized void o3(String str, Conversation... conversationArr) {
        if (conversationArr.length > 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append(" ");
            for (Conversation conversation : conversationArr) {
                if (conversation != null) {
                    String conversationId = conversation.getConversationId();
                    if (q3(conversationId, conversation, stringBuffer)) {
                        this.a.put(conversationId, conversation);
                    }
                }
            }
            HashMap map = new HashMap();
            map.put("size", Integer.valueOf(conversationArr.length));
            map.put("hashCode", Integer.toHexString(hashCode()));
            map.put("info", stringBuffer.toString());
            logI(ImsdkModuleTag.SESSION_LIST, "ConversationListModel_insertOrUpdateConversation", map);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final Conversation LJLILLLLZI(final String str, final boolean z) {
        boolean z2;
        Conversation conversation = getConversation(str);
        if (conversation != null) {
            return conversation;
        }
        Conversation conversation2 = (Conversation) executeReadBlock("getConversationSync", DbType.CONV, DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: X.14gy
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationListModel conversationListModel = this.a;
                return conversationListModel.getIMConversationDaoReadDelegate().getIMConversationDaoDelegate().getConversation(str, true, z);
            }
        });
        if (conversation2 != null) {
            if (getLiveConsultBoxManager().h3() && conversation2.getConversationType() == IMEnum.ConversationType.CONSULT_CHAT && conversation2.getRole() == IMEnum.ConversationRole.USER) {
                getLiveConsultBoxManager().Jh(conversation2);
            } else {
                if (getLiveUserBoxManager().h3() && conversation2.getConversationType() == IMEnum.ConversationType.CONSULT_CHAT && conversation2.getRole() == IMEnum.ConversationRole.CUSTOMER_SERVICE) {
                    getLiveUserBoxManager().Jh(conversation2);
                    return conversation2;
                }
                if (!conversation2.isStranger() && !conversation2.isInStrangerBox()) {
                    z2 = true;
                } else {
                    getStrangerManager().Jh(conversation2);
                    z2 = false;
                }
                if (getFoldGroupBoxManager().g3() && getFoldGroupBoxManager().Jh(conversation2)) {
                    z2 = false;
                }
                if (getIMClient().getOptions().enableNotDisplayConversation && getNotDisplayConversationManager().Jh(conversation2)) {
                    z2 = false;
                }
                if ((!ImSupportThreadSettings.LIZ(this.imSdkContext) || !getThreadConversationManager().Jh(conversation2)) && z2) {
                    o3("getConversationSyn4", conversation2);
                    return conversation2;
                }
            }
        }
        return conversation2;
    }

    public final void z3(Conversation conversation, String str) {
        if (conversation != null) {
            if (!conversation.isStranger() && !conversation.isInStrangerBox()) {
                if (getFoldGroupBoxManager().g3() && getFoldGroupBoxManager().Jh(conversation)) {
                    return;
                }
                if (getLiveConsultBoxManager().h3() && conversation.getConversationType() == IMEnum.ConversationType.CONSULT_CHAT && conversation.getRole() == IMEnum.ConversationRole.USER) {
                    getLiveConsultBoxManager().Jh(conversation);
                    return;
                }
                if (getLiveUserBoxManager().h3() && conversation.getConversationType() == IMEnum.ConversationType.CONSULT_CHAT && conversation.getRole() == IMEnum.ConversationRole.CUSTOMER_SERVICE) {
                    getLiveUserBoxManager().Jh(conversation);
                    return;
                } else {
                    if (getIMClient().getOptions().enableNotDisplayConversation && getNotDisplayConversationManager().Jh(conversation)) {
                        return;
                    }
                    if (ImSupportThreadSettings.LIZ(this.imSdkContext) && getThreadConversationManager().Jh(conversation)) {
                        return;
                    }
                }
            } else {
                getStrangerManager().Jh(conversation);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncUpdateConversation_");
        sb.append(str);
        o3(StringBuilderCache.release(sb), conversation);
        v3(conversation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (r6 != false) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i3(final com.bytedance.im.core.model.Conversation r9, final com.bytedance.im.core.model.UpdateConversationInfo r10) {
        /*
            Method dump skipped, instructions count: 799
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.model.ConversationListModel.i3(com.bytedance.im.core.model.Conversation, com.bytedance.im.core.model.UpdateConversationInfo):void");
    }

    public final void r3(Conversation conversation, boolean z) {
        if (z && this.o.b) {
            this.f7859m = conversation;
            return;
        }
        DeleteConversationInfo deleteConversationInfo = new DeleteConversationInfo(0);
        if (conversation != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDeleteConversation:");
            sb.append(conversation.getConversationId());
            sb.append(", isStranger:");
            sb.append(conversation.isStranger());
            sb.append(", isInStrangerBox:");
            sb.append(conversation.isInStrangerBox());
            logi(StringBuilderCache.release(sb));
            if (!conversation.isStranger() && !conversation.isInStrangerBox()) {
                if (conversation.getConversationType() == IMEnum.ConversationType.CONSULT_CHAT) {
                    if (conversation.getRole() == IMEnum.ConversationRole.USER) {
                        LiveConsultBoxManager liveConsultBoxManager = getLiveConsultBoxManager();
                        if (liveConsultBoxManager.h3() && liveConsultBoxManager.d != null) {
                            Map<String, Conversation> map = liveConsultBoxManager.c;
                            if (map != null) {
                                Intrinsics.checkNotNull(map);
                                if (map.containsKey(conversation.getConversationId())) {
                                    liveConsultBoxManager.logi("deleteConversation");
                                    liveConsultBoxManager.b.remove(conversation.getConversationId());
                                    Map<String, Conversation> map2 = liveConsultBoxManager.c;
                                    Intrinsics.checkNotNull(map2);
                                    map2.remove(conversation.getConversationId());
                                    CopyOnWriteArraySet<InterfaceC1858510yM2> copyOnWriteArraySet = liveConsultBoxManager.l;
                                    Intrinsics.checkNotNull(copyOnWriteArraySet);
                                    Iterator<InterfaceC1858510yM2> it = copyOnWriteArraySet.iterator();
                                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                    while (it.hasNext()) {
                                        it.next().LJJJLL(conversation);
                                    }
                                    if (liveConsultBoxManager.h3()) {
                                        liveConsultBoxManager.logi("refreshConsultBox");
                                        liveConsultBoxManager.LLJJIJIL(new LiveConsultBoxManager$refreshConsultBox$1(liveConsultBoxManager));
                                    }
                                }
                            }
                        } else {
                            liveConsultBoxManager.loge("onDeleteConversation", "delete conversation failure");
                        }
                    } else {
                        LiveUserBoxManager liveUserBoxManager = getLiveUserBoxManager();
                        if (liveUserBoxManager.h3() && liveUserBoxManager.d != null) {
                            Map<String, Conversation> map3 = liveUserBoxManager.c;
                            if (map3 != null) {
                                Intrinsics.checkNotNull(map3);
                                if (map3.containsKey(conversation.getConversationId())) {
                                    liveUserBoxManager.logi("deleteConversation");
                                    Map<String, Conversation> map4 = liveUserBoxManager.c;
                                    Intrinsics.checkNotNull(map4);
                                    map4.remove(conversation.getConversationId());
                                    CopyOnWriteArraySet<InterfaceC1858560yM7> copyOnWriteArraySet2 = liveUserBoxManager.l;
                                    Intrinsics.checkNotNull(copyOnWriteArraySet2);
                                    Iterator<InterfaceC1858560yM7> it2 = copyOnWriteArraySet2.iterator();
                                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                    while (it2.hasNext()) {
                                        it2.next().LJJJLL(conversation);
                                    }
                                    if (liveUserBoxManager.h3()) {
                                        liveUserBoxManager.logi("refreshUserBox");
                                        liveUserBoxManager.J1(new LiveUserBoxManager$refreshUserBox$1(liveUserBoxManager));
                                    }
                                }
                            }
                        } else {
                            liveUserBoxManager.loge("onDeleteConversation", "delete conversation failure");
                        }
                    }
                    getRecentConMsgListCache().onDeleteConversation(conversation, deleteConversationInfo);
                    return;
                }
                if (getFoldGroupBoxManager().g3() && conversation.isFolded()) {
                    FoldGroupBoxManager foldGroupBoxManager = getFoldGroupBoxManager();
                    if (foldGroupBoxManager.g3() && foldGroupBoxManager.d != null) {
                        Map<String, Conversation> map5 = foldGroupBoxManager.c;
                        Intrinsics.checkNotNull(map5);
                        if (((ConcurrentHashMap) map5).containsKey(conversation.getConversationId())) {
                            foldGroupBoxManager.logi("deleteConversation");
                            Map<String, Conversation> map6 = foldGroupBoxManager.c;
                            Intrinsics.checkNotNull(map6);
                            ((ConcurrentHashMap) map6).remove(conversation.getConversationId());
                            FoldGroupBox foldGroupBox = foldGroupBoxManager.d;
                            if (foldGroupBox != null) {
                                foldGroupBox.LIZ = foldGroupBoxManager.i3();
                            }
                            foldGroupBoxManager.k3("deleteConversation", true);
                            Iterator<InterfaceC20407614mV> it3 = foldGroupBoxManager.b.iterator();
                            while (it3.hasNext()) {
                                it3.next().onRemoveConversationFromBox(conversation);
                            }
                        }
                    } else {
                        foldGroupBoxManager.loge("deleteConversation", "delete conversation failure");
                    }
                    getRecentConMsgListCache().onDeleteConversation(conversation, deleteConversationInfo);
                    return;
                }
                if (getIMClient().getOptions().enableNotDisplayConversation && !conversation.isDisplayed()) {
                    NotDisplayConversationManager notDisplayConversationManager = getNotDisplayConversationManager();
                    notDisplayConversationManager.getClass();
                    String conversationId = conversation.getConversationId();
                    if (conversationId != null) {
                        notDisplayConversationManager.a.remove(conversationId);
                    }
                    getRecentConMsgListCache().onDeleteConversation(conversation, deleteConversationInfo);
                    return;
                }
                if (conversation.isThreadChat() && ImSupportThreadSettings.LIZ(this.imSdkContext)) {
                    getThreadConversationManager().LJJJLL(conversation);
                    getObserverUtils().onDeleteConversation(conversation, deleteConversationInfo);
                    return;
                }
                w3(conversation.getConversationId());
                getObserverUtils().onDeleteConversation(conversation, deleteConversationInfo);
                getUnReadCountHelper().LJJJLL(conversation);
                Iterator it4 = ((CopyOnWriteArraySet) this.i).iterator();
                while (it4.hasNext()) {
                    ((IConversationObserver) it4.next()).onDeleteConversation(conversation, deleteConversationInfo);
                }
                return;
            }
            getStrangerManager().LJJJLL(conversation);
            getRecentConMsgListCache().onDeleteConversation(conversation, deleteConversationInfo);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void Z0(String str, List list, IRequestListener iRequestListener) {
        getIMHandlerCenter().batchGetConversationReadIndex(list, str, iRequestListener);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final Conversation LJIILJJIL(long j, long j2, String str) {
        return getThreadConversationManager().LJIILJJIL(j, j2, str);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void LLJL(final int i, final long j, final C1855580yHJ c1855580yHJ) {
        executeDB(new DbTaskParams("getGroupListByCoreExtAsync", DbType.CONV, DbAction.READ, DbExePriority.LOW, new ITaskRunnable() { // from class: X.14kK
            public final /* synthetic */ String c = "a:incentive_chat";
            public final /* synthetic */ String d = "";

            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationListModel conversationListModel = this.a;
                IRequestListener iRequestListener = c1855580yHJ;
                String str = this.c;
                String str2 = this.d;
                long j2 = j;
                int i2 = i;
                if (iRequestListener == null) {
                    conversationListModel.getClass();
                    return null;
                }
                QueryConversationResultBean groupListByCoreExtAsync = conversationListModel.getIMConversationDaoDelegate().getGroupListByCoreExtAsync(str, str2, j2, i2);
                if (groupListByCoreExtAsync == null) {
                    IMError iMError = IMError.LIZIZ().LIZ;
                    iMError.LIZ = -1;
                    iMError.LIZJ = "query error";
                    iRequestListener.onFailure(iMError);
                    return null;
                }
                iRequestListener.onSuccess(groupListByCoreExtAsync);
                return null;
            }
        }));
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void LLJJL(final String str, final boolean z, final IRequestListener<Conversation> iRequestListener) {
        Conversation conversation = getConversation(str);
        if (conversation != null) {
            if (iRequestListener != null) {
                iRequestListener.onSuccess(conversation);
            }
        } else {
            ITaskCallback iTaskCallback = new ITaskCallback<Conversation>() { // from class: com.bytedance.im.core.model.ConversationListModel.5
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Conversation conversation2) {
                    boolean z2;
                    Conversation conversation3 = conversation2;
                    if (conversation3 != null) {
                        if (ConversationListModel.this.getLiveConsultBoxManager().h3() && conversation3.getConversationType() == IMEnum.ConversationType.CONSULT_CHAT && conversation3.getRole() == IMEnum.ConversationRole.USER) {
                            ConversationListModel.this.getLiveConsultBoxManager().Jh(conversation3);
                        } else if (ConversationListModel.this.getLiveUserBoxManager().h3() && conversation3.getConversationType() == IMEnum.ConversationType.CONSULT_CHAT && conversation3.getRole() == IMEnum.ConversationRole.CUSTOMER_SERVICE) {
                            ConversationListModel.this.getLiveUserBoxManager().Jh(conversation3);
                        } else if (conversation3.isThreadChat() && ImSupportThreadSettings.LIZ(ConversationListModel.this.imSdkContext)) {
                            ConversationListModel.this.getThreadConversationManager().Jh(conversation3);
                        } else {
                            if (!conversation3.isStranger() && !conversation3.isInStrangerBox()) {
                                z2 = true;
                            } else {
                                ConversationListModel.this.getStrangerManager().Jh(conversation3);
                                z2 = false;
                            }
                            if (ConversationListModel.this.getFoldGroupBoxManager().g3() && ConversationListModel.this.getFoldGroupBoxManager().Jh(conversation3)) {
                                z2 = false;
                            }
                            if ((!ConversationListModel.this.getIMClient().getOptions().enableNotDisplayConversation || !ConversationListModel.this.getNotDisplayConversationManager().Jh(conversation3)) && z2) {
                                ConversationListModel.this.o3("getConversationSyn4", conversation3);
                            }
                        }
                    }
                    if (iRequestListener != null) {
                        if (ConversationListModel.this.isPigeon()) {
                            if (conversation3 == null) {
                                IRequestListener iRequestListener2 = iRequestListener;
                                IMError iMError = IMError.LIZIZ().LIZ;
                                iMError.LIZJ = "conversation is null";
                                iRequestListener2.onFailure(iMError);
                                return;
                            }
                            iRequestListener.onSuccess(conversation3);
                            return;
                        }
                        iRequestListener.onSuccess(conversation3);
                    }
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("ConversationListModel_getConversation", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14gx
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ConversationListModel conversationListModel = this.a;
                    return conversationListModel.getIMConversationDaoReadDelegate().getIMConversationDaoDelegate().getConversation(str, true, z);
                }
            });
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void LJLLLLLL(List convShortIds, List keys, C20583315Zk c20583315Zk) {
        GetCoreExtHandler getCoreExtHandler = new GetCoreExtHandler(this.imSdkContext, c20583315Zk);
        Intrinsics.checkNotNullParameter(convShortIds, "convShortIds");
        Intrinsics.checkNotNullParameter(keys, "keys");
        if (!convShortIds.isEmpty() && !keys.isEmpty()) {
            GetConversationCoreInfoExtRequestBody.Builder builder = new GetConversationCoreInfoExtRequestBody.Builder();
            builder.ext_key(keys);
            builder.conv_short_id(convShortIds);
            GetConversationCoreInfoExtRequestBody getConversationCoreInfoExtRequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.get_conversation_core_info_ext_body(getConversationCoreInfoExtRequestBodyBuild);
            getCoreExtHandler.C3(builder2.build(), new Object[0]);
            return;
        }
        getCoreExtHandler.logw("GetCoreExtHandler convIds is empty or keys is empty");
        IMError iMError = IMError.LIZIZ().LIZ;
        iMError.LIZ = -1;
        iMError.LIZJ = "illegal param";
        getCoreExtHandler.l3(iMError);
    }

    public final void m3(Conversation conversation, String str, boolean z) {
        if (getCommonUtil().h3() && !conversation.isStranger() && !conversation.isInStrangerBox()) {
            if ((getFoldGroupBoxManager().g3() && conversation.isFolded()) || conversation.getConversationType() == IMEnum.ConversationType.CONSULT_CHAT || conversation.getConversationType() == IMEnum.ConversationType.THREAD_CHAT) {
                return;
            }
            UnReadCountHelper unReadCountHelper = getUnReadCountHelper();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleUnReadCount_");
            sb.append(str);
            unReadCountHelper.l3(conversation, StringBuilderCache.release(sb), z);
        }
    }

    public final void h3(Conversation conversation, UpdateConversationInfo updateConversationInfo, String str) {
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(updateConversationInfo.LJ);
        o3(StringBuilderCache.release(sb), conversation);
        getObserverUtils().onUpdateConversation(conversation, updateConversationInfo);
        Iterator it = ((CopyOnWriteArraySet) this.i).iterator();
        while (it.hasNext()) {
            IConversationObserver iConversationObserver = (IConversationObserver) it.next();
            if (!iConversationObserver.onUpdateConversation(conversation, updateConversationInfo)) {
                iConversationObserver.onUpdateConversation(conversation, updateConversationInfo.LJ);
            }
        }
        if (!getCommonUtil().h3() || updateConversationInfo.LIZJ) {
            if (updateConversationInfo.isBatchConversations()) {
                UnReadCountHelper unReadCountHelper = getUnReadCountHelper();
                List listAsList = Arrays.asList(updateConversationInfo.conversations);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("callbackUpdateConversation2_");
                sb2.append(str);
                unReadCountHelper.k3(StringBuilderCache.release(sb2), listAsList, true);
            } else {
                UnReadCountHelper unReadCountHelper2 = getUnReadCountHelper();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("callbackUpdateConversation_");
                sb3.append(str);
                unReadCountHelper2.l3(conversation, StringBuilderCache.release(sb3), true);
            }
        }
        IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
        HashSet<IMEnum.ConversationChangeReason> hashSet = updateConversationInfo.LJFF;
        if (hashSet != null) {
            string = hashSet.toString();
        } else {
            string = "";
        }
        iMPerfMonitor.getClass();
        iMPerfMonitor.execute("monitorObserverTime", new C20405714mC(iMPerfMonitor, "onUpdateConversation", System.currentTimeMillis(), jCurrentTimeMillis, string));
    }

    public final boolean q3(String str, Conversation conversation, StringBuffer stringBuffer) {
        boolean z;
        stringBuffer.append(str);
        stringBuffer.append("(");
        stringBuffer.append(conversation.getLastMessageOrderIndex());
        stringBuffer.append(")");
        stringBuffer.append("(");
        stringBuffer.append(conversation.getUpdatedTime());
        stringBuffer.append(")");
        Conversation conversation2 = this.a.get(str);
        if (conversation2 != null && conversation2.getUpdatedTime() > conversation.getUpdatedTime()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("replace by smaller updateTime, cid:");
            sb.append(str);
            sb.append(" t1:");
            sb.append(conversation2.getUpdatedTime());
            sb.append(" t2:");
            sb.append(conversation.getUpdatedTime());
            logi(StringBuilderCache.release(sb));
            z = false;
        } else {
            z = true;
        }
        if (conversation2 == conversation) {
            stringBuffer.append("_");
            stringBuffer.append("true");
        } else {
            stringBuffer.append("_");
            stringBuffer.append("false");
        }
        stringBuffer.append("_");
        stringBuffer.append(z);
        stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        return z;
    }

    public final void u3(final Conversation conversation, final UpdateConversationInfo updateConversationInfo, final Runnable runnable) {
        if (conversation != null && updateConversationInfo != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("processConversationUpdate cid:");
            sb.append(conversation.getConversationId());
            sb.append(", isStranger:");
            sb.append(conversation.isStranger());
            sb.append(", isInStrangerBox:");
            sb.append(conversation.isInStrangerBox());
            sb.append(", isDisplayed:");
            sb.append(conversation.isDisplayed());
            sb.append(", updateConversationInfo: ");
            sb.append(updateConversationInfo);
            logi(StringBuilderCache.release(sb));
            if (updateConversationInfo.LIZ() && !ImSdkHighFreqSqlOpt1AB.LIZ(this.imSdkContext)) {
                if (updateConversationInfo.LIZIZ) {
                    ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14mY
                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final void LLIIJI(Object obj) {
                            ConversationListModel conversationListModel = this.a;
                            Conversation conversation2 = conversation;
                            UpdateConversationInfo updateConversationInfo2 = updateConversationInfo;
                            Runnable runnable2 = runnable;
                            conversationListModel.i3(conversation2, updateConversationInfo2);
                            if (runnable2 != null) {
                                runnable2.run();
                            }
                        }
                    };
                    DbTaskParams dbTaskParams = new DbTaskParams("ConversationListModel_regulateSortOrderAndUuidAsync", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, new ITaskRunnable() { // from class: X.14eH
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            ConversationListModel conversationListModel = this.a;
                            Conversation conversation2 = conversation;
                            boolean zRegulateSortOrder = conversationListModel.getIMConversationDaoDelegate().regulateSortOrder(conversation2);
                            if (zRegulateSortOrder) {
                                conversationListModel.getIMConversationDaoDelegate().updateConversationSortOrder(conversation2.getConversationId(), conversation2.getSortOrder());
                            }
                            conversationListModel.getIMConversationDaoDelegate().updateConversationLastShowMsgUuid(conversation2, conversation2.getLastMessage());
                            return Boolean.valueOf(zRegulateSortOrder);
                        }
                    });
                    dbTaskParams.LJFF = iTaskCallback;
                    dbTaskParams.LJIIIIZZ = true;
                    executeDB(dbTaskParams);
                    return;
                }
                ITaskCallback<T> iTaskCallback2 = new ITaskCallback() { // from class: X.14mZ
                    @Override // com.bytedance.im.core.internal.task.ITaskCallback
                    public final void LLIIJI(Object obj) {
                        ConversationListModel conversationListModel = this.a;
                        Conversation conversation2 = conversation;
                        UpdateConversationInfo updateConversationInfo2 = updateConversationInfo;
                        Runnable runnable2 = runnable;
                        conversationListModel.i3(conversation2, updateConversationInfo2);
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    }
                };
                DbTaskParams dbTaskParams2 = new DbTaskParams("ConversationListModel_regulateSortOrderAsync", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, new ITaskRunnable() { // from class: X.14eG
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        ConversationListModel conversationListModel = this.a;
                        Conversation conversation2 = conversation;
                        if (conversationListModel.getIMConversationDaoDelegate().regulateSortOrder(conversation2)) {
                            return Boolean.valueOf(conversationListModel.getIMConversationDaoDelegate().updateConversationSortOrder(conversation2.getConversationId(), conversation2.getSortOrder()));
                        }
                        return Boolean.FALSE;
                    }
                });
                dbTaskParams2.LJFF = iTaskCallback2;
                executeDB(dbTaskParams2);
                return;
            }
            i3(conversation, updateConversationInfo);
            if (!ImSdkHighFreqSqlOpt1AB.LIZ(this.imSdkContext)) {
                return;
            }
            runnable.run();
            return;
        }
        runnable.run();
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void M2(List<Conversation> list, String str, TraceLog traceLog) throws JSONException {
        boolean z;
        if (list != null && !list.isEmpty()) {
            traceLog.LIZIZ("ConversationListModel_updateLoadedListToMemory", true);
            ArrayList arrayList = new ArrayList();
            for (Conversation conversation : list) {
                if ("0".equals(conversation.getConversationId())) {
                    ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.SESSION_LIST;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ConversationListModel updateLoadedListToMemory:dirty conversation,cid=");
                    sb.append(conversation.getConversationId());
                    sb.append(",shortId=");
                    sb.append(conversation.getConversationShortId());
                    logI(imsdkModuleTag, StringBuilderCache.release(sb));
                    arrayList.add(conversation);
                    IMMonitor.LJ(this.imSdkContext, "im_dirty_sync", conversation.getConversationId());
                }
            }
            if (!arrayList.isEmpty()) {
                list.removeAll(arrayList);
            }
            synchronized (this) {
                z = false;
                if (!list.isEmpty()) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("updateLoadedListToMemory");
                    stringBuffer.append(" ");
                    StringBuffer stringBuffer2 = new StringBuffer();
                    StringBuffer stringBuffer3 = new StringBuffer();
                    boolean z2 = false;
                    int i = 0;
                    for (Conversation conversation2 : list) {
                        if (conversation2 != null) {
                            String conversationId = conversation2.getConversationId();
                            boolean zIsDeleted = conversation2.isDeleted();
                            long deleteTime = conversation2.getDeleteTime();
                            if (conversation2.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT && !conversationId.contains(String.valueOf(getUid()))) {
                                stringBuffer2.append(conversationId);
                                stringBuffer2.append("_");
                                if (conversation2.getLastMessage() != null) {
                                    stringBuffer3.append(conversation2.getLastMessage().getMsgId());
                                    stringBuffer3.append("_");
                                }
                                i++;
                                z2 = true;
                            }
                            if (conversation2.getConversationType() == IMEnum.ConversationType.GROUP_CHAT && conversation2.getMember() != null && conversation2.getMember().getUid() != getUid()) {
                                stringBuffer2.append(conversationId);
                                stringBuffer2.append("_");
                                if (conversation2.getLastMessage() != null) {
                                    stringBuffer3.append(conversation2.getLastMessage().getMsgId());
                                    stringBuffer3.append("_");
                                }
                                i++;
                                z2 = true;
                            }
                            stringBuffer.append(zIsDeleted);
                            stringBuffer.append("_");
                            stringBuffer.append(deleteTime);
                            stringBuffer.append("_");
                            if (q3(conversationId, conversation2, stringBuffer)) {
                                this.a.put(conversationId, conversation2);
                            }
                        }
                    }
                    if (z2) {
                        getIMPerfMonitor().G3(i, stringBuffer2.toString(), stringBuffer3.toString());
                    }
                    HashMap map = new HashMap();
                    map.put("size", Integer.valueOf(list.size()));
                    map.put("hashCode", Integer.toHexString(hashCode()));
                    map.put("info", stringBuffer.toString());
                    logI(ImsdkModuleTag.SESSION_LIST, "ConversationListModel_insertOrUpdateConversation", map);
                }
            }
            com.bytedance.im.core.model.cache.ConversationMemoryCache conversationMemoryCache = this.a;
            Map<String, Conversation> map2 = this.b;
            conversationMemoryCache.getClass();
            Intrinsics.checkNotNullParameter(map2, "map");
            for (Map.Entry entry : ((ConcurrentHashMap) map2).entrySet()) {
                Object key = entry.getKey();
                if (key != null) {
                    conversationMemoryCache.LJ.LIZJ(key);
                    if (!conversationMemoryCache.LIZLLL.containsKey(key)) {
                        z = true;
                    }
                    conversationMemoryCache.LIZLLL.put(key, entry.getValue());
                }
            }
            if (z && conversationMemoryCache.LIZIZ < conversationMemoryCache.size()) {
                conversationMemoryCache.LIZJ();
            }
            ((ConcurrentHashMap) this.b).clear();
            if (!TextUtils.equals(str, "Init")) {
                x3(list);
            }
            MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14h8
                @Override // java.lang.Runnable
                public final void run() {
                    ConversationListModel conversationListModel = this.a;
                    if (conversationListModel.getIMClient().getOptions().enableTrimSubConversation) {
                        ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
                        boolean z3 = false;
                        try {
                            try {
                                iSQLiteDatabaseStartTransaction = conversationListModel.getIMDBProxy().startTransaction("trimClosedBcConv");
                                conversationListModel.getIMConversationMemberDaoDelegate().deleteClosedSubConvMembers();
                                conversationListModel.getIMConversationSubInfoDaoDelegate().deleteClosedSubConv();
                                z3 = true;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.mo.con42", "tri1clo3bccon8", "java/lang/Exception", ProfileManager.VERSION);
                                conversationListModel.loge("ConversationListModel trimClosedBcConv error", e);
                            }
                        } finally {
                            conversationListModel.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "trimClosedBcConv", z3);
                        }
                    }
                }
            });
        }
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final boolean N(String str, boolean z, boolean z2, List list) {
        return getUnReadCountHelper().N("expired", true, true, list);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final List<Conversation> batchGetUnreadConversationListSync(final List<String> list, final int[] iArr, int i, final int i2) {
        return (List) executeReadBlock("batchGetUnreadConversationListSync", DbType.CONV, DbExePriority.NORMAL, new ArrayList(0), new ITaskRunnable() { // from class: X.14jy
            public final /* synthetic */ int d = 1;

            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationListModel conversationListModel = this.a;
                return conversationListModel.getIMConversationDaoDelegate().batchGetUnreadConversationListSync(list, iArr, this.d, i2);
            }
        });
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final List<Conversation> getGroupListByCoreExt(String str, String str2, int i, final int i2) {
        return (List) executeReadBlock("getGroupListByCoreExt", DbType.CONV, DbExePriority.NORMAL, new ArrayList(0), new ITaskRunnable() { // from class: X.14m8
            public final /* synthetic */ String b = "a:s_group_create_type";
            public final /* synthetic */ String c = "17";
            public final /* synthetic */ int d = CameraPositionSearchWaitTime.DEFAULT;

            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationListModel conversationListModel = this.a;
                List<Conversation> groupListByCoreExt = conversationListModel.getIMConversationDaoDelegate().getGroupListByCoreExt(this.b, this.c, this.d, i2);
                for (Conversation conversation : groupListByCoreExt) {
                    conversationListModel.a.put(conversation.getConversationId(), conversation);
                }
                return groupListByCoreExt;
            }
        });
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void t0(final int i, final long j, final C1855570yHI c1855570yHI, final List list) {
        executeDB(new DbTaskParams("getConversationFromIdListAsync", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14k5
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationListModel conversationListModel = this.a;
                IRequestListener iRequestListener = c1855570yHI;
                List<String> list2 = list;
                long j2 = j;
                int i2 = i;
                conversationListModel.getClass();
                if (iRequestListener != null) {
                    if (list2 != null && !list2.isEmpty()) {
                        iRequestListener.onSuccess(conversationListModel.getIMConversationDaoDelegate().getConversationFromIdListAsync(list2, j2, i2));
                        return null;
                    }
                    IMError iMError = IMError.LIZIZ().LIZ;
                    iMError.LIZ = -1;
                    iMError.LJ = "conv id list is empty";
                    iRequestListener.onFailure(iMError);
                    return null;
                }
                return null;
            }
        }));
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final synchronized void u1(int i, long j, long j2, C1838790xqE c1838790xqE) {
        getIMHandlerCenter().getGroupConversationInfoList(i, 0, j, j2, c1838790xqE);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void createGroupConversation(int i, List<Long> list, String str, Map<String, String> map, IRequestListener<Conversation> iRequestListener) {
        getIMHandlerCenter().createGroupConversation(0, list, str, map, iRequestListener);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void getJoinedGroupList(int i, long j, long j2, SortType sortType, IPageRequestListener<List<Conversation>> iPageRequestListener) {
        getIMHandlerCenter().getJoinedGroupList(0, j, j2, sortType, iPageRequestListener);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void getOwnedGroupList(int i, long j, long j2, SortType sortType, IPageRequestListener<List<Conversation>> iPageRequestListener) {
        getIMHandlerCenter().getOwnedGroupList(0, j, j2, sortType, iPageRequestListener);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void getSpecifiedMessageList(String str, ConversationMessageListType conversationMessageListType, long j, long j2, IPageRequestListener<List<Message>> iPageRequestListener) {
        getIMHandlerCenter().getSpecifiedMessageList(str, conversationMessageListType, j, 30L, iPageRequestListener);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void LLJLLIL(int[] iArr, long j, int i, boolean z, InterfaceC20414914ng interfaceC20414914ng) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSyncing:");
        sb.append(this.o.b);
        logi(StringBuilderCache.release(sb));
        this.o.h3(iArr, j, i, z, interfaceC20414914ng);
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final List<Conversation> getGroupConversationList(final long j, long j2, final long j3, final int i, final int i2) {
        return (List) executeReadBlock("getGroupConversationList", DbType.CONV, DbExePriority.NORMAL, new ArrayList(0), new ITaskRunnable() { // from class: X.14k3
            public final /* synthetic */ long c = 0;

            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationListModel conversationListModel = this.a;
                return conversationListModel.getIMConversationDaoDelegate().getGroupConversationList(j, this.c, j3, i, i2);
            }
        });
    }

    public final void g3(List<Conversation> list, boolean z, long j, PreAsyncInfo preAsyncInfo, TraceLog traceLog) {
        String conversationId;
        Object objValueOf;
        int size = ((CopyOnWriteArraySet) this.i).size();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationListModel.afterPreAsyncConversation():observerSize=");
        sb.append(size);
        sb.append(",resultSize=");
        sb.append(list.size());
        logi(StringBuilderCache.release(sb));
        traceLog.LIZIZ("ConversationListModel_afterPreAsyncConversation", true);
        getInitCostMonitor().setFinishQueryDBTime(System.currentTimeMillis());
        if (size > 0) {
            Iterator<Conversation> it = list.iterator();
            while (it.hasNext()) {
                Conversation next = it.next();
                int iCanShowConversation = getIMClient().getBridge().canShowConversation(next);
                if (iCanShowConversation < 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ConversationListModel_afterAsyncRangeConversation:Invalid conversation,checkConversationCode=");
                    sb2.append(iCanShowConversation);
                    sb2.append(",cid=");
                    Object objValueOf2 = "null";
                    if (next == null) {
                        conversationId = "null";
                    } else {
                        conversationId = next.getConversationId();
                    }
                    sb2.append(conversationId);
                    sb2.append(",convShortId=");
                    if (next == null) {
                        objValueOf = "null";
                    } else {
                        objValueOf = Long.valueOf(next.getConversationShortId());
                    }
                    sb2.append(objValueOf);
                    sb2.append(",unreadCount=");
                    if (next != null) {
                        objValueOf2 = Long.valueOf(next.getUnreadCount());
                    }
                    sb2.append(objValueOf2);
                    logi(StringBuilderCache.release(sb2));
                    it.remove();
                }
            }
            Iterator it2 = ((CopyOnWriteArraySet) this.i).iterator();
            while (it2.hasNext()) {
                IConversationListObserver iConversationListObserver = (IConversationListObserver) it2.next();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(preAsyncInfo.LIZJ);
                sb3.append("_afterAsyncRangeConversation");
                iConversationListObserver.onQueryConversationPage(list, z, j, StringBuilderCache.release(sb3), traceLog);
            }
            getInitCostMonitor().setCallbackConvDataTime(System.currentTimeMillis());
        }
        final MsgMultiTableOptManager msgMultiTableOptManager = getMsgMultiTableOptManager();
        boolean z2 = !msgMultiTableOptManager.imSdkContext.isPigeon();
        boolean zIsMsgTableFlagUpdated = msgMultiTableOptManager.getSPUtils().isMsgTableFlagUpdated();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("notifySyncDone: ");
        sb4.append(msgMultiTableOptManager.a);
        sb4.append(", ");
        sb4.append(z2);
        sb4.append(", ");
        sb4.append(zIsMsgTableFlagUpdated);
        msgMultiTableOptManager.logi("MultiTableQueryOptManager", StringBuilderCache.release(sb4));
        if (msgMultiTableOptManager.a && z2 && !zIsMsgTableFlagUpdated) {
            DbTaskParams dbTaskParams = new DbTaskParams("MsgMultiTableOptManager_notifySyncDone", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, new ITaskRunnable() { // from class: X.14lq
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    String str;
                    MsgMultiTableOptManager msgMultiTableOptManager2 = msgMultiTableOptManager;
                    boolean zIsMsgTableFlagUpdated2 = msgMultiTableOptManager2.getSPUtils().isMsgTableFlagUpdated();
                    boolean zCanUpdateMsgTableFlag = msgMultiTableOptManager2.getIMClient().getBridge().canUpdateMsgTableFlag();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("notifySyncDone onRun: ");
                    sb5.append(MsgMultiTableOptManager.b);
                    sb5.append(", ");
                    sb5.append(msgMultiTableOptManager2.a);
                    sb5.append(", , ");
                    sb5.append(zIsMsgTableFlagUpdated2);
                    sb5.append(", ");
                    sb5.append(zCanUpdateMsgTableFlag);
                    msgMultiTableOptManager2.logi("MultiTableQueryOptManager", StringBuilderCache.release(sb5));
                    if (msgMultiTableOptManager2.a && zCanUpdateMsgTableFlag && !zIsMsgTableFlagUpdated2) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        boolean zUpdateTableFlag = msgMultiTableOptManager2.getIMMsgDaoDelegate().updateTableFlag();
                        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(msgMultiTableOptManager2.getIMPerfMonitor().imSdkContext);
                        teaEventMonitorBuilder.LIZ = "im_sdk_msg_update_flag";
                        teaEventMonitorBuilder.LIZ(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "cost_time");
                        if (zUpdateTableFlag) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        teaEventMonitorBuilder.LIZ(str, "is_success");
                        teaEventMonitorBuilder.LJ(1.0f);
                        MsgMultiTableOptManager.c = false;
                        if (zUpdateTableFlag) {
                            SPUtils sPUtils = msgMultiTableOptManager2.getSPUtils();
                            sPUtils.a.putBoolean(sPUtils.f4("msg_flag_bits_updated"), true);
                        }
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("notifySyncDone, update result: ");
                        sb6.append(zUpdateTableFlag);
                        msgMultiTableOptManager2.logi("MultiTableQueryOptManager", StringBuilderCache.release(sb6));
                        return null;
                    }
                    return null;
                }
            });
            dbTaskParams.LJIIJJI = 60000L;
            dbTaskParams.LJIIL = true;
            msgMultiTableOptManager.executeDB(dbTaskParams);
        }
        final ConCoreInfoUpdateCreatorManager conCoreInfoUpdateCreatorManager = getConCoreInfoUpdateCreatorManager();
        final SPUtils sPUtils = conCoreInfoUpdateCreatorManager.getSPUtils();
        boolean z3 = sPUtils.a.getBoolean(sPUtils.f4("con_core_info_creator_updated"), false);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("notifySyncDone, ");
        sb5.append(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        sb5.append(", ");
        sb5.append(z3);
        conCoreInfoUpdateCreatorManager.logi("ConCoreInfoUpdateCreatorManager", StringBuilderCache.release(sb5));
        if (ConCoreInfoUpdateCreatorManager.a && ConCoreInfoUpdateCreatorManager.b && !z3) {
            DbTaskParams dbTaskParams2 = new DbTaskParams("ConCoreInfoUpdateCreatorManager_notifySyncDone", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, new ITaskRunnable() { // from class: X.14m6
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ConCoreInfoUpdateCreatorManager conCoreInfoUpdateCreatorManager2 = conCoreInfoUpdateCreatorManager;
                    SPUtils sPUtils2 = sPUtils;
                    conCoreInfoUpdateCreatorManager2.getClass();
                    boolean z4 = sPUtils2.a.getBoolean(sPUtils2.f4("con_core_info_creator_updated"), false);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("notifySyncDone onRun, 10000, ");
                    sb6.append(z4);
                    conCoreInfoUpdateCreatorManager2.logi("ConCoreInfoUpdateCreatorManager", StringBuilderCache.release(sb6));
                    if (ConCoreInfoUpdateCreatorManager.a && ConCoreInfoUpdateCreatorManager.b && !z4) {
                        conCoreInfoUpdateCreatorManager2.getIMConversationCoreDaoDelegate().updateCreatorUid();
                        return null;
                    }
                    return null;
                }
            });
            dbTaskParams2.LJIIJJI = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
            dbTaskParams2.LJIIL = true;
            conCoreInfoUpdateCreatorManager.executeDB(dbTaskParams2);
        }
        getIMHandlerCenter().runInMainThread(new AnonymousClass1());
        executeDelay("monitorSDKStageCost", new ITaskRunnable() { // from class: X.14ma
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                this.a.getInitCostMonitor().monitorSDKStageCost();
                return Boolean.TRUE;
            }
        }, null, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n3(List list, List list2, List list3, List list4, TraceLog traceLog) throws JSONException {
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        Object objValueOf4;
        Object objValueOf5;
        Integer numValueOf;
        List listSubList = list;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationListModel_handlerInitConversionList:start,,totalCount=");
        Object objValueOf6 = "null";
        if (listSubList == null) {
            objValueOf = "null";
        } else {
            objValueOf = Integer.valueOf(listSubList.size());
        }
        sb.append(objValueOf);
        sb.append(",strangerBoxCount=");
        if (list2 == null) {
            objValueOf2 = "null";
        } else {
            objValueOf2 = Integer.valueOf(list2.size());
        }
        sb.append(objValueOf2);
        sb.append(",foldBoxCount=");
        if (list3 == null) {
            objValueOf3 = "null";
        } else {
            objValueOf3 = Integer.valueOf(list3.size());
        }
        sb.append(objValueOf3);
        sb.append(",notDisplayCount=");
        if (list4 == null) {
            objValueOf4 = "null";
        } else {
            objValueOf4 = Integer.valueOf(list4.size());
        }
        sb.append(objValueOf4);
        sb.append(",from=");
        sb.append("IMInitHandlerV2_3");
        logi(StringBuilderCache.release(sb));
        Integer numValueOf2 = null;
        if (getFoldGroupBoxManager().g3()) {
            FoldGroupBoxManager foldGroupBoxManager = getFoldGroupBoxManager();
            foldGroupBoxManager.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("totalCount:");
            if (list3 != null) {
                numValueOf = Integer.valueOf(list3.size());
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            foldGroupBoxManager.logd(StringBuilderCache.release(sb2));
            if (foldGroupBoxManager.g3() && list3 != null && !list3.isEmpty()) {
                foldGroupBoxManager.m3(list3);
                foldGroupBoxManager.k3("handlerInitConversionList", true);
            }
        }
        StrangerManager strangerManager = getStrangerManager();
        if (!strangerManager.getIMClient().getOptions().enableStranger) {
            strangerManager.logi("handlerInitConversionList_ignore, it is PIGEON");
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("totalCount:");
            if (list2 != null) {
                numValueOf2 = Integer.valueOf(list2.size());
            }
            sb3.append(numValueOf2);
            strangerManager.logd(StringBuilderCache.release(sb3));
            if (list2 != null && !list2.isEmpty()) {
                if (strangerManager.getIMClient().getOptions().enableStranger) {
                    if (list2.isEmpty()) {
                        strangerManager.loge("updateLoadedListToStrangerBoxMemory", "conversationList is empty");
                    } else {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            Conversation conversation = (Conversation) it.next();
                            if ("0".equals(conversation.getConversationId())) {
                                strangerManager.logw("dirty conversation");
                                IMMonitor.LJ(strangerManager.imSdkContext, "im_dirty_sync", conversation.getConversationId());
                            } else {
                                conversation.setInStrangerBox(true);
                                strangerManager.Jh(conversation);
                            }
                        }
                    }
                }
                strangerManager.LLJLL();
            }
        }
        if (getIMClient().getOptions().enableNotDisplayConversation) {
            NotDisplayConversationManager notDisplayConversationManager = getNotDisplayConversationManager();
            notDisplayConversationManager.getClass();
            if (list4 != null && !list4.isEmpty() && notDisplayConversationManager.getIMClient().getOptions().enableNotDisplayConversation) {
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    Conversation conversation2 = (Conversation) it2.next();
                    if (conversation2 != null) {
                        notDisplayConversationManager.Jh(conversation2);
                    }
                }
            }
        }
        UnReadCountHelper unReadCountHelper = getUnReadCountHelper();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("handlerInitConversionList_");
        sb4.append("IMInitHandlerV2_3");
        unReadCountHelper.k3(StringBuilderCache.release(sb4), listSubList, false);
        int i = getIMClient().getOptions().firstLoadConversationCount;
        if (listSubList != null && !listSubList.isEmpty()) {
            if (i > 0 && listSubList.size() > i) {
                y3(listSubList);
                listSubList = listSubList.subList(0, i);
            }
            M2(listSubList, "Init", traceLog);
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("ConversationListModel_handlerInitConversionList:before notify,,totalCount=");
        if (listSubList == null) {
            objValueOf5 = "null";
        } else {
            objValueOf5 = Integer.valueOf(listSubList.size());
        }
        sb5.append(objValueOf5);
        sb5.append(",observerSize=");
        sb5.append(((CopyOnWriteArraySet) this.i).size());
        sb5.append(",limit=");
        sb5.append(i);
        sb5.append(",notDisplayCount=");
        if (list4 != null) {
            objValueOf6 = Integer.valueOf(list4.size());
        }
        sb5.append(objValueOf6);
        sb5.append(",from=");
        sb5.append("IMInitHandlerV2_3");
        logi(StringBuilderCache.release(sb5));
        if (!((CopyOnWriteArraySet) this.i).isEmpty()) {
            Iterator it3 = ((CopyOnWriteArraySet) this.i).iterator();
            while (it3.hasNext()) {
                ((IConversationListObserver) it3.next()).onQueryConversationPage(listSubList, true, -1L, "handlerInitConversionList", traceLog);
            }
        }
        getUnReadCountHelper().o3("handlerInitConversionList");
    }

    @Override // com.bytedance.im.core.model.IConversationListModel
    public final void B2(String str, long j, MessageDirection messageDirection, int i, C20434214qn c20434214qn, Function1 function1) {
        if (isPigeon()) {
            return;
        }
        LoadMessageHandler loadMessageHandler = new LoadMessageHandler(this.imSdkContext, c20434214qn);
        LoadMessageMetrics loadMessageMetrics = loadMessageHandler.e;
        if (loadMessageMetrics != null) {
            loadMessageMetrics.LJIILIIL = true;
        }
        loadMessageHandler.f = function1;
        loadMessageHandler.G3(null, 0, str, j, messageDirection, 0L, i);
    }
}
