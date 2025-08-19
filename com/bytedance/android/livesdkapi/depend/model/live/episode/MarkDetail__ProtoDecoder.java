package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0ABY;
import X.C1607280rop;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MarkDetail__ProtoDecoder implements IProtoDecoder<MarkDetail> {
    public static final C0ABY Companion;
    public static final InterfaceC21248117ym<MarkDetail> META;
    public static final InterfaceC21252217zR meta_item_mark_list_v1;
    public static final InterfaceC21252217zR meta_item_mark_list_v2;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0ABY c0aby = new C0ABY();
        Companion = c0aby;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("item_mark_list_v2", 2, new C1607280rop(c260390A2g), null);
        meta_item_mark_list_v2 = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("item_mark_list_v1", 1, new C1607280rop(c260390A2g), null);
        meta_item_mark_list_v1 = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        MarkDetail__ProtoDecoder$Companion$META$1 markDetail__ProtoDecoder$Companion$META$1 = new MarkDetail__ProtoDecoder$Companion$META$1(c0aby);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MarkDetail");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(MarkDetail.class, c21247617yh, arrayList, arrayList2, markDetail__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MarkDetail decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ABY.LIZ(flexDataNode);
    }
}
