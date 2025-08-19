package com.bytedance.android.livesdkapi.depend.model.live.room;

import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C265850ANg;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BackendData__ProtoDecoder implements IProtoDecoder<BackendData> {
    public static final C265850ANg Companion;
    public static final InterfaceC21248117ym<BackendData> META;
    public static final InterfaceC21252217zR meta_biz_resp;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265850ANg c265850ANg = new C265850ANg();
        Companion = c265850ANg;
        C21247917yk c21247917yk = new C21247917yk("biz_resp", 2, new C1607300ror(C260390A2g.LIZJ, new C21247617yh("webcast.api.room.BizResp")), AFLambdaS301S0000000_5.get$arr$(3160));
        meta_biz_resp = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        BackendData__ProtoDecoder$Companion$META$1 backendData__ProtoDecoder$Companion$META$1 = new BackendData__ProtoDecoder$Companion$META$1(c265850ANg);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.EnterRoomBackendResponse.BackendData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(BackendData.class, c21247617yh, arrayList, backendData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public BackendData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265850ANg.LIZ(flexDataNode);
    }
}
