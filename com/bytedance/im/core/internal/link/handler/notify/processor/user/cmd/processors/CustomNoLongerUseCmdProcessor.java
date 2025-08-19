package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20357814eT;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.proto.MessageBody;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CustomNoLongerUseCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20357814eT {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomNoLongerUseCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC20357814eT
    public final FutureResult LJJIJ(int i, CommandMessage commandMessage, MessageBody msgBody) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        FutureResult futureResult = new FutureResult();
        futureResult.LIZ(new CmdResult(true, false, ""));
        return futureResult;
    }
}
