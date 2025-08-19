package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2472009ff;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicOChannelKictOutMessage__ProtoDecoder implements IProtoDecoder<LinkMicOChannelKictOutMessage> {
    public static final C2472009ff Companion;
    public static final InterfaceC21248117ym<LinkMicOChannelKictOutMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_kick_out_open_id;
    public static final InterfaceC21252217zR meta_kick_out_uid;
    public static final InterfaceC21252217zR meta_toast_msg;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2472009ff c2472009ff = new C2472009ff();
        Companion = c2472009ff;
        C21247917yk c21247917yk = new C21247917yk("kick_out_uid", 2, C0A2Z.LIZJ, null);
        meta_kick_out_uid = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("kick_out_open_id", 5000, c260390A2g, null);
        meta_kick_out_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("toast_msg", 3, c260390A2g, null);
        meta_toast_msg = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1793));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk2, c21247917yk};
        LinkMicOChannelKictOutMessage__ProtoDecoder$Companion$META$1 linkMicOChannelKictOutMessage__ProtoDecoder$Companion$META$1 = new LinkMicOChannelKictOutMessage__ProtoDecoder$Companion$META$1(c2472009ff);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicOChannelKickOutMsg");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(LinkMicOChannelKictOutMessage.class, c21247617yh, arrayList, arrayList2, linkMicOChannelKictOutMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicOChannelKictOutMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2472009ff.LIZ(flexDataNode);
    }
}
