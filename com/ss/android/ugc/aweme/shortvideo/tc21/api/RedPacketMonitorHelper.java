package com.ss.android.ugc.aweme.shortvideo.tc21.api;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RedPacketMonitorHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJFF(final long j) {
        CreativeMonitorExperiment.LJII("wallet_red_packets_send_request", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.tc21.api.RedPacketMonitorHelper$monitorRedPacketSendSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", 0);
                creativeMobEvent.appendParam("duration", j);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZJ(final Integer num, final String str) {
        CreativeMonitorExperiment.LJII("wallet_red_packets_query_resource_status_request", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.tc21.api.RedPacketMonitorHelper$monitorRedPacketQueryCouponFailed$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", 1);
                Integer num2 = num;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = -1;
                }
                creativeMobEvent.appendParam("error_code", iIntValue);
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                creativeMobEvent.appendParam("error_msg", str2);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZLLL(final long j, final Integer num) {
        CreativeMonitorExperiment.LJII("wallet_red_packets_query_resource_status_request", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.tc21.api.RedPacketMonitorHelper$monitorRedPacketQueryCouponSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", 0);
                creativeMobEvent.appendParam("duration", j);
                Integer num2 = num;
                if (num2 != null) {
                    creativeMobEvent.appendParam("rpStatus", num2.intValue());
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJ(final Integer num, final String str) {
        CreativeMonitorExperiment.LJII("wallet_red_packets_send_request", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.tc21.api.RedPacketMonitorHelper$monitorRedPacketSendFailed$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", 1);
                Integer num2 = num;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = -1;
                }
                creativeMobEvent.appendParam("error_code", iIntValue);
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                creativeMobEvent.appendParam("error_msg", str2);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZ(final int i, final Integer num, final String str) {
        CreativeMonitorExperiment.LJII("wallet_red_packets_detail_request", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.tc21.api.RedPacketMonitorHelper$monitorRedPacketDetailFailed$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", 1);
                creativeMobEvent.appendParam("type", i);
                Integer num2 = num;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = -1;
                }
                creativeMobEvent.appendParam("error_code", iIntValue);
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                creativeMobEvent.appendParam("error_msg", str2);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZIZ(final int i, final long j, final Integer num) {
        CreativeMonitorExperiment.LJII("wallet_red_packets_detail_request", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.tc21.api.RedPacketMonitorHelper$monitorRedPacketDetailSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", 0);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("type", i);
                Integer num2 = num;
                if (num2 != null) {
                    creativeMobEvent.appendParam("rpStatus", num2.intValue());
                }
                return Unit.INSTANCE;
            }
        });
    }
}
