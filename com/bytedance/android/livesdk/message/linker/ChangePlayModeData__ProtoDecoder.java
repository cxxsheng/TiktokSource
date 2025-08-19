package com.bytedance.android.livesdk.message.linker;

import X.C0A2Z;
import X.C0A6C;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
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
public final class ChangePlayModeData__ProtoDecoder implements IProtoDecoder<ChangePlayModeData> {
    public static final C0A6C Companion;
    public static final InterfaceC21248117ym<ChangePlayModeData> META;
    public static final InterfaceC21252217zR meta_client_ui_info;
    public static final InterfaceC21252217zR meta_linked_users;
    public static final InterfaceC21252217zR meta_linker_content_map;
    public static final InterfaceC21252217zR meta_live_core_ext_info;
    public static final InterfaceC21252217zR meta_multi_live_core_info;
    public static final InterfaceC21252217zR meta_multi_rtc_info;
    public static final InterfaceC21252217zR meta_play_modes;
    public static final InterfaceC21252217zR meta_rtc_ext_info;
    public static final InterfaceC21252217zR meta_version;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C0A6C c0a6c = new C0A6C();
        Companion = c0a6c;
        C21247917yk c21247917yk = new C21247917yk("linked_users", 1, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(1249));
        meta_linked_users = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("play_modes", 6, new C1607280rop(C260330A2a.LIZJ), null);
        meta_play_modes = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("version", 7, c0a2z, null);
        meta_version = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("rtc_ext_info", 2, c260390A2g, null);
        meta_rtc_ext_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("live_core_ext_info", 3, c260390A2g, null);
        meta_live_core_ext_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("multi_live_core_info", 5, new C21247617yh("webcast.data.MultiLiveCoreInfo"), AFLambdaS301S0000000_5.get$arr$(1251));
        meta_multi_live_core_info = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("multi_rtc_info", 4, new C21247617yh("webcast.data.MultiRtcInfo"), AFLambdaS301S0000000_5.get$arr$(1252));
        meta_multi_rtc_info = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("linker_content_map", 8, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), AFLambdaS301S0000000_5.get$arr$(1250));
        meta_linker_content_map = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("client_ui_info", 9, new C21247617yh("webcast.data.ClientUIInfo"), AFLambdaS301S0000000_5.get$arr$(1248));
        meta_client_ui_info = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk2, c21247917yk, c21247917yk5, c21247917yk4, c21247917yk6, c21247917yk3, c21247917yk8, c21247917yk7};
        ChangePlayModeData__ProtoDecoder$Companion$META$1 changePlayModeData__ProtoDecoder$Companion$META$1 = new ChangePlayModeData__ProtoDecoder$Companion$META$1(c0a6c);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChangePlayModeData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247817yj(ChangePlayModeData.class, c21247617yh, arrayList, arrayList2, changePlayModeData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ChangePlayModeData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A6C.LIZ(flexDataNode);
    }
}
