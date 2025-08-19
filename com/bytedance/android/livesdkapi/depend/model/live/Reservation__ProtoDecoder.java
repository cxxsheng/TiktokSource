package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AQH;
import X.C0AQI;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
public final class Reservation__ProtoDecoder implements IProtoDecoder<C0AQI> {
    public static final C0AQH Companion;
    public static final InterfaceC21248117ym<C0AQI> META;
    public static final InterfaceC21252217zR meta_anchor_id;
    public static final InterfaceC21252217zR meta_appointment_id;
    public static final InterfaceC21252217zR meta_btn_color;
    public static final InterfaceC21252217zR meta_btn_rect;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_is_reserved;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_start_time;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AQH c0aqh = new C0AQH();
        Companion = c0aqh;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("anchor_id", 2, c0a2z, null);
        meta_anchor_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("end_time", 5, c0a2z, null);
        meta_end_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("appointment_id", 1, c0a2z, null);
        meta_appointment_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("room_id", 3, c0a2z, null);
        meta_room_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("btn_rect", 6, new C1607280rop(c0a2z), null);
        meta_btn_rect = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("start_time", 4, c0a2z, null);
        meta_start_time = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("btn_color", 7, C260390A2g.LIZJ, null);
        meta_btn_color = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("is_reserved", 8, C260360A2d.LIZJ, null);
        meta_is_reserved = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk8, c21247917yk6, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk7, c21247917yk5};
        Reservation__ProtoDecoder$Companion$META$1 reservation__ProtoDecoder$Companion$META$1 = new Reservation__ProtoDecoder$Companion$META$1(c0aqh);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Reservation");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(C0AQI.class, c21247617yh, arrayList, reservation__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AQI decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AQH.LIZ(flexDataNode);
    }
}
