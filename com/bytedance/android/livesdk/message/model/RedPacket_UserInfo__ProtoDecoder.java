package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2452109cS;
import X.C2452209cT;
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
public final class RedPacket_UserInfo__ProtoDecoder implements IProtoDecoder<C2452209cT> {
    public static final C2452109cS Companion;
    public static final InterfaceC21248117ym<C2452209cT> META;
    public static final InterfaceC21252217zR meta_avatar_thumb;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_nickname;
    public static final InterfaceC21252217zR meta_user_open_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2452109cS c2452109cS = new C2452109cS();
        Companion = c2452109cS;
        C21247917yk c21247917yk = new C21247917yk("id", 1, C0A2Z.LIZJ, null);
        meta_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("user_open_id", 5000, c260390A2g, null);
        meta_user_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("nickname", 3, c260390A2g, null);
        meta_nickname = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("avatar_thumb", 9, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2101));
        meta_avatar_thumb = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk};
        RedPacket_UserInfo__ProtoDecoder$Companion$META$1 redPacket_UserInfo__ProtoDecoder$Companion$META$1 = new RedPacket_UserInfo__ProtoDecoder$Companion$META$1(c2452109cS);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C2452209cT.class, c21247617yh, arrayList, redPacket_UserInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2452209cT decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2452109cS.LIZ(flexDataNode);
    }
}
