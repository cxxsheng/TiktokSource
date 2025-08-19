package com.bytedance.android.livesdkapi.depend.model.live.im;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C264030AGg;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class IMIndustryServiceInfo__ProtoDecoder implements IProtoDecoder<IMIndustryServiceInfo> {
    public static final C264030AGg Companion;
    public static final InterfaceC21248117ym<IMIndustryServiceInfo> META;
    public static final InterfaceC21252217zR meta_consult_info;
    public static final InterfaceC21252217zR meta_entrance_open;
    public static final InterfaceC21252217zR meta_icon_image;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C264030AGg c264030AGg = new C264030AGg();
        Companion = c264030AGg;
        C21247917yk c21247917yk = new C21247917yk("icon_image", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3016));
        meta_icon_image = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("consult_info", 3, new C21247617yh("webcast.data.IndustryServiceInfo.ConsultInfo"), AFLambdaS301S0000000_5.get$arr$(3015));
        meta_consult_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("entrance_open", 1, C260360A2d.LIZJ, null);
        meta_entrance_open = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        IMIndustryServiceInfo__ProtoDecoder$Companion$META$1 iMIndustryServiceInfo__ProtoDecoder$Companion$META$1 = new IMIndustryServiceInfo__ProtoDecoder$Companion$META$1(c264030AGg);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.IndustryServiceInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(IMIndustryServiceInfo.class, c21247617yh, arrayList, iMIndustryServiceInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public IMIndustryServiceInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264030AGg.LIZ(flexDataNode);
    }
}
