package com.ss.android.ugc.aweme.fund.redpacket.service;

import X.C1AYN;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RedPacketLogService implements IRedPacketLoggerService {
    public static volatile RedPacketLogService LIZ;

    public static RedPacketLogService LIZ() {
        if (LIZ == null) {
            synchronized (RedPacketLogService.class) {
                if (LIZ == null) {
                    LIZ = new RedPacketLogService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketLoggerService
    public final void LIZJ(String conversationId, String orderNo, boolean z, boolean z2) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        if (z2) {
            str = "chat_redpacket_notice_click";
        } else {
            str = "chat_redpacket_notice_show";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1AYN.LIZ(conversationId, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("envelope_order_no", orderNo);
        if (z) {
            str2 = "sender";
        } else {
            str2 = "receiver";
        }
        eventMapBuilderNewBuilder.appendParam("self_role", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logRedPacketNotice", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "0");
    }
}
