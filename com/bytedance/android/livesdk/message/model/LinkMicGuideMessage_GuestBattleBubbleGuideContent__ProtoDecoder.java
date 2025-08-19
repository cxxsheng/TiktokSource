package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2595109zW;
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
public final class LinkMicGuideMessage_GuestBattleBubbleGuideContent__ProtoDecoder implements IProtoDecoder<LinkMicGuideMessage.GuestBattleBubbleGuideContent> {
    public static final C2595109zW Companion;
    public static final InterfaceC21248117ym<LinkMicGuideMessage.GuestBattleBubbleGuideContent> META;
    public static final InterfaceC21252217zR meta_text;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2595109zW c2595109zW = new C2595109zW();
        Companion = c2595109zW;
        C21247917yk c21247917yk = new C21247917yk("text", 1, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1747));
        meta_text = c21247917yk;
        LinkMicGuideMessage_GuestBattleBubbleGuideContent__ProtoDecoder$Companion$META$1 linkMicGuideMessage_GuestBattleBubbleGuideContent__ProtoDecoder$Companion$META$1 = new LinkMicGuideMessage_GuestBattleBubbleGuideContent__ProtoDecoder$Companion$META$1(c2595109zW);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GuestBattleBubbleGuideContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkMicGuideMessage.GuestBattleBubbleGuideContent.class, c21247617yh, arrayList, arrayList2, linkMicGuideMessage_GuestBattleBubbleGuideContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicGuideMessage.GuestBattleBubbleGuideContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2595109zW.LIZ(flexDataNode);
    }
}
