package com.bytedance.android.livesdk.message.model;

import X.C09ZR;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicTeamFightFinishContent__ProtoDecoder implements IProtoDecoder<LinkMicTeamFightFinishContent> {
    public static final C09ZR Companion;
    public static final InterfaceC21248117ym<LinkMicTeamFightFinishContent> META;
    public static final InterfaceC21252217zR meta_finish_open_id;
    public static final InterfaceC21252217zR meta_finish_room_id;
    public static final InterfaceC21252217zR meta_finish_toast;
    public static final InterfaceC21252217zR meta_finish_user_id;
    public static final InterfaceC21252217zR meta_guest_finish_toast;
    public static final InterfaceC21252217zR meta_reason;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09ZR c09zr = new C09ZR();
        Companion = c09zr;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("finish_toast", 1, c260390A2g, null);
        meta_finish_toast = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("guest_finish_toast", 2, c260390A2g, null);
        meta_guest_finish_toast = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushCommandMessage.KEY_REASON, 3, C260330A2a.LIZJ, null);
        meta_reason = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("finish_room_id", 4, c0a2z, null);
        meta_finish_room_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("finish_user_id", 5, c0a2z, null);
        meta_finish_user_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("finish_open_id", 5000, c260390A2g, null);
        meta_finish_open_id = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk3, c21247917yk2, c21247917yk6, c21247917yk4, c21247917yk};
        LinkMicTeamFightFinishContent__ProtoDecoder$Companion$META$1 linkMicTeamFightFinishContent__ProtoDecoder$Companion$META$1 = new LinkMicTeamFightFinishContent__ProtoDecoder$Companion$META$1(c09zr);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicTeamfightFinishContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LinkMicTeamFightFinishContent.class, c21247617yh, arrayList, arrayList2, linkMicTeamFightFinishContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicTeamFightFinishContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09ZR.LIZ(flexDataNode);
    }
}
