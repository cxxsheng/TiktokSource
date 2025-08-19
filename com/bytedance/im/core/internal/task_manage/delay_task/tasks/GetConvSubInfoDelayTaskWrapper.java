package com.bytedance.im.core.internal.task_manage.delay_task.tasks;

import com.bytedance.im.core.internal.task_manage.delay_task.base.AbsDelayTaskWrapper;
import com.bytedance.im.core.internal.task_manage.delay_task.param.GetConvSubInfoTaskParam;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.MessageBody;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class GetConvSubInfoDelayTaskWrapper extends AbsDelayTaskWrapper<GetConvSubInfoTaskParam> {
    public final Map<Integer, Map<Long, MessageBody>> b;

    @Override // com.bytedance.im.core.internal.task_manage.delay_task.base.AbsDelayTaskWrapper
    public final void i3() {
        if (!((ConcurrentHashMap) this.b).isEmpty()) {
            for (Integer num : ((ConcurrentHashMap) this.b).keySet()) {
                getIMHandlerCenter().getConversationSubInfoList(num.intValue(), (Map) ((ConcurrentHashMap) this.b).get(num));
                ((ConcurrentHashMap) this.b).put(num, new ConcurrentHashMap());
            }
        }
    }

    public GetConvSubInfoDelayTaskWrapper(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.b = new ConcurrentHashMap();
    }

    public final void k3(Object obj) {
        GetConvSubInfoTaskParam getConvSubInfoTaskParam = (GetConvSubInfoTaskParam) obj;
        if (((ConcurrentHashMap) this.b).get(Integer.valueOf(getConvSubInfoTaskParam.LIZ)) != null) {
            ((Map) ((ConcurrentHashMap) this.b).get(Integer.valueOf(getConvSubInfoTaskParam.LIZ))).remove(getConvSubInfoTaskParam.LIZIZ.conversation_short_id);
        }
    }

    @Override // com.bytedance.im.core.internal.task_manage.delay_task.base.AbsDelayTaskWrapper
    public final void h3(GetConvSubInfoTaskParam getConvSubInfoTaskParam) {
        GetConvSubInfoTaskParam getConvSubInfoTaskParam2 = getConvSubInfoTaskParam;
        if (getConvSubInfoTaskParam2 != null) {
            int i = getConvSubInfoTaskParam2.LIZ;
            MessageBody messageBody = getConvSubInfoTaskParam2.LIZIZ;
            Long l = messageBody.sub_conversation_short_id;
            if (l != null && l.longValue() > 0) {
                if (((ConcurrentHashMap) this.b).get(Integer.valueOf(i)) == null) {
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    concurrentHashMap.put(messageBody.sub_conversation_short_id, messageBody);
                    ((ConcurrentHashMap) this.b).put(Integer.valueOf(i), concurrentHashMap);
                    return;
                }
                ((Map) ((ConcurrentHashMap) this.b).get(Integer.valueOf(i))).put(messageBody.sub_conversation_short_id, messageBody);
            }
        }
    }

    public final void j3(int i, Long l) {
        MessageBody.Builder builder = new MessageBody.Builder();
        builder.conversation_short_id(l);
        MessageBody value = builder.build();
        GetConvSubInfoTaskParam.LIZJ.getClass();
        GetConvSubInfoTaskParam.Builder builder2 = new GetConvSubInfoTaskParam.Builder();
        builder2.LIZ = i;
        Intrinsics.checkNotNullParameter(value, "value");
        builder2.LIZIZ = value;
        k3(builder2.LIZ());
    }
}
