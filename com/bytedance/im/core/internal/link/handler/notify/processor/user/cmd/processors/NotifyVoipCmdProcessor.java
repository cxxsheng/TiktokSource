package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20357814eT;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.dependency.IClientBridge;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.VoipCommandMessage;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NotifyVoipCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20357814eT {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotifyVoipCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC20357814eT
    public final FutureResult LJJIJ(int i, CommandMessage commandMessage, MessageBody msgBody) {
        boolean z;
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        try {
            VoipCommandMessage voipCommandMessage = (VoipCommandMessage) GsonUtil.getGson().fromJson(msgBody.content, VoipCommandMessage.class);
            if (voipCommandMessage != null) {
                IClientBridge bridge = getIMClient().getBridge();
                long jLJ = voipCommandMessage.LJ();
                long jLJFF = voipCommandMessage.LJFF();
                long jLIZIZ = voipCommandMessage.LIZIZ();
                long jLJI = voipCommandMessage.LJI();
                int iLIZLLL = voipCommandMessage.LIZLLL();
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                Long create_time = msgBody.create_time;
                Intrinsics.checkNotNullExpressionValue(create_time, "create_time");
                bridge.handleVoipCmd(jLJ, jLJFF, jLIZIZ, jLJI, iLIZLLL, z, create_time.longValue(), voipCommandMessage.LJII(), voipCommandMessage.LIZ(), voipCommandMessage.LIZJ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.pro13.us.cm.processors.NotifyVoipCmdProcessor", "handleVoipCommand", "java/lang/Exception", ProfileManager.VERSION);
            loge("handleVoipCmd error", e);
        }
        FutureResult futureResult = new FutureResult();
        futureResult.LIZ(new CmdResult(true, false, ""));
        return futureResult;
    }
}
