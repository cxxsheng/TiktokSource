package com.bytedance.android.livesdk.message.model;

import X.C0AQL;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TextEffect__ProtoDecoder implements IProtoDecoder<TextEffect> {
    public static final C0AQL Companion;
    public static final InterfaceC21248117ym<TextEffect> META;
    public static final InterfaceC21252217zR meta_landscape;
    public static final InterfaceC21252217zR meta_portrait;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AQL c0aql = new C0AQL();
        Companion = c0aql;
        C21247917yk c21247917yk = new C21247917yk("portrait", 1, new C21247617yh("webcast.im.GiftMessage.TextEffect.Detail"), AFLambdaS301S0000000_5.get$arr$(2234));
        meta_portrait = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("landscape", 2, new C21247617yh("webcast.im.GiftMessage.TextEffect.Detail"), AFLambdaS301S0000000_5.get$arr$(2233));
        meta_landscape = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        TextEffect__ProtoDecoder$Companion$META$1 textEffect__ProtoDecoder$Companion$META$1 = new TextEffect__ProtoDecoder$Companion$META$1(c0aql);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GiftMessage.TextEffect");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(TextEffect.class, c21247617yh, arrayList, arrayList2, textEffect__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TextEffect decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AQL.LIZ(flexDataNode);
    }
}
