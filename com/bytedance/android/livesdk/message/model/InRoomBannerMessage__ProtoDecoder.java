package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2464109eO;
import X.C260330A2a;
import X.C260350A2c;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class InRoomBannerMessage__ProtoDecoder implements IProtoDecoder<InRoomBannerMessage> {
    public static final C2464109eO Companion;
    public static final InterfaceC21248117ym<InRoomBannerMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_container_type;
    public static final InterfaceC21252217zR meta_container_url;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_lynx_container_url;
    public static final InterfaceC21252217zR meta_op_type;
    public static final InterfaceC21252217zR meta_position;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2464109eO c2464109eO = new C2464109eO();
        Companion = c2464109eO;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_EXTRA, 2, C260350A2c.LIZIZ("JsonObject(string)"), null);
        meta_extra = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("position", 3, c260330A2a, null);
        meta_position = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("container_url", 5, c260390A2g, null);
        meta_container_url = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("lynx_container_url", 6, c260390A2g, null);
        meta_lynx_container_url = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("container_type", 7, c260330A2a, null);
        meta_container_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("op_type", 8, c260330A2a, null);
        meta_op_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1568));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk7, c21247917yk4, c21247917yk, c21247917yk5, c21247917yk2, c21247917yk6};
        InRoomBannerMessage__ProtoDecoder$Companion$META$1 inRoomBannerMessage__ProtoDecoder$Companion$META$1 = new InRoomBannerMessage__ProtoDecoder$Companion$META$1(c2464109eO);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.InRoomBannerMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(InRoomBannerMessage.class, c21247617yh, arrayList, arrayList2, inRoomBannerMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public InRoomBannerMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2464109eO.LIZ(flexDataNode);
    }
}
