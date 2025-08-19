package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AHF;
import X.C0AHG;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomLinkerUsers__ProtoDecoder implements IProtoDecoder<C0AHG> {
    public static final C0AHF Companion;
    public static final InterfaceC21248117ym<C0AHG> META;
    public static final InterfaceC21252217zR meta_count;
    public static final InterfaceC21252217zR meta_users_info;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AHF c0ahf = new C0AHF();
        Companion = c0ahf;
        C21247917yk c21247917yk = new C21247917yk("count", 1, C0A2Z.LIZJ, null);
        meta_count = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("users_info", 2, new C1607280rop(new C21247617yh("webcast.data.User")), AFLambdaS301S0000000_5.get$arr$(2679));
        meta_users_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        RoomLinkerUsers__ProtoDecoder$Companion$META$1 roomLinkerUsers__ProtoDecoder$Companion$META$1 = new RoomLinkerUsers__ProtoDecoder$Companion$META$1(c0ahf);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkerUsers");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0AHG.class, c21247617yh, arrayList, roomLinkerUsers__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AHG decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AHF.LIZ(flexDataNode);
    }
}
