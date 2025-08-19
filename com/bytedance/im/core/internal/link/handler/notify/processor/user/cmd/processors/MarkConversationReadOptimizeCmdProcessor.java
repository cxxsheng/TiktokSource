package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20366014fn;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MarkConversationReadOptimizeCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20366014fn {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkConversationReadOptimizeCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC20366014fn
    public final FutureResult LJJIJ(int i, CommandMessage cmdMsg, MessageBody msgBody) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        Intrinsics.checkNotNullParameter(cmdMsg, "cmdMsg");
        logi("handleOptimizeMarkRead()");
        boolean z = true;
        InterfaceC20366014fn interfaceC20366014fn = getCmdMsgProcessorProvider().d.get(1);
        Intrinsics.checkNotNull(interfaceC20366014fn, "null cannot be cast to non-null type com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.MarkConversationReadCmdProcessor");
        boolean zH3 = ((MarkConversationReadCmdProcessor) interfaceC20366014fn).h3(cmdMsg);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarkConversationReadOptimizeCmdProcessor MARK_CONVERSATION_OPTIMIZE result ");
        sb.append(zH3);
        logi(StringBuilderCache.release(sb));
        if (!zH3) {
            if (getIMConversationDaoDelegate().getConversation(cmdMsg.LIZJ) != null) {
                z = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MarkConversationReadOptimizeCmdProcessor MARK_CONVERSATION_OPTIMIZE reprocess result ");
            sb2.append(z);
            logi(StringBuilderCache.release(sb2));
            if (!z) {
                FutureResult futureResult = new FutureResult();
                CmdResult cmdResult = new CmdResult(false, false, "");
                cmdResult.LIZJ = "mark conv read opt execute fail";
                futureResult.LIZ(cmdResult);
                return futureResult;
            }
        }
        FutureResult futureResult2 = new FutureResult();
        futureResult2.LIZ(new CmdResult(true, false, ""));
        return futureResult2;
    }
}
