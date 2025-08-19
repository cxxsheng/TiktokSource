package com.bytedance.android.livesdkapi.depend.model.live;

import X.C06WB;
import X.C0A2Z;
import X.C0AJR;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class OfficialChannelExtraInfo__ProtoDecoder implements IProtoDecoder<C06WB> {
    public static final C0AJR Companion;
    public static final InterfaceC21248117ym<C06WB> META;
    public static final InterfaceC21252217zR meta_show_start_ts;
    public static final InterfaceC21252217zR meta_showlist_id;
    public static final InterfaceC21252217zR meta_showlist_name;
    public static final InterfaceC21252217zR meta_showlist_schema;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0AJR c0ajr = new C0AJR();
        Companion = c0ajr;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("show_start_ts", 1, c0a2z, null);
        meta_show_start_ts = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("showlist_id", 3, c0a2z, null);
        meta_showlist_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("showlist_name", 4, c260390A2g, null);
        meta_showlist_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("showlist_schema", 2, c260390A2g, null);
        meta_showlist_schema = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk, c21247917yk2};
        OfficialChannelExtraInfo__ProtoDecoder$Companion$META$1 officialChannelExtraInfo__ProtoDecoder$Companion$META$1 = new OfficialChannelExtraInfo__ProtoDecoder$Companion$META$1(c0ajr);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.OfficialChannelExtraInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C06WB.class, c21247617yh, arrayList, officialChannelExtraInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C06WB decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AJR.LIZ(flexDataNode);
    }
}
