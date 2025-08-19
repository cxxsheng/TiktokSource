package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C266540APx;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class OfficialChannelInfo__ProtoDecoder implements IProtoDecoder<OfficialChannelInfo> {
    public static final C266540APx Companion;
    public static final InterfaceC21248117ym<OfficialChannelInfo> META;
    public static final InterfaceC21252217zR meta_backup_room_id;
    public static final InterfaceC21252217zR meta_channel_intro;
    public static final InterfaceC21252217zR meta_channel_name;
    public static final InterfaceC21252217zR meta_channel_user;
    public static final InterfaceC21252217zR meta_delay_enter_time;
    public static final InterfaceC21252217zR meta_end_timestamp;
    public static final InterfaceC21252217zR meta_forbidden_before_end;
    public static final InterfaceC21252217zR meta_host_can_accept_gift;
    public static final InterfaceC21252217zR meta_host_open_ids;
    public static final InterfaceC21252217zR meta_host_permission;
    public static final InterfaceC21252217zR meta_host_uids;
    public static final InterfaceC21252217zR meta_living_user;
    public static final InterfaceC21252217zR meta_max_enter_time;
    public static final InterfaceC21252217zR meta_max_next_time;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C266540APx c266540APx = new C266540APx();
        Companion = c266540APx;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("forbidden_before_end", 5, c0a2z, null);
        meta_forbidden_before_end = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("max_next_time", 8, c0a2z, null);
        meta_max_next_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("channel_user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2607));
        meta_channel_user = c21247917yk3;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("host_permission", 10, c260360A2d, null);
        meta_host_permission = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("backup_room_id", 11, c0a2z, null);
        meta_backup_room_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("host_uids", 14, new C1607280rop(c0a2z), null);
        meta_host_uids = c21247917yk6;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("channel_name", 2, c260390A2g, null);
        meta_channel_name = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("channel_intro", 3, c260390A2g, null);
        meta_channel_intro = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("max_enter_time", 7, c0a2z, null);
        meta_max_enter_time = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("end_timestamp", 4, c0a2z, null);
        meta_end_timestamp = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("host_open_ids", 5000, new C1607280rop(c260390A2g), null);
        meta_host_open_ids = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("delay_enter_time", 9, new C1607300ror(c0a2z, c0a2z), null);
        meta_delay_enter_time = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("host_can_accept_gift", 13, c260360A2d, null);
        meta_host_can_accept_gift = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("living_user", 12, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2608));
        meta_living_user = c21247917yk14;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk11, c21247917yk12, c21247917yk14, c21247917yk5, c21247917yk2, c21247917yk6, c21247917yk4, c21247917yk3, c21247917yk13, c21247917yk8, c21247917yk10, c21247917yk, c21247917yk9};
        OfficialChannelInfo__ProtoDecoder$Companion$META$1 officialChannelInfo__ProtoDecoder$Companion$META$1 = new OfficialChannelInfo__ProtoDecoder$Companion$META$1(c266540APx);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.OfficialChannelInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        META = new C21247817yj(OfficialChannelInfo.class, c21247617yh, arrayList, arrayList2, officialChannelInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public OfficialChannelInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266540APx.LIZ(flexDataNode);
    }
}
