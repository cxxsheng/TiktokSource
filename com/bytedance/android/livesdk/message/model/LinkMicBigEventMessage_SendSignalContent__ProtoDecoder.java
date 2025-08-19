package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2593709zI;
import X.C2593809zJ;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicBigEventMessage_SendSignalContent__ProtoDecoder implements IProtoDecoder<C2593809zJ> {
    public static final C2593709zI Companion;
    public static final InterfaceC21248117ym<C2593809zJ> META;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2593709zI c2593709zI = new C2593709zI();
        Companion = c2593709zI;
        C21247917yk c21247917yk = new C21247917yk("type", 1, C260330A2a.LIZJ, null);
        meta_type = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        LinkMicBigEventMessage_SendSignalContent__ProtoDecoder$Companion$META$1 linkMicBigEventMessage_SendSignalContent__ProtoDecoder$Companion$META$1 = new LinkMicBigEventMessage_SendSignalContent__ProtoDecoder$Companion$META$1(c2593709zI);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SendSignalContent");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C2593809zJ.class, c21247617yh, arrayList, linkMicBigEventMessage_SendSignalContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2593809zJ decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2593709zI.LIZ(flexDataNode);
    }
}
