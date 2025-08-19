package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C265650AMm;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerKickOutContent__ProtoDecoder implements IProtoDecoder<LinkerKickOutContent> {
    public static final C265650AMm Companion;
    public static final InterfaceC21248117ym<LinkerKickOutContent> META;
    public static final InterfaceC21252217zR meta_from_open_id;
    public static final InterfaceC21252217zR meta_from_user_id;
    public static final InterfaceC21252217zR meta_kick_out_source;
    public static final InterfaceC21252217zR meta_link_duration;
    public static final InterfaceC21252217zR meta_paid_count;
    public static final InterfaceC21252217zR meta_switch_to_silence;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265650AMm c265650AMm = new C265650AMm();
        Companion = c265650AMm;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("from_user_id", 1, c0a2z, null);
        meta_from_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("paid_count", 3, c0a2z, null);
        meta_paid_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("link_duration", 4, c0a2z, null);
        meta_link_duration = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("kick_out_source", 5, C260330A2a.LIZJ, null);
        meta_kick_out_source = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("from_open_id", 5000, C260390A2g.LIZJ, null);
        meta_from_open_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("switch_to_silence", 6, C260360A2d.LIZJ, null);
        meta_switch_to_silence = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk6, c21247917yk4, c21247917yk3, c21247917yk};
        LinkerKickOutContent__ProtoDecoder$Companion$META$1 linkerKickOutContent__ProtoDecoder$Companion$META$1 = new LinkerKickOutContent__ProtoDecoder$Companion$META$1(c265650AMm);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerKickOutContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LinkerKickOutContent.class, c21247617yh, arrayList, arrayList2, linkerKickOutContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerKickOutContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265650AMm.LIZ(flexDataNode);
    }
}
