package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2447209bf;
import X.C2447309bg;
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
public final class RedPacket__ProtoDecoder implements IProtoDecoder<C2447309bg> {
    public static final C2447209bf Companion;
    public static final InterfaceC21248117ym<C2447309bg> META;
    public static final InterfaceC21252217zR meta_bonus_count;
    public static final InterfaceC21252217zR meta_bonus_type;
    public static final InterfaceC21252217zR meta_combo_count;
    public static final InterfaceC21252217zR meta_count_down;
    public static final InterfaceC21252217zR meta_disappear_time;
    public static final InterfaceC21252217zR meta_icon_url;
    public static final InterfaceC21252217zR meta_owner;
    public static final InterfaceC21252217zR meta_red_packet_group_id;
    public static final InterfaceC21252217zR meta_red_packet_source;
    public static final InterfaceC21252217zR meta_rush_time;
    public static final InterfaceC21252217zR meta_total_count_down;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2447209bf c2447209bf = new C2447209bf();
        Companion = c2447209bf;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("red_packet_group_id", 1, c0a2z, null);
        meta_red_packet_group_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("bonus_type", 2, c0a2z, null);
        meta_bonus_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("combo_count", 3, c0a2z, null);
        meta_combo_count = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("bonus_count", 4, c0a2z, null);
        meta_bonus_count = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("count_down", 5, c0a2z, null);
        meta_count_down = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("rush_time", 6, c0a2z, null);
        meta_rush_time = c21247917yk6;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("icon_url", 7, c260390A2g, null);
        meta_icon_url = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("disappear_time", 8, c0a2z, null);
        meta_disappear_time = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("owner", 9, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2102));
        meta_owner = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("total_count_down", 10, c0a2z, null);
        meta_total_count_down = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("red_packet_source", 11, c260390A2g, null);
        meta_red_packet_source = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk9, c21247917yk, c21247917yk5, c21247917yk11, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk10, c21247917yk6, c21247917yk8};
        RedPacket__ProtoDecoder$Companion$META$1 redPacket__ProtoDecoder$Companion$META$1 = new RedPacket__ProtoDecoder$Companion$META$1(c2447209bf);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RedPacket");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247717yi(C2447309bg.class, c21247617yh, arrayList, redPacket__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2447309bg decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2447209bf.LIZ(flexDataNode);
    }
}
