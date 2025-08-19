package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2426709Wc;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicTeamFightMessage__ProtoDecoder implements IProtoDecoder<LinkMicTeamFightMessage> {
    public static final C2426709Wc Companion;
    public static final InterfaceC21248117ym<LinkMicTeamFightMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_create_content;
    public static final InterfaceC21252217zR meta_finish_content;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_teamfight_info;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2426709Wc c2426709Wc = new C2426709Wc();
        Companion = c2426709Wc;
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, C260330A2a.LIZJ, null);
        meta_msg_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("teamfight_info", 3, new C21247617yh("webcast.data.LinkmicTeamfightInfo"), AFLambdaS301S0000000_5.get$arr$(1811));
        meta_teamfight_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("finish_content", 100, new C21247617yh("webcast.im.LinkmicTeamfightFinishContent"), AFLambdaS301S0000000_5.get$arr$(1810));
        meta_finish_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("create_content", 101, new C21247617yh("webcast.im.LinkmicTeamfightCreateContent"), AFLambdaS301S0000000_5.get$arr$(1809));
        meta_create_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1808));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4};
        LinkMicTeamFightMessage__ProtoDecoder$Companion$META$1 linkMicTeamFightMessage__ProtoDecoder$Companion$META$1 = new LinkMicTeamFightMessage__ProtoDecoder$Companion$META$1(c2426709Wc);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicTeamfightMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(LinkMicTeamFightMessage.class, c21247617yh, arrayList, arrayList2, linkMicTeamFightMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicTeamFightMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2426709Wc.LIZ(flexDataNode);
    }
}
