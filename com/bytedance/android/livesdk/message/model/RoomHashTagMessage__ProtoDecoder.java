package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2473409ft;
import X.C2575609wN;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomHashTagMessage__ProtoDecoder implements IProtoDecoder<C2575609wN> {
    public static final C2473409ft Companion;
    public static final InterfaceC21248117ym<C2575609wN> META;
    public static final InterfaceC21252217zR meta_challenge_info;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_toast_content;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2473409ft c2473409ft = new C2473409ft();
        Companion = c2473409ft;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("challenge_info", 2, c260390A2g, null);
        meta_challenge_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("toast_content", 4, c260390A2g, null);
        meta_toast_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2118));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        RoomHashTagMessage__ProtoDecoder$Companion$META$1 roomHashTagMessage__ProtoDecoder$Companion$META$1 = new RoomHashTagMessage__ProtoDecoder$Companion$META$1(c2473409ft);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomChallengeMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2575609wN.class, c21247617yh, arrayList, roomHashTagMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2575609wN decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2473409ft.LIZ(flexDataNode);
    }
}
