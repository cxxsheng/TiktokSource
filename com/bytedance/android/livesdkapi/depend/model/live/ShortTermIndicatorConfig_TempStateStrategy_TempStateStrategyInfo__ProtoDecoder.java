package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C265200AKt;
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
public final class ShortTermIndicatorConfig_TempStateStrategy_TempStateStrategyInfo__ProtoDecoder implements IProtoDecoder<ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo> {
    public static final C265200AKt Companion;
    public static final InterfaceC21248117ym<ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo> META;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_strategy_method;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_type$_anonymous_() {
        ShortTermIndicatorConfig_TempStateType__ProtoDecoder.Companion.getClass();
        return ShortTermIndicatorConfig_TempStateType__ProtoDecoder.META;
    }

    static {
        C265200AKt c265200AKt = new C265200AKt();
        Companion = c265200AKt;
        C21247917yk c21247917yk = new C21247917yk("duration", 2, C260330A2a.LIZJ, null);
        meta_duration = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("strategy_method", 3, C260390A2g.LIZJ, null);
        meta_strategy_method = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("type", 1, new C21247617yh("webcast.data.RoomShortTouchAreaConfig.TempStateType"), new AObjectS15S0000000_5(422));
        meta_type = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        ShortTermIndicatorConfig_TempStateStrategy_TempStateStrategyInfo__ProtoDecoder$Companion$META$1 shortTermIndicatorConfig_TempStateStrategy_TempStateStrategyInfo__ProtoDecoder$Companion$META$1 = new ShortTermIndicatorConfig_TempStateStrategy_TempStateStrategyInfo__ProtoDecoder$Companion$META$1(c265200AKt);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomShortTouchAreaConfig.TempStateStrategy.TempStateStrategyInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo.class, c21247617yh, arrayList, shortTermIndicatorConfig_TempStateStrategy_TempStateStrategyInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265200AKt.LIZ(flexDataNode);
    }
}
