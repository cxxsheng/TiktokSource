package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AGO;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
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
public final class LinkerGame__ProtoDecoder implements IProtoDecoder<LinkerGame> {
    public static final C0AGO Companion;
    public static final InterfaceC21248117ym<LinkerGame> META;
    public static final InterfaceC21252217zR meta_game_app_id;
    public static final InterfaceC21252217zR meta_game_extra;
    public static final InterfaceC21252217zR meta_init_param;
    public static final InterfaceC21252217zR meta_link_biz_extra;
    public static final InterfaceC21252217zR meta_open_id;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AGO c0ago = new C0AGO();
        Companion = c0ago;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("open_id", 3, c260390A2g, null);
        meta_open_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("game_app_id", 1, c260390A2g, null);
        meta_game_app_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("init_param", 4, c260390A2g, null);
        meta_init_param = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("link_biz_extra", 6, new C21247617yh("webcast.data.LinkMicBizExtra"), AFLambdaS301S0000000_5.get$arr$(2556));
        meta_link_biz_extra = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("game_extra", 2, c260390A2g, null);
        meta_game_extra = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3, c21247917yk5, c21247917yk4};
        LinkerGame__ProtoDecoder$Companion$META$1 linkerGame__ProtoDecoder$Companion$META$1 = new LinkerGame__ProtoDecoder$Companion$META$1(c0ago);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkGameInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(LinkerGame.class, c21247617yh, arrayList, arrayList2, linkerGame__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerGame decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AGO.LIZ(flexDataNode);
    }
}
