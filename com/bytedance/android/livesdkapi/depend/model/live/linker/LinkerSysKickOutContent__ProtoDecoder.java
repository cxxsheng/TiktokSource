package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C0ALL;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerSysKickOutContent__ProtoDecoder implements IProtoDecoder<LinkerSysKickOutContent> {
    public static final C0ALL Companion;
    public static final InterfaceC21248117ym<LinkerSysKickOutContent> META;
    public static final InterfaceC21252217zR meta_kick_out_source;
    public static final InterfaceC21252217zR meta_linkmic_id_str;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_reason_toast;
    public static final InterfaceC21252217zR meta_toast_msg;
    public static final InterfaceC21252217zR meta_user_id;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0ALL c0all = new C0ALL();
        Companion = c0all;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, C0A2Z.LIZJ, null);
        meta_user_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("toast_msg", 3, c260390A2g, null);
        meta_toast_msg = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("kick_out_source", 4, C260330A2a.LIZJ, null);
        meta_kick_out_source = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("linkmic_id_str", 2, c260390A2g, null);
        meta_linkmic_id_str = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("open_id", 5000, c260390A2g, null);
        meta_open_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("reason_toast", 5, c260390A2g, null);
        meta_reason_toast = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk6, c21247917yk2, c21247917yk3, c21247917yk4};
        LinkerSysKickOutContent__ProtoDecoder$Companion$META$1 linkerSysKickOutContent__ProtoDecoder$Companion$META$1 = new LinkerSysKickOutContent__ProtoDecoder$Companion$META$1(c0all);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerSysKickOutContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(LinkerSysKickOutContent.class, c21247617yh, arrayList, linkerSysKickOutContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerSysKickOutContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ALL.LIZ(flexDataNode);
    }
}
