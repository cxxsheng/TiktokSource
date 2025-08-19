package com.bytedance.im.core.metric;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Message;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ReceiverSendMsgMetricsHelper extends MultiInstanceBaseObject {
    public final HashMap<Long, ReceiverMsgMetricsModel> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReceiverSendMsgMetricsHelper(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = new HashMap<>();
    }

    public final ReceiverMsgMetricsModel h3(long j) {
        return this.a.get(Long.valueOf(j));
    }

    public final ReceiverMsgMetricsModel g3(long j) {
        ReceiverMsgMetricsModel receiverMsgMetricsModel = new ReceiverMsgMetricsModel(j);
        this.a.put(Long.valueOf(receiverMsgMetricsModel.LIZ), receiverMsgMetricsModel);
        return receiverMsgMetricsModel;
    }

    public final void i3(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ReceiverMsgMetricsModel receiverMsgMetricsModelH3 = h3(msg.getMsgId());
        if (receiverMsgMetricsModelH3 == null) {
            receiverMsgMetricsModelH3 = g3(msg.getMsgId());
        }
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "imsdk_load_msg";
        teaEventMonitorBuilder.LIZ(msg.getConversationId(), "conversation_id");
        teaEventMonitorBuilder.LIZ(msg.getUuid(), "msg_uuid");
        teaEventMonitorBuilder.LIZ(1, "result");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(msg.getMsgType()), "msg_type");
        teaEventMonitorBuilder.LIZ(Boolean.valueOf(getIMClient().getBridge().isNetAvailable()), "net_connected");
        teaEventMonitorBuilder.LIZ(Long.valueOf(receiverMsgMetricsModelH3.LJFF), "load_cost_time");
        teaEventMonitorBuilder.LIZ(Long.valueOf(receiverMsgMetricsModelH3.LIZLLL), "recieve_end_time");
        teaEventMonitorBuilder.LIZ(Long.valueOf(receiverMsgMetricsModelH3.LIZJ), "send_start_time");
        teaEventMonitorBuilder.LIZ(Long.valueOf(receiverMsgMetricsModelH3.LJI), "total_cost_time");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(receiverMsgMetricsModelH3.LJIIIIZZ ? 1 : 0), "is_ws");
        teaEventMonitorBuilder.LIZ(receiverMsgMetricsModelH3.LJIIIZ, "logid");
        teaEventMonitorBuilder.LIZLLL();
        this.a.remove(Long.valueOf(msg.getMsgId()));
    }

    public final void j3(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ReceiverMsgMetricsModel receiverMsgMetricsModelH3 = h3(msg.getMsgId());
        if (receiverMsgMetricsModelH3 == null) {
            receiverMsgMetricsModelH3 = g3(msg.getMsgId());
        }
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "imsdk_recieve_msg";
        teaEventMonitorBuilder.LIZ(msg.getConversationId(), "conversation_id");
        teaEventMonitorBuilder.LIZ(msg.getUuid(), "msg_uuid");
        teaEventMonitorBuilder.LIZ(1, "result");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(msg.getMsgType()), "msg_type");
        teaEventMonitorBuilder.LIZ(Boolean.valueOf(getIMClient().getBridge().isNetAvailable()), "net_connected");
        teaEventMonitorBuilder.LIZ(Long.valueOf(receiverMsgMetricsModelH3.LJ), "recieve_cost_time");
        teaEventMonitorBuilder.LIZ(Long.valueOf(receiverMsgMetricsModelH3.LIZIZ), "recieve_start_time");
        teaEventMonitorBuilder.LIZ(Long.valueOf(receiverMsgMetricsModelH3.LIZLLL), "recieve_end_time");
        teaEventMonitorBuilder.LIZ(Long.valueOf(receiverMsgMetricsModelH3.LIZJ), "send_start_time");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(receiverMsgMetricsModelH3.LJII), "pull_msg_reaseon");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(receiverMsgMetricsModelH3.LJIIIIZZ ? 1 : 0), "is_ws");
        teaEventMonitorBuilder.LIZ(receiverMsgMetricsModelH3.LJIIIZ, "logid");
        teaEventMonitorBuilder.LIZLLL();
    }
}
