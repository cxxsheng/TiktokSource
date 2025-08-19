package com.bytedance.im.core.customer_box.notify.handler;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.proto.CSBConversationCountStatusChangeEvent;
import com.bytedance.im.core.proto.NewCSBMessageNotify;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BoxCountStatusChangeHandler extends BaseNotifyHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxCountStatusChangeHandler(IMSdkContext context) {
        super(context, "CountStatusChange");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.im.core.customer_box.notify.handler.BaseNotifyHandler
    public final HandleResult j3(BusinessBoxType boxType, CSBConversationModel cSBConversationModel, NewCSBMessageNotify notify) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        Intrinsics.checkNotNullParameter(notify, "notify");
        if (cSBConversationModel == null) {
            return new HandleResult(ResultCase.DISCARD, null);
        }
        ResultCase resultCase = ResultCase.UPDATE;
        CSBConversationModel cSBConversationModel2 = new CSBConversationModel(cSBConversationModel);
        CSBConversationCountStatusChangeEvent cSBConversationCountStatusChangeEvent = notify.conv_count_status_change_event;
        if (cSBConversationCountStatusChangeEvent != null && (num = cSBConversationCountStatusChangeEvent.conversation_count_status) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        cSBConversationModel2.LJIIIIZZ = iIntValue;
        return new HandleResult(resultCase, cSBConversationModel2);
    }
}
