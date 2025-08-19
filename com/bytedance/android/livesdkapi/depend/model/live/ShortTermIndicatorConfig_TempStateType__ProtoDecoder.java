package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C265170AKq;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ShortTermIndicatorConfig_TempStateType__ProtoDecoder implements IProtoDecoder<ShortTermIndicatorConfig.TempStateType> {
    public static final C265170AKq Companion;
    public static final InterfaceC21248117ym<ShortTermIndicatorConfig.TempStateType> META;
    public static final InterfaceC21252217zR meta_priority;
    public static final InterfaceC21252217zR meta_strategy_type;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C265170AKq c265170AKq = new C265170AKq();
        Companion = c265170AKq;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("strategy_type", 1, c260330A2a, null);
        meta_strategy_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("priority", 2, c260330A2a, null);
        meta_priority = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        ShortTermIndicatorConfig_TempStateType__ProtoDecoder$Companion$META$1 shortTermIndicatorConfig_TempStateType__ProtoDecoder$Companion$META$1 = new ShortTermIndicatorConfig_TempStateType__ProtoDecoder$Companion$META$1(c265170AKq);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomShortTouchAreaConfig.TempStateType");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ShortTermIndicatorConfig.TempStateType.class, c21247617yh, arrayList, shortTermIndicatorConfig_TempStateType__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ShortTermIndicatorConfig.TempStateType decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265170AKq.LIZ(flexDataNode);
    }
}
