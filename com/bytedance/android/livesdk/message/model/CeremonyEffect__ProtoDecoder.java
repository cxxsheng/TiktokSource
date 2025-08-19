package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2493409j7;
import X.C2493509j8;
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
public final class CeremonyEffect__ProtoDecoder implements IProtoDecoder<C2493509j8> {
    public static final C2493409j7 Companion;
    public static final InterfaceC21248117ym<C2493509j8> META;
    public static final InterfaceC21252217zR meta_avatar_icon;
    public static final InterfaceC21252217zR meta_background_color;
    public static final InterfaceC21252217zR meta_icon;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2493409j7 c2493409j7 = new C2493409j7();
        Companion = c2493409j7;
        C21247917yk c21247917yk = new C21247917yk("icon", 1, new C21247617yh("webcast.im.FlexImageStruct"), AFLambdaS301S0000000_5.get$arr$(1365));
        meta_icon = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("avatar_icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1364));
        meta_avatar_icon = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("background_color", 3, C260390A2g.LIZJ, null);
        meta_background_color = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        CeremonyEffect__ProtoDecoder$Companion$META$1 ceremonyEffect__ProtoDecoder$Companion$META$1 = new CeremonyEffect__ProtoDecoder$Companion$META$1(c2493409j7);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ScreenChatMessage.Effect");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2493509j8.class, c21247617yh, arrayList, ceremonyEffect__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2493509j8 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2493409j7.LIZ(flexDataNode);
    }
}
