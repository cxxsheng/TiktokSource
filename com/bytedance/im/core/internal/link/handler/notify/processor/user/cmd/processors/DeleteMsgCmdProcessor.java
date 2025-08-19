package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20366014fn;
import android.text.TextUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DeleteMsgCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20366014fn {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteMsgCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean g3(Conversation conversation, Message message) {
        if (getIMClient().getBridge().isEnableMessageNotFloatAndNotHint() && conversation.isLastHintMessageUpdated() && !TextUtils.isEmpty(message.getUuid()) && TextUtils.equals(message.getUuid(), conversation.getLastHintMessageUuid())) {
            logi("lastHintMessage deleted, query another");
            conversation.setLastHintMessage(getIMMsgDaoDelegate().getLastHintMessage(conversation.getConversationId()));
            getIMConversationDaoDelegate().updateConversationLastHintMsgUuid(conversation.getConversationId(), conversation.getLastHintMessageUuid());
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x024b, code lost:
    
        if (((com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.DeleteConversationCmdProcessor) r1).g3(r2.getThreadId()) != false) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0229  */
    @Override // X.InterfaceC20366014fn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult LJJIJ(int r18, com.bytedance.im.core.model.CommandMessage r19, com.bytedance.im.core.proto.MessageBody r20) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.DeleteMsgCmdProcessor.LJJIJ(int, com.bytedance.im.core.model.CommandMessage, com.bytedance.im.core.proto.MessageBody):com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult");
    }
}
