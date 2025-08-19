package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20366014fn;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.utils.aggregation.BaseAggregationTask;
import com.bytedance.im.core.utils.aggregation.GetConvMemberListManualTriggerTask;
import com.bytedance.im.core.utils.aggregation.GetConvMemberListTask;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class UpdateGroupMemberCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20366014fn {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateGroupMemberCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean h3(CommandMessage commandMessage) {
        List<Long> list = commandMessage.LJIILLIIL;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.contains(Long.valueOf(getUid()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0272  */
    @Override // X.InterfaceC20366014fn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult LJJIJ(int r21, com.bytedance.im.core.model.CommandMessage r22, com.bytedance.im.core.proto.MessageBody r23) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1022
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.UpdateGroupMemberCmdProcessor.LJJIJ(int, com.bytedance.im.core.model.CommandMessage, com.bytedance.im.core.proto.MessageBody):com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult");
    }

    public final FutureResult<CmdResult> g3(Conversation conversation, final MessageBody messageBody, final String uniqueKey, int i) {
        BaseAggregationTask getConvMemberListManualTriggerTask;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(messageBody, "messageBody");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        final FutureResult<CmdResult> futureResult = new FutureResult<>();
        IRequestListener<String> iRequestListener = new IRequestListener<String>(uniqueKey, messageBody, futureResult) { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.UpdateGroupMemberCmdProcessor$getMemberList$callback$1
            public final /* synthetic */ String b;
            public final /* synthetic */ FutureResult<CmdResult> c;

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(String str) {
                this.a.getCmdMsgIntegrityManager().o3(this.b, true);
                FutureResult<CmdResult> futureResult2 = this.c;
                CmdResult cmdResult = new CmdResult(true, false, "");
                cmdResult.LIZIZ = true;
                futureResult2.LIZ(cmdResult);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                String string = error.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                FutureResult<CmdResult> futureResult2 = this.c;
                CmdResult cmdResult = new CmdResult(false, false, "");
                cmdResult.LIZIZ = true;
                cmdResult.LIZ(string);
                futureResult2.LIZ(cmdResult);
                this.a.getCmdMsgIntegrityManager().o3(this.b, false);
                UpdateGroupMemberCmdProcessor updateGroupMemberCmdProcessor = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.b);
                sb.append(" getMemberList get member list failed ");
                sb.append(error);
                updateGroupMemberCmdProcessor.logw(StringBuilderCache.release(sb));
            }

            {
                this.c = futureResult;
            }
        };
        getCmdMsgIntegrityManager().p3(uniqueKey);
        if (i == 0) {
            getConvMemberListManualTriggerTask = new GetConvMemberListTask(conversation, iRequestListener);
        } else {
            getConvMemberListManualTriggerTask = new GetConvMemberListManualTriggerTask(conversation, iRequestListener);
        }
        getAggregationManager().g3(getConvMemberListManualTriggerTask);
        return futureResult;
    }
}
