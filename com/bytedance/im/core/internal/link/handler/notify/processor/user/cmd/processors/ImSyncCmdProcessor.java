package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20357814eT;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageType;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes37.dex */
public final class ImSyncCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20357814eT {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImSyncCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    @Override // X.InterfaceC20357814eT
    public final FutureResult LJJIJ(int i, CommandMessage commandMessage, final MessageBody msgBody) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (msgBody.ext != null) {
            objectRef.element = getCommonUtil().getSafeString(msgBody.ext.get("s:client_message_id"));
        }
        CharSequence charSequence = (CharSequence) objectRef.element;
        if (charSequence != null && charSequence.length() != 0) {
            executeWrite("ImSyncCmdProcessor_saveLocalPlaceholderMsg", DbType.MSG, DbExePriority.LOW, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.ImSyncCmdProcessor$handleImSync$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    InterfaceC20357814eT interfaceC20357814eT = this.a.getCmdMsgProcessorProvider().c.get(MessageType.MESSAGE_TYPE_RECALL_MSG_COMMAND.getValue());
                    Intrinsics.checkNotNull(interfaceC20357814eT, "null cannot be cast to non-null type com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.RecallMsgCmdProcessor");
                    ((RecallMsgCmdProcessor) interfaceC20357814eT).g3(msgBody, objectRef.element);
                    return Unit.INSTANCE;
                }
            });
        }
        FutureResult futureResult = new FutureResult();
        futureResult.LIZ(new CmdResult(true, false, ""));
        return futureResult;
    }
}
