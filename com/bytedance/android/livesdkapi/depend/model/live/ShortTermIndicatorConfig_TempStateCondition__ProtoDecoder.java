package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C265180AKr;
import X.C265190AKs;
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
public final class ShortTermIndicatorConfig_TempStateCondition__ProtoDecoder implements IProtoDecoder<C265190AKs> {
    public static final C265180AKr Companion;
    public static final InterfaceC21248117ym<C265190AKs> META;
    public static final InterfaceC21252217zR meta_minimum_gap;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_type$_anonymous_() {
        ShortTermIndicatorConfig_TempStateType__ProtoDecoder.Companion.getClass();
        return ShortTermIndicatorConfig_TempStateType__ProtoDecoder.META;
    }

    static {
        C265180AKr c265180AKr = new C265180AKr();
        Companion = c265180AKr;
        C21247917yk c21247917yk = new C21247917yk("type", 1, new C21247617yh("webcast.data.RoomShortTouchAreaConfig.TempStateType"), new AObjectS15S0000000_5(420));
        meta_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("minimum_gap", 2, C260330A2a.LIZJ, null);
        meta_minimum_gap = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        ShortTermIndicatorConfig_TempStateCondition__ProtoDecoder$Companion$META$1 shortTermIndicatorConfig_TempStateCondition__ProtoDecoder$Companion$META$1 = new ShortTermIndicatorConfig_TempStateCondition__ProtoDecoder$Companion$META$1(c265180AKr);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomShortTouchAreaConfig.TempStateCondition");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C265190AKs.class, c21247617yh, arrayList, shortTermIndicatorConfig_TempStateCondition__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C265190AKs decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265180AKr.LIZ(flexDataNode);
    }
}
