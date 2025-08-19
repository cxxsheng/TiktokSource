package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AGL;
import X.C0AGM;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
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
public final class InteractOpenExtra__ProtoDecoder implements IProtoDecoder<C0AGM> {
    public static final C0AGL Companion;
    public static final InterfaceC21248117ym<C0AGM> META;
    public static final InterfaceC21252217zR meta_debug_info;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AGL c0agl = new C0AGL();
        Companion = c0agl;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("debug_info", 1, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_debug_info = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        InteractOpenExtra__ProtoDecoder$Companion$META$1 interactOpenExtra__ProtoDecoder$Companion$META$1 = new InteractOpenExtra__ProtoDecoder$Companion$META$1(c0agl);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.InteractOpenExtra");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C0AGM.class, c21247617yh, arrayList, interactOpenExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AGM decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AGL.LIZ(flexDataNode);
    }
}
