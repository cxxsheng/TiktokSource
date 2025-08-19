package com.bytedance.android.livesdk.message.model.ag;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2439009aL;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class StatsParam__ProtoDecoder implements IProtoDecoder<StatsParam> {
    public static final C2439009aL Companion;
    public static final InterfaceC21248117ym<StatsParam> META;
    public static final InterfaceC21252217zR meta_ep_id;
    public static final InterfaceC21252217zR meta_r_id;
    public static final InterfaceC21252217zR meta_sec_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2439009aL c2439009aL = new C2439009aL();
        Companion = c2439009aL;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("ep_id", 1, c0a2z, null);
        meta_ep_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("sec_id", 2, c0a2z, null);
        meta_sec_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("r_id", 3, c0a2z, null);
        meta_r_id = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        StatsParam__ProtoDecoder$Companion$META$1 statsParam__ProtoDecoder$Companion$META$1 = new StatsParam__ProtoDecoder$Companion$META$1(c2439009aL);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.StatsParam");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(StatsParam.class, c21247617yh, arrayList, statsParam__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public StatsParam decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2439009aL.LIZ(flexDataNode);
    }
}
