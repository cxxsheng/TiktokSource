package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2451209cJ;
import X.C2451309cK;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorBoostMessage_AnchorBoostData__ProtoDecoder implements IProtoDecoder<C2451309cK> {
    public static final C2451209cJ Companion;
    public static final InterfaceC21248117ym<C2451309cK> META;
    public static final InterfaceC21252217zR meta_anchor_id;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_event_name;
    public static final InterfaceC21252217zR meta_event_type;
    public static final InterfaceC21252217zR meta_live_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2451209cJ c2451209cJ = new C2451209cJ();
        Companion = c2451209cJ;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("event_name", 1, c0a2z, null);
        meta_event_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("anchor_id", 2, c0a2z, null);
        meta_anchor_id = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("live_id", 3, c260330A2a, null);
        meta_live_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("event_type", 4, c260330A2a, null);
        meta_event_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_CONTENT, 5, C260390A2g.LIZJ, null);
        meta_content = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk, c21247917yk5};
        AnchorBoostMessage_AnchorBoostData__ProtoDecoder$Companion$META$1 anchorBoostMessage_AnchorBoostData__ProtoDecoder$Companion$META$1 = new AnchorBoostMessage_AnchorBoostData__ProtoDecoder$Companion$META$1(c2451209cJ);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AnchorBoost");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C2451309cK.class, c21247617yh, arrayList, anchorBoostMessage_AnchorBoostData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2451309cK decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2451209cJ.LIZ(flexDataNode);
    }
}
