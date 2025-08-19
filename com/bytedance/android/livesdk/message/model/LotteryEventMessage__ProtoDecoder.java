package com.bytedance.android.livesdk.message.model;

import X.AnonymousClass1822;
import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LotteryEventMessage__ProtoDecoder implements IProtoDecoder<LotteryEventMessage> {
    public static final AnonymousClass1822 Companion;
    public static final InterfaceC21248117ym<LotteryEventMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_conditions;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_lottery_audit_failure_reason;
    public static final InterfaceC21252217zR meta_lottery_current_time;
    public static final InterfaceC21252217zR meta_lottery_draw_time;
    public static final InterfaceC21252217zR meta_lottery_id;
    public static final InterfaceC21252217zR meta_lottery_start_time;
    public static final InterfaceC21252217zR meta_lottery_status;
    public static final InterfaceC21252217zR meta_lucky_count;
    public static final InterfaceC21252217zR meta_max_random_delay_duration_by_ms;
    public static final InterfaceC21252217zR meta_prize_count;
    public static final InterfaceC21252217zR meta_prize_type;
    public static final InterfaceC21252217zR meta_rule_page_scheme;
    public static final InterfaceC21252217zR meta_server_biz_data;
    public static final InterfaceC21252217zR meta_ui_config;
    public static final InterfaceC21252217zR meta_use_new_draw_interaction;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        AnonymousClass1822 anonymousClass1822 = new AnonymousClass1822();
        Companion = anonymousClass1822;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("lottery_id", 2, c0a2z, null);
        meta_lottery_id = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("lottery_status", 3, c260330A2a, null);
        meta_lottery_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("lottery_start_time", 4, c0a2z, null);
        meta_lottery_start_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("lottery_draw_time", 5, c0a2z, null);
        meta_lottery_draw_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("lottery_current_time", 6, c0a2z, null);
        meta_lottery_current_time = c21247917yk5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("rule_page_scheme", 7, c260390A2g, null);
        meta_rule_page_scheme = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("prize_type", 8, c0a2z, null);
        meta_prize_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("lottery_audit_failure_reason", 9, c260390A2g, null);
        meta_lottery_audit_failure_reason = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("conditions", 10, new C1607280rop(c260330A2a), null);
        meta_conditions = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("use_new_draw_interaction", 12, C260360A2d.LIZJ, null);
        meta_use_new_draw_interaction = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("max_random_delay_duration_by_ms", 20, c0a2z, null);
        meta_max_random_delay_duration_by_ms = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("prize_count", 13, c0a2z, null);
        meta_prize_count = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("ui_config", 17, c260390A2g, null);
        meta_ui_config = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("lucky_count", 14, c0a2z, null);
        meta_lucky_count = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("server_biz_data", 16, c260390A2g, null);
        meta_server_biz_data = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk(MiPushMessage.KEY_EXTRA, 11, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_extra = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1957));
        meta_common = c21247917yk17;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk15, c21247917yk, c21247917yk14, c21247917yk6, c21247917yk5, c21247917yk11, c21247917yk17, c21247917yk10, c21247917yk2, c21247917yk16, c21247917yk9, c21247917yk13, c21247917yk8, c21247917yk7, c21247917yk12};
        LotteryEventMessage__ProtoDecoder$Companion$META$1 lotteryEventMessage__ProtoDecoder$Companion$META$1 = new LotteryEventMessage__ProtoDecoder$Companion$META$1(anonymousClass1822);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LotteryEventNewMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 17);
        META = new C21247817yj(LotteryEventMessage.class, c21247617yh, arrayList, arrayList2, lotteryEventMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LotteryEventMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return AnonymousClass1822.LIZ(flexDataNode);
    }
}
