package com.bytedance.android.livesdkapi.depend.model.live;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C265570AMe;
import X.C265580AMf;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MvpListInfo__ProtoDecoder implements IProtoDecoder<C265580AMf> {
    public static final C265570AMe Companion;
    public static final InterfaceC21248117ym<C265580AMf> META;
    public static final InterfaceC21252217zR meta_anchor_open_id;
    public static final InterfaceC21252217zR meta_rank_list;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265570AMe c265570AMe = new C265570AMe();
        Companion = c265570AMe;
        C21247917yk c21247917yk = new C21247917yk("anchor_open_id", 5000, C260390A2g.LIZJ, null);
        meta_anchor_open_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rank_list", 2, new C1607280rop(new C21247617yh("webcast.data.BattleArmy.RankUser")), AFLambdaS301S0000000_5.get$arr$(2606));
        meta_rank_list = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        MvpListInfo__ProtoDecoder$Companion$META$1 mvpListInfo__ProtoDecoder$Companion$META$1 = new MvpListInfo__ProtoDecoder$Companion$META$1(c265570AMe);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleArmy");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C265580AMf.class, c21247617yh, arrayList, mvpListInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C265580AMf decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265570AMe.LIZ(flexDataNode);
    }
}
