package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2496509jc;
import X.C2496609jd;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomTicketMessage_ToolBar__ProtoDecoder implements IProtoDecoder<C2496609jd> {
    public static final C2496509jc Companion;
    public static final InterfaceC21248117ym<C2496609jd> META;
    public static final InterfaceC21252217zR meta_nine_jump_url;
    public static final InterfaceC21252217zR meta_panel_jump_url;
    public static final InterfaceC21252217zR meta_six_jump_url;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2496509jc c2496509jc = new C2496509jc();
        Companion = c2496509jc;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("panel_jump_url", 1, c260390A2g, null);
        meta_panel_jump_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("six_jump_url", 2, c260390A2g, null);
        meta_six_jump_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("nine_jump_url", 3, c260390A2g, null);
        meta_nine_jump_url = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        RoomTicketMessage_ToolBar__ProtoDecoder$Companion$META$1 roomTicketMessage_ToolBar__ProtoDecoder$Companion$META$1 = new RoomTicketMessage_ToolBar__ProtoDecoder$Companion$META$1(c2496509jc);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomTicketMessage.ToolBar");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2496609jd.class, c21247617yh, arrayList, roomTicketMessage_ToolBar__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2496609jd decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2496509jc.LIZ(flexDataNode);
    }
}
