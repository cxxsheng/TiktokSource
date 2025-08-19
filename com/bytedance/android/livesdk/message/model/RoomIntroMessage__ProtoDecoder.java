package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C265070AKg;
import X.C265080AKh;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomIntroMessage__ProtoDecoder implements IProtoDecoder<C265080AKh> {
    public static final C265070AKg Companion;
    public static final InterfaceC21248117ym<C265080AKh> META;
    public static final InterfaceC21252217zR meta_anchor_location_poi_info;
    public static final InterfaceC21252217zR meta_appointment_info;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_intro;
    public static final InterfaceC21252217zR meta_intro_labels;
    public static final InterfaceC21252217zR meta_intro_video_item_id;
    public static final InterfaceC21252217zR meta_intro_video_title;
    public static final InterfaceC21252217zR meta_label;
    public static final InterfaceC21252217zR meta_poi_enabled;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_style;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C265070AKg c265070AKg = new C265070AKg();
        Companion = c265070AKg;
        C21247917yk c21247917yk = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2129));
        meta_user = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("style", 3, c0a2z, null);
        meta_style = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("intro", 4, c260390A2g, null);
        meta_intro = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("label", 5, new C1607280rop(c260390A2g), null);
        meta_label = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("intro_labels", 9, new C1607280rop(new C21247617yh("webcast.data.RoomIntroLabel")), AFLambdaS301S0000000_5.get$arr$(2127));
        meta_intro_labels = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("intro_video_item_id", 6, c0a2z, null);
        meta_intro_video_item_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("intro_video_title", 7, c260390A2g, null);
        meta_intro_video_title = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("public_area_common", 10, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(2128));
        meta_public_area_common = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("poi_enabled", 11, C260360A2d.LIZJ, null);
        meta_poi_enabled = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("appointment_info", 22, new C21247617yh("webcast.data.RoomIntroAppointmentInfo"), AFLambdaS301S0000000_5.get$arr$(2125));
        meta_appointment_info = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("anchor_location_poi_info", 23, new C21247617yh("webcast.data.AnchorLocationPoiInfo"), AFLambdaS301S0000000_5.get$arr$(2124));
        meta_anchor_location_poi_info = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2126));
        meta_common = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk10, c21247917yk12, c21247917yk11, c21247917yk3, c21247917yk5, c21247917yk2, c21247917yk9, c21247917yk4, c21247917yk, c21247917yk8, c21247917yk6};
        RoomIntroMessage__ProtoDecoder$Companion$META$1 roomIntroMessage__ProtoDecoder$Companion$META$1 = new RoomIntroMessage__ProtoDecoder$Companion$META$1(c265070AKg);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomIntroMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247717yi(C265080AKh.class, c21247617yh, arrayList, roomIntroMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C265080AKh decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265070AKg.LIZ(flexDataNode);
    }
}
