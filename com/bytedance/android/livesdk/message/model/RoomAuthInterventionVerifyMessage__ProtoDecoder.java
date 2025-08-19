package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2473009fp;
import X.C2473109fq;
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
public final class RoomAuthInterventionVerifyMessage__ProtoDecoder implements IProtoDecoder<C2473109fq> {
    public static final C2473009fp Companion;
    public static final InterfaceC21248117ym<C2473109fq> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_switch_status_anchor_tip_msg;
    public static final InterfaceC21252217zR meta_switch_status_tip_msg;
    public static final InterfaceC21252217zR meta_unableStyle;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2473009fp c2473009fp = new C2473009fp();
        Companion = c2473009fp;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("name", 2, c260390A2g, null);
        meta_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("status", 3, C0A2Z.LIZJ, null);
        meta_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("unableStyle", 4, C260330A2a.LIZJ, null);
        meta_unableStyle = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_CONTENT, 5, c260390A2g, null);
        meta_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("switch_status_tip_msg", 6, c260390A2g, null);
        meta_switch_status_tip_msg = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("switch_status_anchor_tip_msg", 7, c260390A2g, null);
        meta_switch_status_anchor_tip_msg = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2111));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk6, c21247917yk3, c21247917yk, c21247917yk5, c21247917yk4, c21247917yk2};
        RoomAuthInterventionVerifyMessage__ProtoDecoder$Companion$META$1 roomAuthInterventionVerifyMessage__ProtoDecoder$Companion$META$1 = new RoomAuthInterventionVerifyMessage__ProtoDecoder$Companion$META$1(c2473009fp);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomAuthInterventionVerifyMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C2473109fq.class, c21247617yh, arrayList, roomAuthInterventionVerifyMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2473109fq decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2473009fp.LIZ(flexDataNode);
    }
}
