package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2487109i6;
import X.C2487209i7;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class UpdateFanTicketMessage__ProtoDecoder implements IProtoDecoder<C2487209i7> {
    public static final C2487109i6 Companion;
    public static final InterfaceC21248117ym<C2487209i7> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_force_update;
    public static final InterfaceC21252217zR meta_room_fan_ticket_count;
    public static final InterfaceC21252217zR meta_room_fan_ticket_count_text;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2487109i6 c2487109i6 = new C2487109i6();
        Companion = c2487109i6;
        C21247917yk c21247917yk = new C21247917yk("room_fan_ticket_count_text", 2, C260390A2g.LIZJ, null);
        meta_room_fan_ticket_count_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_fan_ticket_count", 3, C0A2Z.LIZJ, null);
        meta_room_fan_ticket_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("force_update", 4, C260360A2d.LIZJ, null);
        meta_force_update = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2264));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk, c21247917yk3};
        UpdateFanTicketMessage__ProtoDecoder$Companion$META$1 updateFanTicketMessage__ProtoDecoder$Companion$META$1 = new UpdateFanTicketMessage__ProtoDecoder$Companion$META$1(c2487109i6);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.UpdateFanTicketMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C2487209i7.class, c21247617yh, arrayList, updateFanTicketMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2487209i7 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2487109i6.LIZ(flexDataNode);
    }
}
