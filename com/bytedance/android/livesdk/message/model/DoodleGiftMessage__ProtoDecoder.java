package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C0ADS;
import X.C0ADT;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
public final class DoodleGiftMessage__ProtoDecoder implements IProtoDecoder<C0ADT> {
    public static final C0ADS Companion;
    public static final InterfaceC21248117ym<C0ADT> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_compose;
    public static final InterfaceC21252217zR meta_fan_ticket_count;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_log_id;
    public static final InterfaceC21252217zR meta_priority;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_room_fan_ticket_count;
    public static final InterfaceC21252217zR meta_to_user;
    public static final InterfaceC21252217zR meta_tray_display_text;
    public static final InterfaceC21252217zR meta_tray_info;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C0ADS c0ads = new C0ADS();
        Companion = c0ads;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("gift_id", 2, c0a2z, null);
        meta_gift_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("fan_ticket_count", 3, c0a2z, null);
        meta_fan_ticket_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("room_fan_ticket_count", 7, c0a2z, null);
        meta_room_fan_ticket_count = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("compose", 6, c260390A2g, null);
        meta_compose = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("priority", 8, new C21247617yh("webcast.data.GiftIMPriority"), AFLambdaS301S0000000_5.get$arr$(1434));
        meta_priority = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("tray_display_text", 11, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1437));
        meta_tray_display_text = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("public_area_common", 10, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1435));
        meta_public_area_common = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("tray_info", 12, new C21247617yh("webcast.data.GiftTrayInfo"), AFLambdaS301S0000000_5.get$arr$(1438));
        meta_tray_info = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("log_id", 9, c260390A2g, null);
        meta_log_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("user", 4, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1439));
        meta_user = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("to_user", 5, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1436));
        meta_to_user = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1433));
        meta_common = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk9, c21247917yk11, c21247917yk3, c21247917yk12, c21247917yk4, c21247917yk, c21247917yk6, c21247917yk5, c21247917yk8, c21247917yk10, c21247917yk7};
        DoodleGiftMessage__ProtoDecoder$Companion$META$1 doodleGiftMessage__ProtoDecoder$Companion$META$1 = new DoodleGiftMessage__ProtoDecoder$Companion$META$1(c0ads);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.DoodleGiftMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247717yi(C0ADT.class, c21247617yh, arrayList, doodleGiftMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ADT decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ADS.LIZ(flexDataNode);
    }
}
