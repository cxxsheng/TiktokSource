package com.bytedance.im.core.internal.link.mi;

import X.InterfaceC20439214rb;
import android.os.Message;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.exp.ImGroupMemberVersionExp;
import com.bytedance.im.core.exp.ImSdkGetConvInfoDowngradeSettings;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoListHandler;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.SaveConvResult;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.im.core.utils.aggregation.AggregationTrigger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes37.dex */
public class WaitChecker extends MultiInstanceBaseObject implements InterfaceC20439214rb, IHandle {
    public final IImHandler a;
    public final Map<Integer, Map<String, MessageBody>> b;
    public final Map<Long, Map<Integer, Map<String, MessageBody>>> c;
    public final Map<Integer, Map<String, List<IRequestListener<Conversation>>>> d;
    public final Map<Long, Map<Integer, Map<String, List<IRequestListener<Conversation>>>>> e;
    public final Map<Integer, Map<String, List<MessageBody>>> f;
    public final Set<String> g;
    public final Map<Integer, Map<Long, MessageBody>> h;
    public volatile boolean i;
    public volatile boolean j;
    public final Runnable k;

    @Override // X.InterfaceC20439214rb
    public final void LLLLLILLIL() {
        this.i = true;
    }

    @Override // X.InterfaceC20439214rb
    public final boolean LLLILZLLLI() {
        return this.i;
    }

    public final void o3() {
        if (ImGroupMemberVersionExp.LIZ(this.imSdkContext)) {
            getAggregationManager().h3(AggregationTrigger.MANUAL_TRIGGER_GET_CONV_MEMBER_LIST);
        }
    }

    public final void p3() {
        ((ConcurrentHashMap) this.b).clear();
        ((ConcurrentHashMap) this.d).clear();
        ((ConcurrentHashMap) this.c).clear();
        ((ConcurrentHashMap) this.e).clear();
        ((ConcurrentHashMap) this.f).clear();
        ((CopyOnWriteArraySet) this.g).clear();
        ((ConcurrentHashMap) this.h).clear();
    }

