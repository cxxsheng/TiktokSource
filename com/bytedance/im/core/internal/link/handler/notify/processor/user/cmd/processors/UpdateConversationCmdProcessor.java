package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20366014fn;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.internal.link.mi.WaitChecker;
import com.bytedance.im.core.internal.task_manage.delay_task.param.GetConvSubInfoTaskParam;
import com.bytedance.im.core.internal.task_manage.delay_task.tasks.GetConvInfoDelayTaskWrapper;
import com.bytedance.im.core.internal.task_manage.delay_task.tasks.GetConvSubInfoDelayTaskWrapper;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.MessageBody;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class UpdateConversationCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20366014fn {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateConversationCmdProcessor(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20366014fn
    public final FutureResult LJJIJ(int i, CommandMessage cmdMsg, MessageBody msgBody) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        Intrinsics.checkNotNullParameter(cmdMsg, "cmdMsg");
        return g3(cmdMsg, msgBody, cmdMsg.LJJIJIIJI, i);
    }

    public final void h3(CommandMessage msg, MessageBody body, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(body, "body");
        Long l = body.sub_conversation_short_id;
        Conversation conversationI3 = getIMConversationDaoReadDelegate().i3(body.conversation_id);
        if (l != null && conversationI3 != null) {
            ConversationSubInfo conversationSubInfo = getIMConversationSubInfoDaoDelegate().get(l.longValue());
            if (conversationSubInfo == null || conversationSubInfo.getVersion() < msg.LJIJ || z) {
                if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                    GetConvSubInfoDelayTaskWrapper getConvSubInfoDelayTaskWrapper = getDelayTaskWrapperManager().b;
                    int i = msg.LIZIZ;
                    getConvSubInfoDelayTaskWrapper.getClass();
                    GetConvSubInfoTaskParam.LIZJ.getClass();
                    GetConvSubInfoTaskParam.Builder builder = new GetConvSubInfoTaskParam.Builder();
                    builder.LIZ = i;
                    builder.LIZIZ = body;
                    getConvSubInfoDelayTaskWrapper.g3(500L, builder.LIZ());
                    return;
                }
                getWaitChecker().k3(msg.LIZIZ, body);
                return;
            }
            return;
        }
        if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
            GetConvInfoDelayTaskWrapper getConvInfoDelayTaskWrapper = getDelayTaskWrapperManager().a;
            int i2 = msg.LIZIZ;
            String str = body.conversation_id;
            Long conversation_short_id = body.conversation_short_id;
            Intrinsics.checkNotNullExpressionValue(conversation_short_id, "conversation_short_id");
            long jLongValue = conversation_short_id.longValue();
            int i3 = IMEnum.ConversationType.BC_PARENT_CONVERSATION;
            Long create_time = body.create_time;
            Intrinsics.checkNotNullExpressionValue(create_time, "create_time");
            getConvInfoDelayTaskWrapper.j3(i2, jLongValue, i3, create_time.longValue(), str);
            return;
        }
        WaitChecker waitChecker = getWaitChecker();
        int i4 = msg.LIZIZ;
        String str2 = body.conversation_id;
        Long conversation_short_id2 = body.conversation_short_id;
        Intrinsics.checkNotNullExpressionValue(conversation_short_id2, "conversation_short_id");
        long jLongValue2 = conversation_short_id2.longValue();
        int i5 = IMEnum.ConversationType.BC_PARENT_CONVERSATION;
        Long create_time2 = body.create_time;
        Intrinsics.checkNotNullExpressionValue(create_time2, "create_time");
        waitChecker.h3(i4, jLongValue2, i5, create_time2.longValue(), str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x024b, code lost:
    
        if ((!r2.isEmpty()) != false) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult<com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult> g3(final com.bytedance.im.core.model.CommandMessage r20, final com.bytedance.im.core.proto.MessageBody r21, boolean r22, int r23) {
        /*
            Method dump skipped, instructions count: 821
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.UpdateConversationCmdProcessor.g3(com.bytedance.im.core.model.CommandMessage, com.bytedance.im.core.proto.MessageBody, boolean, int):com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult");
    }
}
