package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AKN;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiveNearbyTVInfo__ProtoDecoder implements IProtoDecoder<LiveNearbyTVInfo> {
    public static final C0AKN Companion;
    public static final InterfaceC21248117ym<LiveNearbyTVInfo> META;
    public static final InterfaceC21252217zR meta_is_idle;
    public static final InterfaceC21252217zR meta_state_desc;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AKN c0akn = new C0AKN();
        Companion = c0akn;
        C21247917yk c21247917yk = new C21247917yk("state_desc", 2, C260390A2g.LIZJ, null);
        meta_state_desc = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("is_idle", 1, C260360A2d.LIZJ, null);
        meta_is_idle = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        LiveNearbyTVInfo__ProtoDecoder$Companion$META$1 liveNearbyTVInfo__ProtoDecoder$Companion$META$1 = new LiveNearbyTVInfo__ProtoDecoder$Companion$META$1(c0akn);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TVStation");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LiveNearbyTVInfo.class, c21247617yh, arrayList, arrayList2, liveNearbyTVInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LiveNearbyTVInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AKN.LIZ(flexDataNode);
    }
}
