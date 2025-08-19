package com.bytedance.android.livesdkapi.depend.model.live;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C265760AMx;
import X.C265770AMy;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BattlePrecisionMatcher__ProtoDecoder implements IProtoDecoder<C265770AMy> {
    public static final C265760AMx Companion;
    public static final InterfaceC21248117ym<C265770AMy> META;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_room;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_tags;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265760AMx c265760AMx = new C265760AMx();
        Companion = c265760AMx;
        C21247917yk c21247917yk = new C21247917yk("open_id", 5000, C260390A2g.LIZJ, null);
        meta_open_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room", 2, new C21247617yh("webcast.data.Room"), AFLambdaS301S0000000_5.get$arr$(2513));
        meta_room = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("status", 3, C260330A2a.LIZJ, null);
        meta_status = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("tags", 4, new C1607280rop(new C21247617yh("webcast.data.BattleRivalTag")), AFLambdaS301S0000000_5.get$arr$(2514));
        meta_tags = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3, c21247917yk4};
        BattlePrecisionMatcher__ProtoDecoder$Companion$META$1 battlePrecisionMatcher__ProtoDecoder$Companion$META$1 = new BattlePrecisionMatcher__ProtoDecoder$Companion$META$1(c265760AMx);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PrecisionMatch.Matcher");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C265770AMy.class, c21247617yh, arrayList, battlePrecisionMatcher__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C265770AMy decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265760AMx.LIZ(flexDataNode);
    }
}
