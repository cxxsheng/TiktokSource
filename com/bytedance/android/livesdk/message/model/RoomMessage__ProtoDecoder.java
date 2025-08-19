package com.bytedance.android.livesdk.message.model;

import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2536609q5;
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

/* loaded from: classes51.dex */
public final class RoomMessage__ProtoDecoder implements IProtoDecoder<RoomMessage> {
    public static final C2536609q5 Companion;
    public static final InterfaceC21248117ym<RoomMessage> META;
    public static final InterfaceC21252217zR meta_biz_scene;
    public static final InterfaceC21252217zR meta_buried_point;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_forced_guarantee;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_roomMessageType;
    public static final InterfaceC21252217zR meta_supprot_landscape;
    public static final InterfaceC21252217zR meta_system_top_msg;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2536609q5 c2536609q5 = new C2536609q5();
        Companion = c2536609q5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, c260390A2g, null);
        meta_content = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("supprot_landscape", 3, c260360A2d, null);
        meta_supprot_landscape = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("roomMessageType", 4, C260330A2a.LIZJ, null);
        meta_roomMessageType = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("system_top_msg", 5, c260360A2d, null);
        meta_system_top_msg = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("biz_scene", 20, c260390A2g, null);
        meta_biz_scene = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("forced_guarantee", 6, c260360A2d, null);
        meta_forced_guarantee = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("buried_point", 30, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_buried_point = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("public_area_common", 7, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(2136));
        meta_public_area_common = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk(MiPushMessage.KEY_EXTRA, 40, new C21247617yh("webcast.im.RoomMsgExtra"), AFLambdaS301S0000000_5.get$arr$(2135));
        meta_extra = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2134));
        meta_common = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk10, c21247917yk5, c21247917yk2, c21247917yk7, c21247917yk9, c21247917yk4, c21247917yk6, c21247917yk, c21247917yk8};
        RoomMessage__ProtoDecoder$Companion$META$1 roomMessage__ProtoDecoder$Companion$META$1 = new RoomMessage__ProtoDecoder$Companion$META$1(c2536609q5);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247817yj(RoomMessage.class, c21247617yh, arrayList, arrayList2, roomMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2536609q5.LIZ(flexDataNode);
    }
}
