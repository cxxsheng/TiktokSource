package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.ParticipantReadIndex;
import java.util.List;

/* loaded from: classes37.dex */
public class GetConversationParticipantsReadIndexHandler extends IMBaseHandler<List<ParticipantReadIndex>> {
    public GetConversationParticipantsReadIndexHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.GET_CONVERSATION_PARTICIPANTS_READ_INDEX_V3.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.participants_read_index_body != null) {
            return true;
        }
        return false;
    }

    public GetConversationParticipantsReadIndexHandler(IMSdkContext iMSdkContext, IRequestListener<List<ParticipantReadIndex>> iRequestListener) {
        super(IMCMD.GET_CONVERSATION_PARTICIPANTS_READ_INDEX_V3.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        boolean z;
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        Conversation conversation = (Conversation) requestItem.k3(0);
        if (z) {
            n3(requestItem.e.body.participants_read_index_body.indexes);
        } else {
            k3(requestItem);
        }
        if (conversation != null) {
            String conversationId = conversation.getConversationId();
            IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem, z);
            iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", conversationId);
            iMEventMonitorBuilderLJI.LIZJ.put("conversation_type", Integer.valueOf(conversation.getConversationType()));
            iMEventMonitorBuilderLJI.LIZ();
        }
    }
}
