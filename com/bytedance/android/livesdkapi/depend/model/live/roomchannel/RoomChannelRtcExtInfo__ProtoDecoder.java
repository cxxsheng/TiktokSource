package com.bytedance.android.livesdkapi.depend.model.live.roomchannel;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C266760AQt;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomChannelRtcExtInfo__ProtoDecoder implements IProtoDecoder<RoomChannelRtcExtInfo> {
    public static final C266760AQt Companion;
    public static final InterfaceC21248117ym<RoomChannelRtcExtInfo> META;
    public static final InterfaceC21252217zR meta_link_mic_id_str;
    public static final InterfaceC21252217zR meta_live_core_exr_info;
    public static final InterfaceC21252217zR meta_public_stream_id;
    public static final InterfaceC21252217zR meta_rtc_ext_info;
    public static final InterfaceC21252217zR meta_rtc_strategy;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C266760AQt c266760AQt = new C266760AQt();
        Companion = c266760AQt;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("rtc_ext_info", 2, c260390A2g, null);
        meta_rtc_ext_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("live_core_exr_info", 3, c260390A2g, null);
        meta_live_core_exr_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("rtc_strategy", 4, c260390A2g, null);
        meta_rtc_strategy = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("public_stream_id", 5, c260390A2g, null);
        meta_public_stream_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("link_mic_id_str", 1, c260390A2g, null);
        meta_link_mic_id_str = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk5, c21247917yk2, c21247917yk3};
        RoomChannelRtcExtInfo__ProtoDecoder$Companion$META$1 roomChannelRtcExtInfo__ProtoDecoder$Companion$META$1 = new RoomChannelRtcExtInfo__ProtoDecoder$Companion$META$1(c266760AQt);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RtcExtInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(RoomChannelRtcExtInfo.class, c21247617yh, arrayList, arrayList2, roomChannelRtcExtInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomChannelRtcExtInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266760AQt.LIZ(flexDataNode);
    }
}
