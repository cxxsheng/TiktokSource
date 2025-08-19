package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2424609Vh;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicPositionMessage__ProtoDecoder implements IProtoDecoder<LinkMicPositionMessage> {
    public static final C2424609Vh Companion;
    public static final InterfaceC21248117ym<LinkMicPositionMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_list_change_content;
    public static final InterfaceC21252217zR meta_message_type;
    public static final InterfaceC21252217zR meta_verify_content;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2424609Vh c2424609Vh = new C2424609Vh();
        Companion = c2424609Vh;
        C21247917yk c21247917yk = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 2, C260330A2a.LIZJ, null);
        meta_message_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("list_change_content", 3, new C21247617yh("webcast.im.LinkMicPositionListChangeContent"), AFLambdaS301S0000000_5.get$arr$(1798));
        meta_list_change_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("verify_content", 4, new C21247617yh("webcast.im.LinkMicPositionVerifyContent"), AFLambdaS301S0000000_5.get$arr$(1799));
        meta_verify_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1797));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk, c21247917yk2};
        LinkMicPositionMessage__ProtoDecoder$Companion$META$1 linkMicPositionMessage__ProtoDecoder$Companion$META$1 = new LinkMicPositionMessage__ProtoDecoder$Companion$META$1(c2424609Vh);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicPositionMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(LinkMicPositionMessage.class, c21247617yh, arrayList, arrayList2, linkMicPositionMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicPositionMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2424609Vh.LIZ(flexDataNode);
    }
}
