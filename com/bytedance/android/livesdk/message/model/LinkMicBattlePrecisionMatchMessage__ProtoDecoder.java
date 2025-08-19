package com.bytedance.android.livesdk.message.model;

import X.C09X0;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicBattlePrecisionMatchMessage__ProtoDecoder implements IProtoDecoder<LinkMicBattlePrecisionMatchMessage> {
    public static final C09X0 Companion;
    public static final InterfaceC21248117ym<LinkMicBattlePrecisionMatchMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09X0 c09x0 = new C09X0();
        Companion = c09x0;
        C21247917yk c21247917yk = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1706));
        meta_common = c21247917yk;
        LinkMicBattlePrecisionMatchMessage__ProtoDecoder$Companion$META$1 linkMicBattlePrecisionMatchMessage__ProtoDecoder$Companion$META$1 = new LinkMicBattlePrecisionMatchMessage__ProtoDecoder$Companion$META$1(c09x0);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattlePrecisionMatchMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkMicBattlePrecisionMatchMessage.class, c21247617yh, arrayList, arrayList2, linkMicBattlePrecisionMatchMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicBattlePrecisionMatchMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09X0.LIZ(flexDataNode);
    }
}
