package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2594409zP;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicGuideMessage_PKLinkBubbleContent__ProtoDecoder implements IProtoDecoder<LinkMicGuideMessage.PKLinkBubbleContent> {
    public static final C2594409zP Companion;
    public static final InterfaceC21248117ym<LinkMicGuideMessage.PKLinkBubbleContent> META;
    public static final InterfaceC21252217zR meta_toast;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2594409zP c2594409zP = new C2594409zP();
        Companion = c2594409zP;
        C21247917yk c21247917yk = new C21247917yk("toast", 1, C260390A2g.LIZJ, null);
        meta_toast = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        LinkMicGuideMessage_PKLinkBubbleContent__ProtoDecoder$Companion$META$1 linkMicGuideMessage_PKLinkBubbleContent__ProtoDecoder$Companion$META$1 = new LinkMicGuideMessage_PKLinkBubbleContent__ProtoDecoder$Companion$META$1(c2594409zP);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PKLinkBubbleContent");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(LinkMicGuideMessage.PKLinkBubbleContent.class, c21247617yh, arrayList, linkMicGuideMessage_PKLinkBubbleContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicGuideMessage.PKLinkBubbleContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2594409zP.LIZ(flexDataNode);
    }
}
