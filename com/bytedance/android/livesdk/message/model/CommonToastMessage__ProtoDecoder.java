package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C0A4Q;
import X.C1924207Yv;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CommonToastMessage__ProtoDecoder implements IProtoDecoder<C1924207Yv> {
    public static final C0A4Q Companion;
    public static final InterfaceC21248117ym<C1924207Yv> META;
    public static final InterfaceC21252217zR meta_background_color_end;
    public static final InterfaceC21252217zR meta_background_color_start;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_discardable;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_immediate;
    public static final InterfaceC21252217zR meta_position;
    public static final InterfaceC21252217zR meta_show_mongolia_layer;
    public static final InterfaceC21252217zR meta_text_color;
    public static final InterfaceC21252217zR meta_top_img;
    public static final InterfaceC21252217zR meta_top_img_height;
    public static final InterfaceC21252217zR meta_top_img_width;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C0A4Q c0a4q = new C0A4Q();
        Companion = c0a4q;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("discardable", 2, c260360A2d, null);
        meta_discardable = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("immediate", 3, c260360A2d, null);
        meta_immediate = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("duration", 4, c0a2z, null);
        meta_duration = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("background_color_start", 6, c260390A2g, null);
        meta_background_color_start = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("background_color_end", 7, c260390A2g, null);
        meta_background_color_end = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("text_color", 5, c260390A2g, null);
        meta_text_color = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("position", 8, c0a2z, null);
        meta_position = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("top_img", 9, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1414));
        meta_top_img = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("top_img_width", 10, c0a2z, null);
        meta_top_img_width = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("top_img_height", 11, c0a2z, null);
        meta_top_img_height = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("show_mongolia_layer", 12, c260360A2d, null);
        meta_show_mongolia_layer = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1413));
        meta_common = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk9, c21247917yk, c21247917yk12, c21247917yk2, c21247917yk4, c21247917yk11, c21247917yk10, c21247917yk8, c21247917yk6, c21247917yk7, c21247917yk5};
        CommonToastMessage__ProtoDecoder$Companion$META$1 commonToastMessage__ProtoDecoder$Companion$META$1 = new CommonToastMessage__ProtoDecoder$Companion$META$1(c0a4q);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CommonToastMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247717yi(C1924207Yv.class, c21247617yh, arrayList, commonToastMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1924207Yv decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A4Q.LIZ(flexDataNode);
    }
}
