package com.bytedance.android.livesdkapi.message;

import X.C0AJZ;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TextPieceHeart__ProtoDecoder implements IProtoDecoder<TextPieceHeart> {
    public static final C0AJZ Companion;
    public static final InterfaceC21248117ym<TextPieceHeart> META;
    public static final InterfaceC21252217zR meta_color;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0AJZ c0ajz = new C0AJZ();
        Companion = c0ajz;
        C21247917yk c21247917yk = new C21247917yk("color", 1, C260390A2g.LIZJ, null);
        meta_color = c21247917yk;
        TextPieceHeart__ProtoDecoder$Companion$META$1 textPieceHeart__ProtoDecoder$Companion$META$1 = new TextPieceHeart__ProtoDecoder$Companion$META$1(c0ajz);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TextPieceHeart");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(TextPieceHeart.class, c21247617yh, arrayList, arrayList2, textPieceHeart__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TextPieceHeart decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AJZ.LIZ(flexDataNode);
    }
}
