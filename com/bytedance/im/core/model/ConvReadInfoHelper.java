package com.bytedance.im.core.model;

import android.os.Handler;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.proto.ConversationParticipantReadIndex;
import com.bytedance.im.core.proto.ParticipantReadIndex;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConvReadInfoHelper extends MultiInstanceBaseObject implements IConvReadInfoHelper {
    public static final Companion g = new Companion();
    public static final int h = 1;
    public final ConcurrentHashMap<String, HashMap<Long, ParticipantIndexInfo>> a;
    public boolean b;
    public final List<String> c;
    public final Object d;
    public final Lazy e;
    public final ConvReadInfoHelper$conListObserver$1 f;

    public static final class Companion {
    }

    public final void g3() {
        if (!getIMClient().getOptions().isOpenReadInfoQuery) {
            return;
        }
        List<Conversation> allConversationSync = getConversationListModel().getAllConversationSync();
        ArrayList arrayList = (ArrayList) allConversationSync;
        if (arrayList.isEmpty()) {
            return;
        }
        this.b = true;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allConversationSync, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Conversation) it.next()).getConversationId());
        }
        updateNetReadInfo(arrayList2, "sdk_init");
    }

    @Override // com.bytedance.im.core.model.IConvReadInfoHelper
    public final HashMap<Long, ParticipantIndexInfo> getConReadInfo(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        return this.a.get(cid);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.bytedance.im.core.model.ConvReadInfoHelper$conListObserver$1] */
    public ConvReadInfoHelper(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = new ConcurrentHashMap<>();
        this.c = new ArrayList();
        this.d = new Object();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 84));
        this.f = new IConversationListObserver() { // from class: com.bytedance.im.core.model.ConvReadInfoHelper$conListObserver$1
            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ int getSortSeq() {
                return IConversationObserver.CC.$default$getSortSeq(this);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onAddMembers(List list) {
                IConversationObserver.CC.$default$onAddMembers(this, list);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onCreateConversation(Conversation conversation) {
                IConversationObserver.CC.$default$onCreateConversation(this, conversation);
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
            public final /* synthetic */ void onLoadMember2(String str, List list) {
                IConversationObserver.CC.$default$onLoadMember2(this, str, list);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onPreloadMember(Map map) {
                IConversationObserver.CC.$default$onPreloadMember(this, map);
            }

            @Override // com.bytedance.im.core.model.IConversationListObserver
            public final void onQueryConversationPage(List<Conversation> list, boolean z, long j, String str, TraceLog traceLog) {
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
            public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
                IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateMembers(List list) {
                IConversationObserver.CC.$default$onUpdateMembers(this, list);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationListObserver
            public final void onUpdateConversation2(UpdateConversationInfo updateConversationInfo) {
                if (updateConversationInfo != null) {
                    Conversation conversation = updateConversationInfo.conversation;
                    Conversation[] conversationArr = updateConversationInfo.conversations;
                    if (conversation == null && conversationArr == null) {
                        return;
                    }
                    if (conversation != null) {
                        ConvReadInfoHelper convReadInfoHelper = this.a;
                        synchronized (convReadInfoHelper.d) {
                            if (!convReadInfoHelper.a.containsKey(conversation.getConversationId())) {
                                List<String> list = convReadInfoHelper.c;
                                String conversationId = conversation.getConversationId();
                                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                                ((ArrayList) list).add(conversationId);
                            }
                        }
                        Handler handler = (Handler) this.a.e.getValue();
                        if (handler != null) {
                            ConvReadInfoHelper.g.getClass();
                            int i = ConvReadInfoHelper.h;
                            if (!QmiHandler.hasMessages2(handler, i)) {
                                handler.sendEmptyMessageDelayed(i, 5000L);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (conversationArr != null && conversationArr.length != 0) {
                        Iterator it = ArrayIteratorKt.iterator(conversationArr);
                        while (it.hasNext()) {
                            Conversation conversation2 = (Conversation) it.next();
                            ConvReadInfoHelper convReadInfoHelper2 = this.a;
                            synchronized (convReadInfoHelper2.d) {
                                if (!convReadInfoHelper2.a.containsKey(conversation2.getConversationId())) {
                                    List<String> list2 = convReadInfoHelper2.c;
                                    String conversationId2 = conversation2.getConversationId();
                                    Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                                    ((ArrayList) list2).add(conversationId2);
                                }
                            }
                            Handler handler2 = (Handler) this.a.e.getValue();
                            if (handler2 != null) {
                                ConvReadInfoHelper.g.getClass();
                                int i2 = ConvReadInfoHelper.h;
                                if (!QmiHandler.hasMessages2(handler2, i2)) {
                                    handler2.sendEmptyMessageDelayed(i2, 5000L);
                                }
                            }
                        }
                    }
                }
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateConversation(Conversation conversation, int i) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                IConversationObserver.CC.$default$onUpdateConversation(this, conversation, i);
                ConvReadInfoHelper convReadInfoHelper = this.a;
                synchronized (convReadInfoHelper.d) {
                    if (!convReadInfoHelper.a.containsKey(conversation.getConversationId())) {
                        List<String> list = convReadInfoHelper.c;
                        String conversationId = conversation.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                        ((ArrayList) list).add(conversationId);
                    }
                }
                Handler handler = (Handler) this.a.e.getValue();
                if (handler != null) {
                    ConvReadInfoHelper.g.getClass();
                    int i2 = ConvReadInfoHelper.h;
                    if (!QmiHandler.hasMessages2(handler, i2)) {
                        handler.sendEmptyMessageDelayed(i2, 5000L);
                    }
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0169  */
    @Override // com.bytedance.im.core.model.IConvReadInfoHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.model.MessageReadStatusModel getMsgReadInfo(com.bytedance.im.core.model.Message r18) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.model.ConvReadInfoHelper.getMsgReadInfo(com.bytedance.im.core.model.Message):com.bytedance.im.core.model.MessageReadStatusModel");
    }

    public final void h3(List<ConversationParticipantReadIndex> netParticipantIndexInfoList) {
        List<Long> listEmptyList;
        ParticipantIndexInfo participantIndexInfo;
        Long l;
        Intrinsics.checkNotNullParameter(netParticipantIndexInfoList, "netParticipantIndexInfoList");
        if (!getIMClient().getOptions().isOpenReadInfoQuery) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ConvReadInfoHelperimczy updateReadInfo netParticipantIndexInfoList = ");
        sb.append(netParticipantIndexInfoList);
        logd(StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        for (ConversationParticipantReadIndex conversationParticipantReadIndex : netParticipantIndexInfoList) {
            String str = conversationParticipantReadIndex.conversation_id;
            HashMap<Long, ParticipantIndexInfo> map2 = this.a.get(str);
            if (map2 == null) {
                map2 = new HashMap<>();
            }
            for (ParticipantReadIndex participantReadIndex : conversationParticipantReadIndex.participantReadIndex) {
                HashMap<Long, ParticipantIndexInfo> map3 = this.a.get(str);
                if (map3 == null || (participantIndexInfo = map3.get(participantReadIndex.user_id)) == null) {
                    participantIndexInfo = new ParticipantIndexInfo();
                }
                if (getIMClient().getOptions().isNewMemberCalculateInRead && (l = participantReadIndex.index_min) != null) {
                    participantIndexInfo.setMinIndex(l.longValue());
                }
                Long user_id = participantReadIndex.user_id;
                Intrinsics.checkNotNullExpressionValue(user_id, "user_id");
                participantIndexInfo.setUid(user_id.longValue());
                participantIndexInfo.setConversationId(str);
                long readIndex = participantIndexInfo.getReadIndex();
                Long l2 = participantReadIndex.index;
                if (l2 == null || readIndex != l2.longValue()) {
                    Long index = participantReadIndex.index;
                    Intrinsics.checkNotNullExpressionValue(index, "index");
                    participantIndexInfo.setReadIndex(index.longValue());
                    participantIndexInfo.setReadOrder(participantReadIndex.index.longValue() * 1000);
                    if (!map.containsKey(str)) {
                        map.put(str, new HashMap());
                    }
                    HashMap map4 = (HashMap) map.get(str);
                    if (map4 != null) {
                        map4.put(participantReadIndex.user_id, participantIndexInfo);
                    }
                }
                map2.put(Long.valueOf(participantIndexInfo.getUid()), participantIndexInfo);
            }
            this.a.put(str, map2);
        }
        Set<String> setKeySet = this.a.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        if (getIMClient().getOptions().isOpenReadInfoQuery) {
            HashMap map5 = new HashMap();
            for (String str2 : setKeySet) {
                HashMap<Long, ParticipantIndexInfo> map6 = this.a.get(str2);
                if (map6 == null) {
                    map6 = new HashMap<>();
                }
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : new HashMap(map6).entrySet()) {
                    Conversation conversation = getConversationListModel().getConversation(str2);
                    if (conversation == null || (listEmptyList = conversation.getMemberIds()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    long uid = ((ParticipantIndexInfo) entry.getValue()).getUid();
                    if ((!listEmptyList.isEmpty()) && !listEmptyList.contains(Long.valueOf(uid))) {
                        arrayList.add(Long.valueOf(uid));
                    }
                }
                Iterator it = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    map6.remove(Long.valueOf(((Number) next).longValue()));
                }
                map5.put(str2, arrayList);
            }
            if (!map5.isEmpty()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" ConvReadInfoHelpercheckRemoveNotMemberData deleteMap = ");
                sb2.append(map5);
                logd(StringBuilderCache.release(sb2));
                for (Map.Entry entry2 : map5.entrySet()) {
                    getIMConversationMemberReadDaoDelegate().removeMember((String) entry2.getKey(), (List) entry2.getValue());
                }
            }
        }
        if (getIMClient().getOptions().isOpenReadInfoQuery && (!map.isEmpty())) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" ConvReadInfoHelperimczy callUpdateReadIndex = ");
            sb3.append(map);
            logd(StringBuilderCache.release(sb3));
            final Set<String> setKeySet2 = map.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
            for (String str3 : setKeySet2) {
                getIMConversationMemberReadDaoDelegate().insertOrUpdateMemberReadIndex(str3, (Map) map.get(str3));
            }
            ThreadUtils.LIZJ(new Runnable() { // from class: com.bytedance.im.core.model.ConvReadInfoHelper$callUpdateReadIndex$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ObserverUtils observerUtils = this.a.getObserverUtils();
                    ArrayList arrayList2 = new ArrayList(setKeySet2);
                    Iterator it2 = ((CopyOnWriteArraySet) observerUtils.f7858m).iterator();
                    while (it2.hasNext()) {
                        ((IReadInfoUpdateListener) it2.next()).onConReadInfoUpdate(arrayList2);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.im.core.model.IConvReadInfoHelper
    public final void updateNetReadInfo(List<String> cidList, String from) {
        Intrinsics.checkNotNullParameter(cidList, "cidList");
        Intrinsics.checkNotNullParameter(from, "from");
        if (!getIMClient().getOptions().isOpenReadInfoQuery) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<String> it = cidList.iterator();
        while (it.hasNext()) {
            Conversation conversation = getConversationListModel().getConversation(it.next());
            if (conversation != null) {
                arrayList2.add(conversation);
            }
        }
        Iterator it2 = arrayList2.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Conversation conversation2 = (Conversation) next;
            if (conversation2.getLastMessage() != null) {
                arrayList.add(conversation2.getLastMessage());
            }
        }
        getBatchGetMultiConversationParticipantsReadIndexHelper().g3(from, arrayList, null);
    }
}
