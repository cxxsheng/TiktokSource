package com.bytedance.im.core.customer_box.notify.handler;

import X.C20405914mE;
import X.C20442514s8;
import X.InterfaceC20413314nQ;
import com.bytedance.im.core.customer_box.utils.CSBConverter;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.model.csbbox.CSBConversationCountStatus;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.model.csbbox.CSBMessageModel;
import com.bytedance.im.core.model.csbbox.UpdateUnreadStatusReason;
import com.bytedance.im.core.proto.CSBMessage;
import com.bytedance.im.core.proto.NewCSBMessageNotify;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BoxNewMsgHandler extends BaseNotifyHandler {
    public final Lazy b;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxNewMsgHandler(IMSdkContext context) {
        super(context, "NewMsg");
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 45));
    }

    @Override // com.bytedance.im.core.customer_box.notify.handler.BaseNotifyHandler
    public final HandleResult j3(BusinessBoxType boxType, CSBConversationModel cSBConversationModel, NewCSBMessageNotify notify) {
        long jLongValue;
        int iIntValue;
        long jLIZ;
        int status;
        Long l;
        InterfaceC20413314nQ cSBBoxBridge;
        InterfaceC20413314nQ cSBBoxBridge2;
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        Intrinsics.checkNotNullParameter(notify, "notify");
        Object value = this.b.getValue();
        CSBMessage message = notify.message;
        Intrinsics.checkNotNullExpressionValue(message, "message");
        value.getClass();
        CSBMessageModel cSBMessageModelI3 = CSBConverter.i3(message);
        if (cSBConversationModel == null) {
            if (getOptions().debuggable && (cSBBoxBridge2 = getBridge().getCSBBoxBridge()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BoxNewMsgHandler miss conv write msg ");
                sb.append(cSBMessageModelI3);
                C20405914mE.LIZ(cSBBoxBridge2, StringBuilderCache.release(sb));
            }
            if (!i3().m3(boxType, CollectionsKt__CollectionsJVMKt.listOf(cSBMessageModelI3)) && (cSBBoxBridge = getBridge().getCSBBoxBridge()) != null) {
                C20405914mE.LIZIZ(cSBBoxBridge, "BoxNewMsgHandler write msg failed", null, 6);
            }
            return new HandleResult(ResultCase.MISS, null);
        }
        CSBMessage cSBMessage = notify.message;
        if (cSBMessage != null && (l = cSBMessage.index_in_conversation) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue < cSBConversationModel.LJII) {
            InterfaceC20413314nQ cSBBoxBridge3 = getBridge().getCSBBoxBridge();
            if (cSBBoxBridge3 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BoxNewMsgHandler new msg(");
                sb2.append(cSBMessage.index_in_conversation);
                sb2.append(") < minIndex(");
                sb2.append(cSBConversationModel.LJII);
                sb2.append(')');
                C20405914mE.LIZ(cSBBoxBridge3, StringBuilderCache.release(sb2));
            }
            return new HandleResult(ResultCase.DISCARD, null);
        }
        ResultCase resultCase = ResultCase.UPDATE;
        CSBConversationModel cSBConversationModel2 = new CSBConversationModel(cSBConversationModel);
        int i = cSBConversationModel2.LIZLLL;
        Integer num = notify.badge_count;
        int iIntValue2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        cSBConversationModel2.LIZLLL = Math.max(i, iIntValue);
        int i2 = cSBConversationModel2.LJFF;
        Integer num2 = notify.important_badge_count;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        cSBConversationModel2.LJFF = Math.max(i2, iIntValue2);
        cSBConversationModel2.LJIIJJI = cSBMessageModelI3;
        InterfaceC20413314nQ cSBBoxBridge4 = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge4 != null) {
            jLIZ = ((C20442514s8) cSBBoxBridge4).LIZ(cSBConversationModel2);
        } else {
            jLIZ = cSBConversationModel2.LJIIJ;
        }
        cSBConversationModel2.LJIIJ = jLIZ;
        if (getBridge().getCSBBoxBridge() != null) {
            UpdateUnreadStatusReason reason = UpdateUnreadStatusReason.RECEIVE_MSG;
            Intrinsics.checkNotNullParameter(reason, "reason");
            if (cSBConversationModel2.LJIIIIZZ == CSBConversationCountStatus.Discard.getStatus()) {
                status = CSBConversationCountStatus.Normal.getStatus();
            } else {
                status = cSBConversationModel2.LJIIIIZZ;
            }
        } else {
            status = cSBConversationModel2.LJIIIIZZ;
        }
        cSBConversationModel2.LJIIIIZZ = status;
        return new HandleResult(resultCase, cSBConversationModel2);
    }
}
