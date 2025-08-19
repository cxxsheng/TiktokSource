package com.bytedance.android.livesdkapi.message;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C265970ANs;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PatternRef__ProtoDecoder implements IProtoDecoder<PatternRef> {
    public static final C265970ANs Companion;
    public static final InterfaceC21248117ym<PatternRef> META;
    public static final InterfaceC21252217zR meta_default_pattern;
    public static final InterfaceC21252217zR meta_key;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C265970ANs c265970ANs = new C265970ANs();
        Companion = c265970ANs;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("key", 1, c260390A2g, null);
        meta_key = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("default_pattern", 2, c260390A2g, null);
        meta_default_pattern = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        PatternRef__ProtoDecoder$Companion$META$1 patternRef__ProtoDecoder$Companion$META$1 = new PatternRef__ProtoDecoder$Companion$META$1(c265970ANs);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PatternRef");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(PatternRef.class, c21247617yh, arrayList, arrayList2, patternRef__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PatternRef decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265970ANs.LIZ(flexDataNode);
    }
}
