package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AOT;
import X.C0AOU;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GameExtraInfo__ProtoDecoder implements IProtoDecoder<C0AOU> {
    public static final C0AOT Companion;
    public static final InterfaceC21248117ym<C0AOU> META;
    public static final InterfaceC21252217zR meta_data;
    public static final InterfaceC21252217zR meta_game_id;
    public static final InterfaceC21252217zR meta_game_kind;
    public static final InterfaceC21252217zR meta_gift_limit;
    public static final InterfaceC21252217zR meta_kind;
    public static final InterfaceC21252217zR meta_loader;
    public static final InterfaceC21252217zR meta_reload;
    public static final InterfaceC21252217zR meta_round_id;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AOT c0aot = new C0AOT();
        Companion = c0aot;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("status", 2, c260330A2a, null);
        meta_status = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("reload", 9, c0a2z, null);
        meta_reload = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("game_id", 3, c0a2z, null);
        meta_game_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("round_id", 5, c0a2z, null);
        meta_round_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("gift_limit", 4, c260330A2a, null);
        meta_gift_limit = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("game_kind", 6, c260330A2a, null);
        meta_game_kind = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("kind", 1, c260330A2a, null);
        meta_kind = c21247917yk7;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("data", 10, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_data = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("loader", 8, c0a2z, null);
        meta_loader = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk5, c21247917yk8, c21247917yk7, c21247917yk9, c21247917yk6, c21247917yk, c21247917yk3};
        GameExtraInfo__ProtoDecoder$Companion$META$1 gameExtraInfo__ProtoDecoder$Companion$META$1 = new GameExtraInfo__ProtoDecoder$Companion$META$1(c0aot);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GameExtra");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(C0AOU.class, c21247617yh, arrayList, gameExtraInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AOU decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AOT.LIZ(flexDataNode);
    }
}
