package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2497909jq;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ControlMessage__ProtoDecoder implements IProtoDecoder<ControlMessage> {
    public static final C2497909jq Companion;
    public static final InterfaceC21248117ym<ControlMessage> META;
    public static final InterfaceC21252217zR meta_action;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_tips;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2497909jq c2497909jq = new C2497909jq();
        Companion = c2497909jq;
        C21247917yk c21247917yk = new C21247917yk("action", 2, C0A2Z.LIZJ, null);
        meta_action = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("tips", 3, C260390A2g.LIZJ, null);
        meta_tips = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_EXTRA, 4, new C21247617yh("webcast.im.ControlMessage.Extra"), AFLambdaS301S0000000_5.get$arr$(1419));
        meta_extra = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("public_area_common", 5, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1420));
        meta_public_area_common = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1418));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk3, c21247917yk, c21247917yk2, c21247917yk4};
        ControlMessage__ProtoDecoder$Companion$META$1 controlMessage__ProtoDecoder$Companion$META$1 = new ControlMessage__ProtoDecoder$Companion$META$1(c2497909jq);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ControlMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(ControlMessage.class, c21247617yh, arrayList, arrayList2, controlMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ControlMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2497909jq.LIZ(flexDataNode);
    }
}
