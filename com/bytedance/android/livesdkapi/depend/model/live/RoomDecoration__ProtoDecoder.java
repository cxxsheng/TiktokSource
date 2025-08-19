package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AQJ;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomDecoration__ProtoDecoder implements IProtoDecoder<RoomDecoration> {
    public static final C0AQJ Companion;
    public static final InterfaceC21248117ym<RoomDecoration> META;
    public static final InterfaceC21252217zR meta_audit_text_color;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_h;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_image;
    public static final InterfaceC21252217zR meta_input_rect;
    public static final InterfaceC21252217zR meta_kind;
    public static final InterfaceC21252217zR meta_max_length;
    public static final InterfaceC21252217zR meta_nine_patch_image;
    public static final InterfaceC21252217zR meta_reservation;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_sub_type;
    public static final InterfaceC21252217zR meta_text_color;
    public static final InterfaceC21252217zR meta_text_font_config;
    public static final InterfaceC21252217zR meta_text_image_adjustable_end_position;
    public static final InterfaceC21252217zR meta_text_image_adjustable_start_position;
    public static final InterfaceC21252217zR meta_text_size;
    public static final InterfaceC21252217zR meta_text_special_effects;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_w;
    public static final InterfaceC21252217zR meta_x;
    public static final InterfaceC21252217zR meta_y;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AQJ c0aqj = new C0AQJ();
        Companion = c0aqj;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text_size", 5, c0a2z, null);
        meta_text_size = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 7, c260390A2g, null);
        meta_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("x", 11, c0a2z, null);
        meta_x = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("audit_text_color", 22, c260390A2g, null);
        meta_audit_text_color = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("nine_patch_image", 17, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2669));
        meta_nine_patch_image = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("input_rect", 4, new C1607280rop(c0a2z), null);
        meta_input_rect = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("type", 3, c0a2z, null);
        meta_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("h", 10, c0a2z, null);
        meta_h = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("status", 9, c0a2z, null);
        meta_status = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("text_image_adjustable_end_position", 20, c0a2z, null);
        meta_text_image_adjustable_end_position = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("w", 12, c0a2z, null);
        meta_w = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("text_image_adjustable_start_position", 19, c0a2z, null);
        meta_text_image_adjustable_start_position = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("y", 13, c0a2z, null);
        meta_y = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("text_color", 6, c260390A2g, null);
        meta_text_color = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("text_font_config", 21, new C21247617yh("webcast.data.DecorationFontConfig"), AFLambdaS301S0000000_5.get$arr$(2671));
        meta_text_font_config = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("sub_type", 15, c0a2z, null);
        meta_sub_type = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("image", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2668));
        meta_image = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("max_length", 8, c0a2z, null);
        meta_max_length = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("reservation", 16, new C21247617yh("webcast.data.Reservation"), AFLambdaS301S0000000_5.get$arr$(2670));
        meta_reservation = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("text_special_effects", 18, new C1607280rop(c0a2z), null);
        meta_text_special_effects = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("kind", 14, c0a2z, null);
        meta_kind = c21247917yk22;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk18, c21247917yk16, c21247917yk12, c21247917yk22, c21247917yk8, c21247917yk7, c21247917yk21, c21247917yk2, c21247917yk10, c21247917yk, c21247917yk17, c21247917yk11, c21247917yk3, c21247917yk5, c21247917yk13, c21247917yk20, c21247917yk14, c21247917yk15, c21247917yk6, c21247917yk9, c21247917yk19};
        RoomDecoration__ProtoDecoder$Companion$META$1 roomDecoration__ProtoDecoder$Companion$META$1 = new RoomDecoration__ProtoDecoder$Companion$META$1(c0aqj);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Decoration");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 22);
        META = new C21247817yj(RoomDecoration.class, c21247617yh, arrayList, arrayList2, roomDecoration__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomDecoration decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AQJ.LIZ(flexDataNode);
    }
}
