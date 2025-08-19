package com.bytedance.android.livesdkapi.depend.model.live.room.dsl;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C265020AKb;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.livesdkapi.depend.model.live.LiveDSLModel;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BackendDslInfo__ProtoDecoder implements IProtoDecoder<BackendDslInfo> {
    public static final C265020AKb Companion;
    public static final InterfaceC21248117ym<BackendDslInfo> META;
    public static final InterfaceC21252217zR meta_dsl_info;
    public static final InterfaceC21252217zR meta_loc_info;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_dsl_info$_anonymous_() {
        LiveDSLModel.Companion.getClass();
        return LiveDSLModel.META;
    }

    static {
        C265020AKb c265020AKb = new C265020AKb();
        Companion = c265020AKb;
        C21247917yk c21247917yk = new C21247917yk("dsl_info", 1, new C21247617yh("webcast.data.DSLDetail"), new AObjectS15S0000000_5(1047));
        meta_dsl_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("loc_info", 2, C260390A2g.LIZJ, null);
        meta_loc_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        BackendDslInfo__ProtoDecoder$Companion$META$1 backendDslInfo__ProtoDecoder$Companion$META$1 = new BackendDslInfo__ProtoDecoder$Companion$META$1(c265020AKb);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.BackendDslInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(BackendDslInfo.class, c21247617yh, arrayList, backendDslInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public BackendDslInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265020AKb.LIZ(flexDataNode);
    }
}
