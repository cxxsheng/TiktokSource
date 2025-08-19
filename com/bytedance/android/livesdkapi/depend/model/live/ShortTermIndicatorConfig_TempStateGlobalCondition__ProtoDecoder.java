package com.bytedance.android.livesdkapi.depend.model.live;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C265250AKy;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ShortTermIndicatorConfig_TempStateGlobalCondition__ProtoDecoder implements IProtoDecoder<ShortTermIndicatorConfig.TempStateGlobalCondition> {
    public static final C265250AKy Companion;
    public static final InterfaceC21248117ym<ShortTermIndicatorConfig.TempStateGlobalCondition> META;
    public static final InterfaceC21252217zR meta_allow_count;
    public static final InterfaceC21252217zR meta_duration_gap;
    public static final InterfaceC21252217zR meta_ignore_strategy_types;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C265250AKy c265250AKy = new C265250AKy();
        Companion = c265250AKy;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("duration_gap", 1, c260330A2a, null);
        meta_duration_gap = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("ignore_strategy_types", 3, new C1607280rop(c260330A2a), null);
        meta_ignore_strategy_types = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("allow_count", 2, c260330A2a, null);
        meta_allow_count = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        ShortTermIndicatorConfig_TempStateGlobalCondition__ProtoDecoder$Companion$META$1 shortTermIndicatorConfig_TempStateGlobalCondition__ProtoDecoder$Companion$META$1 = new ShortTermIndicatorConfig_TempStateGlobalCondition__ProtoDecoder$Companion$META$1(c265250AKy);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomShortTouchAreaConfig.TempStateGlobalCondition");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ShortTermIndicatorConfig.TempStateGlobalCondition.class, c21247617yh, arrayList, shortTermIndicatorConfig_TempStateGlobalCondition__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ShortTermIndicatorConfig.TempStateGlobalCondition decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265250AKy.LIZ(flexDataNode);
    }
}
