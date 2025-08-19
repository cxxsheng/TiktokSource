package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AMB;
import X.C0AMC;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
public final class BattleMultipleMatches3__ProtoDecoder implements IProtoDecoder<C0AMC> {
    public static final C0AMB Companion;
    public static final InterfaceC21248117ym<C0AMC> META;
    public static final InterfaceC21252217zR meta_current_match;
    public static final InterfaceC21252217zR meta_current_winner_open_id;
    public static final InterfaceC21252217zR meta_end;
    public static final InterfaceC21252217zR meta_user_infos;
    public static final InterfaceC21252217zR meta_winner_open_id;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AMB c0amb = new C0AMB();
        Companion = c0amb;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_infos", 1, new C1607300ror(c0a2z, new C21247617yh("webcast.data.MultipleMatchesUserInfo")), AFLambdaS301S0000000_5.get$arr$(2510));
        meta_user_infos = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("current_match", 2, c0a2z, null);
        meta_current_match = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("end", 3, C260360A2d.LIZJ, null);
        meta_end = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("winner_open_id", 5001, c260390A2g, null);
        meta_winner_open_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("current_winner_open_id", 5002, c260390A2g, null);
        meta_current_winner_open_id = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk5};
        BattleMultipleMatches3__ProtoDecoder$Companion$META$1 battleMultipleMatches3__ProtoDecoder$Companion$META$1 = new BattleMultipleMatches3__ProtoDecoder$Companion$META$1(c0amb);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultipleMatches3");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C0AMC.class, c21247617yh, arrayList, battleMultipleMatches3__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AMC decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AMB.LIZ(flexDataNode);
    }
}
