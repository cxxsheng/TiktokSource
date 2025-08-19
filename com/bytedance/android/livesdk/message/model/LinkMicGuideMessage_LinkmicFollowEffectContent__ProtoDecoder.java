package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2595709zc;
import X.C2595809zd;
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
public final class LinkMicGuideMessage_LinkmicFollowEffectContent__ProtoDecoder implements IProtoDecoder<C2595809zd> {
    public static final C2595709zc Companion;
    public static final InterfaceC21248117ym<C2595809zd> META;
    public static final InterfaceC21252217zR meta_follow_infos;
    public static final InterfaceC21252217zR meta_from_open_id;
    public static final InterfaceC21252217zR meta_from_user_id;
    public static final InterfaceC21252217zR meta_room_id;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2595709zc c2595709zc = new C2595709zc();
        Companion = c2595709zc;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("room_id", 1, c0a2z, null);
        meta_room_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("from_user_id", 2, c0a2z, null);
        meta_from_user_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("follow_infos", 3, new C1607280rop(new C21247617yh("webcast.im.LinkmicFollowEffectContent.FollowInfo")), AFLambdaS301S0000000_5.get$arr$(1749));
        meta_follow_infos = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("from_open_id", 5000, C260390A2g.LIZJ, null);
        meta_from_open_id = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk3, c21247917yk2};
        LinkMicGuideMessage_LinkmicFollowEffectContent__ProtoDecoder$Companion$META$1 linkMicGuideMessage_LinkmicFollowEffectContent__ProtoDecoder$Companion$META$1 = new LinkMicGuideMessage_LinkmicFollowEffectContent__ProtoDecoder$Companion$META$1(c2595709zc);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicFollowEffectContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C2595809zd.class, c21247617yh, arrayList, linkMicGuideMessage_LinkmicFollowEffectContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2595809zd decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2595709zc.LIZ(flexDataNode);
    }
}
