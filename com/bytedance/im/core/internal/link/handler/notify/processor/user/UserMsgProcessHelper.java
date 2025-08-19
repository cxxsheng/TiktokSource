package com.bytedance.im.core.internal.link.handler.notify.processor.user;

import android.os.SystemClock;
import com.bytedance.im.core.client.GetUserMsgParams;
import com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult;
import com.bytedance.im.core.metric.ReceiverMsgMetricsModel;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.ReceiveMsgMetrics;
import com.bytedance.im.core.model.ReceiveMsgTraceConstants;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes37.dex */
public class UserMsgProcessHelper extends MultiInstanceBaseObject {
    public UserMsgProcessHelper(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final void h3(ProcessNotifyResult processNotifyResult) {
        Message messageL3;
        Message message = processNotifyResult.LJII;
        boolean z = processNotifyResult.LJ;
        Conversation conversation = getConversationListModel().getConversation(message.getConversationId());
        ArrayList arrayList = new ArrayList();
        arrayList.add(message);
        processNotifyResult.LJIIJJI.LIZ(ReceiveMsgTraceConstants.LJIJJLI, SystemClock.elapsedRealtimeNanos());
        if (z) {
            ReceiveMsgExtra receiveMsgExtra = new ReceiveMsgExtra();
            receiveMsgExtra.metrics = ReceiveMsgMetrics.LIZ(processNotifyResult.LJIIJJI, processNotifyResult.LJIIL, null, 0);
            getObserverUtils().onGetMessage(arrayList, 0, receiveMsgExtra);
            ReceiverMsgMetricsModel receiverMsgMetricsModelH3 = this.imSdkContext.LJIJJ().h3(message.getMsgId());
            if (receiverMsgMetricsModelH3 != null) {
                receiverMsgMetricsModelH3.LJFF = System.currentTimeMillis() - receiverMsgMetricsModelH3.LIZLLL;
                receiverMsgMetricsModelH3.LJI = System.currentTimeMillis() - receiverMsgMetricsModelH3.LIZJ;
            }
            this.imSdkContext.LJIJJ().j3(processNotifyResult.LJII);
            this.imSdkContext.LJIJJ().i3(processNotifyResult.LJII);
        } else {
            if (getTaskCheckerManager().l.LJI(message.getUuid())) {
                getObserverUtils().onSendMessageAsyncResp(message, processNotifyResult.LJFF);
            }
            getLeakMsgRepairManager().LJIILLIIL(message.getConversationId(), arrayList);
            getObserverUtils().onUpdateMessage(arrayList, -1);
        }
        ConversationListModel conversationListModel = getConversationListModel();
        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
        builder.withConversation(conversation);
        builder.withOldReason(2);
        builder.from("UserMsgProcessHelper_notifyModel");
        conversationListModel.k1(builder.build());
        if (z && (messageL3 = getMessageUtils().l3(message)) != null) {
            getBridge().onLocalPush(Collections.singletonList(messageL3));
        }
    }

    public final void g3(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMessageByMsgSource inboxType=");
        sb.append(i);
        sb.append(",msgSource=");
        sb.append(i2);
        logd(StringBuilderCache.release(sb));
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(getIMPerfMonitor().imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_msg_discontinuous_pull_user_msg";
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "inbox_type");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "msg_source");
        teaEventMonitorBuilder.LJ(1.0f);
        GetUserMsgParams.Builder builder = new GetUserMsgParams.Builder(2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getMessageByMsgSource_");
        sb2.append(i2);
        builder.from(StringBuilderCache.release(sb2));
        if (i2 != 4 && i2 != 0) {
            if (i2 == 1) {
                builder.withConsult();
            } else if (i2 == 2) {
                builder.withCmd();
            } else if (i2 == 3) {
                builder.withMarkRead();
            } else if (i2 == 5) {
                builder.withThread();
                builder.withThreadRead();
                builder.withRecent();
                builder.withMarkRead();
            } else if (i2 == 6) {
                builder.withThreadRead();
            }
        } else {
            builder.withRecent();
            builder.withMarkRead();
            builder.withThread();
            builder.withThreadRead();
        }
        getIMHandlerCenter().getMessageByUser(i, builder.build());
    }
}
