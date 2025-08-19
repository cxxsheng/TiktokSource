package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A7P;
import X.C1607300ror;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ToolbarComponentSkin__ProtoDecoder implements IProtoDecoder<ToolbarComponentSkin> {
    public static final C0A7P Companion;
    public static final InterfaceC21248117ym<ToolbarComponentSkin> META;
    public static final InterfaceC21252217zR meta_general;
    public static final InterfaceC21252217zR meta_landscape;
    public static final InterfaceC21252217zR meta_vertical;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0A7P c0a7p = new C0A7P();
        Companion = c0a7p;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("general", 3, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.ToolbarBizSkin")), AFLambdaS301S0000000_5.get$arr$(2812));
        meta_general = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("vertical", 1, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.ToolbarBizSkin")), AFLambdaS301S0000000_5.get$arr$(2814));
        meta_vertical = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("landscape", 2, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.ToolbarBizSkin")), AFLambdaS301S0000000_5.get$arr$(2813));
        meta_landscape = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        ToolbarComponentSkin__ProtoDecoder$Companion$META$1 toolbarComponentSkin__ProtoDecoder$Companion$META$1 = new ToolbarComponentSkin__ProtoDecoder$Companion$META$1(c0a7p);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ComponentSkin");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(ToolbarComponentSkin.class, c21247617yh, arrayList, arrayList2, toolbarComponentSkin__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ToolbarComponentSkin decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A7P.LIZ(flexDataNode);
    }
}