    public WaitChecker(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.a = getExecutorFactory().b3(this);
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        this.d = new ConcurrentHashMap();
        this.e = new ConcurrentHashMap();
        this.f = new ConcurrentHashMap();
        this.g = new CopyOnWriteArraySet();
        this.h = new ConcurrentHashMap();
        this.i = false;
        this.j = false;
        this.k = new Runnable() { // from class: com.bytedance.im.core.internal.link.mi.WaitChecker.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WaitChecker.this.logi("wait checker time out ,check wait now");
                WaitChecker.this.n3(false);
            }
        };
    }

    @Override // com.bytedance.im.core.utils.IHandle
    public final void handleMsg(Message message) {
        boolean z;
        HashMap map;
        if (message == null) {
            return;
        }
        int i = message.what;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WaitChecker  handleMsg downgradeGetConversationInfo downgradeDelay=");
        sb.append(i);
        logi(StringBuilderCache.release(sb));
        this.a.removeMessages(i);
        if (message.obj == Boolean.TRUE) {
            z = true;
        } else {
            z = false;
        }
        long j = i;
        Map map2 = (Map) ((ConcurrentHashMap) this.c).get(Long.valueOf(j));
        if (map2 != null && !map2.isEmpty()) {
            Map concurrentHashMap = (Map) ((ConcurrentHashMap) this.e).get(Long.valueOf(j));
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap();
            }
            for (Integer num : map2.keySet()) {
                Map map3 = (Map) map2.get(num);
                if (map3 != null && !map3.isEmpty()) {
                    final HashMap map4 = new HashMap();
                    Map map5 = (Map) concurrentHashMap.get(num);
                    while (true) {
                        map = null;
                        for (Object obj : map3.keySet()) {
                            Object obj2 = map3.get(obj);
                            if (obj2 != null) {
                                if (map == null) {
                                    map = new HashMap();
                                }
                                map.put(obj, obj2);
                                if (map5 != null && map5.get(obj) != null) {
                                    map4.put(obj, map5.get(obj));
                                    map5.remove(obj);
                                }
                                if (map.size() == 30) {
                                    break;
                                }
                            }
                        }
                        new GetConversationInfoListHandler(this.imSdkContext, z, new IRequestListener<List<SaveConvResult>>() { // from class: com.bytedance.im.core.internal.link.mi.WaitChecker.4
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                WaitChecker.this.logi("WaitChecker call wait conversation fail");
                                WaitChecker.this.l3(map4, iMError);
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(List<SaveConvResult> list) {
                                WaitChecker.this.logi("WaitChecker call wait conversation success");
                                WaitChecker.this.m3(list, map4);
                            }
                        }).F3(num.intValue(), map);
                        map4 = new HashMap();
                    }
                    new GetConversationInfoListHandler(this.imSdkContext, z, new IRequestListener<List<SaveConvResult>>() { // from class: com.bytedance.im.core.internal.link.mi.WaitChecker.5
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            WaitChecker.this.logi("WaitChecker call wait conversation fail");
                            WaitChecker.this.l3(map4, iMError);
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(List<SaveConvResult> list) {
                            WaitChecker.this.logi("WaitChecker call wait conversation success");
                            WaitChecker.this.m3(list, map4);
                        }
                    }).F3(num.intValue(), map);
                    ((ConcurrentHashMap) this.c).remove(Long.valueOf(j));
                }
            }
        }
    }

    public final void n3(boolean z) {
        HashMap map;
        QmiHandler.removeCallbacks2(getExecutorFactory().a, this.k);
        if (!((ConcurrentHashMap) this.b).isEmpty()) {
            for (Integer num : ((ConcurrentHashMap) this.b).keySet()) {
                Map map2 = (Map) ((ConcurrentHashMap) this.b).get(num);
                if (map2 != null && !map2.isEmpty()) {
                    final HashMap map3 = new HashMap();
                    Map map4 = (Map) ((ConcurrentHashMap) this.d).get(num);
                    while (true) {
                        map = null;
                        for (Object obj : map2.keySet()) {
                            Object obj2 = map2.get(obj);
                            if (obj2 != null) {
                                if (map == null) {
                                    map = new HashMap();
                                }
                                map.put(obj, obj2);
                                synchronized (this.d) {
                                    if (map4 != null) {
                                        if (map4.get(obj) != null) {
                                            map3.put(obj, (List) map4.get(obj));
                                            map4.remove(obj);
                                        }
                                    }
                                }
                                if (map.size() == 30) {
                                    break;
                                }
                            }
                        }
                        new GetConversationInfoListHandler(this.imSdkContext, z, new IRequestListener<List<SaveConvResult>>() { // from class: com.bytedance.im.core.internal.link.mi.WaitChecker.2
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                WaitChecker.this.logi("WaitChecker call wait conversation fail");
                                WaitChecker.this.l3(map3, iMError);
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(List<SaveConvResult> list) {
                                WaitChecker.this.logi("WaitChecker call wait conversation success");
                                WaitChecker.this.m3(list, map3);
                            }
                        }).F3(num.intValue(), map);
                        map3 = new HashMap();
                    }
                    new GetConversationInfoListHandler(this.imSdkContext, z, new IRequestListener<List<SaveConvResult>>() { // from class: com.bytedance.im.core.internal.link.mi.WaitChecker.3
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            WaitChecker.this.logi("WaitChecker call wait conversation fail");
                            WaitChecker.this.l3(map3, iMError);
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(List<SaveConvResult> list) {
                            WaitChecker.this.logi("WaitChecker call wait conversation success");
                            WaitChecker.this.m3(list, map3);
                        }
                    }).F3(num.intValue(), map);
                    ((ConcurrentHashMap) this.b).put(num, new ConcurrentHashMap());
                }
            }
        }
        if (!((ConcurrentHashMap) this.h).isEmpty()) {
            for (Integer num2 : ((ConcurrentHashMap) this.h).keySet()) {
                getIMHandlerCenter().getConversationSubInfoList(num2.intValue(), (Map) ((ConcurrentHashMap) this.h).get(num2));
                ((ConcurrentHashMap) this.h).put(num2, new ConcurrentHashMap());
            }
        }
        if (!((CopyOnWriteArraySet) this.g).isEmpty()) {
            Iterator it = ((CopyOnWriteArraySet) this.g).iterator();
            while (it.hasNext()) {
                getIMHandlerCenter().loadMember((String) it.next());
            }
            ((CopyOnWriteArraySet) this.g).clear();
        }
        if (!((ConcurrentHashMap) this.c).isEmpty()) {
            Iterator it2 = ((ConcurrentHashMap) this.c).keySet().iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Long) it2.next()).intValue();
                if (!this.a.hasMessages(iIntValue)) {
                    Message messageObtainMessage = this.a.obtainMessage(iIntValue);
                    messageObtainMessage.obj = Boolean.valueOf(z);
                    this.a.sendMessageDelayed(messageObtainMessage, iIntValue);
                }
            }
        }
        if (ImGroupMemberVersionExp.LIZ(this.imSdkContext)) {
            getAggregationManager().h3(AggregationTrigger.MANUAL_TRIGGER_GET_CONV_MEMBER_LIST);
        }
    }

    public final void t3(int i, Long l) {
        if (((ConcurrentHashMap) this.h).containsKey(Integer.valueOf(i))) {
            ((Map) ((ConcurrentHashMap) this.h).get(Integer.valueOf(i))).remove(l);
        }
    }

    public final void i3(int i, com.bytedance.im.core.model.Message message) {
        if (message == null) {
            return;
        }
        MessageBody.Builder builder = new MessageBody.Builder();
        builder.conversation_id(message.getConversationId());
        builder.conversation_short_id(Long.valueOf(message.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(message.getConversationType()));
        builder.create_time(Long.valueOf(message.getCreatedAt()));
        j3(i, builder.build(), null);
    }

    public final void k3(int i, MessageBody messageBody) {
        Long l = messageBody.sub_conversation_short_id;
        if (l != null && l.longValue() > 0) {
            if (((ConcurrentHashMap) this.h).get(Integer.valueOf(i)) == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                concurrentHashMap.put(messageBody.sub_conversation_short_id, messageBody);
                ((ConcurrentHashMap) this.h).put(Integer.valueOf(i), concurrentHashMap);
                return;
            }
            ((Map) ((ConcurrentHashMap) this.h).get(Integer.valueOf(i))).put(messageBody.sub_conversation_short_id, messageBody);
        }
    }

    public final <T> void l3(Map<String, List<IRequestListener<T>>> map, IMError iMError) {
        if (map != null && !map.isEmpty()) {
            Iterator<Map.Entry<String, List<IRequestListener<T>>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                List<IRequestListener<T>> value = it.next().getValue();
                if (value != null && !value.isEmpty()) {
                    for (IRequestListener<T> iRequestListener : value) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("callbackWaitConversationFail ");
                        sb.append(iRequestListener);
                        logi(StringBuilderCache.release(sb));
                        iRequestListener.onFailure(iMError);
                    }
                }
            }
        }
    }

    public final boolean r3(int i, String str) {
        Map map;
        if (((ConcurrentHashMap) this.b).containsKey(Integer.valueOf(i))) {
            Map map2 = (Map) ((ConcurrentHashMap) this.b).get(Integer.valueOf(i));
            if (map2 != null && map2.containsKey(str)) {
                return true;
            }
        }
        for (Map map3 : ((ConcurrentHashMap) this.c).values()) {
            if (map3 != null && (map = (Map) map3.get(Integer.valueOf(i))) != null && map.containsKey(str)) {
                return true;
            }
        }
        return false;
    }

    public final void s3(int i, String str) {
        Map map;
        if (((ConcurrentHashMap) this.b).containsKey(Integer.valueOf(i))) {
            Map map2 = (Map) ((ConcurrentHashMap) this.b).get(Integer.valueOf(i));
            if (map2 != null) {
                map2.remove(str);
            }
        }
        for (Map map3 : ((ConcurrentHashMap) this.c).values()) {
            if (map3 != null && (map = (Map) map3.get(Integer.valueOf(i))) != null) {
                map.remove(str);
            }
        }
    }

    public final void m3(List list, Map map) {
        String str;
        if (map != null && !map.isEmpty()) {
            if (list != null && !list.isEmpty()) {
                HashMap map2 = new HashMap();
                if (list.size() != 0) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        SaveConvResult saveConvResult = (SaveConvResult) it.next();
                        if (saveConvResult != null && (str = saveConvResult.LIZ) != null) {
                            map2.put(str, saveConvResult);
                        }
                    }
                }
                for (Map.Entry entry : map.entrySet()) {
                    List<IRequestListener> list2 = (List) entry.getValue();
                    if (list2 != null && list2.size() != 0) {
                        SaveConvResult saveConvResult2 = (SaveConvResult) map2.get(entry.getKey());
                        if (list2.size() != 0) {
                            for (IRequestListener iRequestListener : list2) {
                                if (saveConvResult2 != null && !saveConvResult2.LJFF) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("callbackWaitConversationSuccess in callbackResult ");
                                    sb.append(iRequestListener);
                                    logi(StringBuilderCache.release(sb));
                                    iRequestListener.onSuccess(saveConvResult2.LIZIZ);
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("callbackWaitConversationFail in callbackResult ");
                                    sb2.append(iRequestListener);
                                    logi(StringBuilderCache.release(sb2));
                                    IMError iMError = IMError.LIZIZ().LIZ;
                                    iMError.LIZ = 0;
                                    iMError.LIZJ = "conversation not found";
                                    iRequestListener.onFailure(iMError);
                                }
                            }
                        }
                    }
                }
                return;
            }
            logi("result is null, callback fail");
            IMError iMError2 = IMError.LIZIZ().LIZ;
            iMError2.LIZ = -1;
            iMError2.LIZJ = "result is null, callback fail";
            l3(map, iMError2);
        }
    }

    public final void j3(int i, MessageBody messageBody, IRequestListener<Conversation> iRequestListener) {
        if (messageBody != null && messageBody.conversation_id != null && messageBody.conversation_short_id != null && messageBody.conversation_type != null) {
            TransmitHandler transmitHandler = getExecutorFactory().a;
            QmiHandler.removeCallbacks2(transmitHandler, this.k);
            transmitHandler.postDelayed(this.k, 5000L);
            if (((ConcurrentHashMap) this.b).get(Integer.valueOf(i)) == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                concurrentHashMap.put(messageBody.conversation_id, messageBody);
                ((ConcurrentHashMap) this.b).put(Integer.valueOf(i), concurrentHashMap);
            } else {
                ((Map) ((ConcurrentHashMap) this.b).get(Integer.valueOf(i))).put(messageBody.conversation_id, messageBody);
            }
            if (iRequestListener != null) {
                synchronized (this.d) {
                    Map map = (Map) ((ConcurrentHashMap) this.d).get(Integer.valueOf(i));
                    if (map == null) {
                        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(iRequestListener);
                        concurrentHashMap2.put(messageBody.conversation_id, linkedList);
                        ((ConcurrentHashMap) this.d).put(Integer.valueOf(i), concurrentHashMap2);
                    } else {
                        List list = (List) map.get(messageBody.conversation_id);
                        if (list != null) {
                            list.add(iRequestListener);
                        } else {
                            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                            copyOnWriteArrayList.add(iRequestListener);
                            map.put(messageBody.conversation_id, copyOnWriteArrayList);
                        }
                    }
                }
            }
        }
    }

    public final long q3(int i, int i2, int i3, String str) {
        if (i3 == 0 && i == MessageType.MESSAGE_TYPE_COMMAND.getValue() && i2 == 7) {
            return ImSdkGetConvInfoDowngradeSettings.LIZ(this.imSdkContext, getConversationListModel().LJLILLLLZI(str, false));
        }
        return 0L;
    }

    public final void g3(int i, long j, IRequestListener iRequestListener, MessageBody messageBody) {
        Map concurrentHashMap = (Map) ((ConcurrentHashMap) this.c).get(Long.valueOf(j));
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap();
            ((ConcurrentHashMap) this.c).put(Long.valueOf(j), concurrentHashMap);
        }
        Map concurrentHashMap2 = (Map) ((ConcurrentHashMap) this.e).get(Long.valueOf(j));
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap();
            ((ConcurrentHashMap) this.e).put(Long.valueOf(j), concurrentHashMap2);
        }
        if (messageBody != null && messageBody.conversation_id != null && messageBody.conversation_short_id != null && messageBody.conversation_type != null) {
            Map map = (Map) concurrentHashMap.get(Integer.valueOf(i));
            if (map == null) {
                ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
                concurrentHashMap3.put(messageBody.conversation_id, messageBody);
                concurrentHashMap.put(Integer.valueOf(i), concurrentHashMap3);
            } else {
                map.put(messageBody.conversation_id, messageBody);
            }
            Map map2 = (Map) concurrentHashMap2.get(Integer.valueOf(i));
            if (map2 == null) {
                ConcurrentHashMap concurrentHashMap4 = new ConcurrentHashMap();
                LinkedList linkedList = new LinkedList();
                linkedList.add(iRequestListener);
                concurrentHashMap4.put(messageBody.conversation_id, linkedList);
                concurrentHashMap2.put(Integer.valueOf(i), concurrentHashMap4);
                return;
            }
            List list = (List) map2.get(messageBody.conversation_id);
            if (list != null) {
                list.add(iRequestListener);
                return;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            copyOnWriteArrayList.add(iRequestListener);
            map2.put(messageBody.conversation_id, copyOnWriteArrayList);
        }
    }

    public final void h3(int i, long j, int i2, long j2, String str) {
        MessageBody.Builder builder = new MessageBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(j));
        builder.conversation_type(Integer.valueOf(i2));
        builder.create_time(Long.valueOf(j2));
        j3(i, builder.build(), null);
    }
}
