package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2487909iE;
import X.C2488009iF;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomBorderMessage__ProtoDecoder implements IProtoDecoder<C2488009iF> {
    public static final C2487909iE Companion;
    public static final InterfaceC21248117ym<C2488009iF> META;
    public static final InterfaceC21252217zR meta_border_info;
    public static final InterfaceC21252217zR meta_common;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2487909iE c2487909iE = new C2487909iE();
        Companion = c2487909iE;
        C21247917yk c21247917yk = new C21247917yk("border_info", 2, new C21247617yh("webcast.data.BorderInfo"), AFLambdaS301S0000000_5.get$arr$(2115));
        meta_border_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2116));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        RoomBorderMessage__ProtoDecoder$Companion$META$1 roomBorderMessage__ProtoDecoder$Companion$META$1 = new RoomBorderMessage__ProtoDecoder$Companion$META$1(c2487909iE);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomBorderMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C2488009iF.class, c21247617yh, arrayList, roomBorderMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2488009iF decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2487909iE.LIZ(flexDataNode);
    }
}
