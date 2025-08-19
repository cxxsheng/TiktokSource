package com.bytedance.android.livesdkapi.message;

import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C266020ANx;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.base.model.message.ITextFormat;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class Text__ProtoDecoder implements IProtoDecoder<Text> {
    public static final C266020ANx Companion;
    public static final InterfaceC21248117ym<Text> META;
    public static final InterfaceC21252217zR meta_default_format;
    public static final InterfaceC21252217zR meta_default_pattern;
    public static final InterfaceC21252217zR meta_key;
    public static final InterfaceC21252217zR meta_pieces;
    public static final InterfaceC21252217zR meta_schema_infos;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_default_format$_anonymous_() {
        return C21247217yd.LIZJ(ITextFormat.class);
    }

    public static final Type meta_pieces$_anonymous_$1() {
        TextPiece__ProtoDecoder.Companion.getClass();
        return TextPiece__ProtoDecoder.META;
    }

    static {
        C266020ANx c266020ANx = new C266020ANx();
        Companion = c266020ANx;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("default_pattern", 2, c260390A2g, null);
        meta_default_pattern = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("key", 1, c260390A2g, null);
        meta_key = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("default_format", 3, new C21247617yh("webcast.data.TextFormat"), new AObjectS15S0000000_5(430));
        meta_default_format = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("schema_infos", 20, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.SchemaInfo")), new AObjectS15S0000000_5(431));
        meta_schema_infos = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("pieces", 4, new C1607280rop(new C21247617yh("webcast.data.TextPiece")), new AObjectS15S0000000_5(432));
        meta_pieces = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk4};
        Text__ProtoDecoder$Companion$META$1 text__ProtoDecoder$Companion$META$1 = new Text__ProtoDecoder$Companion$META$1(c266020ANx);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Text");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(Text.class, c21247617yh, arrayList, arrayList2, text__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public Text decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266020ANx.LIZ(flexDataNode);
    }
}
