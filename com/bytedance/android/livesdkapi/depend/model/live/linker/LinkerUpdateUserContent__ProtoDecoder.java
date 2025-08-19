package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C0AOE;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C264680AIt;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent__ProtoDecoder;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerUpdateUserContent__ProtoDecoder implements IProtoDecoder<LinkerUpdateUserContent> {
    public static final C0AOE Companion;
    public static final InterfaceC21248117ym<LinkerUpdateUserContent> META;
    public static final InterfaceC21252217zR meta_ack_message;
    public static final InterfaceC21252217zR meta_client_ui_info;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_from_open_id;
    public static final InterfaceC21252217zR meta_from_user_id;
    public static final InterfaceC21252217zR meta_linked_users;
    public static final InterfaceC21252217zR meta_linker_content_map;
    public static final InterfaceC21252217zR meta_to_open_id;
    public static final InterfaceC21252217zR meta_to_user_id;
    public static final InterfaceC21252217zR meta_update_info;
    public static final InterfaceC21252217zR meta_version;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_linked_users$_anonymous_() {
        return C21247217yd.LIZJ(IAnchorLinkUserBridge.class);
    }

    public static final Type meta_client_ui_info$_anonymous_$1() {
        ClientUIInfo.Companion.getClass();
        return C264680AIt.LJII;
    }

    public static final Type meta_linker_content_map$_anonymous_$0() {
        RoomLinkerContent__ProtoDecoder.Companion.getClass();
        return RoomLinkerContent__ProtoDecoder.META;
    }

    static {
        C0AOE c0aoe = new C0AOE();
        Companion = c0aoe;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("version", 6, c0a2z, null);
        meta_version = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("update_info", 3, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_update_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("linked_users", 4, new C1607280rop(new C21247617yh("webcast.data.ListUser")), new AObjectS15S0000000_5(403));
        meta_linked_users = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_EXTRA, 5, c260390A2g, null);
        meta_extra = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("from_open_id", 5000, c260390A2g, null);
        meta_from_open_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("from_user_id", 1, c0a2z, null);
        meta_from_user_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("to_user_id", 2, c0a2z, null);
        meta_to_user_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("linker_content_map", 7, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), new AObjectS15S0000000_5(404));
        meta_linker_content_map = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("to_open_id", 5001, c260390A2g, null);
        meta_to_open_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("ack_message", 8, c260390A2g, null);
        meta_ack_message = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("client_ui_info", 9, new C21247617yh("webcast.data.ClientUIInfo"), new AObjectS15S0000000_5(381));
        meta_client_ui_info = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk3, c21247917yk10, c21247917yk5, c21247917yk9, c21247917yk7, c21247917yk4, c21247917yk2, c21247917yk, c21247917yk8, c21247917yk6};
        LinkerUpdateUserContent__ProtoDecoder$Companion$META$1 linkerUpdateUserContent__ProtoDecoder$Companion$META$1 = new LinkerUpdateUserContent__ProtoDecoder$Companion$META$1(c0aoe);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerUpdateUserContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247817yj(LinkerUpdateUserContent.class, c21247617yh, arrayList, arrayList2, linkerUpdateUserContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerUpdateUserContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AOE.LIZ(flexDataNode);
    }
}
