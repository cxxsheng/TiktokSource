package com.bytedance.android.livesdk.wrds.syncdata.highlight;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C264090AGm;
import X.C264100AGn;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class HighlightItem_HighlightDataAppointment__ProtoDecoder implements IProtoDecoder<C264100AGn> {
    public static final C264090AGm Companion;
    public static final InterfaceC21248117ym<C264100AGn> META;
    public static final InterfaceC21252217zR meta_anchor_open_id;
    public static final InterfaceC21252217zR meta_anchor_uid;
    public static final InterfaceC21252217zR meta_appointment_id;
    public static final InterfaceC21252217zR meta_appointment_timestamp;
    public static final InterfaceC21252217zR meta_current_number;
    public static final InterfaceC21252217zR meta_date_text;
    public static final InterfaceC21252217zR meta_demotion;
    public static final InterfaceC21252217zR meta_has_red_packet;
    public static final InterfaceC21252217zR meta_scheduled_date;
    public static final InterfaceC21252217zR meta_scheduled_time;
    public static final InterfaceC21252217zR meta_scheduled_weekdays;
    public static final InterfaceC21252217zR meta_show_duration;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_time_text;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C264090AGm c264090AGm = new C264090AGm();
        Companion = c264090AGm;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("appointment_timestamp", 1, c0a2z, null);
        meta_appointment_timestamp = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("demotion", 2, c260360A2d, null);
        meta_demotion = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("anchor_uid", 3, c0a2z, null);
        meta_anchor_uid = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("anchor_open_id", 5000, c260390A2g, null);
        meta_anchor_open_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("current_number", 4, c0a2z, null);
        meta_current_number = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("text", 5, c260390A2g, null);
        meta_text = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("appointment_id", 6, c0a2z, null);
        meta_appointment_id = c21247917yk7;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("scheduled_time", 7, c260330A2a, null);
        meta_scheduled_time = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("scheduled_date", 8, c260330A2a, null);
        meta_scheduled_date = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("scheduled_weekdays", 9, new C1607280rop(c260330A2a), null);
        meta_scheduled_weekdays = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("show_duration", 10, c260330A2a, null);
        meta_show_duration = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("date_text", 11, c260390A2g, null);
        meta_date_text = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("time_text", 12, c260390A2g, null);
        meta_time_text = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("has_red_packet", 13, c260360A2d, null);
        meta_has_red_packet = c21247917yk14;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk7, c21247917yk2, c21247917yk11, c21247917yk8, c21247917yk9, c21247917yk4, c21247917yk13, c21247917yk3, c21247917yk14, c21247917yk12, c21247917yk6, c21247917yk10};
        HighlightItem_HighlightDataAppointment__ProtoDecoder$Companion$META$1 highlightItem_HighlightDataAppointment__ProtoDecoder$Companion$META$1 = new HighlightItem_HighlightDataAppointment__ProtoDecoder$Companion$META$1(c264090AGm);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.HighlightDataAppointment");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        META = new C21247717yi(C264100AGn.class, c21247617yh, arrayList, highlightItem_HighlightDataAppointment__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C264100AGn decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264090AGm.LIZ(flexDataNode);
    }
}
