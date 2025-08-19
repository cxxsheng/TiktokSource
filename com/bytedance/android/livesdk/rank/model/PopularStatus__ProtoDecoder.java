package com.bytedance.android.livesdk.rank.model;

import X.C0A2Z;
import X.C0AL0;
import X.C0AL1;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PopularStatus__ProtoDecoder implements IProtoDecoder<C0AL1> {
    public static final C0AL0 Companion;
    public static final InterfaceC21248117ym<C0AL1> META;
    public static final InterfaceC21252217zR meta_local_status;
    public static final InterfaceC21252217zR meta_options;
    public static final InterfaceC21252217zR meta_prompt;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0AL0 c0al0 = new C0AL0();
        Companion = c0al0;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("local_status", 3, c260330A2a, null);
        meta_local_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("status", 1, c260330A2a, null);
        meta_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("options", 4, new C1607280rop(C0A2Z.LIZJ), null);
        meta_options = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("prompt", 2, C260390A2g.LIZJ, null);
        meta_prompt = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk4, c21247917yk2};
        PopularStatus__ProtoDecoder$Companion$META$1 popularStatus__ProtoDecoder$Companion$META$1 = new PopularStatus__ProtoDecoder$Companion$META$1(c0al0);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.anchor.PopularStatusResponse.PopularStatus");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C0AL1.class, c21247617yh, arrayList, popularStatus__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AL1 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AL0.LIZ(flexDataNode);
    }
}
