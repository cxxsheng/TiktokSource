package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0AB9;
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
public final class DefinitionInfo__ProtoDecoder implements IProtoDecoder<DefinitionInfo> {
    public static final C0AB9 Companion;
    public static final InterfaceC21248117ym<DefinitionInfo> META;
    public static final InterfaceC21252217zR meta_key;
    public static final InterfaceC21252217zR meta_text;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0AB9 c0ab9 = new C0AB9();
        Companion = c0ab9;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text", 2, c260390A2g, null);
        meta_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("key", 1, c260390A2g, null);
        meta_key = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        DefinitionInfo__ProtoDecoder$Companion$META$1 definitionInfo__ProtoDecoder$Companion$META$1 = new DefinitionInfo__ProtoDecoder$Companion$META$1(c0ab9);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VideoInfo.Size");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(DefinitionInfo.class, c21247617yh, arrayList, arrayList2, definitionInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public DefinitionInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AB9.LIZ(flexDataNode);
    }
}
