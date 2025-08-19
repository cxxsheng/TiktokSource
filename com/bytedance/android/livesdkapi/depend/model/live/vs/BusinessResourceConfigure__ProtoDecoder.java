package com.bytedance.android.livesdkapi.depend.model.live.vs;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C262700ABd;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BusinessResourceConfigure__ProtoDecoder implements IProtoDecoder<BusinessResourceConfigure> {
    public static final C262700ABd Companion;
    public static final InterfaceC21248117ym<BusinessResourceConfigure> META;
    public static final InterfaceC21252217zR meta_BarrageConf;
    public static final InterfaceC21252217zR meta_ResourceID;
    public static final InterfaceC21252217zR meta_ScreenBarConf;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262700ABd c262700ABd = new C262700ABd();
        Companion = c262700ABd;
        C21247917yk c21247917yk = new C21247917yk("ResourceID", 1, C0A2Z.LIZJ, null);
        meta_ResourceID = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("BarrageConf", 2, new C21247617yh("webcast.data.BarrageConfigure"), AFLambdaS301S0000000_5.get$arr$(3171));
        meta_BarrageConf = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("ScreenBarConf", 3, new C21247617yh("webcast.data.ScreenBarConfigure"), AFLambdaS301S0000000_5.get$arr$(3172));
        meta_ScreenBarConf = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        BusinessResourceConfigure__ProtoDecoder$Companion$META$1 businessResourceConfigure__ProtoDecoder$Companion$META$1 = new BusinessResourceConfigure__ProtoDecoder$Companion$META$1(c262700ABd);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ResourceConfigure");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(BusinessResourceConfigure.class, c21247617yh, arrayList, businessResourceConfigure__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public BusinessResourceConfigure decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262700ABd.LIZ(flexDataNode);
    }
}
