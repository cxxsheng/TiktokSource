package com.bytedance.im.core.internal.utils;

import X.C20405714mC;
import X.C20432514qW;
import X.InterfaceC20383014iX;
import X.InterfaceC20387714jI;
import X.InterfaceC20389014jV;
import X.InterfaceC20408214mb;
import X.InterfaceC20408514me;
import X.InterfaceC20412414nH;
import X.InterfaceC20413014nN;
import X.InterfaceC20413114nO;
import X.InterfaceC20414714ne;
import X.InterfaceC561010Lse;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.InitObserver;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkSendMsgZTAuthCacheAB;
import com.bytedance.im.core.internal.link.handler.GetConfigHandler;
import com.bytedance.im.core.internal.link.handler.conversation.PullConversationInfoListHandler;
import com.bytedance.im.core.internal.link.handler.msg.DeleteMsgHandler;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.task_manage.task_checker.InitFetchConvKvTaskExistChecker;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationBaseInfo;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.DeleteMsgRequest;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.IP2PMessageObserver;
import com.bytedance.im.core.model.IReadInfoUpdateListener;
import com.bytedance.im.core.model.ISimpleMessageObserver;
import com.bytedance.im.core.model.LeakMsgPreContinueInfo;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.im.core.model.UnusedUnencryptedDbClearManager;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.WaitDelMessageManager;
import com.bytedance.im.core.model.cache.SendMsgZTAuthCacheManager;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.utils.IHostUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class ObserverUtils extends MultiInstanceBaseObject implements IObserverUtils {
    public InterfaceC561010Lse a;
    public final Map<String, List<IConversationObserver>> b;
    public final Map<String, List<IMessageObserver>> c;
    public final Map<String, CopyOnWriteArraySet<InterfaceC20389014jV>> d;
    public final Set<IMessageObserver> e;
    public final Set<IConversationObserver> f;
    public final Set<InterfaceC20413014nN> g;
    public final Set<InterfaceC20413114nO> h;
    public final Set<IP2PMessageObserver> i;
    public final Set<InterfaceC20387714jI> j;
    public final Set<InterfaceC20414714ne> k;
    public final Map<String, List<InterfaceC20383014iX>> l;

    /* renamed from: m, reason: collision with root package name */
    public final Set<IReadInfoUpdateListener> f7858m;
    public final Set<InterfaceC20412414nH> n;
    public boolean o;

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void H0() {
        this.a = null;
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void LLZZJLIL(InterfaceC561010Lse interfaceC561010Lse) {
        this.a = interfaceC561010Lse;
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void LLJZIJLIL(C20432514qW c20432514qW) {
        ((CopyOnWriteArraySet) this.h).remove(c20432514qW);
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void R1(InterfaceC20414714ne interfaceC20414714ne) {
        ((CopyOnWriteArraySet) this.k).remove(interfaceC20414714ne);
    }

    /* renamed from: com.bytedance.im.core.internal.utils.ObserverUtils$16, reason: invalid class name */
    public class AnonymousClass16 implements InterfaceC20408514me<IMessageObserver> {
        public final /* synthetic */ int LIZ;
        public final /* synthetic */ Message LIZIZ;

        @Override // X.InterfaceC20408514me
        public final void invoke(IMessageObserver iMessageObserver) {
            iMessageObserver.onAddMessage(this.LIZ, this.LIZIZ);
        }

        public AnonymousClass16(ObserverUtils observerUtils, int i, Message message) {
            this.LIZ = i;
            this.LIZIZ = message;
        }
    }

    /* renamed from: com.bytedance.im.core.internal.utils.ObserverUtils$4, reason: invalid class name */
    public class AnonymousClass4 implements InterfaceC20408514me<IConversationObserver> {
        public final /* synthetic */ Conversation LIZ;
        public final /* synthetic */ int LIZIZ;

        @Override // X.InterfaceC20408514me
        public final void invoke(IConversationObserver iConversationObserver) {
            iConversationObserver.onUpdateConversation(this.LIZ, this.LIZIZ);
        }

        public AnonymousClass4(ObserverUtils observerUtils, Conversation conversation, int i) {
            this.LIZ = conversation;
            this.LIZIZ = i;
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void LJZI(InterfaceC20387714jI interfaceC20387714jI) {
        if (interfaceC20387714jI != null) {
            ((CopyOnWriteArraySet) this.j).remove(interfaceC20387714jI);
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void LLIZLLLIL(InterfaceC20387714jI interfaceC20387714jI) {
        if (interfaceC20387714jI != null) {
            ((CopyOnWriteArraySet) this.j).add(interfaceC20387714jI);
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void LLLLLJIL(InterfaceC20413114nO interfaceC20413114nO) {
        if (interfaceC20413114nO != null) {
            ((CopyOnWriteArraySet) this.h).add(interfaceC20413114nO);
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void W2(InterfaceC20414714ne interfaceC20414714ne) {
        if (interfaceC20414714ne != null) {
            ((CopyOnWriteArraySet) this.k).add(interfaceC20414714ne);
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void c2(IP2PMessageObserver iP2PMessageObserver) {
        if (iP2PMessageObserver != null) {
            ((CopyOnWriteArraySet) this.i).remove(iP2PMessageObserver);
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void registerGlobal(IMessageObserver iMessageObserver) {
        if (iMessageObserver != null) {
            ((CopyOnWriteArraySet) this.e).add(iMessageObserver);
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void registerP2PMessageObserver(IP2PMessageObserver iP2PMessageObserver) {
        if (iP2PMessageObserver != null) {
            ((CopyOnWriteArraySet) this.i).add(iP2PMessageObserver);
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void registerReadInfoUpdateListeners(IReadInfoUpdateListener iReadInfoUpdateListener) {
        if (iReadInfoUpdateListener != null) {
            ((CopyOnWriteArraySet) this.f7858m).add(iReadInfoUpdateListener);
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void k2(IMessageObserver iMessageObserver) {
        if (iMessageObserver != null && ((CopyOnWriteArraySet) this.e).contains(iMessageObserver)) {
            ((CopyOnWriteArraySet) this.e).remove(iMessageObserver);
        }
    }

    public final void onAddMembers(final List<Member> list) {
        if (!list.isEmpty()) {
            h3(list.get(0).getConversationId(), new InterfaceC20408514me<IConversationObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.12
                @Override // X.InterfaceC20408514me
                public final void invoke(IConversationObserver iConversationObserver) {
                    iConversationObserver.onAddMembers(list);
                }
            });
        }
    }

    public final void onCreateConversation(final Conversation conversation) {
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId())) {
            h3(conversation.getConversationId(), new InterfaceC20408514me<IConversationObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.7
                @Override // X.InterfaceC20408514me
                public final void invoke(IConversationObserver iConversationObserver) {
                    iConversationObserver.onCreateConversation(conversation);
                }
            });
        }
    }

    public final void onDissolveConversation(final Conversation conversation) {
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId())) {
            h3(conversation.getConversationId(), new InterfaceC20408514me<IConversationObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.8
                @Override // X.InterfaceC20408514me
                public final void invoke(IConversationObserver iConversationObserver) {
                    iConversationObserver.onDissolveConversation(conversation);
                }
            });
        }
    }

    public final void onLeaveConversation(final Conversation conversation) {
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId())) {
            h3(conversation.getConversationId(), new InterfaceC20408514me<IConversationObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.9
                @Override // X.InterfaceC20408514me
                public final void invoke(IConversationObserver iConversationObserver) {
                    iConversationObserver.onLeaveConversation(conversation);
                }
            });
        }
    }

    public final void onRecallMessage(final Message message) {
        if (message != null && !TextUtils.isEmpty(message.getConversationId())) {
            j3(message.getConversationId(), new InterfaceC20408514me<IMessageObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.24
                @Override // X.InterfaceC20408514me
                public final void invoke(IMessageObserver iMessageObserver) {
                    iMessageObserver.onRecallMessage(message);
                }
            });
        }
    }

    public final void onRemoveMembers(final List<Member> list) {
        if (!list.isEmpty()) {
            h3(list.get(0).getConversationId(), new InterfaceC20408514me<IConversationObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.13
                @Override // X.InterfaceC20408514me
                public final void invoke(IConversationObserver iConversationObserver) {
                    iConversationObserver.onRemoveMembers(list);
                }
            });
        }
    }

    public final void onTopMessageUpdate(final Conversation conversation) {
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId())) {
            h3(conversation.getConversationId(), new InterfaceC20408514me<IConversationObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.6
                @Override // X.InterfaceC20408514me
                public final void invoke(IConversationObserver iConversationObserver) {
                    iConversationObserver.onTopMessageUpdate(conversation);
                }
            });
        }
    }

    public final void onUpdateMembers(final List<Member> list) {
        if (list != null && !list.isEmpty()) {
            h3(list.get(0).getConversationId(), new InterfaceC20408514me<IConversationObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.11
                @Override // X.InterfaceC20408514me
                public final void invoke(IConversationObserver iConversationObserver) {
                    iConversationObserver.onUpdateMembers(list);
                }
            });
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void unregisterReadInfoUpdateListeners(IReadInfoUpdateListener iReadInfoUpdateListener) {
        if (iReadInfoUpdateListener != null && ((CopyOnWriteArraySet) this.f7858m).contains(iReadInfoUpdateListener)) {
            ((CopyOnWriteArraySet) this.f7858m).remove(iReadInfoUpdateListener);
        }
    }

    public final void m2(final Conversation conversation) {
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId())) {
            String conversationId = conversation.getConversationId();
            InterfaceC20408514me<InterfaceC20389014jV> interfaceC20408514me = new InterfaceC20408514me<InterfaceC20389014jV>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.29
                @Override // X.InterfaceC20408514me
                public final void invoke(InterfaceC20389014jV interfaceC20389014jV) {
                    interfaceC20389014jV.m2(conversation);
                }
            };
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((ConcurrentHashMap) this.d).get(conversationId);
            if (copyOnWriteArraySet != null && !copyOnWriteArraySet.isEmpty()) {
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next != null) {
                        interfaceC20408514me.invoke(next);
                    }
                }
            }
        }
    }

    public final void onDelMessage(final Message message) {
        if (message != null && !TextUtils.isEmpty(message.getConversationId())) {
            j3(message.getConversationId(), new InterfaceC20408514me<IMessageObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.19
                @Override // X.InterfaceC20408514me
                public final void invoke(IMessageObserver iMessageObserver) {
                    iMessageObserver.onDelMessage(message);
                }
            });
            SendMsgCache sendMsgCache = getSendMsgCache();
            sendMsgCache.getClass();
            if (!TextUtils.isEmpty(message.getUuid())) {
                sendMsgCache.a.remove(message.getUuid());
            }
        }
    }

    public ObserverUtils(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        this.d = new ConcurrentHashMap();
        this.e = new CopyOnWriteArraySet();
        this.f = new CopyOnWriteArraySet();
        this.g = new CopyOnWriteArraySet();
        this.h = new CopyOnWriteArraySet();
        this.i = new CopyOnWriteArraySet();
        this.j = new CopyOnWriteArraySet();
        this.k = new CopyOnWriteArraySet();
        this.l = new ConcurrentHashMap();
        this.f7858m = new CopyOnWriteArraySet();
        this.n = new CopyOnWriteArraySet();
    }

    public final void m3(int i) {
        int length;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInitEnd:");
        sb.append(i);
        logi(StringBuilderCache.release(sb));
        InitObserver initObserver = getIMClient().getInitObserver();
        if (initObserver != null) {
            initObserver.onInboxInitEnd(i);
        }
        getTaskCheckerManager().k.LIZ(Integer.valueOf(i));
        int size = ((ConcurrentSkipListSet) getTaskCheckerManager().k.LIZ).size();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getCommonUtil().getInboxCount(): ");
        int[] iArrC1 = getCommonUtil().c1();
        int length2 = 0;
        if (iArrC1 == null) {
            length = 0;
        } else {
            length = iArrC1.length;
        }
        sb2.append(length);
        sb2.append(" getWaitChecker().sInitEndInboxSet.size(): ");
        sb2.append(size);
        logi(StringBuilderCache.release(sb2));
        int[] iArrC12 = getCommonUtil().c1();
        if (iArrC12 != null) {
            length2 = iArrC12.length;
        }
        if (length2 == size) {
            logi("all inbox init end");
            if (initObserver != null) {
                initObserver.onInitEnd();
            }
            new GetConfigHandler(this.imSdkContext, new IRequestListener<Void>() { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.30
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    ObserverUtils.this.getRepairManager().k3();
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Void r2) {
                    ObserverUtils.this.getRepairManager().k3();
                }
            }).F3();
        }
        getRollbackMsgManager().onInitEnd();
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        if (ImSdkSendMsgZTAuthCacheAB.LIZ(context).LJ()) {
            ((SendMsgZTAuthCacheManager) getInstance(SendMsgZTAuthCacheManager.class)).init();
        }
        ((UnusedUnencryptedDbClearManager) getInstance(UnusedUnencryptedDbClearManager.class)).g3();
    }

    public final void i3(final int i) {
        int length;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleInitMessageEnd:");
        sb.append(i);
        logi(StringBuilderCache.release(sb));
        InitObserver initObserver = getIMClient().getInitObserver();
        if (initObserver != null) {
            initObserver.onInboxInitMessageEnd(i);
        }
        getTaskCheckerManager().j.LIZ(Integer.valueOf(i));
        int[] iArrC1 = getCommonUtil().c1();
        if (iArrC1 == null) {
            length = 0;
        } else {
            length = iArrC1.length;
        }
        if (length == ((ConcurrentSkipListSet) getTaskCheckerManager().j.LIZ).size()) {
            logi("all inbox message init end");
            if (initObserver != null) {
                initObserver.onInitMessageEnd();
            }
            this.o = true;
        }
        getRetryMessageCenter().k3();
        execute("ObserverUtils_handleInitMessageEnd", new ITaskRunnable() { // from class: X.14g5
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                List list;
                ObserverUtils observerUtils = this.a;
                int i2 = i;
                InitFetchConvKvTaskExistChecker initFetchConvKvTaskExistChecker = observerUtils.getTaskCheckerManager().i;
                Integer numValueOf = Integer.valueOf(i2);
                if (((ConcurrentHashMap) initFetchConvKvTaskExistChecker.LIZ).containsKey(numValueOf) && (list = (List) ((ConcurrentHashMap) initFetchConvKvTaskExistChecker.LIZ).get(numValueOf)) != null && !list.isEmpty()) {
                    return null;
                }
                observerUtils.m3(i2);
                return null;
            }
        }, null, getExecutorFactory().LLIILII());
        SPUtils sPUtils = getSPUtils();
        if (sPUtils.a.getBoolean(sPUtils.f4("sync_core_and_setting_info"), false)) {
            final ConversationListModel conversationListModel = getConversationListModel();
            conversationListModel.getClass();
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14el
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ConversationListModel conversationListModel2 = conversationListModel;
                    Map<String, Pair<Long, Integer>> topConversation = conversationListModel2.getIMConversationDaoDelegate().getTopConversation(conversationListModel2.getIMClient().getOptions().fixConvMergeNum);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("dirtyConMap: ");
                    sb2.append(topConversation);
                    conversationListModel2.logi(StringBuilderCache.release(sb2));
                    if (topConversation.isEmpty()) {
                        SPUtils sPUtils2 = conversationListModel2.getSPUtils();
                        sPUtils2.a.putBoolean(sPUtils2.f4("sync_core_and_setting_info"), false);
                        return null;
                    }
                    return topConversation;
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14dt
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    final ConversationListModel conversationListModel2 = conversationListModel;
                    Map map = (Map) obj;
                    conversationListModel2.getClass();
                    ArrayList arrayList = new ArrayList();
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            arrayList.add(new ConversationBaseInfo((String) entry.getKey(), ((Long) ((Pair) entry.getValue()).first).longValue(), ((Integer) ((Pair) entry.getValue()).second).intValue()));
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("conBaseInfoList: ");
                        sb2.append(arrayList.size());
                        conversationListModel2.logi(StringBuilderCache.release(sb2));
                        new PullConversationInfoListHandler(conversationListModel2.imSdkContext, new IRequestListener<List<Conversation>>() { // from class: com.bytedance.im.core.model.ConversationListModel.6
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                ConversationListModel conversationListModel3 = ConversationListModel.this;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("getConversationInfo onFailure: ");
                                sb3.append(iMError);
                                conversationListModel3.loge(StringBuilderCache.release(sb3));
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(List<Conversation> list) {
                                int size;
                                List<Conversation> list2 = list;
                                ConversationListModel conversationListModel3 = ConversationListModel.this;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("result: ");
                                if (list2 != null) {
                                    size = list2.size();
                                } else {
                                    size = 0;
                                }
                                sb3.append(size);
                                conversationListModel3.logi(StringBuilderCache.release(sb3));
                                SPUtils sPUtils2 = ConversationListModel.this.getSPUtils();
                                sPUtils2.a.putBoolean(sPUtils2.f4("sync_core_and_setting_info"), false);
                            }
                        }).F3(0, arrayList);
                    }
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("IMNormalConversationDao_getConversationInfo", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            conversationListModel.executeDB(dbTaskParams);
        }
        if (!getCommonUtil().isStrangerSyncOptimization() && getSPUtils().O3() != 0) {
            getSPUtils().S4(0L);
            getSPUtils().R4(0L);
        }
        CommonUtil commonUtil = getCommonUtil();
        commonUtil.execute("CommonUtil_mergeAll", commonUtil.a, null, commonUtil.getExecutorFactory().LLIILII());
        getLabelManager().F2(0, "handleInitMessageEnd");
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        aBSettingsManager.getClass();
        int iLIZIZ = ABSettingsManager.LIZIZ(context, "im_sdk_manual_check_conversation", 0, true);
        SPUtils sPUtils2 = getSPUtils();
        if (iLIZIZ > sPUtils2.a.getInt(sPUtils2.f4("sync_core_and_setting_info"), 0)) {
            SPUtils sPUtils3 = getSPUtils();
            IMSdkContext context2 = this.imSdkContext;
            Intrinsics.checkNotNullParameter(context2, "context");
            aBSettingsManager.getClass();
            sPUtils3.a.putInt(sPUtils3.f4("sync_core_and_setting_info"), ABSettingsManager.LIZIZ(context2, "im_sdk_manual_check_conversation", 0, true));
        }
        getIMClient().checkRecover();
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void a3(String str, InterfaceC20383014iX interfaceC20383014iX) {
        List list = (List) ((ConcurrentHashMap) this.l).get(str);
        if (list != null) {
            list.remove(interfaceC20383014iX);
        }
    }

    public final void n3(String str, final List<Message> list) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        j3(str, new InterfaceC20408514me<IMessageObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.20
            @Override // X.InterfaceC20408514me
            public final void invoke(IMessageObserver iMessageObserver) {
                iMessageObserver.onLoadMsgByIndexV2(list);
            }
        });
    }

    public final void o3(String str, final List<Message> list) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        j3(str, new InterfaceC20408514me<IMessageObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.22
            @Override // X.InterfaceC20408514me
            public final void invoke(IMessageObserver iMessageObserver) {
                iMessageObserver.onLoadNewer(list, true);
            }
        });
    }

    public final void onClearMessage(final String str, boolean z) {
        final boolean z2 = true;
        j3(str, new InterfaceC20408514me<IMessageObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.25
            @Override // X.InterfaceC20408514me
            public final void invoke(IMessageObserver iMessageObserver) {
                iMessageObserver.onClearMessage(str, z2);
            }
        });
    }

    public final void onLoadMember2(final String str, final List<Member> list) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        h3(str, new InterfaceC20408514me<IConversationObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.10
            @Override // X.InterfaceC20408514me
            public final void invoke(IConversationObserver iConversationObserver) {
                iConversationObserver.onLoadMember2(str, list);
            }
        });
    }

    public final void p3(String str, final List<Message> list) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        j3(str, new InterfaceC20408514me<IMessageObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.21
            @Override // X.InterfaceC20408514me
            public final void invoke(IMessageObserver iMessageObserver) {
                IMessageObserver iMessageObserver2 = iMessageObserver;
                iMessageObserver2.onLoadFrom("from_net");
                iMessageObserver2.onLoadOlder(list, true);
            }
        });
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void E0(String str, IMessageObserver iMessageObserver) {
        List list;
        if (str != null && !str.isEmpty() && (list = (List) ((ConcurrentHashMap) this.c).get(str)) != null) {
            list.remove(iMessageObserver);
            ((ConcurrentHashMap) this.c).put(str, list);
        }
    }

    public final void LJJLIIIJILLIZJL(String str, IConversationObserver iConversationObserver) {
        List list;
        if (str != null && !str.isEmpty() && (list = (List) ((ConcurrentHashMap) this.b).get(str)) != null) {
            list.remove(iConversationObserver);
            ((ConcurrentHashMap) this.b).put(str, list);
        }
    }

    public final void onDeleteConversation(final Conversation conversation, final DeleteConversationInfo deleteConversationInfo) {
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId())) {
            h3(conversation.getConversationId(), new InterfaceC20408514me<IConversationObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.1
                @Override // X.InterfaceC20408514me
                public final void invoke(IConversationObserver iConversationObserver) {
                    iConversationObserver.onDeleteConversation(conversation, deleteConversationInfo);
                }
            });
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void onInsertOrUpdate(final List<Member> list, final int i) {
        if (list != null && !list.isEmpty()) {
            InterfaceC20408514me<InterfaceC561010Lse> interfaceC20408514me = new InterfaceC20408514me<InterfaceC561010Lse>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.28
                @Override // X.InterfaceC20408514me
                public final void invoke(InterfaceC561010Lse interfaceC561010Lse) {
                    interfaceC561010Lse.onInsertOrUpdate(list, i);
                }
            };
            InterfaceC561010Lse interfaceC561010Lse = this.a;
            if (interfaceC561010Lse != null) {
                interfaceC20408514me.invoke(interfaceC561010Lse);
            }
        }
    }

    public final void onSendMessageAsyncResp(final Message message, final boolean z) {
        if (message != null && !TextUtils.isEmpty(message.getConversationId())) {
            j3(message.getConversationId(), new InterfaceC20408514me<IMessageObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.15
                @Override // X.InterfaceC20408514me
                public final void invoke(IMessageObserver iMessageObserver) {
                    iMessageObserver.onSendMessageAsyncResp(message, z);
                }
            });
        }
    }

    public final void onSendModifyPropertyMsg(final int i, final ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
        if (modifyMsgPropertyMsg != null && !TextUtils.isEmpty(modifyMsgPropertyMsg.getConversationId())) {
            j3(modifyMsgPropertyMsg.getConversationId(), new InterfaceC20408514me<IMessageObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.26
                @Override // X.InterfaceC20408514me
                public final void invoke(IMessageObserver iMessageObserver) {
                    iMessageObserver.onSendModifyPropertyMsg(i, modifyMsgPropertyMsg);
                }
            });
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void onUpdateConversation(final Conversation conversation, final UpdateConversationInfo updateConversationInfo) {
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId())) {
            g3(conversation.getConversationId(), new InterfaceC20408214mb<IConversationObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.3
                @Override // X.InterfaceC20408214mb
                public final boolean LIZ(IConversationObserver iConversationObserver) {
                    return iConversationObserver.onUpdateConversation(conversation, updateConversationInfo);
                }

                @Override // X.InterfaceC20408214mb
                public final void LIZIZ(IConversationObserver iConversationObserver) {
                    iConversationObserver.onUpdateConversation(conversation, updateConversationInfo.getOldReason());
                }
            });
        }
    }

    public final void onUpdateConversationInternal(final Conversation conversation, int i) {
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId())) {
            final int i2 = 11;
            h3(conversation.getConversationId(), new InterfaceC20408514me<IConversationObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.5
                @Override // X.InterfaceC20408514me
                public final void invoke(IConversationObserver iConversationObserver) {
                    iConversationObserver.onUpdateConversationInternal(conversation, i2);
                }
            });
        }
    }

    public final void onUpdateStrangerConversation(final Conversation conversation, final UpdateConversationInfo updateConversationInfo) {
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId())) {
            g3(conversation.getConversationId(), new InterfaceC20408214mb<IConversationObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.2
                @Override // X.InterfaceC20408214mb
                public final void LIZIZ(IConversationObserver iConversationObserver) {
                    iConversationObserver.onUpdateStrangerConversation(conversation, updateConversationInfo);
                }

                @Override // X.InterfaceC20408214mb
                public final boolean LIZ(IConversationObserver iConversationObserver) {
                    iConversationObserver.onUpdateStrangerConversation(conversation, updateConversationInfo);
                    return true;
                }
            });
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void LJJLIIIIJ(String str, ShareMergeViewModel shareMergeViewModel) {
        List copyOnWriteArrayList = (List) ((ConcurrentHashMap) this.l).get(str);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
        }
        if (!copyOnWriteArrayList.contains(shareMergeViewModel)) {
            copyOnWriteArrayList.add(shareMergeViewModel);
        }
        ((ConcurrentHashMap) this.l).put(str, copyOnWriteArrayList);
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void T1(String str, IMessageObserver iMessageObserver) {
        List copyOnWriteArrayList = (List) ((ConcurrentHashMap) this.c).get(str);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
        }
        if (!copyOnWriteArrayList.contains(iMessageObserver)) {
            copyOnWriteArrayList.add(iMessageObserver);
        }
        ((ConcurrentHashMap) this.c).put(str, copyOnWriteArrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h3(String str, InterfaceC20408514me<IConversationObserver> interfaceC20408514me) {
        List list = (List) ((ConcurrentHashMap) this.b).get(str);
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                interfaceC20408514me.invoke(list.get(i));
            }
        }
        Iterator it = ((CopyOnWriteArraySet) this.f).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null) {
                interfaceC20408514me.invoke(next);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j3(String str, InterfaceC20408514me<IMessageObserver> interfaceC20408514me) {
        List list = (List) ((ConcurrentHashMap) this.c).get(str);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                interfaceC20408514me.invoke(it.next());
            }
        }
        Iterator it2 = ((CopyOnWriteArraySet) this.e).iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (next != null) {
                interfaceC20408514me.invoke(next);
            }
        }
    }

    public final void onUpdateMessage(final List<Message> list, final int i) {
        if (list != null && !list.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            j3(list.get(0).getConversationId(), new InterfaceC20408514me<IMessageObserver>() { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.23
                @Override // X.InterfaceC20408514me
                public final void invoke(IMessageObserver iMessageObserver) {
                    IMessageObserver iMessageObserver2 = iMessageObserver;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    iMessageObserver2.onUpdateMessage(list, i);
                    IHostUtils iHostUtilsLJII = ObserverUtils.this.imSdkContext.LJII();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("observer=");
                    sb.append(iMessageObserver2);
                    sb.append(" cost=");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                    iHostUtilsLJII.monitorMainThreadOp("ObserverUtils_updateMessageInner", StringBuilderCache.release(sb));
                }
            });
            IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
            iMPerfMonitor.getClass();
            iMPerfMonitor.execute("monitorObserverTime", new C20405714mC(iMPerfMonitor, "onUpdateMessage", System.currentTimeMillis(), jCurrentTimeMillis, ""));
        }
    }

    public final void LJJLIL(String str, IConversationObserver iConversationObserver) {
        List copyOnWriteArrayList = (List) ((ConcurrentHashMap) this.b).get(str);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
        }
        if (!copyOnWriteArrayList.contains(iConversationObserver)) {
            int i = 0;
            while (i < copyOnWriteArrayList.size() && (copyOnWriteArrayList.get(i) == null || iConversationObserver.getSortSeq() >= ((IConversationObserver) copyOnWriteArrayList.get(i)).getSortSeq())) {
                i++;
            }
            copyOnWriteArrayList.add(i, iConversationObserver);
        }
        ((ConcurrentHashMap) this.b).put(str, copyOnWriteArrayList);
    }

    public final void g3(String str, InterfaceC20408214mb<IConversationObserver> interfaceC20408214mb) {
        List list = (List) ((ConcurrentHashMap) this.b).get(str);
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                if (!interfaceC20408214mb.LIZ((IConversationObserver) list.get(i))) {
                    interfaceC20408214mb.LIZIZ((IConversationObserver) list.get(i));
                }
            }
        }
        Iterator it = ((CopyOnWriteArraySet) this.f).iterator();
        while (it.hasNext()) {
            IConversationObserver iConversationObserver = (IConversationObserver) it.next();
            if (iConversationObserver != null && !interfaceC20408214mb.LIZ(iConversationObserver)) {
                interfaceC20408214mb.LIZIZ(iConversationObserver);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.14jb, com.bytedance.im.core.mi.MultiInstanceBaseObject, java.lang.Object] */
    public final void l3(boolean z, boolean z2) {
        if (z2) {
            getWaitDelConversationManager().h3(z);
            WaitDelMessageManager waitDelMessageManager = getWaitDelMessageManager();
            if (waitDelMessageManager.c == null) {
                waitDelMessageManager.loge("WaitDelCon trigger, store null");
            } else if (SystemClock.uptimeMillis() - waitDelMessageManager.b <= 30000) {
                waitDelMessageManager.loge("WaitDelCon trigger, time limit");
            } else {
                waitDelMessageManager.b = SystemClock.uptimeMillis();
                ?? r0 = waitDelMessageManager.c;
                Intrinsics.checkNotNull(r0);
                Map<Long, DeleteMsgRequest> mapTrigger = r0.trigger();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("WaitDelCon trigger, map:");
                sb.append(mapTrigger.size());
                sb.append(", mode:");
                sb.append(waitDelMessageManager.a);
                waitDelMessageManager.logi(StringBuilderCache.release(sb));
                for (Map.Entry<Long, DeleteMsgRequest> entry : mapTrigger.entrySet()) {
                    long jLongValue = entry.getKey().longValue();
                    DeleteMsgRequest value = entry.getValue();
                    if (value == null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("WaitDelCon trigger, invalid request, msgId:");
                        sb2.append(jLongValue);
                        waitDelMessageManager.loge(StringBuilderCache.release(sb2));
                    } else {
                        DeleteMsgHandler deleteMsgHandler = new DeleteMsgHandler(waitDelMessageManager.imSdkContext, value.isStranger, null);
                        deleteMsgHandler.d = value.isStranger;
                        deleteMsgHandler.g = value.retryTimes.intValue();
                        deleteMsgHandler.f = value.userDelTime.longValue();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("DeleteMsgHandlerretryDeleteReq, cid:");
                        sb3.append(value.conversationId);
                        sb3.append(", retryTimes:");
                        sb3.append(deleteMsgHandler.g);
                        sb3.append(", userDelTime:");
                        sb3.append(deleteMsgHandler.f);
                        deleteMsgHandler.logi(StringBuilderCache.release(sb3));
                        if (value.isStranger) {
                            RequestBody.Builder builder = new RequestBody.Builder();
                            builder.delete_stranger_message_body(value.toStrangeMsgReqBody());
                            deleteMsgHandler.B3(value.inboxType.intValue(), builder.build(), new Object[0]);
                        } else {
                            RequestBody.Builder builder2 = new RequestBody.Builder();
                            builder2.delete_message_body(value.toMsgReqBody());
                            deleteMsgHandler.B3(value.inboxType.intValue(), builder2.build(), new Object[0]);
                        }
                    }
                }
            }
        }
        getBridge().onGlobalMsgPulled(z, z2);
    }

    public final void k3(Message message, CommandMessage commandMessage, int i) {
        Iterator it = ((CopyOnWriteArraySet) this.n).iterator();
        while (it.hasNext()) {
            ((InterfaceC20412414nH) it.next()).LIZ(message, commandMessage, i);
        }
    }

    public final void onGetModifyPropertyMsg(final Message message, final Map<String, List<LocalPropertyItem>> map, final Map<String, List<LocalPropertyItem>> map2) {
        if (message != null && !TextUtils.isEmpty(message.getConversationId())) {
            j3(message.getConversationId(), new InterfaceC20408514me<IMessageObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.27
                @Override // X.InterfaceC20408514me
                public final void invoke(IMessageObserver iMessageObserver) {
                    iMessageObserver.onGetModifyPropertyMsg(message, map, map2);
                }
            });
        }
    }

    @Override // com.bytedance.im.core.internal.utils.IObserverUtils
    public final void onSendMessage(final int i, final Message message, final SendMsgMetrics sendMsgMetrics) {
        if (message != null && !TextUtils.isEmpty(message.getConversationId())) {
            j3(message.getConversationId(), new InterfaceC20408514me<IMessageObserver>(this) { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.14
                @Override // X.InterfaceC20408514me
                public final void invoke(IMessageObserver iMessageObserver) {
                    iMessageObserver.onSendMessage(i, message, sendMsgMetrics);
                }
            });
        }
    }

    public final void onGetMessage(List<Message> list, final int i, final ReceiveMsgExtra receiveMsgExtra) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null && !list.isEmpty()) {
            final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            for (Message message : list) {
                if (message != null && message.getSvrStatus() == 0) {
                    copyOnWriteArrayList.add(message);
                }
            }
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            String conversationId = list.get(0).getConversationId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startOnGetMessage_msgSource=");
            sb.append(i);
            sb.append("_convId=");
            sb.append(conversationId);
            sb.append("_originSize=");
            sb.append(list.size());
            sb.append("_filteredMsgIdList=");
            sb.append(LeakMsgPreContinueInfo.g3(copyOnWriteArrayList));
            logi(StringBuilderCache.release(sb));
            String str = "onGetMessage";
            if (i == 7) {
                List list2 = (List) ((ConcurrentHashMap) this.c).get(conversationId);
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        try {
                            ((ISimpleMessageObserver) it.next()).onGetMessage(copyOnWriteArrayList, i, receiveMsgExtra);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.obs1", "lamgmes1", "java/lang/Exception", ProfileManager.VERSION);
                            loge("exception when handle onGetMessage,errorMsg=" + e);
                        }
                    }
                }
                IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
                iMPerfMonitor.getClass();
                iMPerfMonitor.execute("monitorObserverTime", new C20405714mC(iMPerfMonitor, str, System.currentTimeMillis(), jCurrentTimeMillis, ""));
                return;
            }
            if (i == 10) {
                j3(conversationId, new InterfaceC20408514me<IMessageObserver>() { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.17
                    @Override // X.InterfaceC20408514me
                    public final void invoke(IMessageObserver iMessageObserver) {
                        try {
                            iMessageObserver.onGetFirstStrangerMessage(copyOnWriteArrayList, i, receiveMsgExtra);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.i.co.in.ut.ObserverUtils$17", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            ObserverUtils.this.loge("exception when handle onGetFirstStrangerMessage,errorMsg=" + e2);
                        }
                    }
                });
                IMPerfMonitor iMPerfMonitor2 = getIMPerfMonitor();
                iMPerfMonitor2.getClass();
                iMPerfMonitor2.execute("monitorObserverTime", new C20405714mC(iMPerfMonitor2, str, System.currentTimeMillis(), jCurrentTimeMillis, ""));
                return;
            }
            j3(conversationId, new InterfaceC20408514me<IMessageObserver>() { // from class: com.bytedance.im.core.internal.utils.ObserverUtils.18
                @Override // X.InterfaceC20408514me
                public final void invoke(IMessageObserver iMessageObserver) {
                    try {
                        iMessageObserver.onGetMessage(copyOnWriteArrayList, i, receiveMsgExtra);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.i.co.in.ut.ObserverUtils$18", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        ObserverUtils.this.loge("exception when handle onGetMessage at last, errorMsg=" + e2);
                    }
                }
            });
            if (i == 0 || i == 4) {
                try {
                    getLeakMsgRepairManager().LJIILJJIL(conversationId);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.i.co.in.ut.obs1", "ogme", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("exception when getLeakMsgRepairManager#onGetMsg, errorMsg=");
                    sb2.append(e2);
                    loge(StringBuilderCache.release(sb2));
                }
            }
            IMPerfMonitor iMPerfMonitor3 = getIMPerfMonitor();
            iMPerfMonitor3.getClass();
            iMPerfMonitor3.execute("monitorObserverTime", new C20405714mC(iMPerfMonitor3, str, System.currentTimeMillis(), jCurrentTimeMillis, ""));
        }
    }
}
