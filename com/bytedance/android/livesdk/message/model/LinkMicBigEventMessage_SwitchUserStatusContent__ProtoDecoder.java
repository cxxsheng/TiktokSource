package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2593109zC;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicBigEventMessage_SwitchUserStatusContent__ProtoDecoder implements IProtoDecoder<LinkMicBigEventMessage.SwitchUserStatusContent> {
    public static final C2593109zC Companion;
    public static final InterfaceC21248117ym<LinkMicBigEventMessage.SwitchUserStatusContent> META;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2593109zC c2593109zC = new C2593109zC();
        Companion = c2593109zC;
        C21247917yk c21247917yk = new C21247917yk("type", 1, C260330A2a.LIZJ, null);
        meta_type = c21247917yk;
        LinkMicBigEventMessage_SwitchUserStatusContent__ProtoDecoder$Companion$META$1 linkMicBigEventMessage_SwitchUserStatusContent__ProtoDecoder$Companion$META$1 = new LinkMicBigEventMessage_SwitchUserStatusContent__ProtoDecoder$Companion$META$1(c2593109zC);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SwitchUserStatusContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkMicBigEventMessage.SwitchUserStatusContent.class, c21247617yh, arrayList, arrayList2, linkMicBigEventMessage_SwitchUserStatusContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicBigEventMessage.SwitchUserStatusContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2593109zC.LIZ(flexDataNode);
    }
}
