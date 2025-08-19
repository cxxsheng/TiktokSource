package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20357814eT;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.FeedShareEndCommandMessage;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NotifyTogetherEndCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20357814eT {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotifyTogetherEndCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC20357814eT
    public final FutureResult LJJIJ(int i, CommandMessage commandMessage, MessageBody msgBody) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feedShareEndCommand, msgSource=");
            sb.append(i);
            sb.append(", content=");
            sb.append(msgBody.content);
            logd("XRTC_IM_CMD", StringBuilderCache.release(sb));
            FeedShareEndCommandMessage feedShareEndCommandMessage = (FeedShareEndCommandMessage) GsonUtil.getGson().fromJson(msgBody.content, FeedShareEndCommandMessage.class);
            if (feedShareEndCommandMessage != null) {
                getIMClient().getBridge().handleFeedShareEndCmd(feedShareEndCommandMessage.LIZIZ(), feedShareEndCommandMessage.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.pro13.us.cm.processors.NotifyTogetherEndCmdProcessor", "feedShareEndCommand", "java/lang/Exception", ProfileManager.VERSION);
            loge("feedShareEndCommand error", e);
        }
        FutureResult futureResult = new FutureResult();
        futureResult.LIZ(new CmdResult(true, false, ""));
        return futureResult;
    }
}
