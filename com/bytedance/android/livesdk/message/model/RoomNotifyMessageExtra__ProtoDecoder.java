package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2424009Vb;
import X.C260360A2d;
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
public final class RoomNotifyMessageExtra__ProtoDecoder implements IProtoDecoder<RoomNotifyMessageExtra> {
    public static final C2424009Vb Companion;
    public static final InterfaceC21248117ym<RoomNotifyMessageExtra> META;
    public static final InterfaceC21252217zR meta_background;
    public static final InterfaceC21252217zR meta_content_list;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_need_gift_frequency;
    public static final InterfaceC21252217zR meta_params;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2424009Vb c2424009Vb = new C2424009Vb();
        Companion = c2424009Vb;
        C21247917yk c21247917yk = new C21247917yk("background", 2, new C21247617yh("webcast.im.NotifyMessage.Background"), AFLambdaS301S0000000_5.get$arr$(2139));
        meta_background = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("content_list", 3, new C21247617yh("webcast.im.NotifyMessage.ContentList"), AFLambdaS301S0000000_5.get$arr$(2140));
        meta_content_list = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("duration", 1, C0A2Z.LIZJ, null);
        meta_duration = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("params", 5, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_params = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("need_gift_frequency", 6, C260360A2d.LIZJ, null);
        meta_need_gift_frequency = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk2, c21247917yk, c21247917yk4};
        RoomNotifyMessageExtra__ProtoDecoder$Companion$META$1 roomNotifyMessageExtra__ProtoDecoder$Companion$META$1 = new RoomNotifyMessageExtra__ProtoDecoder$Companion$META$1(c2424009Vb);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.NotifyMessage.Extra");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(RoomNotifyMessageExtra.class, c21247617yh, arrayList, roomNotifyMessageExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomNotifyMessageExtra decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2424009Vb.LIZ(flexDataNode);
    }
}
