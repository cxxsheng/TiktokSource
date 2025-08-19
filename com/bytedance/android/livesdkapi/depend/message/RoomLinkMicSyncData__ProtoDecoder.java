package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C0AO5;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C264680AIt;
import X.C265120AKl;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerBaseInfo;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent__ProtoDecoder;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomLinkMicSyncData__ProtoDecoder implements IProtoDecoder<RoomLinkMicSyncData> {
    public static final C0AO5 Companion;
    public static final InterfaceC21248117ym<RoomLinkMicSyncData> META;
    public static final InterfaceC21252217zR meta_client_ui_info;
    public static final InterfaceC21252217zR meta_linked_users;
    public static final InterfaceC21252217zR meta_linker_base_info;
    public static final InterfaceC21252217zR meta_linker_content_map;
    public static final InterfaceC21252217zR meta_locked_positions;
    public static final InterfaceC21252217zR meta_positions;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_linked_users$_anonymous_$3() {
        return C21247217yd.LIZJ(IAnchorLinkUserBridge.class);
    }

    public static final Type meta_client_ui_info$_anonymous_$4() {
        ClientUIInfo.Companion.getClass();
        return C264680AIt.LJII;
    }

    public static final Type meta_linker_base_info$_anonymous_() {
        LinkerBaseInfo.Companion.getClass();
        return LinkerBaseInfo.META;
    }

    public static final Type meta_linker_content_map$_anonymous_$2() {
        RoomLinkerContent__ProtoDecoder.Companion.getClass();
        return RoomLinkerContent__ProtoDecoder.META;
    }

    public static final Type meta_locked_positions$_anonymous_$0() {
        LinkmicPositionItem.Companion.getClass();
        return C265120AKl.LJII;
    }

    public static final Type meta_positions$_anonymous_$1() {
        LinkmicPositionItem.Companion.getClass();
        return C265120AKl.LJII;
    }

    static {
        C0AO5 c0ao5 = new C0AO5();
        Companion = c0ao5;
        C21247917yk c21247917yk = new C21247917yk("linker_base_info", 3, new C21247617yh("webcast.data.LinkerBaseInfo"), new AObjectS15S0000000_5(350));
        meta_linker_base_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("locked_positions", 4, new C1607280rop(new C21247617yh("webcast.data.LinkmicPositionItem")), new AObjectS15S0000000_5(319));
        meta_locked_positions = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("positions", 5, new C1607280rop(new C21247617yh("webcast.data.LinkmicPositionItem")), new AObjectS15S0000000_5(321));
        meta_positions = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("linker_content_map", 2, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.RoomLinkerContent")), new AObjectS15S0000000_5(322));
        meta_linker_content_map = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("linked_users", 1, new C1607280rop(new C21247617yh("webcast.data.ListUser")), new AObjectS15S0000000_5(324));
        meta_linked_users = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("client_ui_info", 7, new C21247617yh("webcast.data.ClientUIInfo"), new AObjectS15S0000000_5(327));
        meta_client_ui_info = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk5, c21247917yk2, c21247917yk, c21247917yk3, c21247917yk4};
        RoomLinkMicSyncData__ProtoDecoder$Companion$META$1 roomLinkMicSyncData__ProtoDecoder$Companion$META$1 = new RoomLinkMicSyncData__ProtoDecoder$Companion$META$1(c0ao5);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomLinkMicSyncData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(RoomLinkMicSyncData.class, c21247617yh, arrayList, arrayList2, roomLinkMicSyncData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomLinkMicSyncData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AO5.LIZ(flexDataNode);
    }
}
