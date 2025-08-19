package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2451609cN;
import X.C260390A2g;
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
public final class LinkMicAdventureMessage_LinkMicAdventureFinishContent__ProtoDecoder implements IProtoDecoder<LinkMicAdventureMessage.LinkMicAdventureFinishContent> {
    public static final C2451609cN Companion;
    public static final InterfaceC21248117ym<LinkMicAdventureMessage.LinkMicAdventureFinishContent> META;
    public static final InterfaceC21252217zR meta_audience_join;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_operator_id;
    public static final InterfaceC21252217zR meta_operator_open_id;
    public static final InterfaceC21252217zR meta_pair_count;
    public static final InterfaceC21252217zR meta_play_mode_info;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2451609cN c2451609cN = new C2451609cN();
        Companion = c2451609cN;
        C21247917yk c21247917yk = new C21247917yk("play_mode_info", 4, new C21247617yh("webcast.data.AdventurePlayModeInfo"), AFLambdaS301S0000000_5.get$arr$(1673));
        meta_play_mode_info = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("duration", 1, c0a2z, null);
        meta_duration = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("pair_count", 2, c0a2z, null);
        meta_pair_count = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("audience_join", 3, c0a2z, null);
        meta_audience_join = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("operator_id", 5, c0a2z, null);
        meta_operator_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("operator_open_id", 5000, C260390A2g.LIZJ, null);
        meta_operator_open_id = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk6, c21247917yk, c21247917yk4, c21247917yk3};
        LinkMicAdventureMessage_LinkMicAdventureFinishContent__ProtoDecoder$Companion$META$1 linkMicAdventureMessage_LinkMicAdventureFinishContent__ProtoDecoder$Companion$META$1 = new LinkMicAdventureMessage_LinkMicAdventureFinishContent__ProtoDecoder$Companion$META$1(c2451609cN);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicAdventureFinishContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LinkMicAdventureMessage.LinkMicAdventureFinishContent.class, c21247617yh, arrayList, arrayList2, linkMicAdventureMessage_LinkMicAdventureFinishContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicAdventureMessage.LinkMicAdventureFinishContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2451609cN.LIZ(flexDataNode);
    }
}
