package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0ATJ;
import X.C1607280rop;
import X.C1607300ror;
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
public final class LinkerDetail__ProtoDecoder implements IProtoDecoder<LinkerDetail> {
    public static final C0ATJ Companion;
    public static final InterfaceC21248117ym<LinkerDetail> META;
    public static final InterfaceC21252217zR meta_accept_audience_pre_apply;
    public static final InterfaceC21252217zR meta_big_party_layout_config_version;
    public static final InterfaceC21252217zR meta_client_ui_info;
    public static final InterfaceC21252217zR meta_enable_audience_linkmic;
    public static final InterfaceC21252217zR meta_enlarge_guest_turn_on_source;
    public static final InterfaceC21252217zR meta_feature_list;
    public static final InterfaceC21252217zR meta_forbid_apply_from_other;
    public static final InterfaceC21252217zR meta_function_type;
    public static final InterfaceC21252217zR meta_init_source;
    public static final InterfaceC21252217zR meta_ktv_exhibit_mode;
    public static final InterfaceC21252217zR meta_ktv_lyric_mode;
    public static final InterfaceC21252217zR meta_linker_play_modes;
    public static final InterfaceC21252217zR meta_linker_ui_layout;
    public static final InterfaceC21252217zR meta_manual_open_ui;
    public static final InterfaceC21252217zR meta_playmode_detail;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0ATJ c0atj = new C0ATJ();
        Companion = c0atj;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("accept_audience_pre_apply", 3, c260360A2d, null);
        meta_accept_audience_pre_apply = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("manual_open_ui", 15, c0a2z, null);
        meta_manual_open_ui = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("enable_audience_linkmic", 5, c260330A2a, null);
        meta_enable_audience_linkmic = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("forbid_apply_from_other", 10, c260360A2d, null);
        meta_forbid_apply_from_other = c21247917yk4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("playmode_detail", 13, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_playmode_detail = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("client_ui_info", 14, c260390A2g, null);
        meta_client_ui_info = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("linker_ui_layout", 4, c0a2z, null);
        meta_linker_ui_layout = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("init_source", 9, c260390A2g, null);
        meta_init_source = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("ktv_lyric_mode", 8, c260390A2g, null);
        meta_ktv_lyric_mode = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("feature_list", 16, new C1607280rop(c0a2z), null);
        meta_feature_list = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("big_party_layout_config_version", 2, c260330A2a, null);
        meta_big_party_layout_config_version = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("enlarge_guest_turn_on_source", 12, c0a2z, null);
        meta_enlarge_guest_turn_on_source = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("function_type", 6, c260390A2g, null);
        meta_function_type = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("ktv_exhibit_mode", 11, c260330A2a, null);
        meta_ktv_exhibit_mode = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("linker_play_modes", 1, new C1607280rop(c0a2z), null);
        meta_linker_play_modes = c21247917yk15;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk15, c21247917yk11, c21247917yk10, c21247917yk5, c21247917yk7, c21247917yk13, c21247917yk14, c21247917yk, c21247917yk9, c21247917yk12, c21247917yk6, c21247917yk2, c21247917yk3, c21247917yk8};
        LinkerDetail__ProtoDecoder$Companion$META$1 linkerDetail__ProtoDecoder$Companion$META$1 = new LinkerDetail__ProtoDecoder$Companion$META$1(c0atj);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkerDetail");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 15);
        META = new C21247817yj(LinkerDetail.class, c21247617yh, arrayList, arrayList2, linkerDetail__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerDetail decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ATJ.LIZ(flexDataNode);
    }
}
