package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C263820AFl;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomAppearance__ProtoDecoder implements IProtoDecoder<RoomAppearance> {
    public static final C263820AFl Companion;
    public static final InterfaceC21248117ym<RoomAppearance> META;
    public static final InterfaceC21252217zR meta_blur_placeholder_img;
    public static final InterfaceC21252217zR meta_content_tags;
    public static final InterfaceC21252217zR meta_cover_dynamic_mask;
    public static final InterfaceC21252217zR meta_head_bubble;
    public static final InterfaceC21252217zR meta_horizontal_background;
    public static final InterfaceC21252217zR meta_preview_style;
    public static final InterfaceC21252217zR meta_toolbar_list;
    public static final InterfaceC21252217zR meta_up_right_stats_display_type;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C263820AFl c263820AFl = new C263820AFl();
        Companion = c263820AFl;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("up_right_stats_display_type", 2, c0a2z, null);
        meta_up_right_stats_display_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("blur_placeholder_img", 12, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2651));
        meta_blur_placeholder_img = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("head_bubble", 1, new C21247617yh("webcast.data.Appearance.Bubble"), AFLambdaS301S0000000_5.get$arr$(2654));
        meta_head_bubble = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("cover_dynamic_mask", 9, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2653));
        meta_cover_dynamic_mask = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("preview_style", 5, c0a2z, null);
        meta_preview_style = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("toolbar_list", 4, new C1607280rop(new C21247617yh("webcast.data.ToolbarItemConfig")), AFLambdaS301S0000000_5.get$arr$(2656));
        meta_toolbar_list = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("horizontal_background", 10, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2655));
        meta_horizontal_background = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("content_tags", 7, new C1607280rop(new C21247617yh("webcast.data.Appearance.ContentTag")), AFLambdaS301S0000000_5.get$arr$(2652));
        meta_content_tags = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk4, c21247917yk3, c21247917yk7, c21247917yk6, c21247917yk2, c21247917yk8, c21247917yk};
        RoomAppearance__ProtoDecoder$Companion$META$1 roomAppearance__ProtoDecoder$Companion$META$1 = new RoomAppearance__ProtoDecoder$Companion$META$1(c263820AFl);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Appearance");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(RoomAppearance.class, c21247617yh, arrayList, arrayList2, roomAppearance__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomAppearance decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263820AFl.LIZ(flexDataNode);
    }
}
