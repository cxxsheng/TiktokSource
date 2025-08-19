package com.bytedance.android.livesdkapi.message;

import X.C0A2Z;
import X.C0APD;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class HoverInfo__ProtoDecoder implements IProtoDecoder<HoverInfo> {
    public static final C0APD Companion;
    public static final InterfaceC21248117ym<HoverInfo> META;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_duration_involve_display_time;
    public static final InterfaceC21252217zR meta_duration_threshold;
    public static final InterfaceC21252217zR meta_is_hover;
    public static final InterfaceC21252217zR meta_priority;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0APD c0apd = new C0APD();
        Companion = c0apd;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("duration_threshold", 5, c0a2z, null);
        meta_duration_threshold = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("is_hover", 1, C260360A2d.LIZJ, null);
        meta_is_hover = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("duration", 3, c0a2z, null);
        meta_duration = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("priority", 2, c0a2z, null);
        meta_priority = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("duration_involve_display_time", 4, c0a2z, null);
        meta_duration_involve_display_time = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2, c21247917yk5, c21247917yk4};
        HoverInfo__ProtoDecoder$Companion$META$1 hoverInfo__ProtoDecoder$Companion$META$1 = new HoverInfo__ProtoDecoder$Companion$META$1(c0apd);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.HoverInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(HoverInfo.class, c21247617yh, arrayList, hoverInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public HoverInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0APD.LIZ(flexDataNode);
    }
}
