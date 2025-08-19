package com.bytedance.im.core.model;

import com.bytedance.im.core.exp.IMSdkCmdV2ArchOpAB;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CmdMsgChainV2ExecuteVersionRangeManager extends BaseInboxTypeRangeManager {
    @Override // com.bytedance.im.core.model.BaseInboxTypeRangeManager
    public final String k3() {
        return "CmdMsgChainV2ExecuteVersionRangeManager";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmdMsgChainV2ExecuteVersionRangeManager(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.im.core.model.BaseInboxTypeRangeManager
    public final String i3(int i) {
        Object objQ3 = getSPUtils().Q3(i, "", p3("cmd_message_chain_v2_integrity"));
        Intrinsics.checkNotNullExpressionValue(objQ3, "getValueWithInbox(...)");
        return (String) objQ3;
    }

    public final long q3(int i) {
        Object objQ3 = getSPUtils().Q3(i, 0L, p3("cmd_message_chain_v2_integrity_last_check_index"));
        Intrinsics.checkNotNullExpressionValue(objQ3, "getValueWithInbox(...)");
        return ((Number) objQ3).longValue();
    }

    public final String p3(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        IMSdkCmdV2ArchOpAB iMSdkCmdV2ArchOpAB = IMSdkCmdV2ArchOpAB.LIZ;
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkCmdV2ArchOpAB.getClass();
        sb.append(IMSdkCmdV2ArchOpAB.LIZIZ(iMSdkContext).LIZ());
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.im.core.model.BaseInboxTypeRangeManager
    public final void o3(int i, String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        getSPUtils().X4(i, jsonString, p3("cmd_message_chain_v2_integrity"));
    }
}
