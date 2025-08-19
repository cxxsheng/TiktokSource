package com.bytedance.android.livesdk.message.model;

import X.C09WQ;
import X.C09WR;
import X.C21247617yh;
import X.C21247717yi;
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
public final class SandwichBorderMessage__ProtoDecoder implements IProtoDecoder<C09WR> {
    public static final C09WQ Companion;
    public static final InterfaceC21248117ym<C09WR> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_sandwich_border_info;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09WQ c09wq = new C09WQ();
        Companion = c09wq;
        C21247917yk c21247917yk = new C21247917yk("sandwich_border_info", 2, new C21247617yh("webcast.im.SandwichBorder"), AFLambdaS301S0000000_5.get$arr$(2167));
        meta_sandwich_border_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2166));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        SandwichBorderMessage__ProtoDecoder$Companion$META$1 sandwichBorderMessage__ProtoDecoder$Companion$META$1 = new SandwichBorderMessage__ProtoDecoder$Companion$META$1(c09wq);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SandwichBorderMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C09WR.class, c21247617yh, arrayList, sandwichBorderMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C09WR decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09WQ.LIZ(flexDataNode);
    }
}
