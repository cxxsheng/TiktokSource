package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2564609ub;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FreeCellGiftMessage__ProtoDecoder implements IProtoDecoder<FreeCellGiftMessage> {
    public static final C2564609ub Companion;
    public static final InterfaceC21248117ym<FreeCellGiftMessage> META;
    public static final InterfaceC21252217zR meta_combo_count;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_fan_ticket_count;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_group_count;
    public static final InterfaceC21252217zR meta_log_id;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_repeat_count;
    public static final InterfaceC21252217zR meta_room_fan_ticket_count;
    public static final InterfaceC21252217zR meta_to_user;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2564609ub c2564609ub = new C2564609ub();
        Companion = c2564609ub;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("gift_id", 2, c0a2z, null);
        meta_gift_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("fan_ticket_count", 3, c0a2z, null);
        meta_fan_ticket_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("room_fan_ticket_count", 10, c0a2z, null);
        meta_room_fan_ticket_count = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("group_count", 4, c0a2z, null);
        meta_group_count = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("repeat_count", 5, c0a2z, null);
        meta_repeat_count = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("combo_count", 6, c0a2z, null);
        meta_combo_count = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("user", 7, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1477));
        meta_user = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("to_user", 8, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1476));
        meta_to_user = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("log_id", 11, C260390A2g.LIZJ, null);
        meta_log_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("public_area_common", 12, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1475));
        meta_public_area_common = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1474));
        meta_common = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk8, c21247917yk9, c21247917yk3, c21247917yk4, c21247917yk11, c21247917yk, c21247917yk6, c21247917yk5, c21247917yk7, c21247917yk10};
        FreeCellGiftMessage__ProtoDecoder$Companion$META$1 freeCellGiftMessage__ProtoDecoder$Companion$META$1 = new FreeCellGiftMessage__ProtoDecoder$Companion$META$1(c2564609ub);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.FreeCellGiftMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247817yj(FreeCellGiftMessage.class, c21247617yh, arrayList, arrayList2, freeCellGiftMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FreeCellGiftMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2564609ub.LIZ(flexDataNode);
    }
}
