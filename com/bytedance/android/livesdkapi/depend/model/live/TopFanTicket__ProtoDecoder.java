package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C264170AGu;
import X.C264180AGv;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TopFanTicket__ProtoDecoder implements IProtoDecoder<C264180AGv> {
    public static final C264170AGu Companion;
    public static final InterfaceC21248117ym<C264180AGv> META;
    public static final InterfaceC21252217zR meta_fan_ticket;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C264170AGu c264170AGu = new C264170AGu();
        Companion = c264170AGu;
        C21247917yk c21247917yk = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2815));
        meta_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("fan_ticket", 1, C0A2Z.LIZJ, null);
        meta_fan_ticket = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        TopFanTicket__ProtoDecoder$Companion$META$1 topFanTicket__ProtoDecoder$Companion$META$1 = new TopFanTicket__ProtoDecoder$Companion$META$1(c264170AGu);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TopFan");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C264180AGv.class, c21247617yh, arrayList, topFanTicket__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C264180AGv decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264170AGu.LIZ(flexDataNode);
    }
}
