package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C262440AAd;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PriceInfo__ProtoDecoder implements IProtoDecoder<PriceInfo> {
    public static final C262440AAd Companion;
    public static final InterfaceC21248117ym<PriceInfo> META;
    public static final InterfaceC21252217zR meta_priceList;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262440AAd c262440AAd = new C262440AAd();
        Companion = c262440AAd;
        C21247917yk c21247917yk = new C21247917yk("priceList", 1, new C1607280rop(new C21247617yh("webcast.data.StandardMoney")), AFLambdaS301S0000000_5.get$arr$(2953));
        meta_priceList = c21247917yk;
        PriceInfo__ProtoDecoder$Companion$META$1 priceInfo__ProtoDecoder$Companion$META$1 = new PriceInfo__ProtoDecoder$Companion$META$1(c262440AAd);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PriceInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(PriceInfo.class, c21247617yh, arrayList, arrayList2, priceInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PriceInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262440AAd.LIZ(flexDataNode);
    }
}
