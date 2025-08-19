package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C264310AHi;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class StreamUrlExtra_SrConfig__ProtoDecoder implements IProtoDecoder<StreamUrlExtra.SrConfig> {
    public static final C264310AHi Companion;
    public static final InterfaceC21248117ym<StreamUrlExtra.SrConfig> META;
    public static final InterfaceC21252217zR meta_antialiasing;
    public static final InterfaceC21252217zR meta_enable;
    public static final InterfaceC21252217zR meta_strength;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C264310AHi c264310AHi = new C264310AHi();
        Companion = c264310AHi;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("antialiasing", 3, c260360A2d, null);
        meta_antialiasing = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("strength", 2, C0A2Z.LIZJ, null);
        meta_strength = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("enable", 1, c260360A2d, null);
        meta_enable = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        StreamUrlExtra_SrConfig__ProtoDecoder$Companion$META$1 streamUrlExtra_SrConfig__ProtoDecoder$Companion$META$1 = new StreamUrlExtra_SrConfig__ProtoDecoder$Companion$META$1(c264310AHi);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StreamUrl.StreamUrlExtra.SuperResolution");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(StreamUrlExtra.SrConfig.class, c21247617yh, arrayList, arrayList2, streamUrlExtra_SrConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public StreamUrlExtra.SrConfig decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264310AHi.LIZ(flexDataNode);
    }
}
