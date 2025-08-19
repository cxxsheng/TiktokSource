package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2500009kB;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.ControlMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ControlMessage_Extra__ProtoDecoder implements IProtoDecoder<ControlMessage.Extra> {
    public static final C2500009kB Companion;
    public static final InterfaceC21248117ym<ControlMessage.Extra> META;
    public static final InterfaceC21252217zR meta_ban_info_url;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_reason_no;
    public static final InterfaceC21252217zR meta_source;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_violation_reason;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2500009kB c2500009kB = new C2500009kB();
        Companion = c2500009kB;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("ban_info_url", 1, c260390A2g, null);
        meta_ban_info_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("reason_no", 2, C0A2Z.LIZJ, null);
        meta_reason_no = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1416));
        meta_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("violation_reason", 4, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1417));
        meta_violation_reason = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_CONTENT, 5, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1415));
        meta_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("source", 8, c260390A2g, null);
        meta_source = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk6, c21247917yk3, c21247917yk5};
        ControlMessage_Extra__ProtoDecoder$Companion$META$1 controlMessage_Extra__ProtoDecoder$Companion$META$1 = new ControlMessage_Extra__ProtoDecoder$Companion$META$1(c2500009kB);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ControlMessage.Extra");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(ControlMessage.Extra.class, c21247617yh, arrayList, arrayList2, controlMessage_Extra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ControlMessage.Extra decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2500009kB.LIZ(flexDataNode);
    }
}
