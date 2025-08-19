package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C265610AMi;
import X.C265620AMj;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BattleStarActivityGradeChange__ProtoDecoder implements IProtoDecoder<C265620AMj> {
    public static final C265610AMi Companion;
    public static final InterfaceC21248117ym<C265620AMj> META;
    public static final InterfaceC21252217zR meta_score;
    public static final InterfaceC21252217zR meta_star;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265610AMi c265610AMi = new C265610AMi();
        Companion = c265610AMi;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("star", 1, c0a2z, null);
        meta_star = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("score", 2, c0a2z, null);
        meta_score = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        BattleStarActivityGradeChange__ProtoDecoder$Companion$META$1 battleStarActivityGradeChange__ProtoDecoder$Companion$META$1 = new BattleStarActivityGradeChange__ProtoDecoder$Companion$META$1(c265610AMi);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleStarActivityGradeChange");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C265620AMj.class, c21247617yh, arrayList, battleStarActivityGradeChange__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C265620AMj decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265610AMi.LIZ(flexDataNode);
    }
}
