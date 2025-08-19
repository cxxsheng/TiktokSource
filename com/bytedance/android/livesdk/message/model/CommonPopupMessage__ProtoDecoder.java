package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2463109eE;
import X.C2463209eF;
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
public final class CommonPopupMessage__ProtoDecoder implements IProtoDecoder<C2463209eF> {
    public static final C2463109eE Companion;
    public static final InterfaceC21248117ym<C2463209eF> META;
    public static final InterfaceC21252217zR meta_anchor_pop_up;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_schema_url;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2463109eE c2463109eE = new C2463109eE();
        Companion = c2463109eE;
        C21247917yk c21247917yk = new C21247917yk("schema_url", 2, C260390A2g.LIZJ, null);
        meta_schema_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("anchor_pop_up", 3, C260360A2d.LIZJ, null);
        meta_anchor_pop_up = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1412));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        CommonPopupMessage__ProtoDecoder$Companion$META$1 commonPopupMessage__ProtoDecoder$Companion$META$1 = new CommonPopupMessage__ProtoDecoder$Companion$META$1(c2463109eE);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CommonPopupMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2463209eF.class, c21247617yh, arrayList, commonPopupMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2463209eF decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2463109eE.LIZ(flexDataNode);
    }
}
