package com.bytedance.android.livesdk.message.model;

import X.C09XF;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicAdventureMessage_LinkMicAdventureStartContent__ProtoDecoder implements IProtoDecoder<LinkMicAdventureMessage.LinkMicAdventureStartContent> {
    public static final C09XF Companion;
    public static final InterfaceC21248117ym<LinkMicAdventureMessage.LinkMicAdventureStartContent> META;
    public static final InterfaceC21252217zR meta_play_mode_info;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09XF c09xf = new C09XF();
        Companion = c09xf;
        C21247917yk c21247917yk = new C21247917yk("play_mode_info", 2, new C21247617yh("webcast.data.AdventurePlayModeInfo"), AFLambdaS301S0000000_5.get$arr$(1678));
        meta_play_mode_info = c21247917yk;
        LinkMicAdventureMessage_LinkMicAdventureStartContent__ProtoDecoder$Companion$META$1 linkMicAdventureMessage_LinkMicAdventureStartContent__ProtoDecoder$Companion$META$1 = new LinkMicAdventureMessage_LinkMicAdventureStartContent__ProtoDecoder$Companion$META$1(c09xf);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicAdventureStartContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkMicAdventureMessage.LinkMicAdventureStartContent.class, c21247617yh, arrayList, arrayList2, linkMicAdventureMessage_LinkMicAdventureStartContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicAdventureMessage.LinkMicAdventureStartContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09XF.LIZ(flexDataNode);
    }
}
