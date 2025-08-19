package com.bytedance.android.livesdkapi.depend.message;

import X.C1871207El;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C265310ALe;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiveStreamControlMessage__ProtoDecoder implements IProtoDecoder<C1871207El> {
    public static final C265310ALe Companion;
    public static final InterfaceC21248117ym<C1871207El> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_control_params;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265310ALe c265310ALe = new C265310ALe();
        Companion = c265310ALe;
        C21247917yk c21247917yk = new C21247917yk("control_params", 2, C260390A2g.LIZJ, null);
        meta_control_params = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2423));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        LiveStreamControlMessage__ProtoDecoder$Companion$META$1 liveStreamControlMessage__ProtoDecoder$Companion$META$1 = new LiveStreamControlMessage__ProtoDecoder$Companion$META$1(c265310ALe);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LiveStreamControlMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1871207El.class, c21247617yh, arrayList, liveStreamControlMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1871207El decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265310ALe.LIZ(flexDataNode);
    }
}
