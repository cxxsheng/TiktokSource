package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd;

import X.InterfaceC20357814eT;
import X.InterfaceC20366014fn;
import android.util.SparseArray;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.BizCommandCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.BlockCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.CommandNoLongerUseCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.ConversationDestroyCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.ConversationRobotUpdateCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.CustomNoLongerUseCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.DeleteConversationCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.DeleteMsgCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.ImSyncCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.ImSyncCommandCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.MarkConversationLoadMoreCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.MarkConversationNoMoreCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.MarkConversationReadCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.MarkConversationReadOptimizeCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.MarkMessageCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.NotifyThreadSubscribeStatusCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.NotifyThreadTotalBadgeCountCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.NotifyTogetherEndCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.NotifyVoipCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.NotifyVoipUpdateCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.PushIncentiveChatDataCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.RecallMsgCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.RestoreMessageCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.RollbackCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.SendFailRespCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.UpdateConversationCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.UpdateGroupCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.UpdateGroupMemberCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.UpdateMessageExtCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.UpdateMessagePropertyCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.UpdateMinIndexCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.VisibleMessageCmdProcessor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageType;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CmdMsgProcessorProvider extends MultiInstanceBaseObject {
    public final CustomNoLongerUseCmdProcessor a;
    public final CommandNoLongerUseCmdProcessor b;
    public final SparseArray<InterfaceC20357814eT> c;
    public final SparseArray<InterfaceC20366014fn> d;

    public final UpdateConversationCmdProcessor g3() {
        InterfaceC20366014fn interfaceC20366014fn = this.d.get(4);
        Intrinsics.checkNotNull(interfaceC20366014fn, "null cannot be cast to non-null type com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.UpdateConversationCmdProcessor");
        return (UpdateConversationCmdProcessor) interfaceC20366014fn;
    }

    public final UpdateMessageExtCmdProcessor h3() {
        InterfaceC20357814eT interfaceC20357814eT = this.c.get(MessageType.MESSAGE_TYPE_UPDATE_MESSAGE_EXT.getValue());
        Intrinsics.checkNotNull(interfaceC20357814eT, "null cannot be cast to non-null type com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.UpdateMessageExtCmdProcessor");
        return (UpdateMessageExtCmdProcessor) interfaceC20357814eT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmdMsgProcessorProvider(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        CustomNoLongerUseCmdProcessor customNoLongerUseCmdProcessor = new CustomNoLongerUseCmdProcessor(this.imSdkContext);
        this.a = customNoLongerUseCmdProcessor;
        this.b = new CommandNoLongerUseCmdProcessor(this.imSdkContext);
        SparseArray<InterfaceC20357814eT> sparseArray = new SparseArray<>(25);
        sparseArray.put(MessageType.MESSAGE_TYPE_NOTIFY_SPRING_TASK_CHANGE_COMMAND.getValue(), customNoLongerUseCmdProcessor);
        sparseArray.put(MessageType.MESSAGE_TYPE_NOTIFY_SPRING_PLAY_CHANGE_COMMAND.getValue(), customNoLongerUseCmdProcessor);
        sparseArray.put(MessageType.MESSAGE_TYPE_UPDATE_MESSAGE_EXT.getValue(), new UpdateMessageExtCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_CONVERSATION_DESTROY.getValue(), new ConversationDestroyCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_UPDATE_MESSAGE_PROPERTY.getValue(), new UpdateMessagePropertyCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_BLOCK_COMMAND.getValue(), new BlockCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_MARK_COMMAND.getValue(), new MarkMessageCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_SEND_FAILED_RESP.getValue(), new SendFailRespCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_NOTIFY_VOIP_COMMAND.getValue(), new NotifyVoipCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_NOTIFY_TOGETHER_END_COMMAND.getValue(), new NotifyTogetherEndCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_ROLLBACK.getValue(), new RollbackCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_NOTIFY_VOIP_UPDATE_COMMAND.getValue(), new NotifyVoipUpdateCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_UPDATE_MIN_INDEX.getValue(), new UpdateMinIndexCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_RECALL_MSG_COMMAND.getValue(), new RecallMsgCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_VISIBLE_MESSAGE_COMMAND.getValue(), new VisibleMessageCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_IM_SYNC.getValue(), new ImSyncCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_IM_SYNC_COMMAND.getValue(), new ImSyncCommandCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_NOTIFY_THREAD_TOTAL_BADGE_COUNT_COMMAND.getValue(), new NotifyThreadTotalBadgeCountCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_PUSH_INCENTIVE_CHAT_DATA.getValue(), new PushIncentiveChatDataCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_BIZ_COMMAND.getValue(), new BizCommandCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_NOTIFY_THREAD_SUBSCRIBE_STATUS.getValue(), new NotifyThreadSubscribeStatusCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_NOTIFY_RESTORE_MESSAGE.getValue(), new RestoreMessageCmdProcessor(this.imSdkContext));
        sparseArray.put(MessageType.MESSAGE_TYPE_NOT_USED.getValue(), customNoLongerUseCmdProcessor);
        sparseArray.put(MessageType.MESSAGE_TYPE_NOTIFY_COMMAND.getValue(), customNoLongerUseCmdProcessor);
        sparseArray.put(MessageType.MESSAGE_TYPE_BATCH_UNMARK_COMMAND.getValue(), customNoLongerUseCmdProcessor);
        this.c = sparseArray;
        SparseArray<InterfaceC20366014fn> sparseArray2 = new SparseArray<>(11);
        sparseArray2.put(1, new MarkConversationReadCmdProcessor(this.imSdkContext));
        sparseArray2.put(14, new MarkConversationReadOptimizeCmdProcessor(this.imSdkContext));
        sparseArray2.put(2, new DeleteMsgCmdProcessor(this.imSdkContext));
        sparseArray2.put(3, new DeleteConversationCmdProcessor(this.imSdkContext));
        sparseArray2.put(7, new UpdateGroupMemberCmdProcessor(this.imSdkContext));
        sparseArray2.put(4, new UpdateConversationCmdProcessor(this.imSdkContext));
        sparseArray2.put(6, new UpdateGroupCmdProcessor(this.imSdkContext));
        sparseArray2.put(8, new MarkConversationNoMoreCmdProcessor(this.imSdkContext));
        sparseArray2.put(13, new MarkConversationLoadMoreCmdProcessor(this.imSdkContext));
        sparseArray2.put(15, new ConversationRobotUpdateCmdProcessor(this.imSdkContext));
        sparseArray2.put(9, new CommandNoLongerUseCmdProcessor(this.imSdkContext));
        this.d = sparseArray2;
    }

    public final void i3(CommandMessage commandMessage, MessageBody messageBody) {
        int iIntValue;
        int i;
        long jLongValue;
        Long l;
        Integer num;
        if (messageBody != null && (num = messageBody.message_type) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 50001;
        }
        if (commandMessage != null) {
            i = commandMessage.LIZ;
        } else {
            i = 0;
        }
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_no_processor_for_cmd_msg";
        teaEventMonitorBuilder.LIZ(Integer.valueOf(iIntValue), PushMessageHelper.MESSAGE_TYPE);
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "message_subtype");
        if (messageBody != null && (l = messageBody.server_message_id) != null) {
            jLongValue = l.longValue();
        } else if (commandMessage != null) {
            jLongValue = commandMessage.LJ;
        } else {
            jLongValue = 0;
        }
        teaEventMonitorBuilder.LIZ(Long.valueOf(jLongValue), "msg_id");
        teaEventMonitorBuilder.LJFF();
    }
}
