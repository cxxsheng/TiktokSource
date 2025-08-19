package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AM6;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicBattleScore__ProtoDecoder implements IProtoDecoder<LinkMicBattleScore> {
    public static final C0AM6 Companion;
    public static final InterfaceC21248117ym<LinkMicBattleScore> META;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_score;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AM6 c0am6 = new C0AM6();
        Companion = c0am6;
        C21247917yk c21247917yk = new C21247917yk("open_id", 5000, C260390A2g.LIZJ, null);
        meta_open_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("score", 2, C0A2Z.LIZJ, null);
        meta_score = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        LinkMicBattleScore__ProtoDecoder$Companion$META$1 linkMicBattleScore__ProtoDecoder$Companion$META$1 = new LinkMicBattleScore__ProtoDecoder$Companion$META$1(c0am6);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkMic.LinkMicBattleScore");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(LinkMicBattleScore.class, c21247617yh, arrayList, linkMicBattleScore__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicBattleScore decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AM6.LIZ(flexDataNode);
    }
}
