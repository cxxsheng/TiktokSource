package com.bytedance.android.livesdkapi.depend.model.backtrace;

import X.C0A2Z;
import X.C0AN6;
import X.C0AN7;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorBackRecordData__ProtoDecoder implements IProtoDecoder<C0AN7> {
    public static final C0AN6 Companion;
    public static final InterfaceC21248117ym<C0AN7> META;
    public static final InterfaceC21252217zR meta_approximate_wait_seconds;
    public static final InterfaceC21252217zR meta_execution_id;
    public static final InterfaceC21252217zR meta_wait_timeout_seconds;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AN6 c0an6 = new C0AN6();
        Companion = c0an6;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("approximate_wait_seconds", 1, c0a2z, null);
        meta_approximate_wait_seconds = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("wait_timeout_seconds", 2, c0a2z, null);
        meta_wait_timeout_seconds = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("execution_id", 3, C260390A2g.LIZJ, null);
        meta_execution_id = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AnchorBackRecordData__ProtoDecoder$Companion$META$1 anchorBackRecordData__ProtoDecoder$Companion$META$1 = new AnchorBackRecordData__ProtoDecoder$Companion$META$1(c0an6);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.AnchorBackRecordData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0AN7.class, c21247617yh, arrayList, anchorBackRecordData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AN7 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AN6.LIZ(flexDataNode);
    }
}
