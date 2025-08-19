package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2426909We;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicTeamFightScoreMessage__ProtoDecoder implements IProtoDecoder<LinkMicTeamFightScoreMessage> {
    public static final C2426909We Companion;
    public static final InterfaceC21248117ym<LinkMicTeamFightScoreMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_quick_interact;
    public static final InterfaceC21252217zR meta_teamfight_info;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2426909We c2426909We = new C2426909We();
        Companion = c2426909We;
        C21247917yk c21247917yk = new C21247917yk("teamfight_info", 2, new C21247617yh("webcast.data.LinkmicTeamfightInfo"), AFLambdaS301S0000000_5.get$arr$(1814));
        meta_teamfight_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("quick_interact", 3, new C21247617yh("webcast.data.LinkmicQuickInteract"), AFLambdaS301S0000000_5.get$arr$(1813));
        meta_quick_interact = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1812));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        LinkMicTeamFightScoreMessage__ProtoDecoder$Companion$META$1 linkMicTeamFightScoreMessage__ProtoDecoder$Companion$META$1 = new LinkMicTeamFightScoreMessage__ProtoDecoder$Companion$META$1(c2426909We);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicTeamfightScoreMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkMicTeamFightScoreMessage.class, c21247617yh, arrayList, arrayList2, linkMicTeamFightScoreMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicTeamFightScoreMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2426909We.LIZ(flexDataNode);
    }
}
