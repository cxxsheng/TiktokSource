package com.bytedance.android.livesdk.message.model.ag;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2438809aJ;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MatchLive__ProtoDecoder implements IProtoDecoder<MatchLive> {
    public static final C2438809aJ Companion;
    public static final InterfaceC21248117ym<MatchLive> META;
    public static final InterfaceC21252217zR meta_ag_live_status;
    public static final InterfaceC21252217zR meta_appointment_id;
    public static final InterfaceC21252217zR meta_camera_id;
    public static final InterfaceC21252217zR meta_has_subscribe;
    public static final InterfaceC21252217zR meta_room_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2438809aJ c2438809aJ = new C2438809aJ();
        Companion = c2438809aJ;
        C21247917yk c21247917yk = new C21247917yk("ag_live_status", 1, C260330A2a.LIZJ, null);
        meta_ag_live_status = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("appointment_id", 2, c260390A2g, null);
        meta_appointment_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("room_id", 3, c260390A2g, null);
        meta_room_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("has_subscribe", 4, C260360A2d.LIZJ, null);
        meta_has_subscribe = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("camera_id", 5, c260390A2g, null);
        meta_camera_id = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk};
        MatchLive__ProtoDecoder$Companion$META$1 matchLive__ProtoDecoder$Companion$META$1 = new MatchLive__ProtoDecoder$Companion$META$1(c2438809aJ);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.MatchLive");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(MatchLive.class, c21247617yh, arrayList, matchLive__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MatchLive decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2438809aJ.LIZ(flexDataNode);
    }
}
