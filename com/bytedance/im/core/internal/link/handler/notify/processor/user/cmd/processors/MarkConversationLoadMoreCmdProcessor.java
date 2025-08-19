package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20366014fn;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.internal.utils.ConversationStartIndexUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MarkConversationLoadMoreCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20366014fn {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkConversationLoadMoreCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC20366014fn
    public final FutureResult LJJIJ(int i, CommandMessage cmdMsg, MessageBody msgBody) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        Intrinsics.checkNotNullParameter(cmdMsg, "cmdMsg");
        boolean z = true;
        boolean zI3 = getNewMsgNotifyHandlerMultiInstanceExt().i3(cmdMsg.LIZJ, true);
        ((ConversationStartIndexUtils) getInstance(ConversationStartIndexUtils.class)).i3(0L, getIMConversationDaoReadDelegate().i3(cmdMsg.LIZJ));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarkConversationLoadMoreCmdProcessor MARK_CONVERSATION_LOAD_MORE result ");
        sb.append(zI3);
        logi(StringBuilderCache.release(sb));
        if (!zI3) {
            if (getIMConversationDaoDelegate().getConversation(cmdMsg.LIZJ) != null) {
                z = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MarkConversationLoadMoreCmdProcessor MARK_CONVERSATION_LOAD_MORE reprocess result ");
            sb2.append(z);
            logi(StringBuilderCache.release(sb2));
            if (!z) {
                FutureResult futureResult = new FutureResult();
                CmdResult cmdResult = new CmdResult(false, false, "");
                cmdResult.LIZJ = "mark conversation load more execute fail";
                futureResult.LIZ(cmdResult);
                return futureResult;
            }
        }
        FutureResult futureResult2 = new FutureResult();
        futureResult2.LIZ(new CmdResult(true, false, ""));
        return futureResult2;
    }
}
