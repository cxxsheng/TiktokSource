package com.bytedance.android.livesdk.message.model;

import X.C09WZ;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicPositionVerifyContent__ProtoDecoder implements IProtoDecoder<LinkMicPositionVerifyContent> {
    public static final C09WZ Companion;
    public static final InterfaceC21248117ym<LinkMicPositionVerifyContent> META;
    public static final InterfaceC21252217zR meta_current_verify_position;
    public static final InterfaceC21252217zR meta_final_position_items;
    public static final InterfaceC21252217zR meta_verify_position_items;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09WZ c09wz = new C09WZ();
        Companion = c09wz;
        C21247917yk c21247917yk = new C21247917yk("current_verify_position", 1, C0A2Z.LIZJ, null);
        meta_current_verify_position = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("verify_position_items", 2, new C1607280rop(new C21247617yh("webcast.im.LinkMicPositionVerifyItem")), AFLambdaS301S0000000_5.get$arr$(1801));
        meta_verify_position_items = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("final_position_items", 3, new C1607280rop(new C21247617yh("webcast.data.LinkmicPositionItem")), AFLambdaS301S0000000_5.get$arr$(1800));
        meta_final_position_items = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        LinkMicPositionVerifyContent__ProtoDecoder$Companion$META$1 linkMicPositionVerifyContent__ProtoDecoder$Companion$META$1 = new LinkMicPositionVerifyContent__ProtoDecoder$Companion$META$1(c09wz);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicPositionVerifyContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkMicPositionVerifyContent.class, c21247617yh, arrayList, arrayList2, linkMicPositionVerifyContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicPositionVerifyContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09WZ.LIZ(flexDataNode);
    }
}
