package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2471509fa;
import X.C2471609fb;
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
public final class CommonGuideMessage_ComplexContent__ProtoDecoder implements IProtoDecoder<C2471609fb> {
    public static final C2471509fa Companion;
    public static final InterfaceC21248117ym<C2471609fb> META;
    public static final InterfaceC21252217zR meta_font_color;
    public static final InterfaceC21252217zR meta_font_size;
    public static final InterfaceC21252217zR meta_img;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_weight;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2471509fa c2471509fa = new C2471509fa();
        Companion = c2471509fa;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("type", 1, c260390A2g, null);
        meta_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("text", 2, c260390A2g, null);
        meta_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("font_color", 3, c260390A2g, null);
        meta_font_color = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("font_size", 4, c0a2z, null);
        meta_font_size = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("weight", 5, c0a2z, null);
        meta_weight = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("img", 6, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1402));
        meta_img = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk};
        CommonGuideMessage_ComplexContent__ProtoDecoder$Companion$META$1 commonGuideMessage_ComplexContent__ProtoDecoder$Companion$META$1 = new CommonGuideMessage_ComplexContent__ProtoDecoder$Companion$META$1(c2471509fa);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ComplexContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C2471609fb.class, c21247617yh, arrayList, commonGuideMessage_ComplexContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2471609fb decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2471509fa.LIZ(flexDataNode);
    }
}
