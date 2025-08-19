package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2572709vu;
import X.C2572809vv;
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
public final class RoomPushMessage__ProtoDecoder implements IProtoDecoder<C2572809vv> {
    public static final C2572709vu Companion;
    public static final InterfaceC21248117ym<C2572809vv> META;
    public static final InterfaceC21252217zR meta_action_content;
    public static final InterfaceC21252217zR meta_action_icon;
    public static final InterfaceC21252217zR meta_action_type;
    public static final InterfaceC21252217zR meta_color;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_new_background_image;
    public static final InterfaceC21252217zR meta_push_message_display_time;
    public static final InterfaceC21252217zR meta_source;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2572709vu c2572709vu = new C2572709vu();
        Companion = c2572709vu;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("color", 3, c260390A2g, null);
        meta_color = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("action_content", 6, c260390A2g, null);
        meta_action_content = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("action_type", 7, c0a2z, null);
        meta_action_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("push_message_display_time", 8, c0a2z, null);
        meta_push_message_display_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("new_background_image", 11, new C21247617yh("webcast.im.FlexImageStruct"), AFLambdaS301S0000000_5.get$arr$(2146));
        meta_new_background_image = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("action_icon", 10, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2144));
        meta_action_icon = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("source", 12, c260390A2g, null);
        meta_source = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2145));
        meta_common = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk, c21247917yk8, c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk7, c21247917yk5};
        RoomPushMessage__ProtoDecoder$Companion$META$1 roomPushMessage__ProtoDecoder$Companion$META$1 = new RoomPushMessage__ProtoDecoder$Companion$META$1(c2572709vu);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomBottomMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(C2572809vv.class, c21247617yh, arrayList, roomPushMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2572809vv decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2572709vu.LIZ(flexDataNode);
    }
}
