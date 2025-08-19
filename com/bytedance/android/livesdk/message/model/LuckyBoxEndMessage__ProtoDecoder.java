package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2429409Xd;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LuckyBoxEndMessage__ProtoDecoder implements IProtoDecoder<LuckyBoxEndMessage> {
    public static final C2429409Xd Companion;
    public static final InterfaceC21248117ym<LuckyBoxEndMessage> META;
    public static final InterfaceC21252217zR meta_box_id;
    public static final InterfaceC21252217zR meta_common;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2429409Xd c2429409Xd = new C2429409Xd();
        Companion = c2429409Xd;
        C21247917yk c21247917yk = new C21247917yk("box_id", 2, C0A2Z.LIZJ, null);
        meta_box_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1959));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        LuckyBoxEndMessage__ProtoDecoder$Companion$META$1 luckyBoxEndMessage__ProtoDecoder$Companion$META$1 = new LuckyBoxEndMessage__ProtoDecoder$Companion$META$1(c2429409Xd);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LuckyBoxEndMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LuckyBoxEndMessage.class, c21247617yh, arrayList, arrayList2, luckyBoxEndMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LuckyBoxEndMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2429409Xd.LIZ(flexDataNode);
    }
}
