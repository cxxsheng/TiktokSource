package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C266550APy;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerInviteContent__ProtoDecoder implements IProtoDecoder<LinkerInviteContent> {
    public static final C266550APy Companion;
    public static final InterfaceC21248117ym<LinkerInviteContent> META;
    public static final InterfaceC21252217zR meta_from_open_id;
    public static final InterfaceC21252217zR meta_from_room_id;
    public static final InterfaceC21252217zR meta_from_user_id;
    public static final InterfaceC21252217zR meta_invite_source;
    public static final InterfaceC21252217zR meta_invitee_followed_users;
    public static final InterfaceC21252217zR meta_inviter_users;
    public static final InterfaceC21252217zR meta_inviter_with_audience;
    public static final InterfaceC21252217zR meta_rtc_join_channel;
    public static final InterfaceC21252217zR meta_rtc_push_stream;
    public static final InterfaceC21252217zR meta_sec_from_user_id;
    public static final InterfaceC21252217zR meta_support_multi_pk_team_mode;
    public static final InterfaceC21252217zR meta_to_linkmic_id_str;
    public static final InterfaceC21252217zR meta_to_open_id;
    public static final InterfaceC21252217zR meta_to_rtc_ext_info;
    public static final InterfaceC21252217zR meta_to_user_id;
    public static final InterfaceC21252217zR meta_vendor;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C266550APy c266550APy = new C266550APy();
        Companion = c266550APy;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("from_user_id", 1, c0a2z, null);
        meta_from_user_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("from_open_id", 5000, c260390A2g, null);
        meta_from_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("to_open_id", 5001, c260390A2g, null);
        meta_to_open_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("to_user_id", 23, c0a2z, null);
        meta_to_user_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("vendor", 5, c0a2z, null);
        meta_vendor = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("sec_from_user_id", 6, c260390A2g, null);
        meta_sec_from_user_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("invite_source", 10, C260330A2a.LIZJ, null);
        meta_invite_source = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("invitee_followed_users", 21, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(3050));
        meta_invitee_followed_users = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("inviter_users", 22, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(3051));
        meta_inviter_users = c21247917yk9;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk10 = new C21247917yk("inviter_with_audience", 20, c260360A2d, null);
        meta_inviter_with_audience = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("from_room_id", 2, c0a2z, null);
        meta_from_room_id = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("to_rtc_ext_info", 3, c260390A2g, null);
        meta_to_rtc_ext_info = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("rtc_join_channel", 4, c260360A2d, null);
        meta_rtc_join_channel = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("to_linkmic_id_str", 7, c260390A2g, null);
        meta_to_linkmic_id_str = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("rtc_push_stream", 8, c260360A2d, null);
        meta_rtc_push_stream = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("support_multi_pk_team_mode", 15, c260360A2d, null);
        meta_support_multi_pk_team_mode = c21247917yk16;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk2, c21247917yk7, c21247917yk6, c21247917yk16, c21247917yk9, c21247917yk8, c21247917yk15, c21247917yk12, c21247917yk10, c21247917yk13, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk14, c21247917yk};
        LinkerInviteContent__ProtoDecoder$Companion$META$1 linkerInviteContent__ProtoDecoder$Companion$META$1 = new LinkerInviteContent__ProtoDecoder$Companion$META$1(c266550APy);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerInviteContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        META = new C21247817yj(LinkerInviteContent.class, c21247617yh, arrayList, arrayList2, linkerInviteContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerInviteContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266550APy.LIZ(flexDataNode);
    }
}
