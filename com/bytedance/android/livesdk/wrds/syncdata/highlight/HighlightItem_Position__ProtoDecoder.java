package com.bytedance.android.livesdk.wrds.syncdata.highlight;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2453109cc;
import X.C2453209cd;
import X.C260370A2e;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class HighlightItem_Position__ProtoDecoder implements IProtoDecoder<C2453209cd> {
    public static final C2453109cc Companion;
    public static final InterfaceC21248117ym<C2453209cd> META;
    public static final InterfaceC21252217zR meta_position_x;
    public static final InterfaceC21252217zR meta_position_y;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2453109cc c2453109cc = new C2453109cc();
        Companion = c2453109cc;
        C260370A2e c260370A2e = C260370A2e.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("position_x", 1, c260370A2e, null);
        meta_position_x = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("position_y", 2, c260370A2e, null);
        meta_position_y = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        HighlightItem_Position__ProtoDecoder$Companion$META$1 highlightItem_Position__ProtoDecoder$Companion$META$1 = new HighlightItem_Position__ProtoDecoder$Companion$META$1(c2453109cc);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.Position");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C2453209cd.class, c21247617yh, arrayList, highlightItem_Position__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2453209cd decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2453109cc.LIZ(flexDataNode);
    }
}
