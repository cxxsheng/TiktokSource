package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A1G;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LowPcuGuideData__ProtoDecoder implements IProtoDecoder<LowPcuGuideData> {
    public static final C0A1G Companion;
    public static final InterfaceC21248117ym<LowPcuGuideData> META;
    public static final InterfaceC21252217zR meta_delay_time;
    public static final InterfaceC21252217zR meta_enable_backup;
    public static final InterfaceC21252217zR meta_guide_text;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0A1G c0a1g = new C0A1G();
        Companion = c0a1g;
        C21247917yk c21247917yk = new C21247917yk("guide_text", 1, C260390A2g.LIZJ, null);
        meta_guide_text = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("status", 2, c0a2z, null);
        meta_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("enable_backup", 3, C260360A2d.LIZJ, null);
        meta_enable_backup = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("delay_time", 4, c0a2z, null);
        meta_delay_time = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3, c21247917yk4};
        LowPcuGuideData__ProtoDecoder$Companion$META$1 lowPcuGuideData__ProtoDecoder$Companion$META$1 = new LowPcuGuideData__ProtoDecoder$Companion$META$1(c0a1g);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LowPcuGuideData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(LowPcuGuideData.class, c21247617yh, arrayList, lowPcuGuideData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LowPcuGuideData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A1G.LIZ(flexDataNode);
    }
}
