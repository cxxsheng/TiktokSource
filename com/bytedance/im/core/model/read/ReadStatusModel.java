package com.bytedance.im.core.model.read;

import X.C1711000uW7;
import X.C966880b9v;
import X.InterfaceC20389014jV;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.GroupMemberUpdateFetchMinIndexConfig;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.P2PReadNotifyContent;
import com.bytedance.im.core.model.ParticipantIndexInfo;
import com.bytedance.im.core.model.read.NeedUpdateReadStateItem;
import com.bytedance.im.core.model.read.ReadStatusModel;
import com.bytedance.im.core.proto.ParticipantMinIndex;
import com.bytedance.im.core.proto.ParticipantReadIndex;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class ReadStatusModel extends MultiInstanceBaseObject implements IHandle, InterfaceC20389014jV {
    public final boolean a;
    public volatile boolean b;
    public IRequestListener<Pair<String, Pair<List<Long>, List<Long>>>> c;
    public Map<Long, ParticipantIndexInfo> d;
    public long e;
    public final LruCache<Long, Long> f;
    public Message g;
    public final String h;
    public final IImHandler i;
    public boolean j;

    /* renamed from: com.bytedance.im.core.model.read.ReadStatusModel$1, reason: invalid class name */
    public class AnonymousClass1 implements IRequestListener<List<ParticipantReadIndex>> {
        public final /* synthetic */ Message a;
        public final /* synthetic */ IRequestListener b;

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onFailure(IMError iMError) {
            ReadStatusModel.this.i3(this.a, this.b);
        }

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onSuccess(List<ParticipantReadIndex> list) {
            final List<ParticipantReadIndex> list2 = list;
            final Message message = this.a;
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14jM
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    long jLongValue;
                    long jLongValue2;
                    long orderIndex;
                    ReadStatusModel.AnonymousClass1 anonymousClass1 = this.a;
                    Message message2 = message;
                    List list3 = list2;
                    ReadStatusModel readStatusModel = ReadStatusModel.this;
                    readStatusModel.getClass();
                    String conversationId = message2.getConversationId();
                    if (TextUtils.isEmpty(conversationId)) {
                        return null;
                    }
                    NeedUpdateReadStateItem needUpdateReadStateItemK3 = readStatusModel.k3(conversationId);
                    Map<Long, ParticipantIndexInfo> map = readStatusModel.d;
                    if (map != null && !map.isEmpty()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("map size");
                        sb.append(readStatusModel.d.size());
                        readStatusModel.logi(StringBuilderCache.release(sb));
                        if (list3 != null && !list3.isEmpty()) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            int size = list3.size();
                            ParticipantIndexInfo participantIndexInfo = readStatusModel.d.get(Long.valueOf(readStatusModel.getUid()));
                            if (participantIndexInfo != null) {
                                readStatusModel.f.put(Long.valueOf(participantIndexInfo.getReadIndex()), Long.valueOf(participantIndexInfo.getReadOrder()));
                            }
                            readStatusModel.f.put(Long.valueOf(message2.getIndex()), Long.valueOf(message2.getOrderIndex()));
                            for (int i = 0; i < size; i++) {
                                ParticipantReadIndex participantReadIndex = (ParticipantReadIndex) list3.get(i);
                                if (participantReadIndex != null) {
                                    Long l = participantReadIndex.user_id;
                                    if (l != null) {
                                        jLongValue = l.longValue();
                                    } else {
                                        jLongValue = 0;
                                    }
                                    Long l2 = participantReadIndex.index;
                                    if (l2 != null) {
                                        jLongValue2 = l2.longValue();
                                    } else {
                                        jLongValue2 = 0;
                                    }
                                    ParticipantIndexInfo participantIndexInfo2 = readStatusModel.d.get(Long.valueOf(jLongValue));
                                    if (participantIndexInfo2 != null && participantIndexInfo2.getReadIndex() == jLongValue2) {
                                        orderIndex = participantIndexInfo2.getReadOrder();
                                    } else {
                                        Long l3 = readStatusModel.f.get(Long.valueOf(jLongValue2));
                                        if (l3 != null) {
                                            orderIndex = l3.longValue();
                                        } else {
                                            String conversationId2 = message2.getConversationId();
                                            if (ImSdkHighFreqSqlOpt2AB.LIZ(readStatusModel.imSdkContext)) {
                                                orderIndex = -1;
                                            } else {
                                                orderIndex = readStatusModel.getIMMsgDaoDelegate().getOrderIndex(conversationId2, jLongValue2);
                                            }
                                            readStatusModel.f.put(Long.valueOf(jLongValue2), Long.valueOf(orderIndex));
                                        }
                                    }
                                    readStatusModel.logi("the userId:" + message2.getSender() + ",read uid:" + jLongValue + ",readIndex: " + jLongValue2 + " readOrder: " + orderIndex);
                                    if (participantIndexInfo2 != null) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("readUid=");
                                        sb2.append(participantIndexInfo2.getUid());
                                        sb2.append(", currentReadIndex=");
                                        sb2.append(participantIndexInfo2.getReadIndex());
                                        sb2.append(", currentReadOrder=");
                                        sb2.append(participantIndexInfo2.getReadOrder());
                                        sb2.append(", newReadIndex=");
                                        sb2.append(jLongValue2);
                                        sb2.append(", newReadOrder=");
                                        sb2.append(orderIndex);
                                        readStatusModel.logi(StringBuilderCache.release(sb2));
                                        if (orderIndex > 0) {
                                            if (orderIndex > participantIndexInfo2.getReadOrder()) {
                                                participantIndexInfo2.setReadIndex(jLongValue2);
                                                participantIndexInfo2.setReadOrder(orderIndex);
                                                needUpdateReadStateItemK3.LIZ.add(Long.valueOf(jLongValue));
                                            }
                                        } else if (jLongValue2 > participantIndexInfo2.getReadIndex()) {
                                            participantIndexInfo2.setReadIndex(jLongValue2);
                                            participantIndexInfo2.e = -1L;
                                            needUpdateReadStateItemK3.LIZ.add(Long.valueOf(jLongValue));
                                        }
                                    }
                                }
                            }
                            IMPerfMonitor iMPerfMonitor = readStatusModel.getIMPerfMonitor();
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            int size2 = readStatusModel.f.size();
                            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
                            teaEventMonitorBuilder.LIZ = "im_sdk_update_read_index";
                            teaEventMonitorBuilder.LIZ(conversationId, "conversation_id");
                            teaEventMonitorBuilder.LIZ(Long.valueOf(jCurrentTimeMillis2), "cost_time");
                            teaEventMonitorBuilder.LIZ(Integer.valueOf(size2), "cache_size");
                            teaEventMonitorBuilder.LJ(1.0f);
                        } else {
                            readStatusModel.logi("readIndexList null or empty");
                        }
                    } else {
                        readStatusModel.logi("map is empty");
                    }
                    return new Pair(needUpdateReadStateItemK3, readStatusModel.d);
                }
            };
            final IRequestListener iRequestListener = this.b;
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14jN
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    ReadStatusModel.AnonymousClass1 anonymousClass1 = this.a;
                    final Message message2 = message;
                    IRequestListener<Pair<List<Long>, List<Long>>> iRequestListener2 = iRequestListener;
                    final Pair pair = (Pair) obj;
                    final ReadStatusModel readStatusModel = ReadStatusModel.this;
                    readStatusModel.getClass();
                    if (pair == null) {
                        if (iRequestListener2 != null) {
                            iRequestListener2.onFailure(IMError.LIZ(RequestItem.g3(readStatusModel.imSdkContext, -9999)));
                            return;
                        }
                        return;
                    }
                    final Map<Long, ParticipantIndexInfo> map = (Map) pair.second;
                    if (map != null && !map.isEmpty()) {
                        message2.getConversationId();
                        boolean z = false;
                        if (message2.getConversationType() != IMEnum.ConversationType.SINGLE_CHAT) {
                            Iterator<Map.Entry<Long, ParticipantIndexInfo>> it = map.entrySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Map.Entry<Long, ParticipantIndexInfo> next = it.next();
                                if (next != null && next.getValue() != null && next.getValue().c < 0) {
                                    z = true;
                                    break;
                                }
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("needRequestMinIndex: ");
                        sb.append(z);
                        readStatusModel.logi(StringBuilderCache.release(sb));
                        if (z) {
                            readStatusModel.o3(message2.getConversationId(), message2, iRequestListener2);
                        } else {
                            readStatusModel.j3(message2, map, iRequestListener2);
                        }
                    } else {
                        readStatusModel.logi("map null");
                        if (iRequestListener2 != null) {
                            iRequestListener2.onSuccess(new Pair<>(Collections.emptyList(), Collections.emptyList()));
                        }
                    }
                    if (!((NeedUpdateReadStateItem) pair.first).LIZ()) {
                        return;
                    }
                    DbTaskParams dbTaskParams = new DbTaskParams("ReadStatusModel_onCallback", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14jQ
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            ReadStatusModel readStatusModel2 = readStatusModel;
                            Message message3 = message2;
                            return Boolean.valueOf(readStatusModel2.getIMConversationMemberReadDaoDelegate().insertOrUpdateMemberRead(message3.getConversationId(), map, (NeedUpdateReadStateItem) pair.first));
                        }
                    });
                    dbTaskParams.LJI = readStatusModel.getExecutorFactory().I0();
                    readStatusModel.executeDB(dbTaskParams);
                }
            };
            ReadStatusModel readStatusModel = ReadStatusModel.this;
            DbTaskParams dbTaskParams = new DbTaskParams("ReadStatusModel_updateReadIndex", DbType.CONV, DbAction.READ, DbExePriority.LOW, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            dbTaskParams.LJI = ReadStatusModel.this.getExecutorFactory().I0();
            readStatusModel.executeDB(dbTaskParams);
        }

        public AnonymousClass1(Message message, IRequestListener iRequestListener) {
            this.a = message;
            this.b = iRequestListener;
        }
    }

    /* renamed from: com.bytedance.im.core.model.read.ReadStatusModel$2, reason: invalid class name */
    public class AnonymousClass2 implements IRequestListener<List<ParticipantMinIndex>> {
        public final /* synthetic */ String a;
        public final /* synthetic */ Message b;
        public final /* synthetic */ IRequestListener c;

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onFailure(IMError iMError) {
            ReadStatusModel.this.i3(this.b, this.c);
        }

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onSuccess(List<ParticipantMinIndex> list) {
            final List<ParticipantMinIndex> list2 = list;
            final String str = this.a;
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14jJ
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    long jLongValue;
                    long jLongValue2;
                    ReadStatusModel.AnonymousClass2 anonymousClass2 = this.a;
                    String str2 = str;
                    List list3 = list2;
                    ReadStatusModel readStatusModel = ReadStatusModel.this;
                    readStatusModel.getClass();
                    if (TextUtils.isEmpty(str2)) {
                        return null;
                    }
                    NeedUpdateReadStateItem needUpdateReadStateItemK3 = readStatusModel.k3(str2);
                    Map<Long, ParticipantIndexInfo> map = readStatusModel.d;
                    if (map != null && !map.isEmpty()) {
                        HashSet hashSet = new HashSet();
                        if (list3 != null && !list3.isEmpty()) {
                            int size = list3.size();
                            for (int i = 0; i < size; i++) {
                                ParticipantMinIndex participantMinIndex = (ParticipantMinIndex) list3.get(i);
                                if (participantMinIndex != null) {
                                    Long l = participantMinIndex.user_id;
                                    if (l != null) {
                                        jLongValue = l.longValue();
                                    } else {
                                        jLongValue = 0;
                                    }
                                    Long l2 = participantMinIndex.index;
                                    if (l2 != null) {
                                        jLongValue2 = l2.longValue();
                                    } else {
                                        jLongValue2 = Long.MIN_VALUE;
                                    }
                                    hashSet.add(Long.valueOf(jLongValue));
                                    if (readStatusModel.d.get(Long.valueOf(jLongValue)) != null && jLongValue2 > readStatusModel.d.get(Long.valueOf(jLongValue)).getMinIndex()) {
                                        readStatusModel.d.get(Long.valueOf(jLongValue)).setMinIndex(jLongValue2);
                                        needUpdateReadStateItemK3.getNeedUpdateSet().add(Long.valueOf(jLongValue));
                                    }
                                }
                            }
                        }
                    } else {
                        readStatusModel.logi("map is empty");
                    }
                    return new Pair(needUpdateReadStateItemK3, readStatusModel.d);
                }
            };
            final Message message = this.b;
            final IRequestListener iRequestListener = this.c;
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14jK
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    ReadStatusModel.AnonymousClass2 anonymousClass2 = this.a;
                    final String str2 = str;
                    Message message2 = message;
                    IRequestListener<Pair<List<Long>, List<Long>>> iRequestListener2 = iRequestListener;
                    final Pair pair = (Pair) obj;
                    final ReadStatusModel readStatusModel = ReadStatusModel.this;
                    readStatusModel.getClass();
                    if (pair != null) {
                        final Map<Long, ParticipantIndexInfo> map = (Map) pair.second;
                        if (map != null && !map.isEmpty()) {
                            readStatusModel.logi("cal");
                            readStatusModel.j3(message2, map, iRequestListener2);
                        } else {
                            readStatusModel.logi("map null");
                            if (iRequestListener2 != null) {
                                iRequestListener2.onSuccess(new Pair<>(Collections.emptyList(), Collections.emptyList()));
                            }
                        }
                        if (((NeedUpdateReadStateItem) pair.first).LIZ()) {
                            DbTaskParams dbTaskParams = new DbTaskParams("ReadStatusModel_insertOrUpdateMemberRead", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14jL
                                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                public final Object LJLJLLL() {
                                    ReadStatusModel readStatusModel2 = readStatusModel;
                                    return Boolean.valueOf(readStatusModel2.getIMConversationMemberReadDaoDelegate().insertOrUpdateMemberRead(str2, map, (NeedUpdateReadStateItem) pair.first));
                                }
                            });
                            dbTaskParams.LJI = readStatusModel.getExecutorFactory().I0();
                            readStatusModel.executeDB(dbTaskParams);
                            return;
                        }
                        return;
                    }
                    if (iRequestListener2 == null) {
                        return;
                    }
                    iRequestListener2.onFailure(IMError.LIZ(RequestItem.g3(readStatusModel.imSdkContext, -9999)));
                }
            };
            ReadStatusModel readStatusModel = ReadStatusModel.this;
            DbTaskParams dbTaskParams = new DbTaskParams("ReadStatusModel_requestUpdateMinIndexAndCallback", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            dbTaskParams.LJI = ReadStatusModel.this.getExecutorFactory().I0();
            readStatusModel.executeDB(dbTaskParams);
        }

        public AnonymousClass2(String str, Message message, IRequestListener iRequestListener) {
            this.a = str;
            this.b = message;
            this.c = iRequestListener;
        }
    }

    @Override // com.bytedance.im.core.utils.IHandle
    public final void handleMsg(android.os.Message message) {
        if (message.what == 199904) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hand msg requestUpdateMinIndexAndCallback contain: ");
            sb.append(this.i.hasMessages(199904));
            logi(StringBuilderCache.release(sb));
            this.i.removeMessages(199904);
            o3(this.h, null, null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("hand msg requestUpdateMinIndexAndCallback contain: ");
            sb2.append(this.i.hasMessages(199904));
            logi(StringBuilderCache.release(sb2));
        }
    }

    @Override // X.InterfaceC20389014jV
    public final void m2(Conversation conversation) {
        long range_1000_more;
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId()) && conversation.getConversationId().equals(this.h)) {
            IMSdkContext context = this.imSdkContext;
            Intrinsics.checkNotNullParameter(context, "context");
            if (conversation.isGroupChat() && !context.isPigeon()) {
                int iLIZ = C966880b9v.LIZ(conversation);
                GroupMemberUpdateFetchMinIndexConfig groupMemberUpdateFetchMinIndexConfig = new GroupMemberUpdateFetchMinIndexConfig();
                ABSettingsManager.LIZ.getClass();
                GroupMemberUpdateFetchMinIndexConfig groupMemberUpdateFetchMinIndexConfig2 = (GroupMemberUpdateFetchMinIndexConfig) ABSettingsManager.LIZLLL(context, "im_group_member_update_fetch_min_index_setting", groupMemberUpdateFetchMinIndexConfig, true);
                IMLogInternal iMLogInternal = context.getIMLogInternal();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ImGroupMemberUpdateFetchMinIndexSetting getDelayTime config:");
                sb.append(groupMemberUpdateFetchMinIndexConfig2);
                sb.append(", conversationId:");
                sb.append(conversation.getConversationId());
                sb.append(", groupMemberLimit:");
                sb.append(iLIZ);
                sb.append(' ');
                iMLogInternal.i(StringBuilderCache.release(sb));
                if (iLIZ < 200) {
                    range_1000_more = groupMemberUpdateFetchMinIndexConfig2.getRange_less_200();
                } else if (iLIZ < 500) {
                    range_1000_more = groupMemberUpdateFetchMinIndexConfig2.getRange_200_500();
                } else if (iLIZ < 1000) {
                    range_1000_more = groupMemberUpdateFetchMinIndexConfig2.getRange_500_1000();
                } else {
                    range_1000_more = groupMemberUpdateFetchMinIndexConfig2.getRange_1000_more();
                }
                if (range_1000_more > 0) {
                    if (!this.i.hasMessages(199904)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onMemberChange delayValue:");
                        sb2.append(range_1000_more);
                        logi(StringBuilderCache.release(sb2));
                        IImHandler iImHandler = this.i;
                        iImHandler.sendMessageDelayed(iImHandler.obtainMessage(199904), range_1000_more);
                        return;
                    }
                    logi("onMemberChange hasMessages");
                    return;
                }
            }
            logi("onMemberChange request");
            o3(this.h, null, null);
        }
    }

    public final Pair<Boolean, Long> n3(Message message) {
        long orderIndex;
        Message message2 = this.g;
        P2PReadNotifyContent p2PReadNotifyContent = (P2PReadNotifyContent) GsonProtectorUtils.fromJson(GsonUtil.getGson(), message.getContent(), P2PReadNotifyContent.class);
        if (message2 != null && p2PReadNotifyContent != null) {
            long j = p2PReadNotifyContent.p2pSenderReadIndex;
            if (j > 0 && j >= message2.getIndex()) {
                long j2 = p2PReadNotifyContent.p2pSender;
                if (j2 > 0 && j2 != getUid()) {
                    k3(this.h);
                    Map<Long, ParticipantIndexInfo> map = this.d;
                    if (map != null && !map.isEmpty()) {
                        ParticipantIndexInfo participantIndexInfo = this.d.get(Long.valueOf(p2PReadNotifyContent.p2pSender));
                        if (participantIndexInfo != null && p2PReadNotifyContent.p2pSenderReadIndex > participantIndexInfo.getReadIndex()) {
                            participantIndexInfo.setReadIndex(p2PReadNotifyContent.p2pSenderReadIndex);
                            String str = this.h;
                            long j3 = p2PReadNotifyContent.p2pSenderReadIndex;
                            if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
                                orderIndex = -1;
                            } else {
                                orderIndex = getIMMsgDaoDelegate().getOrderIndex(str, j3);
                            }
                            participantIndexInfo.setReadOrder(orderIndex);
                            NeedUpdateReadStateItem needUpdateReadStateItem = new NeedUpdateReadStateItem();
                            needUpdateReadStateItem.getNeedUpdateSet().add(Long.valueOf(p2PReadNotifyContent.p2pSender));
                            getIMConversationMemberReadDaoDelegate().insertOrUpdateMemberRead(this.h, this.d, needUpdateReadStateItem);
                            Long lValueOf = Long.valueOf(p2PReadNotifyContent.p2pSender);
                            MessageUtils messageUtils = getMessageUtils();
                            String string = lValueOf.toString();
                            messageUtils.getClass();
                            if (Boolean.valueOf(MessageUtils.s3(message2, string)).booleanValue()) {
                                return new Pair<>(Boolean.FALSE, 0L);
                            }
                            return new Pair<>(Boolean.TRUE, Long.valueOf(p2PReadNotifyContent.p2pSender));
                        }
                        return new Pair<>(Boolean.FALSE, 0L);
                    }
                    return new Pair<>(Boolean.FALSE, 0L);
                }
            }
        }
        return new Pair<>(Boolean.FALSE, 0L);
    }

    public final NeedUpdateReadStateItem k3(final String str) {
        NeedUpdateReadStateItem needUpdateReadStateItem = new NeedUpdateReadStateItem();
        if (TextUtils.isEmpty(str)) {
            return needUpdateReadStateItem;
        }
        DbType dbType = DbType.CONV;
        DbExePriority dbExePriority = DbExePriority.NORMAL;
        HashSet hashSet = new HashSet((Collection) executeReadBlock("loadIndexInfoFromMemberAndReadDB", dbType, dbExePriority, new ArrayList(0), new ITaskRunnable() { // from class: X.14eO
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ReadStatusModel readStatusModel = this.a;
                return readStatusModel.getIMConversationMemberDaoDelegate().getMemberIdList(str);
            }
        }));
        new HashSet();
        new HashSet();
        new HashSet();
        Map<Long, ParticipantIndexInfo> map = this.d;
        if (map == null || map.isEmpty()) {
            Map<Long, ParticipantIndexInfo> map2 = (Map) executeReadBlock("loadIndexInfoToMap", dbType, dbExePriority, this.d, new ITaskRunnable() { // from class: X.14jT
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ReadStatusModel readStatusModel = this.a;
                    return readStatusModel.getIMConversationMemberReadDaoDelegate().loadIndexInfoToMap(str, readStatusModel.d);
                }
            });
            this.d = map2;
            l3("loadIndexInfoFromMemberAndReadDB", map2);
            Map<Long, ParticipantIndexInfo> map3 = this.d;
            if (map3 == null || map3.isEmpty()) {
                if (this.d == null) {
                    this.d = new HashMap();
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    if (l != null) {
                        ParticipantIndexInfo participantIndexInfo = new ParticipantIndexInfo();
                        participantIndexInfo.setConversationId(str);
                        participantIndexInfo.setUid(l.longValue());
                        participantIndexInfo.setMinIndex(-1L);
                        participantIndexInfo.setReadIndex(0L);
                        participantIndexInfo.e = -1L;
                        this.d.put(l, participantIndexInfo);
                        needUpdateReadStateItem.LIZ.add(l);
                    }
                }
            }
        }
        if (!this.d.isEmpty()) {
            Set<Long> setKeySet = this.d.keySet();
            HashSet hashSet2 = new HashSet(hashSet);
            hashSet2.addAll(setKeySet);
            hashSet2.removeAll(setKeySet);
            HashSet hashSet3 = new HashSet(hashSet);
            hashSet3.addAll(setKeySet);
            hashSet3.removeAll(hashSet);
            Iterator<Map.Entry<Long, ParticipantIndexInfo>> it2 = this.d.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<Long, ParticipantIndexInfo> next = it2.next();
                if (next != null && next.getKey() != null && hashSet3.contains(next.getKey())) {
                    it2.remove();
                    needUpdateReadStateItem.LIZIZ.add(next.getKey());
                }
            }
            if (!hashSet2.isEmpty()) {
                Conversation conversationJ3 = getIMConversationDaoReadDelegate().j3(str, "MessageModel.Load");
                Iterator it3 = hashSet2.iterator();
                while (it3.hasNext()) {
                    Long l2 = (Long) it3.next();
                    if (l2 != null) {
                        ParticipantIndexInfo participantIndexInfo2 = new ParticipantIndexInfo();
                        participantIndexInfo2.setConversationId(str);
                        participantIndexInfo2.setUid(l2.longValue());
                        if (conversationJ3 != null) {
                            participantIndexInfo2.setMinIndex(-(Math.max(conversationJ3.getLastMessageIndex(), conversationJ3.getReadIndex()) + 1));
                        } else {
                            participantIndexInfo2.setMinIndex(Long.MIN_VALUE);
                        }
                        participantIndexInfo2.setReadIndex(0L);
                        participantIndexInfo2.e = -1L;
                        this.d.put(l2, participantIndexInfo2);
                        needUpdateReadStateItem.LIZ.add(l2);
                    }
                }
            }
        }
        return needUpdateReadStateItem;
    }

    public final <T> void g3(final IRequestListener<T> iRequestListener, final T t2) {
        if (iRequestListener != null) {
            if (ThreadUtils.LIZIZ()) {
                iRequestListener.onSuccess(t2);
            } else {
                getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14jU
                    @Override // java.lang.Runnable
                    public final void run() {
                        iRequestListener.onSuccess(t2);
                    }
                });
            }
        }
    }

    public final void i3(final Message message, final IRequestListener<Pair<List<Long>, List<Long>>> iRequestListener) {
        logi("read_receiptgetReadAndAllByLocal");
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14jP
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ReadStatusModel readStatusModel = this.a;
                Message message2 = message;
                readStatusModel.getClass();
                if (message2 != null && message2.isSelf() && !message2.isDeleted()) {
                    readStatusModel.getMessageUtils().getClass();
                    if (MessageUtils.u3(message2) && !TextUtils.isEmpty(message2.getConversationId()) && message2.getConversationId().equals(readStatusModel.h)) {
                        Map<Long, ParticipantIndexInfo> map = readStatusModel.d;
                        if (map == null || map.isEmpty()) {
                            Map<Long, ParticipantIndexInfo> mapLoadIndexInfoToMap = readStatusModel.getIMConversationMemberReadDaoDelegate().loadIndexInfoToMap(message2.getConversationId(), readStatusModel.d);
                            readStatusModel.d = mapLoadIndexInfoToMap;
                            readStatusModel.l3("getReadAndAllByLocal", mapLoadIndexInfoToMap);
                        }
                        return readStatusModel.d;
                    }
                    return null;
                }
                return null;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14ey
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                ReadStatusModel readStatusModel = this.a;
                Message message2 = message;
                IRequestListener<Pair<List<Long>, List<Long>>> iRequestListener2 = iRequestListener;
                Map<Long, ParticipantIndexInfo> map = (Map) obj;
                readStatusModel.getClass();
                if (map != null && !map.isEmpty()) {
                    readStatusModel.j3(message2, map, iRequestListener2);
                } else {
                    if (iRequestListener2 == null) {
                        return;
                    }
                    iRequestListener2.onSuccess(new Pair<>(Collections.emptyList(), Collections.emptyList()));
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("ReadStatusModel_getReadAndAllByLocal", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJI = getExecutorFactory().I0();
        executeDB(dbTaskParams);
    }

    public final void l3(String str, Map map) {
        if (map != null && map.size() == 2) {
            for (ParticipantIndexInfo participantIndexInfo : map.values()) {
                if (participantIndexInfo != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("from=");
                    sb.append(str);
                    sb.append(", readUid=");
                    sb.append(participantIndexInfo.getUid());
                    sb.append(", readIndex=");
                    sb.append(participantIndexInfo.getReadIndex());
                    sb.append(", readOrder=");
                    sb.append(participantIndexInfo.getReadOrder());
                    logi(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public ReadStatusModel(IMSdkContext iMSdkContext, Boolean bool, String str) {
        super(iMSdkContext);
        this.d = new HashMap();
        this.e = 0L;
        this.f = new LruCache<>(100);
        this.i = getHostUtils().getHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this, true);
        this.j = false;
        this.a = bool.booleanValue();
        this.h = str;
    }

    public final void o3(String str, Message message, IRequestListener<Pair<List<Long>, List<Long>>> iRequestListener) {
        int conversationType;
        if (message != null) {
            conversationType = message.getConversationType();
        } else {
            Conversation conversation = getConversationListModel().getConversation(str);
            if (conversation != null) {
                conversationType = conversation.getConversationType();
            } else {
                conversationType = 0;
            }
        }
        if (conversationType == IMEnum.ConversationType.SINGLE_CHAT) {
            logi("skipped requesting conversationMinIndex in single chat");
            return;
        }
        this.j = true;
        logi("requestUpdateMinIndexAndCallback");
        ConversationListModel conversationListModel = getConversationListModel();
        conversationListModel.getIMHandlerCenter().getConversationMinIndex(str, new AnonymousClass2(str, message, iRequestListener));
    }

    public final void h3(Message message, boolean z, C1711000uW7 c1711000uW7) {
        if (message.isSelf() && !message.isDeleted()) {
            getMessageUtils().getClass();
            if (MessageUtils.u3(message) && !TextUtils.isEmpty(message.getConversationId()) && message.getConversationId().equals(this.h) && message.isSuccessOrNormal() && this.a) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("read_receipt, getMessageReadStatusAsync, msgSvrId:");
                sb.append(message.getMsgId());
                sb.append(", needRequestNet:");
                sb.append(z);
                logi(StringBuilderCache.release(sb));
                if (!z) {
                    i3(message, c1711000uW7);
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.e < getIMClient().getOptions().getMsgReadStatusMinNetRequestInterval) {
                    logi("request local");
                    i3(message, c1711000uW7);
                    return;
                }
                logi("request net");
                this.e = jCurrentTimeMillis;
                getConversationListModel().getIMHandlerCenter().getConversationReadIndex(message.getConversationId(), new AnonymousClass1(message, c1711000uW7));
                return;
            }
        }
        logi("read_receipt, getMessageReadStatusAsync failed");
        c1711000uW7.onFailure(IMError.LIZ(RequestItem.g3(this.imSdkContext, -1015)));
    }

    public final void j3(final Message message, Map<Long, ParticipantIndexInfo> map, final IRequestListener<Pair<List<Long>, List<Long>>> iRequestListener) {
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!context.isPigeon()) {
            if (message != null && !TextUtils.isEmpty(message.getConversationId()) && message.getConversationId().equals(this.h) && map != null && !map.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                final List<Long> arrayList2 = new ArrayList<>();
                m3(map, message, arrayList, arrayList2);
                HashMap map2 = new HashMap();
                if (!arrayList.isEmpty()) {
                    map2.put(message, new kotlin.Pair(arrayList, arrayList2));
                }
                final Pair pair = new Pair(arrayList, arrayList2);
                if (!map2.isEmpty()) {
                    getIMClient().getBridge().transformSafeReaders(map2, new Function2() { // from class: X.14ew
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ReadStatusModel readStatusModel = this.a;
                            Message message2 = message;
                            IRequestListener iRequestListener2 = iRequestListener;
                            List list = arrayList2;
                            Pair pair2 = pair;
                            Map map3 = (Map) obj;
                            readStatusModel.getClass();
                            if (map3 != null && map3.containsKey(Long.valueOf(message2.getMsgId()))) {
                                Object obj3 = map3.get(Long.valueOf(message2.getMsgId()));
                                if (obj3 != null) {
                                    readStatusModel.g3(iRequestListener2, new Pair(obj3, list));
                                } else {
                                    readStatusModel.g3(iRequestListener2, pair2);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                } else {
                    g3(iRequestListener, pair);
                    return;
                }
            }
            return;
        }
        List<Long> arrayList3 = new ArrayList<>();
        List<Long> arrayList4 = new ArrayList<>();
        if (message != null && !TextUtils.isEmpty(message.getConversationId()) && message.getConversationId().equals(this.h) && map != null && !map.isEmpty()) {
            m3(map, message, arrayList3, arrayList4);
        }
        Pair<List<Long>, List<Long>> pair2 = new Pair<>(arrayList3, arrayList4);
        if (iRequestListener == null) {
            return;
        }
        iRequestListener.onSuccess(pair2);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m3(java.util.Map<java.lang.Long, com.bytedance.im.core.model.ParticipantIndexInfo> r11, com.bytedance.im.core.model.Message r12, java.util.List<java.lang.Long> r13, java.util.List<java.lang.Long> r14) {
        /*
            r10 = this;
            java.util.Set r0 = r11.entrySet()
            java.util.Iterator r9 = r0.iterator()
        L8:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Lfa
            java.lang.Object r5 = r9.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            if (r5 == 0) goto L8
            java.lang.Object r0 = r5.getValue()
            if (r0 == 0) goto L8
            java.lang.Object r0 = r5.getValue()
            com.bytedance.im.core.model.ParticipantIndexInfo r0 = (com.bytedance.im.core.model.ParticipantIndexInfo) r0
            long r3 = r0.getUid()
            long r1 = r10.getUid()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L8
            java.lang.Object r0 = r5.getValue()
            com.bytedance.im.core.model.ParticipantIndexInfo r0 = (com.bytedance.im.core.model.ParticipantIndexInfo) r0
            long r0 = r0.getMinIndex()
            long r3 = java.lang.Math.abs(r0)
            long r1 = r12.getIndex()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L8
            java.lang.Object r2 = r5.getValue()
            com.bytedance.im.core.model.ParticipantIndexInfo r2 = (com.bytedance.im.core.model.ParticipantIndexInfo) r2
            long r7 = r2.getUid()
            java.lang.Long r1 = java.lang.Long.valueOf(r7)
            r0 = r14
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
            long r0 = r2.getReadIndex()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.Long r6 = java.lang.Long.valueOf(r7)
            com.bytedance.im.core.mi.IMSdkContext r0 = r10.imSdkContext
            boolean r0 = com.bytedance.im.core.exp.ImSdkReadJudgeUnifySettings.LIZ(r0)
            if (r0 == 0) goto Lc5
            com.bytedance.im.core.internal.utils.MessageUtils r0 = r10.getMessageUtils()
            boolean r2 = r0.p3(r12, r1, r6)
        L74:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ReadStatusModel msgId="
            r3.append(r0)
            long r0 = r12.getMsgId()
            r3.append(r0)
            java.lang.String r0 = ", uid="
            r3.append(r0)
            java.lang.Object r0 = r5.getValue()
            com.bytedance.im.core.model.ParticipantIndexInfo r0 = (com.bytedance.im.core.model.ParticipantIndexInfo) r0
            long r0 = r0.getUid()
            r3.append(r0)
            java.lang.String r0 = ", minIndex="
            r3.append(r0)
            java.lang.Object r0 = r5.getValue()
            com.bytedance.im.core.model.ParticipantIndexInfo r0 = (com.bytedance.im.core.model.ParticipantIndexInfo) r0
            long r0 = r0.getMinIndex()
            r3.append(r0)
            java.lang.String r0 = ", hasRead="
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            r10.logi(r0)
            if (r2 == 0) goto L8
            java.lang.Long r1 = java.lang.Long.valueOf(r7)
            r0 = r13
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
            goto L8
        Lc5:
            boolean r0 = r12.isIndexLocal()
            if (r0 != 0) goto Lf7
            long r3 = r1.longValue()
            long r1 = r12.getIndex()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto Lf7
            com.bytedance.im.core.internal.utils.MessageUtils r2 = r10.getMessageUtils()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = ""
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.getClass()
            boolean r0 = com.bytedance.im.core.internal.utils.MessageUtils.s3(r12, r0)
            if (r0 != 0) goto Lf7
            r2 = 1
            goto L74
        Lf7:
            r2 = 0
            goto L74
        Lfa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.model.read.ReadStatusModel.m3(java.util.Map, com.bytedance.im.core.model.Message, java.util.List, java.util.List):void");
    }
}
