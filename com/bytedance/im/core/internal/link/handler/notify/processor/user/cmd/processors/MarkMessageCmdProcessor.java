package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20357814eT;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.MarkMessageListModel;
import com.bytedance.im.core.proto.ActionType;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.StatusCode;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MarkMessageCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20357814eT {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkMessageCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final FutureResult<CmdResult> g3(MessageBody messageBody) {
        final String str = messageBody.conversation_id;
        Integer num = null;
        if (str == null) {
            str = null;
        }
        Long l = messageBody.conversation_short_id;
        if (l == null) {
            l = null;
        }
        Integer num2 = messageBody.conversation_type;
        if (num2 != null) {
            num = num2;
        }
        if (str != null && str.length() != 0 && l != null && num != null) {
            final FutureResult<CmdResult> futureResult = new FutureResult<>();
            getIMHandlerCenter().pullMarkMessage(str, l.longValue(), num.intValue(), 0L, 5, false, ActionType.CONV_TOP_MSG, new IRequestListener<MarkMessageListModel>() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.MarkMessageCmdProcessor$handleTopMessage$1
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(MarkMessageListModel markMessageListModel) {
                    MarkMessageCmdProcessor markMessageCmdProcessor = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cid: ");
                    sb.append(str);
                    sb.append(", pullMarkMessage success: ");
                    sb.append(markMessageListModel);
                    markMessageCmdProcessor.logi(StringBuilderCache.release(sb));
                    FutureResult<CmdResult> futureResult2 = futureResult;
                    CmdResult cmdResult = new CmdResult(true, false, "");
                    cmdResult.LIZIZ = true;
                    futureResult2.LIZ(cmdResult);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (error.getCode() == StatusCode.USER_NOT_IN_GROUP.getValue()) {
                        FutureResult<CmdResult> futureResult2 = futureResult;
                        CmdResult cmdResult = new CmdResult(true, false, "");
                        cmdResult.LIZIZ = true;
                        futureResult2.LIZ(cmdResult);
                        MarkMessageCmdProcessor markMessageCmdProcessor = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cid ");
                        sb.append(str);
                        sb.append("pullMarkMessage, not in conversation, check true");
                        markMessageCmdProcessor.logi(StringBuilderCache.release(sb));
                        return;
                    }
                    String string = error.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    MarkMessageCmdProcessor markMessageCmdProcessor2 = this.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("cid: ");
                    sb2.append(str);
                    sb2.append(", pullMarkMessage fail: ");
                    sb2.append(string);
                    markMessageCmdProcessor2.logi(StringBuilderCache.release(sb2));
                    FutureResult<CmdResult> futureResult3 = futureResult;
                    CmdResult cmdResult2 = new CmdResult(false, false, "");
                    cmdResult2.LIZIZ = true;
                    cmdResult2.LIZ(string);
                    futureResult3.LIZ(cmdResult2);
                }
            });
            return futureResult;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("params invalid, cid: ");
        sb.append(str);
        sb.append(", shortCid: ");
        sb.append(l);
        sb.append(", conversationType");
        sb.append(num);
        logi(StringBuilderCache.release(sb));
        FutureResult<CmdResult> futureResult2 = new FutureResult<>();
        futureResult2.LIZ(new CmdResult(true, false, ""));
        return futureResult2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0191, code lost:
    
        if (r2 != false) goto L53;
     */
    @Override // X.InterfaceC20357814eT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult LJJIJ(int r15, com.bytedance.im.core.model.CommandMessage r16, com.bytedance.im.core.proto.MessageBody r17) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.MarkMessageCmdProcessor.LJJIJ(int, com.bytedance.im.core.model.CommandMessage, com.bytedance.im.core.proto.MessageBody):com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult");
    }
}
