package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C0ALE;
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
public final class LinkerUpdateLinkTypeApplyContent__ProtoDecoder implements IProtoDecoder<LinkerUpdateLinkTypeApplyContent> {
    public static final C0ALE Companion;
    public static final InterfaceC21248117ym<LinkerUpdateLinkTypeApplyContent> META;
    public static final InterfaceC21252217zR meta_ack_message;
    public static final InterfaceC21252217zR meta_client_no_toast;
    public static final InterfaceC21252217zR meta_from_open_id;
    public static final InterfaceC21252217zR meta_from_user_id;
    public static final InterfaceC21252217zR meta_link_type;
    public static final InterfaceC21252217zR meta_show_type;
    public static final InterfaceC21252217zR meta_source;
    public static final InterfaceC21252217zR meta_to_open_id;
    public static final InterfaceC21252217zR meta_to_user_id;
    public static final InterfaceC21252217zR meta_toast;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0ALE c0ale = new C0ALE();
        Companion = c0ale;
        C21247917yk c21247917yk = new C21247917yk("client_no_toast", 8, C260360A2d.LIZJ, null);
        meta_client_no_toast = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("from_user_id", 1, c0a2z, null);
        meta_from_user_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("toast", 6, c260390A2g, null);
        meta_toast = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("to_user_id", 2, c0a2z, null);
        meta_to_user_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("to_open_id", 5001, c260390A2g, null);
        meta_to_open_id = c21247917yk5;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("source", 4, c260330A2a, null);
        meta_source = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("link_type", 3, c260330A2a, null);
        meta_link_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("ack_message", 5, c260390A2g, null);
        meta_ack_message = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("from_open_id", 5000, c260390A2g, null);
        meta_from_open_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("show_type", 7, c260330A2a, null);
        meta_show_type = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk3, c21247917yk10, c21247917yk8, c21247917yk5, c21247917yk9, c21247917yk, c21247917yk4, c21247917yk6, c21247917yk2};
        LinkerUpdateLinkTypeApplyContent__ProtoDecoder$Companion$META$1 linkerUpdateLinkTypeApplyContent__ProtoDecoder$Companion$META$1 = new LinkerUpdateLinkTypeApplyContent__ProtoDecoder$Companion$META$1(c0ale);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerUpdateLinkTypeApplyContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247817yj(LinkerUpdateLinkTypeApplyContent.class, c21247617yh, arrayList, arrayList2, linkerUpdateLinkTypeApplyContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerUpdateLinkTypeApplyContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ALE.LIZ(flexDataNode);
    }
}
