package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20357814eT;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageBody;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RecallMsgCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20357814eT {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecallMsgCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void g3(MessageBody messageBody, String msgUuid) {
        Intrinsics.checkNotNullParameter(msgUuid, "msgUuid");
        Intrinsics.checkNotNullParameter(messageBody, "messageBody");
        Message messageY3 = getConvertUtils().y3(null, messageBody, msgUuid);
        messageY3.setSvrStatus(1);
        messageY3.setDeleted(1);
        getIMMsgDaoDelegate().insertMessage(messageY3);
        getLeakMsgRepairManager().LJIIZILJ(messageY3.getConversationId(), CollectionsKt__CollectionsJVMKt.listOf(messageY3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x01e8, code lost:
    
        if (r2 != false) goto L52;
     */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0206: INVOKE 
      (r13 I:com.bytedance.im.core.client.mi.AbstractMultiInstanceObject)
      (r4 I:java.lang.String)
      (r3 I:java.lang.Throwable)
     VIRTUAL call: com.bytedance.im.core.client.mi.AbstractMultiInstanceObject.loge(java.lang.String, java.lang.Throwable):void A[MD:(java.lang.String, java.lang.Throwable):void (m)] (LINE:50856454), block:B:55:0x01fd */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01e2 A[Catch: all -> 0x01fc, TryCatch #0 {all -> 0x01fc, blocks: (B:3:0x000a, B:9:0x0058, B:11:0x0063, B:13:0x0074, B:15:0x007e, B:17:0x0084, B:19:0x008e, B:20:0x0098, B:22:0x009c, B:24:0x00b4, B:27:0x00d7, B:28:0x00e5, B:30:0x011e, B:31:0x0127, B:33:0x012d, B:35:0x0172, B:36:0x0179, B:38:0x0181, B:39:0x018d, B:42:0x01a3, B:25:0x00cd, B:43:0x01ac, B:45:0x01c1, B:49:0x01ce, B:50:0x01e2, B:8:0x0021), top: B:58:0x000a }] */
    @Override // X.InterfaceC20357814eT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult LJJIJ(int r19, com.bytedance.im.core.model.CommandMessage r20, com.bytedance.im.core.proto.MessageBody r21) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.RecallMsgCmdProcessor.LJJIJ(int, com.bytedance.im.core.model.CommandMessage, com.bytedance.im.core.proto.MessageBody):com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult");
    }
}
