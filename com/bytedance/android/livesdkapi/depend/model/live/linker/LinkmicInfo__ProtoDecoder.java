package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C0AN2;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkmicInfo__ProtoDecoder implements IProtoDecoder<LinkmicInfo> {
    public static final C0AN2 Companion;
    public static final InterfaceC21248117ym<LinkmicInfo> META;
    public static final InterfaceC21252217zR meta_access_key;
    public static final InterfaceC21252217zR meta_confluence_type;
    public static final InterfaceC21252217zR meta_joinable;
    public static final InterfaceC21252217zR meta_link_mic_id;
    public static final InterfaceC21252217zR meta_linkmic_id_str;
    public static final InterfaceC21252217zR meta_rtc_app_id;
    public static final InterfaceC21252217zR meta_rtc_app_sign;
    public static final InterfaceC21252217zR meta_rtc_ext_info;
    public static final InterfaceC21252217zR meta_vendor;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AN2 c0an2 = new C0AN2();
        Companion = c0an2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("link_mic_id", 2, c0a2z, null);
        meta_link_mic_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("rtc_ext_info", 5, c260390A2g, null);
        meta_rtc_ext_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("linkmic_id_str", 8, c260390A2g, null);
        meta_linkmic_id_str = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("access_key", 1, c260390A2g, null);
        meta_access_key = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("joinable", 3, C260360A2d.LIZJ, null);
        meta_joinable = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("confluence_type", 4, C260330A2a.LIZJ, null);
        meta_confluence_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("rtc_app_id", 6, c260390A2g, null);
        meta_rtc_app_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("rtc_app_sign", 7, c260390A2g, null);
        meta_rtc_app_sign = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("vendor", 9, c0a2z, null);
        meta_vendor = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk9, c21247917yk4, c21247917yk7, c21247917yk8, c21247917yk6, c21247917yk5, c21247917yk, c21247917yk3};
        LinkmicInfo__ProtoDecoder$Companion$META$1 linkmicInfo__ProtoDecoder$Companion$META$1 = new LinkmicInfo__ProtoDecoder$Companion$META$1(c0an2);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247817yj(LinkmicInfo.class, c21247617yh, arrayList, arrayList2, linkmicInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkmicInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AN2.LIZ(flexDataNode);
    }
}
