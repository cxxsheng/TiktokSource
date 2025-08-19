package com.bytedance.android.livesdkapi.depend.model.live.roomchannel;

import X.C0A2Z;
import X.C0AQ4;
import X.C0AQ5;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomChannelData__ProtoDecoder implements IProtoDecoder<C0AQ5> {
    public static final C0AQ4 Companion;
    public static final InterfaceC21248117ym<C0AQ5> META;
    public static final InterfaceC21252217zR meta_background;
    public static final InterfaceC21252217zR meta_can_create;
    public static final InterfaceC21252217zR meta_can_link_mic;
    public static final InterfaceC21252217zR meta_channel_list;
    public static final InterfaceC21252217zR meta_hide_landscape;
    public static final InterfaceC21252217zR meta_limit_of_num;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_support_room_channel_mode;
    public static final InterfaceC21252217zR meta_user_in_fans_group_map;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AQ4 c0aq4 = new C0AQ4();
        Companion = c0aq4;
        C21247917yk c21247917yk = new C21247917yk("background", 6, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3162));
        meta_background = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("status", 1, c260330A2a, null);
        meta_status = c21247917yk2;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("can_link_mic", 8, c260360A2d, null);
        meta_can_link_mic = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("limit_of_num", 4, c260330A2a, null);
        meta_limit_of_num = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("channel_list", 2, new C1607280rop(new C21247617yh("webcast.data.RoomChannelInfo")), AFLambdaS301S0000000_5.get$arr$(3163));
        meta_channel_list = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("user_in_fans_group_map", 9, new C1607300ror(C0A2Z.LIZJ, c260360A2d), null);
        meta_user_in_fans_group_map = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("hide_landscape", 101, c260360A2d, null);
        meta_hide_landscape = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("can_create", 5, c260360A2d, null);
        meta_can_create = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("support_room_channel_mode", 3, c260330A2a, null);
        meta_support_room_channel_mode = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk8, c21247917yk7, c21247917yk, c21247917yk9, c21247917yk5, c21247917yk6, c21247917yk2};
        RoomChannelData__ProtoDecoder$Companion$META$1 roomChannelData__ProtoDecoder$Companion$META$1 = new RoomChannelData__ProtoDecoder$Companion$META$1(c0aq4);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomChannelData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(C0AQ5.class, c21247617yh, arrayList, roomChannelData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AQ5 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AQ4.LIZ(flexDataNode);
    }
}
