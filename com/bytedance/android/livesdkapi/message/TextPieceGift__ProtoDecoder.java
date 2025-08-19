package com.bytedance.android.livesdkapi.message;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C265980ANt;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TextPieceGift__ProtoDecoder implements IProtoDecoder<TextPieceGift> {
    public static final C265980ANt Companion;
    public static final InterfaceC21248117ym<TextPieceGift> META;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_name_ref;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_name_ref$_anonymous_() {
        PatternRef__ProtoDecoder.Companion.getClass();
        return PatternRef__ProtoDecoder.META;
    }

    static {
        C265980ANt c265980ANt = new C265980ANt();
        Companion = c265980ANt;
        C21247917yk c21247917yk = new C21247917yk("gift_id", 1, C0A2Z.LIZJ, null);
        meta_gift_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("name_ref", 2, new C21247617yh("webcast.data.PatternRef"), new AObjectS15S0000000_5(438));
        meta_name_ref = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        TextPieceGift__ProtoDecoder$Companion$META$1 textPieceGift__ProtoDecoder$Companion$META$1 = new TextPieceGift__ProtoDecoder$Companion$META$1(c265980ANt);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TextPieceGift");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(TextPieceGift.class, c21247617yh, arrayList, arrayList2, textPieceGift__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TextPieceGift decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265980ANt.LIZ(flexDataNode);
    }
}
