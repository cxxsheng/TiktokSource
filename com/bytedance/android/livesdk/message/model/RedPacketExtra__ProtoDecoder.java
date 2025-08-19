package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2451909cQ;
import X.C2452009cR;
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
public final class RedPacketExtra__ProtoDecoder implements IProtoDecoder<C2452009cR> {
    public static final C2451909cQ Companion;
    public static final InterfaceC21248117ym<C2452009cR> META;
    public static final InterfaceC21252217zR meta_all_desc;
    public static final InterfaceC21252217zR meta_all_image;
    public static final InterfaceC21252217zR meta_current_round;
    public static final InterfaceC21252217zR meta_pct;
    public static final InterfaceC21252217zR meta_round_target;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2451909cQ c2451909cQ = new C2451909cQ();
        Companion = c2451909cQ;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("all_desc", 1, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_all_desc = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("all_image", 2, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(2100));
        meta_all_image = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("current_round", 3, c260330A2a, null);
        meta_current_round = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("pct", 4, c260330A2a, null);
        meta_pct = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("round_target", 5, new C1607280rop(C0A2Z.LIZJ), null);
        meta_round_target = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk3};
        RedPacketExtra__ProtoDecoder$Companion$META$1 redPacketExtra__ProtoDecoder$Companion$META$1 = new RedPacketExtra__ProtoDecoder$Companion$META$1(c2451909cQ);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LuckyBoxMessage.Extra");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C2452009cR.class, c21247617yh, arrayList, redPacketExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2452009cR decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2451909cQ.LIZ(flexDataNode);
    }
}
