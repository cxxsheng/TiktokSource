package com.bytedance.android.livesdk.message.model;

import X.C09WU;
import X.C09WV;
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
public final class PopularCardMessage__ProtoDecoder implements IProtoDecoder<C09WV> {
    public static final C09WU Companion;
    public static final InterfaceC21248117ym<C09WV> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_popular_card_info;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09WU c09wu = new C09WU();
        Companion = c09wu;
        C21247917yk c21247917yk = new C21247917yk("popular_card_info", 2, new C21247617yh("webcast.im.PopularCardMessage.PopularCardInfo"), AFLambdaS301S0000000_5.get$arr$(2035));
        meta_popular_card_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2034));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        PopularCardMessage__ProtoDecoder$Companion$META$1 popularCardMessage__ProtoDecoder$Companion$META$1 = new PopularCardMessage__ProtoDecoder$Companion$META$1(c09wu);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PopularCardMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C09WV.class, c21247617yh, arrayList, popularCardMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C09WV decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09WU.LIZ(flexDataNode);
    }
}
