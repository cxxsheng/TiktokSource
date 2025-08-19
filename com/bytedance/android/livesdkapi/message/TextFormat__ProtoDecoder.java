package com.bytedance.android.livesdkapi.message;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C266030ANy;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TextFormat__ProtoDecoder implements IProtoDecoder<TextFormat> {
    public static final C266030ANy Companion;
    public static final InterfaceC21248117ym<TextFormat> META;
    public static final InterfaceC21252217zR meta_color;
    public static final InterfaceC21252217zR meta_font_size;
    public static final InterfaceC21252217zR meta_ignore_color_mapping;
    public static final InterfaceC21252217zR meta_italic;
    public static final InterfaceC21252217zR meta_use_heigh_light_color;
    public static final InterfaceC21252217zR meta_use_remote_clor;
    public static final InterfaceC21252217zR meta_weight;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C266030ANy c266030ANy = new C266030ANy();
        Companion = c266030ANy;
        C21247917yk c21247917yk = new C21247917yk("color", 1, C260390A2g.LIZJ, null);
        meta_color = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("use_heigh_light_color", 7, c260360A2d, null);
        meta_use_heigh_light_color = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("ignore_color_mapping", 9, c260360A2d, null);
        meta_ignore_color_mapping = c21247917yk3;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("font_size", 6, c260330A2a, null);
        meta_font_size = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("weight", 4, c260330A2a, null);
        meta_weight = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("use_remote_clor", 8, c260360A2d, null);
        meta_use_remote_clor = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("italic", 3, c260360A2d, null);
        meta_italic = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk7, c21247917yk6};
        TextFormat__ProtoDecoder$Companion$META$1 textFormat__ProtoDecoder$Companion$META$1 = new TextFormat__ProtoDecoder$Companion$META$1(c266030ANy);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TextFormat");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(TextFormat.class, c21247617yh, arrayList, arrayList2, textFormat__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TextFormat decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266030ANy.LIZ(flexDataNode);
    }
}
