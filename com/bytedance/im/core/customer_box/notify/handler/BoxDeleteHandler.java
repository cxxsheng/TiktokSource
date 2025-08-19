package com.bytedance.im.core.customer_box.notify.handler;

import X.C20405914mE;
import X.InterfaceC20413314nQ;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.model.csbbox.CSBMessageModel;
import com.bytedance.im.core.proto.CSBConversationDeleteEvent;
import com.bytedance.im.core.proto.NewCSBMessageNotify;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BoxDeleteHandler extends BaseNotifyHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxDeleteHandler(IMSdkContext context) {
        super(context, "Delete");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.im.core.customer_box.notify.handler.BaseNotifyHandler
    public final HandleResult j3(BusinessBoxType boxType, CSBConversationModel cSBConversationModel, NewCSBMessageNotify notify) {
        long jLongValue;
        long j;
        Long l;
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        Intrinsics.checkNotNullParameter(notify, "notify");
        if (cSBConversationModel == null) {
            return new HandleResult(ResultCase.DELETE, null);
        }
        CSBConversationDeleteEvent cSBConversationDeleteEvent = notify.conv_delete_event;
        if (cSBConversationDeleteEvent != null && (l = cSBConversationDeleteEvent.min_index) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        CSBMessageModel cSBMessageModel = cSBConversationModel.LJIIJJI;
        if (cSBMessageModel != null) {
            j = cSBMessageModel.LIZ;
        } else {
            j = -1;
        }
        if (jLongValue < j) {
            InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Delete invalid: lastMsgIndex:");
                sb.append(j);
                sb.append(", conversationMinIndex:");
                sb.append(cSBConversationModel.LJII);
                sb.append(", remoteMinIndex:");
                sb.append(jLongValue);
                C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb));
            }
            return new HandleResult(ResultCase.DISCARD, null);
        }
        return new HandleResult(ResultCase.DELETE, null);
    }
}
