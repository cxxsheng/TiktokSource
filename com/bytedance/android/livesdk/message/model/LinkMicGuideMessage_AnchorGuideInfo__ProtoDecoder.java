package com.bytedance.android.livesdk.message.model;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2595409zZ;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicGuideMessage_AnchorGuideInfo__ProtoDecoder implements IProtoDecoder<LinkMicGuideMessage.AnchorGuideInfo> {
    public static final C2595409zZ Companion;
    public static final InterfaceC21248117ym<LinkMicGuideMessage.AnchorGuideInfo> META;
    public static final InterfaceC21252217zR meta_infoList;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2595409zZ c2595409zZ = new C2595409zZ();
        Companion = c2595409zZ;
        C21247917yk c21247917yk = new C21247917yk("infoList", 1, new C1607280rop(new C21247617yh("webcast.im.LinkMicGuideMessage.AnchorInfo.InfoItem")), AFLambdaS301S0000000_5.get$arr$(1746));
        meta_infoList = c21247917yk;
        LinkMicGuideMessage_AnchorGuideInfo__ProtoDecoder$Companion$META$1 linkMicGuideMessage_AnchorGuideInfo__ProtoDecoder$Companion$META$1 = new LinkMicGuideMessage_AnchorGuideInfo__ProtoDecoder$Companion$META$1(c2595409zZ);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicGuideMessage.AnchorInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkMicGuideMessage.AnchorGuideInfo.class, c21247617yh, arrayList, arrayList2, linkMicGuideMessage_AnchorGuideInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicGuideMessage.AnchorGuideInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2595409zZ.LIZ(flexDataNode);
    }
}
