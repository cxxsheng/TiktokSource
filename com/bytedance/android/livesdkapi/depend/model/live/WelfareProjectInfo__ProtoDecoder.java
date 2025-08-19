package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A1L;
import X.C0A2Z;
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
public final class WelfareProjectInfo__ProtoDecoder implements IProtoDecoder<WelfareProjectInfo> {
    public static final C0A1L Companion;
    public static final InterfaceC21248117ym<WelfareProjectInfo> META;
    public static final InterfaceC21252217zR meta_container_card_url;
    public static final InterfaceC21252217zR meta_project_id;
    public static final InterfaceC21252217zR meta_show_frequency;
    public static final InterfaceC21252217zR meta_welfare_detail_page_url;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0A1L c0a1l = new C0A1L();
        Companion = c0a1l;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("show_frequency", 2, c0a2z, null);
        meta_show_frequency = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("welfare_detail_page_url", 4, c260390A2g, null);
        meta_welfare_detail_page_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("project_id", 1, c0a2z, null);
        meta_project_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("container_card_url", 3, c260390A2g, null);
        meta_container_card_url = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk, c21247917yk4};
        WelfareProjectInfo__ProtoDecoder$Companion$META$1 welfareProjectInfo__ProtoDecoder$Companion$META$1 = new WelfareProjectInfo__ProtoDecoder$Companion$META$1(c0a1l);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.WelfareProjectInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(WelfareProjectInfo.class, c21247617yh, arrayList, welfareProjectInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public WelfareProjectInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A1L.LIZ(flexDataNode);
    }
}
