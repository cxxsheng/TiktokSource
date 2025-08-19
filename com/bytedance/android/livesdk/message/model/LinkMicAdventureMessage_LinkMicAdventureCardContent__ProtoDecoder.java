package com.bytedance.android.livesdk.message.model;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2471909fe;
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
public final class LinkMicAdventureMessage_LinkMicAdventureCardContent__ProtoDecoder implements IProtoDecoder<LinkMicAdventureMessage.LinkMicAdventureCardContent> {
    public static final C2471909fe Companion;
    public static final InterfaceC21248117ym<LinkMicAdventureMessage.LinkMicAdventureCardContent> META;
    public static final InterfaceC21252217zR meta_card_list;
    public static final InterfaceC21252217zR meta_from_user;
    public static final InterfaceC21252217zR meta_to_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2471909fe c2471909fe = new C2471909fe();
        Companion = c2471909fe;
        C21247917yk c21247917yk = new C21247917yk("from_user", 1, new C21247617yh("webcast.data.AdventureUserInfo"), AFLambdaS301S0000000_5.get$arr$(1671));
        meta_from_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("to_user", 2, new C21247617yh("webcast.data.AdventureUserInfo"), AFLambdaS301S0000000_5.get$arr$(1672));
        meta_to_user = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("card_list", 3, new C1607280rop(new C21247617yh("webcast.data.AdventureCardInfo")), AFLambdaS301S0000000_5.get$arr$(1670));
        meta_card_list = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        LinkMicAdventureMessage_LinkMicAdventureCardContent__ProtoDecoder$Companion$META$1 linkMicAdventureMessage_LinkMicAdventureCardContent__ProtoDecoder$Companion$META$1 = new LinkMicAdventureMessage_LinkMicAdventureCardContent__ProtoDecoder$Companion$META$1(c2471909fe);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicAdventureCardContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkMicAdventureMessage.LinkMicAdventureCardContent.class, c21247617yh, arrayList, arrayList2, linkMicAdventureMessage_LinkMicAdventureCardContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicAdventureMessage.LinkMicAdventureCardContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2471909fe.LIZ(flexDataNode);
    }
}
