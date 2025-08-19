package com.bytedance.im.core.internal.link.handler.conversation;

import X.InterfaceC20387714jI;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkReadJudgeUnifySettings;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.link.handler.conversation.BatchGetMulConvParticipantsReadIndexHelperV2;
import com.bytedance.im.core.internal.link.handler.conversation.BatchGetMultiConversationParticipantsReadIndexHelper;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MessageReadStatusModel;
import com.bytedance.im.core.model.P2PReadConversationInfo;
import com.bytedance.im.core.model.P2PReadNotifyContent;
import com.bytedance.im.core.model.ParticipantIndexInfo;
import com.bytedance.im.core.model.read.NeedUpdateReadStateItem;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class BatchGetMultiConversationParticipantsReadIndexHelper extends MultiInstanceBaseObject {
    public final List<Message> a;
    public final Object b;
    public Handler c;
    public final List<P2PReadConversationInfo> d;
    public final List<Message> e;
    public int f;

    public final void l3() {
        synchronized (this) {
            this.c = null;
        }
    }

    public final Handler i3() {
        Handler handler;
        synchronized (this) {
            if (this.c == null) {
                InternalHandler internalHandler = new InternalHandler(getExecutorFactory().D.getLooper());
                QmiHandler.setName2(internalHandler, "BatchGetMultiConversationParticipantsReadIndexHelper_getHandler_handler");
                this.c = internalHandler;
            }
            handler = this.c;
        }
        return handler;
    }

    public BatchGetMultiConversationParticipantsReadIndexHelper(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.a = new CopyOnWriteArrayList();
        this.b = new Object();
        this.d = new CopyOnWriteArrayList();
        this.e = new CopyOnWriteArrayList();
        this.f = 0;
        i3();
    }

    public class InternalHandler extends TransmitHandler {
        @Override // android.os.Handler
        public final void handleMessage(android.os.Message message) {
            try {
                StackCarrier.replay(message);
                LJI(message);
            } finally {
                StackCarrier.restore();
            }
        }

        /* JADX WARN: Type inference failed for: r0v21, types: [X.14jG, com.bytedance.im.core.internal.task.ITaskCallback<T>] */
        public final void LJI(android.os.Message message) {
            ArrayList arrayList;
            switch (message.what) {
                case 100:
                    HashSet hashSet = new HashSet();
                    synchronized (BatchGetMultiConversationParticipantsReadIndexHelper.this.b) {
                        arrayList = new ArrayList(BatchGetMultiConversationParticipantsReadIndexHelper.this.a);
                        ((CopyOnWriteArrayList) BatchGetMultiConversationParticipantsReadIndexHelper.this.a).clear();
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Message message2 = (Message) it.next();
                        if (!hashSet.contains(message2.getConversationId())) {
                            arrayList2.add(message2);
                            hashSet.add(message2.getConversationId());
                        }
                    }
                    BatchGetMultiConversationParticipantsReadIndexHelper.this.getIMHandlerCenter().batchGetConversationReadIndex(arrayList2, "on_get_ws_msg", new IRequestListener<List<MessageReadStatusModel>>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.BatchGetMultiConversationParticipantsReadIndexHelper.InternalHandler.1
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(List<MessageReadStatusModel> list) {
                            List<MessageReadStatusModel> list2 = list;
                            Iterator it2 = ((CopyOnWriteArraySet) BatchGetMultiConversationParticipantsReadIndexHelper.this.getObserverUtils().j).iterator();
                            while (it2.hasNext()) {
                                ((InterfaceC20387714jI) it2.next()).vj1(list2);
                            }
                        }
                    });
                case 101:
                    final BatchGetMultiConversationParticipantsReadIndexHelper batchGetMultiConversationParticipantsReadIndexHelper = BatchGetMultiConversationParticipantsReadIndexHelper.this;
                    batchGetMultiConversationParticipantsReadIndexHelper.getClass();
                    final ArrayList arrayList3 = new ArrayList(batchGetMultiConversationParticipantsReadIndexHelper.e);
                    final int i = batchGetMultiConversationParticipantsReadIndexHelper.f;
                    ((CopyOnWriteArrayList) batchGetMultiConversationParticipantsReadIndexHelper.e).clear();
                    batchGetMultiConversationParticipantsReadIndexHelper.f = 0;
                    final ?? r0 = new ITaskCallback() { // from class: X.14jG
                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final void LLIIJI(Object obj) {
                            BatchGetMultiConversationParticipantsReadIndexHelper batchGetMultiConversationParticipantsReadIndexHelper2 = batchGetMultiConversationParticipantsReadIndexHelper;
                            Pair pair = (Pair) obj;
                            if (pair == null) {
                                batchGetMultiConversationParticipantsReadIndexHelper2.logi("onP2PReadConversationInfoCallback result is null");
                                return;
                            }
                            batchGetMultiConversationParticipantsReadIndexHelper2.getClass();
                            List<MessageReadStatusModel> list = (List) pair.first;
                            Iterator it2 = ((CopyOnWriteArraySet) batchGetMultiConversationParticipantsReadIndexHelper2.getObserverUtils().j).iterator();
                            while (it2.hasNext()) {
                                ((InterfaceC20387714jI) it2.next()).vj1(list);
                            }
                            ((CopyOnWriteArrayList) batchGetMultiConversationParticipantsReadIndexHelper2.d).addAll((Collection) pair.second);
                            if (QmiHandler.hasMessages2(batchGetMultiConversationParticipantsReadIndexHelper2.i3(), 102)) {
                                return;
                            }
                            batchGetMultiConversationParticipantsReadIndexHelper2.i3().sendEmptyMessageDelayed(102, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                        }
                    };
                    IMSdkContext context = batchGetMultiConversationParticipantsReadIndexHelper.imSdkContext;
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (!context.isPigeon()) {
                        DbTaskParams dbTaskParams = new DbTaskParams("ReadIndexHelper_processP2PMessageList", DbType.MSG, DbAction.WRITE, DbExePriority.LOW, new ITaskRunnable() { // from class: X.14jE
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                ISQLiteDatabase iSQLiteDatabaseG3;
                                P2PReadConversationInfo p2PReadConversationInfo;
                                BatchGetMultiConversationParticipantsReadIndexHelper batchGetMultiConversationParticipantsReadIndexHelper2 = batchGetMultiConversationParticipantsReadIndexHelper;
                                List<Message> list = arrayList3;
                                int i2 = i;
                                final ITaskCallback iTaskCallback = r0;
                                batchGetMultiConversationParticipantsReadIndexHelper2.getClass();
                                final BatchGetMulConvParticipantsReadIndexHelperV2 batchGetMulConvParticipantsReadIndexHelperV2 = (BatchGetMulConvParticipantsReadIndexHelperV2) batchGetMultiConversationParticipantsReadIndexHelper2.getInstance(BatchGetMulConvParticipantsReadIndexHelperV2.class);
                                if (list != null) {
                                    batchGetMulConvParticipantsReadIndexHelperV2.getClass();
                                    if (!list.isEmpty()) {
                                        HashMap map = new HashMap();
                                        for (Message message3 : list) {
                                            P2PReadNotifyContent p2PReadNotifyContent = (P2PReadNotifyContent) GsonProtectorUtils.fromJson(GsonUtil.getGson(), message3.getContent(), P2PReadNotifyContent.class);
                                            if (p2PReadNotifyContent != null && p2PReadNotifyContent.p2pSenderReadIndex > 0) {
                                                long j = p2PReadNotifyContent.p2pSender;
                                                if (j > 0 && j != batchGetMulConvParticipantsReadIndexHelperV2.getUid() && p2PReadNotifyContent.lastMsgSender > 0 && p2PReadNotifyContent.lastMsgSrvId > 0) {
                                                    String conversationId = message3.getConversationId();
                                                    if (map.containsKey(conversationId) && map.get(conversationId) != null) {
                                                        P2PReadConversationInfo p2PReadConversationInfo2 = (P2PReadConversationInfo) map.get(conversationId);
                                                        if (p2PReadConversationInfo2 == null) {
                                                            batchGetMulConvParticipantsReadIndexHelperV2.getInstance(BatchGetMultiConversationParticipantsReadIndexHelper.class).getClass();
                                                            map.put(conversationId, BatchGetMultiConversationParticipantsReadIndexHelper.h3(message3, i2, p2PReadNotifyContent));
                                                        } else {
                                                            Map<Long, ? extends P2PReadNotifyContent> map2 = p2PReadConversationInfo2.LJ;
                                                            if (map2 == null) {
                                                                HashMap map3 = new HashMap();
                                                                map3.put(Long.valueOf(p2PReadNotifyContent.p2pSender), p2PReadNotifyContent);
                                                                p2PReadConversationInfo2.LJ = map3;
                                                            } else if (map2.containsKey(Long.valueOf(p2PReadNotifyContent.p2pSender))) {
                                                                P2PReadNotifyContent p2PReadNotifyContent2 = p2PReadConversationInfo2.LJ.get(Long.valueOf(p2PReadNotifyContent.p2pSender));
                                                                if (p2PReadNotifyContent2 == null || p2PReadNotifyContent2.p2pSenderReadIndex < p2PReadNotifyContent.p2pSenderReadIndex) {
                                                                    p2PReadConversationInfo2.LJ.put(Long.valueOf(p2PReadNotifyContent.p2pSender), p2PReadNotifyContent);
                                                                }
                                                            } else {
                                                                p2PReadConversationInfo2.LJ.put(Long.valueOf(p2PReadNotifyContent.p2pSender), p2PReadNotifyContent);
                                                            }
                                                        }
                                                    } else {
                                                        batchGetMulConvParticipantsReadIndexHelperV2.getInstance(BatchGetMultiConversationParticipantsReadIndexHelper.class).getClass();
                                                        map.put(conversationId, BatchGetMultiConversationParticipantsReadIndexHelper.h3(message3, i2, p2PReadNotifyContent));
                                                    }
                                                }
                                            }
                                        }
                                        if (map.isEmpty()) {
                                            batchGetMulConvParticipantsReadIndexHelperV2.g3(iTaskCallback, null);
                                            return null;
                                        }
                                        final LongSparseArray<MessageReadStatusModel> longSparseArray = new LongSparseArray<>();
                                        final LongSparseArray<P2PReadConversationInfo> longSparseArray2 = new LongSparseArray<>();
                                        try {
                                            iSQLiteDatabaseG3 = batchGetMulConvParticipantsReadIndexHelperV2.getTransactionDelegate().g3("processP2PMessageList");
                                        } catch (Throwable th) {
                                            th = th;
                                            iSQLiteDatabaseG3 = null;
                                        }
                                        try {
                                            HashMap map4 = new HashMap();
                                            Iterator it2 = map.keySet().iterator();
                                            while (it2.hasNext()) {
                                                batchGetMulConvParticipantsReadIndexHelperV2.h3((String) it2.next(), map, map4, longSparseArray, longSparseArray2);
                                            }
                                            if (!map4.isEmpty()) {
                                                batchGetMulConvParticipantsReadIndexHelperV2.getIMClient().getBridge().transformSafeReaders(map4, new Function2() { // from class: X.14j7
                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(Object obj, Object obj2) {
                                                        Object obj3;
                                                        BatchGetMulConvParticipantsReadIndexHelperV2 batchGetMulConvParticipantsReadIndexHelperV22 = batchGetMulConvParticipantsReadIndexHelperV2;
                                                        LongSparseArray longSparseArray3 = longSparseArray;
                                                        LongSparseArray longSparseArray4 = longSparseArray2;
                                                        ITaskCallback iTaskCallback2 = iTaskCallback;
                                                        Map map5 = (Map) obj;
                                                        List list2 = (List) obj2;
                                                        batchGetMulConvParticipantsReadIndexHelperV22.getClass();
                                                        if (map5 != null && list2 != null) {
                                                            ArrayList arrayList4 = new ArrayList();
                                                            ArrayList arrayList5 = new ArrayList();
                                                            for (int i3 = 0; i3 < longSparseArray3.size(); i3++) {
                                                                long jKeyAt = longSparseArray3.keyAt(i3);
                                                                MessageReadStatusModel messageReadStatusModel = (MessageReadStatusModel) longSparseArray3.get(jKeyAt);
                                                                if (messageReadStatusModel != null) {
                                                                    List<Long> list3 = (List) map5.get(Long.valueOf(jKeyAt));
                                                                    if (list3 != null) {
                                                                        messageReadStatusModel.LIZ = list3;
                                                                        messageReadStatusModel.LJFF = list3.size();
                                                                    }
                                                                    arrayList4.add(messageReadStatusModel);
                                                                    if (!list2.contains(Long.valueOf(jKeyAt)) && (obj3 = longSparseArray4.get(jKeyAt)) != null) {
                                                                        arrayList5.add(obj3);
                                                                    }
                                                                }
                                                            }
                                                            batchGetMulConvParticipantsReadIndexHelperV22.g3(iTaskCallback2, new Pair(arrayList4, arrayList5));
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                });
                                            } else {
                                                ArrayList arrayList4 = new ArrayList();
                                                ArrayList arrayList5 = new ArrayList();
                                                for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
                                                    long jKeyAt = longSparseArray.keyAt(i3);
                                                    MessageReadStatusModel messageReadStatusModel = longSparseArray.get(jKeyAt);
                                                    if (messageReadStatusModel != null) {
                                                        arrayList4.add(messageReadStatusModel);
                                                        if (messageReadStatusModel.getAllCount() != messageReadStatusModel.getReadCount() && (p2PReadConversationInfo = longSparseArray2.get(jKeyAt)) != null) {
                                                            arrayList5.add(p2PReadConversationInfo);
                                                        }
                                                    }
                                                }
                                                batchGetMulConvParticipantsReadIndexHelperV2.g3(iTaskCallback, new Pair(arrayList4, arrayList5));
                                            }
                                            batchGetMulConvParticipantsReadIndexHelperV2.getTransactionDelegate().h3(iSQLiteDatabaseG3, "processP2PMessageList", true);
                                            return null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            try {
                                                CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.con3.bat11", "prp2pmeliv2", "java/lang/Throwable", ProfileManager.VERSION);
                                                batchGetMulConvParticipantsReadIndexHelperV2.loge("processP2PMessageListV2", th);
                                                return null;
                                            } finally {
                                                batchGetMulConvParticipantsReadIndexHelperV2.getTransactionDelegate().h3(iSQLiteDatabaseG3, "processP2PMessageList", false);
                                            }
                                        }
                                    }
                                }
                                batchGetMulConvParticipantsReadIndexHelperV2.g3(iTaskCallback, null);
                                return null;
                            }
                        });
                        dbTaskParams.LJIIIIZZ = true;
                        batchGetMultiConversationParticipantsReadIndexHelper.executeDB(dbTaskParams);
                    } else {
                        DbTaskParams dbTaskParams2 = new DbTaskParams("ReadIndexHelper_processP2PMessageList", DbType.MSG, DbAction.WRITE, DbExePriority.LOW, new ITaskRunnable(arrayList3, i) { // from class: X.14jF
                            public final /* synthetic */ List b;

                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                BatchGetMultiConversationParticipantsReadIndexHelper batchGetMultiConversationParticipantsReadIndexHelper2 = this.a;
                                List<Message> list = this.b;
                                batchGetMultiConversationParticipantsReadIndexHelper2.getClass();
                                ISQLiteDatabase iSQLiteDatabaseG3 = null;
                                if (list != null && !list.isEmpty()) {
                                    HashMap<String, P2PReadConversationInfo> map = new HashMap<>();
                                    for (Message message3 : list) {
                                        P2PReadNotifyContent p2PReadNotifyContent = (P2PReadNotifyContent) GsonProtectorUtils.fromJson(GsonUtil.getGson(), message3.getContent(), P2PReadNotifyContent.class);
                                        if (p2PReadNotifyContent != null && p2PReadNotifyContent.p2pSenderReadIndex > 0) {
                                            long j = p2PReadNotifyContent.p2pSender;
                                            if (j > 0 && j != batchGetMultiConversationParticipantsReadIndexHelper2.getUid() && p2PReadNotifyContent.lastMsgSender > 0 && p2PReadNotifyContent.lastMsgSrvId > 0) {
                                                String conversationId = message3.getConversationId();
                                                if (map.containsKey(conversationId) && map.get(conversationId) != null) {
                                                    P2PReadConversationInfo p2PReadConversationInfo = map.get(conversationId);
                                                    if (p2PReadConversationInfo == null) {
                                                        map.put(conversationId, BatchGetMultiConversationParticipantsReadIndexHelper.h3(message3, batchGetMultiConversationParticipantsReadIndexHelper2.f, p2PReadNotifyContent));
                                                    } else {
                                                        Map<Long, ? extends P2PReadNotifyContent> map2 = p2PReadConversationInfo.LJ;
                                                        if (map2 == null) {
                                                            HashMap map3 = new HashMap();
                                                            map3.put(Long.valueOf(p2PReadNotifyContent.p2pSender), p2PReadNotifyContent);
                                                            p2PReadConversationInfo.LJ = map3;
                                                        } else if (map2.containsKey(Long.valueOf(p2PReadNotifyContent.p2pSender))) {
                                                            P2PReadNotifyContent p2PReadNotifyContent2 = p2PReadConversationInfo.LJ.get(Long.valueOf(p2PReadNotifyContent.p2pSender));
                                                            if (p2PReadNotifyContent2 == null || p2PReadNotifyContent2.p2pSenderReadIndex < p2PReadNotifyContent.p2pSenderReadIndex) {
                                                                p2PReadConversationInfo.LJ.put(Long.valueOf(p2PReadNotifyContent.p2pSender), p2PReadNotifyContent);
                                                            }
                                                        } else {
                                                            p2PReadConversationInfo.LJ.put(Long.valueOf(p2PReadNotifyContent.p2pSender), p2PReadNotifyContent);
                                                        }
                                                    }
                                                } else {
                                                    map.put(conversationId, BatchGetMultiConversationParticipantsReadIndexHelper.h3(message3, batchGetMultiConversationParticipantsReadIndexHelper2.f, p2PReadNotifyContent));
                                                }
                                            }
                                        }
                                    }
                                    if (!map.isEmpty()) {
                                        ArrayList arrayList4 = new ArrayList();
                                        ArrayList arrayList5 = new ArrayList();
                                        try {
                                            try {
                                                iSQLiteDatabaseG3 = batchGetMultiConversationParticipantsReadIndexHelper2.getTransactionDelegate().g3("processP2PMessageList");
                                                Iterator<String> it2 = map.keySet().iterator();
                                                while (it2.hasNext()) {
                                                    batchGetMultiConversationParticipantsReadIndexHelper2.m3(it2.next(), map, arrayList4, arrayList5);
                                                }
                                                batchGetMultiConversationParticipantsReadIndexHelper2.getTransactionDelegate().h3(iSQLiteDatabaseG3, "processP2PMessageList", true);
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.con3.bat5", "prp2pmeli", "java/lang/Exception", ProfileManager.VERSION);
                                                batchGetMultiConversationParticipantsReadIndexHelper2.getTransactionDelegate().h3(iSQLiteDatabaseG3, "processP2PMessageList", false);
                                            }
                                            return new Pair(arrayList5, arrayList4);
                                        } catch (Throwable th) {
                                            batchGetMultiConversationParticipantsReadIndexHelper2.getTransactionDelegate().h3(iSQLiteDatabaseG3, "processP2PMessageList", false);
                                            throw th;
                                        }
                                    }
                                }
                                return null;
                            }
                        });
                        dbTaskParams2.LJFF = r0;
                        dbTaskParams2.LJIIIIZZ = true;
                        batchGetMultiConversationParticipantsReadIndexHelper.executeDB(dbTaskParams2);
                    }
                case 102:
                    BatchGetMultiConversationParticipantsReadIndexHelper batchGetMultiConversationParticipantsReadIndexHelper2 = BatchGetMultiConversationParticipantsReadIndexHelper.this;
                    List<P2PReadConversationInfo> list = batchGetMultiConversationParticipantsReadIndexHelper2.d;
                    final IRequestListener<List<MessageReadStatusModel>> iRequestListener = new IRequestListener<List<MessageReadStatusModel>>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.BatchGetMultiConversationParticipantsReadIndexHelper.InternalHandler.1
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(List<MessageReadStatusModel> list2) {
                            List<MessageReadStatusModel> list22 = list2;
                            Iterator it2 = ((CopyOnWriteArraySet) BatchGetMultiConversationParticipantsReadIndexHelper.this.getObserverUtils().j).iterator();
                            while (it2.hasNext()) {
                                ((InterfaceC20387714jI) it2.next()).vj1(list22);
                            }
                        }
                    };
                    final BatchQueryHelper batchQueryHelper = new BatchQueryHelper(batchGetMultiConversationParticipantsReadIndexHelper2.imSdkContext);
                    final ArrayList arrayList4 = new ArrayList();
                    IRequestListener<List<MessageReadStatusModel>> iRequestListener2 = new IRequestListener<List<MessageReadStatusModel>>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.BatchQueryHelper.2
                        public final /* synthetic */ List a;
                        public final /* synthetic */ IRequestListener b;

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            BatchQueryHelper batchQueryHelper2 = BatchQueryHelper.this;
                            int i2 = batchQueryHelper2.a - 1;
                            batchQueryHelper2.a = i2;
                            if (i2 <= 0 && list.isEmpty()) {
                                iRequestListener.onFailure(iMError);
                            }
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(List<MessageReadStatusModel> list2) {
                            BatchQueryHelper batchQueryHelper2 = BatchQueryHelper.this;
                            batchQueryHelper2.a--;
                            list.addAll(list2);
                            if (BatchQueryHelper.this.a <= 0) {
                                iRequestListener.onSuccess(list);
                            }
                        }

                        public AnonymousClass2(final List arrayList42, final IRequestListener iRequestListener3) {
                            list = arrayList42;
                            iRequestListener = iRequestListener3;
                        }
                    };
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it2 = ((CopyOnWriteArrayList) list).iterator();
                    while (true) {
                        ArrayList arrayList6 = null;
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(next);
                            if (arrayList6.size() == 100) {
                                break;
                            }
                        }
                        Iterator it3 = arrayList5.iterator();
                        while (it3.hasNext()) {
                            List list2 = (List) it3.next();
                            batchQueryHelper.a++;
                            new BatchGetMultiConversationParticipantsReadIndexHandler(batchQueryHelper.imSdkContext, iRequestListener2).G3(list2);
                        }
                        if (arrayList6 != null) {
                            batchQueryHelper.a++;
                            new BatchGetMultiConversationParticipantsReadIndexHandler(batchQueryHelper.imSdkContext, iRequestListener2).G3(arrayList6);
                        }
                        ((CopyOnWriteArrayList) BatchGetMultiConversationParticipantsReadIndexHelper.this.d).clear();
                        return;
                        arrayList5.add(arrayList6);
                        break;
                    }
                default:
                    return;
            }
        }

        public InternalHandler(Looper looper) {
            super(looper);
        }
    }

    public final void j3(int i, final Message message) {
        if (!isPigeon()) {
            if (message.getMsgType() == MessageType.MESSAGE_TYPE_READ_COMMAND.getValue() && !getConversationListModel().isConversationForeground(message.getConversationId())) {
                ((CopyOnWriteArrayList) this.e).add(message);
                this.f = i;
                if (!QmiHandler.hasMessages2(i3(), 101)) {
                    i3().sendEmptyMessageDelayed(101, getOptions().batchGetConversionParticipantsReadIndexFrequency);
                    return;
                }
                return;
            }
            return;
        }
        ensureInSubThread("BatchGetMultiConversationParticipantsReadIndexHelper_handlerReadCmdMsg", new ITaskRunnable<Message>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.BatchGetMultiConversationParticipantsReadIndexHelper.1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Message LJLJLLL() {
                BatchGetMultiConversationParticipantsReadIndexHelper batchGetMultiConversationParticipantsReadIndexHelper = BatchGetMultiConversationParticipantsReadIndexHelper.this;
                Message message2 = message;
                batchGetMultiConversationParticipantsReadIndexHelper.getClass();
                if (message2.getMsgType() == MessageType.MESSAGE_TYPE_READ_COMMAND.getValue()) {
                    try {
                        JSONObject jSONObject = new JSONObject(message2.getContent());
                        long jOptLong = jSONObject.optLong("UserId");
                        long jOptLong2 = jSONObject.optLong("MessageId");
                        jSONObject.optLong("ConShortId");
                        if (jOptLong > 0 && jOptLong2 > 0) {
                            Message messageLJJZZI = batchGetMultiConversationParticipantsReadIndexHelper.getIMMsgDaoDelegate().LJJZZI(jOptLong2, message2.getConversationId());
                            if (messageLJJZZI != null) {
                                return messageLJJZZI;
                            }
                            return null;
                        }
                        return null;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.con3.bat5", "prcmme", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return null;
                    }
                }
                return null;
            }
        }, new ITaskCallback<Message>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.BatchGetMultiConversationParticipantsReadIndexHelper.2
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Message message2) {
                if (message2 != null) {
                    BatchGetMultiConversationParticipantsReadIndexHelper batchGetMultiConversationParticipantsReadIndexHelper = BatchGetMultiConversationParticipantsReadIndexHelper.this;
                    synchronized (batchGetMultiConversationParticipantsReadIndexHelper.b) {
                        ((CopyOnWriteArrayList) batchGetMultiConversationParticipantsReadIndexHelper.a).add(message2);
                    }
                    if (!QmiHandler.hasMessages2(batchGetMultiConversationParticipantsReadIndexHelper.i3(), 100)) {
                        batchGetMultiConversationParticipantsReadIndexHelper.i3().sendEmptyMessageDelayed(100, batchGetMultiConversationParticipantsReadIndexHelper.getIMClient().getOptions().batchGetConversionParticipantsReadIndexFrequency);
                    }
                }
            }
        });
    }

    public static P2PReadConversationInfo h3(Message message, int i, P2PReadNotifyContent p2PReadNotifyContent) {
        P2PReadConversationInfo p2PReadConversationInfo = new P2PReadConversationInfo();
        p2PReadConversationInfo.LIZ = message.getConversationId();
        p2PReadConversationInfo.LIZIZ = Long.valueOf(message.getConversationShortId());
        p2PReadConversationInfo.LIZJ = Integer.valueOf(message.getConversationType());
        p2PReadConversationInfo.LIZLLL = i;
        HashMap map = new HashMap();
        map.put(Long.valueOf(p2PReadNotifyContent.p2pSender), p2PReadNotifyContent);
        p2PReadConversationInfo.LJ = map;
        return p2PReadConversationInfo;
    }

    public final boolean k3(Message message, Long l, Long l2) {
        if (ImSdkReadJudgeUnifySettings.LIZ(this.imSdkContext)) {
            return getMessageUtils().p3(message, l, l2);
        }
        MessageUtils messageUtils = getMessageUtils();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(l2);
        String strRelease = StringBuilderCache.release(sb);
        messageUtils.getClass();
        boolean zS3 = MessageUtils.s3(message, strRelease);
        if (!message.isIndexLocal() && l.longValue() >= message.getIndex() && !zS3) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x001b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g3(java.lang.String r12, java.util.List r13, final com.bytedance.im.core.client.callback.IRequestListener r14) {
        /*
            r11 = this;
            com.bytedance.im.core.internal.link.handler.conversation.BatchQueryHelper r6 = new com.bytedance.im.core.internal.link.handler.conversation.BatchQueryHelper
            com.bytedance.im.core.mi.IMSdkContext r0 = r11.imSdkContext
            r6.<init>(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.bytedance.im.core.internal.link.handler.conversation.BatchQueryHelper$1 r5 = new com.bytedance.im.core.internal.link.handler.conversation.BatchQueryHelper$1
            r5.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r10 = r13.iterator()
        L1a:
            r4 = 0
        L1b:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r9 = r10.next()
            com.bytedance.im.core.model.Message r9 = (com.bytedance.im.core.model.Message) r9
            boolean r0 = r6.isPigeon()
            if (r0 == 0) goto L6d
            java.lang.String r0 = "conv_update"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L60
            java.lang.String r0 = "sdk_init"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L60
            java.lang.String r0 = "message_model"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L4a
            java.lang.String r0 = "on_get_ws_msg"
            r12.equals(r0)
        L4a:
            if (r4 != 0) goto L51
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L51:
            r4.add(r9)
            int r1 = r4.size()
            r0 = 100
            if (r1 != r0) goto L1b
            r3.add(r4)
            goto L1a
        L60:
            long r7 = r9.getSender()
            long r1 = r6.getUid()
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 == 0) goto L4a
            goto L1b
        L6d:
            long r7 = r9.getSender()
            long r1 = r6.getUid()
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 == 0) goto L4a
            goto L1b
        L7a:
            java.util.Iterator r3 = r3.iterator()
        L7e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L9b
            java.lang.Object r2 = r3.next()
            java.util.List r2 = (java.util.List) r2
            int r0 = r6.a
            int r0 = r0 + 1
            r6.a = r0
            com.bytedance.im.core.internal.link.handler.conversation.BatchGetMultiConversationParticipantsReadIndexHandler r1 = new com.bytedance.im.core.internal.link.handler.conversation.BatchGetMultiConversationParticipantsReadIndexHandler
            com.bytedance.im.core.mi.IMSdkContext r0 = r6.imSdkContext
            r1.<init>(r0, r5)
            r1.F3(r12, r2)
            goto L7e
        L9b:
            if (r4 == 0) goto Lad
            int r0 = r6.a
            int r0 = r0 + 1
            r6.a = r0
            com.bytedance.im.core.internal.link.handler.conversation.BatchGetMultiConversationParticipantsReadIndexHandler r1 = new com.bytedance.im.core.internal.link.handler.conversation.BatchGetMultiConversationParticipantsReadIndexHandler
            com.bytedance.im.core.mi.IMSdkContext r0 = r6.imSdkContext
            r1.<init>(r0, r5)
            r1.F3(r12, r4)
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.conversation.BatchGetMultiConversationParticipantsReadIndexHelper.g3(java.lang.String, java.util.List, com.bytedance.im.core.client.callback.IRequestListener):void");
    }

    public final void m3(String str, HashMap<String, P2PReadConversationInfo> map, List<P2PReadConversationInfo> list, List<MessageReadStatusModel> list2) {
        P2PReadNotifyContent p2PReadNotifyContent;
        P2PReadConversationInfo p2PReadConversationInfo = map.get(str);
        if (p2PReadConversationInfo != null && p2PReadConversationInfo.LIZJ != null && !TextUtils.isEmpty(p2PReadConversationInfo.LIZ) && p2PReadConversationInfo.LIZIZ != null && p2PReadConversationInfo.LJ != null) {
            Message lastSendMsg = getIMMsgDaoDelegate().getLastSendMsg(p2PReadConversationInfo.LIZ, p2PReadConversationInfo.LIZIZ.longValue());
            p2PReadConversationInfo.LJFF = lastSendMsg;
            if (lastSendMsg == null) {
                return;
            }
            Map<Long, ParticipantIndexInfo> mapLoadIndexInfoToMap = getIMConversationMemberReadDaoDelegate().loadIndexInfoToMap(p2PReadConversationInfo.LIZ, new HashMap());
            NeedUpdateReadStateItem needUpdateReadStateItem = new NeedUpdateReadStateItem();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            boolean zBooleanValue = true;
            for (Map.Entry<Long, ParticipantIndexInfo> entry : mapLoadIndexInfoToMap.entrySet()) {
                if (entry != null) {
                    Long key = entry.getKey();
                    ParticipantIndexInfo value = entry.getValue();
                    if (key != null && value != null) {
                        if (p2PReadConversationInfo.LJ.containsKey(key) && (p2PReadNotifyContent = p2PReadConversationInfo.LJ.get(key)) != null) {
                            long readIndex = value.getReadIndex();
                            long j = p2PReadNotifyContent.p2pSenderReadIndex;
                            if (readIndex < j) {
                                value.setReadIndex(j);
                                value.setReadOrder(getIMMsgDaoDelegate().getOrderIndex(str, p2PReadNotifyContent.p2pSenderReadIndex));
                                needUpdateReadStateItem.getNeedUpdateSet().add(key);
                            }
                        }
                        if (key.longValue() != getUid() && Math.abs(value.getMinIndex()) <= lastSendMsg.getIndex()) {
                            arrayList2.add(key);
                            if (k3(lastSendMsg, Long.valueOf(value.getReadIndex()), key)) {
                                arrayList.add(key);
                            } else {
                                Boolean bool = Boolean.FALSE;
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                }
                            }
                        }
                    }
                }
            }
            ((ArrayList) list2).add(new MessageReadStatusModel(arrayList, arrayList2, str, lastSendMsg.getMsgId(), lastSendMsg.getSender()));
            getIMConversationMemberReadDaoDelegate().insertOrUpdateMemberRead(str, mapLoadIndexInfoToMap, needUpdateReadStateItem);
            if (!zBooleanValue) {
                ((ArrayList) list).add(p2PReadConversationInfo);
            }
        }
    }
}
