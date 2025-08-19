package com.bytedance.android.livesdkapi.depend.model.live.im;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C264020AGf;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ConsultInfo__ProtoDecoder implements IProtoDecoder<ConsultInfo> {
    public static final C264020AGf Companion;
    public static final InterfaceC21248117ym<ConsultInfo> META;
    public static final InterfaceC21252217zR meta_biz_info;
    public static final InterfaceC21252217zR meta_consult_role;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C264020AGf c264020AGf = new C264020AGf();
        Companion = c264020AGf;
        C21247917yk c21247917yk = new C21247917yk("consult_role", 2, C260330A2a.LIZJ, null);
        meta_consult_role = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("biz_info", 1, C260390A2g.LIZJ, null);
        meta_biz_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        ConsultInfo__ProtoDecoder$Companion$META$1 consultInfo__ProtoDecoder$Companion$META$1 = new ConsultInfo__ProtoDecoder$Companion$META$1(c264020AGf);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.IndustryServiceInfo.ConsultInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ConsultInfo.class, c21247617yh, arrayList, consultInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ConsultInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264020AGf.LIZ(flexDataNode);
    }
}
