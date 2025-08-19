package com.bytedance.android.livesdkapi.message;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C266000ANv;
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
public final class TextPiece__ProtoDecoder implements IProtoDecoder<TextPiece> {
    public static final C266000ANv Companion;
    public static final InterfaceC21248117ym<TextPiece> META;
    public static final InterfaceC21252217zR meta_format;
    public static final InterfaceC21252217zR meta_gift_value;
    public static final InterfaceC21252217zR meta_heart_value;
    public static final InterfaceC21252217zR meta_image_value;
    public static final InterfaceC21252217zR meta_pattern_ref_value;
    public static final InterfaceC21252217zR meta_schema_key;
    public static final InterfaceC21252217zR meta_string_value;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_user_value;
    public static final InterfaceC21252217zR meta_value_ref;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_format$_anonymous_$4() {
        TextFormat__ProtoDecoder.Companion.getClass();
        return TextFormat__ProtoDecoder.META;
    }

    public static final Type meta_gift_value$_anonymous_() {
        TextPieceGift__ProtoDecoder.Companion.getClass();
        return TextPieceGift__ProtoDecoder.META;
    }

    public static final Type meta_heart_value$_anonymous_$2() {
        TextPieceHeart__ProtoDecoder.Companion.getClass();
        return TextPieceHeart__ProtoDecoder.META;
    }

    public static final Type meta_image_value$_anonymous_$0() {
        TextPieceImage__ProtoDecoder.Companion.getClass();
        return TextPieceImage__ProtoDecoder.META;
    }

    public static final Type meta_pattern_ref_value$_anonymous_$1() {
        TextPiecePatternRef__ProtoDecoder.Companion.getClass();
        return TextPiecePatternRef__ProtoDecoder.META;
    }

    public static final Type meta_user_value$_anonymous_$3() {
        TextPieceUser__ProtoDecoder.Companion.getClass();
        return TextPieceUser__ProtoDecoder.META;
    }

    static {
        C266000ANv c266000ANv = new C266000ANv();
        Companion = c266000ANv;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("string_value", 11, c260390A2g, null);
        meta_string_value = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("gift_value", 22, new C21247617yh("webcast.data.TextPieceGift"), new AObjectS15S0000000_5(441));
        meta_gift_value = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("image_value", 25, new C21247617yh("webcast.data.TextPieceImage"), new AObjectS15S0000000_5(442));
        meta_image_value = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("value_ref", 3, c260390A2g, null);
        meta_value_ref = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("type", 1, C260330A2a.LIZJ, null);
        meta_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("pattern_ref_value", 24, new C21247617yh("webcast.data.TextPiecePatternRef"), new AObjectS15S0000000_5(443));
        meta_pattern_ref_value = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("heart_value", 23, new C21247617yh("webcast.data.TextPieceHeart"), new AObjectS15S0000000_5(444));
        meta_heart_value = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("user_value", 21, new C21247617yh("webcast.data.TextPieceUser"), new AObjectS15S0000000_5(445));
        meta_user_value = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("format", 2, new C21247617yh("webcast.data.TextFormat"), new AObjectS15S0000000_5(446));
        meta_format = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("schema_key", 100, c260390A2g, null);
        meta_schema_key = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk4, c21247917yk9, c21247917yk8, c21247917yk10, c21247917yk3, c21247917yk7, c21247917yk5, c21247917yk6};
        TextPiece__ProtoDecoder$Companion$META$1 textPiece__ProtoDecoder$Companion$META$1 = new TextPiece__ProtoDecoder$Companion$META$1(c266000ANv);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TextPiece");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247817yj(TextPiece.class, c21247617yh, arrayList, arrayList2, textPiece__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TextPiece decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266000ANv.LIZ(flexDataNode);
    }
}
