package com.bytedance.im.core.internal.link.handler.notify;

import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CheckCmdReceivedCompleteInfo;
import com.bytedance.im.core.model.CmdMsgChainV2ReceivedVersionRangeManager;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CmdMsgChainV2IntegrityChecker extends MultiInstanceBaseObject {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmdMsgChainV2IntegrityChecker(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void g3(int i) {
        boolean zIsRangeListNullOrEmpty;
        CmdMsgChainV2ReceivedVersionRangeManager cmdMsgChainV2ReceivedVersionRangeManager = getCmdMsgChainV2ReceivedVersionRangeManager();
        synchronized (cmdMsgChainV2ReceivedVersionRangeManager) {
            zIsRangeListNullOrEmpty = cmdMsgChainV2ReceivedVersionRangeManager.j3(i).isRangeListNullOrEmpty();
        }
        if (zIsRangeListNullOrEmpty) {
            return;
        }
        CheckCmdReceivedCompleteInfo checkCmdReceivedCompleteInfoQ3 = cmdMsgChainV2ReceivedVersionRangeManager.q3(i);
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_cmd_cmd_msg_chain_v2_receive_complete";
        teaEventMonitorBuilder.LIZ(Long.valueOf(checkCmdReceivedCompleteInfoQ3.LIZJ), "leak_count");
        teaEventMonitorBuilder.LIZ(Long.valueOf(checkCmdReceivedCompleteInfoQ3.LIZIZ), "total_count");
        teaEventMonitorBuilder.LIZ(CollectionsKt___CollectionsKt.joinToString$default(checkCmdReceivedCompleteInfoQ3.LIZLLL, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), "leak_range");
        if (checkCmdReceivedCompleteInfoQ3.LIZ) {
            teaEventMonitorBuilder.LIZ(1, "is_complete");
        } else {
            teaEventMonitorBuilder.LIZ(0, "is_complete");
        }
        teaEventMonitorBuilder.LJFF();
        cmdMsgChainV2ReceivedVersionRangeManager.p3(i);
    }
}
