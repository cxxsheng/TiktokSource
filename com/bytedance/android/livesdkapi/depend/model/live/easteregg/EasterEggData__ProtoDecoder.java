package com.bytedance.android.livesdkapi.depend.model.live.easteregg;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C265790ANa;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EasterEggData__ProtoDecoder implements IProtoDecoder<EasterEggData> {
    public static final C265790ANa Companion;
    public static final InterfaceC21248117ym<EasterEggData> META;
    public static final InterfaceC21252217zR meta_count;
    public static final InterfaceC21252217zR meta_effects_num;
    public static final InterfaceC21252217zR meta_end_count;
    public static final InterfaceC21252217zR meta_entrance_icon;
    public static final InterfaceC21252217zR meta_has_easter_egg;
    public static final InterfaceC21252217zR meta_panel_url;
    public static final InterfaceC21252217zR meta_stage;
    public static final InterfaceC21252217zR meta_start_count;
    public static final InterfaceC21252217zR meta_total_stage;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C265790ANa c265790ANa = new C265790ANa();
        Companion = c265790ANa;
        C21247917yk c21247917yk = new C21247917yk("entrance_icon", 9, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2822));
        meta_entrance_icon = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("effects_num", 4, c0a2z, null);
        meta_effects_num = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("start_count", 5, c0a2z, null);
        meta_start_count = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("count", 7, c0a2z, null);
        meta_count = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("has_easter_egg", 1, C260360A2d.LIZJ, null);
        meta_has_easter_egg = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("total_stage", 3, c0a2z, null);
        meta_total_stage = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("panel_url", 8, C260390A2g.LIZJ, null);
        meta_panel_url = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("end_count", 6, c0a2z, null);
        meta_end_count = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("stage", 2, c0a2z, null);
        meta_stage = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk6, c21247917yk4, c21247917yk8, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk7};
        EasterEggData__ProtoDecoder$Companion$META$1 easterEggData__ProtoDecoder$Companion$META$1 = new EasterEggData__ProtoDecoder$Companion$META$1(c265790ANa);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EasterEggData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(EasterEggData.class, c21247617yh, arrayList, easterEggData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EasterEggData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265790ANa.LIZ(flexDataNode);
    }
}
