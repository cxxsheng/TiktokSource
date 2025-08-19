package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AG5;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomAuthStatus_OffReason__ProtoDecoder implements IProtoDecoder<RoomAuthStatus.OffReason> {
    public static final C0AG5 Companion;
    public static final InterfaceC21248117ym<RoomAuthStatus.OffReason> META;
    public static final InterfaceC21252217zR meta_gift;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AG5 c0ag5 = new C0AG5();
        Companion = c0ag5;
        C21247917yk c21247917yk = new C21247917yk("gift", 1, C260390A2g.LIZJ, null);
        meta_gift = c21247917yk;
        RoomAuthStatus_OffReason__ProtoDecoder$Companion$META$1 roomAuthStatus_OffReason__ProtoDecoder$Companion$META$1 = new RoomAuthStatus_OffReason__ProtoDecoder$Companion$META$1(c0ag5);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomAuthStatus.RoomAuthOffReasons");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(RoomAuthStatus.OffReason.class, c21247617yh, arrayList, arrayList2, roomAuthStatus_OffReason__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomAuthStatus.OffReason decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AG5.LIZ(flexDataNode);
    }
}
