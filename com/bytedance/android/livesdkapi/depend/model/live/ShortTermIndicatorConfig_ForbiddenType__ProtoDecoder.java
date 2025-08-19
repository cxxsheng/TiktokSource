package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C265140AKn;
import X.C265150AKo;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ShortTermIndicatorConfig_ForbiddenType__ProtoDecoder implements IProtoDecoder<C265150AKo> {
    public static final C265140AKn Companion;
    public static final InterfaceC21248117ym<C265150AKo> META;
    public static final InterfaceC21252217zR meta_reason;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C265140AKn c265140AKn = new C265140AKn();
        Companion = c265140AKn;
        C21247917yk c21247917yk = new C21247917yk(MiPushCommandMessage.KEY_REASON, 2, C260390A2g.LIZJ, null);
        meta_reason = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("type", 1, C260330A2a.LIZJ, null);
        meta_type = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        ShortTermIndicatorConfig_ForbiddenType__ProtoDecoder$Companion$META$1 shortTermIndicatorConfig_ForbiddenType__ProtoDecoder$Companion$META$1 = new ShortTermIndicatorConfig_ForbiddenType__ProtoDecoder$Companion$META$1(c265140AKn);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomShortTouchAreaConfig.ForbiddenType");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C265150AKo.class, c21247617yh, arrayList, shortTermIndicatorConfig_ForbiddenType__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C265150AKo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265140AKn.LIZ(flexDataNode);
    }
}
