package com.bytedance.android.livesdkapi.depend.model.live.vs;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C262840ABr;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BusinessConfigure__ProtoDecoder implements IProtoDecoder<BusinessConfigure> {
    public static final C262840ABr Companion;
    public static final InterfaceC21248117ym<BusinessConfigure> META;
    public static final InterfaceC21252217zR meta_BusType;
    public static final InterfaceC21252217zR meta_BusinessID;
    public static final InterfaceC21252217zR meta_DelType;
    public static final InterfaceC21252217zR meta_DelaySecond;
    public static final InterfaceC21252217zR meta_DisplaySecond;
    public static final InterfaceC21252217zR meta_PreciseTime;
    public static final InterfaceC21252217zR meta_ResConfig;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262840ABr c262840ABr = new C262840ABr();
        Companion = c262840ABr;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("BusinessID", 1, c0a2z, null);
        meta_BusinessID = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("DelType", 7, c0a2z, null);
        meta_DelType = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("PreciseTime", 4, c0a2z, null);
        meta_PreciseTime = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("BusType", 2, c0a2z, null);
        meta_BusType = c21247917yk4;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("DisplaySecond", 5, c260330A2a, null);
        meta_DisplaySecond = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("DelaySecond", 3, c260330A2a, null);
        meta_DelaySecond = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("ResConfig", 6, new C21247617yh("webcast.data.ResourceConfigure"), AFLambdaS301S0000000_5.get$arr$(3170));
        meta_ResConfig = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk4, c21247917yk3, c21247917yk6, c21247917yk5, c21247917yk, c21247917yk2};
        BusinessConfigure__ProtoDecoder$Companion$META$1 businessConfigure__ProtoDecoder$Companion$META$1 = new BusinessConfigure__ProtoDecoder$Companion$META$1(c262840ABr);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BusinessConfigure");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(BusinessConfigure.class, c21247617yh, arrayList, businessConfigure__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public BusinessConfigure decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262840ABr.LIZ(flexDataNode);
    }
}
