package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C259930A0m;
import X.C259940A0n;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CrossLinkGuideBubbleContent__ProtoDecoder implements IProtoDecoder<C259940A0n> {
    public static final C259930A0m Companion;
    public static final InterfaceC21248117ym<C259940A0n> META;
    public static final InterfaceC21252217zR meta_schema;
    public static final InterfaceC21252217zR meta_text;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_text$_anonymous_() {
        return C21247217yd.LIZJ(IText.class);
    }

    static {
        C259930A0m c259930A0m = new C259930A0m();
        Companion = c259930A0m;
        C21247917yk c21247917yk = new C21247917yk("text", 1, new C21247617yh("webcast.data.Text"), new AObjectS15S0000000_5(313));
        meta_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("schema", 2, C260390A2g.LIZJ, null);
        meta_schema = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        CrossLinkGuideBubbleContent__ProtoDecoder$Companion$META$1 crossLinkGuideBubbleContent__ProtoDecoder$Companion$META$1 = new CrossLinkGuideBubbleContent__ProtoDecoder$Companion$META$1(c259930A0m);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CrossLinkGuideBubbleContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C259940A0n.class, c21247617yh, arrayList, crossLinkGuideBubbleContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C259940A0n decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C259930A0m.LIZ(flexDataNode);
    }
}
