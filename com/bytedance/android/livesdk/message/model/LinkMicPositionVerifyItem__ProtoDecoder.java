package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2438209aD;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicPositionVerifyItem__ProtoDecoder implements IProtoDecoder<LinkMicPositionVerifyItem> {
    public static final C2438209aD Companion;
    public static final InterfaceC21248117ym<LinkMicPositionVerifyItem> META;
    public static final InterfaceC21252217zR meta_position;
    public static final InterfaceC21252217zR meta_position_name;
    public static final InterfaceC21252217zR meta_position_type;
    public static final InterfaceC21252217zR meta_verify_status;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2438209aD c2438209aD = new C2438209aD();
        Companion = c2438209aD;
        C21247917yk c21247917yk = new C21247917yk("position", 1, C0A2Z.LIZJ, null);
        meta_position = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("position_name", 2, C260390A2g.LIZJ, null);
        meta_position_name = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("verify_status", 3, c260330A2a, null);
        meta_verify_status = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("position_type", 4, c260330A2a, null);
        meta_position_type = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4};
        LinkMicPositionVerifyItem__ProtoDecoder$Companion$META$1 linkMicPositionVerifyItem__ProtoDecoder$Companion$META$1 = new LinkMicPositionVerifyItem__ProtoDecoder$Companion$META$1(c2438209aD);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicPositionVerifyItem");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(LinkMicPositionVerifyItem.class, c21247617yh, arrayList, arrayList2, linkMicPositionVerifyItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicPositionVerifyItem decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2438209aD.LIZ(flexDataNode);
    }
}
