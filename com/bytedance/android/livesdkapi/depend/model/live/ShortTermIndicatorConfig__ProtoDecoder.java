package com.bytedance.android.livesdkapi.depend.model.live;

import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C265220AKv;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ShortTermIndicatorConfig__ProtoDecoder implements IProtoDecoder<ShortTermIndicatorConfig> {
    public static final C265220AKv Companion;
    public static final InterfaceC21248117ym<ShortTermIndicatorConfig> META;
    public static final InterfaceC21252217zR meta_elements;
    public static final InterfaceC21252217zR meta_forbidden_types_map;
    public static final InterfaceC21252217zR meta_strategy_feat_whitelist;
    public static final InterfaceC21252217zR meta_temp_state_condition_map;
    public static final InterfaceC21252217zR meta_temp_state_global_condition;
    public static final InterfaceC21252217zR meta_temp_state_strategy;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_elements$_anonymous_$3() {
        ShortTermIndicatorConfig_Element__ProtoDecoder.Companion.getClass();
        return ShortTermIndicatorConfig_Element__ProtoDecoder.META;
    }

    public static final Type meta_forbidden_types_map$_anonymous_$2() {
        ShortTermIndicatorConfig_ForbiddenType__ProtoDecoder.Companion.getClass();
        return ShortTermIndicatorConfig_ForbiddenType__ProtoDecoder.META;
    }

    public static final Type meta_temp_state_condition_map$_anonymous_$0() {
        ShortTermIndicatorConfig_TempStateCondition__ProtoDecoder.Companion.getClass();
        return ShortTermIndicatorConfig_TempStateCondition__ProtoDecoder.META;
    }

    public static final Type meta_temp_state_global_condition$_anonymous_() {
        ShortTermIndicatorConfig_TempStateGlobalCondition__ProtoDecoder.Companion.getClass();
        return ShortTermIndicatorConfig_TempStateGlobalCondition__ProtoDecoder.META;
    }

    public static final Type meta_temp_state_strategy$_anonymous_$1() {
        ShortTermIndicatorConfig_TempStateStrategy__ProtoDecoder.Companion.getClass();
        return ShortTermIndicatorConfig_TempStateStrategy__ProtoDecoder.META;
    }

    static {
        C265220AKv c265220AKv = new C265220AKv();
        Companion = c265220AKv;
        C21247917yk c21247917yk = new C21247917yk("temp_state_global_condition", 7, new C21247617yh("webcast.data.RoomShortTouchAreaConfig.TempStateGlobalCondition"), new AObjectS15S0000000_5(425));
        meta_temp_state_global_condition = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("strategy_feat_whitelist", 6, new C1607280rop(C260390A2g.LIZJ), null);
        meta_strategy_feat_whitelist = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("temp_state_condition_map", 4, new C1607300ror(c260330A2a, new C21247617yh("webcast.data.RoomShortTouchAreaConfig.TempStateCondition")), new AObjectS15S0000000_5(427));
        meta_temp_state_condition_map = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("temp_state_strategy", 5, new C1607300ror(c260330A2a, new C21247617yh("webcast.data.RoomShortTouchAreaConfig.TempStateStrategy")), new AObjectS15S0000000_5(429));
        meta_temp_state_strategy = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("forbidden_types_map", 3, new C1607300ror(c260330A2a, new C21247617yh("webcast.data.RoomShortTouchAreaConfig.ForbiddenType")), new AObjectS15S0000000_5(354));
        meta_forbidden_types_map = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("elements", 1, new C1607300ror(c260330A2a, new C21247617yh("webcast.data.RoomShortTouchAreaConfig.Element")), new AObjectS15S0000000_5(356));
        meta_elements = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk, c21247917yk3, c21247917yk6, c21247917yk4};
        ShortTermIndicatorConfig__ProtoDecoder$Companion$META$1 shortTermIndicatorConfig__ProtoDecoder$Companion$META$1 = new ShortTermIndicatorConfig__ProtoDecoder$Companion$META$1(c265220AKv);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomShortTouchAreaConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(ShortTermIndicatorConfig.class, c21247617yh, arrayList, shortTermIndicatorConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ShortTermIndicatorConfig decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265220AKv.LIZ(flexDataNode);
    }
}
