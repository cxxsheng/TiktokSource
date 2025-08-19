package com.bytedance.android.livesdkapi.depend.model.live.roomchannel;

import X.C0A2Z;
import X.C1579700r6L;
import X.C1579720r6N;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomChannelInfo__ProtoDecoder implements IProtoDecoder<C1579700r6L> {
    public static final C1579720r6N Companion;
    public static final InterfaceC21248117ym<C1579700r6L> META;
    public static final InterfaceC21252217zR meta_channel_id;
    public static final InterfaceC21252217zR meta_channel_name;
    public static final InterfaceC21252217zR meta_create_app_id;
    public static final InterfaceC21252217zR meta_create_type;
    public static final InterfaceC21252217zR meta_disable_member_invite;
    public static final InterfaceC21252217zR meta_enable_announcement;
    public static final InterfaceC21252217zR meta_fans_create_info;
    public static final InterfaceC21252217zR meta_invite_disable_toast;
    public static final InterfaceC21252217zR meta_is_owner;
    public static final InterfaceC21252217zR meta_max_member_count;
    public static final InterfaceC21252217zR meta_member_count;
    public static final InterfaceC21252217zR meta_need_approval_user;
    public static final InterfaceC21252217zR meta_owner;
    public static final InterfaceC21252217zR meta_room_channel_mode;
    public static final InterfaceC21252217zR meta_rtc_ext_info;
    public static final InterfaceC21252217zR meta_secret_chat_info;
    public static final InterfaceC21252217zR meta_token;
    public static final InterfaceC21252217zR meta_top_user;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C1579720r6N c1579720r6N = new C1579720r6N();
        Companion = c1579720r6N;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("is_owner", 3, c260360A2d, null);
        meta_is_owner = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("channel_name", 6, c260390A2g, null);
        meta_channel_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("need_approval_user", 8, new C21247617yh("webcast.data.User"), AFLambdaS350S0000000_52.get$arr$(183));
        meta_need_approval_user = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("token", 2, c260390A2g, null);
        meta_token = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("owner", 9, new C21247617yh("webcast.data.User"), AFLambdaS350S0000000_52.get$arr$(184));
        meta_owner = c21247917yk5;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("max_member_count", 10, c0a2z, null);
        meta_max_member_count = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("top_user", 5, new C1607280rop(new C21247617yh("webcast.data.User")), AFLambdaS350S0000000_52.get$arr$(185));
        meta_top_user = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("channel_id", 1, c0a2z, null);
        meta_channel_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("enable_announcement", 14, c260360A2d, null);
        meta_enable_announcement = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("room_channel_mode", 7, C260330A2a.LIZJ, null);
        meta_room_channel_mode = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("secret_chat_info", 12, new C21247617yh("webcast.data.SecretChatInfo"), AFLambdaS301S0000000_5.get$arr$(3166));
        meta_secret_chat_info = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("fans_create_info", 16, new C21247617yh("webcast.data.FansChannelCreateInfo"), AFLambdaS301S0000000_5.get$arr$(3164));
        meta_fans_create_info = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("member_count", 4, c0a2z, null);
        meta_member_count = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("rtc_ext_info", CameraPositionSearchWaitTime.DEFAULT, new C21247617yh("webcast.data.RtcExtInfo"), AFLambdaS301S0000000_5.get$arr$(3165));
        meta_rtc_ext_info = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("create_type", 11, c0a2z, null);
        meta_create_type = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("invite_disable_toast", 18, c260390A2g, null);
        meta_invite_disable_toast = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("create_app_id", 19, c0a2z, null);
        meta_create_app_id = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("disable_member_invite", 17, c260360A2d, null);
        meta_disable_member_invite = c21247917yk18;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk14, c21247917yk, c21247917yk9, c21247917yk15, c21247917yk3, c21247917yk6, c21247917yk4, c21247917yk18, c21247917yk12, c21247917yk16, c21247917yk7, c21247917yk13, c21247917yk8, c21247917yk10, c21247917yk11, c21247917yk17};
        RoomChannelInfo__ProtoDecoder$Companion$META$1 roomChannelInfo__ProtoDecoder$Companion$META$1 = new RoomChannelInfo__ProtoDecoder$Companion$META$1(c1579720r6N);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomChannelInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 18);
        META = new C21247717yi(C1579700r6L.class, c21247617yh, arrayList, roomChannelInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1579700r6L decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1579720r6N.LIZ(flexDataNode);
    }
}
