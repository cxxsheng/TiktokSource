package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20357814eT;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class PushIncentiveChatDataCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20357814eT {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushIncentiveChatDataCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC20357814eT
    public final FutureResult LJJIJ(int i, CommandMessage commandMessage, MessageBody msgBody) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        try {
            getObserverUtils().k3(getConvertUtils().y3(null, msgBody, ""), commandMessage, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.pro13.us.cm.processors.PushIncentiveChatDataCmdProcessor", "pr", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parse message exception ");
            sb.append(Log.getStackTraceString(e));
            loge(StringBuilderCache.release(sb));
        }
        FutureResult futureResult = new FutureResult();
        futureResult.LIZ(new CmdResult(true, false, ""));
        return futureResult;
    }
}
