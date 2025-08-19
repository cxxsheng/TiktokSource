package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C265230AKw;
import X.C265240AKx;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ShortTermIndicatorConfig_Element__ProtoDecoder implements IProtoDecoder<C265240AKx> {
    public static final C265230AKw Companion;
    public static final InterfaceC21248117ym<C265240AKx> META;
    public static final InterfaceC21252217zR meta_priority;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C265230AKw c265230AKw = new C265230AKw();
        Companion = c265230AKw;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("priority", 2, c260330A2a, null);
        meta_priority = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("type", 1, c260330A2a, null);
        meta_type = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        ShortTermIndicatorConfig_Element__ProtoDecoder$Companion$META$1 shortTermIndicatorConfig_Element__ProtoDecoder$Companion$META$1 = new ShortTermIndicatorConfig_Element__ProtoDecoder$Companion$META$1(c265230AKw);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomShortTouchAreaConfig.Element");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C265240AKx.class, c21247617yh, arrayList, shortTermIndicatorConfig_Element__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C265240AKx decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265230AKw.LIZ(flexDataNode);
    }
}
