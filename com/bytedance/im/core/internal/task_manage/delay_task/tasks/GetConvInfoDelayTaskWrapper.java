package com.bytedance.im.core.internal.task_manage.delay_task.tasks;

import android.text.TextUtils;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoListHandler;
import com.bytedance.im.core.internal.task_manage.delay_task.base.AbsDelayTaskWrapper;
import com.bytedance.im.core.internal.task_manage.delay_task.param.GetConvInfoTaskParam;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SaveConvResult;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class GetConvInfoDelayTaskWrapper extends AbsDelayTaskWrapper<GetConvInfoTaskParam> {
    public final Map<Integer, Map<String, List<GetConvInfoTaskParam>>> b;

    @Override // com.bytedance.im.core.internal.task_manage.delay_task.base.AbsDelayTaskWrapper
    public final void i3() {
        boolean z;
        if (!((ConcurrentHashMap) this.b).isEmpty()) {
            for (Integer num : ((ConcurrentHashMap) this.b).keySet()) {
                Map map = (Map) ((ConcurrentHashMap) this.b).get(num);
                if (map != null && !map.isEmpty()) {
                    HashMap map2 = new HashMap();
                    final HashMap map3 = new HashMap();
                    while (true) {
                        z = false;
                        for (Object obj : map.keySet()) {
                            List<GetConvInfoTaskParam> list = (List) map.get(obj);
                            if (list != null && !list.isEmpty()) {
                                synchronized (this) {
                                    map2.put(obj, ((GetConvInfoTaskParam) list.get(0)).LIZIZ);
                                    ArrayList arrayList = new ArrayList();
                                    for (GetConvInfoTaskParam getConvInfoTaskParam : list) {
                                        IRequestListener<Conversation> iRequestListener = getConvInfoTaskParam.LIZJ;
                                        if (iRequestListener != null) {
                                            arrayList.add(iRequestListener);
                                        }
                                        if (!z && !getConvInfoTaskParam.LIZLLL) {
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                    }
                                    map3.put(obj, arrayList);
                                    map.remove(obj);
                                }
                                if (map2.size() == 30) {
                                    break;
                                }
                            }
                        }
                        new GetConversationInfoListHandler(this.imSdkContext, z, new IRequestListener<List<SaveConvResult>>() { // from class: com.bytedance.im.core.internal.task_manage.delay_task.tasks.GetConvInfoDelayTaskWrapper.1
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                GetConvInfoDelayTaskWrapper.this.logi("DelayTaskWrapper", "GetConversationInfoListHandler fail");
                                GetConvInfoDelayTaskWrapper.this.n3(map3, iMError);
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(List<SaveConvResult> list2) {
                                GetConvInfoDelayTaskWrapper.this.logi("DelayTaskWrapper", "GetConversationInfoListHandler success");
                                GetConvInfoDelayTaskWrapper.this.o3(list2, map3);
                            }
                        }).F3(num.intValue(), map2);
                        map2 = new HashMap();
                        map3 = new HashMap();
                    }
                    if (map2.size() > 0) {
                        new GetConversationInfoListHandler(this.imSdkContext, z, new IRequestListener<List<SaveConvResult>>() { // from class: com.bytedance.im.core.internal.task_manage.delay_task.tasks.GetConvInfoDelayTaskWrapper.2
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                GetConvInfoDelayTaskWrapper.this.logi("DelayTaskWrapper", "GetConversationInfoListHandler fail");
                                GetConvInfoDelayTaskWrapper.this.n3(map3, iMError);
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(List<SaveConvResult> list2) {
                                GetConvInfoDelayTaskWrapper.this.logi("DelayTaskWrapper", "GetConversationInfoListHandler success");
                                GetConvInfoDelayTaskWrapper.this.o3(list2, map3);
                            }
                        }).F3(num.intValue(), map2);
                    }
                    ((ConcurrentHashMap) this.b).put(num, new ConcurrentHashMap());
                }
            }
        }
    }

    public GetConvInfoDelayTaskWrapper(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.b = new ConcurrentHashMap();
    }

    public final boolean q3(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator it = ((ConcurrentHashMap) this.b).values().iterator();
        while (it.hasNext()) {
            if (((Map) it.next()).containsKey(str)) {
                return true;
            }
        }
        return false;
    }

    public final void s3(Object obj) {
        GetConvInfoTaskParam getConvInfoTaskParam = (GetConvInfoTaskParam) obj;
        if (((ConcurrentHashMap) this.b).containsKey(Integer.valueOf(getConvInfoTaskParam.LIZ))) {
            Map map = (Map) ((ConcurrentHashMap) this.b).get(Integer.valueOf(getConvInfoTaskParam.LIZ));
            if (map != null) {
                map.remove(getConvInfoTaskParam.LIZIZ.conversation_id);
            }
        }
    }

    @Override // com.bytedance.im.core.internal.task_manage.delay_task.base.AbsDelayTaskWrapper
    public final void h3(GetConvInfoTaskParam getConvInfoTaskParam) {
        GetConvInfoTaskParam getConvInfoTaskParam2 = getConvInfoTaskParam;
        synchronized (this) {
            if (((ConcurrentHashMap) this.b).get(Integer.valueOf(getConvInfoTaskParam2.LIZ)) == null) {
                ((ConcurrentHashMap) this.b).put(Integer.valueOf(getConvInfoTaskParam2.LIZ), new ConcurrentHashMap());
            }
            Map map = (Map) ((ConcurrentHashMap) this.b).get(Integer.valueOf(getConvInfoTaskParam2.LIZ));
            String str = getConvInfoTaskParam2.LIZIZ.conversation_id;
            Objects.requireNonNull(map);
            if (map.get(str) == null) {
                map.put(str, new LinkedList());
            }
            List list = (List) map.get(str);
            Objects.requireNonNull(list);
            list.add(getConvInfoTaskParam2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addTaskToQueue, inbox=");
            sb.append(getConvInfoTaskParam2.LIZ);
            sb.append(" ,convId=");
            sb.append(str);
            sb.append(" ,init=");
            sb.append(getConvInfoTaskParam2.LIZLLL);
            sb.append(" ,callback=");
            sb.append(getConvInfoTaskParam2.LIZJ);
            logd("DelayTaskWrapper", StringBuilderCache.release(sb));
        }
    }

    public final void l3(int i, Message message) {
        if (message == null) {
            return;
        }
        MessageBody.Builder builder = new MessageBody.Builder();
        builder.conversation_id(message.getConversationId());
        builder.conversation_short_id(Long.valueOf(message.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(message.getConversationType()));
        builder.create_time(Long.valueOf(message.getCreatedAt()));
        m3(i, builder.build(), true, null, 500L);
    }

    public final boolean p3(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!((ConcurrentHashMap) this.b).containsKey(Integer.valueOf(i))) {
            return false;
        }
        Map map = (Map) ((ConcurrentHashMap) this.b).get(Integer.valueOf(i));
        if (map == null || !map.containsKey(str)) {
            return false;
        }
        return true;
    }

    public final void r3(int i, String str) {
        MessageBody.Builder builder = new MessageBody.Builder();
        builder.conversation_id(str);
        MessageBody value = builder.build();
        GetConvInfoTaskParam.LJ.getClass();
        GetConvInfoTaskParam.Builder builder2 = new GetConvInfoTaskParam.Builder();
        builder2.LIZ = i;
        Intrinsics.checkNotNullParameter(value, "value");
        builder2.LIZIZ = value;
        s3(builder2.LIZ());
    }

    public final <T> void n3(Map<String, List<IRequestListener<T>>> map, IMError iMError) {
        if (map != null && !map.isEmpty()) {
            Iterator<Map.Entry<String, List<IRequestListener<T>>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                List<IRequestListener<T>> value = it.next().getValue();
                if (value != null && !value.isEmpty()) {
                    for (IRequestListener<T> iRequestListener : value) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("callbackWaitConversationFail ");
                        sb.append(iRequestListener);
                        logi("DelayTaskWrapper", StringBuilderCache.release(sb));
                        if (iRequestListener != null) {
                            iRequestListener.onFailure(iMError);
                        }
                    }
                }
            }
        }
    }

    public final void o3(List list, Map map) {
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
                                if (iRequestListener != null) {
                                    if (saveConvResult2 != null && !saveConvResult2.LJFF) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("callbackWaitConversationSuccess in callbackResult ");
                                        sb.append(iRequestListener);
                                        logi("DelayTaskWrapper", StringBuilderCache.release(sb));
                                        iRequestListener.onSuccess(saveConvResult2.LIZIZ);
                                    } else {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("callbackWaitConversationFail in callbackResult ");
                                        sb2.append(iRequestListener);
                                        logi("DelayTaskWrapper", StringBuilderCache.release(sb2));
                                        IMError iMError = IMError.LIZIZ().LIZ;
                                        iMError.LIZ = 0;
                                        iMError.LIZJ = "conversation not found";
                                        iRequestListener.onFailure(iMError);
                                    }
                                }
                            }
                        }
                    }
                }
                return;
            }
            logi("DelayTaskWrapper", "result is null, callback fail");
            IMError iMError2 = IMError.LIZIZ().LIZ;
            iMError2.LIZ = -1;
            iMError2.LIZJ = "result is null, callback fail";
            n3(map, iMError2);
        }
    }

    public final void k3(int i, long j, IRequestListener iRequestListener, MessageBody messageBody) {
        m3(i, messageBody, false, iRequestListener, j);
    }

    public final void m3(int i, MessageBody value, boolean z, IRequestListener<Conversation> iRequestListener, long j) {
        GetConvInfoTaskParam.LJ.getClass();
        GetConvInfoTaskParam.Builder builder = new GetConvInfoTaskParam.Builder();
        builder.LIZ = i;
        Intrinsics.checkNotNullParameter(value, "value");
        builder.LIZIZ = value;
        builder.LIZJ = iRequestListener;
        builder.LIZLLL = z;
        g3(j, builder.LIZ());
    }

    public final void j3(int i, long j, int i2, long j2, String str) {
        MessageBody.Builder builder = new MessageBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(j));
        builder.conversation_type(Integer.valueOf(i2));
        builder.create_time(Long.valueOf(j2));
        k3(i, 500L, null, builder.build());
    }
}
