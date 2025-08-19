package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2553009sj;
import X.C2553109sk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomMessageGiftExtra__ProtoDecoder implements IProtoDecoder<C2553109sk> {
    public static final C2553009sj Companion;
    public static final InterfaceC21248117ym<C2553109sk> META;
    public static final InterfaceC21252217zR meta_client_gift_source;
    public static final InterfaceC21252217zR meta_describe;
    public static final InterfaceC21252217zR meta_diamond_count;
    public static final InterfaceC21252217zR meta_gift_count;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_gift_name;
    public static final InterfaceC21252217zR meta_group_id;
    public static final InterfaceC21252217zR meta_image;
    public static final InterfaceC21252217zR meta_webp_image;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2553009sj c2553009sj = new C2553009sj();
        Companion = c2553009sj;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("gift_id", 1, c0a2z, null);
        meta_gift_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("gift_name", 2, c260390A2g, null);
        meta_gift_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("gift_count", 3, c0a2z, null);
        meta_gift_count = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("image", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2132));
        meta_image = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("webp_image", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2133));
        meta_webp_image = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("group_id", 6, c0a2z, null);
        meta_group_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("client_gift_source", 7, C260330A2a.LIZJ, null);
        meta_client_gift_source = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("describe", 8, c260390A2g, null);
        meta_describe = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("diamond_count", 9, c0a2z, null);
        meta_diamond_count = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk6, c21247917yk7, c21247917yk, c21247917yk2, c21247917yk8, c21247917yk3, c21247917yk9, c21247917yk5};
        RoomMessageGiftExtra__ProtoDecoder$Companion$META$1 roomMessageGiftExtra__ProtoDecoder$Companion$META$1 = new RoomMessageGiftExtra__ProtoDecoder$Companion$META$1(c2553009sj);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomMsgGiftExtra");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(C2553109sk.class, c21247617yh, arrayList, roomMessageGiftExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2553109sk decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2553009sj.LIZ(flexDataNode);
    }
}
