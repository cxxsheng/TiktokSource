package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AHE;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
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
public final class LinkerUsers__ProtoDecoder implements IProtoDecoder<LinkerUsers> {
    public static final C0AHE Companion;
    public static final InterfaceC21248117ym<LinkerUsers> META;
    public static final InterfaceC21252217zR meta_count;
    public static final InterfaceC21252217zR meta_users_info;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AHE c0ahe = new C0AHE();
        Companion = c0ahe;
        C21247917yk c21247917yk = new C21247917yk("count", 1, C0A2Z.LIZJ, null);
        meta_count = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("users_info", 2, new C1607280rop(new C21247617yh("webcast.data.User")), AFLambdaS301S0000000_5.get$arr$(2557));
        meta_users_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        LinkerUsers__ProtoDecoder$Companion$META$1 linkerUsers__ProtoDecoder$Companion$META$1 = new LinkerUsers__ProtoDecoder$Companion$META$1(c0ahe);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkerUsers");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LinkerUsers.class, c21247617yh, arrayList, arrayList2, linkerUsers__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerUsers decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AHE.LIZ(flexDataNode);
    }
}
