package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C264290AHg;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomLinkInfo__ProtoDecoder implements IProtoDecoder<RoomLinkInfo> {
    public static final C264290AHg Companion;
    public static final InterfaceC21248117ym<RoomLinkInfo> META;
    public static final InterfaceC21252217zR meta_battle_settings;
    public static final InterfaceC21252217zR meta_channel_id;
    public static final InterfaceC21252217zR meta_linkmic_anchor_count;
    public static final InterfaceC21252217zR meta_rival_anchor_id;
    public static final InterfaceC21252217zR meta_rival_anchor_open_id;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C264290AHg c264290AHg = new C264290AHg();
        Companion = c264290AHg;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("channel_id", 1, c0a2z, null);
        meta_channel_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rival_anchor_id", 5, c0a2z, null);
        meta_rival_anchor_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("linkmic_anchor_count", 6, c0a2z, null);
        meta_linkmic_anchor_count = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("battle_settings", 4, new C21247617yh("webcast.data.LinkMic.LinkMicBattleSetting"), AFLambdaS301S0000000_5.get$arr$(2678));
        meta_battle_settings = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("rival_anchor_open_id", 5000, C260390A2g.LIZJ, null);
        meta_rival_anchor_open_id = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk4, c21247917yk, c21247917yk3, c21247917yk2};
        RoomLinkInfo__ProtoDecoder$Companion$META$1 roomLinkInfo__ProtoDecoder$Companion$META$1 = new RoomLinkInfo__ProtoDecoder$Companion$META$1(c264290AHg);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkMic");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(RoomLinkInfo.class, c21247617yh, arrayList, arrayList2, roomLinkInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomLinkInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264290AHg.LIZ(flexDataNode);
    }
}
