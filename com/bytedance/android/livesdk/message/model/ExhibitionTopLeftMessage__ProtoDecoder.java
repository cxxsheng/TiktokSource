package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2493609j9;
import X.C2493709jA;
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
public final class ExhibitionTopLeftMessage__ProtoDecoder implements IProtoDecoder<C2493709jA> {
    public static final C2493609j9 Companion;
    public static final InterfaceC21248117ym<C2493709jA> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_exhibition_entrance_url;
    public static final InterfaceC21252217zR meta_gift_icon;
    public static final InterfaceC21252217zR meta_top_title;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2493609j9 c2493609j9 = new C2493609j9();
        Companion = c2493609j9;
        C21247917yk c21247917yk = new C21247917yk("display_text", 2, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1456));
        meta_display_text = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("top_title", 3, c260390A2g, null);
        meta_top_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("gift_icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1457));
        meta_gift_icon = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("exhibition_entrance_url", 5, c260390A2g, null);
        meta_exhibition_entrance_url = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1455));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk3, c21247917yk};
        ExhibitionTopLeftMessage__ProtoDecoder$Companion$META$1 exhibitionTopLeftMessage__ProtoDecoder$Companion$META$1 = new ExhibitionTopLeftMessage__ProtoDecoder$Companion$META$1(c2493609j9);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ExhibitionTopLeftMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C2493709jA.class, c21247617yh, arrayList, exhibitionTopLeftMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2493709jA decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2493609j9.LIZ(flexDataNode);
    }
}
