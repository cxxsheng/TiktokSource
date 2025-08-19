package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C266260AOv;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomUserSeqMessage__ProtoDecoder implements IProtoDecoder<RoomUserSeqMessage> {
    public static final C266260AOv Companion;
    public static final InterfaceC21248117ym<RoomUserSeqMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_online_user_for_anchor;
    public static final InterfaceC21252217zR meta_pop_str;
    public static final InterfaceC21252217zR meta_popularity;
    public static final InterfaceC21252217zR meta_ranks;
    public static final InterfaceC21252217zR meta_seats;
    public static final InterfaceC21252217zR meta_total;
    public static final InterfaceC21252217zR meta_total_pv_for_anchor;
    public static final InterfaceC21252217zR meta_total_str;
    public static final InterfaceC21252217zR meta_total_user;
    public static final InterfaceC21252217zR meta_total_user_str;
    public static final InterfaceC21252217zR meta_up_right_stats_str_complete;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C266260AOv c266260AOv = new C266260AOv();
        Companion = c266260AOv;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("total", 3, c0a2z, null);
        meta_total = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("ranks", 2, new C1607280rop(new C21247617yh("webcast.im.RoomUserSeqMessage.Contributor")), AFLambdaS301S0000000_5.get$arr$(2451));
        meta_ranks = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("pop_str", 4, c260390A2g, null);
        meta_pop_str = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("seats", 5, new C1607280rop(new C21247617yh("webcast.im.RoomUserSeqMessage.Contributor")), AFLambdaS301S0000000_5.get$arr$(2452));
        meta_seats = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("popularity", 6, c0a2z, null);
        meta_popularity = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("total_user", 7, c0a2z, null);
        meta_total_user = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("total_user_str", 8, c260390A2g, null);
        meta_total_user_str = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("total_str", 9, c260390A2g, null);
        meta_total_str = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("online_user_for_anchor", 10, c260390A2g, null);
        meta_online_user_for_anchor = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("total_pv_for_anchor", 11, c260390A2g, null);
        meta_total_pv_for_anchor = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("up_right_stats_str_complete", 13, c260390A2g, null);
        meta_up_right_stats_str_complete = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2450));
        meta_common = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk, c21247917yk2, c21247917yk6, c21247917yk12, c21247917yk10, c21247917yk11, c21247917yk5, c21247917yk3, c21247917yk8, c21247917yk9, c21247917yk4};
        RoomUserSeqMessage__ProtoDecoder$Companion$META$1 roomUserSeqMessage__ProtoDecoder$Companion$META$1 = new RoomUserSeqMessage__ProtoDecoder$Companion$META$1(c266260AOv);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomUserSeqMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247717yi(RoomUserSeqMessage.class, c21247617yh, arrayList, roomUserSeqMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomUserSeqMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266260AOv.LIZ(flexDataNode);
    }
}
