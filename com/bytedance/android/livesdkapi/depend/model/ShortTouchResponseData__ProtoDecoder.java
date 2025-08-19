package com.bytedance.android.livesdkapi.depend.model;

import X.C0AKF;
import X.C0AKG;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.base.model.ShortTouchArea__ProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ShortTouchResponseData__ProtoDecoder implements IProtoDecoder<C0AKG> {
    public static final C0AKF Companion;
    public static final InterfaceC21248117ym<C0AKG> META;
    public static final InterfaceC21252217zR meta_short_touch_area;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_short_touch_area$_anonymous_() {
        ShortTouchArea__ProtoDecoder.Companion.getClass();
        return ShortTouchArea__ProtoDecoder.META;
    }

    static {
        C0AKF c0akf = new C0AKF();
        Companion = c0akf;
        C21247917yk c21247917yk = new C21247917yk("short_touch_area", 1, new C1607280rop(new C21247617yh("webcast.data.ShortTouchArea")), new AObjectS15S0000000_5(352));
        meta_short_touch_area = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        ShortTouchResponseData__ProtoDecoder$Companion$META$1 shortTouchResponseData__ProtoDecoder$Companion$META$1 = new ShortTouchResponseData__ProtoDecoder$Companion$META$1(c0akf);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.ShortTouchResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C0AKG.class, c21247617yh, arrayList, shortTouchResponseData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AKG decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AKF.LIZ(flexDataNode);
    }
}
