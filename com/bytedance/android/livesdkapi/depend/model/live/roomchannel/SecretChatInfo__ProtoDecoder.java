package com.bytedance.android.livesdkapi.depend.model.live.roomchannel;

import X.C0A2Z;
import X.C0ATH;
import X.C0ATI;
import X.C1607300ror;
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
public final class SecretChatInfo__ProtoDecoder implements IProtoDecoder<C0ATI> {
    public static final C0ATH Companion;
    public static final InterfaceC21248117ym<C0ATI> META;
    public static final InterfaceC21252217zR meta_guest_uid;
    public static final InterfaceC21252217zR meta_owner_uid;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_user_avatar_thumb_map;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0ATH c0ath = new C0ATH();
        Companion = c0ath;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("status", 3, c0a2z, null);
        meta_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user_avatar_thumb_map", 4, new C1607300ror(c0a2z, new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(3167));
        meta_user_avatar_thumb_map = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("guest_uid", 2, c0a2z, null);
        meta_guest_uid = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("owner_uid", 1, c0a2z, null);
        meta_owner_uid = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk3, c21247917yk};
        SecretChatInfo__ProtoDecoder$Companion$META$1 secretChatInfo__ProtoDecoder$Companion$META$1 = new SecretChatInfo__ProtoDecoder$Companion$META$1(c0ath);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.SecretChatInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C0ATI.class, c21247617yh, arrayList, secretChatInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ATI decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ATH.LIZ(flexDataNode);
    }
}
