package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20366014fn;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.utils.MergePigeonHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MarkConversationReadCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20366014fn {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkConversationReadCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0103, code lost:
    
        if (r1 > r6.getReadIndex()) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0239 A[Catch: all -> 0x0269, TryCatch #0 {all -> 0x0269, blocks: (B:64:0x0227, B:66:0x0239, B:67:0x023e), top: B:85:0x0227 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x023e A[Catch: all -> 0x0269, TryCatch #0 {all -> 0x0269, blocks: (B:64:0x0227, B:66:0x0239, B:67:0x023e), top: B:85:0x0227 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h3(com.bytedance.im.core.model.CommandMessage r18) {
        /*
            Method dump skipped, instructions count: 695
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.MarkConversationReadCmdProcessor.h3(com.bytedance.im.core.model.CommandMessage):boolean");
    }

    public final boolean g3(final long j, final Conversation conversation) {
        boolean zBooleanValue = ((Boolean) getSplitConvDBProxy().u3("CommandMessage.doMarkConversationReadOnSplit", new ALambdaS566S0200000_41(this, conversation, 38))).booleanValue();
        if (zBooleanValue) {
            IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            iMMessageDBProxy.v3(conversationId, "CommandMessage.doMarkConversationReadOnSplit", new Function0<Boolean>() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.MarkConversationReadCmdProcessor$doMarkConversationReadOnSplit$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Boolean invoke() {
                    return Boolean.valueOf(this.this$0.getIMMsgDaoDelegate().markLocalMsgRead(conversation.getConversationId(), j, conversation.getReadIndex()));
                }
            });
            getIMConversationUnreadCountDaoDelegate().LJJJJIZL(conversation);
        }
        return zBooleanValue;
    }

    @Override // X.InterfaceC20366014fn
    public final FutureResult LJJIJ(int i, final CommandMessage cmdMsg, MessageBody msgBody) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        Intrinsics.checkNotNullParameter(cmdMsg, "cmdMsg");
        MergePigeonHelper.LIZ(this, new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.MarkConversationReadCmdProcessor$process$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.h3(cmdMsg);
            }
        });
        FutureResult futureResult = new FutureResult();
        futureResult.LIZ(new CmdResult(true, false, ""));
        return futureResult;
    }
}
