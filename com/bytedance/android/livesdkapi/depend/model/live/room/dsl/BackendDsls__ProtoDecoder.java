package com.bytedance.android.livesdkapi.depend.model.live.room.dsl;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C265010AKa;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BackendDsls__ProtoDecoder implements IProtoDecoder<BackendDsls> {
    public static final C265010AKa Companion;
    public static final InterfaceC21248117ym<BackendDsls> META;
    public static final InterfaceC21252217zR meta_dsls;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_dsls$_anonymous_() {
        BackendDslInfo__ProtoDecoder.Companion.getClass();
        return BackendDslInfo__ProtoDecoder.META;
    }

    static {
        C265010AKa c265010AKa = new C265010AKa();
        Companion = c265010AKa;
        C21247917yk c21247917yk = new C21247917yk("dsls", 1, new C1607280rop(new C21247617yh("webcast.api.room.BackendDslInfo")), new AObjectS15S0000000_5(1048));
        meta_dsls = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        BackendDsls__ProtoDecoder$Companion$META$1 backendDsls__ProtoDecoder$Companion$META$1 = new BackendDsls__ProtoDecoder$Companion$META$1(c265010AKa);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.BackendDsls");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(BackendDsls.class, c21247617yh, arrayList, backendDsls__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public BackendDsls decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265010AKa.LIZ(flexDataNode);
    }
}
