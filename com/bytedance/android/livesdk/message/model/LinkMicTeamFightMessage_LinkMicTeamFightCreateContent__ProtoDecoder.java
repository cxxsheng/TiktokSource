package com.bytedance.android.livesdk.message.model;

import X.C09VG;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.LinkMicTeamFightMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicTeamFightMessage_LinkMicTeamFightCreateContent__ProtoDecoder implements IProtoDecoder<LinkMicTeamFightMessage.LinkMicTeamFightCreateContent> {
    public static final C09VG Companion;
    public static final InterfaceC21248117ym<LinkMicTeamFightMessage.LinkMicTeamFightCreateContent> META;
    public static final InterfaceC21252217zR meta_reason;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09VG c09vg = new C09VG();
        Companion = c09vg;
        C21247917yk c21247917yk = new C21247917yk(MiPushCommandMessage.KEY_REASON, 3, C260330A2a.LIZJ, null);
        meta_reason = c21247917yk;
        LinkMicTeamFightMessage_LinkMicTeamFightCreateContent__ProtoDecoder$Companion$META$1 linkMicTeamFightMessage_LinkMicTeamFightCreateContent__ProtoDecoder$Companion$META$1 = new LinkMicTeamFightMessage_LinkMicTeamFightCreateContent__ProtoDecoder$Companion$META$1(c09vg);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicTeamfightCreateContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkMicTeamFightMessage.LinkMicTeamFightCreateContent.class, c21247617yh, arrayList, arrayList2, linkMicTeamFightMessage_LinkMicTeamFightCreateContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicTeamFightMessage.LinkMicTeamFightCreateContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09VG.LIZ(flexDataNode);
    }
}
