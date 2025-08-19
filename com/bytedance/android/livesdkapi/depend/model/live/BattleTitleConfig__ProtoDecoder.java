package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AN8;
import X.C0AN9;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BattleTitleConfig__ProtoDecoder implements IProtoDecoder<C0AN9> {
    public static final C0AN8 Companion;
    public static final InterfaceC21248117ym<C0AN9> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_hotsoon_scheme;
    public static final InterfaceC21252217zR meta_new_icon;
    public static final InterfaceC21252217zR meta_scheme;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AN8 c0an8 = new C0AN8();
        Companion = c0an8;
        C21247917yk c21247917yk = new C21247917yk("new_icon", 7, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2522));
        meta_new_icon = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, c260390A2g, null);
        meta_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("scheme", 3, c260390A2g, null);
        meta_scheme = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("hotsoon_scheme", 4, c260390A2g, null);
        meta_hotsoon_scheme = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk, c21247917yk2};
        BattleTitleConfig__ProtoDecoder$Companion$META$1 battleTitleConfig__ProtoDecoder$Companion$META$1 = new BattleTitleConfig__ProtoDecoder$Companion$META$1(c0an8);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleTitleConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C0AN9.class, c21247617yh, arrayList, battleTitleConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AN9 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AN8.LIZ(flexDataNode);
    }
}
