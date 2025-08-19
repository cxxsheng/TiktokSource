package com.bytedance.android.livesdk.message.linker;

import X.C0A7H;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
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
public final class AnchorLinkmicInfo__ProtoDecoder implements IProtoDecoder<AnchorLinkmicInfo> {
    public static final C0A7H Companion;
    public static final InterfaceC21248117ym<AnchorLinkmicInfo> META;
    public static final InterfaceC21252217zR meta_linkmic_id_str;
    public static final InterfaceC21252217zR meta_rtc_ext_info;
    public static final InterfaceC21252217zR meta_use_backup_stream;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0A7H c0a7h = new C0A7H();
        Companion = c0a7h;
        C21247917yk c21247917yk = new C21247917yk("use_backup_stream", 3, C260360A2d.LIZJ, null);
        meta_use_backup_stream = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("linkmic_id_str", 2, c260390A2g, null);
        meta_linkmic_id_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("rtc_ext_info", 1, c260390A2g, null);
        meta_rtc_ext_info = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AnchorLinkmicInfo__ProtoDecoder$Companion$META$1 anchorLinkmicInfo__ProtoDecoder$Companion$META$1 = new AnchorLinkmicInfo__ProtoDecoder$Companion$META$1(c0a7h);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AnchorLinkmicInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(AnchorLinkmicInfo.class, c21247617yh, arrayList, arrayList2, anchorLinkmicInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AnchorLinkmicInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A7H.LIZ(flexDataNode);
    }
}
