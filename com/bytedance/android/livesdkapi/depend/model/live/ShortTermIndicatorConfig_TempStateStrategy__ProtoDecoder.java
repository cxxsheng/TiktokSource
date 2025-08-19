package com.bytedance.android.livesdkapi.depend.model.live;

import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C265210AKu;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ShortTermIndicatorConfig_TempStateStrategy__ProtoDecoder implements IProtoDecoder<ShortTermIndicatorConfig.TempStateStrategy> {
    public static final C265210AKu Companion;
    public static final InterfaceC21248117ym<ShortTermIndicatorConfig.TempStateStrategy> META;
    public static final InterfaceC21252217zR meta_short_touch_type;
    public static final InterfaceC21252217zR meta_strategy_map;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_strategy_map$_anonymous_() {
        ShortTermIndicatorConfig_TempStateStrategy_TempStateStrategyInfo__ProtoDecoder.Companion.getClass();
        return ShortTermIndicatorConfig_TempStateStrategy_TempStateStrategyInfo__ProtoDecoder.META;
    }

    static {
        C265210AKu c265210AKu = new C265210AKu();
        Companion = c265210AKu;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("strategy_map", 2, new C1607300ror(c260330A2a, new C21247617yh("webcast.data.RoomShortTouchAreaConfig.TempStateStrategy.TempStateStrategyInfo")), new AObjectS15S0000000_5(423));
        meta_strategy_map = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("short_touch_type", 1, c260330A2a, null);
        meta_short_touch_type = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        ShortTermIndicatorConfig_TempStateStrategy__ProtoDecoder$Companion$META$1 shortTermIndicatorConfig_TempStateStrategy__ProtoDecoder$Companion$META$1 = new ShortTermIndicatorConfig_TempStateStrategy__ProtoDecoder$Companion$META$1(c265210AKu);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomShortTouchAreaConfig.TempStateStrategy");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ShortTermIndicatorConfig.TempStateStrategy.class, c21247617yh, arrayList, shortTermIndicatorConfig_TempStateStrategy__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ShortTermIndicatorConfig.TempStateStrategy decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265210AKu.LIZ(flexDataNode);
    }
}
