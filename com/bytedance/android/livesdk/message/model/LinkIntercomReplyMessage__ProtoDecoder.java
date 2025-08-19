package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2447709bk;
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
public final class LinkIntercomReplyMessage__ProtoDecoder implements IProtoDecoder<LinkIntercomReplyMessage> {
    public static final C2447709bk Companion;
    public static final InterfaceC21248117ym<LinkIntercomReplyMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_reply_status;
    public static final InterfaceC21252217zR meta_toast;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2447709bk c2447709bk = new C2447709bk();
        Companion = c2447709bk;
        C21247917yk c21247917yk = new C21247917yk("reply_status", 3, C0A2Z.LIZJ, null);
        meta_reply_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("toast", 4, C260390A2g.LIZJ, null);
        meta_toast = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1668));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        LinkIntercomReplyMessage__ProtoDecoder$Companion$META$1 linkIntercomReplyMessage__ProtoDecoder$Companion$META$1 = new LinkIntercomReplyMessage__ProtoDecoder$Companion$META$1(c2447709bk);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.IntercomReplyMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkIntercomReplyMessage.class, c21247617yh, arrayList, arrayList2, linkIntercomReplyMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkIntercomReplyMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2447709bk.LIZ(flexDataNode);
    }
}
