package com.bytedance.android.livesdk.message.model;

import X.C0AQM;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.TextEffect;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TextEffect_Detail__ProtoDecoder implements IProtoDecoder<TextEffect.Detail> {
    public static final C0AQM Companion;
    public static final InterfaceC21248117ym<TextEffect.Detail> META;
    public static final InterfaceC21252217zR meta_background;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_height;
    public static final InterfaceC21252217zR meta_shadow_color;
    public static final InterfaceC21252217zR meta_shadow_dx;
    public static final InterfaceC21252217zR meta_shadow_dy;
    public static final InterfaceC21252217zR meta_shadow_radius;
    public static final InterfaceC21252217zR meta_start;
    public static final InterfaceC21252217zR meta_stroke_color;
    public static final InterfaceC21252217zR meta_stroke_width;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_text_font_size;
    public static final InterfaceC21252217zR meta_width;
    public static final InterfaceC21252217zR meta_x;
    public static final InterfaceC21252217zR meta_y;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AQM c0aqm = new C0AQM();
        Companion = c0aqm;
        C21247917yk c21247917yk = new C21247917yk("text", 1, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2232));
        meta_text = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("text_font_size", 2, c260330A2a, null);
        meta_text_font_size = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("background", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2231));
        meta_background = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("start", 4, c260330A2a, null);
        meta_start = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("duration", 5, c260330A2a, null);
        meta_duration = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("x", 6, c260330A2a, null);
        meta_x = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("y", 7, c260330A2a, null);
        meta_y = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("width", 8, c260330A2a, null);
        meta_width = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("height", 9, c260330A2a, null);
        meta_height = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("shadow_dx", 10, c260330A2a, null);
        meta_shadow_dx = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("shadow_dy", 11, c260330A2a, null);
        meta_shadow_dy = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("shadow_radius", 12, c260330A2a, null);
        meta_shadow_radius = c21247917yk12;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk13 = new C21247917yk("shadow_color", 13, c260390A2g, null);
        meta_shadow_color = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("stroke_color", 14, c260390A2g, null);
        meta_stroke_color = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("stroke_width", 15, c260330A2a, null);
        meta_stroke_width = c21247917yk15;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk15, c21247917yk12, c21247917yk4, c21247917yk2, c21247917yk5, c21247917yk13, c21247917yk3, c21247917yk6, c21247917yk8, c21247917yk11, c21247917yk7, c21247917yk14, c21247917yk, c21247917yk9, c21247917yk10};
        TextEffect_Detail__ProtoDecoder$Companion$META$1 textEffect_Detail__ProtoDecoder$Companion$META$1 = new TextEffect_Detail__ProtoDecoder$Companion$META$1(c0aqm);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GiftMessage.TextEffect.Detail");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 15);
        META = new C21247817yj(TextEffect.Detail.class, c21247617yh, arrayList, arrayList2, textEffect_Detail__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TextEffect.Detail decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AQM.LIZ(flexDataNode);
    }
}
