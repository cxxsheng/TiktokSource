package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C266710AQo;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomIntroLabel__ProtoDecoder implements IProtoDecoder<RoomIntroLabel> {
    public static final C266710AQo Companion;
    public static final InterfaceC21248117ym<RoomIntroLabel> META;
    public static final InterfaceC21252217zR meta_label_icon;
    public static final InterfaceC21252217zR meta_label_name;
    public static final InterfaceC21252217zR meta_label_tag;
    public static final InterfaceC21252217zR meta_label_text;
    public static final InterfaceC21252217zR meta_selected;
    public static final InterfaceC21252217zR meta_show_order;
    public static final InterfaceC21252217zR meta_show_text;
    public static final InterfaceC21252217zR meta_type_name;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C266710AQo c266710AQo = new C266710AQo();
        Companion = c266710AQo;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("label_icon", 4, c260390A2g, null);
        meta_label_icon = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("type_name", 5, c260390A2g, null);
        meta_type_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("label_text", 3, c260390A2g, null);
        meta_label_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("label_name", 2, c260390A2g, null);
        meta_label_name = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("show_order", 8, C0A2Z.LIZJ, null);
        meta_show_order = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("label_tag", 1, C260330A2a.LIZJ, null);
        meta_label_tag = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("show_text", 6, c260390A2g, null);
        meta_show_text = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("selected", 7, C260360A2d.LIZJ, null);
        meta_selected = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk7, c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk, c21247917yk4, c21247917yk8};
        RoomIntroLabel__ProtoDecoder$Companion$META$1 roomIntroLabel__ProtoDecoder$Companion$META$1 = new RoomIntroLabel__ProtoDecoder$Companion$META$1(c266710AQo);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomIntroLabel");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(RoomIntroLabel.class, c21247617yh, arrayList, roomIntroLabel__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomIntroLabel decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266710AQo.LIZ(flexDataNode);
    }
}
