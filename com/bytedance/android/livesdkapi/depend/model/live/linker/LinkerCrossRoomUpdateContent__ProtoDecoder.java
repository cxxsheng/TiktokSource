package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C0AO7;
import X.C0AO8;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
public final class LinkerCrossRoomUpdateContent__ProtoDecoder implements IProtoDecoder<C0AO8> {
    public static final C0AO7 Companion;
    public static final InterfaceC21248117ym<C0AO8> META;
    public static final InterfaceC21252217zR meta_client_ui_info;
    public static final InterfaceC21252217zR meta_from_room_id;
    public static final InterfaceC21252217zR meta_linked_users;
    public static final InterfaceC21252217zR meta_linker_content_map;
    public static final InterfaceC21252217zR meta_to_room_id;
    public static final InterfaceC21252217zR meta_update_info;
    public static final InterfaceC21252217zR meta_version;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AO7 c0ao7 = new C0AO7();
        Companion = c0ao7;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("from_room_id", 1, c0a2z, null);
        meta_from_room_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("to_room_id", 2, c0a2z, null);
        meta_to_room_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("update_info", 3, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_update_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("linked_users", 4, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(3040));
        meta_linked_users = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("version", 5, c0a2z, null);
        meta_version = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("linker_content_map", 6, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), AFLambdaS301S0000000_5.get$arr$(3041));
        meta_linker_content_map = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("client_ui_info", 7, new C21247617yh("webcast.data.ClientUIInfo"), AFLambdaS301S0000000_5.get$arr$(3039));
        meta_client_ui_info = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk4, c21247917yk, c21247917yk3, c21247917yk2, c21247917yk5, c21247917yk6};
        LinkerCrossRoomUpdateContent__ProtoDecoder$Companion$META$1 linkerCrossRoomUpdateContent__ProtoDecoder$Companion$META$1 = new LinkerCrossRoomUpdateContent__ProtoDecoder$Companion$META$1(c0ao7);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerCrossRoomUpdateContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C0AO8.class, c21247617yh, arrayList, linkerCrossRoomUpdateContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AO8 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AO7.LIZ(flexDataNode);
    }
}
