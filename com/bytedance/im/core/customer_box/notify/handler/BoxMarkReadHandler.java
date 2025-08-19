package com.bytedance.im.core.customer_box.notify.handler;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.proto.CSBConversationMarkReadEvent;
import com.bytedance.im.core.proto.NewCSBMessageNotify;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BoxMarkReadHandler extends BaseNotifyHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxMarkReadHandler(IMSdkContext context) {
        super(context, "MarkRead");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.im.core.customer_box.notify.handler.BaseNotifyHandler
    public final HandleResult j3(BusinessBoxType boxType, CSBConversationModel cSBConversationModel, NewCSBMessageNotify notify) {
        int iIntValue;
        Integer num;
        Integer num2;
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        Intrinsics.checkNotNullParameter(notify, "notify");
        if (cSBConversationModel == null) {
            return new HandleResult(ResultCase.DISCARD, null);
        }
        CSBConversationMarkReadEvent cSBConversationMarkReadEvent = notify.mark_read_event;
        ResultCase resultCase = ResultCase.UPDATE;
        CSBConversationModel cSBConversationModel2 = new CSBConversationModel(cSBConversationModel);
        int i = cSBConversationModel2.LJ;
        int iIntValue2 = 0;
        if (cSBConversationMarkReadEvent != null && (num2 = cSBConversationMarkReadEvent.read_badge_count) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        cSBConversationModel2.LJ = Math.max(i, iIntValue);
        int i2 = cSBConversationModel2.LJI;
        if (cSBConversationMarkReadEvent != null && (num = cSBConversationMarkReadEvent.read_important_badge_count) != null) {
            iIntValue2 = num.intValue();
        }
        cSBConversationModel2.LJI = Math.max(i2, iIntValue2);
        return new HandleResult(resultCase, cSBConversationModel2);
    }
}
