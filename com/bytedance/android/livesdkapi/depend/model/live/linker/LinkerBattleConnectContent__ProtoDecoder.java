package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C0A6N;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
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
public final class LinkerBattleConnectContent__ProtoDecoder implements IProtoDecoder<LinkerBattleConnectContent> {
    public static final C0A6N Companion;
    public static final InterfaceC21248117ym<LinkerBattleConnectContent> META;
    public static final InterfaceC21252217zR meta_anchor_user_list;
    public static final InterfaceC21252217zR meta_linker_content_map;
    public static final InterfaceC21252217zR meta_live_core_ext_info;
    public static final InterfaceC21252217zR meta_multi_channel_info;
    public static final InterfaceC21252217zR meta_rtc_ext_info;
    public static final InterfaceC21252217zR meta_version;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0A6N c0a6n = new C0A6N();
        Companion = c0a6n;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("live_core_ext_info", 1, c260390A2g, null);
        meta_live_core_ext_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rtc_ext_info", 2, c260390A2g, null);
        meta_rtc_ext_info = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("linker_content_map", 3, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), AFLambdaS301S0000000_5.get$arr$(3036));
        meta_linker_content_map = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("multi_channel_info", 4, new C21247617yh("webcast.data.MultiChannelInfo"), AFLambdaS301S0000000_5.get$arr$(3037));
        meta_multi_channel_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("version", 5, c0a2z, null);
        meta_version = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("anchor_user_list", 6, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(3035));
        meta_anchor_user_list = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk6, c21247917yk3, c21247917yk5};
        LinkerBattleConnectContent__ProtoDecoder$Companion$META$1 linkerBattleConnectContent__ProtoDecoder$Companion$META$1 = new LinkerBattleConnectContent__ProtoDecoder$Companion$META$1(c0a6n);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerBattleConnectContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LinkerBattleConnectContent.class, c21247617yh, arrayList, arrayList2, linkerBattleConnectContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerBattleConnectContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A6N.LIZ(flexDataNode);
    }
}
