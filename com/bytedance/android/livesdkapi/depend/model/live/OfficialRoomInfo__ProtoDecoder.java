package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A1J;
import X.C0A1K;
import X.C21247617yh;
import X.C21247717yi;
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
public final class OfficialRoomInfo__ProtoDecoder implements IProtoDecoder<C0A1K> {
    public static final C0A1J Companion;
    public static final InterfaceC21248117ym<C0A1K> META;
    public static final InterfaceC21252217zR meta_is_show_more_anchor;
    public static final InterfaceC21252217zR meta_is_use_server_subtitle;
    public static final InterfaceC21252217zR meta_server_subtitle;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0A1J c0a1j = new C0A1J();
        Companion = c0a1j;
        C21247917yk c21247917yk = new C21247917yk("server_subtitle", 3, C260390A2g.LIZJ, null);
        meta_server_subtitle = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("is_use_server_subtitle", 2, c260360A2d, null);
        meta_is_use_server_subtitle = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("is_show_more_anchor", 1, c260360A2d, null);
        meta_is_show_more_anchor = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        OfficialRoomInfo__ProtoDecoder$Companion$META$1 officialRoomInfo__ProtoDecoder$Companion$META$1 = new OfficialRoomInfo__ProtoDecoder$Companion$META$1(c0a1j);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.OfficialRoomInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0A1K.class, c21247617yh, arrayList, officialRoomInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0A1K decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A1J.LIZ(flexDataNode);
    }
}
