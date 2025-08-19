package com.bytedance.android.livesdk.message.linker;

import X.C0A7G;
import X.C1607280rop;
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
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkmicInfoWithRtcInfoData__ProtoDecoder implements IProtoDecoder<LinkmicInfoWithRtcInfoData> {
    public static final C0A7G Companion;
    public static final InterfaceC21248117ym<LinkmicInfoWithRtcInfoData> META;
    public static final InterfaceC21252217zR meta_chorus_accompaniment_info;
    public static final InterfaceC21252217zR meta_chorus_cdn_info;
    public static final InterfaceC21252217zR meta_client_ui_info;
    public static final InterfaceC21252217zR meta_function_type;
    public static final InterfaceC21252217zR meta_live_core_ext_info;
    public static final InterfaceC21252217zR meta_main_anchor_linkmic_info;
    public static final InterfaceC21252217zR meta_multi_live_core_info;
    public static final InterfaceC21252217zR meta_multi_rtc_info;
    public static final InterfaceC21252217zR meta_play_modes;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_sub_rtc_ext_info;
    public static final InterfaceC21252217zR meta_support_update_link_type;
    public static final InterfaceC21252217zR meta_ui_layout;
    public static final InterfaceC21252217zR meta_vendor;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C0A7G c0a7g = new C0A7G();
        Companion = c0a7g;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 1, c260330A2a, null);
        meta_scene = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("main_anchor_linkmic_info", 3, new C21247617yh("webcast.data.AnchorLinkmicInfo"), AFLambdaS301S0000000_5.get$arr$(1263));
        meta_main_anchor_linkmic_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("vendor", 5, c260330A2a, null);
        meta_vendor = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("support_update_link_type", 6, C260360A2d.LIZJ, null);
        meta_support_update_link_type = c21247917yk4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("live_core_ext_info", 7, c260390A2g, null);
        meta_live_core_ext_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("play_modes", 8, new C1607280rop(c260330A2a), null);
        meta_play_modes = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("ui_layout", 12, c260330A2a, null);
        meta_ui_layout = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("multi_rtc_info", 10, new C21247617yh("webcast.data.MultiRtcInfo"), AFLambdaS301S0000000_5.get$arr$(1265));
        meta_multi_rtc_info = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("multi_live_core_info", 11, new C21247617yh("webcast.data.MultiLiveCoreInfo"), AFLambdaS301S0000000_5.get$arr$(1264));
        meta_multi_live_core_info = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("function_type", 13, c260390A2g, null);
        meta_function_type = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("sub_rtc_ext_info", 14, c260390A2g, null);
        meta_sub_rtc_ext_info = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("chorus_cdn_info", 15, new C21247617yh("webcast.data.ChorusCDNInfo"), AFLambdaS301S0000000_5.get$arr$(1261));
        meta_chorus_cdn_info = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("client_ui_info", 16, new C21247617yh("webcast.data.ClientUIInfo"), AFLambdaS301S0000000_5.get$arr$(1262));
        meta_client_ui_info = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("chorus_accompaniment_info", 17, new C21247617yh("webcast.data.ChorusAccompanimentInfo"), AFLambdaS301S0000000_5.get$arr$(1260));
        meta_chorus_accompaniment_info = c21247917yk14;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk2, c21247917yk10, c21247917yk4, c21247917yk8, c21247917yk, c21247917yk14, c21247917yk13, c21247917yk6, c21247917yk12, c21247917yk3, c21247917yk11, c21247917yk7, c21247917yk9};
        LinkmicInfoWithRtcInfoData__ProtoDecoder$Companion$META$1 linkmicInfoWithRtcInfoData__ProtoDecoder$Companion$META$1 = new LinkmicInfoWithRtcInfoData__ProtoDecoder$Companion$META$1(c0a7g);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetLinkmicInfoWithRtcInfoResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        META = new C21247817yj(LinkmicInfoWithRtcInfoData.class, c21247617yh, arrayList, arrayList2, linkmicInfoWithRtcInfoData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkmicInfoWithRtcInfoData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A7G.LIZ(flexDataNode);
    }
}
