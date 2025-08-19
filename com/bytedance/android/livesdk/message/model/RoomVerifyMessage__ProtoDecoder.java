package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2473209fr;
import X.C2473309fs;
import X.C260330A2a;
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
public final class RoomVerifyMessage__ProtoDecoder implements IProtoDecoder<C2473309fs> {
    public static final C2473209fr Companion;
    public static final InterfaceC21248117ym<C2473309fs> META;
    public static final InterfaceC21252217zR meta_action;
    public static final InterfaceC21252217zR meta_anchor_switch;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_switch_status_anchor_tip_msg;
    public static final InterfaceC21252217zR meta_switch_status_tip_msg;
    public static final InterfaceC21252217zR meta_tip_content;
    public static final InterfaceC21252217zR meta_unable_style;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2473209fr c2473209fr = new C2473209fr();
        Companion = c2473209fr;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("action", 2, c260330A2a, null);
        meta_action = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, c260390A2g, null);
        meta_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("unable_style", 6, c260330A2a, null);
        meta_unable_style = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("tip_content", 7, c260390A2g, null);
        meta_tip_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("anchor_switch", 8, c260330A2a, null);
        meta_anchor_switch = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("switch_status_tip_msg", 9, c260390A2g, null);
        meta_switch_status_tip_msg = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("switch_status_anchor_tip_msg", 10, c260390A2g, null);
        meta_switch_status_anchor_tip_msg = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2164));
        meta_common = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk3, c21247917yk4, c21247917yk8, c21247917yk7, c21247917yk6, c21247917yk, c21247917yk2};
        RoomVerifyMessage__ProtoDecoder$Companion$META$1 roomVerifyMessage__ProtoDecoder$Companion$META$1 = new RoomVerifyMessage__ProtoDecoder$Companion$META$1(c2473209fr);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomVerifyMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(C2473309fs.class, c21247617yh, arrayList, roomVerifyMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2473309fs decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2473209fr.LIZ(flexDataNode);
    }
}
