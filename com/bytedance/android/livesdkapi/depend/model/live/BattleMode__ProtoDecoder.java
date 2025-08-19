package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0ANO;
import X.C0ANP;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BattleMode__ProtoDecoder implements IProtoDecoder<C0ANP> {
    public static final C0ANO Companion;
    public static final InterfaceC21248117ym<C0ANP> META;
    public static final InterfaceC21252217zR meta_mode;
    public static final InterfaceC21252217zR meta_steal_tower_data;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ANO c0ano = new C0ANO();
        Companion = c0ano;
        C21247917yk c21247917yk = new C21247917yk("mode", 1, C260330A2a.LIZJ, null);
        meta_mode = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("steal_tower_data", 2, new C21247617yh("webcast.data.BattleMode.StealTowerData"), AFLambdaS301S0000000_5.get$arr$(2509));
        meta_steal_tower_data = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        BattleMode__ProtoDecoder$Companion$META$1 battleMode__ProtoDecoder$Companion$META$1 = new BattleMode__ProtoDecoder$Companion$META$1(c0ano);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleMode");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0ANP.class, c21247617yh, arrayList, battleMode__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ANP decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ANO.LIZ(flexDataNode);
    }
}
