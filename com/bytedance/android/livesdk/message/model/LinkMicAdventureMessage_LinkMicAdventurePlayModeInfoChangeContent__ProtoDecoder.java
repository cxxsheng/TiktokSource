package com.bytedance.android.livesdk.message.model;

import X.C09XE;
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
public final class LinkMicAdventureMessage_LinkMicAdventurePlayModeInfoChangeContent__ProtoDecoder implements IProtoDecoder<LinkMicAdventureMessage.LinkMicAdventurePlayModeInfoChangeContent> {
    public static final C09XE Companion;
    public static final InterfaceC21248117ym<LinkMicAdventureMessage.LinkMicAdventurePlayModeInfoChangeContent> META;
    public static final InterfaceC21252217zR meta_play_mode_info;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09XE c09xe = new C09XE();
        Companion = c09xe;
        C21247917yk c21247917yk = new C21247917yk("play_mode_info", 1, new C21247617yh("webcast.data.AdventurePlayModeInfo"), AFLambdaS301S0000000_5.get$arr$(1676));
        meta_play_mode_info = c21247917yk;
        LinkMicAdventureMessage_LinkMicAdventurePlayModeInfoChangeContent__ProtoDecoder$Companion$META$1 linkMicAdventureMessage_LinkMicAdventurePlayModeInfoChangeContent__ProtoDecoder$Companion$META$1 = new LinkMicAdventureMessage_LinkMicAdventurePlayModeInfoChangeContent__ProtoDecoder$Companion$META$1(c09xe);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicAdventurePlayModeInfoChangeContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkMicAdventureMessage.LinkMicAdventurePlayModeInfoChangeContent.class, c21247617yh, arrayList, arrayList2, linkMicAdventureMessage_LinkMicAdventurePlayModeInfoChangeContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicAdventureMessage.LinkMicAdventurePlayModeInfoChangeContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09XE.LIZ(flexDataNode);
    }
}
