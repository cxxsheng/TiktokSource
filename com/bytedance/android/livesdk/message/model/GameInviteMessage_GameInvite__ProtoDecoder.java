package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2518809nD;
import X.C2518909nE;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GameInviteMessage_GameInvite__ProtoDecoder implements IProtoDecoder<C2518909nE> {
    public static final C2518809nD Companion;
    public static final InterfaceC21248117ym<C2518909nE> META;
    public static final InterfaceC21252217zR meta_create_time;
    public static final InterfaceC21252217zR meta_expire_time;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_id_str;
    public static final InterfaceC21252217zR meta_kind;
    public static final InterfaceC21252217zR meta_now_time;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2518809nD c2518809nD = new C2518809nD();
        Companion = c2518809nD;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("id_str", 8, C260390A2g.LIZJ, null);
        meta_id_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("kind", 2, c0a2z, null);
        meta_kind = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("create_time", 3, c0a2z, null);
        meta_create_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("now_time", 4, c0a2z, null);
        meta_now_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("expire_time", 5, c0a2z, null);
        meta_expire_time = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("status", 6, c0a2z, null);
        meta_status = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("room_id", 7, c0a2z, null);
        meta_room_id = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk8, c21247917yk4, c21247917yk3, c21247917yk2, c21247917yk6, c21247917yk, c21247917yk7};
        GameInviteMessage_GameInvite__ProtoDecoder$Companion$META$1 gameInviteMessage_GameInvite__ProtoDecoder$Companion$META$1 = new GameInviteMessage_GameInvite__ProtoDecoder$Companion$META$1(c2518809nD);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GameInvite");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(C2518909nE.class, c21247617yh, arrayList, gameInviteMessage_GameInvite__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2518909nE decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2518809nD.LIZ(flexDataNode);
    }
}
