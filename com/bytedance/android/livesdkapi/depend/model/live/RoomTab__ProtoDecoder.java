package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C264070AGk;
import X.C264080AGl;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomTab__ProtoDecoder implements IProtoDecoder<C264080AGl> {
    public static final C264070AGk Companion;
    public static final InterfaceC21248117ym<C264080AGl> META;
    public static final InterfaceC21252217zR meta_tab_name;
    public static final InterfaceC21252217zR meta_tab_type;
    public static final InterfaceC21252217zR meta_tab_url;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C264070AGk c264070AGk = new C264070AGk();
        Companion = c264070AGk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("tab_url", 3, c260390A2g, null);
        meta_tab_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("tab_type", 1, C260330A2a.LIZJ, null);
        meta_tab_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("tab_name", 2, c260390A2g, null);
        meta_tab_name = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        RoomTab__ProtoDecoder$Companion$META$1 roomTab__ProtoDecoder$Companion$META$1 = new RoomTab__ProtoDecoder$Companion$META$1(c264070AGk);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomTab");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C264080AGl.class, c21247617yh, arrayList, roomTab__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C264080AGl decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264070AGk.LIZ(flexDataNode);
    }
}
