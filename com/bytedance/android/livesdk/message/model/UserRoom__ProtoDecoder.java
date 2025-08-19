package com.bytedance.android.livesdk.message.model;

import X.C09Z0;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2434209Yz;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class UserRoom__ProtoDecoder implements IProtoDecoder<C09Z0> {
    public static final C2434209Yz Companion;
    public static final InterfaceC21248117ym<C09Z0> META;
    public static final InterfaceC21252217zR meta_room;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2434209Yz c2434209Yz = new C2434209Yz();
        Companion = c2434209Yz;
        C21247917yk c21247917yk = new C21247917yk("type", 1, C0A2Z.LIZJ, null);
        meta_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("room", 2, c260390A2g, null);
        meta_room = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user", 3, c260390A2g, null);
        meta_user = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        UserRoom__ProtoDecoder$Companion$META$1 userRoom__ProtoDecoder$Companion$META$1 = new UserRoom__ProtoDecoder$Companion$META$1(c2434209Yz);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.UserRoom");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C09Z0.class, c21247617yh, arrayList, userRoom__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C09Z0 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2434209Yz.LIZ(flexDataNode);
    }
}
