package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C264000AGd;
import X.C264010AGe;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CornerMarkReach__ProtoDecoder implements IProtoDecoder<C264010AGe> {
    public static final C264000AGd Companion;
    public static final InterfaceC21248117ym<C264010AGe> META;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_elem_type;
    public static final InterfaceC21252217zR meta_need_reach;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C264000AGd c264000AGd = new C264000AGd();
        Companion = c264000AGd;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("duration", 2, c0a2z, null);
        meta_duration = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("elem_type", 3, c0a2z, null);
        meta_elem_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("need_reach", 1, C260360A2d.LIZJ, null);
        meta_need_reach = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        CornerMarkReach__ProtoDecoder$Companion$META$1 cornerMarkReach__ProtoDecoder$Companion$META$1 = new CornerMarkReach__ProtoDecoder$Companion$META$1(c264000AGd);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CornerMarkReach");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C264010AGe.class, c21247617yh, arrayList, cornerMarkReach__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C264010AGe decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264000AGd.LIZ(flexDataNode);
    }
}
