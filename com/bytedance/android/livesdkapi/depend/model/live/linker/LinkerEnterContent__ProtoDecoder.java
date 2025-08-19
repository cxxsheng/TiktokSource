package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C265940ANp;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerEnterContent__ProtoDecoder implements IProtoDecoder<LinkerEnterContent> {
    public static final C265940ANp Companion;
    public static final InterfaceC21248117ym<LinkerEnterContent> META;
    public static final InterfaceC21252217zR meta_apply_type;
    public static final InterfaceC21252217zR meta_city_effect;
    public static final InterfaceC21252217zR meta_client_ui_info;
    public static final InterfaceC21252217zR meta_linked_users;
    public static final InterfaceC21252217zR meta_linker_content_map;
    public static final InterfaceC21252217zR meta_match_effect;
    public static final InterfaceC21252217zR meta_msg_board_item;
    public static final InterfaceC21252217zR meta_pre_link_users;
    public static final InterfaceC21252217zR meta_user_id;
    public static final InterfaceC21252217zR meta_user_open_id;
    public static final InterfaceC21252217zR meta_version;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265940ANp c265940ANp = new C265940ANp();
        Companion = c265940ANp;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("version", 7, c0a2z, null);
        meta_version = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("linked_users", 1, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(3044));
        meta_linked_users = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user_id", 2, c0a2z, null);
        meta_user_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("apply_type", 3, C260330A2a.LIZJ, null);
        meta_apply_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("pre_link_users", 4, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(3048));
        meta_pre_link_users = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("match_effect", 5, new C21247617yh("webcast.im.MatchEffect"), AFLambdaS301S0000000_5.get$arr$(3046));
        meta_match_effect = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("city_effect", 6, new C21247617yh("webcast.im.CityEffect"), AFLambdaS301S0000000_5.get$arr$(3042));
        meta_city_effect = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("linker_content_map", 8, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), AFLambdaS301S0000000_5.get$arr$(3045));
        meta_linker_content_map = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("msg_board_item", 9, new C21247617yh("webcast.data.MsgBoardItemInfo"), AFLambdaS301S0000000_5.get$arr$(3047));
        meta_msg_board_item = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("user_open_id", 5000, C260390A2g.LIZJ, null);
        meta_user_open_id = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("client_ui_info", 15, new C21247617yh("webcast.data.ClientUIInfo"), AFLambdaS301S0000000_5.get$arr$(3043));
        meta_client_ui_info = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk6, c21247917yk2, c21247917yk7, c21247917yk3, c21247917yk10, c21247917yk, c21247917yk8, c21247917yk5, c21247917yk4, c21247917yk9};
        LinkerEnterContent__ProtoDecoder$Companion$META$1 linkerEnterContent__ProtoDecoder$Companion$META$1 = new LinkerEnterContent__ProtoDecoder$Companion$META$1(c265940ANp);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerEnterContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247817yj(LinkerEnterContent.class, c21247617yh, arrayList, arrayList2, linkerEnterContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerEnterContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265940ANp.LIZ(flexDataNode);
    }
}
