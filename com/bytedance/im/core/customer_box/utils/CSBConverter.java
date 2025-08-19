package com.bytedance.im.core.customer_box.utils;

import X.C20405914mE;
import X.C20442514s8;
import X.InterfaceC20413314nQ;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.csbbox.CSBConversationMeta;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.model.csbbox.CSBMessageMeta;
import com.bytedance.im.core.model.csbbox.CSBMessageModel;
import com.bytedance.im.core.proto.CSBConversationInfo;
import com.bytedance.im.core.proto.CSBMessage;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CSBConverter extends MultiInstanceBaseObject {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSBConverter(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static CSBMessageModel i3(CSBMessage msg) {
        long jLongValue;
        long jLongValue2;
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        CSBMessageModel cSBMessageModel = new CSBMessageModel();
        String conversation_id = msg.conversation_id;
        Intrinsics.checkNotNullExpressionValue(conversation_id, "conversation_id");
        cSBMessageModel.LIZJ = conversation_id;
        String str2 = msg.content;
        if (str2 == null) {
            str2 = "";
        }
        cSBMessageModel.LJ = str2;
        Long l = msg.server_message_id;
        long jLongValue3 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        cSBMessageModel.LIZIZ = jLongValue;
        Long l2 = msg.index_in_conversation;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = 0;
        }
        cSBMessageModel.LIZ = jLongValue2;
        Long l3 = msg.msg_create_time;
        if (l3 != null) {
            jLongValue3 = l3.longValue();
        }
        cSBMessageModel.LIZLLL = jLongValue3;
        Map<String, String> map = msg.ext;
        cSBMessageModel.LJFF = map;
        if (map != null && (str = map.get("s:modify_content")) != null) {
            cSBMessageModel.LJ = str;
        }
        return cSBMessageModel;
    }

    public final CSBConversationModel g3(CSBConversationMeta meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        CSBConversationModel cSBConversationModel = new CSBConversationModel();
        String str = meta.LIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        cSBConversationModel.LIZ = str;
        cSBConversationModel.LIZJ = meta.LIZIZ;
        cSBConversationModel.LJIIIIZZ = meta.LJI;
        cSBConversationModel.LIZLLL = meta.LIZJ;
        cSBConversationModel.LJ = meta.LIZLLL;
        cSBConversationModel.LJFF = meta.LJ;
        cSBConversationModel.LJI = meta.LJFF;
        CSBMessageMeta cSBMessageMeta = meta.LJII;
        long jLIZ = 0;
        if (cSBMessageMeta != null && cSBMessageMeta.LIZ > 0) {
            CSBMessageModel cSBMessageModel = new CSBMessageModel();
            cSBMessageModel.LIZIZ = cSBMessageMeta.LIZ;
            cSBMessageModel.LIZLLL = cSBMessageMeta.LIZIZ;
            String str2 = cSBMessageMeta.LIZJ;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            cSBMessageModel.LJ = str2;
            cSBConversationModel.LJIIJJI = cSBMessageModel;
            String str3 = cSBConversationModel.LIZ;
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            cSBMessageModel.LIZJ = str3;
        }
        InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge != null) {
            jLIZ = ((C20442514s8) cSBBoxBridge).LIZ(cSBConversationModel);
        }
        cSBConversationModel.LJIIJ = jLIZ;
        return cSBConversationModel;
    }

    public final CSBConversationModel h3(CSBConversationInfo info, CSBMessage cSBMessage) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        long jLongValue;
        InterfaceC20413314nQ cSBBoxBridge;
        Intrinsics.checkNotNullParameter(info, "info");
        CSBConversationModel cSBConversationModel = new CSBConversationModel();
        String conversation_id = info.conversation_id;
        Intrinsics.checkNotNullExpressionValue(conversation_id, "conversation_id");
        cSBConversationModel.LIZ = conversation_id;
        Integer conversation_type = info.conversation_type;
        Intrinsics.checkNotNullExpressionValue(conversation_type, "conversation_type");
        cSBConversationModel.LIZIZ = conversation_type.intValue();
        Long conversation_short_id = info.conversation_short_id;
        Intrinsics.checkNotNullExpressionValue(conversation_short_id, "conversation_short_id");
        cSBConversationModel.LIZJ = conversation_short_id.longValue();
        Integer num = info.badge_count;
        int iIntValue6 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        cSBConversationModel.LIZLLL = iIntValue;
        Integer num2 = info.read_badge_count;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        cSBConversationModel.LJ = iIntValue2;
        Integer num3 = info.important_badge_count;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 0;
        }
        cSBConversationModel.LJFF = iIntValue3;
        Integer num4 = info.read_important_badge_count;
        if (num4 != null) {
            iIntValue4 = num4.intValue();
        } else {
            iIntValue4 = 0;
        }
        cSBConversationModel.LJI = iIntValue4;
        Integer num5 = info.conversation_count_status;
        if (num5 != null) {
            iIntValue5 = num5.intValue();
        } else {
            iIntValue5 = 0;
        }
        cSBConversationModel.LJIIIIZZ = iIntValue5;
        Long l = info.min_index;
        long jLIZ = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        cSBConversationModel.LJII = jLongValue;
        Integer num6 = info.conversation_status;
        if (num6 != null) {
            iIntValue6 = num6.intValue();
        }
        cSBConversationModel.LJIIIZ = iIntValue6;
        cSBConversationModel.LJIIL = info.ext;
        if (cSBMessage != null) {
            if (cSBMessage.index_in_conversation.longValue() > info.min_index.longValue()) {
                cSBConversationModel.LJIIJJI = i3(cSBMessage);
            } else if (getOptions().debuggable && (cSBBoxBridge = getBridge().getCSBBoxBridge()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("drop low index msg ");
                sb.append(cSBMessage);
                C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb));
            }
        }
        InterfaceC20413314nQ cSBBoxBridge2 = getBridge().getCSBBoxBridge();
        if (cSBBoxBridge2 != null) {
            jLIZ = ((C20442514s8) cSBBoxBridge2).LIZ(cSBConversationModel);
        }
        cSBConversationModel.LJIIJ = jLIZ;
        return cSBConversationModel;
    }
}
