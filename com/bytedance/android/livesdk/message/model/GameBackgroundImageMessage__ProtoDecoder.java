package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2475509gE;
import X.C2475609gF;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GameBackgroundImageMessage__ProtoDecoder implements IProtoDecoder<C2475609gF> {
    public static final C2475509gE Companion;
    public static final InterfaceC21248117ym<C2475609gF> META;
    public static final InterfaceC21252217zR meta_change_ms;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_image;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2475509gE c2475509gE = new C2475509gE();
        Companion = c2475509gE;
        C21247917yk c21247917yk = new C21247917yk("image", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1480));
        meta_image = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("change_ms", 3, C0A2Z.LIZJ, null);
        meta_change_ms = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1479));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        GameBackgroundImageMessage__ProtoDecoder$Companion$META$1 gameBackgroundImageMessage__ProtoDecoder$Companion$META$1 = new GameBackgroundImageMessage__ProtoDecoder$Companion$META$1(c2475509gE);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GameBackgroundImageMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2475609gF.class, c21247617yh, arrayList, gameBackgroundImageMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2475609gF decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2475509gE.LIZ(flexDataNode);
    }
}
