package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0ANJ;
import X.C0ANK;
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
public final class BattleLinkerInviteMessageExtra_GameInfo__ProtoDecoder implements IProtoDecoder<C0ANK> {
    public static final C0ANJ Companion;
    public static final InterfaceC21248117ym<C0ANK> META;
    public static final InterfaceC21252217zR meta_game_text;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ANJ c0anj = new C0ANJ();
        Companion = c0anj;
        C21247917yk c21247917yk = new C21247917yk("game_text", 1, C260390A2g.LIZJ, null);
        meta_game_text = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        BattleLinkerInviteMessageExtra_GameInfo__ProtoDecoder$Companion$META$1 battleLinkerInviteMessageExtra_GameInfo__ProtoDecoder$Companion$META$1 = new BattleLinkerInviteMessageExtra_GameInfo__ProtoDecoder$Companion$META$1(c0anj);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleLinkerInviteMessageExtra.GameInfo");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C0ANK.class, c21247617yh, arrayList, battleLinkerInviteMessageExtra_GameInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ANK decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ANJ.LIZ(flexDataNode);
    }
}
