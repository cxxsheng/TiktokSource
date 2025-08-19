package com.bytedance.im.core.model;

import X.C1715260ucz;
import X.InterfaceC20420414oZ;
import X.InterfaceC20422314os;
import X.InterfaceC20422814ox;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkLoadOlderMsgWithLeakAB;
import com.bytedance.im.core.exp.ImSdkMsgNotShownFixAB;
import com.bytedance.im.core.internal.link.handler.IMHandlerCenter;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.task.PriorityTask;
import com.bytedance.im.core.internal.task.db.DbTask;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.internal.utils.CopyOnWriteMessageSortedList;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.MessageSortedList;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.LeakMsgInitMsgModelResult;
import com.bytedance.im.core.model.LeakMsgPreContinueInfo;
import com.bytedance.im.core.model.LeakMsgRepairManager;
import com.bytedance.im.core.model.LeakMsgRepairModel;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MessageModel;
import com.bytedance.im.core.model.ParticipantIndexInfo;
import com.bytedance.im.core.model.QueryMsgMetrics;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SingleConReadInfoHelper;
import com.bytedance.im.core.model.TrustWorthyManager;
import com.bytedance.im.core.model.read.NeedUpdateReadStateItem;
import com.bytedance.im.core.model.read.ReadStatusModel;
import com.bytedance.im.core.proto.ActionType;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.im.core.stranger.ExtendMessageModel;
import com.bytedance.im.core.utils.IHostUtils;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.im.core.utils.MergePigeonHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class MessageModel extends MultiInstanceBaseObject implements IMessageObserver, IP2PMessageObserver, InterfaceC20422314os, IExtendMessageModel {
    public static final Comparator B = new Comparator<Message>() { // from class: com.bytedance.im.core.model.MessageModel.1
        @Override // java.util.Comparator
        public final int compare(Message message, Message message2) {
            Message message3 = message;
            Message message4 = message2;
            if (message3.getOrderIndex() < message4.getOrderIndex()) {
                return 1;
            }
            if (message3.getOrderIndex() == message4.getOrderIndex()) {
                return 0;
            }
            return -1;
        }
    };
    public final boolean A;
    public final String a;
    public List<Message> b;
    public JSONObject c;
    public final boolean d;
    public InterfaceC20420414oZ e;
    public int f;
    public IMessageObserver g;
    public List<IP2PMessageObserver> h;
    public InterfaceC20422814ox i;
    public final IConversationObserver j;
    public final boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7862m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public long r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7863t;
    public boolean u;
    public final ReadStatusModel v;
    public boolean w;
    public volatile boolean x;
    public IRequestListener<List<Message>> y;
    public SingleConReadInfoHelper z;

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void z2() {
        this.o = true;
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final boolean D2() {
        return this.l;
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final List<Message> LJII() {
        return this.e;
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final ReadStatusModel U0() {
        return this.v;
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final int c3() {
        return this.f;
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final boolean isInit() {
        return this.s;
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final List<Message> LJIJJ() {
        return new ArrayList(this.e);
    }

    @Override // com.bytedance.im.core.model.IP2PMessageObserver
    public final int supportP2PMsgType() {
        return MessageType.MESSAGE_TYPE_ANY.getValue();
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final Conversation getConversation() {
        return getConversationListModel().getConversation(this.a);
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public void initMessageList() {
        TransmitHandler transmitHandler = ThreadUtils.LIZ;
        j3(this.f, "MessageModel.initMessageList.default", null);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onMinIndexUpdated() {
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_onMinIndexUpdated:cid=");
        sb.append(this.a);
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        loadOlderMessageList();
    }

    public final Executor g3() {
        if (!ImSdkMsgNotShownFixAB.LIZ(this.imSdkContext).getEnableFixLoadMsgThread()) {
            IMSdkContext context = this.imSdkContext;
            Intrinsics.checkNotNullParameter(context, "context");
            ABSettingsManager.LIZ.getClass();
            if (ABSettingsManager.LIZIZ(context, "im_enter_chat_init_msg_sdk_thread_priority_exp", 0, false) <= 0) {
                return getExecutorFactory().h0();
            }
        }
        return getExecutorFactory().LJJLL();
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void resume() {
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_resume:cid=");
        sb.append(this.a);
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        if (this.k) {
            ConversationListModel conversationListModel = getConversationListModel();
            ((CopyOnWriteArraySet) conversationListModel.h).add(this.a);
        }
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void stop() {
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_stop:cid=");
        sb.append(this.a);
        sb.append(",mUnreadLiveControl=");
        sb.append(this.k);
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        if (this.k) {
            ConversationListModel conversationListModel = getConversationListModel();
            ((CopyOnWriteArraySet) conversationListModel.h).remove(this.a);
        }
        MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14oc
            @Override // java.lang.Runnable
            public final void run() {
                Handler handler;
                SingleConReadInfoHelper singleConReadInfoHelper = this.a.z;
                if (singleConReadInfoHelper != null && (handler = (Handler) singleConReadInfoHelper.f.getValue()) != null) {
                    QmiHandler.removeMessages2(handler, singleConReadInfoHelper.c);
                }
            }
        });
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void x() {
        ReadStatusModel readStatusModel = this.v;
        if (readStatusModel != null && readStatusModel.a && !readStatusModel.b) {
            readStatusModel.b = true;
            ObserverUtils observerUtils = readStatusModel.getObserverUtils();
            String str = readStatusModel.h;
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((ConcurrentHashMap) observerUtils.d).get(str);
            if (copyOnWriteArraySet == null) {
                copyOnWriteArraySet = new CopyOnWriteArraySet();
            }
            copyOnWriteArraySet.add(readStatusModel);
            ((ConcurrentHashMap) observerUtils.d).put(str, copyOnWriteArraySet);
        }
    }

    public final void u3() {
        if (this.l) {
            return;
        }
        if (!this.A && getLeakMsgRepairManager().LIZIZ(this.a)) {
            loge("requestNewerMessage checking now");
            return;
        }
        final ArrayList arrayList = new ArrayList(this.e);
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14o0
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                boolean z;
                MessageModel messageModel = this.a;
                List<Message> list = arrayList;
                messageModel.getClass();
                DbTask.g3();
                long jLJIIIIZZ = messageModel.getLeakMsgRepairManager().LJIIIIZZ(messageModel.h3(list), messageModel.a);
                long lastMsgOrderIndex = messageModel.getIMMsgDaoDelegate().getLastMsgOrderIndex(messageModel.a);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cid:");
                sb.append(messageModel.a);
                sb.append(", loadNewerMaxOrderIndex:");
                sb.append(jLJIIIIZZ);
                sb.append(", maxOrderIndex:");
                sb.append(lastMsgOrderIndex);
                messageModel.logi(StringBuilderCache.release(sb));
                DbTask.h3();
                if (jLJIIIIZZ > 0 && lastMsgOrderIndex > jLJIIIIZZ) {
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14kp
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageModel messageModel = this.a;
                Boolean bool = (Boolean) obj;
                messageModel.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cid:");
                sb.append(messageModel.a);
                sb.append(", result:");
                sb.append(bool);
                messageModel.logi(StringBuilderCache.release(sb));
                if (bool.booleanValue()) {
                    messageModel.getIMHandlerCenter().loadNewerMessage(messageModel.a);
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageModel_requestNewerMessage", DbType.MSG, DbAction.READ, DbExePriority.HIGH, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJII = true;
        dbTaskParams.LJI = g3();
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void loadNewerMessageList() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadNewerMessageList cid=");
        sb.append(this.a);
        logi(StringBuilderCache.release(sb));
        if (this.l) {
            onLoadNewer(null, true);
            return;
        }
        if (this.e.isEmpty()) {
            onLoadNewer(null, false);
            initMessageList();
            return;
        }
        if (!this.A && getLeakMsgRepairManager().LIZIZ(this.a)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checking now in cid=");
            sb2.append(this.a);
            logi(StringBuilderCache.release(sb2));
            this.q = true;
            onLoadNewer(null, false);
            return;
        }
        if (this.n) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("querying now cid=");
            sb3.append(this.a);
            logi(StringBuilderCache.release(sb3));
            onLoadNewer(null, false);
            return;
        }
        this.n = true;
        final ArrayList arrayList = new ArrayList(this.e);
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14oM
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                Message message;
                MessageModel messageModel = this.a;
                List<Message> list = arrayList;
                messageModel.logi("loadNewerMessageList onRun");
                if (messageModel.e.isEmpty()) {
                    message = null;
                } else {
                    message = messageModel.e.get(0);
                }
                Conversation conversation = messageModel.getConversation();
                if (message != null && conversation != null && conversation.getLastMessage() != null && message.getOrderIndex() < conversation.getLastMessage().getOrderIndex()) {
                    List<Message> listQueryNewerMessageList = messageModel.getIMMsgDaoDelegate().queryNewerMessageList(messageModel.a, message.getOrderIndex(), messageModel.getLeakMsgRepairManager().LJIIIIZZ(messageModel.h3(list), messageModel.a), messageModel.f + 5);
                    if (listQueryNewerMessageList.size() > messageModel.f) {
                        listQueryNewerMessageList = listQueryNewerMessageList.subList(listQueryNewerMessageList.size() - messageModel.f, listQueryNewerMessageList.size());
                        messageModel.l = false;
                    } else {
                        messageModel.l = true;
                    }
                    if (messageModel.l) {
                        messageModel.getWriteMsgCacheManager().h3(messageModel.a, listQueryNewerMessageList, null, true);
                    }
                    messageModel.m3("MessageModel_loadNewerMessageList", listQueryNewerMessageList);
                    return listQueryNewerMessageList;
                }
                return Collections.emptyList();
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14oT
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                final MessageModel messageModel = this.a;
                List<Message> list = (List) obj;
                messageModel.logi("loadNewerMessageList onCallback");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("result:");
                sb4.append(list.size());
                messageModel.logi(StringBuilderCache.release(sb4));
                Collections.reverse(list);
                messageModel.e.addList(list);
                messageModel.n = false;
                if (list.size() < messageModel.f) {
                    messageModel.logi("less than limit, loadNewer");
                    messageModel.u3();
                }
                messageModel.onLoadNewer(list, true);
                MergePigeonHelper.LIZ(messageModel, new Runnable() { // from class: X.14ol
                    @Override // java.lang.Runnable
                    public final void run() {
                        MessageModel messageModel2 = messageModel;
                        messageModel2.LLLZLZ(messageModel2.a, new ArrayList());
                    }
                });
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageModel_loadNewerMessageList", DbType.MSG, DbAction.READ, DbExePriority.HIGH, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJII = true;
        dbTaskParams.LJI = g3();
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void loadOlderMessageList() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadOlderMessageList cid=");
        sb.append(this.a);
        logi(StringBuilderCache.release(sb));
        if (getConversation() == null) {
            logi("conversation is null");
            onLoadOlder(null, false);
            return;
        }
        if (this.n) {
            logi("querying now");
            onLoadOlder(null, false);
            return;
        }
        if (!this.A && getLeakMsgRepairManager().LIZIZ(this.a)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checking now cid=");
            sb2.append(this.a);
            logi(StringBuilderCache.release(sb2));
            this.p = true;
            return;
        }
        this.n = true;
        final ArrayList arrayList = new ArrayList(this.e);
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14oL
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() throws JSONException {
                Message message;
                MessageModel messageModel = this.a;
                List<Message> list = arrayList;
                messageModel.getClass();
                DbTask.g3();
                messageModel.logi("loadOlderMessageList onRun");
                if (messageModel.e.isEmpty()) {
                    message = null;
                } else {
                    message = messageModel.e.get(r1.size() - 1);
                }
                if (message == null) {
                    messageModel.logi("lastMsg is null");
                    return null;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                List<Message> listQueryOlderMessageList = messageModel.getIMMsgDaoDelegate().queryOlderMessageList(messageModel.a, message.getOrderIndex(), messageModel.getLeakMsgRepairManager().LJIIIZ(messageModel.i3(list), messageModel.a), messageModel.f);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", SystemClock.uptimeMillis() - jUptimeMillis);
                    IMMonitor.LIZJ(messageModel.imSdkContext, "im_load_more_msg_duration", jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.mo.mes7", "lambda$loadOlderMessageList$31", "java/lang/Exception", ProfileManager.VERSION);
                }
                messageModel.m3("MessageModel_loadOlderMessageList", listQueryOlderMessageList);
                DbTask.h3();
                return listQueryOlderMessageList;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14oQ
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                Integer numValueOf;
                final MessageModel messageModel = this.a;
                List<Message> list = (List) obj;
                messageModel.logi("loadOlderMessageList onCallback");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("result:");
                if (list == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(list.size());
                }
                sb3.append(numValueOf);
                messageModel.logi(StringBuilderCache.release(sb3));
                messageModel.n = false;
                if (list == null || list.size() < messageModel.f) {
                    messageModel.logi("less than limit, loadHistory");
                    messageModel.t3(messageModel.f);
                }
                if (!CollectionUtils.LIZ(list) || !messageModel.getIMClient().getOptions().optLoadOlder) {
                    messageModel.onLoadFrom("from_local");
                    messageModel.onLoadOlder(list, true);
                }
                MergePigeonHelper.LIZ(messageModel, new Runnable() { // from class: X.14om
                    @Override // java.lang.Runnable
                    public final void run() {
                        MessageModel messageModel2 = messageModel;
                        messageModel2.LLLZLZ(messageModel2.a, new ArrayList());
                    }
                });
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageModel_loadOlderMessageList", DbType.MSG, DbAction.READ, DbExePriority.HIGH, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJII = true;
        dbTaskParams.LJI = g3();
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void unregister() {
        CopyOnWriteArraySet copyOnWriteArraySet;
        TransmitHandler transmitHandler = ThreadUtils.LIZ;
        this.w = true;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_unregister:cid=");
        sb.append(this.a);
        sb.append(",observer=");
        sb.append(this.g);
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        this.e.clear();
        this.g = null;
        ObserverUtils observerUtils = getObserverUtils();
        observerUtils.getClass();
        observerUtils.E0(this.a, this);
        this.h = null;
        this.i = null;
        getObserverUtils().c2(this);
        getObserverUtils().LJJLIIIJILLIZJL(this.a, this.j);
        ReadStatusModel readStatusModel = this.v;
        if (readStatusModel != null) {
            readStatusModel.c = null;
            if (readStatusModel.a) {
                ObserverUtils observerUtils2 = readStatusModel.getObserverUtils();
                String str = readStatusModel.h;
                observerUtils2.getClass();
                if (str != null && !str.isEmpty() && (copyOnWriteArraySet = (CopyOnWriteArraySet) ((ConcurrentHashMap) observerUtils2.d).get(str)) != null) {
                    copyOnWriteArraySet.remove(readStatusModel);
                    ((ConcurrentHashMap) observerUtils2.d).put(str, copyOnWriteArraySet);
                }
                readStatusModel.b = false;
            }
            readStatusModel.i.removeMessages(199904);
        }
        getLeakMsgRepairManager().LIZ(this);
    }

    public final void v3() throws JSONException {
        int[] iArr;
        if (getIMClient().getLogReporter() != null) {
            InterfaceC20420414oZ interfaceC20420414oZ = this.e;
            if (interfaceC20420414oZ != null && interfaceC20420414oZ.size() > 0) {
                ArrayList arrayList = new ArrayList(interfaceC20420414oZ);
                Collections.sort(arrayList, new Comparator<Message>(this) { // from class: com.bytedance.im.core.model.MessageModel.15
                    @Override // java.util.Comparator
                    public final int compare(Message message, Message message2) {
                        Message message3 = message;
                        Message message4 = message2;
                        if (message3.getOrderIndex() > message4.getOrderIndex()) {
                            return 1;
                        }
                        if (message3.getOrderIndex() < message4.getOrderIndex()) {
                            return -1;
                        }
                        return 0;
                    }
                });
                Iterator it = arrayList.iterator();
                long index = 0;
                int i = 0;
                while (it.hasNext()) {
                    Message message = (Message) it.next();
                    if (index > message.getIndex()) {
                        i++;
                    }
                    index = message.getIndex();
                }
                iArr = new int[]{arrayList.size(), i};
            } else {
                iArr = new int[]{0, 0};
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("receive_no", iArr[0]);
                jSONObject.put("disordered_no", iArr[1]);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.mo.mes7", "senmet3", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            getIMClient().getLogReporter().LIZ(jSONObject);
            IMEventMonitorBuilder iMEventMonitorBuilderLIZIZ = IMEventMonitorBuilder.LIZIZ(this.imSdkContext);
            iMEventMonitorBuilderLIZIZ.LIZ = "message_data_source";
            iMEventMonitorBuilderLIZIZ.LIZIZ = "wrong_order";
            iMEventMonitorBuilderLIZIZ.LIZJ.put("total_count", Integer.valueOf(iArr[0]));
            iMEventMonitorBuilderLIZIZ.LIZJ.put("count", Integer.valueOf(iArr[1]));
            iMEventMonitorBuilderLIZIZ.LIZ();
        }
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void LLLFFI(InterfaceC20422814ox interfaceC20422814ox) {
        this.i = interfaceC20422814ox;
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public void LLLLLJLJLL(IRequestListener<List<Message>> iRequestListener) {
        this.y = iRequestListener;
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void setPageLimit(int i) {
        this.f = i;
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadFrom(String str) {
        IMessageObserver iMessageObserver = this.g;
        if (iMessageObserver != null) {
            iMessageObserver.onLoadFrom(str);
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onRegisterStickObserver(List<Message> list) {
        IMessageObserver iMessageObserver = this.g;
        if (iMessageObserver != null) {
            iMessageObserver.onRegisterStickObserver(list);
        }
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void A0(IRequestListener<Pair<String, Pair<List<Long>, List<Long>>>> iRequestListener) {
        ReadStatusModel readStatusModel = this.v;
        if (readStatusModel != null && readStatusModel.a) {
            readStatusModel.c = iRequestListener;
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onDelMessage(Message message) {
        IMessageObserver iMessageObserver;
        if (this.e.remove(message) && (iMessageObserver = this.g) != null) {
            iMessageObserver.onDelMessage(message);
        }
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void setupMsgReadStatus(final boolean z) {
        MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14oe
            @Override // java.lang.Runnable
            public final void run() {
                MessageModel messageModel = this.a;
                boolean z2 = z;
                messageModel.getClass();
                messageModel.z = new SingleConReadInfoHelper(messageModel.imSdkContext, messageModel.a, z2);
            }
        });
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void C0(Message message) {
        ReadStatusModel readStatusModel = this.v;
        if (readStatusModel != null) {
            if (readStatusModel.a) {
                readStatusModel.g = message;
            }
            if (!readStatusModel.j) {
                readStatusModel.logi("enter conversation request minIndex");
                readStatusModel.o3(readStatusModel.h, null, null);
            }
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onRecallMessage(Message message) {
        if (message != null && this.g != null) {
            this.e.update(message);
            this.g.onRecallMessage(message);
        }
    }

    public final long h3(List<Message> list) {
        if (list.isEmpty()) {
            return 0L;
        }
        long baseMsgIndexV2 = getSPUtils().getBaseMsgIndexV2();
        Iterator<Message> it = list.iterator();
        long jMax = Long.MIN_VALUE;
        while (it.hasNext()) {
            long indexInConversationV2 = it.next().getIndexInConversationV2();
            if (indexInConversationV2 >= baseMsgIndexV2) {
                jMax = Math.max(indexInConversationV2, jMax);
            }
        }
        if (jMax == Long.MIN_VALUE) {
            return 0L;
        }
        return jMax;
    }

    public final long i3(List<Message> list) {
        if (list.isEmpty()) {
            return 0L;
        }
        long baseMsgIndexV2 = getSPUtils().getBaseMsgIndexV2();
        Iterator<Message> it = list.iterator();
        long jMin = Long.MAX_VALUE;
        while (it.hasNext()) {
            long indexInConversationV2 = it.next().getIndexInConversationV2();
            if (indexInConversationV2 >= baseMsgIndexV2) {
                jMin = Math.min(indexInConversationV2, jMin);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return 0L;
        }
        return jMin;
    }

    public final void n3(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = this.c;
        if (jSONObject2 != null) {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    if (!jSONObject.has(next)) {
                        jSONObject.put(next, this.c.get(next));
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.mo.mes7", "mermet2if", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void registerP2PMessageObserver(IP2PMessageObserver iP2PMessageObserver) {
        if (iP2PMessageObserver == null) {
            return;
        }
        if (this.h == null) {
            this.h = new ArrayList();
        }
        this.h.add(iP2PMessageObserver);
        getObserverUtils().registerP2PMessageObserver(this);
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_registerP2PMessageObserver,observerSize=");
        sb.append(this.h.size());
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
    }

    public void t3(final int i) {
        logi("requestHistoryMessage");
        if (!this.A && getLeakMsgRepairManager().LIZIZ(this.a)) {
            loge("requestHistoryMessage checking now");
            return;
        }
        final ArrayList arrayList = new ArrayList(this.e);
        final boolean z = getIMClient().getOptions().optLoadOlder;
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14ni
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                boolean z2;
                Pair pair;
                MessageModel messageModel = this.a;
                List<Message> list = arrayList;
                boolean z3 = z;
                messageModel.getClass();
                DbTask.g3();
                long jLJIIIZ = messageModel.getLeakMsgRepairManager().LJIIIZ(messageModel.i3(list), messageModel.a);
                long legalOldestOrderIndex = messageModel.getIMMsgDaoDelegate().getLegalOldestOrderIndex(messageModel.a);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cid:");
                sb.append(messageModel.a);
                sb.append(", loadOlderMinOrderIndex:");
                sb.append(jLJIIIZ);
                sb.append(", minOrderIndex:");
                sb.append(legalOldestOrderIndex);
                messageModel.logi(StringBuilderCache.release(sb));
                if (jLJIIIZ > 0 && legalOldestOrderIndex < jLJIIIZ && !messageModel.getTrustWorthyManager().h3()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z3) {
                    InterfaceC20383114iY iMMsgDaoDelegate = messageModel.getIMMsgDaoDelegate();
                    String str = messageModel.a;
                    if (z2) {
                        jLJIIIZ = legalOldestOrderIndex;
                    }
                    pair = new Pair(Boolean.TRUE, Long.valueOf(iMMsgDaoDelegate.getLegalOldestIndexByMinOrder(str, jLJIIIZ)));
                } else {
                    pair = new Pair(Boolean.valueOf(z2), 0L);
                }
                DbTask.h3();
                return pair;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14kn
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageModel messageModel = this.a;
                boolean z2 = z;
                int i2 = i;
                Pair pair = (Pair) obj;
                messageModel.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cid:");
                sb.append(messageModel.a);
                sb.append(", optLoadOlder:");
                sb.append(z2);
                sb.append(", result:");
                sb.append(pair);
                messageModel.logi(StringBuilderCache.release(sb));
                if (i2 <= 0) {
                    i2 = 50;
                }
                int iMin = Math.min(i2, 100);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("the pageLimit2Request is ");
                sb2.append(iMin);
                messageModel.logi(StringBuilderCache.release(sb2));
                if (z2) {
                    if (((Boolean) pair.first).booleanValue()) {
                        messageModel.getIMHandlerCenter().loadHistoryMessage(messageModel.a, ((Long) pair.second).longValue(), iMin);
                    }
                } else {
                    if (!((Boolean) pair.first).booleanValue()) {
                        return;
                    }
                    messageModel.getIMHandlerCenter().loadHistoryMessage(messageModel.a, iMin);
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageModel_requestHistoryMessage", DbType.MSG, DbAction.READ, DbExePriority.HIGH, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJII = true;
        dbTaskParams.LJI = g3();
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadMsgByIndexV2(List<Message> list) {
        Integer numValueOf;
        List<Message> list2;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_onLoadMsgByIndexV2:listSize=");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",totalMsgSize=");
        sb.append(this.e.size());
        sb.append(",mUptoNewest=");
        sb.append(this.l);
        sb.append(",isInForeground=");
        sb.append(this.o);
        sb.append(",cid=");
        sb.append(this.a);
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        if (list != null && !list.isEmpty() && !this.e.isEmpty()) {
            Iterator<Message> it = this.e.iterator();
            long j = Long.MAX_VALUE;
            long j2 = Long.MIN_VALUE;
            while (it.hasNext()) {
                long orderIndex = it.next().getOrderIndex();
                if (orderIndex < j) {
                    j = orderIndex;
                }
                if (orderIndex > j2) {
                    j2 = orderIndex;
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Message message : list) {
                long orderIndex2 = message.getOrderIndex();
                if (orderIndex2 > j && orderIndex2 < j2) {
                    this.e.insertOrUpdate(message);
                    arrayList.add(message);
                }
            }
            if (arrayList.isEmpty()) {
                ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.MESSAGE_LIST;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MessageModel_onLoadMsgByIndexV2:filterListIsEmpty,cid=");
                sb2.append(this.a);
                logi(imsdkModuleTag2, StringBuilderCache.release(sb2));
                return;
            }
            if (isDouyin()) {
                list2 = arrayList;
            } else {
                list2 = this.e;
            }
            ImsdkModuleTag imsdkModuleTag3 = ImsdkModuleTag.MESSAGE_LIST;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("MessageModel_onLoadMsgByIndexV2:filterListSize=");
            sb3.append(arrayList.size());
            sb3.append(",resultListSize=");
            sb3.append(list2.size());
            sb3.append(",mMsgListSize=");
            sb3.append(this.e.size());
            sb3.append(",mUptoNewest=");
            sb3.append(this.l);
            sb3.append(",isInForeground=");
            sb3.append(this.o);
            sb3.append(",cid=");
            sb3.append(this.a);
            logi(imsdkModuleTag3, StringBuilderCache.release(sb3));
            if (this.g != null) {
                onQueryMessage(list2, 1, "onLoadMsgByIndexV2");
            }
        }
    }

    public MessageModel(IMSdkContext iMSdkContext, String str) {
        this(iMSdkContext, str, true);
    }

    public final void m3(String str, List list) {
        InterfaceC20422814ox interfaceC20422814ox = this.i;
        if (interfaceC20422814ox != null) {
            interfaceC20422814ox.LIZ(str, list);
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
        IMessageObserver iMessageObserver = this.g;
        if (iMessageObserver != null) {
            iMessageObserver.onSendModifyPropertyMsg(i, modifyMsgPropertyMsg);
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onClearMessage(String str, boolean z) {
        IMessageObserver iMessageObserver;
        this.e.clear();
        if (z && (iMessageObserver = this.g) != null) {
            iMessageObserver.onClearMessage(str, true);
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadNewer(List<Message> list, boolean z) {
        IMessageObserver iMessageObserver = this.g;
        if (iMessageObserver != null) {
            iMessageObserver.onLoadNewer(list, z);
        }
        MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14og
            @Override // java.lang.Runnable
            public final void run() {
                MessageModel messageModel = this.a;
                SingleConReadInfoHelper singleConReadInfoHelper = messageModel.z;
                if (singleConReadInfoHelper != null) {
                    List<Message> list2 = messageModel.LJIJJ();
                    Intrinsics.checkNotNullParameter(list2, "list");
                    singleConReadInfoHelper.e = list2;
                }
            }
        });
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessageAsyncResp(Message message, boolean z) {
        IMessageObserver iMessageObserver;
        if (this.l && (iMessageObserver = this.g) != null) {
            iMessageObserver.onSendMessageAsyncResp(message, z);
        }
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void LLZLLIL(List<Message> list, JSONObject jSONObject) {
        Integer numValueOf;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_injectMessageList:listSize=");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        if (!CollectionUtils.LIZ(list)) {
            this.b = new ArrayList(list);
        }
        if (jSONObject != null) {
            this.c = jSONObject;
        }
        getLeakMsgRepairManager().LJ(6, this.a);
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void L1(List<Message> list, JSONObject jSONObject) {
        Integer numValueOf;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_injectMessageListNew:listSize=");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",mIsInitMsgListReported=");
        sb.append(this.s);
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        if (!CollectionUtils.LIZ(list)) {
            this.b = new ArrayList(list);
        }
        if (jSONObject != null) {
            this.c = jSONObject;
        }
        if (!CollectionUtils.LIZ(this.b) && this.s) {
            ReceiveMsgExtra receiveMsgExtra = new ReceiveMsgExtra();
            receiveMsgExtra.LIZJ = 12;
            onGetMessage(this.b, 12, receiveMsgExtra);
        }
    }

    @Override // X.InterfaceC20422314os
    public final void LLLZLZ(String str, final List<Message> list) {
        if (TextUtils.equals(this.a, str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mRequestLoadOlder:");
            sb.append(this.p);
            sb.append(", mRequestLoadNewer");
            sb.append(this.q);
            sb.append(", cid=");
            sb.append(this.a);
            logi(StringBuilderCache.release(sb));
            if (this.p) {
                this.p = false;
                loadOlderMessageList();
            }
            if (this.q) {
                this.q = false;
                loadNewerMessageList();
            }
            MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14nj
                @Override // java.lang.Runnable
                public final void run() {
                    MessageModel messageModel = this.a;
                    List<Message> list2 = list;
                    if (messageModel.getTrustWorthyManager().h3() && !list2.isEmpty()) {
                        messageModel.onGetMessage(list2, 6, new ReceiveMsgExtra());
                    }
                }
            });
        }
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onAddMessage(final int i, final Message message) {
        Object objValueOf;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_onAddMessage:onAddMessage,cid=");
        sb.append(this.a);
        sb.append(",statusCode=");
        sb.append(i);
        sb.append(",msgId=");
        String uuid = "null";
        if (message == null) {
            objValueOf = "null";
        } else {
            objValueOf = Long.valueOf(message.getMsgId());
        }
        sb.append(objValueOf);
        sb.append(",msgUuid=");
        if (message != null) {
            uuid = message.getUuid();
        }
        sb.append(uuid);
        sb.append(",mUptoNewest=");
        sb.append(this.l);
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        if (message.getLocalCache(-1) == null && !this.l) {
            j3(this.f, "MessageModel.onAddMessage", new IRequestListener() { // from class: com.bytedance.im.core.model.MessageModel.8
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    MessageModel messageModel = MessageModel.this;
                    ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.MESSAGE_LIST;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MessageModel_initMessageList:onFailure,cid=");
                    sb2.append(MessageModel.this.a);
                    messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb2));
                    MessageModel.this.o3(i, message);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    MessageModel messageModel = MessageModel.this;
                    ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.MESSAGE_LIST;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MessageModel_initMessageList:onSuccess,cid=");
                    sb2.append(MessageModel.this.a);
                    messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb2));
                    MessageModel.this.o3(i, message);
                }
            });
        } else {
            o3(i, message);
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadOlder(List<Message> list, boolean z) {
        Object objValueOf;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_onLoadOlder:size=");
        if (list != null) {
            objValueOf = Integer.valueOf(list.size());
        } else {
            objValueOf = "null";
        }
        sb.append(objValueOf);
        sb.append(",cid=");
        sb.append(this.a);
        sb.append(",isInForeground=");
        sb.append(this.o);
        sb.append(",totalMsgSize=");
        sb.append(this.e.size());
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        if (!this.o) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MessageModel_onLoadOlder:onLoadOlder no inForeground,so return,cid=");
            sb2.append(this.a);
            logi(imsdkModuleTag, StringBuilderCache.release(sb2));
            return;
        }
        if (list != null && !list.isEmpty()) {
            this.e.appendList(list);
        }
        IMessageObserver iMessageObserver = this.g;
        if (iMessageObserver != null) {
            iMessageObserver.onLoadOlder(list, z);
        }
        MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14ok
            @Override // java.lang.Runnable
            public final void run() {
                MessageModel messageModel = this.a;
                SingleConReadInfoHelper singleConReadInfoHelper = messageModel.z;
                if (singleConReadInfoHelper != null) {
                    List<Message> list2 = messageModel.LJIJJ();
                    Intrinsics.checkNotNullParameter(list2, "list");
                    singleConReadInfoHelper.e = list2;
                }
            }
        });
    }

    public final void k3(final long j, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("577 startIndex:");
        sb.append(j);
        sb.append(", ignoreUnread:");
        sb.append(z);
        sb.append(",cid=");
        sb.append(this.a);
        logi(StringBuilderCache.release(sb));
        Conversation conversation = getConversation();
        if (conversation != null) {
            if (z) {
                this.l = false;
            } else if (conversation.getUnreadCount() != 0 && conversation.getReadIndex() != conversation.getLastMessageIndex()) {
                this.l = false;
            }
            if (this.n) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("querying now cid=");
                sb2.append(this.a);
                logi(StringBuilderCache.release(sb2));
                return;
            }
            this.n = true;
            final ArrayList arrayList = new ArrayList(this.e);
            final ExtendMessageModel extendMessageModel = (ExtendMessageModel) this;
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14oJ
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() throws JSONException {
                    boolean z2;
                    MessageModel messageModel = extendMessageModel;
                    long j2 = j;
                    List<Message> list = arrayList;
                    messageModel.getClass();
                    DbTask.g3();
                    messageModel.logi("onRun");
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    List<Message> listQueryNewerMessageList = messageModel.getIMMsgDaoDelegate().queryNewerMessageList(messageModel.a, messageModel.getIMMsgDaoDelegate().getOrderIndex(messageModel.a, j2), messageModel.getLeakMsgRepairManager().LJIIIIZZ(messageModel.h3(list), messageModel.a), messageModel.f + 5);
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("duration", SystemClock.uptimeMillis() - jUptimeMillis);
                        IMMonitor.LIZJ(messageModel.imSdkContext, "im_init_msg_duration", jSONObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.mo.mes7", "lambda$initMessageList$17", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    boolean zH3 = false;
                    if (listQueryNewerMessageList != null && listQueryNewerMessageList.size() >= messageModel.f) {
                        if (listQueryNewerMessageList.size() > messageModel.f) {
                            listQueryNewerMessageList = listQueryNewerMessageList.subList(listQueryNewerMessageList.size() - messageModel.f, listQueryNewerMessageList.size());
                        }
                        z2 = false;
                    } else {
                        listQueryNewerMessageList = messageModel.getIMMsgDaoDelegate().initMessageList(messageModel.a, messageModel.f);
                        z2 = true;
                    }
                    if (z2) {
                        zH3 = messageModel.getWriteMsgCacheManager().h3(messageModel.a, listQueryNewerMessageList, null, true);
                    }
                    Pair pairLJIILL = messageModel.getLeakMsgRepairManager().LJIILL(messageModel.a, true ^ zH3, listQueryNewerMessageList);
                    messageModel.m3("MessageModel_initMessageList3", (List) pairLJIILL.first);
                    DbTask.h3();
                    return new Pair(Boolean.valueOf(z2), LeakMsgInitMsgModelResult.LIZ(messageModel.imSdkContext, (List) pairLJIILL.first, listQueryNewerMessageList, (LeakMsgPreContinueInfo) pairLJIILL.second));
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14oX
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    MessageModel messageModel = extendMessageModel;
                    Pair pair = (Pair) obj;
                    messageModel.logi("with index onCallback");
                    messageModel.l = ((Boolean) pair.first).booleanValue();
                    messageModel.r3(messageModel.f, (LeakMsgInitMsgModelResult) pair.second, "");
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("MessageModel_initMessageList3", DbType.MSG, DbAction.READ, DbExePriority.HIGH, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            dbTaskParams.LJI = g3();
            dbTaskParams.LJII = true;
            executeDB(dbTaskParams);
            return;
        }
        initMessageList();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o3(int r6, com.bytedance.im.core.model.Message r7) {
        /*
            r5 = this;
            boolean r0 = r5.l
            if (r0 != 0) goto L5
            return
        L5:
            if (r7 == 0) goto L57
            long r3 = r7.getMsgId()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r2 = 0
            if (r0 > 0) goto L6d
            X.14oZ r0 = r5.e
            java.util.Iterator r4 = r0.iterator()
        L18:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L6d
            java.lang.Object r3 = r4.next()
            com.bytedance.im.core.model.Message r3 = (com.bytedance.im.core.model.Message) r3
            java.lang.String r1 = r3.getUuid()
            java.lang.String r0 = r7.getUuid()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L18
            int r1 = r3.getMsgStatus()
            int r0 = r7.getMsgStatus()
            if (r1 != r0) goto L6d
        L3c:
            X.14oZ r0 = r5.e
            int r0 = r0.size()
            r3 = 3000(0xbb8, float:4.204E-42)
            if (r0 <= r3) goto L57
            boolean r0 = r5.d
            if (r0 == 0) goto L5f
            com.bytedance.im.core.internal.utils.CopyOnWriteMessageSortedList r1 = new com.bytedance.im.core.internal.utils.CopyOnWriteMessageSortedList
            X.14oZ r0 = r5.e
            java.util.List r0 = r0.subList(r2, r3)
            r1.<init>(r0)
            r5.e = r1
        L57:
            com.bytedance.im.core.model.IMessageObserver r0 = r5.g
            if (r0 == 0) goto L5e
            r0.onAddMessage(r6, r7)
        L5e:
            return
        L5f:
            com.bytedance.im.core.internal.utils.MessageSortedList r1 = new com.bytedance.im.core.internal.utils.MessageSortedList
            X.14oZ r0 = r5.e
            java.util.List r0 = r0.subList(r2, r3)
            r1.<init>(r0)
            r5.e = r1
            goto L57
        L6d:
            java.util.Map r1 = r7.getLocalExt()
            java.lang.String r0 = "s:message_index_is_first"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r0 = "1"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L89
            X.14oZ r1 = r5.e
            int r0 = r1.size()
            r1.add(r0, r7)
            goto L3c
        L89:
            X.14oZ r0 = r5.e
            r0.updateOrAddTop(r7)
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.model.MessageModel.o3(int, com.bytedance.im.core.model.Message):void");
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onUpdateMessage(final List<Message> list, final int i) {
        if (list != null && !list.isEmpty()) {
            if (i == 9) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.e.addList(list);
                IHostUtils iHostUtilsLJII = this.imSdkContext.LJII();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addList cost=");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                iHostUtilsLJII.monitorMainThreadOp("MessageModel_onUpdateMessage", StringBuilderCache.release(sb));
                final InterfaceC20420414oZ interfaceC20420414oZ = this.e;
                final IRequestListener iRequestListener = new IRequestListener() { // from class: com.bytedance.im.core.model.MessageModel.12
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Object obj) {
                        IMessageObserver iMessageObserver = MessageModel.this.g;
                        if (iMessageObserver != null) {
                            iMessageObserver.onUpdateMessage(list, i);
                        }
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        MessageModel messageModel = MessageModel.this;
                        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("MessageModel_onFailure:sortByDescending onFailure,cid=");
                        sb2.append(MessageModel.this.a);
                        messageModel.logi(imsdkModuleTag, StringBuilderCache.release(sb2));
                    }
                };
                execute("MessageModel_sortByDescendingAsync", new ITaskRunnable<Object>() { // from class: com.bytedance.im.core.model.MessageModel.13
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        MessageModel messageModel = MessageModel.this;
                        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("MessageModel_onRun:sortByDescending,cid=");
                        sb2.append(MessageModel.this.a);
                        messageModel.logi(imsdkModuleTag, StringBuilderCache.release(sb2));
                        Collections.sort(interfaceC20420414oZ, MessageModel.B);
                        return null;
                    }
                }, new ITaskCallback<Object>(this) { // from class: com.bytedance.im.core.model.MessageModel.14
                    @Override // com.bytedance.im.core.internal.task.ITaskCallback
                    public final void LLIIJI(Object obj) {
                        iRequestListener.onSuccess(null);
                    }
                }, getExecutorFactory().LLIILII());
                return;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            this.e.updateList(list);
            IHostUtils iHostUtilsLJII2 = this.imSdkContext.LJII();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateList cost=");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
            iHostUtilsLJII2.monitorMainThreadOp("MessageModel_onUpdateMessage", StringBuilderCache.release(sb2));
            if (this.g == null) {
                return;
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            this.g.onUpdateMessage(list, i);
            IHostUtils iHostUtilsLJII3 = this.imSdkContext.LJII();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("mObserver=");
            sb3.append(this.g);
            sb3.append(" onUpdateMessage cost=");
            sb3.append(System.currentTimeMillis() - jCurrentTimeMillis3);
            iHostUtilsLJII3.monitorMainThreadOp("MessageModel_onUpdateMessage", StringBuilderCache.release(sb3));
        }
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void register(IMessageObserver iMessageObserver, boolean z) {
        long conversationShortId;
        TransmitHandler transmitHandler = ThreadUtils.LIZ;
        if (!isPigeon() && this.w) {
            logi(ImsdkModuleTag.MESSAGE_LIST, "unregistered is true, return");
            return;
        }
        this.g = iMessageObserver;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_register:cid=");
        sb.append(this.a);
        sb.append(",autoGetConversationInfo=");
        sb.append(z);
        sb.append(",observer=");
        sb.append(iMessageObserver);
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        onRegisterStickObserver(this.e);
        ObserverUtils observerUtils = getObserverUtils();
        observerUtils.getClass();
        observerUtils.T1(this.a, this);
        int conversationType = 0;
        if (z && (isDouyin() || (isPigeon() && !getTrustWorthyManager().h3()))) {
            getConversationListModel().LLLJIL(this.a);
        }
        ConversationListModel conversationListModel = getConversationListModel();
        String str = this.a;
        boolean zCanSeeTopMsg = conversationListModel.getIMClient().getBridge().canSeeTopMsg(str);
        if (!zCanSeeTopMsg) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("not hit exp, exp value: ");
            sb2.append(zCanSeeTopMsg);
            conversationListModel.logi(StringBuilderCache.release(sb2));
        } else if (str != null && !str.isEmpty()) {
            Boolean bool = (Boolean) ((ConcurrentHashMap) conversationListModel.k).get(str);
            if (bool == null || bool.booleanValue()) {
                Conversation conversation = getConversationListModel().getConversation(this.a);
                if (conversation != null) {
                    conversationShortId = conversation.getConversationShortId();
                    conversationType = conversation.getConversationType();
                } else {
                    conversationShortId = 0;
                }
                getIMHandlerCenter().pullMarkMessage(this.a, conversationShortId, conversationType, 0L, 5, false, ActionType.CONV_TOP_MSG, new IRequestListener<MarkMessageListModel>() { // from class: com.bytedance.im.core.model.MessageModel.3
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        MessageModel messageModel = MessageModel.this;
                        ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.MESSAGE_LIST;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("MessageModel_pullMarkMessage:fail,cid=");
                        sb3.append(MessageModel.this.a);
                        sb3.append(",pullMarkMessage fail: ");
                        sb3.append(iMError.toString());
                        messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb3));
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(MarkMessageListModel markMessageListModel) {
                        ConversationListModel conversationListModel2 = MessageModel.this.getConversationListModel();
                        String str2 = MessageModel.this.a;
                        conversationListModel2.getClass();
                        if (str2 != null && !str2.isEmpty()) {
                            ((ConcurrentHashMap) conversationListModel2.k).put(str2, Boolean.FALSE);
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("cid invalid: ");
                            sb3.append(str2);
                            conversationListModel2.logi(StringBuilderCache.release(sb3));
                        }
                        MessageModel messageModel = MessageModel.this;
                        ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.MESSAGE_LIST;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("MessageModel_pullMarkMessage:onSuccess,cid=");
                        sb4.append(MessageModel.this.a);
                        sb4.append(",pullMarkMessage success=");
                        sb4.append(markMessageListModel);
                        messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb4));
                    }
                });
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cid invalid: ");
            sb3.append(str);
            conversationListModel.logi(StringBuilderCache.release(sb3));
        }
        getObserverUtils().LJJLIL(this.a, this.j);
        getLeakMsgRepairManager().LJFF(this);
    }

    public void j3(int i, String str, IRequestListener iRequestListener) {
        B0(str, false, iRequestListener, i);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onGetModifyPropertyMsg(Message message, Map<String, List<LocalPropertyItem>> map, Map<String, List<LocalPropertyItem>> map2) {
        IMessageObserver iMessageObserver = this.g;
        if (iMessageObserver != null) {
            iMessageObserver.onGetModifyPropertyMsg(message, map, map2);
        }
    }

    public MessageModel(IMSdkContext iMSdkContext, String str, boolean z) {
        this(iMSdkContext, str, z, false);
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void w0(String str, String str2, C1715260ucz c1715260ucz) {
        getIMHandlerCenter().modifyMessageContent(this.a, str, str2, null, c1715260ucz);
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessage(final int i, final Message message, final SendMsgMetrics sendMsgMetrics) {
        String uuid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("statusCode=");
        sb.append(i);
        sb.append(" message=");
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = "null";
        }
        sb.append(uuid);
        logi(StringBuilderCache.release(sb));
        if (!this.l) {
            j3(this.f, "MessageModel.onSendMessage", new IRequestListener() { // from class: com.bytedance.im.core.model.MessageModel.7
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    MessageModel.this.s3(i, message, sendMsgMetrics);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    MessageModel.this.s3(i, message, sendMsgMetrics);
                }
            });
        } else {
            s3(i, message, sendMsgMetrics);
        }
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public void T0(final long j, final IRequestListener iRequestListener, final String str) {
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initMessageListByIndex,orderIndex=");
        sb.append(j);
        sb.append(",cid=");
        sb.append(this.a);
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        if (this.n) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initMessageListByIndex, mLocalDBQuerying, return cid=");
            sb2.append(this.a);
            logi(imsdkModuleTag, StringBuilderCache.release(sb2));
            if (iRequestListener != null) {
                IMError iMError = IMError.LIZIZ().LIZ;
                iMError.LIZ = -10;
                iRequestListener.onFailure(iMError);
                return;
            }
            return;
        }
        this.n = true;
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14ny
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r13v10 */
            /* JADX WARN: Type inference failed for: r13v11 */
            /* JADX WARN: Type inference failed for: r13v12 */
            /* JADX WARN: Type inference failed for: r13v13 */
            /* JADX WARN: Type inference failed for: r13v14 */
            /* JADX WARN: Type inference failed for: r13v5, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r13v6 */
            /* JADX WARN: Type inference failed for: r13v8 */
            /* JADX WARN: Type inference failed for: r13v9 */
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                List<Message> listQueryTargetMessageList;
                boolean z;
                Message message;
                Message message2;
                MessageModel messageModel = this.a;
                long j2 = j;
                messageModel.getClass();
                DbTask.g3();
                ArrayList arrayList = new ArrayList();
                boolean z2 = true;
                ?? r13 = 1;
                boolean z3 = false;
                if (!messageModel.getSPUtils().isEverUseRecentLink()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("mix link onRun,cid=");
                    sb3.append(messageModel.a);
                    messageModel.logi(StringBuilderCache.release(sb3));
                    listQueryTargetMessageList = messageModel.getIMMsgDaoDelegate().queryTargetMessageList(messageModel.a, j2, messageModel.f);
                } else {
                    messageModel.logi("recent link onRun");
                    LeakMsgRepairManager leakMsgRepairManager = messageModel.getLeakMsgRepairManager();
                    String str2 = messageModel.a;
                    synchronized (leakMsgRepairManager.w) {
                        if (TextUtils.isEmpty(str2) || leakMsgRepairManager.v.contains(str2)) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("onPreRepairMsg, cid:");
                            sb4.append(str2);
                            sb4.append(", already doing");
                            leakMsgRepairManager.r.getIMLogInternal().e(StringBuilderCache.release(sb4));
                        } else if (!leakMsgRepairManager.r.LJIJJLI().isEverUseRecentLink()) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("cid:");
                            sb5.append(str2);
                            sb5.append(", no recent mode");
                            leakMsgRepairManager.LJIIL(StringBuilderCache.release(sb5));
                        } else {
                            new LeakMsgRepairModel(leakMsgRepairManager.r, str2).j3();
                        }
                    }
                    List<Range> list = messageModel.getLeakMsgRepairedRangeStore().get(messageModel.a).copy().ranges;
                    Iterator<Range> it = list.iterator();
                    Range range = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Range next = it.next();
                        long orderIndexByIndexV2 = messageModel.getIMMsgDaoDelegate().getOrderIndexByIndexV2(messageModel.a, next, false);
                        long orderIndexByIndexV22 = messageModel.getIMMsgDaoDelegate().getOrderIndexByIndexV2(messageModel.a, next, z2);
                        if (orderIndexByIndexV2 <= j2 && j2 <= orderIndexByIndexV22) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("fitRange include target order index, range: ");
                            sb6.append(next.toString());
                            messageModel.logi(StringBuilderCache.release(sb6));
                            range = new Range(orderIndexByIndexV2, orderIndexByIndexV22);
                            break;
                        }
                        if (next == list.get(list.size() - (z2 ? 1 : 0)) && range == null) {
                            long maxIndexV2 = messageModel.getIMMsgDaoDelegate().getMaxIndexV2(messageModel.a);
                            if (next.start <= maxIndexV2 && maxIndexV2 <= next.end) {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("found max indexV2 range, range: ");
                                sb7.append(next.toString());
                                messageModel.logi(StringBuilderCache.release(sb7));
                                range = new Range(orderIndexByIndexV2, orderIndexByIndexV22);
                            }
                        }
                        z2 = true;
                    }
                    if (range != null) {
                        List<Message> listQueryTargetMessageList2 = messageModel.getIMMsgDaoDelegate().queryTargetMessageList(messageModel.a, j2, range, messageModel.f);
                        if (j2 < range.start) {
                            Message targetMsgByOrderIndex = messageModel.getIMMsgDaoDelegate().getTargetMsgByOrderIndex(messageModel.a, j2);
                            listQueryTargetMessageList = listQueryTargetMessageList2;
                            r13 = z2;
                            if (targetMsgByOrderIndex != null) {
                                listQueryTargetMessageList2.add(targetMsgByOrderIndex);
                                listQueryTargetMessageList = listQueryTargetMessageList2;
                                r13 = z2;
                            }
                        } else {
                            listQueryTargetMessageList = listQueryTargetMessageList2;
                            r13 = z2;
                            if (j2 > range.end) {
                                Message targetMsgByOrderIndex2 = messageModel.getIMMsgDaoDelegate().getTargetMsgByOrderIndex(messageModel.a, j2);
                                listQueryTargetMessageList = listQueryTargetMessageList2;
                                r13 = z2;
                                if (targetMsgByOrderIndex2 != null) {
                                    listQueryTargetMessageList2.add(0, targetMsgByOrderIndex2);
                                    listQueryTargetMessageList = listQueryTargetMessageList2;
                                    r13 = z2;
                                }
                            }
                        }
                    } else {
                        messageModel.logi("only target");
                        Message targetMsgByOrderIndex3 = messageModel.getIMMsgDaoDelegate().getTargetMsgByOrderIndex(messageModel.a, j2);
                        listQueryTargetMessageList = arrayList;
                        r13 = z2;
                        if (targetMsgByOrderIndex3 != null) {
                            arrayList.add(targetMsgByOrderIndex3);
                            listQueryTargetMessageList = arrayList;
                            r13 = z2;
                        }
                    }
                }
                if (listQueryTargetMessageList != null && !listQueryTargetMessageList.isEmpty() && (message2 = listQueryTargetMessageList.get(listQueryTargetMessageList.size() - r13)) != null && message2.getIndex() == messageModel.getIMMsgDaoDelegate().getFirstShowMsgIndex(messageModel.a)) {
                    z = true;
                } else {
                    z = false;
                }
                if (listQueryTargetMessageList != null && !listQueryTargetMessageList.isEmpty() && (message = listQueryTargetMessageList.get(0)) != null && message.getIndex() == messageModel.getIMMsgDaoDelegate().getLastShowMsgIndex(messageModel.a)) {
                    z3 = true;
                }
                if (z3) {
                    messageModel.getWriteMsgCacheManager().h3(messageModel.a, listQueryTargetMessageList, null, r13);
                }
                messageModel.m3("MessageModel_initMessageListByIndex", listQueryTargetMessageList);
                DbTask.h3();
                return new Pair(new Pair(Boolean.valueOf(z), Boolean.valueOf(z3)), listQueryTargetMessageList);
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14oF
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                MessageModel messageModel = this.a;
                long j2 = j;
                String str2 = str;
                IRequestListener iRequestListener2 = iRequestListener;
                Pair pair = (Pair) obj;
                messageModel.logi("initMessageListByIndex onCallback");
                messageModel.f7862m = ((Boolean) ((Pair) pair.first).first).booleanValue();
                messageModel.l = ((Boolean) ((Pair) pair.first).second).booleanValue();
                List<Message> list = (List) pair.second;
                ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.MESSAGE_LIST;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onPerformInitLocation_size=");
                sb3.append(list.size());
                sb3.append("_msgIdListStr=");
                sb3.append(LeakMsgPreContinueInfo.g3(list));
                sb3.append("_targetOrderIndex=");
                sb3.append(j2);
                sb3.append("_cid=");
                sb3.append(messageModel.a);
                sb3.append("_from=");
                sb3.append(str2);
                messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb3));
                if (!messageModel.s && messageModel.r > 0) {
                    boolean z = !messageModel.getSPUtils().isMsgTableFlagUpdated();
                    messageModel.getIMPerfMonitor().N3(list.size(), SystemClock.uptimeMillis() - messageModel.r, null, messageModel.a, z, messageModel.u);
                }
                messageModel.s = true;
                messageModel.e.clear();
                messageModel.e.addAll(list);
                int i = 0;
                messageModel.n = false;
                int i2 = 0;
                for (Message message : messageModel.e) {
                    if (message.getOrderIndex() < j2) {
                        i++;
                    } else if (message.getOrderIndex() > j2) {
                        i2++;
                    }
                }
                Pair pair2 = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
                int i3 = messageModel.f / 2;
                if (((Integer) pair2.first).intValue() < i3 - 1 && messageModel.l) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("requestHistoryMessage,cid=");
                    sb4.append(messageModel.a);
                    messageModel.logi(StringBuilderCache.release(sb4));
                    messageModel.t3(messageModel.f);
                }
                if (((Integer) pair2.second).intValue() < i3 && messageModel.f7862m) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("requestNewerMessage,cid=");
                    sb5.append(messageModel.a);
                    messageModel.logi(StringBuilderCache.release(sb5));
                    messageModel.u3();
                }
                messageModel.onQueryMessage(list, 1, str2);
                messageModel.getRepairManager().g3(messageModel.a);
                if (list.size() <= 15 && ((Integer) pair2.first).intValue() <= 10) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("loadOlderMessageList,cid=");
                    sb6.append(messageModel.a);
                    messageModel.logi(StringBuilderCache.release(sb6));
                    messageModel.loadOlderMessageList();
                }
                if (list.size() <= 15 && ((Integer) pair2.second).intValue() <= 10) {
                    messageModel.logi("loadNewerMessageList");
                    messageModel.loadNewerMessageList();
                }
                if (iRequestListener2 != null) {
                    iRequestListener2.onSuccess(null);
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageModel_initMessageListByIndex", DbType.MSG, DbAction.READ, DbExePriority.HIGH, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJI = g3();
        dbTaskParams.LJII = true;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public void onQueryMessage(List<Message> list, int i, String str) {
        Integer numValueOf;
        boolean z;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_onQueryMessage:size=");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",direction=");
        sb.append(i);
        sb.append(",hasObserver=");
        if (this.g != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(",from=");
        sb.append(str);
        sb.append(",cid=");
        sb.append(this.a);
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        IMessageObserver iMessageObserver = this.g;
        if (iMessageObserver != null) {
            iMessageObserver.onQueryMessage(list, i, str);
        }
        MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14od
            @Override // java.lang.Runnable
            public final void run() {
                MessageModel messageModel = this.a;
                SingleConReadInfoHelper singleConReadInfoHelper = messageModel.z;
                if (singleConReadInfoHelper != null) {
                    List<Message> list2 = messageModel.LJIJJ();
                    Intrinsics.checkNotNullParameter(list2, "list");
                    singleConReadInfoHelper.e = list2;
                    SingleConReadInfoHelper singleConReadInfoHelper2 = messageModel.z;
                    if (singleConReadInfoHelper2.getIMClient().getOptions().isOpenReadInfoQuery && singleConReadInfoHelper2.b) {
                        Handler handler = (Handler) singleConReadInfoHelper2.f.getValue();
                        if (handler != null) {
                            QmiHandler.removeMessages2(handler, singleConReadInfoHelper2.c);
                        }
                        Handler handler2 = (Handler) singleConReadInfoHelper2.f.getValue();
                        if (handler2 != null) {
                            handler2.sendEmptyMessageDelayed(singleConReadInfoHelper2.c, singleConReadInfoHelper2.d);
                        }
                    }
                }
            }
        });
        if (getIMClient().getLogReporter() != null) {
            execute("MessageModel_onQueryMessage_sendMetric", new ITaskRunnable() { // from class: com.bytedance.im.core.model.MessageModel.11
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    try {
                        MessageModel.this.v3();
                        return null;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.mo.MessageModel$11", "oru", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
            }, null);
        }
    }

    public final void p3(final List<Message> list, final int i, final ReceiveMsgExtra receiveMsgExtra) {
        Integer numValueOf;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_onGetMessageInner:cid=");
        sb.append(this.a);
        sb.append(",listSize=");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",msgSource=");
        sb.append(i);
        sb.append(",mUptoNewest=");
        sb.append(this.l);
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        final long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.x) {
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.model.MessageModel.10
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                    MessageModel.this.q3(list, i, receiveMsgExtra);
                    MessageModel.this.getGetMsgThreadDispatchMonitor().g3(1, jUptimeMillis2, "onGetMessageInner");
                }
            });
            return;
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        q3(list, i, receiveMsgExtra);
        getGetMsgThreadDispatchMonitor().g3(1, jUptimeMillis2, "onGetMessageInner");
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onGetMessage(final List<Message> list, final int i, final ReceiveMsgExtra receiveMsgExtra) {
        Integer numValueOf;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_onGetMessage:cid=");
        sb.append(this.a);
        sb.append(",listSize=");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",msgSource=");
        sb.append(i);
        sb.append(",mUptoNewest=");
        sb.append(this.l);
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        if (!this.l) {
            logi(" onGetMessage loadNewerMessageListToEnd ");
            final IRequestListener iRequestListener = new IRequestListener() { // from class: com.bytedance.im.core.model.MessageModel.9
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    MessageModel.this.p3(list, i, receiveMsgExtra);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    MessageModel.this.p3(list, i, receiveMsgExtra);
                }
            };
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadNewerMessageListToEnd, cid=");
            sb2.append(this.a);
            logi(StringBuilderCache.release(sb2));
            if (!this.l) {
                if (this.e.isEmpty()) {
                    initMessageList();
                } else if (!this.A && getLeakMsgRepairManager().LIZIZ(this.a)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("checking now in loadNewerMessageListToEnd cid=");
                    sb3.append(this.a);
                    logi(StringBuilderCache.release(sb3));
                    this.q = true;
                } else if (this.n) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("querying now in loadNewerMessageListToEnd cid=");
                    sb4.append(this.a);
                    logi(StringBuilderCache.release(sb4));
                    IMError iMError = IMError.LIZIZ().LIZ;
                    iMError.LIZ = -10;
                    iRequestListener.onFailure(iMError);
                } else {
                    this.n = true;
                    final ArrayList arrayList = new ArrayList(this.e);
                    ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14oO
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            Message message;
                            MessageModel messageModel = this.a;
                            List<Message> list2 = arrayList;
                            messageModel.getClass();
                            DbTask.g3();
                            messageModel.logi("loadNewerMessageListToEnd onRun");
                            if (messageModel.e.isEmpty()) {
                                message = null;
                            } else {
                                message = messageModel.e.get(0);
                            }
                            Conversation conversation = messageModel.getConversation();
                            if (message != null && conversation != null && conversation.getLastMessage() != null && message.getOrderIndex() < conversation.getLastMessage().getOrderIndex()) {
                                List<Message> listQueryNewerMessageList = messageModel.getIMMsgDaoDelegate().queryNewerMessageList(messageModel.a, message.getOrderIndex(), messageModel.getLeakMsgRepairManager().LJIIIIZZ(messageModel.h3(list2), messageModel.a));
                                messageModel.getWriteMsgCacheManager().h3(messageModel.a, listQueryNewerMessageList, null, true);
                                messageModel.m3("MessageModel_loadNewerMessageListToEnd", listQueryNewerMessageList);
                                DbTask.h3();
                                return listQueryNewerMessageList;
                            }
                            return Collections.emptyList();
                        }
                    };
                    ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14oS
                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final void LLIIJI(Object obj) {
                            final MessageModel messageModel = this.a;
                            IRequestListener iRequestListener2 = iRequestListener;
                            List<Message> list2 = (List) obj;
                            messageModel.logi("onPerformLoadNewerToEnd onCallback");
                            messageModel.l = true;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("result:");
                            sb5.append(list2.size());
                            messageModel.logi(StringBuilderCache.release(sb5));
                            Collections.reverse(list2);
                            messageModel.e.addList(list2);
                            messageModel.n = false;
                            messageModel.u3();
                            messageModel.onLoadNewer(list2, true);
                            MergePigeonHelper.LIZ(messageModel, new Runnable() { // from class: X.14on
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MessageModel messageModel2 = messageModel;
                                    messageModel2.LLLZLZ(messageModel2.a, new ArrayList());
                                }
                            });
                            if (iRequestListener2 != null) {
                                iRequestListener2.onSuccess(null);
                            }
                        }
                    };
                    DbTaskParams dbTaskParams = new DbTaskParams("MessageModel_loadNewerMessageListToEnd", DbType.MSG, DbAction.READ, DbExePriority.HIGH, iTaskRunnable);
                    dbTaskParams.LJFF = iTaskCallback;
                    dbTaskParams.LJII = true;
                    dbTaskParams.LJI = g3();
                    executeDB(dbTaskParams);
                }
            }
        } else {
            p3(list, i, receiveMsgExtra);
        }
        MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14oj
            @Override // java.lang.Runnable
            public final void run() {
                MessageModel messageModel = this.a;
                SingleConReadInfoHelper singleConReadInfoHelper = messageModel.z;
                if (singleConReadInfoHelper != null) {
                    List<Message> list2 = messageModel.LJIJJ();
                    Intrinsics.checkNotNullParameter(list2, "list");
                    singleConReadInfoHelper.e = list2;
                }
            }
        });
    }

    @Override // com.bytedance.im.core.model.IP2PMessageObserver
    public final void onGetP2PMessage(int i, int i2, final Message message) {
        if (this.h != null && message != null && TextUtils.equals(this.a, message.getConversationId())) {
            int size = ((ArrayList) this.h).size();
            for (int i3 = 0; i3 < size; i3++) {
                IP2PMessageObserver iP2PMessageObserver = (IP2PMessageObserver) ((ArrayList) this.h).get(i3);
                if (iP2PMessageObserver.supportP2PMsgType() == MessageType.MESSAGE_TYPE_ANY.getValue() || iP2PMessageObserver.supportP2PMsgType() == message.getMsgType()) {
                    iP2PMessageObserver.onGetP2PMessage(i, i2, message);
                }
            }
        }
        if (this.v != null && message != null && message.getMsgType() == MessageType.MESSAGE_TYPE_READ_COMMAND.getValue()) {
            final ReadStatusModel readStatusModel = this.v;
            if (readStatusModel.a && readStatusModel.c != null && readStatusModel.g != null) {
                Conversation conversation = readStatusModel.getConversationListModel().getConversation(readStatusModel.h);
                if (conversation != null && conversation.getConversationShortId() == message.getConversationShortId() && !TextUtils.isEmpty(message.getContent())) {
                    if (conversation.getConversationType() != IMEnum.ConversationType.SINGLE_CHAT && conversation.getConversationType() != IMEnum.ConversationType.GROUP_CHAT) {
                        return;
                    }
                    if (conversation.isGroupChat()) {
                        IMSdkContext context = readStatusModel.imSdkContext;
                        Intrinsics.checkNotNullParameter(context, "context");
                        ABSettingsManager.LIZ.getClass();
                        if (!ABSettingsManager.LIZ(context, "im_read_state_group_opt", false, false)) {
                            return;
                        }
                        DbTaskParams dbTaskParams = new DbTaskParams("ReadStatusModel_handleGroupP2PReadNotify", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, new ITaskRunnable() { // from class: X.14ex
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                final ReadStatusModel readStatusModel2 = readStatusModel;
                                if (((Boolean) readStatusModel2.n3(message).first).booleanValue()) {
                                    final Message message2 = readStatusModel2.g;
                                    Map<Long, ParticipantIndexInfo> map = readStatusModel2.d;
                                    final IRequestListener<Pair<String, Pair<List<Long>, List<Long>>>> iRequestListener = readStatusModel2.c;
                                    if (message2 != null && iRequestListener != null && map != null && !map.isEmpty()) {
                                        readStatusModel2.j3(message2, readStatusModel2.d, new IRequestListener<Pair<List<Long>, List<Long>>>() { // from class: com.bytedance.im.core.model.read.ReadStatusModel.3
                                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                                            public final void onFailure(IMError iMError) {
                                            }

                                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                                            public final void onSuccess(Pair<List<Long>, List<Long>> pair) {
                                                final Pair<List<Long>, List<Long>> pair2 = pair;
                                                IMHandlerCenter iMHandlerCenter = ReadStatusModel.this.getIMHandlerCenter();
                                                final IRequestListener iRequestListener2 = iRequestListener;
                                                final Message message3 = message2;
                                                iMHandlerCenter.postRunnable(new Runnable() { // from class: X.14eN
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        IRequestListener iRequestListener3 = iRequestListener2;
                                                        Message message4 = message3;
                                                        iRequestListener3.onSuccess(new Pair(message4.getUuid(), pair2));
                                                    }
                                                });
                                            }
                                        });
                                        return null;
                                    }
                                    return null;
                                }
                                return null;
                            }
                        });
                        dbTaskParams.LJI = readStatusModel.getExecutorFactory().I0();
                        readStatusModel.executeDB(dbTaskParams);
                        return;
                    }
                    ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14ez
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            return readStatusModel.n3(message);
                        }
                    };
                    ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14eu
                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final void LLIIJI(Object obj) {
                            final ReadStatusModel readStatusModel2 = readStatusModel;
                            Pair pair = (Pair) obj;
                            final Message message2 = readStatusModel2.g;
                            final IRequestListener<Pair<String, Pair<List<Long>, List<Long>>>> iRequestListener = readStatusModel2.c;
                            long jLongValue = ((Long) pair.second).longValue();
                            if (((Boolean) pair.first).booleanValue() && iRequestListener != null && message2 != null) {
                                IMSdkContext context2 = readStatusModel2.imSdkContext;
                                Intrinsics.checkNotNullParameter(context2, "context");
                                if (!context2.isPigeon()) {
                                    HashMap map = new HashMap();
                                    List listSingletonList = Collections.singletonList(Long.valueOf(jLongValue));
                                    final List listSingletonList2 = Collections.singletonList(Long.valueOf(jLongValue));
                                    final Pair pair2 = new Pair(message2.getUuid(), new Pair(listSingletonList, listSingletonList2));
                                    map.put(message2, new kotlin.Pair(listSingletonList, listSingletonList2));
                                    readStatusModel2.getIMClient().getBridge().transformSafeReaders(map, new Function2() { // from class: X.14ev
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj2, Object obj3) {
                                            ReadStatusModel readStatusModel3 = readStatusModel2;
                                            Message message3 = message2;
                                            IRequestListener iRequestListener2 = iRequestListener;
                                            List list = listSingletonList2;
                                            Pair pair3 = pair2;
                                            Map map2 = (Map) obj2;
                                            readStatusModel3.getClass();
                                            if (map2 != null && map2.containsKey(Long.valueOf(message3.getMsgId()))) {
                                                Object obj4 = map2.get(Long.valueOf(message3.getMsgId()));
                                                if (obj4 != null) {
                                                    readStatusModel3.g3(iRequestListener2, new Pair(message3.getUuid(), new Pair(obj4, list)));
                                                } else {
                                                    readStatusModel3.g3(iRequestListener2, pair3);
                                                }
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    });
                                    return;
                                }
                                iRequestListener.onSuccess(new Pair<>(message2.getUuid(), new Pair(Collections.singletonList(Long.valueOf(jLongValue)), Collections.singletonList(Long.valueOf(jLongValue)))));
                            }
                        }
                    };
                    Executor executorI0 = readStatusModel.getExecutorFactory().I0();
                    DbTaskParams dbTaskParams2 = new DbTaskParams("ReadStatusModel_onGetP2PReadNotify", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable);
                    dbTaskParams2.LJFF = iTaskCallback;
                    dbTaskParams2.LJI = executorI0;
                    readStatusModel.executeDB(dbTaskParams2);
                    return;
                }
                return;
            }
            readStatusModel.loge("onGetP2PReadNotify msg can not handle");
        }
    }

    public final void q3(final List<Message> list, final int i, final ReceiveMsgExtra receiveMsgExtra) {
        Integer numValueOf;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_onGetMessageInside:cid=");
        sb.append(this.a);
        sb.append(",listSize=");
        final Message message = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",msgSource=");
        sb.append(i);
        sb.append(",mUptoNewest=");
        sb.append(this.l);
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        if (!this.l) {
            return;
        }
        this.x = true;
        final long jMax = 0;
        for (Message message2 : this.e) {
            if (message2 != null) {
                jMax = Math.max(jMax, message2.getIndexInConversationV2());
            }
        }
        if (!this.e.isEmpty()) {
            message = this.e.get(0);
        }
        execute("MessageModel_onGetMessageInside", new ITaskRunnable() { // from class: X.14nx
            /* JADX WARN: Removed duplicated region for block: B:56:0x0296  */
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LJLJLLL() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 803
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20416614nx.LJLJLLL():java.lang.Object");
            }
        }, new ITaskCallback() { // from class: X.14oE
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                Integer numValueOf2;
                final MessageModel messageModel = this.a;
                int i2 = i;
                ReceiveMsgExtra receiveMsgExtra2 = receiveMsgExtra;
                final List<Message> list2 = (List) obj;
                messageModel.getClass();
                ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.MESSAGE_LIST;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MessageModel_onPerformGetMessage:cid=");
                sb2.append(messageModel.a);
                sb2.append(",listSize=");
                if (list2 != null) {
                    numValueOf2 = Integer.valueOf(list2.size());
                } else {
                    numValueOf2 = null;
                }
                sb2.append(numValueOf2);
                sb2.append(",msgSource=");
                sb2.append(i2);
                sb2.append(",mUptoNewest=");
                sb2.append(messageModel.l);
                messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb2));
                final ReadStatusModel readStatusModel = messageModel.v;
                if (readStatusModel != null && readStatusModel.a && readStatusModel.imSdkContext.isPigeon()) {
                    ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14jO
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            ReadStatusModel readStatusModel2 = readStatusModel;
                            List list3 = list2;
                            readStatusModel2.getClass();
                            if (list3 != null && !list3.isEmpty()) {
                                ArrayList arrayList = new ArrayList(list3);
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    Message message3 = (Message) it.next();
                                    if (message3 == null || message3.isSelf() || TextUtils.isEmpty(message3.getConversationId()) || !message3.getConversationId().equals(readStatusModel2.h)) {
                                        it.remove();
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    NeedUpdateReadStateItem needUpdateReadStateItemK3 = readStatusModel2.k3(readStatusModel2.h);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("before update readIndex mReadStatusMap=");
                                    sb3.append(GsonProtectorUtils.toJson(GsonUtil.getGson(), readStatusModel2.d));
                                    readStatusModel2.logi(StringBuilderCache.release(sb3));
                                    Iterator it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        Message message4 = (Message) it2.next();
                                        long index = message4.getIndex();
                                        long orderIndex = message4.getOrderIndex();
                                        long sender = message4.getSender();
                                        ParticipantIndexInfo participantIndexInfo = readStatusModel2.d.get(Long.valueOf(sender));
                                        if (participantIndexInfo != null) {
                                            if (participantIndexInfo.e > -1) {
                                                if (orderIndex > participantIndexInfo.getReadOrder()) {
                                                    participantIndexInfo.setReadIndex(index);
                                                    participantIndexInfo.setReadOrder(orderIndex);
                                                    readStatusModel2.d.put(Long.valueOf(sender), participantIndexInfo);
                                                    needUpdateReadStateItemK3.getNeedUpdateSet().add(Long.valueOf(sender));
                                                }
                                            } else if (index >= participantIndexInfo.getReadIndex()) {
                                                participantIndexInfo.setReadIndex(index);
                                                participantIndexInfo.setReadOrder(orderIndex);
                                                readStatusModel2.d.put(Long.valueOf(sender), participantIndexInfo);
                                                needUpdateReadStateItemK3.getNeedUpdateSet().add(Long.valueOf(sender));
                                            }
                                        }
                                    }
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("after update readIndex mReadStatusMap=");
                                    sb4.append(GsonProtectorUtils.toJson(GsonUtil.getGson(), readStatusModel2.d));
                                    readStatusModel2.logi(StringBuilderCache.release(sb4));
                                    return new Pair(needUpdateReadStateItemK3, readStatusModel2.d);
                                }
                                return null;
                            }
                            return null;
                        }
                    };
                    ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14jS
                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final void LLIIJI(Object obj2) {
                            final ReadStatusModel readStatusModel2 = readStatusModel;
                            final Pair pair = (Pair) obj2;
                            readStatusModel2.getClass();
                            if (pair != null && ((NeedUpdateReadStateItem) pair.first).LIZ()) {
                                DbTaskParams dbTaskParams = new DbTaskParams("ReadStatusModel_insertOrUpdateMemberRead2", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, new ITaskRunnable() { // from class: X.14jR
                                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                    public final Object LJLJLLL() {
                                        ReadStatusModel readStatusModel3 = readStatusModel2;
                                        Pair pair2 = pair;
                                        readStatusModel3.getIMConversationMemberReadDaoDelegate().insertOrUpdateMemberRead(readStatusModel3.h, (Map) pair2.second, (NeedUpdateReadStateItem) pair2.first);
                                        return Boolean.TRUE;
                                    }
                                });
                                dbTaskParams.LJI = readStatusModel2.getExecutorFactory().I0();
                                readStatusModel2.executeDB(dbTaskParams);
                            }
                        }
                    };
                    DbTaskParams dbTaskParams = new DbTaskParams("ReadStatusModel_updateReadIndexOnGetOtherMsg", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
                    dbTaskParams.LJFF = iTaskCallback;
                    dbTaskParams.LJI = readStatusModel.getExecutorFactory().I0();
                    readStatusModel.executeDB(dbTaskParams);
                }
                if (list2 != null && !list2.isEmpty()) {
                    messageModel.e.addList(list2);
                    if (i2 == 12) {
                        Collections.sort(messageModel.e, new Comparator() { // from class: X.14oo
                            @Override // java.util.Comparator
                            public final int compare(Object obj2, Object obj3) {
                                Message message3 = (Message) obj2;
                                Message message4 = (Message) obj3;
                                if (message4.getOrderIndex() <= message3.getOrderIndex()) {
                                    if (message4.getOrderIndex() == message3.getOrderIndex() && message4.getCreatedAt() > message3.getCreatedAt()) {
                                        return 1;
                                    }
                                    if (message4.getOrderIndex() == message3.getOrderIndex() && message4.getCreatedAt() == message3.getCreatedAt()) {
                                        return 0;
                                    }
                                    return -1;
                                }
                                return 1;
                            }
                        });
                    }
                    IMessageObserver iMessageObserver = messageModel.g;
                    if (iMessageObserver != null) {
                        iMessageObserver.onGetMessage(list2, i2, receiveMsgExtra2);
                    }
                }
                MergePigeonHelper.LIZ(messageModel, new Runnable() { // from class: X.14oi
                    @Override // java.lang.Runnable
                    public final void run() {
                        MessageModel messageModel2 = messageModel;
                        SingleConReadInfoHelper singleConReadInfoHelper = messageModel2.z;
                        if (singleConReadInfoHelper != null) {
                            List<Message> list3 = messageModel2.LJIJJ();
                            Intrinsics.checkNotNullParameter(list3, "list");
                            singleConReadInfoHelper.e = list3;
                        }
                    }
                });
                messageModel.x = false;
            }
        }, getExecutorFactory().I0());
    }

    public final void s3(int i, Message message, SendMsgMetrics sendMsgMetrics) {
        Object objValueOf;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_onSendMessageInner:cid=");
        sb.append(this.a);
        sb.append(",statusCode=");
        sb.append(i);
        sb.append(",mObserver=");
        sb.append(this.g);
        sb.append(",mUptoNewest=");
        sb.append(this.l);
        sb.append(",messageId=");
        if (message != null) {
            objValueOf = Long.valueOf(message.getMsgId());
        } else {
            objValueOf = "null";
        }
        sb.append(objValueOf);
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        if (!this.l) {
            return;
        }
        if (message != null && i == IMEnum.StatusCode.OK) {
            this.e.updateOrAddTop(message);
            MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14oh
                @Override // java.lang.Runnable
                public final void run() {
                    MessageModel messageModel = this.a;
                    SingleConReadInfoHelper singleConReadInfoHelper = messageModel.z;
                    if (singleConReadInfoHelper != null) {
                        List<Message> list = messageModel.LJIJJ();
                        Intrinsics.checkNotNullParameter(list, "list");
                        singleConReadInfoHelper.e = list;
                    }
                }
            });
            if (this.e.size() > 3000) {
                if (this.d) {
                    this.e = new CopyOnWriteMessageSortedList(this.e.subList(0, 3000));
                } else {
                    this.e = new MessageSortedList(this.e.subList(0, 3000));
                }
            }
        }
        IMessageObserver iMessageObserver = this.g;
        if (iMessageObserver != null) {
            iMessageObserver.onSendMessage(i, message, sendMsgMetrics);
        }
    }

    public final void r3(int i, LeakMsgInitMsgModelResult leakMsgInitMsgModelResult, String str) {
        Object objValueOf;
        LeakMsgPreContinueInfo leakMsgPreContinueInfo = leakMsgInitMsgModelResult.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_onPerformInit:pageLimit=");
        sb.append(i);
        sb.append(",cid=");
        sb.append(this.a);
        sb.append(",firstMsgId=");
        if (!leakMsgInitMsgModelResult.LIZ.isEmpty()) {
            objValueOf = Long.valueOf(leakMsgInitMsgModelResult.LIZ.get(0).getMsgId());
        } else {
            objValueOf = "null";
        }
        sb.append(objValueOf);
        sb.append(",from=");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        if (i <= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pageLimit small than 0,cid=");
            sb2.append(this.a);
            logi(StringBuilderCache.release(sb2));
            i = this.f;
        }
        if (!this.s && this.r > 0) {
            boolean z = !getSPUtils().isMsgTableFlagUpdated();
            getIMPerfMonitor().N3(leakMsgInitMsgModelResult.LIZ.size(), SystemClock.uptimeMillis() - this.r, leakMsgPreContinueInfo, this.a, z, this.u);
        }
        this.s = true;
        this.e.clear();
        this.e.addAll(leakMsgInitMsgModelResult.LIZ);
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        aBSettingsManager.getClass();
        if (ABSettingsManager.LIZIZ(context, "im_enter_chat_push_show_loading", 0, false) == 1 && !CollectionUtils.LIZ(this.b)) {
            this.e.addList(this.b);
            Collections.sort(this.e, new Comparator() { // from class: X.14oq
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Message message = (Message) obj;
                    Message message2 = (Message) obj2;
                    if (message2.getOrderIndex() <= message.getOrderIndex()) {
                        if (message2.getOrderIndex() == message.getOrderIndex() && message2.getCreatedAt() > message.getCreatedAt()) {
                            return 1;
                        }
                        if (message2.getOrderIndex() == message.getOrderIndex() && message2.getCreatedAt() == message.getCreatedAt()) {
                            return 0;
                        }
                        return -1;
                    }
                    return 1;
                }
            });
        }
        this.n = false;
        if (leakMsgPreContinueInfo.a && leakMsgInitMsgModelResult.LIZ.size() < i && this.l) {
            ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("less than limit, loadHistory,cid=");
            sb3.append(this.a);
            logi(imsdkModuleTag, StringBuilderCache.release(sb3));
            if (this.A) {
                this.p = true;
            } else {
                MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14ot
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.p = true;
                    }
                });
            }
            t3(this.f);
        }
        onQueryMessage(leakMsgInitMsgModelResult.LIZ, 1, str);
        getRepairManager().g3(this.a);
        IMSdkContext context2 = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context2, "context");
        aBSettingsManager.getClass();
        if ((ABSettingsManager.LIZIZ(context2, "im_chat_vh_use_cell", 0, false) & 1) != 1) {
            if ((!leakMsgPreContinueInfo.a && leakMsgPreContinueInfo.c - leakMsgPreContinueInfo.d >= 10) || leakMsgPreContinueInfo.d <= 15) {
                loadOlderMessageList();
            }
        }
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public final void LJJLIIIJLJLI(String str, String str2, Map map, C1715260ucz c1715260ucz) {
        getIMHandlerCenter().modifyMessageContent(this.a, str, str2, map, c1715260ucz);
    }

    public MessageModel(IMSdkContext iMSdkContext, String str, boolean z, boolean z2) {
        this(iMSdkContext, str, z, z2, false);
    }

    @Override // com.bytedance.im.core.model.IExtendMessageModel
    public void B0(final String str, final boolean z, final IRequestListener iRequestListener, final int i) {
        Integer numValueOf;
        final long maxIndexV2FromServer;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_initMessageList:pageLimit=");
        sb.append(i);
        sb.append(",cid=");
        sb.append(this.a);
        sb.append(",from=");
        sb.append(str);
        sb.append(",setDataInSubThread=");
        sb.append(z);
        sb.append(",mLocalDBQuerying=");
        sb.append(this.n);
        sb.append(",mInjectMsgList=");
        List<Message> list = this.b;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",mIsInitMsgListReported=");
        sb.append(this.s);
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        if (this.n) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MessageModel_initMessageList:mLocalDBQuerying, return,cid=");
            sb2.append(this.a);
            logi(imsdkModuleTag, StringBuilderCache.release(sb2));
            if (iRequestListener != null) {
                IMError iMError = IMError.LIZIZ().LIZ;
                iMError.LIZ = -10;
                iRequestListener.onFailure(iMError);
                return;
            }
            return;
        }
        this.n = true;
        final Executor executorG3 = g3();
        if (!CollectionUtils.LIZ(this.b)) {
            this.n = true;
            final QueryMsgMetrics queryMsgMetrics = new QueryMsgMetrics();
            queryMsgMetrics.LIZ = "MessageModel_initMessageList1";
            queryMsgMetrics.LJIIIZ = true;
            queryMsgMetrics.LIZIZ = SystemClock.uptimeMillis();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("MessageModel_initMessageList:before query,taskName=MessageModel_initMessageList1,cid=");
            sb3.append(this.a);
            logi(imsdkModuleTag, StringBuilderCache.release(sb3));
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14oH
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    Object objValueOf;
                    MessageModel messageModel = this;
                    QueryMsgMetrics queryMsgMetrics2 = queryMsgMetrics;
                    int i2 = i;
                    boolean z2 = z;
                    messageModel.getClass();
                    DbTask.g3();
                    ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.MESSAGE_LIST;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("MessageModel_initMessageList:begin query,cid=");
                    sb4.append(messageModel.a);
                    messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb4));
                    queryMsgMetrics2.LIZLLL = SystemClock.uptimeMillis();
                    List<Message> listInitMessageList = messageModel.getIMMsgDaoDelegate().initMessageList(messageModel.a, i2);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("MessageModel_initMessageList:end query,cid=");
                    sb5.append(messageModel.a);
                    sb5.append(",totalMsgSize=");
                    sb5.append(listInitMessageList.size());
                    sb5.append(",injectMsgSize=");
                    sb5.append(((ArrayList) messageModel.b).size());
                    messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb5));
                    listInitMessageList.addAll(messageModel.b);
                    messageModel.getWriteMsgCacheManager().h3(messageModel.a, listInitMessageList, null, false);
                    ArrayList arrayList = new ArrayList(new LinkedHashSet(listInitMessageList));
                    Collections.sort(arrayList, new Comparator() { // from class: X.14op
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            Message message = (Message) obj;
                            Message message2 = (Message) obj2;
                            if (message2.getOrderIndex() <= message.getOrderIndex()) {
                                if (message2.getOrderIndex() == message.getOrderIndex() && message2.getCreatedAt() > message.getCreatedAt()) {
                                    return 1;
                                }
                                if (message2.getOrderIndex() == message.getOrderIndex() && message2.getCreatedAt() == message.getCreatedAt()) {
                                    return 0;
                                }
                                return -1;
                            }
                            return 1;
                        }
                    });
                    queryMsgMetrics2.LJI = SystemClock.uptimeMillis();
                    messageModel.m3("MessageModel_initMessageList1", arrayList);
                    queryMsgMetrics2.LJII = SystemClock.uptimeMillis();
                    if (z2) {
                        messageModel.e.clear();
                        messageModel.e.addAll(arrayList);
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("MessageModel_initMessageList:before callback,cid=");
                    sb6.append(messageModel.a);
                    sb6.append(",resListSize=");
                    sb6.append(arrayList.size());
                    sb6.append(",allSize=");
                    sb6.append(messageModel.e.size());
                    sb6.append(",firstMsgIndexV1=");
                    Object objValueOf2 = "null";
                    if (arrayList.isEmpty()) {
                        objValueOf = "null";
                    } else {
                        objValueOf = Long.valueOf(((Message) arrayList.get(0)).getIndex());
                    }
                    sb6.append(objValueOf);
                    sb6.append(",firstMsgIndexV2=");
                    if (!arrayList.isEmpty()) {
                        objValueOf2 = Long.valueOf(((Message) arrayList.get(0)).getIndexInConversationV2());
                    }
                    sb6.append(objValueOf2);
                    messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb6));
                    IRequestListener<List<Message>> iRequestListener2 = messageModel.y;
                    if (iRequestListener2 != null) {
                        iRequestListener2.onSuccess(arrayList);
                        messageModel.y = null;
                    }
                    queryMsgMetrics2.LJIIIIZZ = SystemClock.uptimeMillis();
                    DbTask.h3();
                    return arrayList;
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14oK
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) throws JSONException {
                    Integer numValueOf2;
                    Long lValueOf;
                    MessageModel messageModel = this;
                    QueryMsgMetrics queryMsgMetrics2 = queryMsgMetrics;
                    int i2 = i;
                    String str2 = str;
                    IRequestListener iRequestListener2 = iRequestListener;
                    List<Message> list2 = (List) obj;
                    messageModel.getClass();
                    ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.MESSAGE_LIST;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("MessageModel_initMessageList:in taskCallback,cid=");
                    sb4.append(messageModel.a);
                    sb4.append(",resultSize=");
                    if (list2 != null) {
                        numValueOf2 = Integer.valueOf(list2.size());
                    } else {
                        numValueOf2 = null;
                    }
                    sb4.append(numValueOf2);
                    sb4.append(",msgId=");
                    if (list2 != null && !list2.isEmpty()) {
                        lValueOf = Long.valueOf(list2.get(0).getMsgId());
                    } else {
                        lValueOf = null;
                    }
                    sb4.append(lValueOf);
                    messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb4));
                    queryMsgMetrics2.LJFF = SystemClock.uptimeMillis();
                    JSONObject jSONObjectLIZ = queryMsgMetrics2.LIZ();
                    messageModel.n3(jSONObjectLIZ);
                    messageModel.getBridge().onInitMsgMetrics(messageModel.a, jSONObjectLIZ);
                    if (list2 != null) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("onPerformInitByInject_size=");
                        sb5.append(list2.size());
                        sb5.append("_msgIdListStr=");
                        sb5.append(LeakMsgPreContinueInfo.g3(list2));
                        sb5.append("_from=");
                        sb5.append(str2);
                        sb5.append("_cid=");
                        sb5.append(messageModel.a);
                        messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb5));
                        if (!messageModel.s && messageModel.r > 0) {
                            messageModel.getIMPerfMonitor().N3(list2.size(), SystemClock.uptimeMillis() - messageModel.r, null, messageModel.a, false, messageModel.u);
                        }
                        messageModel.s = true;
                        messageModel.e.clear();
                        messageModel.e.addAll(list2);
                        messageModel.n = false;
                        messageModel.onQueryMessage(list2, 1, str2);
                        if (list2.size() < i2) {
                            messageModel.loadOlderMessageList();
                        }
                        if (iRequestListener2 != null) {
                            iRequestListener2.onSuccess(null);
                        }
                    }
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("MessageModel_initMessageList1", DbType.MSG, DbAction.READ, DbExePriority.HIGH, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            dbTaskParams.LJI = executorG3;
            dbTaskParams.LJII = true;
            executeDB(dbTaskParams);
            queryMsgMetrics.LIZJ = SystemClock.uptimeMillis();
            return;
        }
        Conversation conversation = getConversation();
        if (conversation != null) {
            maxIndexV2FromServer = conversation.getMaxIndexV2FromServer();
        } else {
            maxIndexV2FromServer = 0;
        }
        if (enableKVSplit()) {
            final QueryMsgMetrics queryMsgMetrics2 = new QueryMsgMetrics();
            queryMsgMetrics2.LIZ = "initMessageListFromDbWhenKvSplit";
            queryMsgMetrics2.LIZIZ = SystemClock.uptimeMillis();
            final ITaskRunnable iTaskRunnable2 = new ITaskRunnable() { // from class: X.14oC
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    Object objValueOf;
                    Object objValueOf2;
                    Object objValueOf3;
                    Object objValueOf4;
                    final MessageModel messageModel = this;
                    int i2 = i;
                    boolean z2 = z;
                    final QueryMsgMetrics queryMsgMetrics3 = queryMsgMetrics2;
                    messageModel.getClass();
                    DbTask.g3();
                    ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.MESSAGE_LIST;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("MessageModel_loadDbMsgList:begin query,pageLimit=");
                    sb4.append(i2);
                    sb4.append(",setDataInSubThread=");
                    sb4.append(z2);
                    sb4.append(",cid=");
                    sb4.append(messageModel.a);
                    sb4.append(",taskName=");
                    sb4.append(ThreadMethodProxy.currentThread().getName());
                    messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb4));
                    queryMsgMetrics3.LIZLLL = SystemClock.uptimeMillis();
                    List<Message> listInitMessageList = messageModel.getIMMsgDaoDelegate().initMessageList(messageModel.a, i2);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("MessageModel_loadDbMsgList:end query,cid=");
                    sb5.append(messageModel.a);
                    sb5.append(",querySize=");
                    sb5.append(listInitMessageList.size());
                    sb5.append(",firstMsgId=");
                    Object objValueOf5 = "null";
                    if (listInitMessageList.isEmpty()) {
                        objValueOf = "null";
                    } else {
                        objValueOf = Long.valueOf(listInitMessageList.get(0).getMsgId());
                    }
                    sb5.append(objValueOf);
                    sb5.append(",secondMsgId=");
                    if (listInitMessageList.size() <= 1) {
                        objValueOf2 = "null";
                    } else {
                        objValueOf2 = Long.valueOf(listInitMessageList.get(1).getMsgId());
                    }
                    sb5.append(objValueOf2);
                    sb5.append(",lastMsgId=");
                    if (listInitMessageList.size() < 1) {
                        objValueOf3 = "null";
                    } else {
                        objValueOf3 = Long.valueOf(listInitMessageList.get(listInitMessageList.size() - 1).getMsgId());
                    }
                    sb5.append(objValueOf3);
                    messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb5));
                    boolean zH3 = messageModel.getWriteMsgCacheManager().h3(messageModel.a, listInitMessageList, null, true);
                    queryMsgMetrics3.LJ = SystemClock.uptimeMillis();
                    messageModel.execute("im_init_msg_duration", new ITaskRunnable() { // from class: X.14oU
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() throws JSONException {
                            MessageModel messageModel2 = messageModel;
                            QueryMsgMetrics queryMsgMetrics4 = queryMsgMetrics3;
                            messageModel2.getClass();
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("duration", queryMsgMetrics4.LJ - queryMsgMetrics4.LIZLLL);
                                IMMonitor.LIZJ(messageModel2.imSdkContext, "im_init_msg_duration", jSONObject);
                                return null;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.mo.mes7", "lambda$reportInitMsgDuration$10", "java/lang/Exception", ProfileManager.VERSION);
                                return null;
                            }
                        }
                    });
                    if (z2) {
                        messageModel.e.clear();
                        messageModel.e.addAll(listInitMessageList);
                    }
                    queryMsgMetrics3.LJI = SystemClock.uptimeMillis();
                    messageModel.m3("initMessageListFromDbWhenKvSplit", listInitMessageList);
                    queryMsgMetrics3.LJII = SystemClock.uptimeMillis();
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("MessageModel_loadDbMsgList:before callback,cid=");
                    sb6.append(messageModel.a);
                    sb6.append(",querySize=");
                    sb6.append(listInitMessageList.size());
                    sb6.append(",totalMsgSize=");
                    sb6.append(messageModel.e.size());
                    sb6.append(",firstMsgId=");
                    if (listInitMessageList.isEmpty()) {
                        objValueOf4 = "null";
                    } else {
                        objValueOf4 = Long.valueOf(listInitMessageList.get(0).getMsgId());
                    }
                    sb6.append(objValueOf4);
                    messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb6));
                    IRequestListener<List<Message>> iRequestListener2 = messageModel.y;
                    if (iRequestListener2 != null) {
                        try {
                            iRequestListener2.onSuccess(listInitMessageList);
                            messageModel.y = null;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.mo.mes7", "loadDbMsgList", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("Exception when initCallbackSubThread ");
                            sb7.append(Log.getStackTraceString(e));
                            messageModel.loge(StringBuilderCache.release(sb7));
                        }
                    }
                    queryMsgMetrics3.LJIIIIZZ = SystemClock.uptimeMillis();
                    DbTask.h3();
                    ImsdkModuleTag imsdkModuleTag3 = ImsdkModuleTag.MESSAGE_LIST;
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("MessageModel_loadDbMsgList:after callback,cid=");
                    sb8.append(messageModel.a);
                    sb8.append(",querySize=");
                    sb8.append(listInitMessageList.size());
                    sb8.append(",firstMsgId=");
                    if (!listInitMessageList.isEmpty()) {
                        objValueOf5 = Long.valueOf(listInitMessageList.get(0).getMsgId());
                    }
                    sb8.append(objValueOf5);
                    messageModel.logi(imsdkModuleTag3, StringBuilderCache.release(sb8));
                    return new Pair(listInitMessageList, Boolean.valueOf(zH3));
                }
            };
            ITaskCallback<T> iTaskCallback2 = new ITaskCallback() { // from class: X.14oG
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) throws JSONException {
                    final MessageModel messageModel = this;
                    String str2 = str;
                    IRequestListener iRequestListener2 = iRequestListener;
                    QueryMsgMetrics queryMsgMetrics3 = queryMsgMetrics2;
                    final int i2 = i;
                    Pair pair = (Pair) obj;
                    if (pair != null) {
                        messageModel.getClass();
                        ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.MESSAGE_LIST;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("MessageModel_onLoadMsgList:cid=");
                        sb4.append(messageModel.a);
                        sb4.append(",size=");
                        sb4.append(((List) pair.first).size());
                        messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb4));
                        queryMsgMetrics3.LJFF = SystemClock.uptimeMillis();
                        JSONObject jSONObjectLIZ = queryMsgMetrics3.LIZ();
                        messageModel.n3(jSONObjectLIZ);
                        messageModel.getIMClient().getBridge().onInitMsgMetrics(messageModel.a, jSONObjectLIZ);
                        messageModel.l = true;
                        List<Message> list2 = (List) pair.first;
                        messageModel.e.clear();
                        messageModel.e.addAll(list2);
                        IMSdkContext context = messageModel.imSdkContext;
                        Intrinsics.checkNotNullParameter(context, "context");
                        ABSettingsManager.LIZ.getClass();
                        if (ABSettingsManager.LIZIZ(context, "im_enter_chat_push_show_loading", 0, false) == 1 && !CollectionUtils.LIZ(messageModel.b)) {
                            messageModel.e.addList(messageModel.b);
                            Collections.sort(messageModel.e, new Comparator() { // from class: X.14or
                                @Override // java.util.Comparator
                                public final int compare(Object obj2, Object obj3) {
                                    Message message = (Message) obj2;
                                    Message message2 = (Message) obj3;
                                    if (message2.getOrderIndex() <= message.getOrderIndex()) {
                                        if (message2.getOrderIndex() == message.getOrderIndex() && message2.getCreatedAt() > message.getCreatedAt()) {
                                            return 1;
                                        }
                                        if (message2.getOrderIndex() == message.getOrderIndex() && message2.getCreatedAt() == message.getCreatedAt()) {
                                            return 0;
                                        }
                                        return -1;
                                    }
                                    return 1;
                                }
                            });
                        }
                        messageModel.n = false;
                        messageModel.onQueryMessage(list2, 1, str2);
                        if (iRequestListener2 != null) {
                            iRequestListener2.onSuccess(null);
                        }
                        final List list3 = (List) pair.first;
                        final boolean zBooleanValue = ((Boolean) pair.second).booleanValue();
                        ITaskCallback<T> iTaskCallback3 = new ITaskCallback() { // from class: X.14oI
                            public final /* synthetic */ String c = "initMessageListFromDbWhenKvSplit";

                            @Override // com.bytedance.im.core.internal.task.ITaskCallback
                            public final void LLIIJI(Object obj2) {
                                final MessageModel messageModel2 = messageModel;
                                int i3 = i2;
                                String str3 = this.c;
                                LeakMsgInitMsgModelResult leakMsgInitMsgModelResult = (LeakMsgInitMsgModelResult) obj2;
                                messageModel2.getClass();
                                LeakMsgPreContinueInfo leakMsgPreContinueInfo = leakMsgInitMsgModelResult.LIZJ;
                                ImsdkModuleTag imsdkModuleTag3 = ImsdkModuleTag.MESSAGE_LIST;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(str3);
                                sb5.append(" onFindContinue_size=");
                                sb5.append(leakMsgInitMsgModelResult.LIZ.size());
                                sb5.append("_pageLimit=");
                                sb5.append(i3);
                                sb5.append("_info=");
                                sb5.append(leakMsgPreContinueInfo);
                                sb5.append(",cid=");
                                sb5.append(messageModel2.a);
                                messageModel2.logi(imsdkModuleTag3, StringBuilderCache.release(sb5));
                                if (i3 <= 0) {
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("pageLimit small than 0,cid=");
                                    sb6.append(messageModel2.a);
                                    messageModel2.logi(imsdkModuleTag3, StringBuilderCache.release(sb6));
                                    i3 = messageModel2.f;
                                }
                                if (!messageModel2.s && messageModel2.r > 0) {
                                    boolean z2 = !messageModel2.getSPUtils().isMsgTableFlagUpdated();
                                    messageModel2.getIMPerfMonitor().N3(leakMsgInitMsgModelResult.LIZ.size(), SystemClock.uptimeMillis() - messageModel2.r, leakMsgPreContinueInfo, messageModel2.a, z2, messageModel2.u);
                                }
                                if (!messageModel2.s && messageModel2.r > 0) {
                                    boolean z3 = !messageModel2.getSPUtils().isMsgTableFlagUpdated();
                                    messageModel2.getIMPerfMonitor().N3(leakMsgInitMsgModelResult.LIZ.size(), SystemClock.uptimeMillis() - messageModel2.r, leakMsgPreContinueInfo, messageModel2.a, z3, messageModel2.u);
                                }
                                messageModel2.s = true;
                                if (leakMsgPreContinueInfo.a && leakMsgInitMsgModelResult.LIZ.size() < i3 && messageModel2.l) {
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("less than limit, loadHistory,cid=");
                                    sb7.append(messageModel2.a);
                                    messageModel2.logi(imsdkModuleTag3, StringBuilderCache.release(sb7));
                                    if (messageModel2.A) {
                                        messageModel2.p = true;
                                    } else {
                                        MergePigeonHelper.LIZ(messageModel2, new Runnable() { // from class: X.14ou
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                messageModel2.p = true;
                                            }
                                        });
                                    }
                                    messageModel2.t3(messageModel2.f);
                                }
                                messageModel2.getRepairManager().g3(messageModel2.a);
                                IMSdkContext context2 = messageModel2.imSdkContext;
                                Intrinsics.checkNotNullParameter(context2, "context");
                                ABSettingsManager.LIZ.getClass();
                                if ((ABSettingsManager.LIZIZ(context2, "im_chat_vh_use_cell", 0, false) & 1) != 1) {
                                    if ((!leakMsgPreContinueInfo.a && leakMsgPreContinueInfo.c - leakMsgPreContinueInfo.d >= 10) || leakMsgPreContinueInfo.d <= 15) {
                                        messageModel2.loadOlderMessageList();
                                    }
                                }
                            }
                        };
                        DbTaskParams dbTaskParams2 = new DbTaskParams("findContinueList", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14oW
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                MessageModel messageModel2 = messageModel;
                                List list4 = list3;
                                Pair pairLJIILL = messageModel2.getLeakMsgRepairManager().LJIILL(messageModel2.a, !zBooleanValue, list4);
                                return LeakMsgInitMsgModelResult.LIZ(messageModel2.imSdkContext, (List) pairLJIILL.first, list4, (LeakMsgPreContinueInfo) pairLJIILL.second);
                            }
                        });
                        dbTaskParams2.LJFF = iTaskCallback3;
                        messageModel.executeDB(dbTaskParams2);
                    }
                    messageModel.getIMHandlerCenter().tryFixConversationHasNoMoreIfNeeded(messageModel.a);
                }
            };
            DbTaskParams dbTaskParams2 = new DbTaskParams("initMessageListFromDbWhenKvSplit", DbType.MSG, DbAction.READ, DbExePriority.HIGH, new PriorityTask<Pair<List<Message>, Boolean>>(this) { // from class: com.bytedance.im.core.model.MessageModel.5
                @Override // com.bytedance.im.core.internal.task.PriorityTask, com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    DbTask.g3();
                    Object objLJLJLLL = iTaskRunnable2.LJLJLLL();
                    DbTask.h3();
                    return objLJLJLLL;
                }
            });
            dbTaskParams2.LJFF = iTaskCallback2;
            dbTaskParams2.LJI = executorG3;
            dbTaskParams2.LJII = true;
            dbTaskParams2.LJIIJ = true;
            executeDB(dbTaskParams2);
            queryMsgMetrics2.LIZJ = SystemClock.uptimeMillis();
        } else {
            l3(i, str, executorG3, iRequestListener, z);
        }
        MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14ko
            @Override // java.lang.Runnable
            public final void run() {
                final MessageModel messageModel = this.a;
                final long j = maxIndexV2FromServer;
                final int i2 = i;
                final String str2 = str;
                final Executor executor = executorG3;
                final IRequestListener iRequestListener2 = iRequestListener;
                final boolean z2 = z;
                if (messageModel.getTrustWorthyManager().h3()) {
                    final TrustWorthyManager trustWorthyManager = messageModel.getTrustWorthyManager();
                    String conversationId = messageModel.a;
                    final ITaskCallback<Long> iTaskCallback3 = new ITaskCallback<Long>() { // from class: com.bytedance.im.core.model.MessageModel.4
                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final void LLIIJI(Long l) {
                            if (j < l.longValue()) {
                                MessageModel messageModel2 = MessageModel.this;
                                int i3 = i2;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(str2);
                                sb4.append("_TrustWorthy");
                                messageModel2.l3(i3, StringBuilderCache.release(sb4), executor, iRequestListener2, z2);
                            }
                        }
                    };
                    trustWorthyManager.getClass();
                    Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                    ConversationListModel conversationListModel = trustWorthyManager.getConversationListModel();
                    conversationListModel.getIMHandlerCenter().getConversationInfoByConversationId(conversationId, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.model.TrustWorthyManager$onModelInitMsg$1
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError2) {
                            iTaskCallback3.LLIIJI(-1L);
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Conversation conversation2) {
                            Conversation conversation3 = conversation2;
                            if (!trustWorthyManager.getIMClient().getOptions().recentLinkConfig.loadNewerOnFetchConversationInfo) {
                                iTaskCallback3.LLIIJI(-1L);
                            } else {
                                trustWorthyManager.k3(conversation3, "trust_worthy_manager", new TrustWorthyManager$onModelInitMsg$1$onSuccess$1(iTaskCallback3));
                            }
                        }
                    });
                }
            }
        });
    }

    public MessageModel(final IMSdkContext iMSdkContext, String str, boolean z, boolean z2, boolean z3) {
        super(iMSdkContext);
        this.f = 50;
        this.k = true;
        this.l = true;
        this.f7862m = true;
        this.o = true;
        this.r = -1L;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageModel_MessageModel:cid=");
        sb.append(str);
        sb.append(",unreadLiveControl=");
        sb.append(z);
        sb.append(",enableMsgRead=");
        sb.append(z2);
        sb.append(",enableLock=");
        sb.append(z3);
        logi(imsdkModuleTag, StringBuilderCache.release(sb));
        this.d = z3;
        if (z3) {
            this.e = new CopyOnWriteMessageSortedList();
        } else {
            this.e = new MessageSortedList();
        }
        this.a = str;
        this.k = z;
        this.v = new ReadStatusModel(iMSdkContext, Boolean.valueOf(z2), str);
        this.j = new IConversationObserver() { // from class: com.bytedance.im.core.model.MessageModel.2
            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ int getSortSeq() {
                return IConversationObserver.CC.$default$getSortSeq(this);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onAddMembers(List list) {
                IConversationObserver.CC.$default$onAddMembers(this, list);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
                IConversationObserver.CC.$default$onDeleteConversation(this, conversation, deleteConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
                IConversationObserver.CC.$default$onDissolveConversation(this, conversation);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
                IConversationObserver.CC.$default$onLeaveConversation(this, conversation);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLoadMember2(String str2, List list) {
                IConversationObserver.CC.$default$onLoadMember2(this, str2, list);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onPreloadMember(Map map) {
                throw null;
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onRemoveMembers(List list) {
                IConversationObserver.CC.$default$onRemoveMembers(this, list);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
                IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateMembers(List list) {
                IConversationObserver.CC.$default$onUpdateMembers(this, list);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onCreateConversation(Conversation conversation) {
                if (MessageModel.this.f7863t && !conversation.isLocal()) {
                    MessageModel messageModel = MessageModel.this;
                    ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.MESSAGE_LIST;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onCreateConversation,cid");
                    sb2.append(MessageModel.this.a);
                    messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb2));
                    MessageModel messageModel2 = MessageModel.this;
                    messageModel2.f7863t = false;
                    messageModel2.loadOlderMessageList();
                }
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateConversation(Conversation conversation, int i) {
                if (MessageModel.this.f7863t && !conversation.isLocal()) {
                    MessageModel messageModel = MessageModel.this;
                    ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.MESSAGE_LIST;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onUpdateConversation,cid=");
                    sb2.append(MessageModel.this.a);
                    messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb2));
                    MessageModel messageModel2 = MessageModel.this;
                    messageModel2.f7863t = false;
                    messageModel2.loadOlderMessageList();
                }
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateConversationInternal(Conversation conversation, int i) {
                MessageModel messageModel = MessageModel.this;
                ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.MESSAGE_LIST;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MessageModel_onUpdateConversationInternal:cid=");
                sb2.append(conversation.getConversationId());
                sb2.append(",reason=");
                sb2.append(i);
                messageModel.logi(imsdkModuleTag2, StringBuilderCache.release(sb2));
                if (i == 11 && conversation.hasMore()) {
                    if (conversation.isLocal()) {
                        MessageModel.this.f7863t = true;
                    } else {
                        MessageModel.this.loadOlderMessageList();
                    }
                }
            }
        };
        this.A = ImSdkLoadOlderMsgWithLeakAB.LIZ(iMSdkContext);
        MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14oa
            @Override // java.lang.Runnable
            public final void run() {
                MessageModel messageModel = this.a;
                IMSdkContext iMSdkContext2 = iMSdkContext;
                messageModel.getClass();
                messageModel.z = new SingleConReadInfoHelper(iMSdkContext2, messageModel.a, messageModel.getOptions().isOpenReadInfoQuery);
            }
        });
        TransmitHandler transmitHandler = ThreadUtils.LIZ;
    }

    public final void l3(final int i, final String str, Executor executor, final IRequestListener iRequestListener, final boolean z) {
        final QueryMsgMetrics queryMsgMetrics = new QueryMsgMetrics();
        queryMsgMetrics.LIZ = "MessageModel_initMessageList4";
        queryMsgMetrics.LIZIZ = SystemClock.uptimeMillis();
        final ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14oD
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() throws JSONException {
                MessageModel messageModel = this;
                QueryMsgMetrics queryMsgMetrics2 = queryMsgMetrics;
                int i2 = i;
                boolean z2 = z;
                messageModel.getClass();
                ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MessageModel_initMessageList4 onRun ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                sb.append(",cid=");
                sb.append(messageModel.a);
                messageModel.logi(imsdkModuleTag, StringBuilderCache.release(sb));
                queryMsgMetrics2.LIZLLL = SystemClock.uptimeMillis();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("msg list is null, begin query db,cid=");
                sb2.append(messageModel.a);
                messageModel.logi(imsdkModuleTag, StringBuilderCache.release(sb2));
                List<Message> listInitMessageList = messageModel.getIMMsgDaoDelegate().initMessageList(messageModel.a, i2);
                boolean zH3 = messageModel.getWriteMsgCacheManager().h3(messageModel.a, listInitMessageList, null, true);
                try {
                    queryMsgMetrics2.LJ = SystemClock.uptimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", queryMsgMetrics2.LJ - queryMsgMetrics2.LIZLLL);
                    IMMonitor.LIZJ(messageModel.imSdkContext, "im_init_msg_duration", jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.mo.mes7", "lambda$initMessageListFromDb$13", "java/lang/Exception", ProfileManager.VERSION);
                }
                Pair pairLJIILL = messageModel.getLeakMsgRepairManager().LJIILL(messageModel.a, !zH3, listInitMessageList);
                if (z2) {
                    messageModel.e.clear();
                    messageModel.e.addAll((Collection) pairLJIILL.first);
                }
                queryMsgMetrics2.LJI = SystemClock.uptimeMillis();
                messageModel.m3("MessageModel_initMessageList4", (List) pairLJIILL.first);
                queryMsgMetrics2.LJII = SystemClock.uptimeMillis();
                IRequestListener<List<Message>> iRequestListener2 = messageModel.y;
                if (iRequestListener2 != null) {
                    try {
                        iRequestListener2.onSuccess((List) pairLJIILL.first);
                        messageModel.y = null;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.i.co.mo.mes7", "lambda$initMessageListFromDb$13", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("cid=");
                        sb3.append(messageModel.a);
                        sb3.append(",Exception when initCallbackSubThread=");
                        sb3.append(Log.getStackTraceString(e2));
                        messageModel.loge(StringBuilderCache.release(sb3));
                    }
                }
                queryMsgMetrics2.LJIIIIZZ = SystemClock.uptimeMillis();
                return LeakMsgInitMsgModelResult.LIZ(messageModel.imSdkContext, (List) pairLJIILL.first, listInitMessageList, (LeakMsgPreContinueInfo) pairLJIILL.second);
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14oP
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) throws JSONException {
                MessageModel messageModel = this;
                QueryMsgMetrics queryMsgMetrics2 = queryMsgMetrics;
                int i2 = i;
                String str2 = str;
                IRequestListener iRequestListener2 = iRequestListener;
                LeakMsgInitMsgModelResult leakMsgInitMsgModelResult = (LeakMsgInitMsgModelResult) obj;
                if (leakMsgInitMsgModelResult != null) {
                    messageModel.getClass();
                    ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.MESSAGE_LIST;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MessageModel_initMessageList4 onCallback,cid=");
                    sb.append(messageModel.a);
                    messageModel.logi(imsdkModuleTag, StringBuilderCache.release(sb));
                    queryMsgMetrics2.LJFF = SystemClock.uptimeMillis();
                    JSONObject jSONObjectLIZ = queryMsgMetrics2.LIZ();
                    messageModel.n3(jSONObjectLIZ);
                    messageModel.getIMClient().getBridge().onInitMsgMetrics(messageModel.a, jSONObjectLIZ);
                    messageModel.l = true;
                    messageModel.r3(i2, leakMsgInitMsgModelResult, str2);
                    if (iRequestListener2 != null) {
                        iRequestListener2.onSuccess(null);
                    }
                }
                messageModel.getIMHandlerCenter().tryFixConversationHasNoMoreIfNeeded(messageModel.a);
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MessageModel_initMessageList4", DbType.MSG, DbAction.READ, DbExePriority.HIGH, new PriorityTask<LeakMsgInitMsgModelResult>(this) { // from class: com.bytedance.im.core.model.MessageModel.6
            @Override // com.bytedance.im.core.internal.task.PriorityTask, com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                DbTask.g3();
                Object objLJLJLLL = iTaskRunnable.LJLJLLL();
                DbTask.h3();
                return objLJLJLLL;
            }
        });
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJI = executor;
        dbTaskParams.LJII = true;
        dbTaskParams.LJIIJ = true;
        executeDB(dbTaskParams);
        queryMsgMetrics.LIZJ = SystemClock.uptimeMillis();
    }
}
